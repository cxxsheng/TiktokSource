package X;

import Y.ACListenerS19S0200000_6;
import Y.ACListenerS7S0300000_6;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.dux.infopanel.DuxInfoPanelView;
import com.bytedance.dux.infopanel.action.DuxInfoPanelDoubleBtnActionView;
import com.bytedance.dux.panel.DuxBasicPanel;
import com.bytedance.dux.panel.header.BasicPanelDefaultHeader;
import com.bytedance.dux.tools.DuxUnitExtensionKt;
import com.bytedance.lighten.core.CircleOptions;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.privacy.model.RecommendMeToFamiliarGuideScene;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.utils.DateUtils;
import com.ss.android.ugc.aweme.utils.RecommendMeToFamiliarPublishExp;
import com.ss.android.ugc.aweme.utils.RecommendMeToFamiliarSelfDetailExp;
import com.ss.android.ugc.aweme.utils.RecommendMeToFamiliarSettings;
import com.ss.android.ugc.aweme.utils.RecommendMeToFamiliarTextSettings;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* renamed from: X.11F8, reason: invalid class name */
/* loaded from: classes33.dex */
public final class C11F8 {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZIZ(String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        ALog.i("RecommendMeToFamiliarManager", msg);
    }

    public static String LIZ(RecommendMeToFamiliarGuideScene recommendMeToFamiliarGuideScene) {
        int i = C291950BPq.LIZ[recommendMeToFamiliarGuideScene.ordinal()];
        if (i != 1 && i == 2) {
            return "item_tab";
        }
        return "publish";
    }

    public static boolean LIZJ(RecommendMeToFamiliarGuideScene scene) {
        boolean zLIZ;
        Intrinsics.checkNotNullParameter(scene, "scene");
        int i = C291950BPq.LIZ[scene.ordinal()];
        if (i != 1) {
            if (i == 2) {
                zLIZ = RecommendMeToFamiliarSelfDetailExp.LIZ();
            }
            LIZIZ("commonCondition: 实验未命中");
            return false;
        }
        zLIZ = RecommendMeToFamiliarPublishExp.LIZ();
        if (zLIZ) {
            if (!AccountProxyService.userService().getCurUser().isHideSearch()) {
                LIZIZ("commonCondition: 已打开开关");
                return false;
            }
            int i2 = C430201f7.LIZ().getInt("show_times", 0);
            Lazy lazy = RecommendMeToFamiliarSettings.LIZIZ;
            if (i2 >= ((C11FA) lazy.getValue()).LIZ()) {
                LIZIZ("commonCondition: 展示次数达到上限");
                return false;
            }
            int iLIZIZ = DateUtils.LIZIZ(System.currentTimeMillis());
            int i3 = C430201f7.LIZ().getInt("key_last_show_day", 0);
            int iLIZJ = ((C11FA) lazy.getValue()).LIZJ();
            if (iLIZIZ - i3 < iLIZJ) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("commonCondition: ");
                sb.append(iLIZJ);
                sb.append(" 天出一次");
                LIZIZ(StringBuilderCache.release(sb));
                return false;
            }
            int i4 = C430201f7.LIZ().getInt("key_last_close_day", 0);
            int iLIZIZ2 = ((C11FA) lazy.getValue()).LIZIZ();
            if (iLIZIZ - i4 >= iLIZIZ2) {
                return true;
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("commonCondition: 关闭开关 ");
            sb2.append(iLIZIZ2);
            sb2.append(" 天后再出");
            LIZIZ(StringBuilderCache.release(sb2));
            return false;
        }
        LIZIZ("commonCondition: 实验未命中");
        return false;
    }

