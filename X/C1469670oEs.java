package X;

import Y.ACListenerS40S0100000_2;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RadioButton;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.setting.LiveInfraPluginProperties;
import com.bytedance.android.live.core.utils.ImageLoader;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.live.profit.lottery.LotteryState;
import com.bytedance.android.live.profit.lottery.ParticipateStatus;
import com.bytedance.android.livesdk.chatroom.event.LiveEvent;
import com.bytedance.android.livesdk.config.ENABLE_SCENE_LIVE_FLOAT_WINDOW_PLAY;
import com.bytedance.android.livesdk.floatwindow.PermissionUtil;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdk.sharedpref.LivePluginProperties;
import com.bytedance.android.livesdk.sharedpref.PluginProperty;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.floatview.IInnerFloatWindowSceneInterceptor;
import com.bytedance.android.uicomponent.modaldialog.CommonAlertDialog;
import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import java.util.HashMap;
import java.util.List;
import kotlin.Pair;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0oEs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1469670oEs {
    public static final String LIZ;
    public static final String LIZIZ;
    public static final String LIZJ;
    public static final int LIZLLL;
    public static final int LJ;

    static {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("https://");
        sb.append("lf1-webcastcdn-tos.douyinstatic.com");
        sb.append("/obj/live-android/ttlive_bg_part_scene_float_window_retain_dialog.png");
        LIZ = StringBuilderCache.release(sb);
        LIZIZ = "开启小窗 继续等待福袋";
        LIZJ = "退出直播自动播放（仅等待福袋时）";
        LIZLLL = C668970Q5s.LJIIIIZZ().getMaxRefuseTimes();
        LJ = C668970Q5s.LJIIIIZZ().getMaxShowableInterval() * 60000;
    }

    public static Long LIZLLL() {
        InterfaceC1162704Zy<? extends InterfaceC1476180oPN> interfaceC1162704ZyVH0;
        InterfaceC1476180oPN value;
        LotteryState state;
        C21072517Ro c21072517RoLIZ;
        C17R1 c17r1LJFF = C1635900sYz.LJFF();
        if (c17r1LJFF != null && (interfaceC1162704ZyVH0 = c17r1LJFF.VH0()) != null && (value = interfaceC1162704ZyVH0.getValue()) != null && (state = value.getState()) != null && (c21072517RoLIZ = C21071617Rf.LIZ(state)) != null) {
            return Long.valueOf(c21072517RoLIZ.LIZJ);
        }
        return null;
    }

    @JvmStatic
    public static final boolean LIZ() {
        ParticipateStatus value;
        InterfaceC1162204Zt<? extends ParticipateStatus> interfaceC1162204ZtFr0;
        if (!ENABLE_SCENE_LIVE_FLOAT_WINDOW_PLAY.INSTANCE.getValue().booleanValue()) {
            ALogger.d("PartSceneFloatWindow", "cant show: setting is invalid");
            return false;
        }
        C17R1 c17r1LJFF = C1635900sYz.LJFF();
        if (c17r1LJFF != null && (interfaceC1162204ZtFr0 = c17r1LJFF.fr0()) != null) {
            value = interfaceC1162204ZtFr0.getValue();
        } else {
            value = null;
        }
        if (value == ParticipateStatus.PARTICIPATEINSUCCESS) {
            Long lLIZLLL = LIZLLL();
            if (lLIZLLL != null && lLIZLLL.longValue() - System.currentTimeMillis() > ImSdkSlowDbOpCostLimitSettings.DEFAULT) {
                return true;
            }
            ALogger.d("PartSceneFloatWindow", "cant show: time too short");
            return false;
        }
        ALogger.d("PartSceneFloatWindow", "cant show: user not join");
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x004e, code lost:
    
        if ((r3 - r1.longValue()) <= X.C1469670oEs.LJ) goto L12;
     */
    @kotlin.jvm.JvmStatic
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final boolean LIZJ() {
        /*
            com.bytedance.android.livesdk.sharedpref.PluginProperty<java.lang.Integer> r0 = com.bytedance.android.live.core.setting.LiveInfraPluginProperties.LIVE_PART_SCENE_FLOAT_WINDOW_OPEN_STATE
            java.lang.Object r0 = r0.LIZ()
            java.lang.Integer r0 = (java.lang.Integer) r0
            java.lang.String r5 = "PartSceneFloatWindow"
            r7 = 0
            if (r0 == 0) goto L5f
            int r0 = r0.intValue()
            if (r0 != 0) goto L5f
            com.bytedance.android.livesdk.sharedpref.PluginProperty<java.lang.Integer> r0 = com.bytedance.android.livesdk.sharedpref.LivePluginProperties.LIVE_PART_SCENE_FLOAT_WINDOW_RETAIN_DIALOG_REFUSE_COUNT
            java.lang.Object r0 = r0.LIZ()
            java.lang.Number r0 = (java.lang.Number) r0
            int r1 = r0.intValue()
            int r0 = X.C1469670oEs.LIZLLL
            if (r1 >= r0) goto L50
            com.bytedance.android.livesdk.sharedpref.PluginProperty<java.lang.Long> r6 = com.bytedance.android.livesdk.sharedpref.LivePluginProperties.LIVE_PART_SCENE_FLOAT_WINDOW_RETAIN_DIALOG_SHOW_TIME
            java.lang.Object r0 = r6.LIZ()
            java.lang.Number r0 = (java.lang.Number) r0
            long r3 = r0.longValue()
            r1 = 0
            int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r0 <= 0) goto L56
            long r3 = java.lang.System.currentTimeMillis()
            java.lang.Object r1 = r6.LIZ()
            java.lang.String r0 = "getValue(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            java.lang.Number r1 = (java.lang.Number) r1
            long r0 = r1.longValue()
            long r3 = r3 - r0
            int r0 = X.C1469670oEs.LJ
            long r1 = (long) r0
            int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r0 > 0) goto L56
        L50:
            java.lang.String r0 = "cant show: hit control"
            com.bytedance.android.live.core.log.ALogger.d(r5, r0)
            return r7
        L56:
            boolean r0 = LIZ()
            if (r0 == 0) goto L5e
            r0 = 1
            return r0
        L5e:
            return r7
        L5f:
            java.lang.String r0 = "cant show: no need"
            com.bytedance.android.live.core.log.ALogger.d(r5, r0)
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1469670oEs.LIZJ():boolean");
    }

    @JvmStatic
    public static final boolean LIZIZ(Context context) {
        Integer numLIZ;
        if (PermissionUtil.hasOverlayPermission(context) && (numLIZ = LiveInfraPluginProperties.LIVE_PART_SCENE_FLOAT_WINDOW_OPEN_STATE.LIZ()) != null && numLIZ.intValue() == 1) {
            return true;
        }
        return false;
    }

    @JvmStatic
    public static final CommonAlertDialog LJ(final Context context, CommonAlertDialog commonAlertDialog) {
        if (context == null) {
            return null;
        }
        if (commonAlertDialog != null && commonAlertDialog.isShowing()) {
            return commonAlertDialog;
        }
        C958880ax1 c958880ax1 = new C958880ax1();
        String str = LIZIZ;
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        c958880ax1.LIZ = str;
        String str2 = LIZJ;
        Intrinsics.checkNotNullParameter(str2, "<set-?>");
        c958880ax1.LIZIZ = str2;
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d4169, (ViewGroup) null);
        HSImageView hSImageView = (HSImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.icon);
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.title);
        TextView textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.content);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.vff);
        RadioButton radioButton = (RadioButton) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.qp7);
        ImageLoader.LJIIJ(hSImageView, LIZ);
        hSImageView.setVisibility(0);
        if (c958880ax1.LIZ.length() > 0) {
            textView.setText(c958880ax1.LIZ);
            Intrinsics.checkNotNull(textView);
            UtilityKotlinExtentionsKt.LJIL(textView);
        }
        if (c958880ax1.LIZIZ.length() > 0) {
            textView2.setText(c958880ax1.LIZIZ);
            Intrinsics.checkNotNull(textView2);
            UtilityKotlinExtentionsKt.LJIL(textView2);
        }
        Boolean boolLIZ = LivePluginProperties.LIVE_PART_SCENE_FLOAT_WINDOW_RETAIN_DIALOG_CHECK_STATE.LIZ();
        Intrinsics.checkNotNullExpressionValue(boolLIZ, "getValue(...)");
        radioButton.setChecked(boolLIZ.booleanValue());
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new ACListenerS40S0100000_2(radioButton, 695));
        Intrinsics.checkNotNull(viewInflate);
        C1263404qD c1263404qD = new C1263404qD();
        c1263404qD.LIZIZ = C1621630sBy.LJJIII(R.string.__res_0x7f11af78);
        c1263404qD.LIZJ = new InterfaceC1818706xa() { // from class: X.059D
            @Override // X.InterfaceC1818706xa
            public final void LIZ(CommonAlertDialog commonAlertDialog2) {
                PluginProperty<Boolean> pluginProperty = LivePluginProperties.LIVE_PART_SCENE_FLOAT_WINDOW_RETAIN_DIALOG_CHECK_STATE;
                if (pluginProperty.LIZ().booleanValue()) {
                    PluginProperty<Integer> pluginProperty2 = LiveInfraPluginProperties.LIVE_PART_SCENE_FLOAT_WINDOW_OPEN_STATE;
                    pluginProperty2.getClass();
                    C289910BHu.LJ(pluginProperty2, 1);
                }
                PluginProperty<Integer> pluginProperty3 = LivePluginProperties.LIVE_PART_SCENE_FLOAT_WINDOW_RETAIN_DIALOG_REFUSE_COUNT;
                C289910BHu.LJ(pluginProperty3, Integer.valueOf(pluginProperty3.LIZ().intValue() + 1));
                StringBuilder sb = StringBuilderCache.get();
                sb.append("user click cancel ");
                sb.append(pluginProperty3.LIZ());
                sb.append(" ,is_auto_confirm ");
                sb.append(pluginProperty.LIZ());
                ALogger.d("PartSceneFloatWindow", StringBuilderCache.release(sb));
                HashMap map = new HashMap();
                map.put("trigger_scene", "lottery");
                map.put("click_button", "refuse");
                C059F.LIZIZ(map);
                RxBus.LIZJ().LIZ(new LiveEvent(58));
            }
        };
        C1263404qD c1263404qD2 = new C1263404qD();
        c1263404qD2.LIZIZ = C1621630sBy.LJJIII(R.string.__res_0x7f11af79);
        c1263404qD2.LIZJ = new InterfaceC1818706xa() { // from class: X.059E
            @Override // X.InterfaceC1818706xa
            public final void LIZ(CommonAlertDialog commonAlertDialog2) {
                if (LivePluginProperties.LIVE_PART_SCENE_FLOAT_WINDOW_RETAIN_DIALOG_CHECK_STATE.LIZ().booleanValue()) {
                    PluginProperty<Integer> pluginProperty = LiveInfraPluginProperties.LIVE_PART_SCENE_FLOAT_WINDOW_OPEN_STATE;
                    pluginProperty.getClass();
                    C289910BHu.LJ(pluginProperty, 1);
                }
                PluginProperty<Integer> pluginProperty2 = LivePluginProperties.LIVE_PART_SCENE_FLOAT_WINDOW_RETAIN_DIALOG_REFUSE_COUNT;
                pluginProperty2.getClass();
                C289910BHu.LJ(pluginProperty2, 0);
                HashMap map = new HashMap();
                map.put("trigger_scene", "lottery");
                map.put("click_button", "open");
                C059F.LIZIZ(map);
                if (PermissionUtil.hasOverlayPermission(context)) {
                    List<Pair<IInnerFloatWindowSceneInterceptor, Integer>> list = C914140Zmr.LIZ;
                    C914140Zmr.LIZJ(false, null);
                } else {
                    boolean z = C940140aSn.LIZ;
                    C940140aSn.LJFF(context);
                }
            }
        };
        C1872707Fa c1872707Fa = new C1872707Fa(context);
        c1872707Fa.LJ = viewInflate;
        c1872707Fa.LJFF = CollectionsKt__CollectionsKt.listOf((Object[]) new C1263404qD[]{c1263404qD, c1263404qD2});
        c1872707Fa.LJIIIZ = true;
        c1872707Fa.LJIIJ = false;
        c1872707Fa.LJIIJJI = Integer.valueOf(R.drawable.__res_0x7f086503);
        c1872707Fa.LJII = Float.valueOf(0.0f);
        c1872707Fa.LJIIIIZZ = Float.valueOf(0.0f);
        c1872707Fa.LJI = Float.valueOf(0.0f);
        CommonAlertDialog commonAlertDialogLIZ = c1872707Fa.LIZ();
        PluginProperty<Long> pluginProperty = LivePluginProperties.LIVE_PART_SCENE_FLOAT_WINDOW_RETAIN_DIALOG_SHOW_TIME;
        Long lValueOf = Long.valueOf(System.currentTimeMillis());
        pluginProperty.getClass();
        C289910BHu.LJ(pluginProperty, lValueOf);
        HashMap map = new HashMap();
        map.put("trigger_scene", "lottery");
        C2359291HGy.LIZLLL().sendLog("livesdk_mini_window_popup_show", map, Room.class, C274780Aj3.class);
        return commonAlertDialogLIZ;
    }
}
