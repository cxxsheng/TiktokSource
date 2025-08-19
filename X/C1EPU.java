package X;

import android.text.TextUtils;
import android.view.View;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.poi.bean.SearchTab;
import com.ss.android.ugc.aweme.poi.impression.ImpressionManager;
import com.ss.android.ugc.aweme.poi.model.PoiStruct;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1EPU, reason: invalid class name */
/* loaded from: classes46.dex */
public final class C1EPU extends ImpressionManager<C16JR> implements C161Q {
    public final String LJII;
    public final SearchTab LJIIIIZZ;

    public C1EPU(SearchTab searchTab) {
        Intrinsics.checkNotNullParameter(searchTab, "searchTab");
        this.LJII = "poi_choose_page";
        this.LJIIIIZZ = searchTab;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v36, types: [X.1EOd] */
    @Override // X.C161Q
    public final void LIZ(final PoiStruct poiStruct, View itemView, final String str, final String str2, final String str3) {
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        if (poiStruct == null) {
            return;
        }
        if (!(itemView instanceof C1EP7)) {
            ALog.d("PoiImpression", "bind view is not impression view");
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("bind view item:");
        sb.append(poiStruct.poiId);
        ALog.d("PoiImpression", StringBuilderCache.release(sb));
        C1EPY c1epy = new C1EPY(poiStruct);
        C1EP7 layout = (C1EP7) itemView;
        InterfaceC2284981EPd interfaceC2284981EPd = new InterfaceC2284981EPd(this, poiStruct, str, str2, str3) { // from class: X.16JQ
            public final PoiStruct LIZ;
            public final String LIZIZ;
            public final String LIZJ;
            public final String LIZLLL;
            public final /* synthetic */ C1EPU LJ;

            @Override // X.InterfaceC2284981EPd
            public final void LIZ(boolean z) {
                boolean z2;
                String str4;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("onImpression item:");
                sb2.append(this.LIZ.poiId);
                sb2.append(", first:");
                sb2.append(z);
                sb2.append(", title:");
                sb2.append(this.LIZ.getPoiName());
                ALog.d("PoiImpression", StringBuilderCache.release(sb2));
                if (!z) {
                    return;
                }
                C1EPU c1epu = this.LJ;
                String str5 = c1epu.LJII;
                PoiStruct poiStruct2 = this.LIZ;
                String str6 = poiStruct2.poiId;
                if (str6 == null) {
                    str6 = "";
                }
                SearchTab searchTab = c1epu.LJIIIIZZ;
                if (poiStruct2.spuCount > 0 && ((str4 = poiStruct2.searchRightConf) == null || str4.length() == 0)) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                PoiStruct poiStruct3 = this.LIZ;
                C168Y c168y = new C168Y(str5, str6, searchTab, z2, poiStruct3.isCps, C041T.LIZ(poiStruct3.searchRightConf), this.LIZIZ, this.LIZJ, this.LIZLLL) { // from class: X.16JR
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        String str7;
                        String str8;
                        super("publish_poi_card_show");
                        Intrinsics.checkNotNullParameter(str5, "from");
                        Intrinsics.checkNotNullParameter(str6, "poiId");
                        Intrinsics.checkNotNullParameter(searchTab, "tabId");
                        put("enter_from", str5);
                        if (TextUtils.isEmpty(str)) {
                            str7 = "default_search_poi";
                        } else {
                            str7 = "search_poi";
                        }
                        put("enter_method", str7);
                        put("search_region_type", str);
                        if (SearchTab.Location == searchTab) {
                            str8 = "add_location";
                        } else {
                            str8 = "store_promotion";
                        }
                        put("publish_type", str8);
                        put("poi_id", str6);
                        put("tab_id", Integer.valueOf(searchTab.getValue()));
                        put("is_has_product_label", Integer.valueOf(z2 ? 1 : 0));
                        put("is_fe", Integer.valueOf(z ? 1 : 0));
                        put("is_mall", Integer.valueOf(z ? 1 : 0));
                        put("creation_id", str);
                    }
                };
                C1002310c54.LIZLLL(c168y.LIZ, c168y.toJson());
            }

            {
                Intrinsics.checkNotNullParameter(poiStruct, "poi");
                this.LJ = this;
                this.LIZ = poiStruct;
                this.LIZIZ = str;
                this.LIZJ = str2;
                this.LIZLLL = str3;
            }
        };
        Intrinsics.checkNotNullParameter(layout, "layout");
        if (ImpressionManager.LJI == null) {
            ImpressionManager.LJI = new Object() { // from class: X.1EOd
            };
        }
        C2284721EOd c2284721EOd = ImpressionManager.LJI;
        if (c2284721EOd != null) {
            C1EPV c1epv = (C1EPV) ((HashMap) this.LIZLLL).get(c1epy);
            if (c1epv == null) {
                C1EPW c1epw = new C1EPW();
                c1epw.LIZ = c1epy.LIZIZ;
                c1epw.LIZIZ = 0L;
                c1epw.LIZJ = c1epy.LIZJ;
                c1epw.LIZLLL = 0;
                c1epw.LJ = false;
                c1epw.LJFF = interfaceC2284981EPd;
                c1epw.LJI = null;
                c1epv = new C1EPV();
                c1epv.LIZLLL = c1epw.LIZ;
                c1epv.LJ = c1epw.LIZIZ;
                c1epv.LJFF = c1epw.LIZJ;
                c1epv.LJI = c1epw.LIZLLL;
                c1epv.LJIIIIZZ = c1epw.LJ;
                c1epv.LJIIJ = c1epw.LJFF;
                c1epv.LJIIJJI = c1epw.LJI;
                ((HashMap) this.LIZLLL).put(c1epy, c1epv);
            } else {
                c1epv.LJIIJ = interfaceC2284981EPd;
                c1epv.LJIIJJI = null;
            }
            layout.LIZ(c1epv);
            if (!this.LJ.containsKey(layout)) {
                this.LJ.put(layout, null);
            }
            List arrayList = (List) ((HashMap) this.LIZIZ).get(c2284721EOd);
            if (arrayList == null) {
                arrayList = new ArrayList();
                ((HashMap) this.LIZIZ).put(c2284721EOd, arrayList);
            }
            if (!arrayList.contains(c1epy)) {
                arrayList.add(c1epy);
            }
            C1EPX c1epx = (C1EPX) ((HashMap) this.LIZJ).get(c2284721EOd);
            if (c1epx == null) {
                c1epx = new C1EPX(this.LIZ);
                ((HashMap) this.LIZJ).put(c2284721EOd, c1epx);
            }
            c1epx.LIZ.put(c1epy, C1EPX.LIZIZ);
        }
    }
}
