package X;

import android.content.Context;
import android.graphics.PointF;
import android.graphics.drawable.Animatable;
import android.net.Uri;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.lighten.core.ImageInfo;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.core.listener.DummyImageDisplayListener;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.download.api.ITTDownloader;
import com.ss.android.download.api.download.DownloadModel;
import com.ss.android.download.api.download.DownloadStatusChangeListener;
import com.ss.android.downloadad.api.download.AdDownloadModel;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ad.download.AppDownloadServiceDelegate;
import com.ss.android.ugc.aweme.ad.download.api.IAdAppDownloadService;
import com.ss.android.ugc.aweme.ad.indicationlink.AdIndicationButton;
import com.ss.android.ugc.aweme.ad.indicationlink.AdIndicationStateContext;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.commercialize.model.feed.model.AdLynxContainerModel;
import com.ss.android.ugc.aweme.feed.model.AppRawData;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.feed.model.IndicatorData;
import com.ss.android.ugc.aweme.feed.model.NewButtonInfo;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.193P, reason: invalid class name */
/* loaded from: classes40.dex */
public final class C193P extends FrameLayout implements View.OnClickListener {
    public Map<Integer, View> a;
    public C146D b;
    public boolean c;
    public View d;
    public InterfaceC215190193h e;
    public InterfaceC215195193m f;
    public int g;
    public final AdIndicationStateContext h;
    public final C193R i;

    public final InterfaceC215190193h getClickCallback() {
        return this.e;
    }

    public final InterfaceC215195193m getImageLoadCallback() {
        return this.f;
    }

    public final int getLinkState() {
        return this.g;
    }

    public final AdIndicationStateContext getStateContext() {
        return this.h;
    }

    private final Aweme getAweme() {
        C146D c146d = this.b;
        if (c146d != null) {
            return c146d.getAweme();
        }
        return null;
    }

    private final AwemeRawAd getAwemeRawAd() {
        Aweme aweme = getAweme();
        if (aweme != null) {
            return AwemeRawAdExtensions.LIZIZ(aweme);
        }
        return null;
    }

    private final IndicatorData getIndicatorData() {
        AwemeRawAd awemeRawAd = getAwemeRawAd();
        if (awemeRawAd != null) {
            return awemeRawAd.getIndicatorData();
        }
        return null;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        View view = this.d;
        if (view != null) {
            view.removeOnLayoutChangeListener(this.i);
        }
        LJFF();
    }

