package X;

import Y.ACListenerS54S0100000_17;
import Y.ACListenerS64S0101000_17;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.scalpel.scenemanager.core.SceneInterface;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleDialogFactory;

/* renamed from: X.0S4G, reason: invalid class name */
/* loaded from: classes10.dex */
public class C0S4G extends Fragment implements SceneInterface {
    public static final /* synthetic */ int s = 0;
    public ImageView c;
    public ImageView d;
    public ImageView e;
    public LinearLayout f;
    public LinearLayout g;
    public LinearLayout h;
    public DmtTextView j;
    public DmtTextView k;
    public Drawable l;

    /* renamed from: m, reason: collision with root package name */
    public Drawable f2135m;
    public int n;
    public int o;
    public boolean p;
    public String q;
    public int r;

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/shortvideo/ui/PublishPermissionFragment";
    }

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "PublishPermissionFragment";
    }

    public final void vV() {
        Intent intent = new Intent();
        intent.putExtra("extra.PERMISSION", this.r);
        getActivity().setResult(-1, intent);
        getActivity().finish();
    }

    @Override // androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Bundle arguments = getArguments();
        this.r = arguments.getInt("extra.PERMISSION");
        this.o = arguments.getInt("extra.Private.DESCRIPTION");
        this.n = arguments.getInt("extra.Friend.DESCRIPTION");
        arguments.getInt("extra.TYPE");
        this.p = arguments.getBoolean("prevent_self_see");
        this.q = arguments.getString("prevent_self_see_reason");
    }

    public final void uV(int i) {
        Drawable drawable;
        Drawable drawable2;
        Drawable drawable3;
        ImageView imageView = this.e;
        if (i == 0) {
            drawable = this.l;
        } else {
            drawable = this.f2135m;
        }
        imageView.setImageDrawable(drawable);
        ImageView imageView2 = this.d;
        if (i == 2) {
            drawable2 = this.l;
        } else {
            drawable2 = this.f2135m;
        }
        imageView2.setImageDrawable(drawable2);
        ImageView imageView3 = this.c;
        if (i == 1) {
            drawable3 = this.l;
        } else {
            drawable3 = this.f2135m;
        }
        imageView3.setImageDrawable(drawable3);
    }

    public final void wV(int i, int i2) {
        String string = getContext().getString(i2);
        if (getContext() != null) {
            Context context = getContext();
            C1DRD c1drd = new C1DRD();
            c1drd.LIZ.LIZ = string;
            c1drd.LIZIZ(getContext().getString(R.string.__res_0x7f11247f), new ACListenerS64S0101000_17(this, i, 1));
            CreativeStyleDialogFactory.LIZ(context, 1601, c1drd).show();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) throws Resources.NotFoundException {
        super.onViewCreated(view, bundle);
        this.c = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.s_0);
        this.d = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.s___res_0x7f0a7eb5);
        this.e = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.s_u);
        this.f = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.oev);
        this.g = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.oew);
        this.h = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.oex);
        this.j = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.uqf);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._2vz_res_0x7f0abb80);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._2v0_res_0x7f0abb81);
        this.k = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._4c4_res_0x7f0ac525);
        this.l = view.getResources().getDrawable(R.drawable.__res_0x7f08317d);
        this.f2135m = view.getResources().getDrawable(R.drawable.__res_0x7f080732);
        view.getResources().getString(R.string.__res_0x7f11721d);
        ACListenerS54S0100000_17 aCListenerS54S0100000_17 = new ACListenerS54S0100000_17(this, 46);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.g, aCListenerS54S0100000_17);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.f, aCListenerS54S0100000_17);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.h, aCListenerS54S0100000_17);
        uV(this.r);
        if (this.p) {
            LinearLayout linearLayout = this.h;
            if (linearLayout != null) {
                linearLayout.setEnabled(false);
                this.h.setClickable(false);
            }
            DmtTextView dmtTextView = this.j;
            if (dmtTextView != null) {
                dmtTextView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getResources(), R.color.__res_0x7f060198));
            }
            if (this.k != null) {
                if (!TextUtils.isEmpty(this.q)) {
                    this.k.setText(this.q);
                }
                this.k.setVisibility(0);
            }
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(layoutInflater, R.layout.__res_0x7f0d12a8, viewGroup, false);
    }
}
