package X;

import Y.ACListenerS66S0100000_29;
import Y.AObjectS166S0100000_29;
import Y.AObjectS32S1300000_29;
import Y.AObserverS259S0100000_29;
import Y.ARunnableS365S0100000_29;
import Y.ASListenerS19S0100000_29;
import Y.ATListenerS635S0100000_29;
import android.os.Bundle;
import android.os.Vibrator;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.core.view.KeyEventDispatcher;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.scalpel.scenemanager.core.SceneInterface;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.shortvideo.sticker.widget.tablayout.TabLayout;
import com.ss.android.ugc.aweme.sticker.StickerWrapper;
import com.ss.android.ugc.effectmanager.effect.model.EffectChannelResponse;
import com.ss.android.ugc.tools.view.style.StyleTextView;
import com.ss.android.ugc.tools.view.widget.statusview.AVStatusView;
import com.ss.android.ugc.tools.view.widget.statusview.ButtonStyle;
import java.util.HashSet;
import t.TimonTransmit;

/* renamed from: X.0lZ1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public class C1366840lZ1 extends Fragment implements SceneInterface {
    public static final /* synthetic */ int q = 0;
    public EffectChannelResponse d;
    public C1366880lZ5 e;
    public RecyclerView f;
    public AVStatusView g;
    public GridLayoutManager h;
    public boolean j;
    public boolean k;
    public View l;

    /* renamed from: m, reason: collision with root package name */
    public C1366810lYy f3273m;
    public String o;
    public InterfaceC1366820lYz p;
    public final HashSet<String> c = new HashSet<>();
    public int n = 3;

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/infoSticker/InfoStickerFragment";
    }

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "InfoStickerFragment";
    }

    public final void uV() {
        if (this.h != null && getActivity() != null) {
            int iFindFirstVisibleItemPosition = this.h.findFirstVisibleItemPosition();
            int iFindLastVisibleItemPosition = this.h.findLastVisibleItemPosition();
            VideoPublishEditModel videoPublishEditModel = C1375450lmu.LIZJ(getActivity()).g;
            if (videoPublishEditModel == null) {
                return;
            }
            while (true) {
                iFindFirstVisibleItemPosition++;
                if (iFindFirstVisibleItemPosition < iFindLastVisibleItemPosition + 1) {
                    StickerWrapper stickerWrapper = this.e.s.get(iFindFirstVisibleItemPosition);
                    if (stickerWrapper != null && !this.c.contains(stickerWrapper.a.getEffectId())) {
                        String effectId = stickerWrapper.a.getEffectId();
                        CreativeMonitorExperiment.LJII("prop_show", new AObjectS32S1300000_29(this, videoPublishEditModel, effectId, stickerWrapper, 0));
                        this.c.add(effectId);
                    }
                } else {
                    return;
                }
            }
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onActivityCreated(Bundle bundle) {
        InterfaceC1366860lZ3 interfaceC1366860lZ3;
        super.onActivityCreated(bundle);
        if (this.p == null) {
            return;
        }
        this.o = "sticker";
        this.n = 4;
        C1366810lYy c1366810lYy = new C1366810lYy(this.p);
        this.f3273m = c1366810lYy;
        c1366810lYy.LJIIJJI = "sticker";
        View view = this.l;
        FragmentActivity activity = getActivity();
        c1366810lYy.LIZJ = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.lu__res_0x7f0a5029);
        c1366810lYy.LIZLLL = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.lu0);
        c1366810lYy.LJ = (StyleTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.lu__res_0x7f0a5028);
        c1366810lYy.LJFF = (StyleTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.luz);
        c1366810lYy.LIZIZ = (TabLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.b6d);
        c1366810lYy.LIZ = activity;
        C1366810lYy c1366810lYy2 = this.f3273m;
        UIUtils.getScreenWidth(c1366810lYy2.LIZ);
        UIUtils.dip2Px(c1366810lYy2.LIZ, 320.0f);
        c1366810lYy2.LJIIL = UIUtils.dip2Px(c1366810lYy2.LIZ, 12.0f);
        c1366810lYy2.LJIILIIL = UIUtils.dip2Px(c1366810lYy2.LIZ, 10.0f);
        UIUtils.dip2Px(c1366810lYy2.LIZ, 32.0f);
        c1366810lYy2.LJIIIZ = (Vibrator) c1366810lYy2.LIZ.getSystemService("vibrator");
        C1366810lYy c1366810lYy3 = this.f3273m;
        ((LiveData) C1375450lmu.LIZIZ(c1366810lYy3.LIZ).e.getValue()).observe(c1366810lYy3.LIZ, new AObserverS259S0100000_29(c1366810lYy3, 87));
        ((LiveData) C1375450lmu.LIZIZ(c1366810lYy3.LIZ).d.getValue()).observe(c1366810lYy3.LIZ, new AObjectS166S0100000_29(c1366810lYy3, 153));
        ((LiveData) C1375450lmu.LIZIZ(c1366810lYy3.LIZ).c.getValue()).observe(c1366810lYy3.LIZ, new AObjectS166S0100000_29(c1366810lYy3, 154));
        ((LiveData) C1375450lmu.LIZIZ(c1366810lYy3.LIZ).a.getValue()).observe(c1366810lYy3.LIZ, new AObjectS166S0100000_29(c1366810lYy3, 155));
        if (getActivity() != null) {
            this.f.setFadingEdgeLength((int) UIUtils.dip2Px(getActivity(), 4.0f));
        }
        this.f.setVerticalFadingEdgeEnabled(true);
        int iDip2Px = (int) UIUtils.dip2Px(getActivity(), 0.0f);
        int iDip2Px2 = (int) UIUtils.dip2Px(getActivity(), 3.0f);
        this.f.setPadding(iDip2Px2, iDip2Px, iDip2Px2, iDip2Px);
        ((LiveData) C1375450lmu.LIZIZ(getActivity()).a.getValue()).setValue(Boolean.TRUE);
        if (getActivity() != null) {
            C1354650lFM c1354650lFMLIZJ = C1375450lmu.LIZJ(getActivity());
            if (c1354650lFMLIZJ.i == null) {
                c1354650lFMLIZJ.i = new MutableLiveData<>();
            }
            c1354650lFMLIZJ.i.observe(this, new AObjectS166S0100000_29(this, 157));
        }
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(this.f, new ATListenerS635S0100000_29(this, 8));
        this.f.addOnScrollListener(new ASListenerS19S0100000_29(this, 7));
        this.h = new GridLayoutManager(getContext(), this.n, 1, false);
        this.f.setItemViewCacheSize(this.n);
        KeyEventDispatcher.Component componentRequireActivity = requireActivity();
        if (componentRequireActivity instanceof InterfaceC1366860lZ3) {
            interfaceC1366860lZ3 = (InterfaceC1366860lZ3) componentRequireActivity;
        } else {
            interfaceC1366860lZ3 = InterfaceC1366860lZ3.o1;
        }
        this.f.setLayoutManager(this.h);
        if (this.f.getAdapter() == null) {
            C1366880lZ5 c1366880lZ5 = new C1366880lZ5(getActivity());
            this.e = c1366880lZ5;
            c1366880lZ5.x = interfaceC1366860lZ3;
            this.f.setAdapter(c1366880lZ5);
        } else {
            C1366880lZ5 c1366880lZ52 = (C1366880lZ5) this.f.getAdapter();
            this.e = c1366880lZ52;
            c1366880lZ52.x = interfaceC1366860lZ3;
        }
        this.e.o = this.j;
        FragmentActivity activity2 = getActivity();
        if (activity2 != null) {
            C1375450lmu.LIZJ(activity2).Zk1().observe(activity2, new AObserverS259S0100000_29(this, 89));
        }
        this.e.setShowFooter(false);
        TimonTransmit.android_view_View_post(this.f, new ARunnableS365S0100000_29(this, 3));
        this.f.addOnScrollListener(new ASListenerS19S0100000_29(this, 6));
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) throws Throwable {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(layoutInflater, R.layout.__res_0x7f0d1e1c, viewGroup, false);
        this.f = (RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.y4r);
        AVStatusView aVStatusView = (AVStatusView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.lu_);
        this.g = aVStatusView;
        C1327960kYJ c1327960kYJLIZ = C1327960kYJ.LIZ(getContext());
        ACListenerS66S0100000_29 aCListenerS66S0100000_29 = new ACListenerS66S0100000_29(this, 30);
        C1327930kYG c1327930kYG = new C1327930kYG(c1327960kYJLIZ.LIZ);
        c1327930kYG.LIZ(R.string.__res_0x7f11b48d);
        c1327930kYG.LIZ.LIZIZ = c1327930kYG.LIZIZ.getString(R.string.__res_0x7f11b489);
        C1327920kYF c1327920kYF = c1327930kYG.LIZ;
        c1327920kYF.LJI = true;
        c1327920kYF.LIZJ = ButtonStyle.BORDER;
        c1327920kYF.LIZLLL = c1327930kYG.LIZIZ.getString(R.string.__res_0x7f11b495);
        C1327920kYF c1327920kYF2 = c1327930kYG.LIZ;
        c1327920kYF2.LJ = aCListenerS66S0100000_29;
        c1327920kYF2.LJII = true;
        C1327910kYE c1327910kYE = new C1327910kYE(c1327960kYJLIZ.LIZ);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(c1327910kYE, new FrameLayout.LayoutParams(-1, -1));
        c1327910kYE.setStatus(c1327920kYF2);
        c1327960kYJLIZ.LIZLLL = c1327910kYE;
        C1327930kYG c1327930kYG2 = new C1327930kYG(c1327960kYJLIZ.LIZ);
        c1327930kYG2.LIZ(R.string.__res_0x7f1150e1);
        c1327930kYG2.LIZ.LIZIZ = c1327930kYG2.LIZIZ.getString(R.string.__res_0x7f11b49a);
        C1327920kYF c1327920kYF3 = c1327930kYG2.LIZ;
        c1327920kYF3.LJI = true;
        C1327910kYE c1327910kYE2 = new C1327910kYE(c1327960kYJLIZ.LIZ);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(c1327910kYE2, new FrameLayout.LayoutParams(-1, -1));
        c1327910kYE2.setStatus(c1327920kYF3);
        c1327960kYJLIZ.LIZJ = c1327910kYE2;
        c1327960kYJLIZ.LJ = 1;
        C2268221DjV.LIZ().getUiService().getClass();
        aVStatusView.LIZJ(c1327960kYJLIZ, C1485805kz.LIZ.LIZ);
        this.g.setVisibility(0);
        this.l = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}