    public static void LIZLLL(String str, String str2) {
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("event_type", str2);
        eventMapBuilderNewBuilder.appendParam("trigger_scene", str);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("open_shield_popup", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.utils.RecommendMeToFamiliarManager", "com.ss.android.ugc.aweme.utils.RecommendMeToFamiliarManager", "mobDialog", "(Ljava/lang/String;Ljava/lang/String;)V", "0");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v3, types: [T, androidx.fragment.app.DialogFragment, com.bytedance.dux.panel.DuxBasicPanel] */
    public static DuxBasicPanel LJ(FragmentActivity activity, RecommendMeToFamiliarGuideScene scene) {
        String strLIZJ;
        String strLIZ;
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(scene, "scene");
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        DuxBasicPanel.Builder builder = new DuxBasicPanel.Builder(0, false, false, null, null, false, false, false, null, false, null, null, false, false, null, false, false, null, false, 524287, null);
        DuxInfoPanelView duxInfoPanelView = new DuxInfoPanelView(activity, 0);
        DuxInfoPanelDoubleBtnActionView duxInfoPanelDoubleBtnActionView = new DuxInfoPanelDoubleBtnActionView(activity, DuxInfoPanelDoubleBtnActionView.Style.PRIMARY_SECONDARY, false, 12);
        ACListenerS7S0300000_6 aCListenerS7S0300000_6 = new ACListenerS7S0300000_6(scene, activity, objectRef, 56);
        ACListenerS19S0200000_6 aCListenerS19S0200000_6 = new ACListenerS19S0200000_6(objectRef, scene, 135);
        String strLJFF = C817760Vvn.LJFF(R.string.__res_0x7f116c30);
        Intrinsics.checkNotNullExpressionValue(strLJFF, "getString(...)");
        duxInfoPanelDoubleBtnActionView.configLeftBtn(strLJFF, aCListenerS19S0200000_6);
        String strLJFF2 = C817760Vvn.LJFF(R.string.__res_0x7f116c31);
        Intrinsics.checkNotNullExpressionValue(strLJFF2, "getString(...)");
        duxInfoPanelDoubleBtnActionView.configRightBtn(strLJFF2, aCListenerS7S0300000_6);
        duxInfoPanelView.setBottomActionView(duxInfoPanelDoubleBtnActionView, true);
        ImageView topImgView = duxInfoPanelView.getTopImgView();
        ViewGroup.LayoutParams layoutParams = topImgView.getLayoutParams();
        layoutParams.height = DuxUnitExtensionKt.dp2px(80);
        layoutParams.width = DuxUnitExtensionKt.dp2px(80);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(topImgView, layoutParams);
        User curUser = AccountProxyService.userService().getCurUser();
        if (curUser != null && curUser.getUid() != null) {
            LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(C2227308hI.LIZ(curUser.getAvatarLarger()));
            CircleOptions.Builder builderNewBuilder = CircleOptions.newBuilder();
            builderNewBuilder.roundAsCircle(true);
            lightenImageRequestBuilderLoad.circle(builderNewBuilder.build());
            lightenImageRequestBuilderLoad.intoImageView(topImgView);
            lightenImageRequestBuilderLoad.display();
        }
        int[] iArr = C291950BPq.LIZ;
        int i = iArr[scene.ordinal()];
        if (i == 1 ? (strLIZJ = ((C11F9) RecommendMeToFamiliarTextSettings.LIZIZ.getValue()).LIZJ()) == null : !(i == 2 && (strLIZJ = ((C11F9) RecommendMeToFamiliarTextSettings.LIZIZ.getValue()).LIZLLL()) != null)) {
            strLIZJ = "开启设置以获得更多点赞";
        }
        duxInfoPanelView.setTitle(strLIZJ);
        int i2 = iArr[scene.ordinal()];
        if (i2 == 1 ? (strLIZ = ((C11F9) RecommendMeToFamiliarTextSettings.LIZIZ.getValue()).LIZ()) == null : !(i2 == 2 && (strLIZ = ((C11F9) RecommendMeToFamiliarTextSettings.LIZIZ.getValue()).LIZIZ()) != null)) {
            strLIZ = "开启「把我推荐给可能认识的人」开关，可以帮助你收获更多的粉丝和点赞。";
        }
        duxInfoPanelView.setDesc(strLIZ);
        duxInfoPanelView.setPadding(0, 0, 0, DuxUnitExtensionKt.dp2px(14));
        builder.content(duxInfoPanelView);
        builder.LJIILL = true;
        builder.LJIIIZ = true;
        builder.allowHeaderFloating(true);
        BasicPanelDefaultHeader basicPanelDefaultHeader = new BasicPanelDefaultHeader(activity, null, null, false, false, 30, null);
        basicPanelDefaultHeader.switchToBlackIconStyle();
        basicPanelDefaultHeader.setOnCloseClickListener(new ACListenerS19S0200000_6(objectRef, scene, 136));
        builder.header(basicPanelDefaultHeader);
        ACListenerS19S0200000_6 aCListenerS19S0200000_62 = new ACListenerS19S0200000_6(objectRef, scene, 137);
        builder.getClass();
        builder.LJJIIZ = aCListenerS19S0200000_62;
        ?? Build = builder.build();
        objectRef.element = Build;
        Build.show(activity.getSupportFragmentManager(), "");
        LIZLLL(LIZ(scene), "show");
        C430201f7.LIZ().storeInt("show_times", C430201f7.LIZ().getInt("show_times", 0) + 1);
        C430201f7.LIZ().storeInt("key_last_show_day", DateUtils.LIZIZ(System.currentTimeMillis()));
        return (DuxBasicPanel) objectRef.element;
    }
}
