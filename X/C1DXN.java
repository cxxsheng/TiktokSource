package X;

import Y.ACListenerS40S0100000_2;
import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.loader.SmartImageView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.base.utils.ViewUtils;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.ImageInfo;
import com.ss.android.ugc.aweme.profile.util.ProfileLargeFontModeUtil;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import java.util.List;

/* renamed from: X.1DXN, reason: invalid class name */
/* loaded from: classes44.dex */
public class C1DXN extends AbstractC874340YBp {
    public final Context h;
    public final String i;
    public final View j;
    public final View k;
    public final ImageView l;

    /* renamed from: m, reason: collision with root package name */
    public final TextView f4706m;
    public final DmtTextView n;
    public final ViewGroup o;
    public final View p;
    public final View q;
    public int r;
    public boolean s;

    /* renamed from: t, reason: collision with root package name */
    public final InterfaceC1477705jg f4707t;
    public final View u;
    public C1DWZ v;
    public boolean w;
    public boolean x;
    public long y;

    @Override // X.InterfaceC1332560kfj
    public final void K0() {
        q2();
    }

    @Override // X.AbstractC874340YBp
    public final int[] j2() {
        return C10K4.LIZ(CameraPositionSearchWaitTime.DEFAULT);
    }

    public void r2() {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.u, R.id.p23), new ACListenerS40S0100000_2(this, 3465));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void q2() {
        List<ImageInfo> imageInfos;
        ImageInfo imageInfo;
        T t2 = this.a;
        if (t2 != 0 && (imageInfos = ((Aweme) t2).getImageInfos()) != null && !imageInfos.isEmpty() && (imageInfo = imageInfos.get(0)) != null) {
            LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(C2227308hI.LIZ(imageInfo.getLabelThumb()));
            lightenImageRequestBuilderLoad.LIZLLL(j2());
            lightenImageRequestBuilderLoad.into(this.b);
            lightenImageRequestBuilderLoad.resize(this.b.getWidth(), this.b.getHeight());
            lightenImageRequestBuilderLoad.callerId("ImageViewHolder");
            lightenImageRequestBuilderLoad.display();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void s2(Aweme aweme) {
        String aid;
        int i;
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = "";
        }
        if (TextUtils.equals(aid, ((Aweme) this.a).getAid())) {
            i = 0;
        } else {
            i = 8;
        }
        this.p.setVisibility(i);
    }

    public static void t2(int i, DmtTextView dmtTextView) {
        if (ViewUtils.LJI(dmtTextView)) {
            ProfileLargeFontModeUtil.LIZ.getClass();
            if (ProfileLargeFontModeUtil.LJIJI() > 1.0f) {
                dmtTextView.setTextSize(0, UnitUtils.dp2px(i));
                dmtTextView.getLayoutParams().width = -2;
                dmtTextView.getLayoutParams().height = -2;
            }
        }
    }

    public C1DXN(View view, String str, InterfaceC1477705jg interfaceC1477705jg) {
        super(view);
        this.u = view;
        this.f4707t = interfaceC1477705jg;
        this.h = view.getContext();
        this.i = str;
        this.j = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.container);
        this.k = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.udh);
        this.b = (SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.cover);
        this.f4706m = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._2wp_res_0x7f0abb9e);
        this.l = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._4gk_res_0x7f0ac5b3);
        this.n = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._3gk_res_0x7f0abf60);
        this.o = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.lgu);
        r2();
        this.b.setAnimationListener(this.g);
        this.p = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.n9_);
        this.b.setAnimationListener(this.g);
        this.p = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.n9_);
        this.q = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.lgw);
        this.v = new C1DWZ(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.y9__res_0x7f0aa481), (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.y_b_res_0x7f0aa484), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.u01), (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.u02));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:70:0x019b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void p2(com.ss.android.ugc.aweme.feed.model.Aweme r10, int r11, boolean r12, java.lang.String r13, final boolean r14, int r15) {
        /*
            Method dump skipped, instructions count: 628
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1DXN.p2(com.ss.android.ugc.aweme.feed.model.Aweme, int, boolean, java.lang.String, boolean, int):void");
    }
}
