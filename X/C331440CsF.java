package X;

import android.content.Context;
import android.view.View;
import com.bytedance.android.ec.host.api.hybrid.IECLiveHybridCallback;
import com.bytedance.android.ec.host.api.hybrid.IECLiveHybridComponent;
import com.bytedance.android.shopping.anchorv4.data.AnchorV4DataManager;
import com.bytedance.android.shopping.anchorv4.voavhs.headv2.ConfigMode;
import com.bytedance.android.shopping.anchorv4.voavhs.headv2.HeaderPendantLynx;
import com.bytedance.android.shopping.anchorv4.voavhs.headv2.HeaderPendantModel;
import com.bytedance.android.shopping.anchorv4.voavhs.headv2.pendant.PendantType;
import com.bytedance.android.shopping.utils.LargeFontModeUtil;
import com.bytedance.common.profilesdk.ProfileManager;
import com.lynx.tasm.LynxView;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0CsF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C331440CsF implements InterfaceC331480CsJ<HeaderPendantLynx>, IECLiveHybridCallback {
    public final Context a;
    public final InterfaceC330420Cqb b;
    public final HeaderPendantModel c;
    public HeaderPendantLynx d;
    public IECLiveHybridComponent e;
    public final C1057103y2 f;
    public boolean g;

    @Override // X.InterfaceC331480CsJ
    public final void LIZLLL(boolean z) {
    }

    @Override // X.InterfaceC331480CsJ
    public final void LJ(int i, boolean z) {
    }

    @Override // X.InterfaceC331480CsJ
    public final void LJIIJ(boolean z) {
    }

    @Override // X.InterfaceC331480CsJ
    public final void LJIILIIL() {
        LIZ();
    }

    @Override // X.InterfaceC331480CsJ
    public final void onDestroy() {
        IECLiveHybridComponent iECLiveHybridComponent = this.e;
        if (iECLiveHybridComponent != null) {
            iECLiveHybridComponent.release();
        }
    }

    public final void LIZ() {
        IECLiveHybridComponent iECLiveHybridComponent;
        View hybridView;
        Boolean hideFullMode;
        boolean zAreEqual;
        View hybridView2;
        IECLiveHybridComponent iECLiveHybridComponent2 = this.e;
        int i = 0;
        if ((iECLiveHybridComponent2 != null && (hybridView2 = iECLiveHybridComponent2.getHybridView()) != null && hybridView2.getVisibility() == 8) || (iECLiveHybridComponent = this.e) == null || (hybridView = iECLiveHybridComponent.getHybridView()) == null) {
            return;
        }
        ConfigMode config = this.c.getConfig();
        Boolean hideHalfMode = null;
        if (config != null) {
            hideFullMode = config.getHideFullMode();
        } else {
            hideFullMode = null;
        }
        ConfigMode config2 = this.c.getConfig();
        if (config2 != null) {
            hideHalfMode = config2.getHideHalfMode();
        }
        if (this.b.isExpanded()) {
            zAreEqual = Intrinsics.areEqual(hideFullMode, Boolean.TRUE);
        } else {
            zAreEqual = Intrinsics.areEqual(hideHalfMode, Boolean.TRUE);
        }
        if (zAreEqual) {
            i = 4;
        }
        hybridView.setVisibility(i);
    }

    @Override // com.bytedance.android.ec.host.api.hybrid.IECLiveHybridCallback
    public final void onFirstScreen(View view) {
        IECLiveHybridCallback.DefaultImpls.onFirstScreen(this, view);
    }

    @Override // com.bytedance.android.ec.host.api.hybrid.IECLiveHybridCallback
    public final void onRuntimeReady(View view) {
        IECLiveHybridCallback.DefaultImpls.onRuntimeReady(this, view);
    }

    @Override // X.InterfaceC331480CsJ
    public final void onPageSelected(int i) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("page_index", i);
        AnchorV4DataManager.LIZ.getClass();
        jSONObject.put("identifier", AnchorV4DataManager.LJ);
        IECLiveHybridComponent iECLiveHybridComponent = this.e;
        if (iECLiveHybridComponent != null) {
            iECLiveHybridComponent.sendJsEvent("pdp_header_page_index_update", jSONObject);
        }
    }

    @Override // X.InterfaceC331480CsJ
    public final void LJI(boolean z) throws JSONException {
        String str;
        JSONObject jSONObject = new JSONObject();
        if (z) {
            str = "0";
        } else {
            str = ProfileManager.VERSION;
        }
        jSONObject.put("video_state", str);
        AnchorV4DataManager.LIZ.getClass();
        jSONObject.put("identifier", AnchorV4DataManager.LJ);
        IECLiveHybridComponent iECLiveHybridComponent = this.e;
        if (iECLiveHybridComponent != null) {
            iECLiveHybridComponent.sendJsEvent("pdp_header_video_start_change", jSONObject);
        }
    }

    @Override // com.bytedance.android.ec.host.api.hybrid.IECLiveHybridCallback
    public final void onLoadSuccess(View lynxView) {
        ConfigMode config;
        Float fValueOf;
        float fFloatValue;
        ConfigMode config2;
        ConfigMode config3;
        Intrinsics.checkNotNullParameter(lynxView, "lynxView");
        IECLiveHybridCallback.DefaultImpls.onLoadSuccess(this, lynxView);
        this.f.setLoadSuccess(true);
        HeaderPendantLynx headerPendantLynx = this.d;
        if (headerPendantLynx != null && (config = headerPendantLynx.getConfig()) != null && config.getFontScale()) {
            HeaderPendantLynx headerPendantLynx2 = this.d;
            LynxView lynxView2 = null;
            if (headerPendantLynx2 != null && (config2 = headerPendantLynx2.getConfig()) != null && config2.getFontScaleMaxRatio() != null) {
                HeaderPendantLynx headerPendantLynx3 = this.d;
                if (headerPendantLynx3 != null && (config3 = headerPendantLynx3.getConfig()) != null) {
                    fValueOf = config3.getFontScaleMaxRatio();
                } else {
                    fValueOf = null;
                }
            } else {
                fValueOf = Float.valueOf(LargeFontModeUtil.LIZ());
            }
            Lazy lazy = LargeFontModeUtil.LIZ;
            if (lynxView instanceof LynxView) {
                lynxView2 = (LynxView) lynxView;
            }
            if (fValueOf != null) {
                fFloatValue = fValueOf.floatValue();
            } else {
                fFloatValue = 1.0f;
            }
            if (lynxView2 != null) {
                lynxView2.updateFontScale(fFloatValue);
            }
        }
    }

    @Override // com.bytedance.android.ec.host.api.hybrid.IECLiveHybridCallback
    public final void onInnerFallback(int i, String str) {
        IECLiveHybridCallback.DefaultImpls.onInnerFallback(this, i, str);
    }

    @Override // com.bytedance.android.ec.host.api.hybrid.IECLiveHybridCallback
    public final void onLoadFailed(View view, String str) {
        IECLiveHybridCallback.DefaultImpls.onLoadFailed(this, view, str);
    }

    @Override // com.bytedance.android.ec.host.api.hybrid.IECLiveHybridCallback
    public final void onPageFinished(View view, String str) {
        IECLiveHybridCallback.DefaultImpls.onPageFinished(this, view, str);
    }

    @Override // com.bytedance.android.ec.host.api.hybrid.IECLiveHybridCallback
    public final void onPageStart(View view, String str) {
        IECLiveHybridCallback.DefaultImpls.onPageStart(this, view, str);
    }

    @Override // com.bytedance.android.ec.host.api.hybrid.IECLiveHybridCallback
    public final boolean onFallback(int i, String str) {
        return IECLiveHybridCallback.DefaultImpls.onFallback(this, i, str);
    }

    @Override // com.bytedance.android.ec.host.api.hybrid.IECLiveHybridCallback
    public final void onTemplateLoaded(View view, boolean z) {
        IECLiveHybridCallback.DefaultImpls.onTemplateLoaded(this, view, z);
    }

    @Override // com.bytedance.android.ec.host.api.hybrid.IECLiveHybridCallback
    public final void onReceivedError(View view, String str, String str2) {
        IECLiveHybridCallback.DefaultImpls.onReceivedError(this, view, str, str2);
    }

    @Override // com.bytedance.android.ec.host.api.hybrid.IECLiveHybridCallback
    public final void onTemplateLoaded(View view, boolean z, String str) {
        IECLiveHybridCallback.DefaultImpls.onTemplateLoaded(this, view, z, str);
    }

    @Override // X.InterfaceC331050Crc
    public final /* bridge */ /* synthetic */ void LJIIIZ(int i, Integer num, Object obj) {
    }

    @Override // com.bytedance.android.ec.host.api.hybrid.IECLiveHybridCallback
    public final boolean enableInvoke(String str, JSONObject jSONObject, String str2) {
        return IECLiveHybridCallback.DefaultImpls.enableInvoke(this, str, jSONObject, str2);
    }

    public C331440CsF(Context context, InterfaceC330420Cqb headAbility, HeaderPendantModel pendantModel) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(headAbility, "headAbility");
        Intrinsics.checkNotNullParameter(pendantModel, "pendantModel");
        this.a = context;
        this.b = headAbility;
        this.c = pendantModel;
        PendantType pendantType = PendantType.TYPE_NATIVE;
        this.f = new C1057103y2(context);
        this.g = true;
    }
}
