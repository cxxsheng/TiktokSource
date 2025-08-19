package X;

import Y.ACListenerS18S0200000_4;
import Y.AObserverS249S0100000_19;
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
import com.ss.android.ugc.aweme.familiar.feed.api.FamiliarFeedService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.multicomponent.ab.FeedFormsDescTagBgColorOptimize;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.aweme.privacy.service.PrivacyPermissionService;
import com.ss.android.ugc.aweme.util.AwemeUtilKt;
import com.ss.android.ugc.aweme.utils.ViewExtentionKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0VwG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C818050VwG extends C818380Vwn {

    /* renamed from: m, reason: collision with root package name */
    public View f2355m;
    public View n;
    public DmtTextView o;
    public ImageView p;
    public LinearLayout q;
    public View r;
    public String s;

    /* renamed from: t, reason: collision with root package name */
    public InterfaceC1657860t8P f2356t;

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

    public final void W(boolean z) {
        if (!C21629519e6.LJJJZ(this.j)) {
            View view = this.n;
            if (view != null) {
                ViewExtentionKt.LIZIZ(view, z);
            }
            View view2 = this.f2355m;
            if (view2 != null) {
                ViewExtentionKt.LIZIZ(view2, z);
            }
        }
    }

    @Override // X.C818380Vwn, X.C818150VwQ
    public final void observeVM(Fragment fragment) {
        QLiveData<C1672530tW4> qLiveData;
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        super.observeVM(fragment);
        C1655810t56 c1655810t56 = this.f;
        if (c1655810t56 != null && (qLiveData = c1655810t56.e) != null) {
            qLiveData.observe(fragment, new AObserverS249S0100000_19(this, 2));
        }
    }

    @Override // X.C818380Vwn
    public final void initView(View rootView) {
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        this.f2355m = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.yk_);
        this.n = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.yk__res_0x7f0aa08e);
        this.o = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.yk8);
        this.p = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.yk2);
        this.q = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.zy3);
        this.r = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.zxk);
    }

    @Override // X.C818380Vwn
    public final void bind(VideoItemParams videoItemParams) {
        Fragment fragment;
        int i;
        if (videoItemParams == null || (fragment = videoItemParams.fragment) == null) {
            return;
        }
        this.f2356t = FamiliarFeedService.INSTANCE.getFamiliarStoryService().LJIIL(fragment, fragment, this.h);
        Aweme aweme = videoItemParams.getAweme();
        W(true);
        try {
            Intrinsics.checkNotNull(aweme);
            if (AwemeUtilKt.LJIIL(aweme)) {
                ImageView imageView = this.p;
                if (imageView != null) {
                    imageView.setImageResource(R.drawable.__res_0x7f085bf9);
                }
                DmtTextView dmtTextView = this.o;
                if (dmtTextView != null) {
                    dmtTextView.setText(AppContextManager.INSTANCE.getApplicationContext().getString(R.string.__res_0x7f118450));
                }
            } else {
                Aweme aweme2 = this.j;
                if (C21629519e6.LJJJIL(aweme2) && C1660490tCe.LJ(aweme2)) {
                    ImageView imageView2 = this.p;
                    if (imageView2 != null) {
                        imageView2.setImageResource(R.drawable.__res_0x7f08141e);
                    }
                    DmtTextView dmtTextView2 = this.o;
                    if (dmtTextView2 != null) {
                        dmtTextView2.setText(AppContextManager.INSTANCE.getApplicationContext().getString(R.string.__res_0x7f111add));
                    }
                } else {
                    W(false);
                }
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ie.u.aw.hor.f.pre.SlidesTagTextFeedPresenter", "bi", "java/lang/Exception", ProfileManager.VERSION);
            W(false);
        }
        if (C21629519e6.LJJJIL(aweme)) {
            if (aweme != null && aweme.isStory() && FamiliarFeedService.INSTANCE.getFamiliar24StoryService().LJI(aweme)) {
                View view = this.r;
                if (view != null) {
                    view.setBackground(getView().getResources().getDrawable(R.drawable.__res_0x7f0815be));
                }
                DmtTextView dmtTextView3 = this.o;
                if (dmtTextView3 != null) {
                    dmtTextView3.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getView().getResources(), R.color.Secondary));
                }
            } else {
                if (FeedFormsDescTagBgColorOptimize.LIZ()) {
                    i = R.drawable.__res_0x7f084bc6;
                } else {
                    i = R.drawable.__res_0x7f084bc5;
                }
                View view2 = this.r;
                if (view2 != null) {
                    view2.setBackground(getView().getResources().getDrawable(i));
                }
                DmtTextView dmtTextView4 = this.o;
                if (dmtTextView4 != null) {
                    dmtTextView4.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getView().getResources(), R.color.ConstTextInverse));
                }
            }
        }
        if ((aweme != null && aweme.isAd()) || C21629519e6.LJIJI(aweme) || PrivacyPermissionService.LIZIZ.LJJIJIL(aweme) || !PhotosService.LIZIZ.LJJJ().isSlidesEnableDetail(aweme)) {
            LinearLayout linearLayout = this.q;
            if (linearLayout != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(linearLayout, null);
            }
            LinearLayout linearLayout2 = this.q;
            if (linearLayout2 != null) {
                linearLayout2.setClickable(false);
            }
            View view3 = this.f2355m;
            if (view3 != null) {
                view3.setClickable(false);
            }
        } else {
            View view4 = this.f2355m;
            if (view4 != null) {
                view4.setClickable(true);
            }
            LinearLayout linearLayout3 = this.q;
            if (linearLayout3 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(linearLayout3, new ACListenerS18S0200000_4(linearLayout3, videoItemParams, 53));
            }
        }
        V();
    }
}
