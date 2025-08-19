package X;

import Y.ACListenerS43S0100000_6;
import Y.AConsumerS94S0100000_6;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.fragment.app.FragmentTransaction;
import com.GlobalProxyLancet;
import com.bytedance.android.live.link.IMultiLinkServiceExternal;
import com.bytedance.android.live.link.data.RevPkState;
import com.bytedance.android.live.liveinteract.api.chatroom.model.OpenPanelType;
import com.bytedance.android.live.liveinteract.interact.audience.fragment.v2.InteractAudienceOpenFragment;
import com.bytedance.android.live.liveinteract.plantform.utils.TalkRoomLogUtils;
import com.bytedance.android.live.uikit.rtl.AutoRTLImageView;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.LiveAccessibilityHelper;
import com.bytedance.android.livesdk.log.MiddlewareLiveLogger;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdk.sharedpref.PluginProperty;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.ss.android.ugc.aweme.R;
import com.xiaomi.camera.sdk.BuildConfig;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import java.util.HashMap;
import java.util.concurrent.TimeUnit;

/* renamed from: X.0BUp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public class C293240BUp extends C0BW2<AbstractC293610BWa> {
    public static final /* synthetic */ int r = 0;
    public DataCenter f;
    public C0C3E g;
    public boolean j;
    public View k;
    public TextView l;

    /* renamed from: m, reason: collision with root package name */
    public View f1404m;
    public View n;
    public InteractAudienceOpenFragment o;
    public C293270BUs p;
    public final CompositeDisposable h = new CompositeDisposable();
    public final C293260BUr q = new InterfaceC1698806eF<Integer>() { // from class: X.0BUr
        @Override // X.InterfaceC1698806eF
        public final void onChanged(Integer num) {
            this.a.EV(num.intValue());
        }
    };

    @Override // X.C0BW2, X.C04YA, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/bytedance/android/live/liveinteract/interact/audience/fragment/v2/InteractAudienceContainerFragmentV2";
    }

    @Override // X.C0BW2, X.C04YA, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "InteractAudienceContainerFragmentV2";
    }

    @Override // X.C0BW2
    public final float vV() {
        return 432.0f;
    }

    @Override // X.C0BW2
    public final View xV() {
        return this.k;
    }

    @Override // X.C0BW2
    public final String getTitle() {
        return getString(R.string.__res_0x7f11a292);
    }

    public final boolean isPkMode() {
        if (((IMultiLinkServiceExternal) ServiceManager.getService(IMultiLinkServiceExternal.class)).getPkServiceExternal().LJII() != RevPkState.DISABLE) {
            return true;
        }
        return false;
    }

    @Override // X.C04YA, androidx.fragment.app.Fragment
    public final void onDestroy() {
        super.onDestroy();
        this.h.dispose();
        C0C7H.LJIIJ().LJIIIZ(this.q);
    }

    @Override // X.C04YA, androidx.fragment.app.Fragment
    public final void onResume() {
        super.onResume();
        C0C3E c0c3e = this.g;
        if (c0c3e != null && c0c3e.LJLJJLL(2)) {
            this.k.setVisibility(0);
        } else {
            this.k.setVisibility(4);
        }
    }

    @Override // X.C0BW2
    public final View wV() {
        if (!this.j || getFragmentManager().getBackStackEntryCount() == 1 || isPkMode()) {
            return null;
        }
        AutoRTLImageView autoRTLImageView = new AutoRTLImageView(getContext(), null);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(autoRTLImageView, new RelativeLayout.LayoutParams(C1621630sBy.LIZJ(32.0f), C1621630sBy.LIZJ(32.0f)));
        autoRTLImageView.setImageDrawable(C1621630sBy.LJIIJJI(R.drawable.__res_0x7f086acd));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(autoRTLImageView, new ACListenerS43S0100000_6(this, BuildConfig.VERSION_CODE));
        LiveAccessibilityHelper.LIZIZ(autoRTLImageView, C1621630sBy.LJJIII(R.string.__res_0x7f119f3c), true);
        return autoRTLImageView;
    }

    public final void EV(int i) {
        if (i != 0) {
            if (i != 1) {
                if (i == 2) {
                    this.l.setText(R.string.__res_0x7f11a1f5);
                    return;
                }
                return;
            }
            this.l.setText(R.string.__res_0x7f119ad2);
            return;
        }
        this.l.setText(R.string.__res_0x7f11a1ca);
    }

    public static C293240BUp CV(C0BUS c0bus, DataCenter dataCenter) {
        C293240BUp c293240BUp = new C293240BUp();
        c293240BUp.c = c0bus;
        c293240BUp.f = dataCenter;
        c293240BUp.g = C292570BSa.LIZ();
        if (dataCenter != null) {
            c293240BUp.j = ((Boolean) dataCenter.get("data_is_anchor", (String) Boolean.TRUE)).booleanValue();
            return c293240BUp;
        }
        c293240BUp.j = true;
        return c293240BUp;
    }

    @Override // X.C04YA, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        InterfaceC295540BbR.S3.getClass();
        if (C297010Bdo.LIZ() != null) {
            C297010Bdo.LIZ().getLinkUserCenter().E();
        }
        C0BZN.R3.getClass();
        if (C294390BZa.LIZ() != null) {
            C294390BZa.LIZ().getLinkUserCenter().E();
        }
        ((InterfaceC918970Zue) Observable.timer(300L, TimeUnit.MILLISECONDS).as(uV())).LIZ(new AConsumerS94S0100000_6(this, 77));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) throws Throwable {
        boolean zBooleanValue;
        if (this.c == null) {
            return null;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(layoutInflater, R.layout.__res_0x7f0d3bbe, viewGroup, false);
        this.o = new InteractAudienceOpenFragment();
        this.p = C293250BUq.LIZ(this.c, this.f);
        FragmentTransaction fragmentTransactionBeginTransaction = getChildFragmentManager().beginTransaction();
        fragmentTransactionBeginTransaction.add(R.id.hkp, this.o);
        fragmentTransactionBeginTransaction.add(R.id.hkp, this.p);
        C0C3E c0c3e = this.g;
        if (c0c3e != null && c0c3e.LJLJJLL(2)) {
            fragmentTransactionBeginTransaction.hide(this.o);
        } else {
            fragmentTransactionBeginTransaction.hide(this.p);
        }
        fragmentTransactionBeginTransaction.commitAllowingStateLoss();
        View viewInflate = LayoutInflater.from(getContext()).inflate(R.layout.__res_0x7f0d426a, (ViewGroup) null);
        this.k = viewInflate;
        viewInflate.setVisibility(4);
        this.l = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.k, R.id._78_res_0x7f0a05ab);
        this.f1404m = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.k, R.id.l3j);
        this.n = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.k, R.id.xw9);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.f1404m, new ACListenerS43S0100000_6(this, 119));
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.k, R.id.zo8);
        ImageView imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.k, R.id.l3p);
        if (this.j && ((Boolean) C0Q6W.J3.getValue(null, C0Q6W.LIZ[474])).booleanValue() && !isPkMode()) {
            PluginProperty<Boolean> pluginProperty = C0C07.LJZI;
            if (pluginProperty.LIZ().booleanValue()) {
                C289910BHu.LJ(pluginProperty, Boolean.FALSE);
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(0);
            } else {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(8);
            }
            imageView.setVisibility(0);
            HashMap map = new HashMap();
            map.put("live_type", "video_live");
            map.put("action_type", "show");
            map.put("function_type", "live");
            map.put("source", "apply_panel");
            TalkRoomLogUtils.LJLJLJ(map);
            MiddlewareLiveLogger.inst().sendLog("livesdk_anchor_function_icon", map, IRoom.class, C274780Aj3.class);
        } else {
            imageView.setVisibility(8);
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(8);
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView, new ACListenerS43S0100000_6(this, 120));
        if (C294920BaR.LJ()) {
            zBooleanValue = C0C07.LJLJLLL.LIZ().booleanValue();
        } else {
            zBooleanValue = C0C07.LJLLI.LIZ().booleanValue();
        }
        if (!zBooleanValue && C294890BaO.LJII() && this.j) {
            this.n.setVisibility(0);
        }
        if (!this.j) {
            EV(((Integer) C0C7H.LJIIJ().LIZIZ).intValue());
            this.f1404m.setVisibility(4);
            this.l.setVisibility(0);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.l, new ACListenerS43S0100000_6(this, 122));
            C0C7H.LJIIJ().LJI(this.q);
        }
        this.h.add(RxBus.LIZJ().LIZIZ(C304610Bq4.class).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS94S0100000_6(this, 78)));
        if (C292570BSa.LIZ() != null) {
            C292570BSa.LIZ().Ug();
        }
        C0C62 c0c62LJFF = C309360Bxj.LJFF();
        if (c0c62LJFF != null && c0c62LJFF.getOpenPanelType().getValue().intValue() == OpenPanelType.PAID_LINK_SETTING_PANEL.getValue()) {
            C0BUS c0bus = this.c;
            DataCenter dataCenter = this.f;
            C0BSU c0bsu = new C0BSU();
            c0bsu.c = c0bus;
            c0bsu.f = (IRoom) dataCenter.get("data_room");
            c0bsu.K = true;
            c0bus.goToFragment(c0bsu);
            this.n.setVisibility(8);
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}
