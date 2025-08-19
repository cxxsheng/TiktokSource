package X;

import android.graphics.RectF;
import com.bytedance.android.live.revlink.impl.pk.service.IPKLinkBizDataService;
import com.bytedance.android.live.revlink.link.core.service.AnchorUILayoutManager;
import com.bytedance.android.live.revlink.link.domain.service.RevLinkDomainAnchorService;
import com.bytedance.android.livesdk.revenue.service.livecore.IRegion;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.16zv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21000416zv implements C170F, InterfaceC20900416jn {
    public final InterfaceC20900716jq a;
    public final InterfaceC1487320ohL b;
    public final C0P7E c;
    public final RevLinkDomainAnchorService d;
    public final AnchorUILayoutManager e;
    public long f;
    public List<? extends IRegion> g;

    @Override // X.C170F
    public final void LIZJ(IRegion region) {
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

    @Override // X.C170F
    public final boolean LIZLLL(IRegion region) {
        Intrinsics.checkNotNullParameter(region, "region");
        return !Intrinsics.areEqual(region.getInteractId(), this.a.Gc1());
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x003f A[EDGE_INSN: B:15:0x003f->B:16:0x0045 BREAK  A[LOOP:0: B:11:0x0028->B:14:0x003c]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJII(java.util.List<? extends com.bytedance.android.livesdk.revenue.service.livecore.IRegion> r7) {
        /*
            r6 = this;
            long r3 = r6.f
            r1 = 0
            int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r0 == 0) goto L3f
            java.util.List<? extends com.bytedance.android.livesdk.revenue.service.livecore.IRegion> r5 = r6.g
            boolean r0 = r5.isEmpty()
            if (r0 != 0) goto L3f
            r4 = r7
            java.util.ArrayList r4 = (java.util.ArrayList) r4
            boolean r0 = r4.isEmpty()
            if (r0 != 0) goto L3f
            int r1 = r5.size()
            int r0 = r4.size()
            if (r1 != r0) goto L3f
            int r3 = r5.size()
            r2 = 0
        L28:
            if (r2 >= r3) goto L45
            java.lang.Object r1 = r5.get(r2)
            com.bytedance.android.livesdk.revenue.service.livecore.IRegion r1 = (com.bytedance.android.livesdk.revenue.service.livecore.IRegion) r1
            java.lang.Object r0 = r4.get(r2)
            com.bytedance.android.livesdk.revenue.service.livecore.IRegion r0 = (com.bytedance.android.livesdk.revenue.service.livecore.IRegion) r0
            boolean r0 = X.AnonymousClass1708.LIZ(r1, r0)
            if (r0 == 0) goto L3f
            int r2 = r2 + 1
            goto L28
        L3f:
            long r0 = java.lang.System.currentTimeMillis()
            r6.f = r0
        L45:
            r6.g = r7
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C21000416zv.LJII(java.util.List):void");
    }

    @Override // X.C170F
    public final void LJ(IRegion region, int i) {
        InterfaceC643480P5r interfaceC643480P5r;
        Intrinsics.checkNotNullParameter(region, "region");
        if (C20900316jm.LJJLL(this).LJ()) {
            C0P9U c0p9uLIZJ = C20900316jm.LJJLJLI(this).LIZJ(4, i + 2, 2);
            int iLJ = c0p9uLIZJ.LJ();
            int iLJFF = c0p9uLIZJ.LJFF();
            int iLJI = c0p9uLIZJ.LJI();
            if (InterfaceC643480P5r.class.isAssignableFrom(region.getClass()) && (interfaceC643480P5r = (InterfaceC643480P5r) region) != null) {
                interfaceC643480P5r.LJJLIIIJ(iLJ, iLJFF, iLJI);
            }
        }
    }

    @Override // X.C170F
    public final void LIZ(IRegion region, int i) {
        int i2;
        InterfaceC643480P5r interfaceC643480P5r;
        Intrinsics.checkNotNullParameter(region, "region");
        AbstractC20975316vs value = this.a.getUiLayout().getValue();
        if (value == null) {
            return;
        }
        if (value instanceof C20976616w5) {
            i2 = 4;
        } else {
            i2 = 1;
        }
        if (C20900316jm.LJJLL(this).LJ()) {
            C0P9U c0p9uLIZJ = C20900316jm.LJJLJLI(this).LIZJ(i2, i, 2);
            int iLJ = c0p9uLIZJ.LJ();
            int iLJFF = c0p9uLIZJ.LJFF();
            int iLJI = c0p9uLIZJ.LJI();
            if (InterfaceC643480P5r.class.isAssignableFrom(region.getClass()) && (interfaceC643480P5r = (InterfaceC643480P5r) region) != null) {
                interfaceC643480P5r.LJJLIIIJ(iLJ, iLJFF, iLJI);
            }
        }
    }

    @Override // X.C170F
    public final boolean LJI(InterfaceC643860P7d interfaceC643860P7d, InterfaceC20993016yj interfaceC20993016yj) {
        int i;
        InterfaceC20923716nY interfaceC20923716nYLJIIJ;
        AbstractC20975316vs value = this.a.getUiLayout().getValue();
        if (value == null) {
            return false;
        }
        if (value instanceof C20976616w5) {
            i = 4;
        } else {
            i = 1;
        }
        if (!C20900316jm.LJJLL(this).LJ() || interfaceC643860P7d == null || interfaceC20993016yj == null || (interfaceC20923716nYLJIIJ = C20900316jm.LJIIJ(this)) == null || !interfaceC20923716nYLJIIJ.LLJJJJLIIL()) {
            return false;
        }
        C0P9U c0p9uLIZIZ = C20900316jm.LJJLJLI(this).LIZIZ(i);
        int iLJ = c0p9uLIZIZ.LJ();
        int iLJFF = c0p9uLIZIZ.LJFF();
        int iLJI = c0p9uLIZIZ.LJI();
        interfaceC643860P7d.setX(iLJ);
        interfaceC643860P7d.setY(iLJFF);
        interfaceC643860P7d.LJJIIZ(iLJI);
        InterfaceC20993016yj interfaceC20993016yjLIZ = C20900316jm.LJJLJLI(this).LIZ(i);
        if (interfaceC20993016yjLIZ == null) {
            return false;
        }
        interfaceC20993016yj.LLLFFI(interfaceC20993016yjLIZ.LLIILZL());
        interfaceC20993016yj.LJJIJIIJI(interfaceC20993016yjLIZ.getRight());
        interfaceC20993016yj.LLLF(interfaceC20993016yjLIZ.LLJJI());
        return true;
    }

    public final void LJIIIIZZ(IRegion iRegion, JSONArray jSONArray, RectF rectF, float f) throws JSONException {
        int i;
        IRoom iRoomK9;
        if (!iRegion.LJJJJIZL()) {
            return;
        }
        RectF rectFLIZ = C857250XdI.LIZ(new RectF((float) iRegion.getX(), (float) iRegion.getY(), (float) (iRegion.getX() + iRegion.getWidth()), (float) (iRegion.getY() + iRegion.getHeight())), rectF);
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("type", iRegion.getMediaType().toSeiFormat());
        int i2 = 1;
        jSONObject.put("alpha", 1);
        jSONObject.put("w", Double.parseDouble(C1881170ywa.LIZ(rectFLIZ.width())));
        if (Intrinsics.areEqual(iRegion.getInteractId(), this.a.LLLIIII().LIZJ())) {
            jSONObject.put("h", Double.parseDouble(C1881170ywa.LIZ(f)));
        } else {
            jSONObject.put("h", Double.parseDouble(C1881170ywa.LIZ(rectFLIZ.height())));
        }
        jSONObject.put("x", Double.parseDouble(C1881170ywa.LIZ(rectFLIZ.left)));
        jSONObject.put("y", Double.parseDouble(C1881170ywa.LIZ(rectFLIZ.top)));
        jSONObject.put("account", 0);
        jSONObject.put("uid", 0);
        jSONObject.put("uid_str", iRegion.getInteractId());
        jSONObject.put("zorder", 0);
        jSONObject.put("stat", iRegion.getStatus().toSeiFormat());
        if (!iRegion.LJJJLZIJ()) {
            i = 0;
        } else {
            i = 2;
        }
        jSONObject.put("talk", i);
        jSONObject.put("mute_audio", iRegion.LLILZLL() ? 1 : 0);
        IPKLinkBizDataService iPKLinkBizDataServiceM = this.a.m();
        if (iPKLinkBizDataServiceM == null || (iRoomK9 = iPKLinkBizDataServiceM.K9()) == null || !iRoomK9.isLiveTypeAudio()) {
            i2 = 0;
        }
        jSONObject.put("is_audio", i2);
        jSONArray.put(jSONObject);
    }

    public C21000416zv(AnchorUILayoutManager uiLayoutManager, RevLinkDomainAnchorService domainService, C20974716vm context, C0P7E c0p7e, InterfaceC1487320ohL interfaceC1487320ohL) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(domainService, "domainService");
        Intrinsics.checkNotNullParameter(uiLayoutManager, "uiLayoutManager");
        this.a = context;
        this.b = interfaceC1487320ohL;
        this.c = c0p7e;
        this.d = domainService;
        this.e = uiLayoutManager;
        this.g = new ArrayList();
    }

    /* JADX WARN: Removed duplicated region for block: B:57:0x0203  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x022a A[Catch: all -> 0x02a9, TryCatch #0 {all -> 0x02a9, blocks: (B:32:0x0140, B:33:0x017d, B:35:0x0183, B:36:0x018f, B:38:0x01a4, B:40:0x01aa, B:41:0x01ae, B:45:0x01cb, B:47:0x01e0, B:49:0x01e6, B:54:0x01f1, B:59:0x0206, B:61:0x0210, B:63:0x021c, B:65:0x0222, B:66:0x0226, B:69:0x0243, B:71:0x0253, B:72:0x0299, B:67:0x022a, B:68:0x0239), top: B:77:0x0140 }] */
    @Override // X.C170F
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.String LJFF(java.util.List r17, java.util.Map r18, X.AnonymousClass1706 r19, X.AnonymousClass1707 r20, X.C170E r21) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 698
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C21000416zv.LJFF(java.util.List, java.util.Map, X.1706, X.1707, X.170E):java.lang.String");
    }
}
