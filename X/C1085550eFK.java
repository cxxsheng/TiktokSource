package X;

import android.content.Context;
import android.text.TextUtils;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventJsonBuilder;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeStatus;
import com.ss.android.ugc.aweme.feed.model.FeedSelfseeNoticeModel;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0eFK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1085550eFK {
    public static final boolean LIZJ(Context context, Aweme mAweme) {
        Intrinsics.checkNotNullParameter(mAweme, "mAweme");
        Intrinsics.checkNotNullParameter(context, "context");
        if (mAweme.getShareInfo() == null) {
            DmtToast.makeNegativeToast(context, R.string.__res_0x7f11622c).show();
            return true;
        }
        AwemeStatus status = mAweme.getStatus();
        if (status != null && status.isDelete()) {
            DmtToast.makeNeutralToast(context, R.string.__res_0x7f11b6e3).show();
            return true;
        }
        return false;
    }

    public static final boolean LIZIZ(Context context, Aweme aweme, boolean z) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (aweme == null) {
            return false;
        }
        AwemeStatus status = aweme.getStatus();
        if (status == null || status.isAllowShare()) {
            return true;
        }
        C1016840cSV c1016840cSV = new C1016840cSV(context, aweme.getAid());
        c1016840cSV.bindModel(new FeedSelfseeNoticeModel());
        c1016840cSV.c = z;
        c1016840cSV.sendRequest(aweme.getAid());
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x00d8  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void LIZLLL(android.app.Activity r12, java.lang.String r13, com.ss.android.ugc.aweme.feed.model.Aweme r14, final X.C1085500eFF r15) {
        /*
            java.lang.String r0 = "activity"
            r3 = r12
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
            java.lang.String r0 = "enterFrom"
            r11 = r13
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r11, r0)
            java.lang.String r0 = "aweme"
            r9 = r14
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
            boolean r0 = r3.isFinishing()
            if (r0 != 0) goto Ld0
            long r4 = r9.getStarAtlasOrderId()
            r1 = 0
            int r0 = (r4 > r1 ? 1 : (r4 == r1 ? 0 : -1))
            r14 = 0
            r10 = r15
            if (r0 <= 0) goto L4f
            boolean r0 = X.C1079460e5V.LIZ(r9)
            if (r0 != 0) goto L4f
            com.bytedance.ies.dmt.ui.dialog.DmtDialog$Builder r2 = new com.bytedance.ies.dmt.ui.dialog.DmtDialog$Builder
            r2.<init>(r3)
            r0 = 2131829528(0x7f112318, float:1.9292028E38)
            r2.setMessage(r0)
            r0 = 2131823818(0x7f110cca, float:1.9280446E38)
            r2.setNegativeButton(r0, r14)
            Y.ACListenerS106S0300000_24 r1 = new Y.ACListenerS106S0300000_24
            r0 = 1
            r1.<init>(r3, r10, r9, r0)
            r0 = 2131829526(0x7f112316, float:1.9292024E38)
            r2.setPositiveButton(r0, r1)
            com.bytedance.ies.dmt.ui.dialog.DmtDialog r0 = r2.create()
            r0.showDefaultDialog()
            return
        L4f:
            com.ss.android.ugc.aweme.share.improve.ui.BottomSheetDeleteDialog r8 = new com.ss.android.ugc.aweme.share.improve.ui.BottomSheetDeleteDialog
            r7 = 2
            r8.<init>(r3, r14)
            Y.ADListenerS710S0100000_24 r1 = new Y.ADListenerS710S0100000_24
            r0 = 11
            r1.<init>(r10, r0)
            com.GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_setOnDismissListener_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_setOnDismissListener(r8, r1)
            X.0eFJ r0 = new X.0eFJ
            r0.<init>()
            r8.setOnShowListener(r0)
            kotlin.jvm.internal.Ref$BooleanRef r12 = new kotlin.jvm.internal.Ref$BooleanRef
            r12.<init>()
            boolean r0 = r9.isForwardAweme()
            r6 = 1
            r5 = 0
            if (r0 != 0) goto Ld8
            com.ss.android.ugc.aweme.privacy.service.PrivacyPermissionService r0 = com.ss.android.ugc.aweme.privacy.service.PrivacyPermissionService.LIZIZ
            boolean r0 = r0.LIZ(r9)
            if (r0 != 0) goto Ld8
            boolean r0 = X.C21629519e6.LJIJI(r9)
            if (r0 != 0) goto Ld8
            X.1Dq3 r1 = X.C2272281Dq3.LIZIZ
            boolean r0 = r1.LIZJ(r9)
            if (r0 != 0) goto Ld8
            boolean r0 = r1.LJFF(r9)
            if (r0 != 0) goto Ld8
            r0 = 1
        L91:
            r12.element = r0
            kotlin.jvm.internal.Ref$BooleanRef r13 = new kotlin.jvm.internal.Ref$BooleanRef
            r13.<init>()
            com.ss.android.ugc.aweme.feed.model.AwemeStatus r0 = r9.getStatus()
            if (r0 == 0) goto Ld6
            com.ss.ugc.aweme.EditAwemeBarInfo r0 = r0.awemeEditInfo
            if (r0 == 0) goto Ld6
            int r4 = r0.buttonStatus
        La4:
            X.0eFL r0 = X.C1085560eFL.LIZ
            r0.getClass()
            com.bytedance.ies.abmock.ABManager r3 = com.bytedance.ies.abmock.ABManager.getInstance()
            r2 = 31744(0x7c00, float:4.4483E-41)
            r1 = 3
            java.lang.String r0 = "tools_reedit_publish_video_style"
            int r0 = r3.getIntValue(r6, r0, r2, r1)
            if (r0 == r6) goto Ld1
            if (r0 != r7) goto Lc0
            if (r4 != 0) goto Lc0
            r13.element = r6
            r12.element = r5
        Lc0:
            kotlinx.coroutines.GlobalScope r0 = kotlinx.coroutines.GlobalScope.INSTANCE
            kotlinx.coroutines.android.HandlerDispatcher r1 = X.C0MDN.LIZ
            com.ss.android.ugc.aweme.share.improve.action.ShareActionHelperKt$showDeleteConfirmDialogWithPrivacy$1 r7 = new com.ss.android.ugc.aweme.share.improve.action.ShareActionHelperKt$showDeleteConfirmDialogWithPrivacy$1
            r7.<init>(r8, r9, r10, r11, r12, r13, r14)
            r4 = 2
            r2 = r14
            r3 = r7
            r5 = r14
            kotlinx.coroutines.BuildersKt.launch$default(r0, r1, r2, r3, r4, r5)
        Ld0:
            return
        Ld1:
            if (r4 != 0) goto Lc0
            r13.element = r6
            goto Lc0
        Ld6:
            r4 = -1
            goto La4
        Ld8:
            r0 = 0
            goto L91
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1085550eFK.LIZLLL(android.app.Activity, java.lang.String, com.ss.android.ugc.aweme.feed.model.Aweme, X.0eFF):void");
    }

    public static final EventJsonBuilder LIZ(Aweme aweme, String eventType, Integer num, String forwardPageType, boolean z) {
        String str;
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        Intrinsics.checkNotNullParameter(forwardPageType, "forwardPageType");
        EventJsonBuilder eventJsonBuilder = new EventJsonBuilder();
        eventJsonBuilder.addValuePair("author_id", C16EO.LIZJ(aweme));
        eventJsonBuilder.addValuePair("content_type", C16EO.LJIIIIZZ(aweme));
        eventJsonBuilder.addValuePair("aweme_type", Integer.valueOf(aweme.getAwemeType()));
        int intValue = ABManager.getInstance().getIntValue(true, "share_button_style", 31744, 0);
        if (intValue != 1) {
            if (intValue != 2) {
                if (intValue != 3) {
                    str = "";
                } else {
                    str = "num";
                }
            } else {
                str = "text";
            }
        } else {
            str = "plain";
        }
        eventJsonBuilder.addValuePair("style", str);
        eventJsonBuilder.addValuePair("share_mode", "normal_share");
        eventJsonBuilder.addValuePair("is_photo", C16EO.LJIILLIIL(aweme));
        if (num != null) {
            eventJsonBuilder.addValuePair("request_id", C16EO.LJJIIZ(num.intValue(), aweme));
        }
        eventJsonBuilder.addValuePair("enter_from", eventType);
        if (!TextUtils.isEmpty(C16EO.LJJIFFI(aweme))) {
            eventJsonBuilder.addValuePair("poi_id", C16EO.LJJIFFI(aweme));
        }
        if (C16EO.LJJJJJ(eventType)) {
            eventJsonBuilder.addValuePair("city_info", C16EO.LJI());
            eventJsonBuilder.addValuePair("distance_info", C16EO.LJIIIZ(aweme));
            eventJsonBuilder.addValuePair("poi_type", C16EO.LJJII(aweme));
            eventJsonBuilder.addValuePair("poi_channel", "");
        }
        if (z) {
            Intrinsics.checkNotNull(eventJsonBuilder);
            return eventJsonBuilder;
        }
        EventJsonBuilder eventJsonBuilderLIZLLL = C1093580eSH.LIZIZ.LJFF().LIZLLL(eventJsonBuilder, aweme, forwardPageType);
        Intrinsics.checkNotNullExpressionValue(eventJsonBuilderLIZLLL, "appendForwardTypeV1Params(...)");
        return eventJsonBuilderLIZLLL;
    }
}
