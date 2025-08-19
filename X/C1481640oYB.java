package X;

import android.net.Uri;
import android.os.Bundle;
import android.os.Parcelable;
import com.GlobalProxyLancet;
import com.bytedance.android.live.browser.BrowserServiceImpl;
import com.bytedance.android.live.browser.ICustomWebViewMonitor;
import com.bytedance.android.live.browser.webview.fragment.BaseWebDialogFragment;
import com.bytedance.android.live.browser.webview.fragment.IWebDialogBuilder;
import com.bytedance.android.live.schema.convert.HybridType;
import com.bytedance.android.live.schema.convert.HybridUiType;
import com.bytedance.android.live.schema.vo.BaseHybridParamVo;
import com.bytedance.android.live.schema.vo.LynxHybridParamVo;
import com.bytedance.android.live.schema.vo.PopupHybridParamVo;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0oYB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1481640oYB implements IWebDialogBuilder {
    public String LIZ;
    public int LIZIZ;
    public int LIZJ;
    public int LIZLLL;
    public int LJ;
    public int LJFF;
    public int LJI;
    public int LJII;
    public int LJIIIIZZ;
    public int LJIIIZ;
    public int LJIIJ;
    public int LJIIJJI;
    public Integer LJIIL;
    public String LJIILIIL;
    public boolean LJIILJJIL;
    public boolean LJIILL;
    public boolean LJIILLIIL;
    public boolean LJIIZILJ;
    public boolean LJIJ;
    public boolean LJIJI;
    public String LJIJJ;
    public boolean LJIJJLI;
    public ICustomWebViewMonitor LJIL;
    public C1486500og1 LJJ;
    public int LJJI;
    public int LJJIFFI;
    public int LJJII;
    public boolean LJJIII;
    public int LJJIIJ;
    public boolean LJJIIJZLJL;
    public String LJJIIZ;
    public boolean LJJIIZI;
    public boolean LJJIJ;
    public boolean LJJIJIIJI;
    public int LJJIJIIJIL;
    public String LJJIJIL;
    public String LJJIJL;
    public int LJJIJLIJ;
    public BaseHybridParamVo.HybridType LJJIL;
    public boolean LJJIZ;
    public String LJJJ;
    public final JSONObject LJJJI;
    public String LJJJIL;
    public int LJJJJ;
    public boolean LJJJJI;
    public boolean LJJJJIZL;
    public boolean LJJJJJ;
    public float LJJJJJL;
    public int LJJJJL;
    public boolean LJJJJLI;
    public String LJJJJLL;
    public boolean LJJJJZ;
    public InterfaceC343270DRa<BaseWebDialogFragment> LJJJJZI;

    @Override // com.bytedance.android.live.browser.webview.fragment.IWebDialogBuilder
    public final IWebDialogBuilder setAutoShowNavBar(boolean z) {
        return this;
    }

    @Override // com.bytedance.android.live.browser.webview.fragment.IWebDialogBuilder
    public final IWebDialogBuilder setEnableShare(boolean z) {
        return this;
    }

    @Override // com.bytedance.android.live.browser.webview.fragment.IWebDialogBuilder
    public final BaseWebDialogFragment build() {
        BaseHybridParamVo baseHybridParamVo;
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
        Parcelable parcelableLIZ;
        int iIntValue;
        InterfaceC343270DRa<BaseWebDialogFragment> interfaceC343270DRa = this.LJJJJZI;
        if (interfaceC343270DRa == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dialogProvider");
            interfaceC343270DRa = null;
        }
        BaseWebDialogFragment baseWebDialogFragment = interfaceC343270DRa.get();
        BaseWebDialogFragment baseWebDialogFragment2 = baseWebDialogFragment;
        Bundle bundle = new Bundle();
        try {
            parcelableLIZ = C1482010oYm.LIZ(new C1482040oYp(this.LIZ, Uri.parse(this.LJJJJLL), null, null), new C1481750oYM(HybridType.COMMON, HybridUiType.FULLSCREEN), false);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.sc.h.hyb33", "gbasvo", "java/lang/Exception", ProfileManager.VERSION);
            C937270aOA.LIZJ("HybridParamHelper", e);
        }
        if (parcelableLIZ instanceof BaseHybridParamVo) {
            baseHybridParamVo = (BaseHybridParamVo) parcelableLIZ;
            if (baseHybridParamVo != null) {
                baseHybridParamVo.LIZJ();
                BaseHybridParamVo.HybridType hybridType = this.LJJIL;
                Intrinsics.checkNotNullParameter(hybridType, "<set-?>");
                baseHybridParamVo.b = hybridType;
                baseHybridParamVo.c = this.LJIJJ;
                baseHybridParamVo.d = this.LJIILIIL;
                baseHybridParamVo.LJ(this.LJJIJ);
                baseHybridParamVo.LJFF(this.LJJIIJ);
                baseHybridParamVo.LJI(this.LJJIII);
                baseHybridParamVo.LIZLLL(this.LJJIIZ);
                baseHybridParamVo.LIZIZ(this.LJJIZ);
                baseHybridParamVo.LJIIIIZZ(this.LJJIIJZLJL);
                baseHybridParamVo.LJII(this.LJJIIZI);
                baseHybridParamVo.n = this.LJIIL;
                Integer num = this.LJIIL;
                if (num != null) {
                    iIntValue = num.intValue();
                } else {
                    iIntValue = -1;
                }
                baseHybridParamVo.A = iIntValue;
                baseHybridParamVo.LJIIIZ(this.LIZ);
                baseHybridParamVo.H = this.LJJJJLL;
            }
        } else {
            baseHybridParamVo = null;
        }
        LynxHybridParamVo lynxHybridParamVo = new LynxHybridParamVo(this.LJJJ, this.LJJJJ, this.LJJJJLI, 0, this.LJJJJJ, false, null);
        int i = this.LIZIZ;
        int i2 = this.LIZJ;
        int i3 = this.LIZLLL;
        int i4 = this.LJ;
        int i5 = this.LJFF;
        int i6 = this.LJI;
        int i7 = this.LJII;
        int i8 = this.LJIIIIZZ;
        int i9 = this.LJIIIZ;
        int i10 = this.LJIIJ;
        int i11 = this.LJIIJJI;
        boolean z = this.LJIILJJIL;
        boolean z2 = this.LJIILL;
        boolean z3 = this.LJIILLIIL;
        boolean z4 = this.LJIIZILJ;
        boolean z5 = this.LJIJ;
        boolean z6 = this.LJIJI;
        boolean z7 = this.LJIJJLI;
        int i12 = this.LJJI;
        int i13 = this.LJJIFFI;
        int i14 = this.LJJII;
        boolean z8 = this.LJJIJIIJI;
        int i15 = this.LJJIJIIJIL;
        String str = this.LJJIJIL;
        String str2 = this.LJJIJL;
        JSONObject jSONObject = this.LJJJI;
        if (jSONObject != null) {
            strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
        } else {
            strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = null;
        }
        PopupHybridParamVo popupHybridParamVo = new PopupHybridParamVo(i, i2, i3, i4, 0, 0, i5, i6, -1, i7, i8, i9, i10, i11, z, z2, z3, z4, z5, 0, z6, z7, i12, i13, i14, z8, i15, 70, 0, str, str2, strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, this.LJJJIL, this.LJJJJI, this.LJJJJIZL, this.LJJJJJ, this.LJJJJJL, this.LJJJJL, this.LJJJJZ, this.LJJIJLIJ, lynxHybridParamVo, baseHybridParamVo, false, "bottom");
        bundle.putString("arg_url", this.LIZ);
        bundle.putString("arg_original_scheme", this.LJJJJLL);
        bundle.putBoolean("abandon_coordinate", this.LJJJJJ);
        bundle.putParcelable("hybrid_pop_vo", popupHybridParamVo);
        baseWebDialogFragment2.setArguments(bundle);
        baseWebDialogFragment2.setCustomWebViewMonitor(this.LJIL);
        C1486500og1 c1486500og1 = this.LJJ;
        if (c1486500og1 != null) {
            baseWebDialogFragment2.setLynxCallback(c1486500og1);
        }
        Intrinsics.checkNotNullExpressionValue(baseWebDialogFragment, "apply(...)");
        return baseWebDialogFragment2;
    }

    @Override // com.bytedance.android.live.browser.webview.fragment.IWebDialogBuilder
    public final IWebDialogBuilder setAbandonCoordinate(boolean z) {
        this.LJJJJJ = z;
        return this;
    }

    @Override // com.bytedance.android.live.browser.webview.fragment.IWebDialogBuilder
    public final IWebDialogBuilder setCanceledOnTouchOutside(boolean z) {
        this.LJIJJLI = z;
        return this;
    }

    @Override // com.bytedance.android.live.browser.webview.fragment.IWebDialogBuilder
    public final IWebDialogBuilder setCloseIconPosition(boolean z) {
        this.LJJJJZ = z;
        return this;
    }

    @Override // com.bytedance.android.live.browser.webview.fragment.IWebDialogBuilder
    public final IWebDialogBuilder setCloseType(int i) {
        this.LJJJJL = i;
        return this;
    }

    @Override // com.bytedance.android.live.browser.webview.fragment.IWebDialogBuilder
    public final IWebDialogBuilder setCustomMonitor(ICustomWebViewMonitor iCustomWebViewMonitor) {
        this.LJIL = iCustomWebViewMonitor;
        return this;
    }

    @Override // com.bytedance.android.live.browser.webview.fragment.IWebDialogBuilder
    public final IWebDialogBuilder setEnableLynxBackground(boolean z) {
        this.LJJJJLI = z;
        return this;
    }

    @Override // com.bytedance.android.live.browser.webview.fragment.IWebDialogBuilder
    public final IWebDialogBuilder setEnablePullUp(boolean z) {
        this.LJJIJIIJI = z;
        return this;
    }

    @Override // com.bytedance.android.live.browser.webview.fragment.IWebDialogBuilder
    public final IWebDialogBuilder setGravity(int i) {
        this.LJIIJJI = i;
        return this;
    }

    @Override // com.bytedance.android.live.browser.webview.fragment.IWebDialogBuilder
    public final IWebDialogBuilder setHeight(int i) {
        this.LIZJ = i;
        return this;
    }

    @Override // com.bytedance.android.live.browser.webview.fragment.IWebDialogBuilder
    public final IWebDialogBuilder setHeightPercent(int i) {
        this.LJJI = i;
        return this;
    }

    @Override // com.bytedance.android.live.browser.webview.fragment.IWebDialogBuilder
    public final IWebDialogBuilder setHidePoster(boolean z) {
        this.LJJIZ = z;
        return this;
    }

    @Override // com.bytedance.android.live.browser.webview.fragment.IWebDialogBuilder
    public final IWebDialogBuilder setHorizontalHeight(int i) {
        this.LJ = i;
        return this;
    }

    @Override // com.bytedance.android.live.browser.webview.fragment.IWebDialogBuilder
    public final IWebDialogBuilder setHorizontalWidth(int i) {
        this.LIZLLL = i;
        return this;
    }

    @Override // com.bytedance.android.live.browser.webview.fragment.IWebDialogBuilder
    public final IWebDialogBuilder setIndicatorColor(String str) {
        this.LJJIIZ = str;
        return this;
    }

    @Override // com.bytedance.android.live.browser.webview.fragment.IWebDialogBuilder
    public final IWebDialogBuilder setLandScapeCustomGravity(boolean z) {
        this.LJIIZILJ = z;
        return this;
    }

    @Override // com.bytedance.android.live.browser.webview.fragment.IWebDialogBuilder
    public final IWebDialogBuilder setLandScapeCustomHeight(boolean z) {
        this.LJIILL = z;
        return this;
    }

    @Override // com.bytedance.android.live.browser.webview.fragment.IWebDialogBuilder
    public final IWebDialogBuilder setLandScapeCustomWidth(boolean z) {
        this.LJIILLIIL = z;
        return this;
    }

    @Override // com.bytedance.android.live.browser.webview.fragment.IWebDialogBuilder
    public final IWebDialogBuilder setLynxCallback(C1486500og1 c1486500og1) {
        this.LJJ = c1486500og1;
        return this;
    }

    @Override // com.bytedance.android.live.browser.webview.fragment.IWebDialogBuilder
    public final IWebDialogBuilder setLynxThreadStrategy(int i) {
        this.LJJJJ = i;
        return this;
    }

    @Override // com.bytedance.android.live.browser.webview.fragment.IWebDialogBuilder
    public final IWebDialogBuilder setMargin(int i) {
        this.LJFF = i;
        return this;
    }

    @Override // com.bytedance.android.live.browser.webview.fragment.IWebDialogBuilder
    public final IWebDialogBuilder setMaskAlpha(float f) {
        this.LJJJJJL = f;
        return this;
    }

    @Override // com.bytedance.android.live.browser.webview.fragment.IWebDialogBuilder
    public final IWebDialogBuilder setMonitorPageService(String str) {
        this.LJIJJ = str;
        return this;
    }

    @Override // com.bytedance.android.live.browser.webview.fragment.IWebDialogBuilder
    public final IWebDialogBuilder setNeedAnimation(boolean z) {
        this.LJJJJI = z;
        return this;
    }

    @Override // com.bytedance.android.live.browser.webview.fragment.IWebDialogBuilder
    public final IWebDialogBuilder setPopUpType(String str) {
        this.LJJJIL = str;
        return this;
    }

    @Override // com.bytedance.android.live.browser.webview.fragment.IWebDialogBuilder
    public final IWebDialogBuilder setPullDownClose(boolean z) {
        this.LJJIJ = z;
        return this;
    }

    @Override // com.bytedance.android.live.browser.webview.fragment.IWebDialogBuilder
    public final IWebDialogBuilder setPullDownHeight(int i) {
        this.LJJIIJ = i;
        return this;
    }

    @Override // com.bytedance.android.live.browser.webview.fragment.IWebDialogBuilder
    public final IWebDialogBuilder setPullDownIndicatorNotShow(boolean z) {
        this.LJJIII = z;
        return this;
    }

    @Override // com.bytedance.android.live.browser.webview.fragment.IWebDialogBuilder
    public final IWebDialogBuilder setRateHeight(int i) {
        this.LJJII = i;
        return this;
    }

    @Override // com.bytedance.android.live.browser.webview.fragment.IWebDialogBuilder
    public final IWebDialogBuilder setShowBack(boolean z) {
        this.LJJIIZI = z;
        return this;
    }

    @Override // com.bytedance.android.live.browser.webview.fragment.IWebDialogBuilder
    public final IWebDialogBuilder setShowClose(boolean z) {
        this.LJJIIJZLJL = z;
        return this;
    }

    @Override // com.bytedance.android.live.browser.webview.fragment.IWebDialogBuilder
    public final IWebDialogBuilder setUpCloseIconPosition(int i) {
        this.LJJIJLIJ = i;
        return this;
    }

    @Override // com.bytedance.android.live.browser.webview.fragment.IWebDialogBuilder
    public final IWebDialogBuilder setUpOffsetHeight(int i) {
        this.LJJIJIIJIL = i;
        return this;
    }

    @Override // com.bytedance.android.live.browser.webview.fragment.IWebDialogBuilder
    public final IWebDialogBuilder setUpStatusBarBgColor(String str) {
        this.LJJIJL = str;
        return this;
    }

    @Override // com.bytedance.android.live.browser.webview.fragment.IWebDialogBuilder
    public final IWebDialogBuilder setUpStatusBarColor(String str) {
        this.LJJIJIL = str;
        return this;
    }

    @Override // com.bytedance.android.live.browser.webview.fragment.IWebDialogBuilder
    public final IWebDialogBuilder setUseBottomClose(boolean z) {
        this.LJIILJJIL = z;
        return this;
    }

    @Override // com.bytedance.android.live.browser.webview.fragment.IWebDialogBuilder
    public final IWebDialogBuilder setWidth(int i) {
        this.LIZIZ = i;
        return this;
    }

    @Override // com.bytedance.android.live.browser.webview.fragment.IWebDialogBuilder
    public final IWebDialogBuilder setWidthPercent(int i) {
        this.LJJIFFI = i;
        return this;
    }

    @Override // com.bytedance.android.live.browser.webview.fragment.IWebDialogBuilder
    public final IWebDialogBuilder setWindowFloating(boolean z) {
        this.LJJJJIZL = z;
        return this;
    }

    @Override // com.bytedance.android.live.browser.webview.fragment.IWebDialogBuilder
    public final IWebDialogBuilder setBackground(int i) {
        this.LJIIL = Integer.valueOf(i);
        return this;
    }

    @Override // com.bytedance.android.live.browser.webview.fragment.IWebDialogBuilder
    public final IWebDialogBuilder setFallbackSchema(String fallbackSchema) {
        Intrinsics.checkNotNullParameter(fallbackSchema, "fallbackSchema");
        this.LJJJ = fallbackSchema;
        return this;
    }

    @Override // com.bytedance.android.live.browser.webview.fragment.IWebDialogBuilder
    public final IWebDialogBuilder setFromLabel(String fromLabel) {
        Intrinsics.checkNotNullParameter(fromLabel, "fromLabel");
        this.LJIILIIL = fromLabel;
        return this;
    }

    @Override // com.bytedance.android.live.browser.webview.fragment.IWebDialogBuilder
    public final IWebDialogBuilder setOriginalScheme(String oriScheme) {
        Intrinsics.checkNotNullParameter(oriScheme, "oriScheme");
        this.LJJJJLL = oriScheme;
        return this;
    }

    @Override // com.bytedance.android.live.browser.webview.fragment.IWebDialogBuilder
    public final IWebDialogBuilder setShowDim(boolean z) {
        this.LJIJ = z;
        this.LJIJI = true;
        return this;
    }

    @Override // com.bytedance.android.live.browser.webview.fragment.IWebDialogBuilder
    public final IWebDialogBuilder setUrl(String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        this.LIZ = url;
        return this;
    }

    @Override // com.bytedance.android.live.browser.webview.fragment.IWebDialogBuilder
    public final IWebDialogBuilder setRadius(int i) {
        this.LJI = i;
        this.LJII = 0;
        this.LJIIIIZZ = 0;
        this.LJIIIZ = 0;
        this.LJIIJ = 0;
        return this;
    }

    public C1481640oYB(String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        this.LIZ = url;
        this.LJIILIIL = "";
        this.LJIJ = true;
        this.LJIJJLI = true;
        this.LJJII = -1;
        this.LJJIII = true;
        this.LJJIJIIJIL = -1;
        this.LJJIL = BaseHybridParamVo.HybridType.H5;
        this.LJJJ = "";
        this.LJJJIL = "";
        this.LJJJJI = true;
        this.LJJJJIZL = true;
        this.LJJJJLL = "";
        BrowserServiceImpl.Companion.getClass();
        C1455220nrZ c1455220nrZ = ((C1455140nrR) BrowserServiceImpl.diComponent).LJIIIZ;
        Intrinsics.checkNotNullParameter(c1455220nrZ, "<set-?>");
        this.LJJJJZI = c1455220nrZ;
    }

    @Override // com.bytedance.android.live.browser.webview.fragment.IWebDialogBuilder
    public final BaseWebDialogFragment build(Parcelable parcelable) {
        InterfaceC343270DRa<BaseWebDialogFragment> interfaceC343270DRa = this.LJJJJZI;
        if (interfaceC343270DRa == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dialogProvider");
            interfaceC343270DRa = null;
        }
        BaseWebDialogFragment baseWebDialogFragment = interfaceC343270DRa.get();
        BaseWebDialogFragment baseWebDialogFragment2 = baseWebDialogFragment;
        Bundle bundle = new Bundle();
        bundle.putParcelable("hybrid_pop_vo", parcelable);
        bundle.putString("arg_url", this.LIZ);
        bundle.putString("arg_original_scheme", this.LJJJJLL);
        bundle.putBoolean("abandon_coordinate", this.LJJJJJ);
        baseWebDialogFragment2.setArguments(bundle);
        Intrinsics.checkNotNullExpressionValue(baseWebDialogFragment, "apply(...)");
        return baseWebDialogFragment2;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C1481640oYB(String url, String str, JSONObject jSONObject) {
        this(url);
        Intrinsics.checkNotNullParameter(url, "url");
        this.LJJJ = str == null ? "" : str;
        this.LJJJI = jSONObject;
    }

    @Override // com.bytedance.android.live.browser.webview.fragment.IWebDialogBuilder
    public final IWebDialogBuilder setRadius(int i, int i2, int i3, int i4) {
        this.LJII = i;
        this.LJIIIIZZ = i2;
        this.LJIIIZ = i3;
        this.LJIIJ = i4;
        return this;
    }
}
