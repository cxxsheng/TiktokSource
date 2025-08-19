package X;

import Y.ACListenerS40S0100000_2;
import Y.ACListenerS54S0200000_42;
import Y.AConsumerS129S0100000_42;
import Y.ARunnableS378S0100000_42;
import android.animation.ObjectAnimator;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.content.pm.PackageManager;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.divider.DuxDividerLine;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.dmt.ui.common.views.CommonItemView;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.keva.Keva;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.im.IMProxy;
import com.ss.android.ugc.aweme.im.sdk.providedservices.IMExternalMessageSplitService;
import com.ss.android.ugc.aweme.live.LiveOuterService;
import com.ss.android.ugc.aweme.setting.serverpush.model.PushSettings;
import com.ss.android.ugc.aweme.setting.serverpush.pushsettings.UpdateLivePushOpenEvent;
import com.ss.android.ugc.aweme.setting.serverpush.ui.PushSettingManagerFragmentSecondVersion_ViewBinding;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.subjects.PublishSubject;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import org.json.JSONException;
import org.json.JSONObject;
import t.TimonTransmit;

/* renamed from: X.15i7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public class C20635215i7 extends AmeBaseFragment implements C0W5M, C0W6B {
    public static final /* synthetic */ int N = 0;
    public CommonItemView A;
    public ScrollView B;
    public C0W5K C;
    public PublishSubject E;
    public String F;
    public List<String> G;
    public PackageManager H;
    public NotificationManager I;
    public JSONObject M;
    public TextView c;
    public CommonItemView d;
    public CommonItemView e;
    public CommonItemView f;
    public CommonItemView g;
    public CommonItemView h;
    public CommonItemView j;
    public CommonItemView k;
    public CommonItemView l;

    /* renamed from: m, reason: collision with root package name */
    public CommonItemView f4216m;
    public CommonItemView n;
    public CommonItemView o;
    public CommonItemView p;
    public CommonItemView q;
    public CommonItemView r;
    public DuxDividerLine s;

    /* renamed from: t, reason: collision with root package name */
    public DuxDividerLine f4217t;
    public DuxDividerLine u;
    public DuxDividerLine v;
    public CommonItemView w;
    public LinearLayout x;
    public CommonItemView y;
    public DuxDividerLine z;
    public final List<CommonItemView> D = new ArrayList();

    /* renamed from: J, reason: collision with root package name */
    public Keva f4215J = null;
    public final RunnableC20635515iA K = new Runnable() { // from class: X.15iA
        public CallbackRunnable _d_p;

        @Override // java.lang.Runnable
        public final void run() {
            CommonItemView commonItemView = this.a.A;
            if (commonItemView != null) {
                ObjectAnimator objectAnimatorOfInt = ObjectAnimator.ofInt(commonItemView, "backgroundAlpha", 255, 0);
                objectAnimatorOfInt.setDuration(250L);
                objectAnimatorOfInt.start();
            }
        }
    };
    public final RunnableC20635615iB L = new Runnable() { // from class: X.15iB
        public CallbackRunnable _d_p;

        @Override // java.lang.Runnable
        public final void run() {
            CommonItemView commonItemView = this.a.A;
            if (commonItemView != null) {
                ObjectAnimator objectAnimatorOfInt = ObjectAnimator.ofInt(commonItemView, "backgroundAlpha", 0, 255);
                objectAnimatorOfInt.setDuration(250L);
                objectAnimatorOfInt.start();
            }
        }
    };

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/setting/serverpush/ui/PushSettingManagerFragmentSecondVersion";
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "PushSettingManagerFragmentSecondVersion";
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.aweme.base.api.IBindEventBus
    public final boolean isRegisterEventBus() {
        return true;
    }

    @Override // X.C0W6B
    public final void onChangeSuccess() {
    }

    @Override // X.C0W5M
    public final void onFailed(Exception exc) {
    }

    @Override // X.C0W6B
    public final void onChangeFailed() {
        DmtToast.makeNegativeToast(AppContextManager.INSTANCE.getApplicationContext(), R.string.__res_0x7f116154).show();
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        TimonTransmit.android_view_View_removeCallbacks(this.B, this.K);
        TimonTransmit.android_view_View_removeCallbacks(this.B, this.L);
        super.onDestroyView();
        this.C.unBindView();
    }

    public final void BV() {
        String str;
        int i;
        boolean zLIZJ = C0HDD.LIZJ(getContext());
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        if (zLIZJ) {
            str = "on";
        } else {
            str = "off";
        }
        eventMapBuilderNewBuilder.appendParam("status", str);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("notifications_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.setting.serverpush.ui.PushSettingManagerFragmentSecondVersion", "com.ss.android.ugc.aweme.setting.serverpush.ui.PushSettingManagerFragmentSecondVersion", "notificationShowEvent", "(Z)V", "0");
        if (zLIZJ) {
            i = R.string.__res_0x7f117277;
        } else {
            i = R.string.__res_0x7f117276;
        }
        this.d.setRightText(getString(i));
    }

    public final PublishSubject vV() {
        if (this.E == null) {
            PublishSubject publishSubjectCreate = PublishSubject.create();
            this.E = publishSubjectCreate;
            publishSubjectCreate.debounce(400L, TimeUnit.MILLISECONDS).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS129S0100000_42(this, 91));
        }
        return this.E;
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onResume() throws JSONException {
        float f;
        int i;
        super.onResume();
        BV();
        if (C0HDD.LIZJ(getContext())) {
            f = 1.0f;
        } else {
            f = 0.34f;
        }
        xV(this.e, f);
        xV(this.f, f);
        xV(this.g, f);
        xV(this.h, f);
        xV(this.k, f);
        xV(this.l, f);
        xV(this.n, f);
        xV(this.o, f);
        xV(this.q, f);
        xV(this.y, f);
        if (this.M != null) {
            Iterator it = ((ArrayList) this.D).iterator();
            while (it.hasNext()) {
                CommonItemView commonItemView = (CommonItemView) it.next();
                try {
                    AV(commonItemView, JSONObjectProtectorUtils.getInt(this.M, ((C20635015i5) commonItemView.getTag()).LIZ));
                } catch (JSONException e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.set.ser6.ui.pus13", "ucha2sta", "org/json/JSONException", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                }
            }
        }
        zV();
        CommonItemView commonItemView2 = this.r;
        if (LiveOuterService.LLLLLLIL().LJJLJ().LIZ()) {
            i = 0;
        } else {
            i = 8;
        }
        commonItemView2.setVisibility(i);
        String str = this.F;
        if (str != null && str.equals("item_familiar_unread_dot_notice")) {
            TimonTransmit.android_view_View_post(this.B, new ARunnableS378S0100000_42(this, 7));
            TimonTransmit.android_view_View_postDelayed(this.B, this.K, 500L);
            TimonTransmit.android_view_View_postDelayed(this.B, this.L, 4750L);
        }
    }

    public final void zV() throws JSONException {
        if (this.f4215J == null) {
            this.f4215J = Keva.getRepo("need_sync");
        }
        String string = this.f4215J.getString("need_sync_channel_name", "");
        if (this.M != null && !TextUtils.isEmpty(string) && uV(string)) {
            Iterator it = ((ArrayList) this.D).iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                CommonItemView commonItemView = (CommonItemView) it.next();
                C20635015i5 c20635015i5 = (C20635015i5) commonItemView.getTag();
                if (c20635015i5 != null && TextUtils.equals(string, c20635015i5.LIZ)) {
                    C20635015i5 c20635015i52 = (C20635015i5) commonItemView.getTag();
                    if (c20635015i52 != null && !c20635015i52.LIZIZ) {
                        commonItemView.setChecked(true);
                        c20635015i52.LIZIZ = true;
                        try {
                            this.M.put(c20635015i52.LIZ, 1);
                        } catch (JSONException e) {
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.set.ser6.ui.pus13", "snycha2sta", "org/json/JSONException", ProfileManager.VERSION);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                        }
                        vV().onNext(commonItemView);
                    }
                }
            }
            if (this.f4215J == null) {
                this.f4215J = Keva.getRepo("need_sync");
            }
            this.f4215J.storeString("need_sync_channel_name", "");
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public void onReceiveUpdateLivePushOpenEvent(UpdateLivePushOpenEvent updateLivePushOpenEvent) {
        if (updateLivePushOpenEvent == null) {
            return;
        }
        AV(this.n, updateLivePushOpenEvent.isLivePushOpen() ? 1 : 0);
    }

    public final boolean uV(String str) {
        NotificationChannel notificationChannel;
        if (Build.VERSION.SDK_INT >= 26 && (notificationChannel = this.I.getNotificationChannel(str)) != null && notificationChannel.getImportance() == 0) {
            return false;
        }
        return true;
    }

    @Override // X.C0W5M
    public final void onSuccess(PushSettings pushSettings) throws JSONException {
        try {
            this.M = new JSONObject(GsonUtil.toJson(pushSettings));
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.set.ser6.ui.pus13", "osu", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        AV(this.e, pushSettings.LJLLL());
        AV(this.f, pushSettings.LJLJLLL());
        AV(this.g, pushSettings.LLJILJILJ());
        AV(this.h, pushSettings.LLLLLL());
        AV(this.k, pushSettings.LLJIJIL());
        AV(this.l, pushSettings.LLLZL());
        AV(this.f4216m, pushSettings.LLJJ());
        AV(this.n, pushSettings.LLLLIL());
        AV(this.o, pushSettings.LLJL());
        AV(this.q, pushSettings.LLLLZ());
        AV(this.w, pushSettings.LLLLIILLL());
        AV(this.y, pushSettings.LLJILJIL());
        C2397141Ilx.LIZIZ.LJJIII().LJII(pushSettings.LLJILJIL());
        com.ss.android.ugc.aweme.im.NotificationManager.LIZ().LJIL(Integer.valueOf(pushSettings.LLLLIILLL()));
        AV(this.p, pushSettings.LLJJL());
        com.ss.android.ugc.aweme.im.NotificationManager.LIZ().LJJIJIIJI(Integer.valueOf(pushSettings.LLJJL()));
        if (IMProxy.get().getExperimentService().LJJJJZ()) {
            AV(this.j, pushSettings.LLLLLZ());
            com.ss.android.ugc.aweme.im.NotificationManager.LIZ().LJIIJJI(Integer.valueOf(pushSettings.LLLLLZ()));
        }
        com.ss.android.ugc.aweme.im.NotificationManager.LIZ().LJJJJIZL(Integer.valueOf(pushSettings.LLJJ()));
        zV();
        AV(this.A, pushSettings.LLILZIL());
    }

    public final void wV(CommonItemView commonItemView, String str) {
        commonItemView.setTag(new C20635015i5(str));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(commonItemView, new ACListenerS54S0200000_42(commonItemView, this, 44));
        ((ArrayList) this.D).add(commonItemView);
    }

    public final void xV(CommonItemView commonItemView, float f) {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(commonItemView, R.id.right_switch);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setAlpha(f);
        }
        if (commonItemView != null) {
            commonItemView.setAlpha(f);
        }
    }

    public final void AV(CommonItemView commonItemView, int i) {
        boolean z;
        C20635015i5 c20635015i5 = (C20635015i5) commonItemView.getTag();
        boolean z2 = false;
        if (i == 1) {
            z = true;
        } else {
            z = false;
        }
        c20635015i5.LIZIZ = z;
        boolean zUV = uV(c20635015i5.LIZ);
        c20635015i5.LIZJ = zUV;
        if (c20635015i5.LIZIZ && zUV) {
            z2 = true;
        }
        commonItemView.setChecked(z2);
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        this.mUnBinder = new PushSettingManagerFragmentSecondVersion_ViewBinding(this, view);
        super.onViewCreated(view, bundle);
        AppContextManager appContextManager = AppContextManager.INSTANCE;
        this.I = (NotificationManager) appContextManager.getApplicationContext().getSystemService("notification");
        this.c.setText(R.string.__res_0x7f117d8e);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.d, new ACListenerS40S0100000_2(this, 3764));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.r, new ACListenerS40S0100000_2(this, 3763));
        BV();
        wV(this.e, "digg_push");
        wV(this.f, "comment_push");
        wV(this.g, "follow_push");
        wV(this.h, "mention_push");
        wV(this.k, "follow_new_video_push");
        wV(this.l, "recommend_video_push");
        wV(this.f4216m, "friend_new_video_inapp_push");
        wV(this.n, "live_push");
        wV(this.o, "im_push");
        wV(this.q, "other_channel");
        wV(this.w, "live_inner_push");
        wV(this.y, "follow_tab_yellow_point");
        if (IMProxy.get().getExperimentService().LJJJJZ()) {
            wV(this.j, "notice_inapp_push");
        } else {
            this.j.setVisibility(8);
        }
        this.o.setLeftText(appContextManager.getApplicationContext().getResources().getString(R.string.__res_0x7f1146f7));
        this.n.setLeftText(appContextManager.getApplicationContext().getResources().getString(R.string.__res_0x7f1112f2));
        wV(this.p, "im_inner_push");
        this.p.setVisibility(0);
        if (this.G == null) {
            this.G = C725902li.LIZIZ.LIZ();
        }
        List<String> list = this.G;
        if (list != null) {
            C20633915hu.LIZ(list, this.x);
            this.s.setVisibility(8);
            this.f4217t.setVisibility(8);
            this.u.setVisibility(8);
        }
        wV(this.A, "familiar_tab_yellow_point");
        if (IMExternalMessageSplitService.createIIMMessageSplitServicebyMonsterPlugin(false).isImPageSplitToFamiliar()) {
            this.A.setLeftText(getText(R.string.__res_0x7f117c78));
        }
        if (this.y.getVisibility() == 8 && this.A.getVisibility() == 8) {
            this.z.setVisibility(8);
        } else {
            this.z.setVisibility(0);
            TextView txtLeft = this.z.getTxtLeft();
            String strLIZ = C1078810e4S.LIZIZ.LIZ();
            if (strLIZ == null) {
                strLIZ = "未读数字和圆点";
            }
            txtLeft.setText(strLIZ);
        }
        C0W5K c0w5k = new C0W5K();
        this.C = c0w5k;
        c0w5k.LJJ(this);
        this.C.sendRequest(new Object[0]);
        if (!ABManager.getInstance().getBooleanValue(true, "enable_other_push_settings", 31744, false)) {
            this.v.setVisibility(8);
            this.q.setVisibility(8);
        } else {
            this.v.setVisibility(0);
            this.q.setVisibility(0);
        }
        this.f4216m.setVisibility(0);
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) throws Throwable {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(layoutInflater, R.layout.__res_0x7f0d32e4, viewGroup, false);
        this.F = getArguments().getString("push_to_item");
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}
