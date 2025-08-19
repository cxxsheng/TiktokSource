package X;

import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.im.core.model.Message;
import com.bytedance.im.core.model.metrics.TraceLog;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0uPU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1706890uPU extends MutableLiveData<C1706920uPX> {
    public final Map<InterfaceC1706870uPS, C1706880uPT> a = new LinkedHashMap();

    @Override // androidx.lifecycle.MutableLiveData, androidx.lifecycle.LiveData
    /* renamed from: LIZIZ, reason: merged with bridge method [inline-methods] */
    public final void setValue(C1706920uPX value) {
        Intrinsics.checkNotNullParameter(value, "value");
        super.setValue(value);
    }

    public final void LIZJ(Message message, InterfaceC1706870uPS observer) {
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(observer, "observer");
        IMModuleTag moduleTag = IMModuleTag.READ_STATE_REFACTOR;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("observer size ");
        sb.append(this.a.size());
        String msg = StringBuilderCache.release(sb);
        IMLog2 iMLog2 = IMLog2.INSTANCE;
        Intrinsics.checkNotNullParameter(moduleTag, "moduleTag");
        Intrinsics.checkNotNullParameter(msg, "msg");
        IMLog2 iMLog22 = IMLog2.INSTANCE;
        String tag = moduleTag.getTag();
        iMLog22.getClass();
        IMLog2.LJIIIIZZ(tag);
        TraceLog.LJI.getClass();
        TraceLog.Companion.LIZ(msg);
        if (this.a.containsKey(observer)) {
            this.a.remove(observer);
        }
    }

    public final void LIZ(LifecycleOwner owner, Message message, InterfaceC1706870uPS observer) {
        C1706880uPT c1706880uPT;
        C1706900uPV c1706900uPV;
        Intrinsics.checkNotNullParameter(owner, "owner");
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(observer, "observer");
        if (message.isSelf() && !message.isDeleted() && !ArraysKt___ArraysKt.contains(C1706850uPQ.LIZ, Integer.valueOf(message.getMsgType())) && !C1706850uPQ.LJ(message)) {
            if (this.a.containsKey(observer)) {
                C1706880uPT c1706880uPT2 = (C1706880uPT) ((LinkedHashMap) this.a).get(observer);
                if (c1706880uPT2 != null && (c1706900uPV = c1706880uPT2.a) != null) {
                    String uuid = message.getUuid();
                    Intrinsics.checkNotNullExpressionValue(uuid, "getUuid(...)");
                    c1706900uPV.LIZ = uuid;
                    c1706900uPV.LIZIZ = message.getMsgId();
                    c1706900uPV.LIZJ = message.getMsgType();
                    c1706900uPV.LIZLLL = message.getOrderIndex();
                }
                c1706880uPT = (C1706880uPT) ((LinkedHashMap) this.a).get(observer);
                if (c1706880uPT == null) {
                    return;
                }
            } else {
                String uuid2 = message.getUuid();
                Intrinsics.checkNotNullExpressionValue(uuid2, "getUuid(...)");
                c1706880uPT = new C1706880uPT(this, new C1706900uPV(message.getMsgType(), message.getMsgId(), message.getOrderIndex(), uuid2), observer);
                this.a.put(observer, c1706880uPT);
            }
            super.observe(owner, c1706880uPT);
        }
    }
}
