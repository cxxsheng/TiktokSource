package X;

import Y.ACListenerS81S0100000_44;
import Y.ADListenerS724S0100000_44;
import android.app.Activity;
import android.content.DialogInterface;
import android.view.Window;
import android.view.WindowManager;
import android.widget.RelativeLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.ad.rewarded.api.ILynxComponentContainerDelegate;
import com.bytedance.android.ad.rewarded.settings.BDARSettingsManager;
import com.bytedance.android.ad.rewarded.settings.BDARSettingsModel;
import com.ss.android.excitingvideo.InsertScreenView;
import com.ss.android.excitingvideo.dynamicad.video.LynxVideoController;
import com.ss.android.excitingvideo.interstitial.CloseType;
import com.ss.android.excitingvideo.interstitial.IInterstitialAd;
import com.ss.android.excitingvideo.interstitial.InterstitialAdDialog;
import com.ss.android.excitingvideo.interstitial.InterstitialAdParams;
import com.ss.android.excitingvideo.model.VideoAd;
import com.ss.android.excitingvideo.model.data.ComponentLayoutParams;
import com.ss.android.excitingvideo.monitor.ExcitingSdkMonitorUtils;
import com.ss.android.excitingvideo.utils.UIUtils;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.18u7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21474018u7 implements IInterstitialAd {
    public final Activity LIZ;
    public final VideoAd LIZIZ;
    public final InterstitialAdParams LIZJ;
    public final C21463218sN LIZLLL;
    public final AtomicBoolean LJ;
    public Pair<Integer, Integer> LJFF;
    public final InterstitialAdDialog LJI;
    public CloseType LJII;

    @Override // com.ss.android.excitingvideo.interstitial.IInterstitialAd
    public final void show() {
        GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(this.LJI);
    }

    @Override // com.ss.android.excitingvideo.interstitial.IInterstitialAd
    public final void hide() {
        this.LJII = CloseType.UNKNOWN;
        this.LJI.dismiss();
    }

    @Override // com.ss.android.excitingvideo.interstitial.IInterstitialAd
    public final void release() throws JSONException {
        C21463218sN c21463218sN = this.LIZLLL;
        LynxVideoController lynxVideoController = c21463218sN.f4482m;
        if (lynxVideoController != null) {
            lynxVideoController.release();
        }
        c21463218sN.q = null;
        c21463218sN.a.releaseTemplateReadTask();
        ExcitingSdkMonitorUtils.monitorAdLifecycleTimestamp(c21463218sN.a);
    }

    public final void LIZ(InterstitialAdDialog interstitialAdDialog) {
        Window window;
        if (!this.LIZ.isDestroyed() && (window = interstitialAdDialog.getWindow()) != null) {
            WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams();
            layoutParams.copyFrom(window.getAttributes());
            layoutParams.width = (int) UIUtils.dip2Px(interstitialAdDialog.getContext(), this.LJFF.getFirst().intValue());
            layoutParams.height = (int) UIUtils.dip2Px(interstitialAdDialog.getContext(), this.LJFF.getSecond().intValue());
            window.setAttributes(layoutParams);
        }
    }

    /* JADX WARN: Type inference failed for: r7v0, types: [X.18uE] */
    public C21474018u7(Activity activity, VideoAd ad, InterstitialAdParams params) throws JSONException {
        boolean zLIZ;
        C2024407pf c2024407pfLJJ;
        C2024407pf c2024407pfLJJ2;
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(ad, "ad");
        Intrinsics.checkNotNullParameter(params, "params");
        this.LIZ = activity;
        this.LIZIZ = ad;
        this.LIZJ = params;
        ?? r7 = new ILynxComponentContainerDelegate() { // from class: X.18uE
            @Override // com.bytedance.android.ad.rewarded.api.ILynxComponentContainerDelegate
            public final void setLayout(ComponentLayoutParams layoutParams) {
                int iIntValue;
                int iIntValue2;
                Intrinsics.checkNotNullParameter(layoutParams, "layoutParams");
                C21474018u7 c21474018u7 = this.LIZ;
                Integer numLJII = layoutParams.LJII();
                if (numLJII != null) {
                    iIntValue = numLJII.intValue();
                } else {
                    iIntValue = this.LIZ.LJFF.getFirst().intValue();
                }
                Integer numValueOf = Integer.valueOf(iIntValue);
                Integer numLIZ = layoutParams.LIZ();
                if (numLIZ != null) {
                    iIntValue2 = numLIZ.intValue();
                } else {
                    iIntValue2 = this.LIZ.LJFF.getSecond().intValue();
                }
                Pair<Integer, Integer> pair = new Pair<>(numValueOf, Integer.valueOf(iIntValue2));
                if (c21474018u7.LJFF.getFirst().intValue() != pair.getFirst().intValue() || c21474018u7.LJFF.getSecond().intValue() != pair.getSecond().intValue()) {
                    c21474018u7.LJFF = pair;
                    if (c21474018u7.LJI.isShowing()) {
                        c21474018u7.LIZ(c21474018u7.LJI);
                    } else {
                        c21474018u7.LJ.set(true);
                    }
                }
            }
        };
        JSONObject jSONObject = new JSONObject();
        jSONObject.putOpt("is_vertical", Boolean.valueOf(params.LIZIZ));
        C21463218sN c21463218sN = new C21463218sN(activity, ad, r7, jSONObject, new ACListenerS81S0100000_44(this, 39));
        this.LIZLLL = c21463218sN;
        this.LJ = new AtomicBoolean(false);
        boolean zLIZ2 = true;
        this.LJFF = new Pair<>(1, 1);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(c21463218sN, new RelativeLayout.LayoutParams(-1, -1));
        final InterstitialAdDialog interstitialAdDialog = new InterstitialAdDialog(activity, c21463218sN);
        interstitialAdDialog.setOnShowListener(new DialogInterface.OnShowListener() { // from class: X.18uR
            @Override // android.content.DialogInterface.OnShowListener
            public final void onShow(DialogInterface dialogInterface) {
                C21474018u7 this$0 = this.a;
                InterstitialAdDialog alertDialog = interstitialAdDialog;
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                Intrinsics.checkNotNullParameter(alertDialog, "$alertDialog");
                InsertScreenView.IViewShowListener iViewShowListener = this$0.LIZJ.LIZLLL;
                if (iViewShowListener != null) {
                    iViewShowListener.onShow();
                }
                if (this$0.LJ.get()) {
                    this$0.LIZ(alertDialog);
                }
            }
        });
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_setOnDismissListener_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_setOnDismissListener(interstitialAdDialog, new ADListenerS724S0100000_44(this, 7));
        GlobalProxyLancet.com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_setOnCancelListener(interstitialAdDialog, new DialogInterface.OnCancelListener() { // from class: X.18uY
            @Override // android.content.DialogInterface.OnCancelListener
            public final void onCancel(DialogInterface dialogInterface) {
                C21474018u7 this$0 = this.a;
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                this$0.LJII = CloseType.CANCEL;
            }
        });
        BDARSettingsManager bDARSettingsManager = BDARSettingsManager.INSTANCE;
        BDARSettingsModel settings = bDARSettingsManager.getSettings();
        if (settings != null && (c2024407pfLJJ2 = settings.LJJ()) != null) {
            zLIZ = c2024407pfLJJ2.LIZ();
        } else {
            zLIZ = true;
        }
        interstitialAdDialog.setCanceledOnTouchOutside(zLIZ);
        BDARSettingsModel settings2 = bDARSettingsManager.getSettings();
        if (settings2 != null && (c2024407pfLJJ = settings2.LJJ()) != null) {
            zLIZ2 = c2024407pfLJJ.LIZ();
        }
        interstitialAdDialog.setCancelable(zLIZ2);
        LIZ(interstitialAdDialog);
        this.LJI = interstitialAdDialog;
        this.LJII = CloseType.UNKNOWN;
    }
}
