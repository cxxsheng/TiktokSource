package X;

import Y.ACListenerS79S0100000_42;
import Y.ARunnableS378S0100000_42;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.ies.dmt.ui.common.views.CommonItemView;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment;
import com.ss.android.ugc.aweme.setting.serverpush.model.PushSettings;
import com.ss.android.ugc.aweme.setting.serverpush.subpage.PushSettingHelper;
import com.ss.android.ugc.aweme.setting.serverpush.ui.NoticeSettingManagerFragmentV4_ViewBinding;
import com.ss.android.ugc.aweme.utils.DebounceOnClickListener;
import com.ss.android.ugc.aweme.utils.StatusBarUtil;
import com.ss.android.ugc.awemepushapi.IPushApi;
import com.ss.android.ugc.awemepushapi.IPushPermissionGuideData;
import com.ss.android.ugc.awemepushapi.IPushReportService;
import com.ss.android.ugc.awemepushapi.PermissionScene;
import com.ss.android.ugc.awemepushapi.PermissionType;
import com.ss.android.ugc.awemepushlib.interaction.PushReportService;
import com.ss.android.ugc.awemepushlib.interaction.PushService;
import com.ss.android.ugc.awemepushlib.interaction.PushSettingManagerService;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;
import t.TimonTransmit;

