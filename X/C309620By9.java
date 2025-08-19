package X;

import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge;
import com.bytedance.android.live.liveinteract.voicechat.IVoiceChatGuestService;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0By9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C309620By9 extends C310000Byl implements InterfaceC309660ByD {
    public static final /* synthetic */ int f = 0;
    public long b;
    public long c;
    public boolean d;
    public final boolean a = false;
    public final List<InterfaceC309640ByB> e = new ArrayList();

    @Override // X.InterfaceC309660ByD
    public final void LIZJ() {
        long j = this.c;
        if (j <= 0) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("selfRemainingTime=");
            sb.append(this.c);
            sb.append(" invalid");
            ALogger.e("ttlive_link_paid", StringBuilderCache.release(sb));
            return;
        }
        this.c = j - 1;
        Iterator it = ((ArrayList) this.e).iterator();
        while (it.hasNext()) {
            ((InterfaceC309640ByB) it.next()).LJJLI(this.c);
        }
        LIZ(null, true);
    }

    @Override // X.C310000Byl, X.C0CAI
    public final void LJIIJ(List<ILinkPlayerInfoBridge> list) {
        Object idString;
        Intrinsics.checkNotNullParameter(list, "list");
        Iterator<ILinkPlayerInfoBridge> it = list.iterator();
        while (true) {
            idString = null;
            if (!it.hasNext()) {
                break;
            }
            ILinkPlayerInfoBridge next = it.next();
            IBaseUser user = next.getUser();
            if (user != null) {
                idString = user.getIdString();
            }
            if (Intrinsics.areEqual(idString, C309430Bxq.LJJJJZI())) {
                idString = next;
                break;
            }
        }
        ILinkPlayerInfoBridge iLinkPlayerInfoBridge = (ILinkPlayerInfoBridge) idString;
        if (!this.a && iLinkPlayerInfoBridge != null && iLinkPlayerInfoBridge.getExpectLeaveTime() != 0) {
            Intrinsics.checkNotNull(iLinkPlayerInfoBridge);
            this.b = iLinkPlayerInfoBridge.getExpectLeaveTime();
            long jLJIIL = C294890BaO.LJIIL(iLinkPlayerInfoBridge);
            long jCurrentTimeMillis = this.b - (System.currentTimeMillis() / 1000);
            this.c = jCurrentTimeMillis;
            if (jCurrentTimeMillis <= 0) {
                this.c = 0L;
            }
            if (!this.d) {
                RunnableC309630ByA.a.LIZ(this);
                this.d = true;
            }
            LIZ(Long.valueOf(jLJIIL), false);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onlineListChange selfRemainingTime=");
            sb.append(this.c);
            sb.append("s  selfExpectLeaveTime=");
            sb.append(this.b);
            ALogger.e("ttlive_link_paid", StringBuilderCache.release(sb));
            return;
        }
        if (!this.d) {
            return;
        }
        RunnableC309630ByA runnableC309630ByA = RunnableC309630ByA.a;
        RunnableC309630ByA.LIZIZ(this);
        this.d = false;
    }

    public final void LIZ(Long l, boolean z) {
        long j = this.c;
        if (j < 1) {
            if (z) {
                C0AZZ.LIZIZ(j, this.b);
            } else {
                C0AZZ.LIZ(j, this.b, l);
            }
            RunnableC309630ByA runnableC309630ByA = RunnableC309630ByA.a;
            RunnableC309630ByA.LIZIZ(this);
            this.d = false;
            if (!this.a) {
                if (!C0C7H.LJIIJ().LJIIL()) {
                    IVoiceChatGuestService.Companion.getClass();
                    IVoiceChatGuestService iVoiceChatGuestServiceLIZ = C313820CBt.LIZ();
                    if (iVoiceChatGuestServiceLIZ == null || !iVoiceChatGuestServiceLIZ.isEngineOn()) {
                        return;
                    }
                }
                if (C309430Bxq.LJIJJLI()) {
                    IVoiceChatGuestService.Companion.getClass();
                    IVoiceChatGuestService iVoiceChatGuestServiceLIZ2 = C313820CBt.LIZ();
                    if (iVoiceChatGuestServiceLIZ2 != null) {
                        iVoiceChatGuestServiceLIZ2.disconnect(203, false, true, true, null);
                        return;
                    }
                    return;
                }
                IVoiceChatGuestService.Companion.getClass();
                IVoiceChatGuestService iVoiceChatGuestServiceLIZ3 = C313820CBt.LIZ();
                if (iVoiceChatGuestServiceLIZ3 == null) {
                    return;
                }
                iVoiceChatGuestServiceLIZ3.disconnect(203, false, true, true, null);
            }
        }
    }
}
