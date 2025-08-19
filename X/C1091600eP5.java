package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0eP5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1091600eP5 {
    public static final String LIZJ(Aweme aweme, String type) {
        String aid;
        Intrinsics.checkNotNullParameter(type, "type");
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        if (StringExtKt.isNotNullOrEmpty(aid)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(aid);
            sb.append(type);
            return StringBuilderCache.release(sb);
        }
        int iIdentityHashCode = System.identityHashCode(aweme);
        if (iIdentityHashCode == 0) {
            return null;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(iIdentityHashCode);
        sb2.append(type);
        return StringBuilderCache.release(sb2);
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x004d  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0058  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00a4  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00b0  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00ce  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00d1  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00d5  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00d7  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00d9  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void LIZIZ(com.ss.android.ugc.aweme.app.event.EventMapBuilder r5, com.ss.android.ugc.aweme.feed.long_press_panel.model.LongPressPanelParams r6) {
        /*
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            java.lang.String r0 = "longPressPanelParams"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            android.os.Bundle r1 = r6.getExtras()
            r2 = 1
            r4 = 0
            if (r1 == 0) goto L35
            java.lang.String r0 = "is_from_photo_detail"
            java.lang.Object r1 = r1.get(r0)
            java.lang.Integer r0 = java.lang.Integer.valueOf(r2)
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L35
            X.0dmC r1 = X.InterfaceC1067480dmB.h1
            X.0dm8 r0 = r6.u
            r1.getClass()
            X.0dm8 r1 = X.C1067490dmC.LIZJ(r0)
            java.util.List r0 = kotlin.collections.CollectionsKt.emptyList()
            X.C1068800doJ.LJFF(r5, r1, r0)
            return
        L35:
            X.0tB6 r0 = r6.LIZLLL()
            r2 = 0
            if (r0 == 0) goto Ldc
            com.ss.android.ugc.aweme.feed.param.FeedParam r3 = r0.getFeedParamP()
            if (r3 == 0) goto Ldd
            java.lang.String r1 = r3.getFromGroupId()
        L46:
            java.lang.String r0 = "rec_from_group_id"
            r5.appendParam(r0, r1)
            if (r3 == 0) goto Ld9
            java.lang.String r1 = r3.getProcessId()
        L51:
            java.lang.String r0 = "process_id"
            r5.appendParam(r0, r1)
            if (r3 == 0) goto Ld7
            java.lang.String r1 = r3.getAid()
        L5c:
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r6.getAweme()
            if (r0 == 0) goto Ld5
            java.lang.String r0 = r0.getAid()
        L66:
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            java.lang.String r0 = "is_outer"
            r5.appendParam(r0, r1)
            if (r1 != 0) goto L7c
            if (r3 == 0) goto Ld3
            java.lang.String r1 = r3.getAid()
        L77:
            java.lang.String r0 = "from_gid"
            r5.appendParam(r0, r1)
        L7c:
            java.lang.String r1 = "recommend_rank"
            if (r3 == 0) goto Ld1
            java.util.HashMap<java.lang.String, java.lang.String> r0 = r3.extra
            if (r0 == 0) goto Ld1
            java.lang.Object r0 = r0.get(r1)
            java.lang.String r0 = (java.lang.String) r0
        L8a:
            r5.appendParam(r1, r0)
            X.08j8<X.19e5> r1 = r6.C
            boolean r0 = r1 instanceof com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel
            if (r0 == 0) goto L9b
            com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel r1 = (com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel) r1
            if (r1 == 0) goto L9b
            int r4 = r1.getCurrentIndexP()
        L9b:
            int r1 = r4 + 1
            java.lang.String r0 = "item_rank"
            r5.appendParam(r0, r1)
            if (r3 == 0) goto La8
            java.lang.String r2 = r3.getAwemeType()
        La8:
            java.lang.String r0 = "68"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r2, r0)
            if (r0 == 0) goto Lce
            java.lang.String r1 = "2"
        Lb2:
            java.lang.String r0 = "flow_type"
            r5.appendParam(r0, r1)
            java.lang.String r1 = r6.d
            java.lang.String r0 = "previous_page"
            r5.appendParam(r0, r1)
            com.ss.android.ugc.aweme.sharer.ui.SharePackage r0 = r6.y
            android.os.Bundle r0 = r0.getExtras()
            java.lang.String r1 = "schema_type"
            int r0 = r0.getInt(r1)
            r5.appendParam(r1, r0)
            return
        Lce:
            java.lang.String r1 = "1"
            goto Lb2
        Ld1:
            r0 = r2
            goto L8a
        Ld3:
            r1 = r2
            goto L77
        Ld5:
            r0 = r2
            goto L66
        Ld7:
            r1 = r2
            goto L5c
        Ld9:
            r1 = r2
            goto L51
        Ldc:
            r3 = r2
        Ldd:
            r1 = r2
            goto L46
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1091600eP5.LIZIZ(com.ss.android.ugc.aweme.app.event.EventMapBuilder, com.ss.android.ugc.aweme.feed.long_press_panel.model.LongPressPanelParams):void");
    }

    public static final void LIZ(C03B7 c03b7, FeedParam feedParam, Aweme aweme, IFeedViewHolder viewHolder) {
        String aid;
        int iLJIJ;
        String str;
        Intrinsics.checkNotNullParameter(c03b7, "<this>");
        Intrinsics.checkNotNullParameter(feedParam, "feedParam");
        Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
        c03b7.LIZJ(1, "recommend_if_internal", false, "default");
        c03b7.LIZJ(feedParam.getFromGroupId(), "rec_from_group_id", false, "default");
        c03b7.LIZJ(feedParam.getProcessId(), "process_id", false, "default");
        String aid2 = feedParam.getAid();
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        boolean zAreEqual = Intrinsics.areEqual(aid2, aid);
        c03b7.LIZJ(Integer.valueOf(zAreEqual ? 1 : 0), "is_outer", false, "default");
        if (!zAreEqual) {
            c03b7.LIZJ(feedParam.getAid(), "from_gid", false, "default");
        }
        c03b7.LIZJ(feedParam.extra.get("recommend_rank"), "recommend_rank", false, "default");
        VideoItemParams videoItemParams = viewHolder.getVideoItemParams();
        if (videoItemParams != null) {
            iLJIJ = videoItemParams.LJIJ();
        } else {
            iLJIJ = 0;
        }
        c03b7.LIZJ(Integer.valueOf(iLJIJ + 1), "item_rank", false, "default");
        if (Intrinsics.areEqual(feedParam.getAwemeType(), "68")) {
            str = "2";
        } else {
            str = ProfileManager.VERSION;
        }
        c03b7.LIZJ(str, "flow_type", false, "default");
        c03b7.LIZJ(feedParam.getPreviousPage(), "previous_page", false, "default");
        c03b7.LIZJ(feedParam.extra.get("from_group_if_ad"), "from_group_if_ad", false, "default");
        c03b7.LIZJ(feedParam.extra.get("enter_panel_action"), "dual_scene_enter_method", false, "default");
        c03b7.LIZJ(feedParam.extra.get("key_word"), "key_word", false, "default");
        c03b7.LIZJ(feedParam.extra.get("key_word_num"), "key_word_num", false, "default");
    }
}
