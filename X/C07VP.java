package X;

import android.app.Activity;
import android.view.Window;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.pay.PaidLiveData;
import com.bytedance.android.livesdkapi.depend.model.live.pay.TicketData;
import com.bytedance.android.livesdkapi.depend.model.live.pay.main.IMainPaidLiveData;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.live.LiveOuterService;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.07VP, reason: invalid class name */
/* loaded from: classes34.dex */
public final class C07VP {
    public static final Set<Long> LIZ = new LinkedHashSet();

    public static boolean LIZJ(Room room) {
        PaidLiveData paidLiveData;
        IMainPaidLiveData iMainPaidLiveData;
        if (room == null || !room.isPaidRoom() || ((paidLiveData = room.paidLiveData) != null && paidLiveData.viewRight != 0 && (iMainPaidLiveData = (IMainPaidLiveData) paidLiveData.castToOrNull(IMainPaidLiveData.class)) != null && iMainPaidLiveData.getDelivery() == 1)) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x0084  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.util.HashMap LIZIZ(com.bytedance.android.livesdkapi.depend.model.live.pay.PaidLiveData r7, java.lang.Boolean r8) {
        /*
            r0 = 5
            kotlin.Pair[] r2 = new kotlin.Pair[r0]
            r6 = 1
            r3 = 0
            if (r7 == 0) goto L8b
            int r0 = r7.paidType
            if (r0 != r6) goto L8b
            r0 = 1
        Lc:
            java.lang.String r5 = "1"
            java.lang.String r4 = "0"
            if (r0 == 0) goto L89
            r1 = r5
        L13:
            java.lang.String r0 = "is_paidlive"
            kotlin.Pair r0 = kotlin.TuplesKt.to(r0, r1)
            r2[r3] = r0
            r3 = 0
            if (r7 == 0) goto L87
            java.util.Map r1 = r7.getPrivilegeInfo()
            if (r1 == 0) goto L87
            java.lang.String r0 = "101"
            java.lang.Object r0 = r1.get(r0)
            if (r0 == 0) goto L87
        L2c:
            java.lang.String r0 = "is_member_live"
            kotlin.Pair r0 = kotlin.TuplesKt.to(r0, r5)
            r2[r6] = r0
            if (r7 == 0) goto L84
            int r1 = r7.viewRight
            r0 = 9
            if (r1 != r0) goto L72
            java.lang.String r1 = "vmember"
        L3e:
            java.lang.String r0 = "watch_paidlive_status"
            kotlin.Pair r1 = kotlin.TuplesKt.to(r0, r1)
            r0 = 2
            r2[r0] = r1
            if (r7 == 0) goto L4f
            java.lang.String r1 = r7.getSubscribeRoomWatchStatus()
            if (r1 != 0) goto L51
        L4f:
            java.lang.String r1 = ""
        L51:
            java.lang.String r0 = "watch_member_live_status"
            kotlin.Pair r1 = kotlin.TuplesKt.to(r0, r1)
            r0 = 3
            r2[r0] = r1
            if (r7 == 0) goto L60
            java.lang.Long r3 = r7.mo328getMaxViewDuration()
        L60:
            java.lang.String r1 = java.lang.String.valueOf(r3)
            java.lang.String r0 = "try_duration"
            kotlin.Pair r1 = kotlin.TuplesKt.to(r0, r1)
            r0 = 4
            r2[r0] = r1
            java.util.HashMap r0 = kotlin.collections.MapsKt.hashMapOf(r2)
            return r0
        L72:
            int r0 = r7.viewRight
            if (r0 != 0) goto L84
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r8, r0)
            if (r0 != 0) goto L81
            java.lang.String r1 = "try"
            goto L3e
        L81:
            java.lang.String r1 = "try_end"
            goto L3e
        L84:
            java.lang.String r1 = "regular"
            goto L3e
        L87:
            r5 = r4
            goto L2c
        L89:
            r1 = r4
            goto L13
        L8b:
            r0 = 0
            goto Lc
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C07VP.LIZIZ(com.bytedance.android.livesdkapi.depend.model.live.pay.PaidLiveData, java.lang.Boolean):java.util.HashMap");
    }

    public static void LIZ(long j, PaidLiveData paidLiveData, boolean z, Activity activity) {
        Integer numValueOf;
        Window window;
        Window window2;
        TicketData ticketSession;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("isPaidLive ");
        Long lValueOf = null;
        if (paidLiveData != null) {
            numValueOf = Integer.valueOf(paidLiveData.paidType);
        } else {
            numValueOf = null;
        }
        sb.append(numValueOf);
        C1EWD.LIZJ(3, "PaidLiveUtils", StringBuilderCache.release(sb));
        if (paidLiveData != null && paidLiveData.paidType == 1) {
            boolean zAreEqual = Intrinsics.areEqual(LiveOuterService.LLLLLLIL().getLive().getLiveSettingValue("live_vs_paidLive_ban_screenRecord", Boolean.FALSE), Boolean.TRUE);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("changeRecordingStatus in feed: forbid ");
            sb2.append(z);
            sb2.append(",  ticket id ");
            IMainPaidLiveData iMainPaidLiveData = (IMainPaidLiveData) paidLiveData.castToOrNull(IMainPaidLiveData.class);
            if (iMainPaidLiveData != null && (ticketSession = iMainPaidLiveData.getTicketSession()) != null) {
                lValueOf = Long.valueOf(ticketSession.ticketId);
            }
            sb2.append(lValueOf);
            sb2.append(",  setting ");
            sb2.append(zAreEqual);
            C1EWD.LIZJ(3, "PaidLiveUtils", StringBuilderCache.release(sb2));
            if (z && zAreEqual) {
                if (activity != null && (window2 = activity.getWindow()) != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setFlags(window2, 8192, 8192);
                }
                LIZ.add(Long.valueOf(j));
                return;
            }
            Set<Long> set = LIZ;
            set.remove(Long.valueOf(j));
            if (!set.isEmpty() || activity == null || (window = activity.getWindow()) == null) {
                return;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_clearFlags(window, 8192);
        }
    }
}
