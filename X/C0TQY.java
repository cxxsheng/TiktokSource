package X;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import androidx.core.content.ContextCompat;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.creation.ComposerExt;
import com.ss.android.ugc.aweme.familiar.EditNextBtnConfig;
import com.ss.android.ugc.aweme.familiar.QuickPublishBtnConfig;
import com.ss.android.ugc.aweme.familiar.ShareBtnConfig;
import com.ss.android.ugc.aweme.services.composer.common.Creation;
import com.ss.android.ugc.aweme.setting.performance.CreationEditQuickPublishNew;
import com.ss.android.ugc.aweme.setting.performance.CreationEditQuickPublishText;
import com.ss.android.ugc.aweme.setting.performance.StoryPublishButtonText;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditContextModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditReportModel;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationStoryPublishExtKt;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.shortvideo.redpacket.RedPacketSettings;
import com.ss.android.ugc.aweme.utils.FriendsDailyUtils;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import com.ss.ugc.aweme.EditorBottomConfig;
import com.ss.ugc.aweme.EditorComposer;
import com.ss.ugc.aweme.commerce.CommerceModel;
import com.ss.ugc.aweme.commerce.NearbyModel;
import com.ss.ugc.aweme.creation.publish.Anchor;
import com.ss.ugc.aweme.creation.publish.PublishComposer;
import com.ss.ugc.aweme.social.SocialData;
import java.util.ArrayList;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS316S0000000_18;
import kotlin.jvm.internal.ALambdaS0S0202200_9;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0TQY, reason: invalid class name */
/* loaded from: classes11.dex */
public final class C0TQY {
    public static final boolean LIZLLL(CreationData creationData) {
        boolean zLJIIIIZZ;
        Intrinsics.checkNotNullParameter(creationData, "creationData");
        if (CreationReviewerExtKt.LLLZZ(creationData)) {
            return false;
        }
        if (!C750690TQa.LIZ()) {
            return true;
        }
        if (CreationEditQuickPublishNew.LIZ()) {
            zLJIIIIZZ = CreationStoryPublishExtKt.LIZ(creationData, true);
        } else {
            zLJIIIIZZ = LJIIIIZZ(creationData, AFLambdaS316S0000000_18.get$arr$(534));
        }
        if (!C750690TQa.LIZIZ()) {
            return false;
        }
        if (!zLJIIIIZZ && !LJII(creationData)) {
            return false;
        }
        return true;
    }

    public static final boolean LJI(CreationData creationData) {
        boolean zLJIIIIZZ;
        ShareBtnConfig shareBtnConfig;
        Integer visibility;
        Intrinsics.checkNotNullParameter(creationData, "creationData");
        if (CreationEditQuickPublishNew.LIZ()) {
            zLJIIIIZZ = CreationStoryPublishExtKt.LIZ(creationData, true);
        } else {
            zLJIIIIZZ = LJIIIIZZ(creationData, AFLambdaS316S0000000_18.get$arr$(534));
        }
        FriendsDailyUtils.INSTANCE.getClass();
        if (FriendsDailyUtils.LIZ()) {
            if (zLJIIIIZZ) {
                return false;
            }
        } else {
            if (!zLJIIIIZZ) {
            }
            return true;
        }
        if (CreationReviewerExtKt.LLJL(creationData) || CreationReviewerExtKt.LLLZZ(creationData) || ((shareBtnConfig = creationData.getUiConfigData().getShareBtnConfig()) != null && (visibility = shareBtnConfig.getVisibility()) != null && visibility.intValue() == 8)) {
            return true;
        }
        return false;
    }

