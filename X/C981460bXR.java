package X;

import android.app.Activity;
import com.bytedance.locallife.aweme.groupon.ai.NearbyClientAiBusiness;
import com.bytedance.locallife.aweme.groupon.container.impl.preload.ClientAiFeedCardInfo;
import com.google.gson.Gson;
import com.ss.android.ugc.aweme.bizmodule.c2feed.experiment.NearbyC2FeedPrefetchOptExperiment;
import com.ss.android.ugc.aweme.poi.PoiServiceImpl;
import com.ss.android.ugc.aweme.poi.bean.PreloadConfig;
import com.ss.android.ugc.aweme.poi.service.IPoiService;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bXR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C981460bXR {
    public List<? extends NearbyClientAiBusiness> LIZIZ;
    public C981450bXQ LIZJ;
    public C981450bXQ LIZLLL;
    public InterfaceC973680bKt LJFF;
    public final Gson LIZ = new Gson();
    public boolean LJ = true;

    public final void LIZ(ClientAiFeedCardInfo clientAiFeedCardInfo) {
        boolean z;
        InterfaceC980900bWX interfaceC980900bWXLIZ;
        Boolean boolValueOf;
        long jLJI;
        C981450bXQ c981450bXQ;
        List<String> poiList = clientAiFeedCardInfo.getPoiList();
        if (poiList != null) {
            for (String poiId : poiList) {
                if (!this.LJ) {
                    C441501gw.LIZ("poiId", "tab_not_visible", false);
                } else {
                    Intrinsics.checkNotNullParameter(poiId, "poiId");
                    String str = C981470bXS.LIZ.get(poiId);
                    if (str != null && str.length() != 0) {
                        z = false;
                    } else {
                        z = true;
                    }
                    if (z) {
                        C441501gw.LIZ("poi", "schema_is_null", false);
                    } else {
                        InterfaceC973680bKt interfaceC973680bKt = this.LJFF;
                        if (interfaceC973680bKt != null && (interfaceC980900bWXLIZ = C984700bcf.LIZIZ.LIZ(interfaceC973680bKt)) != null && (boolValueOf = Boolean.valueOf(interfaceC980900bWXLIZ.Jd(poiId))) != null && boolValueOf.booleanValue()) {
                            if (NearbyC2FeedPrefetchOptExperiment.LIZ().LIZJ()) {
                                C981450bXQ c981450bXQ2 = this.LIZJ;
                                if ((c981450bXQ2 != null && !c981450bXQ2.LIZ()) || ((c981450bXQ = this.LIZLLL) != null && !c981450bXQ.LIZ())) {
                                    C441501gw.LIZ("poi", "limiter_not_available", false);
                                } else {
                                    C981450bXQ c981450bXQ3 = this.LIZJ;
                                    if (c981450bXQ3 != null) {
                                        c981450bXQ3.LIZIZ();
                                    }
                                    C981450bXQ c981450bXQ4 = this.LIZLLL;
                                    if (c981450bXQ4 != null) {
                                        c981450bXQ4.LIZIZ();
                                    }
                                }
                            }
                            IPoiService iPoiServiceLLJJJJLIIL = PoiServiceImpl.LLJJJJLIIL();
                            Activity topActivity = ActivityStack.getTopActivity();
                            C982180bYb c982180bYb = new C982180bYb();
                            c982180bYb.LIZJ(PreloadConfig.Switch.ONLY_PRE_REQUEST);
                            if (NearbyC2FeedPrefetchOptExperiment.LIZ().LJI() <= 0) {
                                jLJI = 35;
                            } else {
                                jLJI = NearbyC2FeedPrefetchOptExperiment.LIZ().LJI();
                            }
                            c982180bYb.LIZLLL = jLJI * 1000;
                            c982180bYb.LIZIZ("groupon_feed", "pre_req_poi_card");
                            iPoiServiceLLJJJJLIIL.LLJJIJI(topActivity, c982180bYb.LIZ(), str, "groupon_feed_preload", false, null);
                            C441501gw.LIZ("poi", "", true);
                        } else {
                            C441501gw.LIZ("poi", "card_not_visible", false);
                        }
                    }
                }
            }
        }
    }

    public final void LIZIZ(ClientAiFeedCardInfo clientAiFeedCardInfo) {
        InterfaceC980900bWX interfaceC980900bWXLIZ;
        Boolean boolValueOf;
        InterfaceC980900bWX interfaceC980900bWXLIZ2;
        Boolean boolValueOf2;
        C981450bXQ c981450bXQ;
        List<String> productList = clientAiFeedCardInfo.getProductList();
        if (productList != null) {
            for (String str : productList) {
                if (!this.LJ) {
                    C441501gw.LIZ("product", "tab_not_visible", false);
                } else {
                    InterfaceC973680bKt interfaceC973680bKt = this.LJFF;
                    if (interfaceC973680bKt != null && (interfaceC980900bWXLIZ = C984700bcf.LIZIZ.LIZ(interfaceC973680bKt)) != null && (boolValueOf = Boolean.valueOf(interfaceC980900bWXLIZ.eb(str))) != null && boolValueOf.booleanValue()) {
                        if (NearbyC2FeedPrefetchOptExperiment.LIZ().LIZJ()) {
                            C981450bXQ c981450bXQ2 = this.LIZJ;
                            if ((c981450bXQ2 != null && !c981450bXQ2.LIZ()) || ((c981450bXQ = this.LIZLLL) != null && !c981450bXQ.LIZ())) {
                                C441501gw.LIZ("product", "limiter_not_available", false);
                            } else {
                                C981450bXQ c981450bXQ3 = this.LIZJ;
                                if (c981450bXQ3 != null) {
                                    c981450bXQ3.LIZIZ();
                                }
                                C981450bXQ c981450bXQ4 = this.LIZLLL;
                                if (c981450bXQ4 != null) {
                                    c981450bXQ4.LIZIZ();
                                }
                            }
                        }
                        InterfaceC973680bKt interfaceC973680bKt2 = this.LJFF;
                        if (interfaceC973680bKt2 != null && (interfaceC980900bWXLIZ2 = C984700bcf.LIZIZ.LIZ(interfaceC973680bKt2)) != null && (boolValueOf2 = Boolean.valueOf(interfaceC980900bWXLIZ2.bj(str))) != null && boolValueOf2.booleanValue()) {
                            C441501gw.LIZ("product", "", true);
                        } else {
                            C441501gw.LIZ("product", "card_view_not_found", false);
                        }
                    } else {
                        C441501gw.LIZ("product", "card_not_visible", false);
                    }
                }
            }
        }
    }
}