    public final void LJFF() {
        IndicatorData indicatorData;
        NewButtonInfo conversionArea;
        AppRawData appData;
        ITTDownloader iTTDownloaderLJIIJ;
        AwemeRawAd awemeRawAd = getAwemeRawAd();
        if (awemeRawAd != null && (indicatorData = awemeRawAd.getIndicatorData()) != null && (conversionArea = indicatorData.getConversionArea()) != null && (appData = conversionArea.getAppData()) != null && this.c) {
            this.c = false;
            IAdAppDownloadService iAdAppDownloadServiceLJIIL = AppDownloadServiceDelegate.LJIIL();
            if (iAdAppDownloadServiceLJIIL != null && (iTTDownloaderLJIIJ = iAdAppDownloadServiceLJIIL.LJIIJ()) != null) {
                iTTDownloaderLJIIJ.unbind(appData.getDownloadUrl(), hashCode());
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        Object parent = getParent().getParent();
        Intrinsics.checkNotNull(parent, "null cannot be cast to non-null type android.view.ViewGroup");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById((View) parent, R.id.bh4);
        this.d = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.addOnLayoutChangeListener(this.i);
        }
        LIZJ();
    }

    public final void LIZJ() {
        AppRawData appData;
        NewButtonInfo conversionArea;
        AwemeRawAd awemeRawAd = getAwemeRawAd();
        if (awemeRawAd != null && !this.c) {
            this.c = true;
            IAdAppDownloadService iAdAppDownloadServiceLJIIL = AppDownloadServiceDelegate.LJIIL();
            if (iAdAppDownloadServiceLJIIL != null) {
                ITTDownloader iTTDownloaderLJIIJ = iAdAppDownloadServiceLJIIL.LJIIJ();
                Context context = getContext();
                int iHashCode = hashCode();
                DownloadStatusChangeListener downloadStatusChangeListener = (DownloadStatusChangeListener) LIZ(R.id.e71);
                InterfaceC19773912Ic downloadDepend = iAdAppDownloadServiceLJIIL.getDownloadDepend();
                IndicatorData indicatorData = awemeRawAd.getIndicatorData();
                DownloadModel downloadModel = null;
                if (indicatorData != null && (conversionArea = indicatorData.getConversionArea()) != null) {
                    appData = conversionArea.getAppData();
                } else {
                    appData = null;
                }
                AdDownloadModel adDownloadModelLJIIJ = downloadDepend.LJIIJ(awemeRawAd, appData);
                if (adDownloadModelLJIIJ != null) {
                    adDownloadModelLJIIJ.setSdkMonitorScene("ad_feed_indication_link");
                    downloadModel = adDownloadModelLJIIJ;
                }
                iTTDownloaderLJIIJ.bind(context, iHashCode, downloadStatusChangeListener, downloadModel);
            }
        }
    }

    public final void setClickCallback(InterfaceC215190193h interfaceC215190193h) {
        this.e = interfaceC215190193h;
    }

    public final void setImageLoadCallback(InterfaceC215195193m interfaceC215195193m) {
        this.f = interfaceC215195193m;
    }

    public final void setIndicationLinkVM(C21403118ig c21403118ig) {
        this.h.LJII = c21403118ig;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZLLL(this, view);
        } else {
            OperateMonitor.onClick(view, C193P.class.getName());
            LIZLLL(this, view);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v6, types: [X.193R] */
    public C193P(FragmentActivity context) {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = new LinkedHashMap();
        this.g = 1;
        View.inflate(context, R.layout.__res_0x7f0d1fb7, this);
        this.h = new AdIndicationStateContext(this);
        this.i = new View.OnLayoutChangeListener() { // from class: X.193R
            @Override // android.view.View.OnLayoutChangeListener
            public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
                C193Z c193z;
                AdIndicationStateContext stateContext = this.a.getStateContext();
                if (Intrinsics.areEqual(stateContext.LJ, "ConversionAreaState")) {
                    C193Z c193z2 = stateContext.LJJIJ.get("ConversionAreaState");
                    if ((c193z2 instanceof C193Q) && (c193z = c193z2) != null) {
                        AdIndicationStateContext adIndicationStateContext = c193z.LIZ;
                        if (adIndicationStateContext.LJIIIIZZ) {
                            PointF pointFLIZ = adIndicationStateContext.LIZ();
                            C193P target = c193z.LIZ.LIZ;
                            float f = pointFLIZ.y;
                            Intrinsics.checkNotNullParameter(target, "target");
                            ViewPropertyAnimator viewPropertyAnimatorTranslationY = target.animate().translationY(f);
                            Intrinsics.checkNotNullExpressionValue(viewPropertyAnimatorTranslationY, "translationY(...)");
                            viewPropertyAnimatorTranslationY.start();
                        }
                    }
                }
            }
        };
    }

    public final View LIZ(int i) {
        if (this.a == null) {
            this.a = new LinkedHashMap();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = this.a.get(Integer.valueOf(i));
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, i);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                this.a.put(Integer.valueOf(i), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            } else {
                return null;
            }
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ad.ind8.AdIndicationLinkView", "com_ss_android_ugc_aweme_ad_indicationlink_AdIndicationLinkView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void setLinkState(int i) {
        this.g = i;
        if (i == 1) {
            LIZ(R.id.oom).setClickable(true);
            LIZ(R.id.v_s).setClickable(false);
        } else {
            LIZ(R.id.oom).setClickable(false);
            LIZ(R.id.v_s).setClickable(true);
        }
    }

    public final void LIZIZ(C146D provider) {
        AdLynxContainerModel adLynxContainerModel;
        String source;
        String title;
        String buttonText;
        String buttonBackgroundColor;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        UrlModel indicatorIcon;
        NewButtonInfo conversionArea;
        NewButtonInfo conversionArea2;
        String buttonText2;
        NewButtonInfo conversionArea3;
        NewButtonInfo conversionArea4;
        NewButtonInfo conversionArea5;
        List<AdLynxContainerModel> adLynxContainerModel2;
        Object next;
        Intrinsics.checkNotNullParameter(provider, "provider");
        this.b = provider;
        this.h.LJFF = getIndicatorData();
        AdIndicationStateContext adIndicationStateContext = this.h;
        AwemeRawAd awemeRawAd = getAwemeRawAd();
        ViewGroup.MarginLayoutParams marginLayoutParams2 = null;
        if (awemeRawAd != null && (adLynxContainerModel2 = awemeRawAd.getAdLynxContainerModel()) != null) {
            Iterator<T> it = adLynxContainerModel2.iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    if (((AdLynxContainerModel) next).getLynxType() == 13) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            adLynxContainerModel = (AdLynxContainerModel) next;
        } else {
            adLynxContainerModel = null;
        }
        adIndicationStateContext.LJIIJ = adLynxContainerModel;
        TextView textView = (TextView) LIZ(R.id.e75);
        IndicatorData indicatorData = getIndicatorData();
        String str = "";
        if (indicatorData == null || (conversionArea5 = indicatorData.getConversionArea()) == null || (source = conversionArea5.getSource()) == null) {
            source = "";
        }
        textView.setText(source);
        TextView textView2 = (TextView) LIZ(R.id.e73);
        IndicatorData indicatorData2 = getIndicatorData();
        if (indicatorData2 == null || (conversionArea4 = indicatorData2.getConversionArea()) == null || (title = conversionArea4.getTitle()) == null) {
            title = "";
        }
        textView2.setText(title);
        AdIndicationButton adIndicationButton = (AdIndicationButton) LIZ(R.id.e71);
        IndicatorData indicatorData3 = getIndicatorData();
        if (indicatorData3 == null || (conversionArea3 = indicatorData3.getConversionArea()) == null || (buttonText = conversionArea3.getButtonText()) == null) {
            buttonText = "";
        }
        adIndicationButton.setText(buttonText);
        AdIndicationButton adIndicationButton2 = (AdIndicationButton) LIZ(R.id.e71);
        IndicatorData indicatorData4 = getIndicatorData();
        if (indicatorData4 != null && (conversionArea2 = indicatorData4.getConversionArea()) != null && (buttonText2 = conversionArea2.getButtonText()) != null) {
            str = buttonText2;
        }
        adIndicationButton2.setIdleText(str);
        AdIndicationButton adIndicationButton3 = (AdIndicationButton) LIZ(R.id.e71);
        IndicatorData indicatorData5 = getIndicatorData();
        if (indicatorData5 == null || (conversionArea = indicatorData5.getConversionArea()) == null || (buttonBackgroundColor = conversionArea.getButtonBackgroundColor()) == null) {
            buttonBackgroundColor = "#14ffffff";
        }
        adIndicationButton3.setIdleColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(buttonBackgroundColor));
        IndicatorData indicatorData6 = getIndicatorData();
        if (indicatorData6 != null && (indicatorIcon = indicatorData6.getIndicatorIcon()) != null) {
            LJ((SmartImageView) LIZ(R.id.ook), indicatorIcon);
            LJ((SmartImageView) LIZ(R.id.v_q), indicatorIcon);
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(LIZ(R.id.oom), this);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(LIZ(R.id.v_s), this);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(LIZ(R.id.e75), this);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(LIZ(R.id.e73), this);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(LIZ(R.id.e70), this);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(LIZ(R.id.e71), this);
        ((TextView) LIZ(R.id.e75)).setMaxWidth(UserPublishActiveness.INVALID_VALUE);
        ((TextView) LIZ(R.id.e73)).setMaxWidth(UserPublishActiveness.INVALID_VALUE);
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        C1830930xdY c1830930xdYLIZIZ = C1830920xdX.LIZIZ(context, 2, (TextView) LIZ(R.id.e75), (TextView) LIZ(R.id.e73));
        ((TextView) LIZ(R.id.e75)).setMaxWidth(c1830930xdYLIZIZ.LIZIZ);
        ((TextView) LIZ(R.id.e73)).setMaxWidth(c1830930xdYLIZIZ.LIZIZ);
        View viewLIZ = LIZ(R.id.e70);
        ViewGroup.LayoutParams layoutParams = LIZ(R.id.e70).getLayoutParams();
        layoutParams.width = c1830930xdYLIZIZ.LIZ;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewLIZ, layoutParams);
        View viewLIZ2 = LIZ(R.id.e72);
        ViewGroup.LayoutParams layoutParams2 = LIZ(R.id.e72).getLayoutParams();
        if ((layoutParams2 instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams2) != null) {
            marginLayoutParams.leftMargin = c1830930xdYLIZIZ.LIZJ;
            marginLayoutParams2 = marginLayoutParams;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewLIZ2, marginLayoutParams2);
    }

    public final void LJ(SmartImageView view, UrlModel model) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(model, "model");
        LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(C2227308hI.LIZ(model));
        lightenImageRequestBuilderLoad.callerId("AdIndicationLink");
        lightenImageRequestBuilderLoad.into(view);
        lightenImageRequestBuilderLoad.display(new DummyImageDisplayListener() { // from class: X.193g
            @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
            public final void onFailed(Uri uri, View view2, Throwable th) {
                InterfaceC215195193m imageLoadCallback = this.LIZIZ.getImageLoadCallback();
                if (imageLoadCallback != null) {
                    imageLoadCallback.onFailed();
                }
            }

            @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
            public final void onComplete(Uri uri, View view2, ImageInfo imageInfo, Animatable animatable) {
                InterfaceC215195193m imageLoadCallback = this.LIZIZ.getImageLoadCallback();
                if (imageLoadCallback != null) {
                    imageLoadCallback.onComplete();
                }
            }
        });
    }

