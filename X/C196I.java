package X;

import Y.AObjectS181S0100000_44;
import android.content.Context;
import android.view.View;
import androidx.core.view.ViewCompat;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;
import com.GlobalProxyLancet;
import com.bytedance.commerce.base.string.StringUtilKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.services.apm.api.EnsureManager;
import com.ss.android.download.api.ITTDownloader;
import com.ss.android.download.api.download.DownloadController;
import com.ss.android.download.api.download.DownloadModel;
import com.ss.android.download.api.download.DownloadStatusChangeListener;
import com.ss.android.download.api.model.DownloadShortInfo;
import com.ss.android.downloadad.api.download.AdDownloadModel;
import com.ss.android.ugc.aweme.ForegroundActivityMonitor;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ad.base.trace.ComponentTraceHelper;
import com.ss.android.ugc.aweme.ad.download.AppDownloadServiceDelegate;
import com.ss.android.ugc.aweme.base.utils.ViewUtils;
import com.ss.android.ugc.aweme.commercialize.AdDataBaseUtilsImpl;
import com.ss.android.ugc.aweme.commercialize.feed.AdFeedComponentEnum;
import com.ss.android.ugc.aweme.commercialize.feed.mannor.MannorVideoComponent;
import com.ss.android.ugc.aweme.commercialize.utils.CommonAdDataBaseUtils;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.feed.model.AwemeSplashInfo;
import com.ss.android.ugc.aweme.feed.model.ImageAdData;
import com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM;
import com.ss.android.ugc.aweme.live_ad.LiveAdOuterService;
import com.ss.android.ugc.aweme.pad_impl.common.PadCommonServiceImpl;
import com.ss.android.ugc.aweme.services.NitaOptAB;
import com.ss.android.ugc.aweme.settings.CheckNativeButtonSettings;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ugc.aweme.large_font_mode_impl.service.LargeFontModeService;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS875S0100000_44;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;
import org.json.JSONException;
import org.json.JSONObject;
import t.TimonTransmit;

/* renamed from: X.196I, reason: invalid class name */
/* loaded from: classes40.dex */
public final class C196I {
    public final C146D LIZ;
    public final MannorVideoComponent LIZIZ;
    public boolean LIZJ;
    public boolean LIZLLL;
    public int LJ;
    public long LJFF;
    public boolean LJI;
    public boolean LJII;
    public boolean LJIIIIZZ;
    public boolean LJIIIZ;
    public boolean LJIIJ;
    public String LJIIJJI;
    public C196K LJIIL;
    public String LJIILIIL;
    public C1673740tY1 LJIILJJIL;
    public C1673720tXz LJIILL;
    public Aweme LJIILLIIL;
    public AwemeRawAd LJIIZILJ;
    public C21615119bm LJIJ;
    public String LJIJI;
    public Context LJIJJ;
    public C196L LJIJJLI;
    public C196P LJIL;
    public C196N LJJ;
    public AnonymousClass1970 LJJI;
    public AnonymousClass1975 LJJIFFI;
    public int LJJII;
    public InterfaceC877700YOn LJJIII;
    public View LJJIIJ;
    public final AObjectS181S0100000_44 LJJIIJZLJL;
    public final AObjectS181S0100000_44 LJJIIZ;
    public final AObjectS181S0100000_44 LJJIIZI;
    public final AObjectS181S0100000_44 LJJIJ;
    public FeedItemFragmentVM LJJIJIIJI;
    public final Lazy LJJIJIIJIL;
    public final Lazy LJJIJIL;
    public final Lazy LJJIJL;
    public final Lazy LJJIJLIJ;
    public final Lazy LJJIL;

    public final void LIZJ() {
        C190F.LIZ(this.LJJIII, "clearDownloadAnim", null, null, null, 28);
    }

    public final boolean LJIIL() {
        int i = this.LJ;
        if (i == 2 || i == 4 || i == 3) {
            return true;
        }
        return false;
    }

