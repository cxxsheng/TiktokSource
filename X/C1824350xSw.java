package X;

import Y.ACListenerS40S0100000_2;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.ImageView;
import androidx.core.content.ContextCompat;
import androidx.drawerlayout.widget.DrawerLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.android.xr.business.user.XrUserManager;
import com.bytedance.android.xr.fusion.DismissType;
import com.bytedance.android.xr.fusion.feedshare.together.FeedShareSpreadGuideLandScapeDialog$initSlideView$4;
import com.bytedance.android.xr.log.XrRtcLogger;
import com.bytedance.android.xr.widget.OvalClipImageView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.ALambdaS903S0100000_19;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;

/* renamed from: X.0xSw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1824350xSw extends Fragment {
    public DrawerLayout c;
    public ViewGroup d;
    public OvalClipImageView e;
    public ImageView f;
    public DmtTextView g;
    public DmtTextView h;
    public DmtTextView j;

    public C1824350xSw() {
        DismissType dismissType = DismissType.DEFAULT;
    }

    @Override // androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        OvalClipImageView ovalClipImageView;
        ImageView imageView;
        DmtTextView dmtTextView;
        DmtTextView dmtTextView2;
        DmtTextView dmtTextView3;
        C20956082t c20956082tLIZ;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        Intrinsics.checkNotNullParameter(view, "view");
        ViewGroup viewGroup = this.d;
        if (viewGroup != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id._5eg_res_0x7f0acbae)) != null) {
            ViewGroup.LayoutParams layoutParams = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.getLayoutParams();
            layoutParams.width = (int) UIUtils.dip2Px(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.getContext(), 315.0f);
            layoutParams.height = -1;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, layoutParams);
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setBackground(ContextCompat.getDrawable(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.getContext(), R.color.ConstTextInverse));
        }
        DrawerLayout drawerLayout = this.c;
        if (drawerLayout != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(drawerLayout, R.id.qen)) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new ACListenerS40S0100000_2(this, 998));
        }
        DrawerLayout drawerLayout2 = this.c;
        if (drawerLayout2 != null) {
            drawerLayout2.addDrawerListener(new DrawerLayout.DrawerListener() { // from class: X.0xSx
                @Override // androidx.drawerlayout.widget.DrawerLayout.DrawerListener
                public final void onDrawerOpened(View drawerView) {
                    Intrinsics.checkNotNullParameter(drawerView, "drawerView");
                }

                @Override // androidx.drawerlayout.widget.DrawerLayout.DrawerListener
                public final void onDrawerSlide(View drawerView, float f) {
                    Intrinsics.checkNotNullParameter(drawerView, "drawerView");
                }

                @Override // androidx.drawerlayout.widget.DrawerLayout.DrawerListener
                public final void onDrawerStateChanged(int i) {
                }

                @Override // androidx.drawerlayout.widget.DrawerLayout.DrawerListener
                public final void onDrawerClosed(View drawerView) {
                    Intrinsics.checkNotNullParameter(drawerView, "drawerView");
                    this.LIZ.getClass();
                }
            });
        }
        String strLIZ = null;
        String strLIZLLL = null;
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.MainScope(), Dispatchers.getMain(), null, new FeedShareSpreadGuideLandScapeDialog$initSlideView$4(this, null), 2, null);
        ViewGroup viewGroup2 = this.d;
        if (viewGroup2 != null) {
            ovalClipImageView = (OvalClipImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup2, R.id.user_avatar);
        } else {
            ovalClipImageView = null;
        }
        this.e = ovalClipImageView;
        ViewGroup viewGroup3 = this.d;
        if (viewGroup3 != null) {
            imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup3, R.id.close);
        } else {
            imageView = null;
        }
        this.f = imageView;
        ViewGroup viewGroup4 = this.d;
        if (viewGroup4 != null) {
            dmtTextView = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup4, R.id.b5b);
        } else {
            dmtTextView = null;
        }
        this.g = dmtTextView;
        ViewGroup viewGroup5 = this.d;
        if (viewGroup5 != null) {
            dmtTextView2 = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup5, R.id.d5y);
        } else {
            dmtTextView2 = null;
        }
        this.h = dmtTextView2;
        ViewGroup viewGroup6 = this.d;
        if (viewGroup6 != null) {
            dmtTextView3 = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup6, R.id.ob2);
        } else {
            dmtTextView3 = null;
        }
        this.j = dmtTextView3;
        ImageView imageView2 = this.f;
        if (imageView2 != null) {
            imageView2.setVisibility(8);
        }
        DmtTextView dmtTextView4 = this.g;
        if (dmtTextView4 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(dmtTextView4, C1812040x95.LIZ(new ALambdaS903S0100000_19(this, 53)));
        }
        DmtTextView dmtTextView5 = this.h;
        if (dmtTextView5 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(dmtTextView5, C1812040x95.LIZ(new ALambdaS903S0100000_19(this, 54)));
        }
        OvalClipImageView ovalClipImageView2 = this.e;
        if (ovalClipImageView2 != null) {
            C1824700xTV c1824700xTVLIZ = XrUserManager.LIZ();
            if (c1824700xTVLIZ != null && (c20956082tLIZ = c1824700xTVLIZ.LIZ()) != null) {
                strLIZ = c20956082tLIZ.LIZ();
            }
            ovalClipImageView2.LJI(Integer.valueOf(C1814110xCQ.LIZJ(40)), Integer.valueOf(C1814110xCQ.LIZJ(40)), strLIZ);
        }
        DmtTextView dmtTextView6 = this.j;
        if (dmtTextView6 != null) {
            C1824700xTV c1824700xTVLIZ2 = XrUserManager.LIZ();
            if (c1824700xTVLIZ2 != null) {
                strLIZLLL = c1824700xTVLIZ2.LIZLLL();
            }
            dmtTextView6.setText(strLIZLLL);
        }
        super.onViewCreated(view, bundle);
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) throws Throwable {
        ViewGroup viewGroup2;
        Window window;
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        try {
            FragmentActivity activity = getActivity();
            if (activity != null) {
                window = activity.getWindow();
            } else {
                window = null;
            }
            if (window != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_addFlags(window, Integer.MIN_VALUE);
            }
            if (window != null) {
                window.setStatusBarColor(0);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.x.fus.fee5.tog1.fee347", "sewistabarcol", "java/lang/Exception", ProfileManager.VERSION);
            C1822560xQ3.LIZLLL(XrRtcLogger.LIZ, "FeedShareSpreadGuideLandScapeDialog", e.toString(), null, 4);
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d4570, viewGroup, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "null cannot be cast to non-null type androidx.drawerlayout.widget.DrawerLayout");
        this.c = (DrawerLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d456f, viewGroup, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2, "null cannot be cast to non-null type android.view.ViewGroup");
        this.d = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2;
        DrawerLayout drawerLayout = this.c;
        if (drawerLayout != null && (viewGroup2 = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(drawerLayout, R.id.qrw)) != null) {
            viewGroup2.addView(this.d);
        }
        return this.c;
    }
}
