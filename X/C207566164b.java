package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.locallife.dito.core.viewmodel.DitoDataCenter;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.poi.model.PoiBundle;
import com.ss.android.ugc.aweme.poi.model.PoiPhoto;
import com.xiaomi.mipush.sdk.Constants;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS401S0000000_42;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.164b, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public class C207566164b implements InterfaceC207586164v {
    public PoiBundle LIZ;
    public DitoDataCenter LIZIZ;
    public boolean LIZJ;
    public boolean LIZLLL;

    public final String LJIIL() {
        if (this.LIZJ) {
            return ProfileManager.VERSION;
        }
        return "0";
    }

    public final JSONObject LJIIJ() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("poi_pic_mode", 2);
        jSONObject.put("top_pic_status", LJIIJJI());
        return jSONObject;
    }

    public final String LJIIJJI() {
        C1915930zqe<Integer> c1915930zqeLJJJJI;
        Integer value;
        DitoDataCenter ditoDataCenter = this.LIZIZ;
        if (ditoDataCenter != null && (c1915930zqeLJJJJI = ditoDataCenter.LJJJJI()) != null && (value = c1915930zqeLJJJJI.getValue()) != null && value.intValue() == 9) {
            return "open";
        }
        return "close";
    }

    @Override // X.InterfaceC207586164v
    public final void LIZIZ(List tabList) {
        Intrinsics.checkNotNullParameter(tabList, "tabList");
        if (!tabList.isEmpty() && tabList.size() > 0) {
            String strJoinToString$default = CollectionsKt___CollectionsKt.joinToString$default(tabList, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, AFLambdaS401S0000000_42.get$arr$(17), 30, null);
            String strLJ = ((C20646115js) tabList.get(0)).LJ();
            PoiBundle poiBundle = this.LIZ;
            String strLJIIJJI = LJIIJJI();
            StringBuilder sb = StringBuilderCache.get();
            sb.append(strJoinToString$default);
            sb.append(",更多");
            C207567164c.LIZJ(poiBundle, strLJIIJJI, "tab", null, StringBuilderCache.release(sb), LJIIL());
            if (this.LIZJ) {
                C207567164c.LIZJ(this.LIZ, LJIIJJI(), "volume_tab", strLJ, null, LJIIL());
            }
        }
    }

    @Override // X.InterfaceC207586164v
    public void LJII(C20646115js tagItem) {
        String str;
        List<PoiPhoto> listLIZLLL;
        PoiPhoto poiPhoto;
        Integer numValueOf;
        Intrinsics.checkNotNullParameter(tagItem, "tagItem");
        AnonymousClass1645 anonymousClass1645LIZIZ = tagItem.LIZIZ();
        if (anonymousClass1645LIZIZ != null && (listLIZLLL = anonymousClass1645LIZIZ.LIZLLL()) != null && (poiPhoto = listLIZLLL.get(0)) != null && (numValueOf = Integer.valueOf(poiPhoto.mediaType)) != null && numValueOf.intValue() == 1) {
            str = UGCMonitor.TYPE_VIDEO;
        } else {
            str = "pic";
        }
        C207567164c.LIZIZ(this.LIZ, "click", LJIIJJI(), str, tagItem.LJ(), null, LJIIL());
    }

    @Override // X.InterfaceC207586164v
    public final void LJIIIIZZ(C20646115js tagItem) {
        String str;
        List<PoiPhoto> listLIZLLL;
        PoiPhoto poiPhoto;
        Integer numValueOf;
        Integer numLIZIZ;
        Intrinsics.checkNotNullParameter(tagItem, "tagItem");
        AnonymousClass1645 anonymousClass1645LIZIZ = tagItem.LIZIZ();
        if (anonymousClass1645LIZIZ != null && (numLIZIZ = anonymousClass1645LIZIZ.LIZIZ()) != null && numLIZIZ.intValue() == 1) {
            return;
        }
        AnonymousClass1645 anonymousClass1645LIZIZ2 = tagItem.LIZIZ();
        if (anonymousClass1645LIZIZ2 != null && (listLIZLLL = anonymousClass1645LIZIZ2.LIZLLL()) != null && (poiPhoto = listLIZLLL.get(0)) != null && (numValueOf = Integer.valueOf(poiPhoto.mediaType)) != null && numValueOf.intValue() == 1) {
            str = UGCMonitor.TYPE_VIDEO;
        } else {
            str = "pic";
        }
        C207567164c.LIZJ(this.LIZ, LJIIJJI(), str, tagItem.LJ(), null, LJIIL());
    }

    @Override // X.InterfaceC207586164v
    public void LJFF(int i, List<C20646115js> tabList) {
        Intrinsics.checkNotNullParameter(tabList, "tabList");
        C207567164c.LIZIZ(this.LIZ, "click", LJIIJJI(), "tab", null, "更多", LJIIL());
    }

    @Override // X.InterfaceC207586164v
    public final void LIZJ(int i, List<C20646115js> tabList) {
        Intrinsics.checkNotNullParameter(tabList, "tabList");
        if (!tabList.isEmpty() && i >= 0 && i < tabList.size()) {
            C207567164c.LIZIZ(this.LIZ, "click", LJIIJJI(), "tab", null, tabList.get(i).LJ(), LJIIL());
        }
    }

    @Override // X.InterfaceC207586164v
    public final void LJ(int i, List<C20646115js> tabList) {
        Intrinsics.checkNotNullParameter(tabList, "tabList");
        if (tabList.isEmpty() || i < 0 || i >= tabList.size() || this.LIZLLL) {
            return;
        }
        this.LIZLLL = true;
        C207567164c.LIZIZ(this.LIZ, "slide_tab", LJIIJJI(), "tab", null, tabList.get(i).LJ(), LJIIL());
    }

    @Override // X.InterfaceC207586164v
    public final void LJI(int i, List<C20646115js> tabList) {
        String str;
        List<PoiPhoto> listLIZLLL;
        PoiPhoto poiPhoto;
        Integer numValueOf;
        Intrinsics.checkNotNullParameter(tabList, "tabList");
        if (tabList.isEmpty() || i < 0 || i >= tabList.size() || this.LIZLLL) {
            return;
        }
        this.LIZLLL = true;
        String strLJ = tabList.get(i).LJ();
        AnonymousClass1645 anonymousClass1645LIZIZ = tabList.get(i).LIZIZ();
        if (anonymousClass1645LIZIZ != null && (listLIZLLL = anonymousClass1645LIZIZ.LIZLLL()) != null && (poiPhoto = listLIZLLL.get(0)) != null && (numValueOf = Integer.valueOf(poiPhoto.mediaType)) != null && numValueOf.intValue() == 1) {
            str = UGCMonitor.TYPE_VIDEO;
        } else {
            str = "pic";
        }
        C207567164c.LIZIZ(this.LIZ, "slide", LJIIJJI(), str, strLJ, null, LJIIL());
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0063  */
    @Override // X.InterfaceC207586164v
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIIIZ(java.lang.String r6, X.C20646115js r7) {
        /*
            r5 = this;
            java.lang.String r0 = "pullType"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            java.lang.String r0 = "tagItem"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            X.1645 r0 = r7.LIZIZ()
            if (r0 == 0) goto L63
            java.util.List r1 = r0.LIZLLL()
            if (r1 == 0) goto L63
            r0 = 0
            java.lang.Object r0 = r1.get(r0)
            com.ss.android.ugc.aweme.poi.model.PoiPhoto r0 = (com.ss.android.ugc.aweme.poi.model.PoiPhoto) r0
            if (r0 == 0) goto L63
            int r0 = r0.mediaType
            java.lang.Integer r2 = java.lang.Integer.valueOf(r0)
            if (r2 == 0) goto L63
            int r1 = r2.intValue()
            r0 = 1
            if (r1 != r0) goto L5a
            java.lang.String r4 = "video"
        L30:
            com.ss.android.ugc.aweme.poi.model.PoiBundle r3 = r5.LIZ
            java.lang.String r2 = r5.LJIIL()
            X.0zfq r1 = new X.0zfq
            r1.<init>()
            java.lang.String r0 = "is_video"
            r1.LJ(r0, r2)
            java.lang.String r0 = "pull_down_type"
            r1.LJ(r0, r4)
            java.lang.String r0 = "pull_type"
            r1.LJ(r0, r6)
            X.C207567164c.LIZ(r1, r3)
            java.util.Map<java.lang.String, java.lang.String> r1 = r1.LIZ
            java.lang.String r0 = "newBuilder()\n           …}\n            }.builder()"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            java.lang.String r0 = "pull_down_enlarge_poi_pic"
            X.C1015280cPz.LIZJ(r0, r1)
            return
        L5a:
            int r0 = r2.intValue()
            if (r0 != 0) goto L63
            java.lang.String r4 = "pic"
            goto L30
        L63:
            java.lang.String r4 = ""
            goto L30
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C207566164b.LJIIIZ(java.lang.String, X.15js):void");
    }

    @Override // X.InterfaceC207586164v
    public final void LIZLLL(int i, List<C20646115js> tabList, boolean z, boolean z2) {
        String str;
        Intrinsics.checkNotNullParameter(tabList, "tabList");
        if (!tabList.isEmpty() && i >= 0 && i < tabList.size() && z2) {
            String strLJ = tabList.get(i).LJ();
            if (z) {
                str = "turn_off";
            } else {
                str = "turn_on";
            }
            C207567164c.LIZIZ(this.LIZ, str, LJIIJJI(), "volume_tab", strLJ, null, LJIIL());
        }
    }
}
