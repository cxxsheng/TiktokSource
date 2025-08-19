package X;

import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0uPT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1706880uPT implements Observer<C1706920uPX> {
    public final C1706900uPV a;
    public final InterfaceC1706870uPS b;
    public final /* synthetic */ C1706890uPU c;

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        String uuid;
        Long lValueOf;
        C1706920uPX t2 = (C1706920uPX) obj;
        Intrinsics.checkNotNullParameter(t2, "t");
        Message message = t2.LIZ;
        if (message != null) {
            uuid = message.getUuid();
        } else {
            uuid = null;
        }
        if (Intrinsics.areEqual(uuid, this.a.LIZ)) {
            long j = this.a.LIZLLL;
            InterfaceC1706870uPS interfaceC1706870uPS = null;
            long j2 = Long.MIN_VALUE;
            for (C1706880uPT c1706880uPT : ((LinkedHashMap) this.c.a).values()) {
                long j3 = 1 + j2;
                long j4 = c1706880uPT.a.LIZLLL;
                if (j3 <= j4 && j4 < j) {
                    interfaceC1706870uPS = c1706880uPT.b;
                    j2 = j4;
                }
            }
            if (j2 != Long.MIN_VALUE) {
                for (C1706880uPT c1706880uPT2 : ((LinkedHashMap) this.c.a).values()) {
                    if (c1706880uPT2.a.LIZLLL == j2) {
                        IMModuleTag iMModuleTag = IMModuleTag.READ_STATE_REFACTOR;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("find gone target ob it.simpleMessage ");
                        sb.append(c1706880uPT2.a.LIZIZ);
                        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
                        interfaceC1706870uPS = c1706880uPT2.b;
                    }
                }
            }
            if (interfaceC1706870uPS != null) {
                interfaceC1706870uPS.onReadStateGone("readstate");
            }
            IMModuleTag iMModuleTag2 = IMModuleTag.READ_STATE_REFACTOR;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("find anchor ob it.simpleMessage ");
            Message message2 = t2.LIZ;
            if (message2 != null) {
                lValueOf = Long.valueOf(message2.getMsgId());
            } else {
                lValueOf = null;
            }
            sb2.append(lValueOf);
            IMLog2.LJIIJ(iMModuleTag2, StringBuilderCache.release(sb2), null);
            this.b.onChanged(t2);
        }
    }

    public C1706880uPT(C1706890uPU c1706890uPU, C1706900uPV simpleMessage, InterfaceC1706870uPS observer) {
        Intrinsics.checkNotNullParameter(simpleMessage, "simpleMessage");
        Intrinsics.checkNotNullParameter(observer, "observer");
        this.c = c1706890uPU;
        this.a = simpleMessage;
        this.b = observer;
    }
}
