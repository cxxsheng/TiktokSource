package X;

import Y.ACListenerS40S0100000_2;
import Y.AObserverS246S0100000_16;
import Y.AObserverS259S0100000_29;
import Y.AObserverS387S0200000_16;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import androidx.core.view.ViewCompat;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProviders;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.dmt.ui.titlebar.NormalTitleBar;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.scalpel.scenemanager.core.SceneInterface;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.face2face.net.Face2FaceNotice;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalLow;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.service.RelationService;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.ss.android.ugc.aweme.util.ColorUtil;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* renamed from: X.0lpb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public class C1377120lpb extends Fragment implements SceneInterface {
    public static final /* synthetic */ int u = 0;
    public C1361520lQR c;
    public C1377180lph d;
    public C679370Qe4 e;
    public ImageView f;
    public C1381640lwt g;
    public int h;
    public int j;
    public RecyclerView k;
    public int l = 10;

    /* renamed from: m, reason: collision with root package name */
    public final int f3284m = CameraPositionSearchWaitTime.DEFAULT;
    public List<Integer> n = new ArrayList(Arrays.asList(36, 40));
    public List<Integer> o = new ArrayList(Arrays.asList(-150, 150));
    public List<Double> p = new ArrayList(Arrays.asList(Double.valueOf(0.2d), Double.valueOf(0.25d)));
    public List<Double> q;
    public List<Integer> r;
    public List<Double> s;

    /* renamed from: t, reason: collision with root package name */
    public Double f3285t;

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/face2face/Face2FaceAddFriendFragment";
    }

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "Face2FaceAddFriendFragment";
    }

    @Override // androidx.fragment.app.Fragment
    public final void onDestroyView() {
        super.onDestroyView();
        C1361520lQR c1361520lQR = this.c;
        if (c1361520lQR != null) {
            c1361520lQR.getClass();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onResume() throws NoSuchMethodException, SecurityException {
        super.onResume();
        C1377130lpc c1377130lpc = C1377160lpf.LIZ;
        if (c1377130lpc != null) {
            Face2FaceNotice face2FaceNotice = c1377130lpc.LIZJ;
            if (face2FaceNotice != null) {
                C1377160lpf.LIZJ(face2FaceNotice, null);
            }
            User user = c1377130lpc.LIZ;
            if (user != null) {
                C1377160lpf.LIZIZ(c1377130lpc.LIZIZ, user);
            }
        }
        C1377160lpf.LIZ = null;
    }

    public C1377120lpb() {
        Double dValueOf = Double.valueOf(0.0d);
        Double dValueOf2 = Double.valueOf(1.0d);
        this.q = new ArrayList(Arrays.asList(dValueOf, dValueOf, dValueOf2, dValueOf2));
        this.r = new ArrayList(Arrays.asList(140, Integer.valueOf(BalanceExecutionNormalLow.ID)));
        this.s = new ArrayList(Arrays.asList(Double.valueOf(0.8d), dValueOf));
        this.f3285t = Double.valueOf(0.7d);
    }

    public final void uV(RelativeLayout relativeLayout) {
        int i;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(relativeLayout, R.id.bna);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null || (i = this.j) == 0) {
            return;
        }
        int colorWithAlpha = ColorUtil.getColorWithAlpha(SettingsManager.getInstance().getFloatValue("f2f_activity_banner_bg_alpha_setting", 0.9f), i);
        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(0);
        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setBackgroundColor(colorWithAlpha);
    }

    @Override // androidx.fragment.app.Fragment
    public final void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
        if (getView() != null && getActivity() != null) {
            C548770LXk.LIZ(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id._3_4_res_0x7f0ac433));
            this.k = (RecyclerView) ViewCompat.requireViewById(getView(), R.id.oyz);
            NormalTitleBar normalTitleBar = (NormalTitleBar) ViewCompat.requireViewById(getView(), R.id.mb8);
            this.f = (ImageView) ViewCompat.requireViewById(getView(), R.id.nio);
            QmiHandler.setName2(new HandlerC276560Alv(this), "Face2FaceAddFriendFragment_onActivityCreated_mSafHandler");
            this.d = new C1377180lph(getActivity());
            new C1376670los(getActivity(), normalTitleBar);
            C679370Qe4 c679370Qe4 = new C679370Qe4(getContext());
            C1361140lPp c1361140lPpLIZ = C1361130lPo.LIZ(getActivity());
            c1361140lPpLIZ.a.observe(this, new AObserverS387S0200000_16(this, c679370Qe4, 0));
            c1361140lPpLIZ.b.observe(this, new AObserverS259S0100000_29(c1361140lPpLIZ, 78));
            this.e = c679370Qe4;
            this.c = new C1361520lQR(getActivity(), this, this.k, c679370Qe4);
            ((C1377150lpe) ViewModelProviders.of(getActivity()).get(C1377150lpe.class)).b.observe(this, new AObserverS259S0100000_29(this, 71));
            ((C2044107sq) ViewModelProviders.of(getActivity()).get(C2044107sq.class)).a.observe(this, new AObserverS246S0100000_16(this, 1));
            ViewModelProviders.of(getActivity()).get(C690330Qvk.class).getClass();
            if (RelationService.INSTANCE.shakeService().LIZ()) {
                this.f.setVisibility(0);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.f, new ACListenerS40S0100000_2(this, 1994));
            } else {
                this.f.setVisibility(8);
            }
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) throws Throwable {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(layoutInflater, R.layout.__res_0x7f0d1303, viewGroup, false);
        this.g = new C1381640lwt((ViewStub) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.h58));
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}
