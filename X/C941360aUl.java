package X;

import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.lvideo.EntItemStruct;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0aUl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C941360aUl {
    public static final /* synthetic */ int LIZ = 0;

    /* JADX WARN: Removed duplicated region for block: B:32:0x008a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.util.HashMap LIZIZ(com.bytedance.android.livesdkapi.depend.model.live.Room r4) {
        /*
            java.util.HashMap r3 = new java.util.HashMap
            r3.<init>()
            if (r4 == 0) goto L82
            long r0 = r4.getId()
            java.lang.String r1 = java.lang.String.valueOf(r0)
            java.lang.String r0 = "room_id"
            r3.put(r0, r1)
            java.lang.String r1 = "anchor_id"
            java.lang.String r0 = r4.getOwnerUserIdString()
            r3.put(r1, r0)
            r2 = 0
            java.util.Map r0 = X.C930890aDs.LIZJ(r4, r2)
            if (r0 == 0) goto L27
            r3.putAll(r0)
        L27:
            boolean r0 = r4.isPaidRoom()
            if (r0 == 0) goto L77
            java.lang.String r1 = "is_paidlive"
            java.lang.String r0 = "1"
            r3.put(r1, r0)
            com.bytedance.android.livesdkapi.depend.model.live.pay.PaidLiveData r0 = r4.paidLiveData
            if (r0 == 0) goto L46
            com.bytedance.android.livesdkapi.depend.model.live.pay.ITicketData r0 = r0.getTicketSession()
            if (r0 == 0) goto L46
            long r0 = r0.getTicketId()
            java.lang.Long r2 = java.lang.Long.valueOf(r0)
        L46:
            java.lang.String r1 = java.lang.String.valueOf(r2)
            java.lang.String r0 = "ticket_id"
            r3.put(r0, r1)
            com.bytedance.android.livesdkapi.depend.model.live.pay.PaidLiveData r0 = r4.paidLiveData
            if (r0 == 0) goto L5f
            com.bytedance.android.livesdkapi.depend.model.live.pay.ITicketData r0 = r0.getTicketSession()
            if (r0 == 0) goto L5f
            java.lang.String r1 = r0.getTicketCategoryLogStr()
            if (r1 != 0) goto L61
        L5f:
            java.lang.String r1 = ""
        L61:
            java.lang.String r0 = "ticket_type"
            r3.put(r0, r1)
            com.bytedance.android.livesdkapi.depend.model.live.pay.PaidLiveData r2 = r4.paidLiveData
            if (r2 == 0) goto L8a
            int r1 = r2.viewRight
            r0 = 9
            if (r1 != r0) goto L83
            java.lang.String r1 = "vmember"
        L72:
            java.lang.String r0 = "watch_paidlive_status"
            r3.put(r0, r1)
        L77:
            int r0 = r4.visibilityRange
            java.lang.String r1 = "visibility_range"
            java.lang.String r0 = java.lang.String.valueOf(r0)
            r3.put(r1, r0)
        L82:
            return r3
        L83:
            int r0 = r2.viewRight
            if (r0 != 0) goto L8a
            java.lang.String r1 = "try"
            goto L72
        L8a:
            java.lang.String r1 = "regular"
            goto L72
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C941360aUl.LIZIZ(com.bytedance.android.livesdkapi.depend.model.live.Room):java.util.HashMap");
    }

    /* JADX WARN: Removed duplicated region for block: B:45:0x00c6  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00d3  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00d9  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.util.HashMap LIZJ(com.ss.android.ugc.aweme.feed.model.live.vs.Episode r6) {
        /*
            Method dump skipped, instructions count: 231
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C941360aUl.LIZJ(com.ss.android.ugc.aweme.feed.model.live.vs.Episode):java.util.HashMap");
    }

    /* JADX WARN: Code restructure failed: missing block: B:92:0x016a, code lost:
    
        r5 = r0;
     */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0129  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0133  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x014e  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x015a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.util.HashMap LIZ(com.ss.android.ugc.aweme.lvideo.EntItemStruct r17) {
        /*
            Method dump skipped, instructions count: 380
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C941360aUl.LIZ(com.ss.android.ugc.aweme.lvideo.EntItemStruct):java.util.HashMap");
    }

    public static void LJFF(Room room, String enterMethod) {
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        HashMap mapLIZIZ = LIZIZ(room);
        mapLIZIZ.put("enter_from_merge", "lvideo_page");
        mapLIZIZ.put("enter_method", enterMethod);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("livesdk_live_show", mapLIZIZ, "com.ss.android.ugc.aweme.lvtheater.LVTLiveMobExt", "com.ss.android.ugc.aweme.lvtheater.LVTLiveMobExt", "mobLivePreviewCardShow", "(Lcom/bytedance/android/livesdkapi/depend/model/live/Room;Ljava/lang/String;)V", "0");
    }

    public static void LIZLLL(EntItemStruct entItemStruct, int i, HashMap logParams) {
        Intrinsics.checkNotNullParameter(logParams, "logParams");
        HashMap map = new HashMap();
        map.putAll(LIZ(entItemStruct));
        map.putAll(logParams);
        map.put("rank", String.valueOf(i));
        TrackerAttributionWrapper.mobClickHelperOnEventV3("screenroom_content_card_click", map, "com.ss.android.ugc.aweme.lvtheater.LVTLiveMobExt", "com.ss.android.ugc.aweme.lvtheater.LVTLiveMobExt", "mobLVTLiveBusinessContentClick", "(Lcom/ss/android/ugc/aweme/lvideo/EntItemStruct;ILjava/util/HashMap;)V", "0");
    }

    public static void LJ(EntItemStruct entItemStruct, int i, HashMap logParams) {
        Intrinsics.checkNotNullParameter(logParams, "logParams");
        HashMap map = new HashMap();
        map.putAll(LIZ(entItemStruct));
        map.putAll(logParams);
        map.put("rank", String.valueOf(i));
        TrackerAttributionWrapper.mobClickHelperOnEventV3("screenroom_content_card_show", map, "com.ss.android.ugc.aweme.lvtheater.LVTLiveMobExt", "com.ss.android.ugc.aweme.lvtheater.LVTLiveMobExt", "mobLVTLiveBusinessContentShow", "(Lcom/ss/android/ugc/aweme/lvideo/EntItemStruct;ILjava/util/HashMap;)V", "0");
    }
}