    public static void LIZLLL(C193P c193p, View view) {
        Integer numValueOf;
        InterfaceC215190193h interfaceC215190193h;
        c193p.getClass();
        String simpleName = null;
        if (view != null && (numValueOf = Integer.valueOf(view.getId())) != null) {
            if (numValueOf.intValue() != R.id.v_s && numValueOf.intValue() != R.id.oom) {
                if (numValueOf.intValue() == R.id.e73) {
                    InterfaceC215190193h interfaceC215190193h2 = c193p.e;
                    if (interfaceC215190193h2 != null) {
                        interfaceC215190193h2.LIZJ();
                    }
                } else if (numValueOf.intValue() == R.id.e75) {
                    InterfaceC215190193h interfaceC215190193h3 = c193p.e;
                    if (interfaceC215190193h3 != null) {
                        interfaceC215190193h3.LIZLLL();
                    }
                } else if (numValueOf.intValue() == R.id.e71) {
                    AdIndicationButton adIndicationButton = (AdIndicationButton) c193p.LIZ(R.id.e71);
                    Aweme aweme = c193p.getAweme();
                    if (aweme != null && AwemeRawAdExtensions.LJII(aweme) && adIndicationButton.getDisplayMode() == 0) {
                        ((C19592211eH) C21400218iD.LJII()).LIZIZ(c193p.getAwemeRawAd(), adIndicationButton.getText(), "draw_ad");
                    }
                    InterfaceC215190193h interfaceC215190193h4 = c193p.e;
                    if (interfaceC215190193h4 != null) {
                        interfaceC215190193h4.LIZ();
                    }
                } else if (numValueOf.intValue() == R.id.e70 && (interfaceC215190193h = c193p.e) != null) {
                    interfaceC215190193h.LJ();
                }
            } else if (Intrinsics.areEqual(c193p.h.LJ, "TrackState")) {
                InterfaceC215190193h interfaceC215190193h5 = c193p.e;
                if (interfaceC215190193h5 != null) {
                    interfaceC215190193h5.LJFF();
                }
            } else {
                InterfaceC215190193h interfaceC215190193h6 = c193p.e;
                if (interfaceC215190193h6 != null) {
                    interfaceC215190193h6.LIZIZ();
                }
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(c193p.toString());
                sb.append(',');
                if (view != null) {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ad.ind8.AdIndicationLinkView", "com_ss_android_ugc_aweme_ad_indicationlink_AdIndicationLinkView_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }
}
