package X;

import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.ImageView;
import androidx.core.graphics.drawable.DrawableCompat;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.familiar.feed.api.FamiliarFeedService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.multicomponent.ab.FeedFormsDescTagBgColorOptimize;
import com.ss.android.ugc.aweme.kiwi.flux.FluxComponentLifecycle;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.privacy.service.PrivacyPermissionService;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Vw9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C817980Vw9 extends C818150VwQ {
    public boolean a;
    public VideoItemParams b;
    public DmtTextView c;
    public ImageView d;
    public View e;

    public static boolean T(Aweme aweme) {
        if (aweme.isStory() && FamiliarFeedService.INSTANCE.getFamiliar24StoryService().LJI(aweme) && !aweme.isDelete() && !PrivacyPermissionService.LIZIZ.LIZ(aweme)) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter, X.InterfaceC791860Uv7, X.InterfaceC791880Uv9
    public void onLifecycleEvent(FluxComponentLifecycle.Event event) {
        View view;
        Intrinsics.checkNotNullParameter(event, "event");
        super.onLifecycleEvent(event);
        if (event == FluxComponentLifecycle.Event.ON_CREATE) {
            InterfaceC818090VwK componentContext = getComponentContext();
            if (componentContext != null && (view = componentContext.getView()) != null) {
                C816580Vtt.LIZ(view);
            } else {
                C1240920iHv.LIZJ("FeedLivePhotoPresenter onLifecycleEvent: view is null", null);
            }
        }
    }

    @Override // X.C818150VwQ
    public final void onBindSafe(QModel qModel) {
        VideoItemParams videoItemParams;
        int i;
        if (qModel == null) {
            return;
        }
        DmtTextView dmtTextView = null;
        if (qModel instanceof VideoItemParams) {
            videoItemParams = (VideoItemParams) qModel;
        } else {
            videoItemParams = null;
        }
        this.b = videoItemParams;
        boolean z = true;
        if (!this.a) {
            this.a = true;
            View view = getView();
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.pbc);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
            this.c = (DmtTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.pbb);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
            this.d = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
            Intrinsics.checkNotNullExpressionValue(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.zy3), "findViewById(...)");
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.zxk);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
            this.e = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        }
        VideoItemParams videoItemParams2 = this.b;
        if (videoItemParams2 != null) {
            Aweme aweme = videoItemParams2.getAweme();
            try {
                Intrinsics.checkNotNull(aweme);
                if (T(aweme)) {
                    AppContextManager appContextManager = AppContextManager.INSTANCE;
                    Drawable drawableMutate = appContextManager.getApplicationContext().getResources().getDrawable(R.drawable.__res_0x7f08141e, null).mutate();
                    DrawableCompat.setTint(drawableMutate, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(appContextManager.getApplicationContext().getResources(), R.color.Secondary));
                    Intrinsics.checkNotNullExpressionValue(drawableMutate, "also(...)");
                    ImageView imageView = this.d;
                    if (imageView == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mTagIcon");
                        imageView = null;
                    }
                    imageView.setImageDrawable(drawableMutate);
                } else {
                    ImageView imageView2 = this.d;
                    if (imageView2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mTagIcon");
                        imageView2 = null;
                    }
                    imageView2.setImageDrawable(AppContextManager.INSTANCE.getApplicationContext().getResources().getDrawable(R.drawable.__res_0x7f08141e, null));
                }
                if (T(aweme)) {
                    View view2 = this.e;
                    if (view2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mTagBg");
                        view2 = null;
                    }
                    AppContextManager appContextManager2 = AppContextManager.INSTANCE;
                    view2.setBackground(appContextManager2.getApplicationContext().getResources().getDrawable(R.drawable.__res_0x7f0815be, null));
                    DmtTextView dmtTextView2 = this.c;
                    if (dmtTextView2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mTagText");
                        dmtTextView2 = null;
                    }
                    dmtTextView2.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(appContextManager2.getApplicationContext().getResources(), R.color.Secondary));
                } else {
                    if (FeedFormsDescTagBgColorOptimize.LIZ()) {
                        i = R.drawable.__res_0x7f08154d;
                    } else {
                        i = R.drawable.__res_0x7f08154c;
                    }
                    View view3 = this.e;
                    if (view3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mTagBg");
                        view3 = null;
                    }
                    AppContextManager appContextManager3 = AppContextManager.INSTANCE;
                    view3.setBackground(appContextManager3.getApplicationContext().getResources().getDrawable(i, null));
                    DmtTextView dmtTextView3 = this.c;
                    if (dmtTextView3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mTagText");
                        dmtTextView3 = null;
                    }
                    dmtTextView3.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(appContextManager3.getApplicationContext().getResources(), R.color.ConstTextInverse));
                }
                InterfaceC1658650t9g interfaceC1658650t9gLJIILIIL = C1ISK.LIZIZ.LJIILIIL();
                if (interfaceC1658650t9gLJIILIIL == null || !interfaceC1658650t9gLJIILIIL.LJIIIIZZ(aweme)) {
                    z = false;
                }
                if (z) {
                    DmtTextView dmtTextView4 = this.c;
                    if (dmtTextView4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mTagText");
                    } else {
                        dmtTextView = dmtTextView4;
                    }
                    dmtTextView.setText(interfaceC1658650t9gLJIILIIL.LJIIIZ(aweme, AppContextManager.INSTANCE.getApplicationContext().getResources().getText(R.string.__res_0x7f111add).toString()));
                    return;
                }
                DmtTextView dmtTextView5 = this.c;
                if (dmtTextView5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mTagText");
                } else {
                    dmtTextView = dmtTextView5;
                }
                dmtTextView.setText(AppContextManager.INSTANCE.getApplicationContext().getResources().getText(R.string.__res_0x7f111add));
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.q.pre.fee244", "bi", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
    }
}
