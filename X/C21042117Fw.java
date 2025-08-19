package X;

import com.bytedance.android.livesdk.model.RevStreamSize;
import com.bytedance.android.livesdkapi.model.SeiAppData;
import com.bytedance.android.livesdkapi.model.StreamSize;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17Fw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21042117Fw implements C17CX {
    public final SeiAppData LIZ;

    @Override // X.C17CX
    public final int LIZIZ() {
        return this.LIZ.getGameMixStreamType();
    }

    @Override // X.C17CX
    public final int LIZJ() {
        return this.LIZ.getGameFullV2();
    }

    @Override // X.C17CX
    public final int getGameType() {
        return this.LIZ.getGameType();
    }

    @Override // X.C17CX
    public final long getTimestamp() {
        return this.LIZ.LJIIJ();
    }

    @Override // X.C17CX
    public final int getVersion() {
        return this.LIZ.LJIILIIL();
    }

    @Override // X.C17CX
    public final String getChannelId() {
        String strLIZJ = this.LIZ.LIZJ();
        Intrinsics.checkNotNullExpressionValue(strLIZJ, "getChannelId(...)");
        return strLIZJ;
    }

    @Override // X.C17CX
    public final RevStreamSize LIZ() {
        StreamSize streamSize = this.LIZ.getStreamSize();
        if (streamSize == null) {
            return null;
        }
        RevStreamSize revStreamSize = new RevStreamSize();
        revStreamSize.setW(streamSize.getW());
        revStreamSize.setH(streamSize.getH());
        revStreamSize.setX(streamSize.getX());
        revStreamSize.setY(streamSize.getY());
        revStreamSize.setGameRatio(streamSize.getGameRatio());
        return revStreamSize;
    }

    @Override // X.C17CX
    public final C21042217Fx getCanvas() {
        C17G0 c17g0LIZIZ = this.LIZ.LIZIZ();
        Intrinsics.checkNotNullExpressionValue(c17g0LIZIZ, "getCanvas(...)");
        C21042217Fx c21042217Fx = new C21042217Fx();
        c21042217Fx.LIZJ(c17g0LIZIZ.LIZ());
        c21042217Fx.LIZLLL(c17g0LIZIZ.LIZIZ());
        c21042217Fx.LJ(c17g0LIZIZ.LIZJ());
        return c21042217Fx;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x009c  */
    @Override // X.C17CX
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.util.List<com.bytedance.android.livesdk.model.RevSeiRegion> LIZLLL() {
        /*
            r6 = this;
            com.bytedance.android.livesdkapi.model.SeiAppData r0 = r6.LIZ
            java.util.List r1 = r0.LJFF()
            if (r1 == 0) goto L9c
            java.util.ArrayList r3 = new java.util.ArrayList
            r0 = 10
            int r0 = kotlin.collections.CollectionsKt.collectionSizeOrDefault(r1, r0)
            r3.<init>(r0)
            java.util.Iterator r5 = r1.iterator()
        L17:
            boolean r0 = r5.hasNext()
            if (r0 == 0) goto L96
            java.lang.Object r4 = r5.next()
            com.bytedance.android.livesdkapi.model.SeiRegion r4 = (com.bytedance.android.livesdkapi.model.SeiRegion) r4
            kotlin.jvm.internal.Intrinsics.checkNotNull(r4)
            java.lang.String r0 = "region"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
            com.bytedance.android.livesdk.model.RevSeiRegion r2 = new com.bytedance.android.livesdk.model.RevSeiRegion
            r2.<init>()
            int r0 = r4.getType()
            r2.setType(r0)
            java.lang.String r0 = r4.getAccount()
            r0.toString()
            r2.setAccount(r0)
            int r0 = r4.getAlpha()
            r2.setAlpha(r0)
            double r0 = r4.getWidth()
            r2.setWidth(r0)
            double r0 = r4.getHeight()
            r2.setHeight(r0)
            double r0 = r4.getX()
            r2.setX(r0)
            double r0 = r4.getY()
            r2.setY(r0)
            int r0 = r4.getzOrder()
            r2.setZOrder(r0)
            int r0 = r4.getStatus()
            r2.setStatus(r0)
            long r0 = r4.getUid()
            r2.setUid(r0)
            java.lang.String r0 = r4.uidStr
            r2.setUidStr(r0)
            int r0 = r4.talk
            r2.setTalk(r0)
            int r0 = r4.muteAudio
            r2.setMuteAudio(r0)
            int r0 = r4.position
            r2.setPosition(r0)
            boolean r0 = r4.isLocal
            r2.setLocal(r0)
            r3.add(r2)
            goto L17
        L96:
            java.util.List r3 = kotlin.collections.CollectionsKt.toMutableList(r3)
            if (r3 != 0) goto Lb8
        L9c:
            java.util.ArrayList r3 = new java.util.ArrayList
            r3.<init>()
            X.16q4 r2 = X.C20901916k2.LJJIIJZLJL()
            if (r2 == 0) goto Lb8
            boolean r0 = r2.e
            if (r0 != 0) goto Lb8
            r0 = 1
            r2.e = r0
            java.util.LinkedHashMap r1 = new java.util.LinkedHashMap
            r1.<init>()
            java.lang.String r0 = "live_rev_miss_sei_grid"
            r2.LJJJJIZL(r0, r1)
        Lb8:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C21042117Fw.LIZLLL():java.util.List");
    }

    public C21042117Fw(SeiAppData seiAppData) {
        Intrinsics.checkNotNullParameter(seiAppData, "seiAppData");
        this.LIZ = seiAppData;
    }
}
