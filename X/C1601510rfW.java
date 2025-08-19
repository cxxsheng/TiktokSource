package X;

import android.view.animation.LinearInterpolator;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0rfW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1601510rfW extends AbstractC1600840reR<C1600910reY> {
    public C1600980ref LIZ;
    public final C1601520rfX LIZIZ;
    public final List<C1600910reY> LIZJ;
    public final List<C1600910reY> LIZLLL;
    public int LJ;
    public int LJFF;
    public final LinearInterpolator LJI;
    public final int LJII;
    public float LJIIIIZZ;
    public float LJIIIZ;
    public float LJIIJ;
    public float LJIIJJI;
    public final int LJIIL;
    public final double LJIILIIL;
    public final float LJIILJJIL;

    @Override // X.InterfaceC1601970rgG
    public final boolean LJFF() {
        return false;
    }

    @Override // X.AbstractC1600840reR
    public final void LIZ() {
        ((ArrayList) this.LIZJ).clear();
        ((ArrayList) this.LIZLLL).clear();
    }

    @Override // X.AbstractC1600840reR
    public final void LIZJ(int i) {
        this.LJ = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1601510rfW(C1600980ref initialConfig) {
        super(initialConfig);
        C1601330rfE linePriorityStrategy = C1601330rfE.LIZ;
        Intrinsics.checkNotNullParameter(initialConfig, "initialConfig");
        Intrinsics.checkNotNullParameter(linePriorityStrategy, "linePriorityStrategy");
        this.LIZ = initialConfig;
        this.LIZIZ = new C1601520rfX(initialConfig);
        this.LIZJ = new ArrayList();
        this.LIZLLL = new ArrayList();
        this.LJ = 5;
        this.LJI = new LinearInterpolator();
        this.LJII = UtilityKotlinExtentionsKt.LJIIJ(36);
        this.LJIIL = UtilityKotlinExtentionsKt.LJIIJ(2);
        this.LJIILIIL = Math.toRadians(30.0d);
        this.LJIILJJIL = 0.8f;
    }

    @Override // X.AbstractC1600840reR
    public final void LIZIZ(C1600980ref newConfig) {
        Intrinsics.checkNotNullParameter(newConfig, "newConfig");
        this.LIZ = newConfig;
        this.LJFF = 0;
        this.LIZIZ.getClass();
        C1600980ref c1600980ref = this.LIZ;
        this.LJIIJ = c1600980ref.LIZ;
        float f = c1600980ref.LIZIZ;
        this.LJIIJJI = f;
        float f2 = this.LJII + (f / 2.0f) + this.LJIIL;
        this.LJIIIZ = f2;
        this.LJIIIIZZ = (float) (f2 / Math.tan(this.LJIILIIL));
        ArrayList<AbstractC1601710rfq> arrayList = this.LIZIZ.LIZIZ;
        float f3 = this.LJIIJJI * 0.5f;
        float f4 = this.LJIIJ * 0.5f;
        new C960650azs(f4, f3);
        Iterator<AbstractC1601710rfq> it = arrayList.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (it.hasNext()) {
            AbstractC1601710rfq next = it.next();
            Intrinsics.checkNotNullExpressionValue(next, "next(...)");
            next.getClass();
        }
        if (arrayList.size() == 12) {
            AbstractC1601710rfq abstractC1601710rfq = arrayList.get(0);
            Intrinsics.checkNotNull(abstractC1601710rfq, "null cannot be cast to non-null type com.bytedance.android.livesdk.interactivity.zdanmaku.layout.danmakuline.LiveRadiusDanmakuLine");
            C1601530rfY c1601530rfY = (C1601530rfY) abstractC1601710rfq;
            C960650azs c960650azs = new C960650azs(f4, f3 - this.LJIIIZ);
            c1601530rfY.getClass();
            c1601530rfY.LIZIZ = c960650azs;
            c1601530rfY.LIZJ = this.LJIIIZ;
            c1601530rfY.LIZLLL = f3;
            AbstractC1601710rfq abstractC1601710rfq2 = arrayList.get(1);
            Intrinsics.checkNotNull(abstractC1601710rfq2, "null cannot be cast to non-null type com.bytedance.android.livesdk.interactivity.zdanmaku.layout.danmakuline.LiveRadiusDanmakuLine");
            C1601530rfY c1601530rfY2 = (C1601530rfY) abstractC1601710rfq2;
            C960650azs c960650azs2 = new C960650azs((this.LJIIIZ * ((float) Math.tan(this.LJIILIIL))) + f4, f3 - this.LJIIIZ);
            c1601530rfY2.getClass();
            c1601530rfY2.LIZIZ = c960650azs2;
            c1601530rfY2.LIZJ = this.LJIIIZ / ((float) Math.cos(this.LJIILIIL));
            c1601530rfY2.LIZLLL = f3 / ((float) Math.cos(this.LJIILIIL));
            AbstractC1601710rfq abstractC1601710rfq3 = arrayList.get(2);
            Intrinsics.checkNotNull(abstractC1601710rfq3, "null cannot be cast to non-null type com.bytedance.android.livesdk.interactivity.zdanmaku.layout.danmakuline.LiveRadiusDanmakuLine");
            C1601530rfY c1601530rfY3 = (C1601530rfY) abstractC1601710rfq3;
            C960650azs c960650azs3 = new C960650azs(this.LJIIIIZZ + f4, f3 - this.LJIIIZ);
            c1601530rfY3.getClass();
            c1601530rfY3.LIZIZ = c960650azs3;
            c1601530rfY3.LIZJ = this.LJIIIIZZ / ((float) Math.cos(this.LJIILIIL));
            c1601530rfY3.LIZLLL = f4 / ((float) Math.cos(this.LJIILIIL));
            AbstractC1601710rfq abstractC1601710rfq4 = arrayList.get(3);
            Intrinsics.checkNotNull(abstractC1601710rfq4, "null cannot be cast to non-null type com.bytedance.android.livesdk.interactivity.zdanmaku.layout.danmakuline.LiveRadiusDanmakuLine");
            C1601530rfY c1601530rfY4 = (C1601530rfY) abstractC1601710rfq4;
            C960650azs c960650azs4 = new C960650azs(this.LJIIIIZZ + f4, f3);
            c1601530rfY4.getClass();
            c1601530rfY4.LIZIZ = c960650azs4;
            c1601530rfY4.LIZJ = this.LJIIIIZZ;
            c1601530rfY4.LIZLLL = f4;
            AbstractC1601710rfq abstractC1601710rfq5 = arrayList.get(4);
            Intrinsics.checkNotNull(abstractC1601710rfq5, "null cannot be cast to non-null type com.bytedance.android.livesdk.interactivity.zdanmaku.layout.danmakuline.LiveRadiusDanmakuLine");
            C1601530rfY c1601530rfY5 = (C1601530rfY) abstractC1601710rfq5;
            C960650azs c960650azs5 = new C960650azs(this.LJIIIIZZ + f4, this.LJIIIZ + f3);
            c1601530rfY5.getClass();
            c1601530rfY5.LIZIZ = c960650azs5;
            c1601530rfY5.LIZJ = this.LJIIIIZZ / ((float) Math.cos(this.LJIILIIL));
            c1601530rfY5.LIZLLL = f4 / ((float) Math.cos(this.LJIILIIL));
            AbstractC1601710rfq abstractC1601710rfq6 = arrayList.get(5);
            Intrinsics.checkNotNull(abstractC1601710rfq6, "null cannot be cast to non-null type com.bytedance.android.livesdk.interactivity.zdanmaku.layout.danmakuline.LiveRadiusDanmakuLine");
            C1601530rfY c1601530rfY6 = (C1601530rfY) abstractC1601710rfq6;
            C960650azs c960650azs6 = new C960650azs((this.LJIIIZ * ((float) Math.tan(this.LJIILIIL))) + f4, this.LJIIIZ + f3);
            c1601530rfY6.getClass();
            c1601530rfY6.LIZIZ = c960650azs6;
            c1601530rfY6.LIZJ = this.LJIIIZ / ((float) Math.cos(this.LJIILIIL));
            c1601530rfY6.LIZLLL = f3 / ((float) Math.cos(this.LJIILIIL));
            AbstractC1601710rfq abstractC1601710rfq7 = arrayList.get(6);
            Intrinsics.checkNotNull(abstractC1601710rfq7, "null cannot be cast to non-null type com.bytedance.android.livesdk.interactivity.zdanmaku.layout.danmakuline.LiveRadiusDanmakuLine");
            C1601530rfY c1601530rfY7 = (C1601530rfY) abstractC1601710rfq7;
            C960650azs c960650azs7 = new C960650azs(f4, this.LJIIIZ + f3);
            c1601530rfY7.getClass();
            c1601530rfY7.LIZIZ = c960650azs7;
            c1601530rfY7.LIZJ = this.LJIIIZ;
            c1601530rfY7.LIZLLL = f3;
            AbstractC1601710rfq abstractC1601710rfq8 = arrayList.get(7);
            Intrinsics.checkNotNull(abstractC1601710rfq8, "null cannot be cast to non-null type com.bytedance.android.livesdk.interactivity.zdanmaku.layout.danmakuline.LiveRadiusDanmakuLine");
            C1601530rfY c1601530rfY8 = (C1601530rfY) abstractC1601710rfq8;
            C960650azs c960650azs8 = new C960650azs(f4 - (this.LJIIIZ * ((float) Math.tan(this.LJIILIIL))), this.LJIIIZ + f3);
            c1601530rfY8.getClass();
            c1601530rfY8.LIZIZ = c960650azs8;
            c1601530rfY8.LIZJ = this.LJIIIZ / ((float) Math.cos(this.LJIILIIL));
            c1601530rfY8.LIZLLL = f3 / ((float) Math.cos(this.LJIILIIL));
            AbstractC1601710rfq abstractC1601710rfq9 = arrayList.get(8);
            Intrinsics.checkNotNull(abstractC1601710rfq9, "null cannot be cast to non-null type com.bytedance.android.livesdk.interactivity.zdanmaku.layout.danmakuline.LiveRadiusDanmakuLine");
            C1601530rfY c1601530rfY9 = (C1601530rfY) abstractC1601710rfq9;
            C960650azs c960650azs9 = new C960650azs(f4 - this.LJIIIIZZ, this.LJIIIZ + f3);
            c1601530rfY9.getClass();
            c1601530rfY9.LIZIZ = c960650azs9;
            c1601530rfY9.LIZJ = this.LJIIIIZZ / ((float) Math.cos(this.LJIILIIL));
            c1601530rfY9.LIZLLL = f4 / ((float) Math.cos(this.LJIILIIL));
            AbstractC1601710rfq abstractC1601710rfq10 = arrayList.get(9);
            Intrinsics.checkNotNull(abstractC1601710rfq10, "null cannot be cast to non-null type com.bytedance.android.livesdk.interactivity.zdanmaku.layout.danmakuline.LiveRadiusDanmakuLine");
            C1601530rfY c1601530rfY10 = (C1601530rfY) abstractC1601710rfq10;
            C960650azs c960650azs10 = new C960650azs(f4 - this.LJIIIIZZ, f3);
            c1601530rfY10.getClass();
            c1601530rfY10.LIZIZ = c960650azs10;
            c1601530rfY10.LIZJ = this.LJIIIIZZ;
            c1601530rfY10.LIZLLL = f4;
            AbstractC1601710rfq abstractC1601710rfq11 = arrayList.get(10);
            Intrinsics.checkNotNull(abstractC1601710rfq11, "null cannot be cast to non-null type com.bytedance.android.livesdk.interactivity.zdanmaku.layout.danmakuline.LiveRadiusDanmakuLine");
            C1601530rfY c1601530rfY11 = (C1601530rfY) abstractC1601710rfq11;
            C960650azs c960650azs11 = new C960650azs(f4 - this.LJIIIIZZ, f3 - this.LJIIIZ);
            c1601530rfY11.getClass();
            c1601530rfY11.LIZIZ = c960650azs11;
            c1601530rfY11.LIZJ = this.LJIIIIZZ / ((float) Math.cos(this.LJIILIIL));
            c1601530rfY11.LIZLLL = f4 / ((float) Math.cos(this.LJIILIIL));
            AbstractC1601710rfq abstractC1601710rfq12 = arrayList.get(11);
            Intrinsics.checkNotNull(abstractC1601710rfq12, "null cannot be cast to non-null type com.bytedance.android.livesdk.interactivity.zdanmaku.layout.danmakuline.LiveRadiusDanmakuLine");
            C1601530rfY c1601530rfY12 = (C1601530rfY) abstractC1601710rfq12;
            C960650azs c960650azs12 = new C960650azs(f4 - (this.LJIIIZ * ((float) Math.tan(this.LJIILIIL))), f3 - this.LJIIIZ);
            c1601530rfY12.getClass();
            c1601530rfY12.LIZIZ = c960650azs12;
            c1601530rfY12.LIZLLL = f3 / ((float) Math.cos(this.LJIILIIL));
            c1601530rfY12.LIZJ = this.LJIIIZ / ((float) Math.cos(this.LJIILIIL));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:63:0x01dc  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0223  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0264  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x028b  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0296  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x02ec  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x02ee  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x02f1  */
    /* JADX WARN: Type inference failed for: r0v13, types: [T, X.0rbB] */
    /* JADX WARN: Type inference failed for: r0v85, types: [T, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v94, types: [T, java.lang.Object] */
    @Override // X.InterfaceC1601970rgG
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJ(X.C1602240rgh r32, float r33, kotlin.jvm.functions.Function0 r34) {
        /*
            Method dump skipped, instructions count: 846
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1601510rfW.LJ(X.0rgh, float, kotlin.jvm.functions.Function0):void");
    }
}
