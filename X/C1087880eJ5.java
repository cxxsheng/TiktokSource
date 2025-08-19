package X;

import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.bdp.bdpbase.util.ActivityUtil;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.toast.DuxToastCenterLocation;
import com.bytedance.dux.toast.DuxToastContent;
import com.bytedance.dux.toast.DuxToastV2;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.account.service.IAccountUserService;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.commerce.AwemeCommerceStruct;
import com.ss.android.ugc.aweme.common.MobClick;
import com.ss.android.ugc.aweme.common.MobClickHelper;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.MixStruct;
import com.ss.android.ugc.aweme.feed.model.utils.AwemeStatusUtils;
import com.ss.android.ugc.aweme.framework.services.dyext.AsyncService;
import com.ss.android.ugc.aweme.plugin.OldPluginService;
import com.ss.android.ugc.aweme.profile.model.CommerceUserInfo;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.sharePlatformApi.ChannelKey;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import com.ss.android.ugc.aweme.sharer.ui.SheetAction;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.aweme.utils.ObjectExtKt;
import com.ss.ugc.aweme.XiGuaBaseInfo;
import kotlin.jvm.internal.AFLambdaS382S0000000_24;
import kotlin.jvm.internal.ALambdaS497S0200000_24;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0eJ5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1087880eJ5 implements SheetAction {
    public static final String c = ChannelKey.privateSetting.getValue();
    public final Aweme a;
    public final String b;

    @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
    public final boolean badge() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
    public final int labelId() {
        return R.string.__res_0x7f117b06;
    }

    @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
    public final String labelText() {
        return "";
    }

    @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
    public final String key() {
        return c;
    }

    @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
    public final int thinIconId() {
        return iconId();
    }

    @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
    public final int iconId() {
        if (C1083510eC2.LIZ) {
            return R.drawable.__res_0x7f0859e3;
        }
        return R.drawable.__res_0x7f0859d6;
    }

    public final boolean LIZ() {
        if (this.a.isMixAweme() && this.a.getMixInfo() != null) {
            MixStruct mixInfo = this.a.getMixInfo();
            Intrinsics.checkNotNull(mixInfo);
            if (mixInfo.mixType != 2) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
    public final boolean dismissForDisableAction() {
        IAccountUserService iAccountUserServiceUserService;
        User curUser;
        CommerceUserInfo commerceUserInfo;
        AwemeCommerceStruct commerceVideoAuthInfo;
        if (C21629519e6.LJJJJLL(this.a) && (iAccountUserServiceUserService = AccountProxyService.userService()) != null && (curUser = iAccountUserServiceUserService.getCurUser()) != null && (commerceUserInfo = curUser.getCommerceUserInfo()) != null && commerceUserInfo.isAdPartner() && (commerceVideoAuthInfo = this.a.getCommerceVideoAuthInfo()) != null && commerceVideoAuthInfo.getAuthStatus() == 2) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
    public final boolean enable() {
        if (C2272281Dq3.LIZIZ.LIZJ(this.a)) {
            return false;
        }
        if (!LIZ() && !this.a.isSeriesAweme()) {
            return true;
        }
        if ((!LIZ() || !C1086670eH8.LIZ) && !this.a.isSeriesAweme() && !C1693080u3D.LJIILLIIL(this.a)) {
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
    public final void setLabel(TextView textView) {
        C0M60.LIZ(this, textView);
    }

    @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
    public final void onIconViewAttachedToWindow(ImageView iconView) {
        Intrinsics.checkNotNullParameter(iconView, "iconView");
    }

    @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
    public final void onFirstVisibleToUser(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("group_id", this.a.getAid());
        eventMapBuilderNewBuilder.appendParam("enter_from", this.b);
        eventMapBuilderNewBuilder.appendParam("type", "inside_button");
        TrackerAttributionWrapper.mobClickHelperOnEventV3("show_privacy_setting", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.share.improve.action.PrivateAction", "com.ss.android.ugc.aweme.share.improve.action.PrivateAction", "onFirstVisibleToUser", "(Landroid/content/Context;)V", "0");
    }

    public C1087880eJ5(Aweme aweme, String eventType) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        this.a = aweme;
        this.b = eventType;
    }

    @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
    public final void execute(Context context, SharePackage sharePackage) {
        FragmentActivity fragmentActivity;
        int i;
        Aweme aweme;
        XiGuaBaseInfo xiGuaBaseInfo;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        AwemeStatusUtils awemeStatusUtils = AwemeStatusUtils.INSTANCE;
        Aweme aweme2 = this.a;
        awemeStatusUtils.getClass();
        if (AwemeStatusUtils.LIZ(aweme2)) {
            C2255411D9k.LIZIZ(ActivityUtil.getActivityIfNecessary(context));
            return;
        }
        if (LIZ() && !C1086670eH8.LIZ) {
            DuxToastV2 duxToastV2 = DuxToastV2.INSTANCE;
            Activity topActivity = ActivityStack.getTopActivity();
            Intrinsics.checkNotNullExpressionValue(topActivity, "getTopActivity(...)");
            String string = context.getString(R.string.__res_0x7f115d68);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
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
        if (!C1086910eHW.LIZ(this.a)) {
            return;
        }
        JSONObject jSONObject = new JSONObject();
        try {
            if (!TextUtils.isEmpty("")) {
                jSONObject.put("to_status", "");
            }
            if (C1086910eHW.LIZIZ(this.a)) {
                i = 1;
            } else {
                i = 0;
            }
            jSONObject.put("is_photo", i);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sha.imp.act1.pri14", "pristam", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        MobClick mobClickObtain = MobClick.obtain();
        mobClickObtain.setEventName("scope_click");
        mobClickObtain.setLabelName("share_option");
        mobClickObtain.setValue(this.a.getAid());
        mobClickObtain.setJsonObject(jSONObject);
        MobClickHelper.onEvent(mobClickObtain);
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_method", "published");
        eventMapBuilderNewBuilder.appendParam("event_type", sharePackage.getExtras().getString("enter_method"));
        eventMapBuilderNewBuilder.appendParam("group_id", this.a.getAid());
        eventMapBuilderNewBuilder.appendParam("enter_from", this.b);
        eventMapBuilderNewBuilder.appendParam("type", "inside_button");
        eventMapBuilderNewBuilder.appendParam("is_new_story", C21629519e6.LJJL(this.a) ? 1 : 0);
        eventMapBuilderNewBuilder.appendParam("click_time", System.currentTimeMillis() / 1000);
        eventMapBuilderNewBuilder.appendParam("aweme_type", this.a.getAwemeType());
        eventMapBuilderNewBuilder.appendParam("user_id", this.a.getAuthorUid());
        eventMapBuilderNewBuilder.appendParam("is_from_ad_auth", ObjectExtKt.toInt(this.a.isFromAdAuth));
        TrackerAttributionWrapper.mobClickHelperOnEventV3("click_privacy_setting", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.share.improve.action.PrivateAction", "com.ss.android.ugc.aweme.share.improve.action.PrivateAction", "privateSettingClickMob", "(Lcom/ss/android/ugc/aweme/sharer/ui/SharePackage;)V", "0");
        String string3 = sharePackage.getExtras().getString("enter_from");
        if (string3 == null) {
            string3 = this.b;
        }
        String string4 = sharePackage.getExtras().getString("enter_method");
        if (string4 == null) {
            string4 = "PrivateAction";
        }
        C1281390jLC c1281390jLC = new C1281390jLC(string3, string4, "私密合拍");
        OldPluginService.createIPluginServicebyMonsterPlugin(false).reportPluginsTrigger(new String[]{"m.l.plugin.tools_plugin"}, c1281390jLC);
        if ((context instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) context) != null) {
            AsyncService<IExternalService> asyncServiceAsyncSpi = IExternalService.Companion.asyncSpi(null);
            asyncServiceAsyncSpi.setSnapshot(c1281390jLC);
            asyncServiceAsyncSpi.loadingRoute("/plugin/tools/shoot");
            asyncServiceAsyncSpi.withDialog(fragmentActivity);
            asyncServiceAsyncSpi.execute(new ALambdaS497S0200000_24(fragmentActivity, this, 146)).onSuccess(AFLambdaS382S0000000_24.get$arr$(126));
        }
    }
}
