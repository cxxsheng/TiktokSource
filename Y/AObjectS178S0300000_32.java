package Y;

import X.C1641930sii;
import X.C17MI;
import X.C17ZX;
import X.C21223317um;
import X.C670730QCm;
import X.C926190a6I;
import X.InterfaceC1628430sMw;
import X.InterfaceC1641620siD;
import X.InterfaceC21092517Zg;
import com.bytedance.android.live.revenue.platform.hybrid.api.shareview.LoadFailCode;
import com.bytedance.android.live.revenue.platform.hybrid.api.shareview.ShareViewLoadError;
import com.bytedance.memoryx.StringBuilderCache;
import com.lynx.tasm.behavior.Behavior;
import com.ss.ugc.live.sdk.message.wrsc.data.RoomDataSync;
import io.reactivex.SingleEmitter;
import java.util.Iterator;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes27.dex */
public class AObjectS178S0300000_32 implements Function1 {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            case 2:
                return invoke$2(this, obj);
            case 3:
                return invoke$3(this, obj);
            default:
                return null;
        }
    }

    public static final Object invoke$0(AObjectS178S0300000_32 aObjectS178S0300000_32, Object obj) {
        C926190a6I c926190a6I = (C926190a6I) aObjectS178S0300000_32.l0;
        C670730QCm c670730QCm = (C670730QCm) aObjectS178S0300000_32.l1;
        Function1 function1 = (Function1) aObjectS178S0300000_32.l2;
        InterfaceC1628430sMw it = (InterfaceC1628430sMw) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        RoomDataSync roomDataSyncLIZIZ = it.LIZIZ(c926190a6I);
        if (roomDataSyncLIZIZ != null) {
            function1.invoke(roomDataSyncLIZIZ);
        }
        it.LIZ(c926190a6I, c670730QCm);
        return Unit.INSTANCE;
    }

    public static final Object invoke$1(AObjectS178S0300000_32 aObjectS178S0300000_32, Object obj) {
        C17ZX c17zx = (C17ZX) aObjectS178S0300000_32.l0;
        Ref.ObjectRef objectRef = (Ref.ObjectRef) aObjectS178S0300000_32.l1;
        SingleEmitter singleEmitter = (SingleEmitter) aObjectS178S0300000_32.l2;
        InterfaceC21092517Zg createAnnieXCardOrNull = (InterfaceC21092517Zg) obj;
        Intrinsics.checkNotNullParameter(createAnnieXCardOrNull, "$this$createAnnieXCardOrNull");
        Iterator<T> it = c17zx.d.iterator();
        while (it.hasNext()) {
            createAnnieXCardOrNull.LIZLLL((Behavior) it.next());
        }
        createAnnieXCardOrNull.LJ(new AObjectS178S0300000_32(c17zx, singleEmitter, objectRef, 2));
        return Unit.INSTANCE;
    }

    public static final Object invoke$2(AObjectS178S0300000_32 aObjectS178S0300000_32, Object obj) {
        final Ref.ObjectRef objectRef = (Ref.ObjectRef) aObjectS178S0300000_32.l0;
        C17ZX c17zx = (C17ZX) aObjectS178S0300000_32.l1;
        final SingleEmitter singleEmitter = (SingleEmitter) aObjectS178S0300000_32.l2;
        InterfaceC1641620siD componentLifecycle = (InterfaceC1641620siD) obj;
        Intrinsics.checkNotNullParameter(componentLifecycle, "$this$componentLifecycle");
        componentLifecycle.LIZIZ(new AObjectS178S0300000_32(c17zx, singleEmitter, objectRef, 3));
        componentLifecycle.LIZJ(new Function3() { // from class: X.0sim
            @Override // kotlin.jvm.functions.Function3
            public final Object invoke(Object obj2, Object obj3, Object obj4) {
                Ref.ObjectRef objectRef2 = objectRef;
                SingleEmitter singleEmitter2 = singleEmitter;
                String str = (String) obj4;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("sharer create failed: ");
                sb.append(str);
                C21223317um.LJ("RevShareViewService", StringBuilderCache.release(sb), null);
                InterfaceC1641950sik interfaceC1641950sik = (InterfaceC1641950sik) objectRef2.element;
                if (interfaceC1641950sik != null) {
                    interfaceC1641950sik.dispose();
                }
                LoadFailCode loadFailCode = LoadFailCode.SharerCreateFailed;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("annie report error: ");
                sb2.append(str);
                singleEmitter2.onError(new ShareViewLoadError(loadFailCode, StringBuilderCache.release(sb2)));
                return Unit.INSTANCE;
            }
        });
        return Unit.INSTANCE;
    }

    public static final Object invoke$3(AObjectS178S0300000_32 aObjectS178S0300000_32, Object obj) {
        Ref.ObjectRef objectRef = (Ref.ObjectRef) aObjectS178S0300000_32.l0;
        C17ZX c17zx = (C17ZX) aObjectS178S0300000_32.l1;
        SingleEmitter singleEmitter = (SingleEmitter) aObjectS178S0300000_32.l2;
        T t2 = objectRef.element;
        Intrinsics.checkNotNull(t2);
        C1641930sii c1641930sii = new C1641930sii((C17MI) t2);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("new sharer created, current sharer count: ");
        sb.append(c17zx.c.size());
        C21223317um.LIZLLL("RevShareViewService", StringBuilderCache.release(sb));
        if (!singleEmitter.isDisposed()) {
            singleEmitter.onSuccess(c1641930sii);
        } else {
            c1641930sii.release();
        }
        return Unit.INSTANCE;
    }

    public AObjectS178S0300000_32(C926190a6I c926190a6I, C670730QCm c670730QCm, AObjectS323S0100000_32 aObjectS323S0100000_32, int i) {
        this.$t = i;
        this.l0 = c926190a6I;
        this.l1 = c670730QCm;
        this.l2 = aObjectS323S0100000_32;
    }

    public AObjectS178S0300000_32(C17ZX c17zx, SingleEmitter singleEmitter, Ref.ObjectRef objectRef, int i) {
        this.$t = i;
        if (1 - i != 0) {
            this.l0 = objectRef;
            this.l1 = c17zx;
            this.l2 = singleEmitter;
        } else {
            this.l0 = c17zx;
            this.l1 = objectRef;
            this.l2 = singleEmitter;
        }
    }
}
