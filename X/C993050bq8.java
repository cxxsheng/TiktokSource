package X;

import android.net.Uri;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.core.IBulletLifeCycle;
import com.bytedance.ies.bullet.service.base.IKitViewService;
import com.bytedance.ies.bullet.service.base.lynx.ILynxClientDelegate;
import com.bytedance.ies.bullet.ui.common.BulletContainerView;
import com.bytedance.locallife.aweme.groupon.bizmodule.feed.monitor.NearbyC2FmpManager;
import com.bytedance.locallife.aweme.groupon.struct.InterruptedReason;
import com.ss.android.ugc.aweme.basic.component.nearbyfragment.NFNearbyDiamondPoiStatusHelper;
import com.ss.android.ugc.aweme.basicmodule.shark.adapter.lynx.LynxElementAdapter;
import com.ss.android.ugc.aweme.basicmodule.shark.impl.dsl.monitor.SharkMobHelper;
import com.ss.android.ugc.aweme.basicmodule.shark.impl.ui.SharkContainerView;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bq8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C993050bq8 extends LynxElementAdapter {
    public final SharkContainerView LIZJ;
    public final C988960bjX LIZLLL;
    public final NearbyPageType LJ;
    public final NFNearbyDiamondPoiStatusHelper LJFF;
    public final NearbyC2FmpManager LJI;
    public final InterfaceC993190bqM LJII;
    public C993250bqS LJIIIIZZ;

    @Override // com.ss.android.ugc.aweme.basicmodule.shark.adapter.lynx.LynxElementAdapter
    public final boolean LJIIIZ(String lynxSchema) {
        Intrinsics.checkNotNullParameter(lynxSchema, "lynxSchema");
        C1000980c2v.LIZ.getClass();
        return C1000980c2v.LIZJ(lynxSchema);
    }

    @Override // com.ss.android.ugc.aweme.basicmodule.shark.adapter.lynx.LynxElementAdapter
    public final String LJIIJ(String lynxSchema) {
        Intrinsics.checkNotNullParameter(lynxSchema, "lynxSchema");
        C1000980c2v c1000980c2v = C1000980c2v.LIZ;
        NearbyPageType nearbyPageType = this.LJ;
        c1000980c2v.getClass();
        return C1000980c2v.LIZ(nearbyPageType, lynxSchema);
    }

    @Override // com.ss.android.ugc.aweme.basicmodule.shark.adapter.lynx.LynxElementAdapter
    public final IBulletLifeCycle LJ(final C993090bqC element, BulletContainerView lynxView) {
        Intrinsics.checkNotNullParameter(element, "element");
        Intrinsics.checkNotNullParameter(lynxView, "lynxView");
        return new IBulletLifeCycle.Base() { // from class: X.0bqO
            @Override // com.bytedance.ies.bullet.core.IBulletLifeCycle.Base, com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
            public final void onFallback(Uri uri, Throwable e) {
                InterfaceC993300bqX interfaceC993300bqX;
                Intrinsics.checkNotNullParameter(uri, "uri");
                Intrinsics.checkNotNullParameter(e, "e");
                C993250bqS c993250bqS = this.LJIIIIZZ;
                if (c993250bqS == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("monitorEvent");
                    c993250bqS = null;
                }
                c993250bqS.LJFF = true;
                c993250bqS.LJIIIZ("0");
                c993250bqS.LJII(e.getMessage());
                NFNearbyDiamondPoiStatusHelper nFNearbyDiamondPoiStatusHelper = this.LJFF;
                if (nFNearbyDiamondPoiStatusHelper != null && (interfaceC993300bqX = nFNearbyDiamondPoiStatusHelper.LIZJ) != null) {
                    String string = uri.toString();
                    if (string == null) {
                        string = "";
                    }
                    interfaceC993300bqX.LIZ(string, e);
                }
            }

            @Override // com.bytedance.ies.bullet.core.IBulletLifeCycle.Base, com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
            public final void onLoadUriSuccess(Uri uri, IKitViewService iKitViewService) {
                InterfaceC993300bqX interfaceC993300bqX;
                Intrinsics.checkNotNullParameter(uri, "uri");
                C993250bqS c993250bqS = this.LJIIIIZZ;
                C993250bqS c993250bqS2 = null;
                if (c993250bqS == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("monitorEvent");
                    c993250bqS = null;
                }
                if (c993250bqS.LJFF) {
                    C993250bqS c993250bqS3 = this.LJIIIIZZ;
                    if (c993250bqS3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("monitorEvent");
                    } else {
                        c993250bqS2 = c993250bqS3;
                    }
                    c993250bqS2.LJI(ProfileManager.VERSION);
                    c993250bqS2.LJ(false);
                } else {
                    C993250bqS c993250bqS4 = this.LJIIIIZZ;
                    if (c993250bqS4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("monitorEvent");
                    } else {
                        c993250bqS2 = c993250bqS4;
                    }
                    c993250bqS2.LJIIIZ(ProfileManager.VERSION);
                    c993250bqS2.LJ(false);
                }
                NFNearbyDiamondPoiStatusHelper nFNearbyDiamondPoiStatusHelper = this.LJFF;
                if (nFNearbyDiamondPoiStatusHelper != null && (interfaceC993300bqX = nFNearbyDiamondPoiStatusHelper.LIZJ) != null) {
                    String string = uri.toString();
                    if (string == null) {
                        string = "";
                    }
                    interfaceC993300bqX.LIZIZ(string);
                }
            }

            @Override // com.bytedance.ies.bullet.core.IBulletLifeCycle.Base, com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
            public final void onLoadFail(Uri uri, Throwable e) {
                InterfaceC993300bqX interfaceC993300bqX;
                Intrinsics.checkNotNullParameter(uri, "uri");
                Intrinsics.checkNotNullParameter(e, "e");
                C993250bqS c993250bqS = this.LJIIIIZZ;
                if (c993250bqS == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("monitorEvent");
                    c993250bqS = null;
                }
                if (c993250bqS.LJFF) {
                    C993250bqS c993250bqS2 = this.LJIIIIZZ;
                    if (c993250bqS2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("monitorEvent");
                        c993250bqS2 = null;
                    }
                    c993250bqS2.LJI("0");
                    c993250bqS2.LJFF(e.getMessage());
                    c993250bqS2.LJ(false);
                } else {
                    C993250bqS c993250bqS3 = this.LJIIIIZZ;
                    if (c993250bqS3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("monitorEvent");
                        c993250bqS3 = null;
                    }
                    c993250bqS3.LJIIIZ("0");
                    c993250bqS3.LJII(e.getMessage());
                    c993250bqS3.LJ(false);
                }
                Pair[] pairArr = new Pair[4];
                pairArr[0] = TuplesKt.to("sdk_version", "0.0.3");
                C993250bqS c993250bqS4 = this.LJIIIIZZ;
                if (c993250bqS4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("monitorEvent");
                    c993250bqS4 = null;
                }
                pairArr[1] = TuplesKt.to("isFallback", String.valueOf(c993250bqS4.LJFF));
                pairArr[2] = TuplesKt.to("cardType", String.valueOf(element.LJI()));
                String message = e.getMessage();
                String str = "";
                if (message == null) {
                    message = "";
                }
                pairArr[3] = TuplesKt.to("error", message);
                SharkMobHelper.LIZJ("create_view_failed", "", "load lynx failed", MapsKt__MapsKt.mapOf(pairArr));
                NFNearbyDiamondPoiStatusHelper nFNearbyDiamondPoiStatusHelper = this.LJFF;
                if (nFNearbyDiamondPoiStatusHelper != null && (interfaceC993300bqX = nFNearbyDiamondPoiStatusHelper.LIZJ) != null) {
                    String string = uri.toString();
                    if (string != null) {
                        str = string;
                    }
                    interfaceC993300bqX.LIZ(str, e);
                }
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.basicmodule.shark.adapter.lynx.LynxElementAdapter
    public final ILynxClientDelegate LJFF(final C993090bqC element, BulletContainerView lynxView) {
        Intrinsics.checkNotNullParameter(element, "element");
        Intrinsics.checkNotNullParameter(lynxView, "lynxView");
        return new ILynxClientDelegate.Base() { // from class: X.0bqN
            @Override // com.bytedance.ies.bullet.service.base.lynx.ILynxClientDelegate.Base, com.bytedance.ies.bullet.service.base.lynx.ILynxClientDelegate
            public final void onFirstScreen(IKitViewService iKitViewService) {
                boolean z = C993700brB.LIZJ;
                String id = element.LJFF();
                Intrinsics.checkNotNullParameter(id, "id");
                C993700brB.LJFF.remove(id);
            }

            @Override // com.bytedance.ies.bullet.service.base.lynx.ILynxClientDelegate.Base, com.bytedance.ies.bullet.service.base.lynx.ILynxClientDelegate
            public final void onRuntimeReady(IKitViewService iKitViewService) {
                super.onRuntimeReady(iKitViewService);
                InterfaceC993190bqM interfaceC993190bqM = this.LJII;
                if (interfaceC993190bqM != null) {
                    interfaceC993190bqM.LIZJ(element.LJI());
                }
            }

            @Override // com.bytedance.ies.bullet.service.base.lynx.ILynxClientDelegate.Base, com.bytedance.ies.bullet.service.base.lynx.ILynxClientDelegate
            public final void onTimingSetup(Map<String, Object> map) {
                Map map2;
                Long l;
                NearbyC2FmpManager nearbyC2FmpManager;
                if (element.LJI() == 6) {
                    Object obj = null;
                    if (map != null) {
                        obj = map.get("setup_timing");
                    }
                    if ((obj instanceof Map) && (map2 = (Map) obj) != null) {
                        Object obj2 = map2.get("draw_end");
                        if ((obj2 instanceof Long) && (l = (Long) obj2) != null && (nearbyC2FmpManager = this.LJI) != null) {
                            nearbyC2FmpManager.LJJIJ(l.longValue(), "", false);
                        }
                    }
                }
            }

            @Override // com.bytedance.ies.bullet.service.base.lynx.ILynxClientDelegate.Base, com.bytedance.ies.bullet.service.base.lynx.ILynxClientDelegate
            public final void onLoadFailed(IKitViewService iKitViewService, String str) {
                NearbyC2FmpManager nearbyC2FmpManager;
                if (element.LJI() == 6 && (nearbyC2FmpManager = this.LJI) != null) {
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    String reason = InterruptedReason.DIAMOND_LYNX_FAILED.getValue();
                    Intrinsics.checkNotNullParameter(reason, "reason");
                    nearbyC2FmpManager.LJJIJ(jCurrentTimeMillis, reason, true);
                }
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.basicmodule.shark.adapter.lynx.LynxElementAdapter
    public final void LJI(C993090bqC element, C996690bw0 c996690bw0) {
        AbstractC992620bpR abstractC992620bpR;
        C993440bql c993440bql;
        AbstractC992620bpR abstractC992620bpR2;
        C993440bql c993440bql2;
        Intrinsics.checkNotNullParameter(element, "element");
        if (this.LIZ && this.LIZIZ && (abstractC992620bpR = element.LJIIIZ) != null && (c993440bql = abstractC992620bpR.LJIIIIZZ) != null && c993440bql.LIZ("onSkylightShowChanged", element.LJIILIIL())) {
            InterfaceC993190bqM interfaceC993190bqM = this.LJII;
            if (interfaceC993190bqM != null) {
                interfaceC993190bqM.LIZIZ();
            }
            Map<String, String> mapLJIILIIL = element.LJIILIIL();
            if (mapLJIILIIL != null && (abstractC992620bpR2 = element.LJIIIZ) != null && (c993440bql2 = abstractC992620bpR2.LJIIIIZZ) != null) {
                c993440bql2.LIZIZ("onSkylightShowChanged", mapLJIILIIL);
            }
            this.LIZIZ = false;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x00a2  */
    @Override // com.ss.android.ugc.aweme.basicmodule.shark.adapter.lynx.LynxElementAdapter
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJII(X.AbstractC992620bpR r8, X.C993090bqC r9, X.C996690bw0 r10) {
        /*
            Method dump skipped, instructions count: 259
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C993050bq8.LJII(X.0bpR, X.0bqC, X.0bw0):void");
    }

    public C993050bq8(SharkContainerView sharkContainerView, C988960bjX c988960bjX, NearbyPageType pageType, NFNearbyDiamondPoiStatusHelper nFNearbyDiamondPoiStatusHelper, NearbyC2FmpManager nearbyC2FmpManager, C988540bir c988540bir) {
        Intrinsics.checkNotNullParameter(pageType, "pageType");
        this.LIZJ = sharkContainerView;
        this.LIZLLL = c988960bjX;
        this.LJ = pageType;
        this.LJFF = nFNearbyDiamondPoiStatusHelper;
        this.LJI = nearbyC2FmpManager;
        this.LJII = c988540bir;
    }
}
