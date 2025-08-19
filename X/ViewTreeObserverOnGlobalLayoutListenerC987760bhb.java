package X;

import O.O;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.locallife.aweme.groupon.basic.utils.NearbyExtensionUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonElement;
import com.google.gson.JsonParser;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bhb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class ViewTreeObserverOnGlobalLayoutListenerC987760bhb implements InterfaceC996720bw3, ViewTreeObserver.OnGlobalLayoutListener {
    public View a;
    public final View b;
    public final InterfaceC988490bim c;
    public final NearbyPageType d;
    public boolean e;

    @Override // X.InterfaceC996720bw3
    public final Integer LIZ() {
        Integer numValueOf;
        View view;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getContentViewHeight: ");
        View view2 = this.a;
        if (view2 != null) {
            numValueOf = Integer.valueOf(view2.getMeasuredHeight());
        } else {
            numValueOf = null;
        }
        sb.append(numValueOf);
        sb.append("  ");
        StringBuilderCache.release(sb);
        View view3 = this.a;
        if (view3 == null || view3.getVisibility() != 0 || (view = this.a) == null) {
            return null;
        }
        return Integer.valueOf(view.getMeasuredHeight());
    }

    public final void LIZJ() {
        InterfaceC995530bu8 interfaceC995530bu8;
        NearbyExtensionUtils nearbyExtensionUtils = NearbyExtensionUtils.LIZ;
        NearbyPageType nearbyPageType = this.d;
        nearbyExtensionUtils.getClass();
        if (NearbyExtensionUtils.LJIILJJIL(nearbyPageType)) {
            ViewGroup.LayoutParams layoutParams = this.b.getLayoutParams();
            layoutParams.height = -2;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.b, layoutParams);
        } else {
            KeyEvent.Callback callback = this.b;
            if ((callback instanceof InterfaceC995530bu8) && (interfaceC995530bu8 = (InterfaceC995530bu8) callback) != null) {
                interfaceC995530bu8.setLayoutListener(this);
            }
        }
        if (this.a == null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnGlobalLayoutListener(this.b.getViewTreeObserver(), this);
        }
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
        InterfaceC995530bu8 interfaceC995530bu8;
        if (this.a == null) {
            InterfaceC988490bim interfaceC988490bim = this.c;
            View viewZE0 = null;
            if (interfaceC988490bim != null) {
                viewZE0 = interfaceC988490bim.zE0(6, "page-style-container");
            }
            this.a = viewZE0;
            if (viewZE0 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnGlobalLayoutListener(this.b.getViewTreeObserver(), this);
                KeyEvent.Callback callback = this.b;
                if ((callback instanceof InterfaceC995530bu8) && (interfaceC995530bu8 = (InterfaceC995530bu8) callback) != null) {
                    interfaceC995530bu8.setLayoutListener(this);
                }
            }
        }
    }

    public static boolean LIZIZ(String str) {
        if (C1009520cGh.LIZ(str)) {
            try {
                JsonElement jsonElement = new JsonParser().parse(str).getAsJsonObject().get("entrance_layout_config");
                if (!jsonElement.isJsonArray()) {
                    return false;
                }
                if (jsonElement.getAsJsonArray().size() <= 0) {
                    return false;
                }
                return true;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.lo.aw.groupon.bi.dia.ser45", "papagsty", "java/lang/Throwable", ProfileManager.VERSION);
                Object objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
                Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
                if (thM1869exceptionOrNullimpl != null) {
                    CrashlyticsWrapper.log(4, "EntranceHeightUpdate", O.C("parsePageStyle fail: ", thM1869exceptionOrNullimpl.getMessage()));
                }
            }
        }
        return false;
    }

    public final void LIZLLL(String str) {
        InterfaceC995530bu8 interfaceC995530bu8;
        boolean zLIZIZ = LIZIZ(str);
        if (zLIZIZ != this.e) {
            if (zLIZIZ) {
                LIZJ();
            } else {
                KeyEvent.Callback callback = this.b;
                if ((callback instanceof InterfaceC995530bu8) && (interfaceC995530bu8 = (InterfaceC995530bu8) callback) != null) {
                    interfaceC995530bu8.setLayoutListener(null);
                }
                this.a = null;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnGlobalLayoutListener(this.b.getViewTreeObserver(), this);
            }
        } else {
            NearbyExtensionUtils.LIZ.getClass();
            if (NearbyExtensionUtils.LJIILIIL() && zLIZIZ) {
                LIZJ();
            } else if (NearbyExtensionUtils.LJIILJJIL(this.d) && zLIZIZ) {
                LIZJ();
            }
        }
        this.e = zLIZIZ;
    }

    public ViewTreeObserverOnGlobalLayoutListenerC987760bhb(View view, View container, InterfaceC988490bim interfaceC988490bim, NearbyPageType pageType) {
        String strH00;
        Intrinsics.checkNotNullParameter(container, "container");
        Intrinsics.checkNotNullParameter(pageType, "pageType");
        this.a = view;
        this.b = container;
        this.c = interfaceC988490bim;
        this.d = pageType;
        if (interfaceC988490bim != null) {
            strH00 = interfaceC988490bim.h00();
        } else {
            strH00 = null;
        }
        boolean zLIZIZ = LIZIZ(strH00);
        this.e = zLIZIZ;
        if (zLIZIZ) {
            LIZJ();
        }
    }
}