    public final int LJIIJ() {
        int showButtonSeconds = 0;
        if (LJIIL()) {
            return 0;
        }
        AwemeRawAd awemeRawAd = this.LJIIZILJ;
        if (awemeRawAd != null) {
            showButtonSeconds = awemeRawAd.getShowButtonSeconds();
        }
        return showButtonSeconds * 1000;
    }

    public final void LJIILJJIL() {
        if (!LargeFontModeService.LIZ().isLargeFontMode()) {
            int iDip2Px = (int) (UIUtils.dip2Px(this.LJIJJ, 5.0f) + 0.5d);
            View view = this.LJJIIJ;
            if (view != null) {
                UIUtils.expandClickRegion(view, 0, iDip2Px, 0, iDip2Px);
            }
        }
    }

    public final boolean LJIJI() {
        if (!C13HR.LIZ(this.LJIILLIIL) && AwemeRawAdExtensions.LIZLLL(this.LJIILLIIL) && !this.LJIIJ) {
            return true;
        }
        return false;
    }

    public final boolean LJIJJ() {
        if (!C193E.LIZIZ(this.LJIILLIIL) && !AwemeRawAdExtensions.LJIILLIIL(this.LJIILLIIL)) {
            return false;
        }
        return true;
    }

    public final void LJ() {
        if (LJIJ() && !LJIIL()) {
            C21426618mT.LIZ("NativeButton", "执行直接算色逻辑");
            Lazy lazy = ComponentTraceHelper.LIZ;
            ComponentTraceHelper.LJFF(this.LJIILLIIL, AdFeedComponentEnum.MANNOR_NATIVE_BUTTON, 5, null);
            int iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(CommonAdDataBaseUtils.LJIIJ(this.LJIILLIIL));
            if (this.LJIIIIZZ && this.LJII) {
                iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = this.LJJII;
            }
            LJIIZILJ(1.0f, iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor, 0);
            this.LJI = true;
        }
    }

    public final int LJIIIIZZ() {
        AwemeRawAd awemeRawAd;
        AwemeRawAd awemeRawAd2;
        Aweme aweme = this.LJIILLIIL;
        if (aweme != null) {
            int showButtonColorSeconds = 0;
            if (aweme.isAd() && (((awemeRawAd = this.LJIIZILJ) != null && awemeRawAd.getAnimationType() == 3) || ((awemeRawAd2 = this.LJIIZILJ) != null && awemeRawAd2.getAnimationType() == 1))) {
                int iLJIIJ = LJIIJ();
                AwemeRawAd awemeRawAd3 = this.LJIIZILJ;
                if (awemeRawAd3 != null) {
                    showButtonColorSeconds = awemeRawAd3.getShowButtonColorSeconds();
                }
                return RangesKt___RangesKt.coerceAtLeast(iLJIIJ, showButtonColorSeconds * 1000);
            }
        }
        return LJIIJ();
    }

    public final void LJIIJJI() {
        String buttonText;
        if (!AwemeRawAdExtensions.LJI(this.LJIILLIIL)) {
            return;
        }
        AwemeRawAd awemeRawAd = this.LJIIZILJ;
        String string = null;
        if (awemeRawAd != null) {
            buttonText = awemeRawAd.getButtonText();
        } else {
            buttonText = null;
        }
        if (LiveAdOuterService.LJIIL().LJI()) {
            Context context = this.LJIJJ;
            if (context != null) {
                string = context.getString(R.string.__res_0x7f11199e);
            }
            buttonText = string;
        }
        if (StringUtilKt.isNotNullOrEmpty(buttonText)) {
            LJIJ();
            LJIILL(buttonText);
        }
    }

