package X;

import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.aweme.cube.api.i.IPoiLynxKitDelegate;
import com.bytedance.ies.ugc.aweme.dito.core.BaseDitoView;
import com.bytedance.ies.ugc.aweme.dito.utils.DimensUtilKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.location.SimpleLocationHelper;
import com.ss.android.ugc.aweme.newdetail.widget.PoiDetailBgView;
import com.ss.android.ugc.aweme.newdetail.widget.lynx.PoiSimpleLynxView;
import com.ss.android.ugc.aweme.poi.model.AlbumTabListModel;
import com.ss.android.ugc.aweme.poi.model.PoiPhoto;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.ugc.aweme.large_font_mode_impl.service.LargeFontModeService;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.1642, reason: invalid class name */
/* loaded from: classes38.dex */
public final class AnonymousClass1642 extends C164E {
    public final BaseDitoView<?> c;
    public final int d;
    public final String e;
    public int f;
    public final PoiSimpleLynxView g;
    public final PoiDetailBgView h;
    public final long i;
    public long j;
    public final int k;
    public final int l;

    /* renamed from: m, reason: collision with root package name */
    public String f4228m;
    public boolean n;

    @Override // X.C164E
    public final void LJJIZ() {
    }

    @Override // X.C164E
    public final void i2(PoiPhoto poiPhoto, int i, int i2) {
        Intrinsics.checkNotNullParameter(poiPhoto, "poiPhoto");
    }

    @Override // X.C164E
    public final void k2() {
    }

    @Override // X.C164E
    public final void l2() {
    }

    @Override // X.C164E
    public final void m2() {
    }

    @Override // X.C164E
    public final void onDestroy() {
    }

    @Override // X.C164E
    public final void p2() {
    }

    @Override // X.C164E
    public final void q2() {
    }

    @Override // X.C164E
    public final void r2(int i) {
        this.f = i;
    }

    public final void s2(String tabId) throws JSONException {
        Intrinsics.checkNotNullParameter(tabId, "tabId");
        this.f4228m = tabId;
        PoiSimpleLynxView poiSimpleLynxView = this.g;
        if (poiSimpleLynxView != null) {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("session_id", this.e);
            jSONObject.put("current_tab_id", tabId);
            IPoiLynxKitDelegate delegate = poiSimpleLynxView.getDelegate();
            if (delegate != null) {
                delegate.sendEvent("poi_header_content_current_tab_id", jSONObject);
            }
        }
    }

    @Override // X.C164E
    public final void o2(int i, int i2) throws JSONException {
        if (System.currentTimeMillis() - this.j < this.i && this.k == i2) {
            return;
        }
        PoiDetailBgView poiDetailBgView = this.h;
        if (poiDetailBgView != null) {
            poiDetailBgView.setBgTop((this.f - i) + DimensUtilKt.LIZIZ(Integer.valueOf(this.l)));
        }
        this.j = System.currentTimeMillis();
        PoiSimpleLynxView poiSimpleLynxView = this.g;
        if (poiSimpleLynxView != null) {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("session_id", this.e);
            jSONObject.put("height", DimensUtilKt.getPx2Dp(Integer.valueOf(this.f - i)) + this.l);
            jSONObject.put("style_mode", i2);
            jSONObject.put("tab_id", this.f4228m);
            jSONObject.put("should_reset", this.n ? 1 : 0);
            IPoiLynxKitDelegate delegate = poiSimpleLynxView.getDelegate();
            if (delegate != null) {
                delegate.sendEvent("poi_header_unfold_state_change", jSONObject);
            }
        }
        this.n = false;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AnonymousClass1642(View itemView, BaseDitoView ditoView, int i, String sessionId, int i2) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(ditoView, "ditoView");
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        this.c = ditoView;
        this.d = i;
        this.e = sessionId;
        this.f = i2;
        this.g = (PoiSimpleLynxView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.t6e);
        this.h = (PoiDetailBgView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.txb);
        this.i = 16L;
        this.j = System.currentTimeMillis();
        this.k = -1;
        this.l = 12;
        this.f4228m = "";
    }

