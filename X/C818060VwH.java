package X;

import Y.ACListenerS6S0300000_4;
import Y.AObserverS249S0100000_19;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.aweme.photos.service.PhotosService;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.multicomponent.ab.FeedFormsDescTagBgColorOptimize;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.aweme.privacy.service.PrivacyPermissionService;
import com.ss.android.ugc.aweme.util.AwemeUtilKt;
import com.ss.android.ugc.aweme.utils.ViewExtentionKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0VwH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C818060VwH extends C818380Vwn {

    /* renamed from: m, reason: collision with root package name */
    public View f2357m;
    public View n;
    public DmtTextView o;
    public ImageView p;
    public LinearLayout q;
    public View r;
    public String s;

    public final void V() {
        String string;
        InterfaceC1658650t9g interfaceC1658650t9gLJIILIIL;
        DmtTextView dmtTextView;
        CharSequence text;
        DmtTextView dmtTextView2 = this.o;
        Integer numValueOf = null;
        if (dmtTextView2 != null && (text = dmtTextView2.getText()) != null) {
            string = text.toString();
        } else {
            string = null;
        }
        this.s = string;
        if (string != null) {
            numValueOf = Integer.valueOf(string.length());
        }
        if (C0G0D.LJI(numValueOf) <= 2 && (interfaceC1658650t9gLJIILIIL = C1ISK.LIZIZ.LJIILIIL()) != null && interfaceC1658650t9gLJIILIIL.LJIIIIZZ(this.videoItemParams.getAweme()) && (dmtTextView = this.o) != null) {
            dmtTextView.setText(interfaceC1658650t9gLJIILIIL.LJIIIZ(this.videoItemParams.getAweme(), this.s));
        }
    }

    @Override // X.C818380Vwn, X.C818150VwQ
    public final void observeVM(Fragment fragment) {
        QLiveData<C1672530tW4> qLiveData;
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        super.observeVM(fragment);
        C1655810t56 c1655810t56 = this.f;
        if (c1655810t56 != null && (qLiveData = c1655810t56.e) != null) {
            qLiveData.observe(fragment, new AObserverS249S0100000_19(this, 0));
        }
    }

    @Override // X.C818380Vwn
    public final void initView(View rootView) {
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        this.f2357m = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.yk_);
        this.n = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.yk__res_0x7f0aa08e);
        this.o = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.yk8);
        this.p = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.yk2);
        this.q = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.zy3);
        this.r = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.zxk);
    }

    @Override // X.C818380Vwn
    public final void bind(VideoItemParams videoItemParams) throws Resources.NotFoundException {
        boolean z;
        Drawable drawable;
        int i;
        Boolean boolValueOf;
        if (videoItemParams == null) {
            return;
        }
        Aweme aweme = videoItemParams.getAweme();
        if (!C21629519e6.LJJJZ(this.j)) {
            View view = this.n;
            if (view != null) {
                ViewExtentionKt.LIZIZ(view, true);
            }
            View view2 = this.f2357m;
            if (view2 != null) {
                ViewExtentionKt.LIZIZ(view2, true);
            }
        }
        if (aweme != null && aweme.isOriginText) {
            z = true;
        } else {
            z = false;
        }
        int i2 = R.drawable.__res_0x7f085bf9;
        if (z) {
            DmtTextView dmtTextView = this.o;
            if (dmtTextView != null) {
                dmtTextView.setText("文字");
            }
            Drawable drawable2 = getView().getResources().getDrawable(R.drawable.__res_0x7f085bf9);
            ImageView imageView = this.p;
            if (imageView != null) {
                imageView.setImageDrawable(drawable2);
            }
        } else {
            String strLJFF = C1664950tJq.LJFF(videoItemParams.getAweme());
            DmtTextView dmtTextView2 = this.o;
            if (dmtTextView2 != null) {
                dmtTextView2.setText(strLJFF);
            }
            Aweme aweme2 = videoItemParams.getAweme();
            try {
                Resources resources = AppContextManager.INSTANCE.getApplicationContext().getResources();
                if (aweme2 != null) {
                    boolValueOf = Boolean.valueOf(AwemeUtilKt.LJIIL(aweme2));
                } else {
                    boolValueOf = null;
                }
                if (!C0G0D.LIZLLL(boolValueOf)) {
                    if (C21629519e6.LJJJJZI(aweme2)) {
                        i2 = R.drawable.__res_0x7f08141e;
                    } else {
                        i2 = R.drawable.__res_0x7f085bfa;
                    }
                }
                drawable = resources.getDrawable(i2, null);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.ie.u.aw.hor.hor5", "gphtagic", "java/lang/Throwable", ProfileManager.VERSION);
                drawable = AppContextManager.INSTANCE.getApplicationContext().getResources().getDrawable(R.drawable.__res_0x7f085bfa, null);
            }
            ImageView imageView2 = this.p;
            if (imageView2 != null) {
                imageView2.setImageDrawable(drawable);
            }
            boolean z2 = !TextUtils.isEmpty(strLJFF);
            if (!C21629519e6.LJJJZ(this.j)) {
                View view3 = this.n;
                if (view3 != null) {
                    ViewExtentionKt.LIZIZ(view3, z2);
                }
                View view4 = this.f2357m;
                if (view4 != null) {
                    ViewExtentionKt.LIZIZ(view4, z2);
                }
            }
            if (C21629519e6.LJJJIL(aweme)) {
                if (FeedFormsDescTagBgColorOptimize.LIZ()) {
                    i = R.drawable.__res_0x7f084bc6;
                } else {
                    i = R.drawable.__res_0x7f084bc5;
                }
                View view5 = this.r;
                if (view5 != null) {
                    view5.setBackground(getView().getResources().getDrawable(i));
                }
                DmtTextView dmtTextView3 = this.o;
                if (dmtTextView3 != null) {
                    dmtTextView3.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getView().getResources(), R.color.ConstTextInverse));
                }
            }
        }
        if (aweme == null || aweme.isDelete() || aweme.isAd() || C21629519e6.LJIJI(aweme) || PrivacyPermissionService.LIZIZ.LJJIJIL(aweme) || ((aweme.isOriginText && !C208900kW.LIZ) || !PhotosService.LIZIZ.LJJJ().isSlidesEnableDetail(aweme))) {
            LinearLayout linearLayout = this.q;
            if (linearLayout != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(linearLayout, null);
            }
            LinearLayout linearLayout2 = this.q;
            if (linearLayout2 != null) {
                linearLayout2.setClickable(false);
            }
            View view6 = this.f2357m;
            if (view6 != null) {
                view6.setClickable(false);
            }
        } else {
            View view7 = this.f2357m;
            if (view7 != null) {
                view7.setClickable(true);
            }
            LinearLayout linearLayout3 = this.q;
            if (linearLayout3 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(linearLayout3, new ACListenerS6S0300000_4(linearLayout3, this, videoItemParams, 9));
            }
        }
        V();
    }
}