    public final void LJIILLIIL() {
        ViewModelProvider viewModelProviderLIZ;
        C1573050qvc c1573050qvc;
        C1673830tYA<C20288214Jx> c1673830tYA;
        Fragment fragment = this.LIZ.getFragment();
        if (fragment != null && (viewModelProviderLIZ = C951690alQ.LIZ(fragment, null, true)) != null && (c1573050qvc = (C1573050qvc) viewModelProviderLIZ.get(C1573050qvc.class)) != null && (c1673830tYA = c1573050qvc.a) != null) {
            c1673830tYA.setValue(new C20288214Jx("MannorButton", ""));
        }
    }

    public final boolean LJIJJLI() {
        if (LJIJI()) {
            return false;
        }
        if (CommonAdDataBaseUtils.LJLIIL(this.LJIILLIIL, this.LJIJI)) {
            int iLJJIJL = CommonAdDataBaseUtils.LJJIJL(this.LJIILLIIL);
            if (iLJJIJL >= 0) {
                if (iLJJIJL != 1) {
                    return false;
                }
                return true;
            }
        } else {
            AwemeRawAd awemeRawAd = this.LJIIZILJ;
            if (awemeRawAd != null && awemeRawAd.getAnimationType() == 3 && LJIIJ() <= 0) {
                return true;
            }
        }
        return AdDataBaseUtilsImpl.LIZ().LJII(this.LJIILLIIL);
    }

    public final void LJI() {
        View view;
        View view2;
        if (((Boolean) CheckNativeButtonSettings.LIZ.getValue()).booleanValue()) {
            EnsureManager.ensureTrue(this.LJIIIZ);
        }
        C21426618mT.LIZ("NativeButton", "被destroy");
        Lazy lazy = ComponentTraceHelper.LIZ;
        ComponentTraceHelper.LJFF(this.LJIILLIIL, AdFeedComponentEnum.MANNOR_NATIVE_BUTTON, 6, null);
        this.LJI = false;
        C196L c196l = this.LJIJJLI;
        if (c196l != null && (view2 = this.LJJIIJ) != null) {
            TimonTransmit.android_view_View_removeCallbacks(view2, c196l);
        }
        C196N c196n = this.LJJ;
        if (c196n != null && (view = this.LJJIIJ) != null) {
            TimonTransmit.android_view_View_removeCallbacks(view, c196n);
        }
        AnonymousClass1975 anonymousClass1975 = this.LJJIFFI;
        if (anonymousClass1975 != null) {
            Intrinsics.checkNotNull(anonymousClass1975);
            C215289197c.LIZJ(anonymousClass1975);
            this.LJJIFFI = null;
        }
        C12KN.LIZJ(this.LJJIIJ);
    }

