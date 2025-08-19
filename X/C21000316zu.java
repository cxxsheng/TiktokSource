package X;

import android.graphics.RectF;
import com.bytedance.android.live.revlink.link.core.service.AnchorUILayoutManager;
import com.bytedance.android.live.revlink.link.domain.service.RevLinkDomainAnchorService;
import com.bytedance.android.livesdk.revenue.service.livecore.IRegion;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.16zu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21000316zu implements C170F, InterfaceC20900416jn {
    public final InterfaceC20900716jq a;
    public final AnchorUILayoutManager b;
    public final RevLinkDomainAnchorService c;
    public final InterfaceC1487320ohL d;
    public final C0P7E e;
    public long f;
    public List<C170B> g;

    @Override // X.C170F
    public final void LIZJ(IRegion region) {
        Intrinsics.checkNotNullParameter(region, "region");
    }

    @Override // X.C170F
    public final boolean LIZLLL(IRegion region) {
        Intrinsics.checkNotNullParameter(region, "region");
        return true;
    }

    @Override // X.C170F
    public final void LJ(IRegion region, int i) {
        Intrinsics.checkNotNullParameter(region, "region");
    }

    @Override // X.InterfaceC20900416jn, X.InterfaceC20889516i2, X.InterfaceC20885716hQ
    public final InterfaceC20900716jq getContext() {
        return this.a;
    }

    @Override // X.InterfaceC20873516fS
    public final InterfaceC20901816k1 getLinkInstanceService() {
        return this.a;
    }

    @Override // X.InterfaceC20889516i2, X.InterfaceC20885716hQ
    public final InterfaceC20901616jz getContext() {
        return this.a;
    }

    public final void LJII(JSONObject jSONObject) throws JSONException {
        double dLIZLLL;
        int iIntValue;
        int iIntValue2;
        AbstractC20975316vs abstractC20975316vs = this.b.i;
        if ((abstractC20975316vs instanceof C20976116w0) && ((C20976116w0) abstractC20975316vs).LJ) {
            JSONObject jSONObject2 = JSONObjectProtectorUtils.getJSONObject(jSONObject, "anchor_interact_info");
            jSONObject2.put("layout_type", 2);
            jSONObject2.put("is_horizontal", 1);
            jSONObject.put("anchor_interact_info", jSONObject2);
            JSONObject jSONObject3 = new JSONObject();
            JSONObject jSONObject4 = new JSONObject();
            Pair<Integer, Integer> pairLIZLLL = C20986716xi.LIZLLL();
            if (pairLIZLLL == null) {
                pairLIZLLL = new Pair<>(0, 0);
            }
            int iIntValue3 = pairLIZLLL.getFirst().intValue();
            int iIntValue4 = pairLIZLLL.getSecond().intValue();
            if (C20986716xi.LIZLLL() == null) {
                dLIZLLL = C21000516zw.LIZ.LIZLLL();
            } else {
                Pair<Integer, Integer> pairLIZLLL2 = C20986716xi.LIZLLL();
                if (pairLIZLLL2 == null) {
                    pairLIZLLL2 = new Pair<>(0, 0);
                }
                double dIntValue = pairLIZLLL2.getSecond().intValue() / pairLIZLLL2.getFirst().intValue();
                dLIZLLL = dIntValue / (1.7777777777777777d + dIntValue);
                C21000516zw c21000516zw = C21000516zw.LIZ;
                c21000516zw.getClass();
                if (!((Boolean) C21000516zw.LJIILL.getValue(c21000516zw, C21000516zw.LIZIZ[13])).booleanValue() || dLIZLLL > 1.0d) {
                    dLIZLLL = c21000516zw.LIZLLL();
                }
            }
            double dDoubleValue = ((13 * dLIZLLL) * pairLIZLLL.getFirst().doubleValue()) / (pairLIZLLL.getSecond().intValue() * 9);
            double d = 1;
            double d2 = d - dLIZLLL;
            double dDoubleValue2 = ((pairLIZLLL.getFirst().doubleValue() * d2) * iIntValue4) / (iIntValue3 * pairLIZLLL.getSecond().intValue());
            try {
                jSONObject3.put("x", 0);
                double d3 = 2;
                jSONObject3.put("y", (d - dDoubleValue2) / d3);
                jSONObject3.put("w", d2);
                jSONObject3.put("h", dDoubleValue2);
                jSONObject4.put("x", d2);
                jSONObject4.put("y", (d - dDoubleValue) / d3);
                jSONObject4.put("w", dLIZLLL);
                jSONObject4.put("h", dDoubleValue);
                jSONObject.put("game_clip", jSONObject3);
                jSONObject.put("camera_clip", jSONObject4);
                JSONObject jSONObject5 = JSONObjectProtectorUtils.getJSONObject(jSONObject, "canvas");
                Pair<Integer, Integer> pairLIZLLL3 = C20986716xi.LIZLLL();
                if (pairLIZLLL3 != null) {
                    iIntValue = pairLIZLLL3.getSecond().intValue();
                } else {
                    iIntValue = 0;
                }
                jSONObject5.put("height", iIntValue);
                Pair<Integer, Integer> pairLIZLLL4 = C20986716xi.LIZLLL();
                if (pairLIZLLL4 != null) {
                    iIntValue2 = pairLIZLLL4.getFirst().intValue();
                } else {
                    iIntValue2 = 0;
                }
                jSONObject5.put("width", iIntValue2);
                jSONObject.put("canvas", jSONObject5);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.l.rev.lin.dom.str12.mul48", "useiifoscrrec", "java/lang/Exception", ProfileManager.VERSION);
                C21223317um.LIZJ(4, "MultiAnchorStreamMixer", e.toString(), null);
            }
        }
    }

    @Override // X.C170F
    public final void LIZ(IRegion region, int i) {
        Intrinsics.checkNotNullParameter(region, "region");
        if (this.a.getUiLayout().getValue() == null) {
            return;
        }
        C20900316jm.LJJLL(this).LJ();
    }

    @Override // X.C170F
    public final boolean LJI(InterfaceC643860P7d interfaceC643860P7d, InterfaceC20993016yj interfaceC20993016yj) {
        int i;
        InterfaceC20923716nY interfaceC20923716nYLJIIJ;
        AbstractC20975316vs value = this.a.getUiLayout().getValue();
        if (value == null) {
            return false;
        }
        if (value instanceof C20975916vy) {
            i = 3;
        } else {
            i = 2;
        }
        if (!C20900316jm.LJJLL(this).LJ() || ((interfaceC20923716nYLJIIJ = C20900316jm.LJIIJ(this)) != null && !interfaceC20923716nYLJIIJ.LLJJJJLIIL())) {
            return false;
        }
        C0P9U c0p9uLIZIZ = C20900316jm.LJJLJLI(this).LIZIZ(i);
        int iLJ = c0p9uLIZIZ.LJ();
        int iLJFF = c0p9uLIZIZ.LJFF();
        int iLJI = c0p9uLIZIZ.LJI();
        if (interfaceC643860P7d != null) {
            interfaceC643860P7d.setX(iLJ);
            interfaceC643860P7d.setY(iLJFF);
            interfaceC643860P7d.LJJIIZ(iLJI);
        }
        InterfaceC20993016yj interfaceC20993016yjLIZ = C20900316jm.LJJLJLI(this).LIZ(i);
        if (interfaceC20993016yjLIZ == null) {
            return false;
        }
        if (interfaceC20993016yj != null) {
            interfaceC20993016yj.LLLFFI(interfaceC20993016yjLIZ.LLIILZL());
            interfaceC20993016yj.LJJIJIIJI(interfaceC20993016yjLIZ.getRight());
            interfaceC20993016yj.LLLF(interfaceC20993016yjLIZ.LLJJI());
        }
        return true;
    }

    public C21000316zu(AnchorUILayoutManager uiLayoutManager, RevLinkDomainAnchorService domainService, C20974716vm context, C0P7E c0p7e, InterfaceC1487320ohL interfaceC1487320ohL) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(uiLayoutManager, "uiLayoutManager");
        Intrinsics.checkNotNullParameter(domainService, "domainService");
        this.a = context;
        this.b = uiLayoutManager;
        this.c = domainService;
        this.d = interfaceC1487320ohL;
        this.e = c0p7e;
        this.g = CollectionsKt__CollectionsKt.emptyList();
    }

    public final void LJIIIIZZ(Map map, C170B c170b, AnonymousClass1706 anonymousClass1706, AnonymousClass1707 anonymousClass1707, JSONArray jSONArray) throws JSONException {
        C170M c170m = (C170M) ((LinkedHashMap) map).get(c170b.LIZ);
        if (c170m != null) {
            RectF rectFLIZIZ = C20976516w4.LIZIZ(c170m);
            if (!(this.b.i instanceof C20976116w0)) {
                float f = rectFLIZIZ.left;
                float f2 = anonymousClass1706.LJI;
                float f3 = rectFLIZIZ.top;
                float f4 = anonymousClass1706.LJFF;
                rectFLIZIZ = anonymousClass1707.LIZ(new RectF(f - f2, (f3 - f4) / 0.5625f, rectFLIZIZ.right - f2, (rectFLIZIZ.bottom - f4) / 0.5625f));
            }
            IRegion iRegion = c170b.LIZJ;
            if (iRegion != null) {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("type", iRegion.getMediaType().toSeiFormat());
                jSONObject.put("alpha", 1);
                jSONObject.put("w", Double.parseDouble(C1881170ywa.LIZ(rectFLIZIZ.width())));
                jSONObject.put("h", Double.parseDouble(C1881170ywa.LIZ(rectFLIZIZ.height())));
                jSONObject.put("x", Double.parseDouble(C1881170ywa.LIZ(rectFLIZIZ.left)));
                jSONObject.put("y", Double.parseDouble(C1881170ywa.LIZ(rectFLIZIZ.top)));
                StringBuilder sb = StringBuilderCache.get();
                sb.append("linkerID: ");
                sb.append(iRegion.getInteractId());
                sb.append(" hashCode: ");
                sb.append(iRegion.hashCode());
                sb.append(" region: {x: ");
                sb.append(iRegion.getX());
                sb.append(", y: ");
                sb.append(iRegion.getY());
                sb.append(", w: ");
                sb.append(iRegion.getWidth());
                sb.append(", h: ");
                sb.append(iRegion.getHeight());
                sb.append("}, sei: {x: ");
                sb.append(rectFLIZIZ.left);
                sb.append(", y: ");
                sb.append(rectFLIZIZ.top);
                sb.append(", w: ");
                sb.append(rectFLIZIZ.width());
                sb.append(", h: ");
                sb.append(rectFLIZIZ.height());
                sb.append('}');
                C21223317um.LIZJ(4, "xuzr_region_check", StringBuilderCache.release(sb), null);
                C20951916s6 c20951916s6 = C20951916s6.LIZ;
                c20951916s6.getClass();
                int i = 0;
                if (!((Boolean) C20951916s6.LJIL.getValue(c20951916s6, C20951916s6.LIZIZ[20])).booleanValue()) {
                    jSONObject.put("account", 0);
                    jSONObject.put("uid", 0);
                }
                jSONObject.put("uid_str", iRegion.getInteractId());
                jSONObject.put("zorder", 0);
                jSONObject.put("stat", iRegion.getStatus().toSeiFormat());
                if (iRegion.LJJJLZIJ()) {
                    i = 2;
                }
                jSONObject.put("talk", i);
                jSONObject.put("mute_audio", iRegion.LLILZLL() ? 1 : 0);
                jSONArray.put(jSONObject);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:49:0x0178 A[Catch: JSONException -> 0x02bd, TryCatch #0 {JSONException -> 0x02bd, blocks: (B:36:0x0122, B:39:0x0147, B:41:0x0153, B:43:0x015a, B:45:0x0170, B:49:0x0178, B:51:0x0187, B:52:0x01a1, B:54:0x01a7, B:55:0x01bb, B:57:0x01d2, B:59:0x01d8, B:61:0x01de, B:65:0x01e8, B:67:0x0207, B:72:0x0212, B:77:0x022d, B:79:0x0249, B:81:0x025d, B:82:0x0261, B:89:0x0285, B:90:0x0289, B:92:0x028d, B:94:0x0293, B:95:0x0297, B:97:0x02a0, B:98:0x02a4, B:99:0x02a7, B:84:0x0267, B:85:0x0276, B:50:0x017e), top: B:109:0x0122 }] */
    /* JADX WARN: Removed duplicated region for block: B:50:0x017e A[Catch: JSONException -> 0x02bd, TryCatch #0 {JSONException -> 0x02bd, blocks: (B:36:0x0122, B:39:0x0147, B:41:0x0153, B:43:0x015a, B:45:0x0170, B:49:0x0178, B:51:0x0187, B:52:0x01a1, B:54:0x01a7, B:55:0x01bb, B:57:0x01d2, B:59:0x01d8, B:61:0x01de, B:65:0x01e8, B:67:0x0207, B:72:0x0212, B:77:0x022d, B:79:0x0249, B:81:0x025d, B:82:0x0261, B:89:0x0285, B:90:0x0289, B:92:0x028d, B:94:0x0293, B:95:0x0297, B:97:0x02a0, B:98:0x02a4, B:99:0x02a7, B:84:0x0267, B:85:0x0276, B:50:0x017e), top: B:109:0x0122 }] */
    /* JADX WARN: Removed duplicated region for block: B:54:0x01a7 A[Catch: JSONException -> 0x02bd, LOOP:5: B:52:0x01a1->B:54:0x01a7, LOOP_END, TryCatch #0 {JSONException -> 0x02bd, blocks: (B:36:0x0122, B:39:0x0147, B:41:0x0153, B:43:0x015a, B:45:0x0170, B:49:0x0178, B:51:0x0187, B:52:0x01a1, B:54:0x01a7, B:55:0x01bb, B:57:0x01d2, B:59:0x01d8, B:61:0x01de, B:65:0x01e8, B:67:0x0207, B:72:0x0212, B:77:0x022d, B:79:0x0249, B:81:0x025d, B:82:0x0261, B:89:0x0285, B:90:0x0289, B:92:0x028d, B:94:0x0293, B:95:0x0297, B:97:0x02a0, B:98:0x02a4, B:99:0x02a7, B:84:0x0267, B:85:0x0276, B:50:0x017e), top: B:109:0x0122 }] */
    /* JADX WARN: Removed duplicated region for block: B:62:0x01e1  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x01e8 A[Catch: JSONException -> 0x02bd, TRY_ENTER, TryCatch #0 {JSONException -> 0x02bd, blocks: (B:36:0x0122, B:39:0x0147, B:41:0x0153, B:43:0x015a, B:45:0x0170, B:49:0x0178, B:51:0x0187, B:52:0x01a1, B:54:0x01a7, B:55:0x01bb, B:57:0x01d2, B:59:0x01d8, B:61:0x01de, B:65:0x01e8, B:67:0x0207, B:72:0x0212, B:77:0x022d, B:79:0x0249, B:81:0x025d, B:82:0x0261, B:89:0x0285, B:90:0x0289, B:92:0x028d, B:94:0x0293, B:95:0x0297, B:97:0x02a0, B:98:0x02a4, B:99:0x02a7, B:84:0x0267, B:85:0x0276, B:50:0x017e), top: B:109:0x0122 }] */
    /* JADX WARN: Removed duplicated region for block: B:75:0x022a  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0267 A[Catch: JSONException -> 0x02bd, TryCatch #0 {JSONException -> 0x02bd, blocks: (B:36:0x0122, B:39:0x0147, B:41:0x0153, B:43:0x015a, B:45:0x0170, B:49:0x0178, B:51:0x0187, B:52:0x01a1, B:54:0x01a7, B:55:0x01bb, B:57:0x01d2, B:59:0x01d8, B:61:0x01de, B:65:0x01e8, B:67:0x0207, B:72:0x0212, B:77:0x022d, B:79:0x0249, B:81:0x025d, B:82:0x0261, B:89:0x0285, B:90:0x0289, B:92:0x028d, B:94:0x0293, B:95:0x0297, B:97:0x02a0, B:98:0x02a4, B:99:0x02a7, B:84:0x0267, B:85:0x0276, B:50:0x017e), top: B:109:0x0122 }] */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0276 A[Catch: JSONException -> 0x02bd, TryCatch #0 {JSONException -> 0x02bd, blocks: (B:36:0x0122, B:39:0x0147, B:41:0x0153, B:43:0x015a, B:45:0x0170, B:49:0x0178, B:51:0x0187, B:52:0x01a1, B:54:0x01a7, B:55:0x01bb, B:57:0x01d2, B:59:0x01d8, B:61:0x01de, B:65:0x01e8, B:67:0x0207, B:72:0x0212, B:77:0x022d, B:79:0x0249, B:81:0x025d, B:82:0x0261, B:89:0x0285, B:90:0x0289, B:92:0x028d, B:94:0x0293, B:95:0x0297, B:97:0x02a0, B:98:0x02a4, B:99:0x02a7, B:84:0x0267, B:85:0x0276, B:50:0x017e), top: B:109:0x0122 }] */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0282  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0283  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x028d A[Catch: JSONException -> 0x02bd, TryCatch #0 {JSONException -> 0x02bd, blocks: (B:36:0x0122, B:39:0x0147, B:41:0x0153, B:43:0x015a, B:45:0x0170, B:49:0x0178, B:51:0x0187, B:52:0x01a1, B:54:0x01a7, B:55:0x01bb, B:57:0x01d2, B:59:0x01d8, B:61:0x01de, B:65:0x01e8, B:67:0x0207, B:72:0x0212, B:77:0x022d, B:79:0x0249, B:81:0x025d, B:82:0x0261, B:89:0x0285, B:90:0x0289, B:92:0x028d, B:94:0x0293, B:95:0x0297, B:97:0x02a0, B:98:0x02a4, B:99:0x02a7, B:84:0x0267, B:85:0x0276, B:50:0x017e), top: B:109:0x0122 }] */
    @Override // X.C170F
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.String LJFF(java.util.List r16, java.util.Map r17, X.AnonymousClass1706 r18, X.AnonymousClass1707 r19, X.C170E r20) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 791
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C21000316zu.LJFF(java.util.List, java.util.Map, X.1706, X.1707, X.170E):java.lang.String");
    }
}