    public static final String LIZIZ(CreationData creationData) {
        String text;
        String text2;
        Intrinsics.checkNotNullParameter(creationData, "creationData");
        QuickPublishBtnConfig quickPublishBtnConfig = creationData.getUiConfigData().getQuickPublishBtnConfig();
        if (quickPublishBtnConfig != null && (text = quickPublishBtnConfig.getText()) != null && text.length() > 0) {
            QuickPublishBtnConfig quickPublishBtnConfig2 = creationData.getUiConfigData().getQuickPublishBtnConfig();
            if (quickPublishBtnConfig2 == null || (text2 = quickPublishBtnConfig2.getText()) == null) {
                return StoryPublishButtonText.LIZ();
            }
            return text2;
        }
        if (CreationReviewerExtKt.LLLZZ(creationData)) {
            return RedPacketSettings.LIZ().getEditText();
        }
        if (CreationReviewerExtKt.LLLZLL(creationData)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(C817760Vvn.LJFF(R.string.__res_0x7f11330a));
            sb.append(CreationEditQuickPublishText.INSTANCE.value());
            return StringBuilderCache.release(sb);
        }
        if (CreationReviewerExtKt.LLJL(creationData) && !creationData.fromDraft()) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(C817760Vvn.LJFF(R.string.__res_0x7f11083e));
            sb2.append(CreationEditQuickPublishText.INSTANCE.value());
            return StringBuilderCache.release(sb2);
        }
        if (CreationReviewerExtKt.LLZLLLL(creationData) && !creationData.fromDraft()) {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append(C817760Vvn.LJFF(R.string.__res_0x7f118755));
            sb3.append(CreationEditQuickPublishText.INSTANCE.value());
            return StringBuilderCache.release(sb3);
        }
        if (!CreationReviewerExtKt.l(creationData) && creationData.getSocialData().getExtraSocialExpressType() != 5) {
            return StoryPublishButtonText.LIZ();
        }
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append(C817760Vvn.LJFF(R.string.__res_0x7f11330a));
        sb4.append(CreationEditQuickPublishText.INSTANCE.value());
        return StringBuilderCache.release(sb4);
    }

    public static final boolean LJII(CreationData creationData) {
        Integer visibility;
        Intrinsics.checkNotNullParameter(creationData, "creationData");
        EditContextModel editContextModel = creationData.getEditContextModel();
        if ((editContextModel != null && editContextModel.getEditPageBottomButtonStyle() == 1 && !CreationReviewerExtKt.m(creationData)) || CreationReviewerExtKt.LLLZZ(creationData) || CreationReviewerExtKt.LLZLL(creationData) || CreationReviewerExtKt.LLJL(creationData) || CreationReviewerExtKt.LLJLL(creationData) || Intrinsics.areEqual(creationData.getPassThroughData().getPlusIconType(), "fast_story_trigger")) {
            return true;
        }
        EditNextBtnConfig nextBtnConfig = creationData.getUiConfigData().getNextBtnConfig();
        if (nextBtnConfig != null && (visibility = nextBtnConfig.getVisibility()) != null && visibility.intValue() == 8) {
            return true;
        }
        String shootWay = creationData.getEditReportModel().getShootWay();
        if (!Intrinsics.areEqual(shootWay, "fast_shoot_label") && !Intrinsics.areEqual(shootWay, "fast_folder_finish") && !Intrinsics.areEqual(shootWay, "fast_shoot_publish") && !Intrinsics.areEqual(shootWay, "fast_shoot_start") && !Intrinsics.areEqual(shootWay, "fast_shoot_more") && !Intrinsics.areEqual(shootWay, "fast_shoot_again") && !Intrinsics.areEqual(shootWay, "fast_record_day") && ((!Intrinsics.areEqual(shootWay, "diary_shoot") || C2268221DjV.LIZ().LIZLLL().LIZ()) && (!Intrinsics.areEqual(creationData.getEditReportModel().getShootWay(), "mask_story") || creationData.fromDraft()))) {
            return false;
        }
        return true;
    }

    public static final Drawable LIZ(CreationData creationData, Context context) {
        Intrinsics.checkNotNullParameter(creationData, "creationData");
        Intrinsics.checkNotNullParameter(context, "context");
        if (LJII(creationData)) {
            return ContextCompat.getDrawable(context, R.drawable.__res_0x7f08059d);
        }
        return ContextCompat.getDrawable(context, R.drawable.__res_0x7f080598);
    }

    public static final int LIZJ(CreationData creationData, Context context) {
        Intrinsics.checkNotNullParameter(creationData, "creationData");
        Intrinsics.checkNotNullParameter(context, "context");
        if (LJII(creationData)) {
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.TextReverse);
        }
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f061be9);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v46, types: [T, java.lang.Boolean] */
    public static final boolean LJIIIIZZ(CreationData creationData, Function0<Boolean> lastDraftState) {
        String defaultCircleId;
        PublishComposer publish;
        Anchor anchor;
        com.ss.ugc.aweme.commerce.Anchor nonCommerceAnchor;
        int iHashCode;
        EditorComposer infiniEditor;
        EditorBottomConfig bottomConfig;
        Integer visibility;
        Intrinsics.checkNotNullParameter(creationData, "creationData");
        Intrinsics.checkNotNullParameter(lastDraftState, "lastDraftState");
        FriendsDailyUtils.INSTANCE.getClass();
        if (FriendsDailyUtils.LIZ()) {
            return true;
        }
        QuickPublishBtnConfig quickPublishBtnConfig = creationData.getUiConfigData().getQuickPublishBtnConfig();
        if (quickPublishBtnConfig != null && (visibility = quickPublishBtnConfig.getVisibility()) != null && visibility.intValue() == 8) {
            return true;
        }
        Creation creation = creationData.getCreation();
        if (creation != null && (infiniEditor = creation.getInfiniEditor()) != null && (bottomConfig = infiniEditor.getBottomConfig()) != null && Intrinsics.areEqual(bottomConfig.getDisableQuickPublish(), Boolean.TRUE)) {
            return true;
        }
        String shootWay = creationData.getEditReportModel().getShootWay();
        if ((shootWay != null && ((iHashCode = shootWay.hashCode()) == -1969828485 ? shootWay.equals("commerce_share") : !(iHashCode == -1074483953 ? !shootWay.equals("comment_success_page_commerce_share") : !(iHashCode == 953270275 && shootWay.equals("others_share"))))) || Intrinsics.areEqual(creationData.getEditReportModel().getShootEnterFrom(), "ecommerce_list_h5_share") || CreationReviewerExtKt.LLLZZ(creationData)) {
            return false;
        }
        EditReportModel editReportModel = creationData.getEditReportModel();
        if (editReportModel != null && (nonCommerceAnchor = editReportModel.getNonCommerceAnchor()) != null && nonCommerceAnchor.getType() == 13009) {
            return true;
        }
        EditContextModel editContextModel = creationData.getEditContextModel();
        if (editContextModel != null && editContextModel.getEditPageBottomButtonStyle() == 2) {
            return true;
        }
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = Boolean.FALSE;
        }
        if (((Boolean) callScope.getCallResult().value).booleanValue() || C701690RXo.LJ().LIZLLL != null || creationData.isDynamicRecorder() || C017S.LIZ(creationData.getEditReportModel().getShootWay()) || creationData.getMiddleVideoModel().isFromAppletPublish()) {
            return true;
        }
        NearbyModel nearbyModel = creationData.nearbyModel;
        if (nearbyModel != null) {
            defaultCircleId = nearbyModel.getDefaultCircleId();
        } else {
            defaultCircleId = null;
        }
        if (!TextUtils.isEmpty(defaultCircleId)) {
            return true;
        }
        Creation creation2 = creationData.getCreation();
        if (creation2 != null && (publish = creation2.getPublish()) != null && (anchor = publish.getAnchor()) != null && anchor.isCommerceAnchor()) {
            new CommerceModel(null, null, null, null, 0L, null, null, null, null, null, null, null, null, null, null, null, null, null, false, null, false, null, null, null, new ArrayList(), false, false, null, null, null, null).setAnchor(ComposerExt.LJFF(anchor));
            if (!C2268221DjV.LIZ().getCommerceService().checkNoCommerceData(r6)) {
                return true;
            }
        }
        if (!C2268221DjV.LIZ().getCommerceService().checkNoCommerceData(creationData.getCommerceModel()) && !lastDraftState.invoke().booleanValue()) {
            return true;
        }
        return false;
    }

    public static final long LJ(int i, int i2, CreationData creationData, long j) {
        Integer numValueOf;
        Intrinsics.checkNotNullParameter(creationData, "creationData");
        long jCurrentTimeMillis = System.currentTimeMillis();
        SocialData socialData = creationData.getSocialData();
        if (socialData != null) {
            numValueOf = Integer.valueOf(socialData.getExtraSocialExpressType());
        } else {
            numValueOf = null;
        }
        CreativeMonitorExperiment.LJII("quick_publish_btn_click", new ALambdaS0S0202200_9(creationData, i, jCurrentTimeMillis, j, i2, numValueOf, 1));
        return jCurrentTimeMillis;
    }
}
