package X;

import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.kit.web.SSWebView;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.google.gson.JsonSyntaxException;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.setting.BulletWebViewInteractionTouchZone;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS862S0100000_31;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0qJI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1549290qJI implements SSWebView.WebViewEventDelegate {
    public final SSWebView LIZ;
    public boolean LIZIZ;
    public boolean LIZJ;
    public View.OnTouchListener LIZLLL;
    public C0IQW[] LJ;
    public boolean LJFF;
    public long LJI;
    public final Lazy LJII;

    @Override // com.bytedance.ies.bullet.kit.web.SSWebView.WebViewEventDelegate
    public final boolean hasClickInTimeInterval() {
        if (System.currentTimeMillis() - this.LJI < this.LIZ.getTimeInterval()) {
            return true;
        }
        return false;
    }

    public C1549290qJI(SSWebView webView) {
        Intrinsics.checkNotNullParameter(webView, "webView");
        this.LIZ = webView;
        this.LIZIZ = true;
        this.LIZJ = false;
        this.LIZLLL = null;
        this.LJII = LazyKt__LazyJVMKt.lazy(new ALambdaS862S0100000_31(this, 304));
    }

    public final void LIZ(C1549550qJi event) {
        String asString;
        Gson gson;
        Intrinsics.checkNotNullParameter(event, "event");
        JsonObject asJsonObject = GsonProtectorUtils.parse(new JsonParser(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(event.LIZ)).getAsJsonObject();
        JsonElement jsonElement = asJsonObject.get("eventName");
        C0IQW[] c0iqwArr = null;
        if (jsonElement != null) {
            asString = jsonElement.getAsString();
        } else {
            asString = null;
        }
        if (Intrinsics.areEqual(asString, "disableIntercept")) {
            JsonElement jsonElement2 = asJsonObject.get("data");
            if (jsonElement2 != null) {
                try {
                    InterfaceC1572150quA interfaceC1572150quALIZ = C19779812Kj.LIZ.LIZ();
                    if (interfaceC1572150quALIZ != null && (gson = interfaceC1572150quALIZ.getGson()) != null) {
                        c0iqwArr = (C0IQW[]) GsonProtectorUtils.fromJson(gson, jsonElement2, C0IQW[].class);
                    }
                } catch (JsonSyntaxException e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.bul.mod.ba.ui.bul30", "handleJsBroadcastEvent$ad_landpage_release", "com/google/gson/JsonSyntaxException", ProfileManager.VERSION);
                }
            }
            this.LJ = c0iqwArr;
        }
    }

    @Override // com.bytedance.ies.bullet.kit.web.SSWebView.WebViewEventDelegate
    public final boolean onTouchEvent(MotionEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (event.getActionMasked() == 0) {
            boolean z = false;
            this.LJFF = false;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationInWindow(this.LIZ, new int[2]);
            int iPx2dp = UnitUtils.px2dp(event.getRawX() - r6[0]);
            int iPx2dp2 = UnitUtils.px2dp(event.getRawY() - r6[1]);
            C0IQW[] c0iqwArr = this.LJ;
            if (c0iqwArr != null) {
                int length = c0iqwArr.length;
                int i = 0;
                while (true) {
                    if (i >= length) {
                        break;
                    }
                    C0IQW c0iqw = c0iqwArr[i];
                    double d = iPx2dp;
                    if (d >= c0iqw.LIZLLL() && d <= c0iqw.LIZLLL() + c0iqw.LIZJ()) {
                        double d2 = iPx2dp2;
                        if (d2 >= c0iqw.LJ() && d2 <= c0iqw.LJ() + c0iqw.LIZ()) {
                            z = true;
                            break;
                        }
                    }
                    i++;
                }
            }
            this.LJFF = z;
        }
        if (this.LJFF) {
            this.LIZ.requestDisallowInterceptTouchEvent(true);
        }
        if (this.LIZ.h) {
            ((GestureDetector) this.LJII.getValue()).onTouchEvent(event);
            View.OnTouchListener onTouchListener = this.LIZLLL;
            if (onTouchListener != null) {
                onTouchListener.onTouch(this.LIZ, event);
            }
        }
        if (this.LJFF && event.getAction() == 2 && BulletWebViewInteractionTouchZone.INSTANCE.getEnable()) {
            return SSWebView.WebViewEventDelegate.DefaultImpls.onTouchEvent(this, event);
        }
        if (this.LIZJ) {
            if (this.LIZIZ) {
                this.LIZ.requestDisallowInterceptTouchEvent(true);
            } else if (event.getAction() == 2) {
                return true;
            }
            return SSWebView.WebViewEventDelegate.DefaultImpls.onTouchEvent(this, event);
        }
        return SSWebView.WebViewEventDelegate.DefaultImpls.onTouchEvent(this, event);
    }

    @Override // com.bytedance.ies.bullet.kit.web.SSWebView.WebViewEventDelegate
    public final boolean canScrollVertically(int i, boolean z) {
        if (this.LIZJ) {
            if (this.LIZIZ && z) {
                return true;
            }
            return false;
        }
        return SSWebView.WebViewEventDelegate.DefaultImpls.canScrollVertically(this, i, z);
    }
}