/* renamed from: X.15hr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public class C20633615hr extends AmeBaseFragment implements C0W5M, C0W6B {
    public static final /* synthetic */ int T = 0;
    public CommonItemView A;
    public CommonItemView B;
    public CommonItemView C;
    public CommonItemView D;
    public CommonItemView E;
    public TextView F;
    public LinearLayout G;
    public ScrollView H;
    public View I;

    /* renamed from: J, reason: collision with root package name */
    public C0W5K f4201J;
    public C0W6I K;
    public List<String> N;

    /* renamed from: O, reason: collision with root package name */
    public String f4202O;
    public LinearLayout c;
    public LinearLayout d;
    public LinearLayout e;
    public LinearLayout f;
    public LinearLayout g;
    public LinearLayout h;
    public LinearLayout j;
    public LinearLayout k;
    public DuxTextView l;

    /* renamed from: m, reason: collision with root package name */
    public DuxTextView f4203m;
    public CommonItemView n;
    public DuxTextView o;
    public CommonItemView p;
    public CommonItemView q;
    public CommonItemView r;
    public CommonItemView s;

    /* renamed from: t, reason: collision with root package name */
    public CommonItemView f4204t;
    public CommonItemView u;
    public CommonItemView v;
    public CommonItemView w;
    public CommonItemView x;
    public CommonItemView y;
    public CommonItemView z;
    public final Map<PermissionScene, IPushPermissionGuideData> L = new HashMap();
    public final Map<String, Integer> M = new HashMap();
    public boolean P = false;
    public boolean Q = false;
    public final RunnableC20633715hs R = new Runnable() { // from class: X.15hs
        public CallbackRunnable _d_p;

        @Override // java.lang.Runnable
        public final void run() {
            this.a.getClass();
        }
    };
    public final RunnableC20633815ht S = new Runnable() { // from class: X.15ht
        public CallbackRunnable _d_p;

        @Override // java.lang.Runnable
        public final void run() {
            this.a.getClass();
        }
    };

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/setting/serverpush/ui/NoticeSettingManagerFragmentV4";
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "NoticeSettingManagerFragmentV4";
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.aweme.base.api.IBindEventBus
    public final boolean isRegisterEventBus() {
        return true;
    }

    @Override // X.C0W6B
    public final void onChangeFailed() {
        DuxToast.showToast(AppContextManager.INSTANCE.getApplicationContext(), R.string.__res_0x7f116154, (Drawable) null);
    }

    @Override // X.C0W6B
    public final void onChangeSuccess() {
        this.f4201J.sendRequest(new Object[0]);
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        TimonTransmit.android_view_View_removeCallbacks(this.H, this.R);
        TimonTransmit.android_view_View_removeCallbacks(this.H, this.S);
        super.onDestroyView();
        this.f4201J.unBindView();
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onResume() throws JSONException {
        super.onResume();
        List<View> listAsList = Arrays.asList(this.o, this.g, this.h, this.j, this.k);
        if (C0HDD.LIZJ(getContext())) {
            this.f4203m.setVisibility(0);
            this.n.setVisibility(8);
            this.l.setText(R.string.__res_0x7f117d35);
            Iterator it = listAsList.iterator();
            while (it.hasNext()) {
                ((View) it.next()).setAlpha(1.0f);
            }
            uV(C821480W4h.LIZ.getValue());
        } else {
            for (PermissionScene permissionScene : Arrays.asList(PermissionScene.SCENE_ENTER_SETTINGS, PermissionScene.SCENE_PUSH_SETTINGS_BANNER, PermissionScene.SCENE_PUSH_SETTINGS_POPUP)) {
                IPushApi iPushApiCreateIPushApibyMonsterPlugin = PushService.createIPushApibyMonsterPlugin(false);
                PermissionType permissionType = PermissionType.PERMISSION_TYPE_CUSTOMIZED;
                C15EN c15en = new C15EN(this);
                JSONObject jSONObject = new JSONObject();
                JSONObject jSONObject2 = new JSONObject();
                try {
                    jSONObject2.put("enable_skip_permission_fc", ProfileManager.VERSION);
                    jSONObject.put("string_features", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2));
                } catch (JSONException e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.set.ser6.ui.NoticeSettingManagerFragmentV4", "cexd", "org/json/JSONException", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                }
                iPushApiCreateIPushApibyMonsterPlugin.tryLoadPushPermissionGuideData(permissionScene, permissionType, c15en, jSONObject);
            }
            this.f4203m.setVisibility(8);
            this.n.setVisibility(0);
            this.l.setText(R.string.__res_0x7f117d34);
            PushSettingHelper.LJII(Arrays.asList(this.c, this.d, this.e, this.f));
            IPushReportService iPushReportServiceLIZ = PushReportService.LIZ();
            PermissionScene permissionScene2 = PermissionScene.SCENE_PUSH_SETTINGS_BANNER;
            iPushReportServiceLIZ.reportDialogEvent(String.valueOf(permissionScene2), "bottom_banner", "show", "default", String.valueOf(permissionScene2), null);
            for (View view : listAsList) {
                view.setAlpha(0.5f);
                PushSettingHelper pushSettingHelper = PushSettingHelper.LIZ;
                DebounceOnClickListener debounceOnClickListener = new DebounceOnClickListener() { // from class: X.15EP
                    {
                        super(500L);
                    }

                    @Override // com.ss.android.ugc.aweme.utils.DebounceOnClickListener
                    public final void doClick(View view2) {
                        Map<PermissionScene, IPushPermissionGuideData> map = this.a.L;
                        PermissionScene permissionScene3 = PermissionScene.SCENE_PUSH_SETTINGS_POPUP;
                        IPushPermissionGuideData iPushPermissionGuideData = (IPushPermissionGuideData) ((HashMap) map).get(permissionScene3);
                        if (iPushPermissionGuideData != null && !C0HDD.LIZJ(this.a.getContext()) && !this.a.getParentFragmentManager().isStateSaved()) {
                            PushService.createIPushApibyMonsterPlugin(false).makeDefaultPushPermissionGuideDialog(iPushPermissionGuideData, new C15DS()).show(this.a.getParentFragmentManager(), String.valueOf(permissionScene3));
                        }
                    }
                };
                pushSettingHelper.getClass();
                PushSettingHelper.LJIIIIZZ(debounceOnClickListener, view);
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.n, new ACListenerS79S0100000_42(this, 59));
        }
        C0HDD.LIZJ(getContext());
        String str = this.f4202O;
        if (str != null && str.equals("item_friend_reddot")) {
            TimonTransmit.android_view_View_post(this.H, new ARunnableS378S0100000_42(this, 8));
            TimonTransmit.android_view_View_postDelayed(this.H, this.R, 500L);
            TimonTransmit.android_view_View_postDelayed(this.H, this.S, 4750L);
        }
        PushSettingManagerService.LIZLLL().LIZ(requireActivity());
    }

    @Override // X.C0W5M
    public final void onFailed(Exception exc) {
        DuxToast.showToast(AppContextManager.INSTANCE.getApplicationContext(), R.string.__res_0x7f116154, (Drawable) null);
    }

    @Override // X.C0W5M
    public final void onSuccess(PushSettings pushSettings) {
        C821480W4h.LIZ.setValue(pushSettings);
        uV(pushSettings);
        PushSettingHelper.LIZ.getClass();
        PushSettingHelper.LJIIL(pushSettings);
        if (!this.Q) {
            this.Q = true;
            FragmentActivity activity = getActivity();
            if (activity != null) {
                C2251331CxM.LJ(this, this.H, activity.getIntent());
            }
        }
    }

    public final void uV(PushSettings pushSettings) {
        int i;
        int i2;
        int iLJLLL;
        int iLJLJJLL;
        int iLJLJLLL;
        int iLLLLLL;
        int iLLJILJILJ;
        int iLLLLZIL;
        int iLLIIIILZ;
        int iL;
        CommonItemView commonItemView = this.q;
        int iK = 0;
        if (C821460W4f.LIZ() || (pushSettings != null && pushSettings.LLIIII() != 0)) {
            i = 0;
        } else {
            i = 8;
        }
        commonItemView.setVisibility(i);
        CommonItemView commonItemView2 = this.v;
        if (C821460W4f.LIZ() || (pushSettings != null && pushSettings.LLIIL() == 1 && AnonymousClass1164.LIZIZ.LJJIFFI().LIZLLL() && !C112O.LIZJ.getDisableProfileVisitor() && C19512111Fk.LIZIZ.showProfileVisitorSwitch(AccountProxyService.userService().getCurUser(), true))) {
            i2 = 0;
        } else {
            i2 = 8;
        }
        commonItemView2.setVisibility(i2);
        C0W4I[] c0w4iArr = new C0W4I[9];
        CommonItemView commonItemView3 = this.p;
        if (pushSettings != null) {
            iLJLLL = pushSettings.LJLLL();
        } else {
            iLJLLL = 0;
        }
        c0w4iArr[0] = new C0W4I(iLJLLL, commonItemView3, "digg_push");
        CommonItemView commonItemView4 = this.q;
        if (pushSettings != null) {
            iLJLJJLL = pushSettings.LJLJJLL();
        } else {
            iLJLJJLL = 0;
        }
        c0w4iArr[1] = new C0W4I(iLJLJJLL, commonItemView4, "collect_push");
        CommonItemView commonItemView5 = this.r;
        if (pushSettings != null) {
            iLJLJLLL = pushSettings.LJLJLLL();
        } else {
            iLJLJLLL = 0;
        }
        c0w4iArr[2] = new C0W4I(iLJLJLLL, commonItemView5, "comment_push");
        CommonItemView commonItemView6 = this.s;
        if (pushSettings != null) {
            iLLLLLL = pushSettings.LLLLLL();
        } else {
            iLLLLLL = 0;
        }
        c0w4iArr[3] = new C0W4I(iLLLLLL, commonItemView6, "mention_push");
        CommonItemView commonItemView7 = this.f4204t;
        if (pushSettings != null) {
            iLLJILJILJ = pushSettings.LLJILJILJ();
        } else {
            iLLJILJILJ = 0;
        }
        c0w4iArr[4] = new C0W4I(iLLJILJILJ, commonItemView7, "follow_push");
        CommonItemView commonItemView8 = this.u;
        if (pushSettings != null) {
            iLLLLZIL = pushSettings.LLLLZIL();
        } else {
            iLLLLZIL = 0;
        }
        c0w4iArr[5] = new C0W4I(iLLLLZIL, commonItemView8, "other_recommend_video_push");
        CommonItemView commonItemView9 = this.v;
        if (pushSettings != null) {
            iLLIIIILZ = pushSettings.LLIIIILZ();
        } else {
            iLLIIIILZ = 0;
        }
        c0w4iArr[6] = new C0W4I(iLLIIIILZ, commonItemView9, "profile_visitor_push");
        CommonItemView commonItemView10 = this.w;
        if (pushSettings != null) {
            iL = pushSettings.l();
        } else {
            iL = 0;
        }
        c0w4iArr[7] = new C0W4I(iL, commonItemView10, "update_video_push");
        CommonItemView commonItemView11 = this.x;
        if (pushSettings != null) {
            iK = pushSettings.k();
        }
        c0w4iArr[8] = new C0W4I(iK, commonItemView11, "update_live_push");
        List<C0W4I> listAsList = Arrays.asList(c0w4iArr);
        PushSettingHelper.LIZLLL(this.D, new ARunnableS378S0100000_42(this, 14));
        PushSettingHelper.LIZLLL(this.E, new ARunnableS378S0100000_42(this, 15));
        if (!C0HDD.LIZJ(getContext())) {
            for (C0W4I c0w4i : listAsList) {
                CommonItemView commonItemView12 = c0w4i.LIZ;
                if (commonItemView12 != null) {
                    C0W4B c0w4b = PushSettingHelper.ReceiveType.Companion;
                    int i3 = c0w4i.LIZJ;
                    c0w4b.getClass();
                    commonItemView12.setRightText(C0W4B.LIZ(i3));
                }
            }
            return;
        }
        PushSettingHelper.LIZLLL(this.y, new ARunnableS378S0100000_42(this, 16));
        PushSettingHelper.LIZLLL(this.z, new ARunnableS378S0100000_42(this, 17));
        PushSettingHelper.LIZLLL(this.A, new ARunnableS378S0100000_42(this, 18));
        PushSettingHelper.LIZLLL(this.B, new ARunnableS378S0100000_42(this, 19));
        PushSettingHelper.LIZLLL(this.C, new ARunnableS378S0100000_42(this, 20));
        HashMap map = new HashMap();
        map.put(PushSettingHelper.ReceiveType.ALL, this.c);
        map.put(PushSettingHelper.ReceiveType.ONLY_FOLLOWEE, this.d);
        map.put(PushSettingHelper.ReceiveType.ONLY_FRIEND, this.e);
        map.put(PushSettingHelper.ReceiveType.NONE, this.f);
        for (Map.Entry entry : map.entrySet()) {
            PushSettingHelper pushSettingHelper = PushSettingHelper.LIZ;
            C0W5K c0w5k = this.f4201J;
            C0W6I c0w6i = this.K;
            LinearLayout linearLayout = (LinearLayout) entry.getValue();
            PushSettingHelper.ReceiveType receiveType = (PushSettingHelper.ReceiveType) entry.getKey();
            pushSettingHelper.getClass();
            PushSettingHelper.LJFF(linearLayout, this, c0w6i, c0w5k, receiveType, map);
        }
        for (C0W4I c0w4i2 : listAsList) {
            PushSettingHelper pushSettingHelper2 = PushSettingHelper.LIZ;
            FragmentActivity fragmentActivityRequireActivity = requireActivity();
            C0W5K c0w5k2 = this.f4201J;
            C0W6I c0w6i2 = this.K;
            CommonItemView commonItemView13 = c0w4i2.LIZ;
            String str = c0w4i2.LIZIZ;
            int i4 = c0w4i2.LIZJ;
            pushSettingHelper2.getClass();
            PushSettingHelper.LJ(fragmentActivityRequireActivity, c0w5k2, c0w6i2, commonItemView13, str, i4);
        }
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        int i;
        this.mUnBinder = new NoticeSettingManagerFragmentV4_ViewBinding(this, view);
        super.onViewCreated(view, bundle);
        ((HashMap) this.M).put("receive_push_range", 1);
        CommonItemView commonItemView = this.q;
        int i2 = 8;
        if (!C821460W4f.LIZ() && C2397761Imx.LIZIZ.getCollectPushEnable() == 0) {
            i = 8;
        } else {
            i = 0;
        }
        commonItemView.setVisibility(i);
        CommonItemView commonItemView2 = this.v;
        if (C821460W4f.LIZ() || (AnonymousClass1164.LIZIZ.LJJIFFI().LIZLLL() && !C112O.LIZJ.getDisableProfileVisitor() && C19512111Fk.LIZIZ.showProfileVisitorSwitch(AccountProxyService.userService().getCurUser(), true))) {
            i2 = 0;
        }
        commonItemView2.setVisibility(i2);
        if (C0HDD.LIZJ(getContext())) {
            PushSettingHelper.LIZLLL(this.y, new ARunnableS378S0100000_42(this, 21));
            PushSettingHelper.LIZLLL(this.z, new ARunnableS378S0100000_42(this, 22));
            PushSettingHelper.LIZLLL(this.A, new ARunnableS378S0100000_42(this, 9));
            PushSettingHelper.LIZLLL(this.B, new ARunnableS378S0100000_42(this, 10));
            PushSettingHelper.LIZLLL(this.C, new ARunnableS378S0100000_42(this, 11));
        }
        PushSettingHelper.LIZLLL(this.D, new ARunnableS378S0100000_42(this, 12));
        PushSettingHelper.LIZLLL(this.E, new ARunnableS378S0100000_42(this, 13));
        ((HashMap) this.M).put("digg_push", 1);
        ((HashMap) this.M).put("collect_push", 1);
        ((HashMap) this.M).put("comment_push", 1);
        ((HashMap) this.M).put("mention_push", 1);
        ((HashMap) this.M).put("follow_push", 1);
        ((HashMap) this.M).put("profile_visitor_push", 1);
        ((HashMap) this.M).put("friend_online_push", 1);
        ((HashMap) this.M).put("other_recommend_video_push", 1);
        this.f4201J = new C0W5K((Object) null);
        this.K = new C0W6I(true, true);
        this.f4201J.LJJ(this);
        this.f4201J.sendRequest("settings_page");
        if (C1090650eNY.LIZ) {
            C19471010zp.LIZIZ.LJJIIZI();
        }
        View view2 = this.I;
        if (view2 != null) {
            ViewGroup.LayoutParams layoutParams = view2.getLayoutParams();
            layoutParams.height = StatusBarUtil.getStatusBarHeight();
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.I, layoutParams);
        }
        this.F.setText(R.string.__res_0x7f117d8e);
        LinearLayout linearLayout = this.c;
        if (linearLayout != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(linearLayout, R.id.l99);
        }
        LinearLayout linearLayout2 = this.d;
        if (linearLayout2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(linearLayout2, R.id.l9__res_0x7f0a5286);
        }
        LinearLayout linearLayout3 = this.e;
        if (linearLayout3 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(linearLayout3, R.id.l_b_res_0x7f0a5289);
        }
        LinearLayout linearLayout4 = this.f;
        if (linearLayout4 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(linearLayout4, R.id.l_e_res_0x7f0a528c);
        }
        if (AppContextManager.INSTANCE.getClientType() == 5) {
            if (this.N == null) {
                this.N = C725902li.LIZIZ.LIZ();
            }
            List<String> list = this.N;
            if (list != null) {
                C20633915hu.LIZ(list, this.G);
            }
        }
        CommonItemView commonItemView3 = this.f4204t;
        if (commonItemView3 != null) {
            commonItemView3.setLeftText("关注");
        }
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) throws Throwable {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(layoutInflater, Integer.valueOf(R.layout.__res_0x7f0d32d7).intValue(), viewGroup, false);
        this.f4202O = getArguments().getString("push_to_item");
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}
