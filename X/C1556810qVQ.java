package X;

import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import com.bytedance.ies.bullet.kit.web.SSWebView;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.ss.android.ugc.aweme.ad_xplayer_api.AdXPlayerService;
import com.ss.android.ugc.aweme.bullet.utils.BulletUriBuilder;
import com.ss.android.ugc.aweme.commercialize.utils.AdDataUtilsServiceImpl;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0qVQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1556810qVQ implements InterfaceC19721511z8 {
    public final /* synthetic */ C1556780qVN LIZ;
    public final /* synthetic */ Aweme LIZIZ;

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.InterfaceC19721511z8
    public final SSWebView LIZ(View view) {
        if (view instanceof InterfaceC1556820qVR) {
            return ((InterfaceC1556820qVR) view).getSSWebView();
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.InterfaceC19721511z8
    public final void LIZJ(View view) {
        if (view instanceof InterfaceC1556820qVR) {
            InterfaceC1556820qVR interfaceC1556820qVR = (InterfaceC1556820qVR) view;
            interfaceC1556820qVR.getView().release();
            C1545000qCN.LIZ(interfaceC1556820qVR.getSSWebView());
        }
    }

    public C1556810qVQ(C1556780qVN c1556780qVN, Aweme aweme) {
        this.LIZ = c1556780qVN;
        this.LIZIZ = aweme;
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x006b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.bytedance.ies.bullet.ui.common.BulletContainerView LIZLLL(android.app.Activity r4, java.lang.String r5) {
        /*
            r3 = this;
            java.lang.String r0 = "context"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
            java.lang.String r0 = "scene"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            X.0qKh r0 = com.ss.android.ugc.aweme.landpage.IAdLandPageService.Companion
            r0.getClass()
            com.ss.android.ugc.aweme.landpage.IAdLandPageService r0 = X.C1550160qKh.LIZ()
            X.0qVR r2 = r0.createCommonBizWebView(r4)
            if (r2 == 0) goto L2a
            r0 = 0
            com.ss.android.ugc.aweme.bullet.api.IBulletService r0 = com.ss.android.ugc.aweme.bullet.impl.BulletService.createIBulletServicebyMonsterPlugin(r0)
            java.lang.String r1 = r0.getBulletBid()
            X.0q6s r0 = new X.0q6s
            r0.<init>(r4)
            r2.LJIJI(r1, r0)
        L2a:
            int r1 = r5.hashCode()
            r0 = -1745976628(0xffffffff97ee82cc, float:-1.5413407E-24)
            if (r1 == r0) goto L5d
            r0 = -1080702939(0xffffffffbf95c825, float:-1.1701704)
            if (r1 == r0) goto L4f
            r0 = 1270270966(0x4bb6cbf6, float:2.3959532E7)
            if (r1 != r0) goto L6b
            java.lang.String r1 = "xplayer_end_mask"
            boolean r0 = r5.equals(r1)
            if (r0 == 0) goto L6b
            if (r2 == 0) goto L6e
            r2.setXPlayerTag(r1)
        L4a:
            com.bytedance.ies.bullet.ui.common.BulletContainerView r0 = r2.getView()
            return r0
        L4f:
            java.lang.String r1 = "xplayer_middle_hori_dialog"
            boolean r0 = r5.equals(r1)
            if (r0 == 0) goto L6b
            if (r2 == 0) goto L6e
            r2.setXPlayerTag(r1)
            goto L4a
        L5d:
            java.lang.String r1 = "xplayer_middle_dialog"
            boolean r0 = r5.equals(r1)
            if (r0 == 0) goto L6b
            if (r2 == 0) goto L6e
            r2.setXPlayerTag(r1)
            goto L4a
        L6b:
            if (r2 == 0) goto L6e
            goto L4a
        L6e:
            r0 = 0
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1556810qVQ.LIZLLL(android.app.Activity, java.lang.String):com.bytedance.ies.bullet.ui.common.BulletContainerView");
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.InterfaceC19721511z8
    public final void LIZIZ(View view, String url, String scene, final Function2 function2) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(scene, "scene");
        if (!(view instanceof InterfaceC1556820qVR)) {
            return;
        }
        switch (scene.hashCode()) {
            case -1745976628:
                if (!scene.equals("xplayer_middle_dialog")) {
                    return;
                }
                break;
            case -1227934127:
                if (!scene.equals("xplayer_fallback_landpage")) {
                    return;
                }
                C1556780qVN c1556780qVN = this.LIZ;
                Aweme aweme = this.LIZIZ;
                c1556780qVN.getClass();
                Bundle bundleLJIILLIIL = AdDataUtilsServiceImpl.LJJ().LJIILLIIL(aweme);
                ((InterfaceC1556820qVR) view).LJIIL(BulletUriBuilder.LIZIZ(url, CollectionsKt__CollectionsJVMKt.listOf("ad_commerce"), bundleLJIILLIIL, new C1526730piu(AppContextManager.INSTANCE.getApplicationContext())), null, bundleLJIILLIIL, null);
                return;
            case -1080702939:
                if (!scene.equals("xplayer_middle_hori_dialog")) {
                    return;
                }
                break;
            case 1270270966:
                if (!scene.equals("xplayer_end_mask")) {
                    return;
                }
                C1556780qVN c1556780qVN2 = this.LIZ;
                Aweme aweme2 = this.LIZIZ;
                c1556780qVN2.getClass();
                Bundle bundleLIZ = C1556780qVN.LIZ(aweme2, url, "xplayer_end_mask");
                Uri uriLIZIZ = BulletUriBuilder.LIZIZ(url, CollectionsKt__CollectionsJVMKt.listOf("ad_commerce"), bundleLIZ, new C1526730piu(AppContextManager.INSTANCE.getApplicationContext()));
                final C1556780qVN c1556780qVN3 = this.LIZ;
                ((InterfaceC1556820qVR) view).LJIIL(uriLIZIZ, null, bundleLIZ, new C1313500kAz() { // from class: X.0ql7
                    @Override // X.C1313500kAz, com.bytedance.ies.bullet.core.IBulletLifeCycle.Base, com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
                    public final void onLoadFail(Uri uri, Throwable e) throws JSONException {
                        String str;
                        String str2;
                        Intrinsics.checkNotNullParameter(uri, "uri");
                        Intrinsics.checkNotNullParameter(e, "e");
                        C1556780qVN c1556780qVN4 = c1556780qVN3;
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("refer", "background");
                        JSONObject jSONObject2 = new JSONObject();
                        jSONObject2.put("click_type", "xplay");
                        jSONObject.put("ad_extra_data", jSONObject2);
                        AdXPlayerService.Companion companion = AdXPlayerService.Companion;
                        C19766412Ff adXPlayerModel = companion.get().getAdXPlayerModel();
                        if (adXPlayerModel != null) {
                            str = adXPlayerModel.LJFF;
                        } else {
                            str = null;
                        }
                        jSONObject.put("log_extra", str);
                        C19766412Ff adXPlayerModel2 = companion.get().getAdXPlayerModel();
                        if (adXPlayerModel2 == null || (str2 = adXPlayerModel2.LIZJ) == null) {
                            str2 = "0";
                        }
                        c1556780qVN4.onV1Event("landing_ad", "othershow_fail", jSONObject, str2, null);
                        Function2<Uri, Throwable, Unit> function22 = function2;
                        if (function22 != null) {
                            function22.invoke(uri, e);
                        }
                    }
                });
                return;
            default:
                return;
        }
        C1556780qVN c1556780qVN4 = this.LIZ;
        Aweme aweme3 = this.LIZIZ;
        c1556780qVN4.getClass();
        Bundle bundleLIZ2 = C1556780qVN.LIZ(aweme3, url, scene);
        ((InterfaceC1556820qVR) view).LJIIL(BulletUriBuilder.LIZIZ(url, CollectionsKt__CollectionsJVMKt.listOf("ad_commerce"), bundleLIZ2, new C1526730piu(AppContextManager.INSTANCE.getApplicationContext())), null, bundleLIZ2, null);
    }
}
