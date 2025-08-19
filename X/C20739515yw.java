package X;

import android.content.Context;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.router.SmartRouter;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.miniapp_api.services.MiniAppServiceProxy;
import com.ss.android.ugc.aweme.poi.model.PoiBundle;
import com.ss.android.ugc.aweme.poi.model.PoiSpu;
import com.ss.android.ugc.aweme.poi.ui.PoiPageService;
import java.util.List;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.15yw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20739515yw {
    public static AbstractC20739915z0 LIZ(int i, C20739615yx params) {
        Intrinsics.checkNotNullParameter(params, "params");
        if (i != 1) {
            if (i != 2) {
                if (i != 5) {
                    final Context context = params.LJFF;
                    return new AbstractC20739915z0(context) { // from class: X.15z1
                        @Override // X.InterfaceC20741015zB
                        public final void LIZ() {
                        }
                    };
                }
                final Context context2 = params.LJFF;
                final C20719115ve c20719115ve = new C20719115ve(params.LIZ, params.LJI, params.LJIIIIZZ);
                return new AbstractC20739915z0(context2, c20719115ve) { // from class: X.15yt
                    public final C20719115ve LIZJ;

                    @Override // X.InterfaceC20741015zB
                    public final void LIZ() {
                        String str;
                        String str2;
                        String str3;
                        String str4;
                        String str5;
                        String str6;
                        String str7;
                        String str8;
                        List<String> list = C028L.LIZ;
                        C20719115ve c20719115ve2 = this.LIZJ;
                        String str9 = c20719115ve2.LIZJ;
                        Pair[] pairArr = new Pair[8];
                        PoiBundle poiBundle = c20719115ve2.LIZIZ;
                        String str10 = "";
                        if (poiBundle == null || (str = poiBundle.poiId) == null) {
                            str = "";
                        }
                        pairArr[0] = TuplesKt.to("poi_id", str);
                        PoiBundle poiBundle2 = this.LIZJ.LIZIZ;
                        if (poiBundle2 == null || (str2 = poiBundle2.sessionId) == null) {
                            str2 = "";
                        }
                        pairArr[1] = TuplesKt.to("trace_session_id", str2);
                        pairArr[2] = TuplesKt.to("force_theme", "light");
                        PoiBundle poiBundle3 = this.LIZJ.LIZIZ;
                        if (poiBundle3 != null) {
                            str3 = poiBundle3.fromExtra;
                        } else {
                            str3 = null;
                        }
                        pairArr[3] = TuplesKt.to("enter_from", str3);
                        PoiBundle poiBundle4 = this.LIZJ.LIZIZ;
                        if (poiBundle4 != null) {
                            str4 = poiBundle4.backendType;
                        } else {
                            str4 = null;
                        }
                        pairArr[4] = TuplesKt.to("poi_backend_type", str4);
                        PoiBundle poiBundle5 = this.LIZJ.LIZIZ;
                        if (poiBundle5 != null) {
                            str5 = poiBundle5.cityCode;
                        } else {
                            str5 = null;
                        }
                        if (C160M.LIZJ(str5)) {
                            str6 = ProfileManager.VERSION;
                        } else {
                            str6 = "0";
                        }
                        pairArr[5] = TuplesKt.to("poi_device_samecity", str6);
                        PoiBundle poiBundle6 = this.LIZJ.LIZIZ;
                        if (poiBundle6 == null || (str7 = poiBundle6.awemeid) == null) {
                            str7 = "";
                        }
                        pairArr[6] = TuplesKt.to("item_id", str7);
                        PoiBundle poiBundle7 = this.LIZJ.LIZIZ;
                        if (poiBundle7 != null && (str8 = poiBundle7.authorId) != null) {
                            str10 = str8;
                        }
                        pairArr[7] = TuplesKt.to("author_id", str10);
                        String strLIZ = C028L.LIZ(str9, MapsKt__MapsKt.mapOf(pairArr), null, 12);
                        if (strLIZ != null) {
                            SmartRouter.buildRoute(this.LIZ, strLIZ).open();
                        }
                    }

                    {
                        Intrinsics.checkNotNullParameter(c20719115ve, "param");
                        this.LIZJ = c20719115ve;
                    }
                };
            }
            final Context context3 = params.LJFF;
            final C20739415yv c20739415yv = new C20739415yv(params.LIZIZ, params.LJI);
            return new AbstractC20739915z0(context3, c20739415yv) { // from class: X.15yy
                public final C20739415yv LIZJ;

                @Override // X.InterfaceC20741015zB
                public final void LIZ() {
                    Context context4;
                    C20739415yv c20739415yv2 = this.LIZJ;
                    if (c20739415yv2 != null && (context4 = this.LIZ) != null) {
                        PoiPageService.LIZJ(context4, c20739415yv2.LIZ, c20739415yv2.LIZIZ);
                    }
                }

                {
                    Integer schemaType;
                    String url;
                    this.LIZJ = c20739415yv;
                    PoiSpu poiSpu = c20739415yv.LIZ;
                    if (poiSpu != null && (schemaType = poiSpu.getSchemaType()) != null && schemaType.intValue() == 2) {
                        PoiSpu poiSpu2 = c20739415yv.LIZ;
                        if (poiSpu2 != null) {
                            url = poiSpu2.getUrl();
                        } else {
                            url = null;
                        }
                        MiniAppServiceProxy.inst().getService().preloadMiniApp(url);
                    }
                }
            };
        }
        final Context context4 = params.LJFF;
        Aweme aweme = params.LIZ;
        PoiBundle poiBundle = params.LJI;
        String str = params.LJII;
        if (poiBundle == null) {
            poiBundle = new PoiBundle();
        }
        final C20718815vb c20718815vb = new C20718815vb(aweme, poiBundle, str);
        return new AbstractC20739915z0(context4, c20718815vb) { // from class: X.15yu
            public final C20718815vb LIZJ;

            @Override // X.InterfaceC20741015zB
            public final void LIZ() {
                Context context5;
                C20718815vb c20718815vb2 = this.LIZJ;
                if (c20718815vb2 != null && (context5 = this.LIZ) != null) {
                    PoiPageService.LJI(context5, c20718815vb2);
                }
            }

            {
                this.LIZJ = c20718815vb;
            }
        };
    }
}
