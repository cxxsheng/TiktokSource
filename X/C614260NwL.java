package X;

import Y.ASListenerS0S0101100_14;
import android.widget.FrameLayout;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.android.marketing.sdk.api.ECMarketingSDK;
import com.bytedance.android.marketing.sdk.api.IMarketingServiceV2;
import com.bytedance.android.marketing.sdk.impl.MarketingServiceImplV2;
import com.bytedance.ies.xbridge.event.EventCenter;
import com.bytedance.ies.xbridge.event.Js2NativeEvent;
import com.bytedance.ies.xbridge.event.JsEventSubscriber;
import com.google.gson.JsonObject;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0NwL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C614260NwL implements C0ZJX {
    public String LIZ = "";
    public FrameLayout LIZIZ;
    public RecyclerView LIZJ;
    public Fragment LIZLLL;
    public String LJ;
    public boolean LJFF;
    public final C614270NwM LJI;
    public final C614280NwN LJII;
    public final ASListenerS0S0101100_14 LJIIIIZZ;

    /* JADX WARN: Type inference failed for: r0v1, types: [X.0NwM] */
    /* JADX WARN: Type inference failed for: r0v2, types: [X.0NwN] */
    public C614260NwL() {
        new LinkedHashMap();
        this.LJ = "";
        this.LJI = new JsEventSubscriber() { // from class: X.0NwM
            @Override // com.bytedance.ies.xbridge.event.JsEventSubscriber
            public void onReceiveJsEvent(Js2NativeEvent jsEvent) {
                Intrinsics.checkNotNullParameter(jsEvent, "jsEvent");
                C614260NwL c614260NwL = this.a;
                c614260NwL.LIZ = "";
                c614260NwL.LIZ = "";
                c614260NwL.LJFF = false;
                RecyclerView recyclerView = c614260NwL.LIZJ;
                if (recyclerView != null) {
                    recyclerView.removeOnScrollListener(c614260NwL.LJIIIIZZ);
                }
                EventCenter.unregisterJsEventSubscriber("ecom.mall.coin_pendant_dismissed", this.a.LJI);
            }
        };
        this.LJII = new InterfaceC2339261Gan() { // from class: X.0NwN
            @Override // X.InterfaceC2339261Gan
            public final void LIZ(String message) {
                Intrinsics.checkNotNullParameter(message, "message");
                this.LIZ.LJFF = false;
            }

            @Override // X.InterfaceC2339261Gan
            public final void LIZIZ(String rit, String component) {
                Intrinsics.checkNotNullParameter(rit, "rit");
                Intrinsics.checkNotNullParameter(component, "component");
                this.LIZ.LJFF = true;
            }
        };
        this.LJIIIIZZ = new ASListenerS0S0101100_14(this, 1);
    }

    @Override // X.C0ZJX
    public final void LJIILJJIL(boolean z) {
        IMarketingServiceV2 iMarketingServiceV2LJIIIZ = MarketingServiceImplV2.LJIIIZ();
        if (iMarketingServiceV2LJIIIZ != null) {
            String str = this.LIZ;
            JsonObject jsonObject = new JsonObject();
            jsonObject.addProperty("visible", Integer.valueOf(z ? 1 : 0));
            jsonObject.addProperty("source", "page");
            iMarketingServiceV2LJIIIZ.LIZLLL(null, "ecom.marketing.event.pageVisibilityChange", jsonObject, null, null, str);
        }
    }

    @Override // X.C0ZJX
    public final void LJIILL(boolean z) {
        IMarketingServiceV2 iMarketingServiceV2LIZIZ;
        Fragment fragment;
        if (this.LIZ.length() == 0 && (fragment = this.LIZLLL) != null) {
            LJIILLIIL(fragment, this.LIZIZ, this.LIZJ, this.LJ);
        }
        if (!z) {
            if (!this.LJFF && (iMarketingServiceV2LIZIZ = ECMarketingSDK.LIZIZ()) != null) {
                iMarketingServiceV2LIZIZ.LJFF(this.LIZ, this.LIZIZ, this.LJII, null, null, null);
                return;
            }
            return;
        }
        if (this.LJFF) {
            IMarketingServiceV2 iMarketingServiceV2LJIIIZ = MarketingServiceImplV2.LJIIIZ();
            if (iMarketingServiceV2LJIIIZ == null) {
                return;
            }
            String str = this.LIZ;
            JsonObject jsonObject = new JsonObject();
            jsonObject.addProperty("pageId", this.LIZ);
            iMarketingServiceV2LJIIIZ.LIZLLL(null, "ecom.marketing.event.resetState", jsonObject, null, null, str);
            return;
        }
        IMarketingServiceV2 iMarketingServiceV2LIZIZ2 = ECMarketingSDK.LIZIZ();
        if (iMarketingServiceV2LIZIZ2 == null) {
            return;
        }
        iMarketingServiceV2LIZIZ2.LJFF(this.LIZ, this.LIZIZ, this.LJII, null, null, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x004b  */
    @Override // X.C0ZJX
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIILLIIL(androidx.fragment.app.Fragment r6, android.widget.FrameLayout r7, androidx.recyclerview.widget.RecyclerView r8, java.lang.String r9) {
        /*
            r5 = this;
            java.lang.String r0 = "fragment"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            java.lang.String r0 = "passThroughMarketingInfo"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
            org.json.JSONObject r0 = new org.json.JSONObject     // Catch: java.lang.Exception -> L18
            r0.<init>(r9)     // Catch: java.lang.Exception -> L18
            java.util.Map r0 = X.C01ZO.LIZIZ(r0)     // Catch: java.lang.Exception -> L18
            java.util.Map r4 = kotlin.collections.MapsKt.toMutableMap(r0)     // Catch: java.lang.Exception -> L18
            goto L29
        L18:
            r4 = move-exception
            java.lang.String r3 = "c.s.a.u.aw.d.com5.mar.ecm59"
            java.lang.String r2 = "regmalcoita"
            java.lang.String r1 = "java/lang/Exception"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
            java.util.LinkedHashMap r4 = new java.util.LinkedHashMap
            r4.<init>()
        L29:
            r5.LIZLLL = r6
            r5.LIZIZ = r7
            r5.LIZJ = r8
            r5.LJ = r9
            com.bytedance.android.marketing.sdk.api.IMarketingServiceV2 r3 = com.bytedance.android.marketing.sdk.api.ECMarketingSDK.LIZIZ()
            r0 = 1
            if (r3 == 0) goto L4b
            com.bytedance.android.marketing.sdk.api.ServiceBuilder r2 = new com.bytedance.android.marketing.sdk.api.ServiceBuilder
            r1 = 0
            r2.<init>(r1, r6, r0)
            java.lang.String r0 = "<set-?>"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
            r2.LJIIL = r4
            java.lang.String r0 = r3.LJ(r2, r1)
            if (r0 != 0) goto L4d
        L4b:
            java.lang.String r0 = ""
        L4d:
            r5.LIZ = r0
            int r0 = r0.length()
            if (r0 <= 0) goto L65
            r5.LIZIZ = r7
            if (r8 == 0) goto L5e
            Y.ASListenerS0S0101100_14 r0 = r5.LJIIIIZZ
            r8.addOnScrollListener(r0)
        L5e:
            java.lang.String r1 = "ecom.mall.coin_pendant_dismissed"
            X.0NwM r0 = r5.LJI
            com.bytedance.ies.xbridge.event.EventCenter.registerJsEventSubscriber(r1, r0)
        L65:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C614260NwL.LJIILLIIL(androidx.fragment.app.Fragment, android.widget.FrameLayout, androidx.recyclerview.widget.RecyclerView, java.lang.String):void");
    }
}
