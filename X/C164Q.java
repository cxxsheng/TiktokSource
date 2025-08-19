package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aweme.dito.core.viewmodel.DitoDataCenter;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.poi.model.PoiBundle;
import com.ss.android.ugc.aweme.poi.model.PoiPhoto;
import com.xiaomi.mipush.sdk.Constants;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS387S0000000_29;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.164Q, reason: invalid class name */
/* loaded from: classes38.dex */
public class C164Q implements C164J {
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
        C1915920zqd<Integer> c1915920zqdLJJJJ;
        Integer value;
        DitoDataCenter ditoDataCenter = this.LIZIZ;
        if (ditoDataCenter != null && (c1915920zqdLJJJJ = ditoDataCenter.LJJJJ()) != null && (value = c1915920zqdLJJJJ.getValue()) != null && value.intValue() == 9) {
            return "open";
        }
        return "close";
    }

    @Override // X.C164J
    public final void LIZIZ(List tabList) {
        Intrinsics.checkNotNullParameter(tabList, "tabList");
        if (!tabList.isEmpty() && tabList.size() > 0) {
            String strJoinToString$default = CollectionsKt___CollectionsKt.joinToString$default(tabList, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, AFLambdaS387S0000000_29.get$arr$(154), 30, null);
            String strLJ = ((C20646215jt) tabList.get(0)).LJ();
            PoiBundle poiBundle = this.LIZ;
            String strLJIIJJI = LJIIJJI();
            StringBuilder sb = StringBuilderCache.get();
            sb.append(strJoinToString$default);
            sb.append(",更多");
            C164S.LIZJ(poiBundle, strLJIIJJI, "tab", null, StringBuilderCache.release(sb), LJIIL());
            if (this.LIZJ) {
                C164S.LIZJ(this.LIZ, LJIIJJI(), "volume_tab", strLJ, null, LJIIL());
            }
        }
    }

    @Override // X.C164J
    public final void LJIIIIZZ(C20646215jt tagItem) {
        String str;
        List<PoiPhoto> listLIZLLL;
        PoiPhoto poiPhoto;
        Integer numValueOf;
        Integer numLIZIZ;
        Intrinsics.checkNotNullParameter(tagItem, "tagItem");
        AnonymousClass1644 anonymousClass1644LIZIZ = tagItem.LIZIZ();
        if (anonymousClass1644LIZIZ != null && (numLIZIZ = anonymousClass1644LIZIZ.LIZIZ()) != null && numLIZIZ.intValue() == 1) {
            return;
        }
        AnonymousClass1644 anonymousClass1644LIZIZ2 = tagItem.LIZIZ();
        if (anonymousClass1644LIZIZ2 != null && (listLIZLLL = anonymousClass1644LIZIZ2.LIZLLL()) != null && (poiPhoto = listLIZLLL.get(0)) != null && (numValueOf = Integer.valueOf(poiPhoto.mediaType)) != null && numValueOf.intValue() == 1) {
            str = UGCMonitor.TYPE_VIDEO;
        } else {
            str = "pic";
        }
        C164S.LIZJ(this.LIZ, LJIIJJI(), str, tagItem.LJ(), null, LJIIL());
    }

    @Override // X.C164J
    public final void LIZJ(int i, List<C20646215jt> tabList) {
        Intrinsics.checkNotNullParameter(tabList, "tabList");
        if (!tabList.isEmpty() && i >= 0 && i < tabList.size()) {
            C164S.LIZIZ(this.LIZ, "click", LJIIJJI(), "tab", null, tabList.get(i).LJ(), LJIIL());
        }
    }

    @Override // X.C164J
    public final void LJ(int i, List<C20646215jt> tabList) {
        Intrinsics.checkNotNullParameter(tabList, "tabList");
        if (tabList.isEmpty() || i < 0 || i >= tabList.size() || this.LIZLLL) {
            return;
        }
        this.LIZLLL = true;
        C164S.LIZIZ(this.LIZ, "slide_tab", LJIIJJI(), "tab", null, tabList.get(i).LJ(), LJIIL());
    }

    @Override // X.C164J
    public final void LJI(int i, List<C20646215jt> tabList) {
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
        AnonymousClass1644 anonymousClass1644LIZIZ = tabList.get(i).LIZIZ();
        if (anonymousClass1644LIZIZ != null && (listLIZLLL = anonymousClass1644LIZIZ.LIZLLL()) != null && (poiPhoto = listLIZLLL.get(0)) != null && (numValueOf = Integer.valueOf(poiPhoto.mediaType)) != null && numValueOf.intValue() == 1) {
            str = UGCMonitor.TYPE_VIDEO;
        } else {
            str = "pic";
        }
        C164S.LIZIZ(this.LIZ, "slide", LJIIJJI(), str, strLJ, null, LJIIL());
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0067  */
    @Override // X.C164J
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIIIZ(java.lang.String r6, X.C20646215jt r7) {
        /*
            r5 = this;
            java.lang.String r0 = "pullType"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            java.lang.String r0 = "tagItem"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            X.1644 r0 = r7.LIZIZ()
            if (r0 == 0) goto L67
            java.util.List r1 = r0.LIZLLL()
            if (r1 == 0) goto L67
            r0 = 0
            java.lang.Object r0 = r1.get(r0)
            com.ss.android.ugc.aweme.poi.model.PoiPhoto r0 = (com.ss.android.ugc.aweme.poi.model.PoiPhoto) r0
            if (r0 == 0) goto L67
            int r0 = r0.mediaType
            java.lang.Integer r2 = java.lang.Integer.valueOf(r0)
            if (r2 == 0) goto L67
            int r1 = r2.intValue()
            r0 = 1
            if (r1 != r0) goto L5e
            java.lang.String r4 = "video"
        L30:
            com.ss.android.ugc.aweme.poi.model.PoiBundle r3 = r5.LIZ
            java.lang.String r2 = r5.LJIIL()
            com.ss.android.ugc.aweme.app.event.EventMapBuilder r1 = com.ss.android.ugc.aweme.app.event.EventMapBuilder.newBuilder()
            java.lang.String r0 = "is_video"
            r1.appendParam(r0, r2)
            java.lang.String r0 = "pull_down_type"
            r1.appendParam(r0, r4)
            java.lang.String r0 = "pull_type"
            r1.appendParam(r0, r6)
            kotlin.jvm.internal.Intrinsics.checkNotNull(r1)
            X.C164S.LIZ(r3, r1)
            java.util.Map r1 = r1.builder()
            java.lang.String r0 = "builder(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            java.lang.String r0 = "pull_down_enlarge_poi_pic"
            X.C1002310c54.LIZJ(r0, r1)
            return
        L5e:
            int r0 = r2.intValue()
            if (r0 != 0) goto L67
            java.lang.String r4 = "pic"
            goto L30
        L67:
            java.lang.String r4 = ""
            goto L30
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C164Q.LJIIIZ(java.lang.String, X.15jt):void");
    }

    @Override // X.C164J
    public final void LIZLLL(int i, List<C20646215jt> tabList, boolean z, boolean z2) {
        String str;
        Intrinsics.checkNotNullParameter(tabList, "tabList");
        if (!tabList.isEmpty() && i >= 0 && i < tabList.size() && z2) {
            String strLJ = tabList.get(i).LJ();
            if (z) {
                str = "turn_off";
            } else {
                str = "turn_on";
            }
            C164S.LIZIZ(this.LIZ, str, LJIIJJI(), "volume_tab", strLJ, null, LJIIL());
        }
    }
}
