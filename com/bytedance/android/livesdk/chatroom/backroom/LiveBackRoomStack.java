package com.bytedance.android.livesdk.chatroom.backroom;

import X.C272970Ag8;
import X.InterfaceC274460AiX;
import X.InterfaceC276770AmG;
import X.InterfaceC276860AmP;
import android.os.Bundle;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.livesdk.chatroom.backroom.utils.BackSourceConfigs;
import com.bytedance.android.livesdkapi.depend.live.StackContext;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.Iterator;
import java.util.List;
import java.util.Stack;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS302S0000000_6;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes52.dex */
public final class LiveBackRoomStack implements InterfaceC274460AiX {
    public final List<InterfaceC276770AmG> LIZ;
    public final List<InterfaceC276860AmP> LIZIZ;
    public final Lazy LIZJ;

    @Override // X.InterfaceC274460AiX
    public final void clear() {
        LIZLLL().clear();
    }

    public final Stack<Bundle> LIZLLL() {
        return (Stack) this.LIZJ.getValue();
    }

    @Override // X.InterfaceC274460AiX
    public final int size() {
        return LIZLLL().size();
    }

    @Override // X.InterfaceC274460AiX
    public final Bundle LIZ() {
        Stack<Bundle> stackLIZLLL = LIZLLL();
        if (!(!stackLIZLLL.isEmpty())) {
            return null;
        }
        return stackLIZLLL.pop();
    }

    @Override // X.InterfaceC274460AiX
    public final Bundle LIZIZ() {
        Stack<Bundle> stackLIZLLL = LIZLLL();
        if (!(!stackLIZLLL.isEmpty())) {
            return null;
        }
        return stackLIZLLL.peek();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public LiveBackRoomStack(List<? extends InterfaceC276770AmG> filters, List<? extends InterfaceC276860AmP> transforms) {
        Intrinsics.checkNotNullParameter(filters, "filters");
        Intrinsics.checkNotNullParameter(transforms, "transforms");
        this.LIZ = filters;
        this.LIZIZ = transforms;
        this.LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS302S0000000_6.get$arr$(212));
    }

    @Override // X.InterfaceC274460AiX
    public final void LIZJ(Bundle bundle, Bundle bundle2, StackContext context) {
        Object objClone;
        Bundle bundle3;
        String strLIZ;
        Intrinsics.checkNotNullParameter(context, "context");
        String strLIZ2 = null;
        if (bundle != null) {
            objClone = bundle.clone();
        } else {
            objClone = null;
        }
        if ((objClone instanceof Bundle) && (bundle3 = (Bundle) objClone) != null) {
            for (InterfaceC276770AmG interfaceC276770AmG : this.LIZ) {
                if (interfaceC276770AmG.LIZ(bundle3, bundle2, context)) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("pushToStack: ");
                    sb.append(interfaceC276770AmG);
                    ALogger.d("LiveBackRoomStack", StringBuilderCache.release(sb));
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("abort push to stack, filtered by at least one of ");
                    sb2.append(this.LIZ);
                    ALogger.i("LiveBackRoomStack", StringBuilderCache.release(sb2));
                    return;
                }
            }
            Iterator<T> it = this.LIZIZ.iterator();
            while (it.hasNext()) {
                ((InterfaceC276860AmP) it.next()).LIZ(bundle3, bundle2, context);
            }
            Lazy lazy = BackSourceConfigs.LIZ;
            if (bundle2 != null) {
                strLIZ = C272970Ag8.LIZ(bundle2);
            } else {
                strLIZ = null;
            }
            Lazy lazy2 = BackSourceConfigs.LIZJ;
            boolean z = false;
            if (!((List) lazy2.getValue()).contains("jump_source_all") && !CollectionsKt___CollectionsKt.contains((List) lazy2.getValue(), strLIZ)) {
                if (bundle2 != null) {
                    strLIZ2 = C272970Ag8.LIZ(bundle2);
                }
                Lazy lazy3 = BackSourceConfigs.LIZIZ;
                if (((List) lazy3.getValue()).contains("jump_source_all") || CollectionsKt___CollectionsKt.contains((List) lazy3.getValue(), strLIZ2)) {
                    LIZLLL().push(bundle3);
                }
            } else {
                LIZLLL().clear();
                LIZLLL().push(bundle3);
            }
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("pushToStack: ");
            sb3.append(bundle3);
            sb3.append(", success: ");
            if ((!LIZLLL().isEmpty()) && Intrinsics.areEqual(LIZLLL().peek(), bundle3)) {
                z = true;
            }
            sb3.append(z);
            ALogger.d("LiveBackRoomStack", StringBuilderCache.release(sb3));
        }
    }
}
