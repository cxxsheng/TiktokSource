package X;

import android.app.Activity;
import android.content.Context;
import android.widget.ImageView;
import android.widget.TextView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.toast.DuxToastCenterLocation;
import com.bytedance.dux.toast.DuxToastContent;
import com.bytedance.dux.toast.DuxToastV2;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.backflow.service.CommandServiceImpl;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeStatus;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.external.ui.VideoPublishConfig;
import com.ss.android.ugc.aweme.services.video.IAVPublishService;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import com.ss.android.ugc.aweme.sharer.ui.SheetAction;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallResult;
import com.ss.aweme.paas.CallScope;
import com.ss.ugc.aweme.EditAwemeBarInfo;
import com.ss.ugc.aweme.XiGuaBaseInfo;
import java.util.HashMap;
import kotlin.KotlinNothingValueException;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0eIv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1087780eIv implements SheetAction {
    public final Aweme a;

    @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
    public final boolean badge() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
    public final boolean dismissForDisableAction() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
    public final String key() {
        return "reedit";
    }

    @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
    public final int labelId() {
        return R.string.__res_0x7f11815f;
    }

    @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
    public final String labelText() {
        return "";
    }

    @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
    public final int thinIconId() {
        return iconId();
    }

    @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
    public final int iconId() {
        if (C1083510eC2.LIZ) {
            return R.drawable.__res_0x7f0859b9;
        }
        return R.drawable.__res_0x7f0859b8;
    }

    @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
    public final boolean enable() {
        EditAwemeBarInfo editAwemeBarInfo;
        String str = this.a.getUploadMiscInfoStruct().activityFeedJson;
        if (str != null) {
            try {
                JSONObject jSONObject = new JSONObject(str);
                if (jSONObject.has("editable")) {
                    if (!JSONObjectProtectorUtils.getBoolean(jSONObject, "editable")) {
                        return false;
                    }
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sha.imp.act1.EditAwemeAction", "ena", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult();
            AwemeStatus status = this.a.getStatus();
            if (status == null || (editAwemeBarInfo = status.awemeEditInfo) == null || editAwemeBarInfo.buttonStatus != 0) {
                return false;
            }
            return true;
        }
        callScope.getCallResult();
        throw new KotlinNothingValueException();
    }

    @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
    public final void setLabel(TextView textView) {
        C0M60.LIZ(this, textView);
    }

    @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
    public final void onFirstVisibleToUser(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
    public final void onIconViewAttachedToWindow(ImageView iconView) {
        Intrinsics.checkNotNullParameter(iconView, "iconView");
    }

    public C1087780eIv(Aweme aweme) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        this.a = aweme;
    }

    public final HashMap<String, Object> LIZ(SharePackage sharePackage) {
        HashMap<String, Object> map = new HashMap<>();
        map.put("schema_type", Integer.valueOf(CommandServiceImpl.LIZJ().LIZIZ(this.a)));
        String string = sharePackage.getExtras().getString("enter_from");
        Object obj = "";
        if (string == null) {
            string = "";
        }
        map.put("enter_from", string);
        map.put("object_id", sharePackage.getIdentifier());
        map.put("click_area", "reedit");
        map.put("user_id", PlatformAbility.LIZIZ.getAccount().getCurUserId());
        Object obj2 = sharePackage.getExtras().get("panel_name");
        if (obj2 != null) {
            obj = obj2;
        }
        map.put("panel_name", obj);
        return map;
    }

    /* JADX WARN: Type inference failed for: r0v7, types: [T, kotlin.Unit] */
    public final void LIZJ(Context context) {
        IAVPublishService iAVPublishServicePublishService;
        IExternalService orNull = IExternalService.Companion.getOrNull();
        if (orNull != null && (iAVPublishServicePublishService = orNull.publishService()) != null) {
            VideoPublishConfig.Builder builder = new VideoPublishConfig.Builder("");
            builder.shootWay("reedit");
            builder.enterFrom("share_panel");
            VideoPublishConfig videoPublishConfigBuild = builder.build();
            CallScope callScope = new CallScope();
            AwemePaasTargetUtilsKt.getCurrentAppTarget();
            if (!callScope.getHasMatched()) {
                callScope.getCallResult().value = Unit.INSTANCE;
            }
            callScope.getCallResult();
            iAVPublishServicePublishService.startEditAwemePublishPage(C1280360jJX.LIZIZ(context), videoPublishConfigBuild, this.a);
        }
    }

    /* JADX WARN: Type inference failed for: r0v13, types: [T, kotlin.Unit] */
    @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
    public final void execute(Context context, SharePackage sharePackage) {
        Aweme aweme;
        XiGuaBaseInfo xiGuaBaseInfo;
        String string;
        EditAwemeBarInfo editAwemeBarInfo;
        String str;
        EditAwemeBarInfo editAwemeBarInfo2;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", "share_panel");
        eventMapBuilderNewBuilder.appendParam("group_id", this.a.getAid());
        eventMapBuilderNewBuilder.appendParam("aweme_type", this.a.getAwemeType());
        TrackerAttributionWrapper.mobClickHelperOnEventV3("click_edit_title_again", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.share.improve.action.EditAwemeAction", "com.ss.android.ugc.aweme.share.improve.action.EditAwemeAction", "execute", "(Landroid/content/Context;Lcom/ss/android/ugc/aweme/sharer/ui/SharePackage;)V", "0");
        if (!enable()) {
            AwemeStatus status = this.a.getStatus();
            if (status != null && (editAwemeBarInfo = status.awemeEditInfo) != null && (str = editAwemeBarInfo.buttonToast) != null && str.length() != 0) {
                AwemeStatus status2 = this.a.getStatus();
                if (status2 == null || (editAwemeBarInfo2 = status2.awemeEditInfo) == null || (string = editAwemeBarInfo2.buttonToast) == null) {
                    string = "";
                }
            } else {
                string = context.getString(R.string.__res_0x7f11801c);
            }
            Intrinsics.checkNotNull(string);
            DuxToastV2 duxToastV2 = DuxToastV2.INSTANCE;
            Activity topActivity = ActivityStack.getTopActivity();
            Intrinsics.checkNotNullExpressionValue(topActivity, "getTopActivity(...)");
            duxToastV2.LJFF(topActivity, new DuxToastContent.DuxToastTextContent(string), null, new DuxToastCenterLocation(0, 0), 3000, true, false, false);
            return;
        }
        if (AccountProxyService.userService().getCurUser().canChangedXGPermission() && this.a.isVideoHorizontal() && !AccountProxyService.userService().getCurUser().isDxVisibleSetPermission() && (aweme = this.a) != null && (xiGuaBaseInfo = aweme.xiguaBaseInfo) != null && xiGuaBaseInfo.starAltarType == 1) {
            DuxToastV2 duxToastV22 = DuxToastV2.INSTANCE;
            Activity topActivity2 = ActivityStack.getTopActivity();
            Intrinsics.checkNotNullExpressionValue(topActivity2, "getTopActivity(...)");
            String string2 = context.getString(R.string.__res_0x7f11b8e8);
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            duxToastV22.LJFF(topActivity2, new DuxToastContent.DuxToastTextContent(string2), null, new DuxToastCenterLocation(0, 0), 3000, true, false, false);
            return;
        }
        HashMap<String, Object> mapLIZ = LIZ(sharePackage);
        C19914512pA.LIZ(LIZ(sharePackage));
        C1093370eRw.LIZIZ(mapLIZ);
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            CallResult callResult = callScope.getCallResult();
            LIZJ(context);
            callResult.value = Unit.INSTANCE;
        }
        callScope.getCallResult();
    }
}