    /* JADX WARN: Type inference failed for: r0v13, types: [X.196K] */
    public final void LJII() {
        if (!LJIJJ() || CommonAdDataBaseUtils.LJLIIIL(this.LJIILLIIL)) {
            return;
        }
        this.LJIIJJI = CommonAdDataBaseUtils.LJIILIIL(this.LJIILLIIL);
        AdDownloadModel adDownloadModelCreateDownloadModel = AppDownloadServiceDelegate.LJIIL().getDownloadDepend().createDownloadModel(this.LJIJJ, this.LJIIZILJ);
        Intrinsics.checkNotNullExpressionValue(adDownloadModelCreateDownloadModel, "createDownloadModel(...)");
        adDownloadModelCreateDownloadModel.setSdkMonitorScene("ad_feed_button");
        ITTDownloader downloader = AppDownloadServiceDelegate.LJIIL().getDownloadDepend().getDownloader();
        Context context = this.LJIJJ;
        int iHashCode = hashCode();
        if (this.LJIIL == null) {
            this.LJIIL = new DownloadStatusChangeListener() { // from class: X.196K
                public DownloadModel a;

                @Override // com.ss.android.download.api.download.DownloadStatusChangeListener
                public final void onIdle() throws JSONException {
                    String buttonText;
                    AwemeRawAd awemeRawAdLIZIZ;
                    C196I c196i = this.b;
                    Aweme aweme = c196i.LJIILLIIL;
                    if (aweme == null || (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme)) == null || (buttonText = awemeRawAdLIZIZ.getButtonText()) == null) {
                        buttonText = "";
                    }
                    c196i.LIZJ();
                    c196i.LJ = 0;
                    c196i.LJIILIIL = buttonText;
                    C190F.LIZ(c196i.LJJIII, "onIdle", buttonText, null, null, 24);
                }

                @Override // com.ss.android.download.api.download.DownloadStatusChangeListener
                public final void onDownloadFailed(DownloadShortInfo downloadShortInfo) throws JSONException {
                    String string;
                    C196I c196i = this.b;
                    c196i.LJ = 4;
                    Context context2 = c196i.LJIJJ;
                    if (context2 != null) {
                        string = context2.getString(R.string.__res_0x7f11733e);
                    } else {
                        string = null;
                    }
                    c196i.LJIIZILJ(0.6f, c196i.LJJII, 0);
                    c196i.LJIILIIL = "0%";
                    C190F.LIZ(c196i.LJJIII, "onDownloadFailed", null, "0%", string, 4);
                }

                @Override // com.ss.android.download.api.download.DownloadStatusChangeListener
                public final void onDownloadFinished(DownloadShortInfo downloadShortInfo) throws JSONException {
                    C196I c196i = this.b;
                    c196i.LJ = 2;
                    c196i.LIZJ();
                    c196i.LJIILIIL = "点击安装";
                    C190F.LIZ(c196i.LJJIII, "onDownloadFinish", null, null, null, 28);
                    c196i.LJIIZILJ(1.0f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(CommonAdDataBaseUtils.LJIIJ(c196i.LJIILLIIL)), 0);
                    InterfaceC19773912Ic downloadDepend = AppDownloadServiceDelegate.LJIIL().getDownloadDepend();
                    if (downloadDepend != null) {
                        downloadDepend.LIZIZ(this.a);
                    }
                }

                @Override // com.ss.android.download.api.download.DownloadStatusChangeListener
                public final void onInstalled(DownloadShortInfo downloadShortInfo) throws JSONException {
                    C196I c196i = this.b;
                    c196i.LJ = 3;
                    c196i.LIZJ();
                    c196i.LJIILIIL = "打开";
                    C190F.LIZ(c196i.LJJIII, "onInstall", null, null, null, 28);
                    c196i.LJIIZILJ(1.0f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(CommonAdDataBaseUtils.LJIIJ(c196i.LJIILLIIL)), 0);
                }

                @Override // com.ss.android.download.api.download.DownloadStatusChangeListener
                public final void onDownloadStart(DownloadModel downloadModel, DownloadController downloadController) {
                    Intrinsics.checkNotNullParameter(downloadModel, "downloadModel");
                    this.a = downloadModel;
                }

                @Override // com.ss.android.download.api.download.DownloadStatusChangeListener
                public final void onDownloadPaused(DownloadShortInfo downloadShortInfo, int i) throws JSONException {
                    String string;
                    String str;
                    C196I c196i = this.b;
                    c196i.LJ = 4;
                    Context context2 = c196i.LJIJJ;
                    if (context2 != null) {
                        string = context2.getString(R.string.__res_0x7f111f0a);
                    } else {
                        string = null;
                    }
                    c196i.LJIIZILJ(1.0f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(CommonAdDataBaseUtils.LJIIJ(c196i.LJIILLIIL)), 0);
                    if (string == null) {
                        str = "";
                    } else {
                        str = string;
                    }
                    c196i.LJIILIIL = str;
                    C190F.LIZ(c196i.LJJIII, "onDownloadPause", null, string, null, 20);
                }

                @Override // com.ss.android.download.api.download.DownloadStatusChangeListener
                public final void onDownloadActive(DownloadShortInfo shortInfo, int i) throws JSONException {
                    String string;
                    String str;
                    Intrinsics.checkNotNullParameter(shortInfo, "shortInfo");
                    this.b.LJ = 4;
                    StringBuilder sb = StringBuilderCache.get();
                    long j = shortInfo.currentBytes >> 20;
                    long j2 = 0;
                    if (j < 0) {
                        j = 0;
                    }
                    sb.append(j);
                    sb.append("M/");
                    long j3 = shortInfo.totalBytes >> 20;
                    if (j3 >= 0) {
                        j2 = j3;
                    }
                    sb.append(j2);
                    sb.append('M');
                    String strRelease = StringBuilderCache.release(sb);
                    C196I c196i = this.b;
                    StringBuilder sb2 = StringBuilderCache.get();
                    Context context2 = this.b.LJIJJ;
                    if (context2 != null) {
                        string = context2.getString(R.string.__res_0x7f112640);
                    } else {
                        string = null;
                    }
                    sb2.append(string);
                    sb2.append(i);
                    sb2.append('%');
                    String strRelease2 = StringBuilderCache.release(sb2);
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append('(');
                    sb3.append(strRelease);
                    sb3.append(')');
                    String strRelease3 = StringBuilderCache.release(sb3);
                    c196i.getClass();
                    if (strRelease2 == null) {
                        str = "";
                    } else {
                        str = strRelease2;
                    }
                    c196i.LJIILIIL = str;
                    C190F.LIZ(c196i.LJJIII, "onDownloading", null, strRelease2, strRelease3, 4);
                    C196I c196i2 = this.b;
                    if (c196i2.LJIJJ()) {
                        c196i2.LJIIZILJ(0.6f, c196i2.LJJII, 0);
                        C190F.LIZ(c196i2.LJJIII, "startDownloadAnim", null, null, null, 28);
                    }
                }
            };
        }
        downloader.bind(context, iHashCode, this.LJIIL, adDownloadModelCreateDownloadModel);
    }

    public final boolean LJIJ() {
        ImageAdData imageAdData;
        Integer numValueOf;
        if (CommonAdDataBaseUtils.LJJIJIL(this.LJIILLIIL)) {
            return true;
        }
        AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(this.LJIILLIIL);
        if (awemeRawAdLIZIZ == null) {
            return false;
        }
        if (!CommonAdDataBaseUtils.LJL(this.LJIILLIIL) && awemeRawAdLIZIZ.getImageAdData() != null && (imageAdData = awemeRawAdLIZIZ.getImageAdData()) != null && imageAdData.getAdType() == 3) {
            ImageAdData imageAdData2 = awemeRawAdLIZIZ.getImageAdData();
            Integer numValueOf2 = null;
            if (imageAdData2 != null) {
                numValueOf = Integer.valueOf(imageAdData2.getChangeColorPosition());
            } else {
                numValueOf = null;
            }
            ImageAdData imageAdData3 = awemeRawAdLIZIZ.getImageAdData();
            if (imageAdData3 != null) {
                numValueOf2 = Integer.valueOf(imageAdData3.getShowButtonPosition());
            }
            if (Intrinsics.areEqual(numValueOf, numValueOf2)) {
                return false;
            }
        }
        if (awemeRawAdLIZIZ.getAnimationType() == 1 || awemeRawAdLIZIZ.getAnimationType() == 3) {
            return true;
        }
        return false;
    }

    public final void LIZ() {
        String creativeIdStr;
        int iLIZ;
        AwemeRawAd awemeRawAd = this.LJIIZILJ;
        if (awemeRawAd == null || (creativeIdStr = awemeRawAd.getCreativeIdStr()) == null) {
            creativeIdStr = "";
        }
        Context context = this.LJIJJ;
        if (context != null) {
            iLIZ = C215289197c.LIZ(context);
        } else {
            iLIZ = 0;
        }
        if (PadCommonServiceImpl.LIZJ().isPad()) {
            int iCoerceAtMost = (int) RangesKt___RangesKt.coerceAtMost((int) (iLIZ - UIUtils.dip2Px(this.LJIJJ, 100.0f)), UIUtils.dip2Px(this.LJIJJ, 500.0f));
            C190F.LIZIZ(this.LJJIII, null, Integer.valueOf(iCoerceAtMost), 2);
            C1570200qr1 c1570200qr1LIZ = C1572940qvR.LIZ(new C1572920qvP("draw_ad", "adtrace_try_show", creativeIdStr, null, null, null, null));
            c1570200qr1LIZ.LJIILIIL.LIZJ(Integer.valueOf(iCoerceAtMost), "width");
            c1570200qr1LIZ.LJIILIIL.LIZJ(ProfileManager.VERSION, "is_check_ui");
            c1570200qr1LIZ.LJIILIIL.LIZJ(Integer.valueOf(iLIZ), "screen_width");
            c1570200qr1LIZ.LJIILIIL.LIZJ(ProfileManager.VERSION, "is_fit_old");
            c1570200qr1LIZ.LIZIZ();
            return;
        }
        int iDip2Px = (int) (iLIZ - UIUtils.dip2Px(this.LJIJJ, 102.0f));
        C190F.LIZIZ(this.LJJIII, null, Integer.valueOf(iDip2Px), 2);
        C1570200qr1 c1570200qr1LIZ2 = C1572940qvR.LIZ(new C1572920qvP("draw_ad", "adtrace_try_show", creativeIdStr, null, null, null, null));
        c1570200qr1LIZ2.LJIILIIL.LIZJ(Integer.valueOf(iDip2Px), "width");
        c1570200qr1LIZ2.LJIILIIL.LIZJ(ProfileManager.VERSION, "is_check_ui");
        c1570200qr1LIZ2.LJIILIIL.LIZJ(Integer.valueOf(iLIZ), "screen_width");
        c1570200qr1LIZ2.LJIILIIL.LIZJ("0", "is_fit_old");
        c1570200qr1LIZ2.LIZIZ();
    }

    public final void LJIILL(String str) {
        this.LJ = 1;
        InterfaceC877700YOn interfaceC877700YOn = this.LJJIII;
        if (interfaceC877700YOn != null) {
            interfaceC877700YOn.sendEvent("mannor.onButtonLinkUI", new JSONObject().put("text", str));
        }
    }

    public final void LIZLLL(int i) {
        View view;
        if (AwemeRawAdExtensions.LJIIJ(this.LJIILLIIL)) {
            return;
        }
        C196N c196n = this.LJJ;
        if (c196n != null && (view = this.LJJIIJ) != null) {
            TimonTransmit.android_view_View_removeCallbacks(view, c196n);
        }
        if (this.LJJ == null) {
            this.LJJ = new C196N(this);
        }
        long j = i;
        if (this.LJFF >= j) {
            LJ();
            return;
        }
        View view2 = this.LJJIIJ;
        if (view2 == null) {
            return;
        }
        TimonTransmit.android_view_View_postDelayed(view2, this.LJJ, LJIIIZ(j));
    }

    public final long LJIIIZ(long j) {
        long j2;
        AwemeSplashInfo awemeSplashInfoLJIILLIIL = CommonAdDataBaseUtils.LJIILLIIL(this.LJIILLIIL);
        if (awemeSplashInfoLJIILLIIL != null && !awemeSplashInfoLJIILLIIL.isShown()) {
            if (awemeSplashInfoLJIILLIIL.getNewStyleInfo() != null) {
                AwemeSplashInfo.NewStyleInfo newStyleInfo = awemeSplashInfoLJIILLIIL.getNewStyleInfo();
                Intrinsics.checkNotNull(newStyleInfo);
                if (newStyleInfo.isEcommerceCircleStyle()) {
                    j2 = this.LJFF;
                } else {
                    return 0L;
                }
            } else {
                return 0L;
            }
        } else {
            j2 = this.LJFF;
        }
        return j - j2;
    }

    public final void LJIL(long j) {
        if (!LJIJJ()) {
            return;
        }
        this.LJFF = j;
        LJJ(LJIIJ());
        if (LJIJ() && !LJIIL() && !this.LJI) {
            LIZLLL(LJIIIIZZ());
        }
        this.LJFF = 0L;
    }

    public final void LJJ(int i) {
        View view;
        if (this.LIZJ) {
            LJIILLIIL();
        }
        if (!this.LIZJ && !AwemeRawAdExtensions.LJIIJ(this.LJIILLIIL) && !LJIJI()) {
            View view2 = this.LJJIIJ;
            if (view2 != null && view2.getVisibility() == 8) {
                return;
            }
            C196L c196l = this.LJIJJLI;
            if (c196l != null && (view = this.LJJIIJ) != null) {
                TimonTransmit.android_view_View_removeCallbacks(view, c196l);
            }
            if (this.LJIJJLI == null) {
                this.LJIJJLI = new C196L(this);
            }
            long j = this.LJFF;
            long j2 = i;
            if (j >= j2) {
                View view3 = this.LJJIIJ;
                if (view3 == null) {
                    return;
                }
                TimonTransmit.android_view_View_post(view3, this.LJIJJLI);
                return;
            }
            View view4 = this.LJJIIJ;
            if (view4 == null) {
                return;
            }
            TimonTransmit.android_view_View_postDelayed(view4, this.LJIJJLI, j2 - j);
        }
    }

    public final void LJIILIIL(boolean z) {
        C1673740tY1 c1673740tY1;
        C1673720tXz c1673720tXz;
        boolean zBooleanValue;
        C1673830tYA<Boolean> c1673830tYA;
        Boolean value;
        if (z) {
            Fragment fragment = this.LIZ.getFragment();
            if (fragment == null) {
                return;
            }
            FeedItemFragmentVM feedItemFragmentVM = null;
            ViewModelProvider viewModelProviderLIZ = C951690alQ.LIZ(fragment, null, true);
            if (viewModelProviderLIZ != null) {
                c1673740tY1 = (C1673740tY1) viewModelProviderLIZ.get(C1673740tY1.class);
            } else {
                c1673740tY1 = null;
            }
            this.LJIILJJIL = c1673740tY1;
            ViewModelProvider viewModelProviderLIZ2 = C951690alQ.LIZ(fragment, null, true);
            if (viewModelProviderLIZ2 != null) {
                c1673720tXz = (C1673720tXz) viewModelProviderLIZ2.get(C1673720tXz.class);
            } else {
                c1673720tXz = null;
            }
            this.LJIILL = c1673720tXz;
            C1673740tY1 c1673740tY12 = this.LJIILJJIL;
            if (c1673740tY12 != null) {
                c1673740tY12.d.observe(fragment, this.LJJIIJZLJL, false);
                c1673740tY12.b.observe(fragment, this.LJJIIZ, false);
            }
            C1673720tXz c1673720tXz2 = this.LJIILL;
            if (c1673720tXz2 != null && (c1673830tYA = c1673720tXz2.a) != null && (value = c1673830tYA.getValue()) != null) {
                zBooleanValue = value.booleanValue();
            } else {
                zBooleanValue = false;
            }
            this.LJIIJ = zBooleanValue;
            C1673720tXz c1673720tXz3 = this.LJIILL;
            if (c1673720tXz3 != null) {
                c1673720tXz3.a.observe(fragment, this.LJJIJ, false);
            }
            ViewModelProvider viewModelProviderLIZ3 = C951690alQ.LIZ(fragment, null, true);
            if (viewModelProviderLIZ3 != null) {
                feedItemFragmentVM = (FeedItemFragmentVM) viewModelProviderLIZ3.get(FeedItemFragmentVM.class);
            }
            this.LJJIJIIJI = feedItemFragmentVM;
            return;
        }
        C1673740tY1 c1673740tY13 = this.LJIILJJIL;
        if (c1673740tY13 != null) {
            c1673740tY13.d.removeObserver(this.LJJIIJZLJL);
            c1673740tY13.b.removeObserver(this.LJJIIZ);
        }
        C1673720tXz c1673720tXz4 = this.LJIILL;
        if (c1673720tXz4 != null) {
            c1673720tXz4.a.removeObserver(this.LJJIJ);
        }
        this.LJIIJ = false;
    }

    public final void LIZIZ(final View view, final Runnable runnable) {
        if (runnable == null || view == null || !ViewCompat.isAttachedToWindow(view)) {
            return;
        }
        if (ViewUtils.LJII(view) && !AppMonitor.INSTANCE.isAppBackground() && ForegroundActivityMonitor.LIZ(view.getContext()) != 2) {
            runnable.run();
        } else {
            TimonTransmit.android_view_View_postDelayed(view, new Runnable() { // from class: X.1972
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.LIZIZ(view, runnable);
                }
            }, 100L);
        }
    }

    public C196I(MannorVideoComponent mannorVideoComponent, C146D dataProvider) {
        Intrinsics.checkNotNullParameter(dataProvider, "dataProvider");
        this.LIZ = dataProvider;
        this.LIZIZ = mannorVideoComponent;
        this.LJIILIIL = "";
        this.LJJIIJZLJL = new AObjectS181S0100000_44(this, 128);
        this.LJJIIZ = new AObjectS181S0100000_44(this, 126);
        this.LJJIIZI = new AObjectS181S0100000_44(this, 129);
        this.LJJIJ = new AObjectS181S0100000_44(this, NitaOptAB.OPEN_ALL);
        this.LJJIJIIJIL = LazyKt__LazyJVMKt.lazy(new ALambdaS875S0100000_44(this, 247));
        this.LJJIJIL = LazyKt__LazyJVMKt.lazy(new ALambdaS875S0100000_44(this, 249));
        this.LJJIJL = LazyKt__LazyJVMKt.lazy(new ALambdaS875S0100000_44(this, 248));
        this.LJJIJLIJ = LazyKt__LazyJVMKt.lazy(new ALambdaS875S0100000_44(this, 246));
        this.LJJIL = LazyKt__LazyJVMKt.lazy(new ALambdaS875S0100000_44(this, 250));
    }

    public final void LJFF(boolean z, boolean z2) {
        View view;
        C196N c196n = this.LJJ;
        if (c196n != null && (view = this.LJJIIJ) != null) {
            TimonTransmit.android_view_View_removeCallbacks(view, c196n);
        }
        if (this.LJJ == null) {
            this.LJJ = new C196N(this);
        }
        if (!z) {
            LJ();
            return;
        }
        if (z2) {
            LJIIZILJ(0.6f, this.LJJII, 0);
            long jLJIIIIZZ = LJIIIIZZ();
            if (this.LJFF >= jLJIIIIZZ) {
                LJ();
                return;
            }
            View view2 = this.LJJIIJ;
            if (view2 == null) {
                return;
            }
            TimonTransmit.android_view_View_postDelayed(view2, this.LJJ, LJIIIZ(jLJIIIIZZ));
            return;
        }
        View view3 = this.LJJIIJ;
        if (view3 == null) {
            return;
        }
        TimonTransmit.android_view_View_post(view3, this.LJJ);
    }

    public final void LJIIZILJ(float f, int i, int i2) {
        InterfaceC877700YOn interfaceC877700YOn = this.LJJIII;
        if (interfaceC877700YOn != null) {
            interfaceC877700YOn.sendEvent("mannor.onButtonLabelStyle", new JSONObject().put("backgroundColor", i).put("alpha", Float.valueOf(f)).put("milliseconds", i2));
        }
    }
}