    @Override // X.C164E
    public final void h2(final C20646215jt itemData, int i, int i2, final List<AlbumTabListModel> subTabItemList, final int i3, final int i4) {
        String strLIZJ;
        Intrinsics.checkNotNullParameter(itemData, "itemData");
        Intrinsics.checkNotNullParameter(subTabItemList, "subTabItemList");
        PoiSimpleLynxView poiSimpleLynxView = this.g;
        if (poiSimpleLynxView != null) {
            poiSimpleLynxView.LJIIIIZZ(false, this.c);
        }
        itemData.getClass();
        PoiSimpleLynxView poiSimpleLynxView2 = this.g;
        if (poiSimpleLynxView2 != null) {
            AnonymousClass1644 anonymousClass1644LIZIZ = itemData.LIZIZ();
            if (anonymousClass1644LIZIZ != null) {
                strLIZJ = anonymousClass1644LIZIZ.LIZJ();
            } else {
                strLIZJ = null;
            }
            poiSimpleLynxView2.LIZ(strLIZJ, "", this.e, MapsKt__MapsKt.mapOf(TuplesKt.to("font_scale", String.valueOf(LargeFontModeService.LIZ().getCurrentFontScale())), TuplesKt.to("trace_session_id", this.e)), new InterfaceC1915360zpj() { // from class: X.1643
                @Override // X.InterfaceC1915360zpj
                public final Map<String, Object> getGlobalProps() {
                    return MapsKt__MapsKt.emptyMap();
                }

                @Override // X.InterfaceC1915360zpj
                public final Map<String, Object> LIZ() {
                    String strLJ;
                    String strLIZ;
                    List<AlbumTabListModel> list = subTabItemList;
                    ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
                    Iterator<T> it = list.iterator();
                    while (it.hasNext()) {
                        arrayList.add(GsonUtil.toJson(it.next()));
                    }
                    boolean z = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("poi_repo", 1).getBoolean("poi_head_video_play_mute_status", true);
                    Pair[] pairArr = new Pair[11];
                    pairArr[0] = TuplesKt.to("photo_page_tab_list", arrayList.toString());
                    pairArr[1] = TuplesKt.to("location_permission", Integer.valueOf(SimpleLocationHelper.Companion.isLocationEnabled() ? 1 : 0));
                    AnonymousClass1644 anonymousClass1644LIZIZ2 = itemData.LIZIZ();
                    if (anonymousClass1644LIZIZ2 == null || (strLJ = anonymousClass1644LIZIZ2.LJ()) == null) {
                        strLJ = "";
                    }
                    pairArr[2] = TuplesKt.to("sub_tab_page_symbol", strLJ);
                    AnonymousClass1644 anonymousClass1644LIZIZ3 = itemData.LIZIZ();
                    if (anonymousClass1644LIZIZ3 == null || (strLIZ = anonymousClass1644LIZIZ3.LIZ()) == null) {
                        strLIZ = "";
                    }
                    pairArr[3] = TuplesKt.to("anchor_tab_id", strLIZ);
                    String strLIZJ2 = itemData.LIZJ();
                    if (strLIZJ2 == null) {
                        strLIZJ2 = "";
                    }
                    pairArr[4] = TuplesKt.to("tab_id", strLIZJ2);
                    String strLJ2 = itemData.LJ();
                    if (strLJ2 == null) {
                        strLJ2 = "";
                    }
                    pairArr[5] = TuplesKt.to("tab_name", strLJ2);
                    pairArr[6] = TuplesKt.to("style_mode", Integer.valueOf(i4));
                    pairArr[7] = TuplesKt.to("muted_status", Integer.valueOf(z ? 1 : 0));
                    pairArr[8] = TuplesKt.to("init_height", Integer.valueOf(DimensUtilKt.getPx2Dp(Integer.valueOf(i3)) + this.l));
                    pairArr[9] = TuplesKt.to("fold_height", Integer.valueOf(DimensUtilKt.getPx2Dp(Integer.valueOf(this.f)) + this.l));
                    pairArr[10] = TuplesKt.to("unfold_height", Integer.valueOf(DimensUtilKt.getPx2Dp(Integer.valueOf(this.d)) + this.l));
                    return MapsKt__MapsKt.plus(MapsKt__MapsKt.mapOf(pairArr), MapsKt__MapsKt.mapOf(TuplesKt.to("session_id", this.e), TuplesKt.to("mob_params", "")));
                }
            });
        }
        PoiDetailBgView poiDetailBgView = this.h;
        if (poiDetailBgView != null) {
            poiDetailBgView.setHeadOptSwitch(true);
        }
        PoiDetailBgView poiDetailBgView2 = this.h;
        if (poiDetailBgView2 != null) {
            poiDetailBgView2.setBgTop(i3 + DimensUtilKt.LIZIZ(Integer.valueOf(this.l)));
        }
    }
}
