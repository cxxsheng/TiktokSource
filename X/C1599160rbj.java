package X;

import Y.AComparatorS812S0100000_32;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.livesdk.interactivity.barrage.widget.BarrageWidgetContext;
import java.util.PriorityQueue;
import java.util.Queue;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS445S0000000_32;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0rbj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1599160rbj extends AbstractC1599010rbU<C1599270rbu> {
    public final InterfaceC1599000rbT<C1599270rbu> LIZJ;
    public final BarrageWidgetContext LIZLLL;
    public final PriorityQueue<C1599270rbu> LJ;
    public final String LJFF;
    public final float LJI;
    public final C1599290rbw LJII;

    @Override // X.AbstractC1599010rbU
    public final InterfaceC1599000rbT<C1599270rbu> LJFF() {
        return this.LIZJ;
    }

    @Override // X.AbstractC1599010rbU
    public final Queue<C1599270rbu> LJII() {
        return this.LJ;
    }

    @Override // X.AbstractC1599010rbU
    public final C1599270rbu LJIIIZ() {
        return this.LJ.poll();
    }

    @Override // X.AbstractC1599010rbU
    public final void LJ(C1599270rbu danmaku) {
        Intrinsics.checkNotNullParameter(danmaku, "danmaku");
        this.LJ.add(danmaku);
        LJIIJ();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1599160rbj(C1599220rbp danmakuReceiver, BarrageWidgetContext barrageWidgetContext) {
        super(danmakuReceiver);
        Intrinsics.checkNotNullParameter(danmakuReceiver, "danmakuReceiver");
        this.LIZJ = danmakuReceiver;
        this.LIZLLL = barrageWidgetContext;
        this.LJ = new PriorityQueue<>(16, new AComparatorS812S0100000_32((Function2) AFLambdaS445S0000000_32.get$arr$(18), 7));
        this.LJFF = "#ffffff";
        this.LJI = 18.0f;
        this.LJII = new C1599290rbw(new C1599560rcN(UtilityKotlinExtentionsKt.getSp(15), false, false, 2046), new C1599650rcW(UtilityKotlinExtentionsKt.LJIIJ(20), UtilityKotlinExtentionsKt.LJIIJ(20)));
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x005c  */
    @Override // X.AbstractC1599010rbU
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZIZ(X.C1599270rbu r7, final X.InterfaceC1598320raN<X.C1599270rbu> r8) {
        /*
            r6 = this;
            X.0rbu r7 = (X.C1599270rbu) r7
            java.lang.String r0 = "data"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            java.lang.String r0 = "notifier"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            com.bytedance.android.livesdk.interactivity.api.barrage.data.CarnivalDanmakuItem r1 = r7.LIZ
            r5 = 0
            r0 = 1
            if (r1 == 0) goto Lcb
            com.bytedance.android.live.api.IFlexImageStruct r1 = r1.d
            if (r1 == 0) goto Lcb
            java.lang.Class<com.bytedance.android.live.api.IImageModel> r0 = com.bytedance.android.live.api.IImageModel.class
            X.17yo r2 = X.C21248617yr.LIZLLL(r0)
            com.bytedance.android.live.api.IImageModel r2 = (com.bytedance.android.live.api.IImageModel) r2
            java.lang.String r0 = r1.getUri()
            r2.setUri(r0)
            java.util.List r0 = r1.getUrlList()
            if (r0 != 0) goto L2f
            java.util.List r0 = kotlin.collections.CollectionsKt.emptyList()
        L2f:
            r2.setUrls(r0)
            com.bytedance.android.livesdk.chatroom.utils.ResizableImageLoader$Companion r0 = com.bytedance.android.livesdk.chatroom.utils.ResizableImageLoader.LIZLLL
            X.0rbr r1 = new X.0rbr
            r1.<init>()
            r0.getClass()
            r0 = 0
            com.bytedance.android.livesdk.chatroom.utils.ResizableImageLoader.Companion.LIZ(r5, r2, r1, r0)
        L40:
            com.bytedance.android.live.base.model.message.CombinedText r0 = r7.LIZIZ
            if (r0 == 0) goto Lb6
            android.content.Context r0 = r7.LIZJ
            if (r0 == 0) goto Lb6
            com.bytedance.android.livesdk.interactivity.api.barrage.data.CarnivalDanmakuItem r0 = r7.LIZ
            if (r0 == 0) goto L50
            java.lang.String r4 = r0.b
            if (r4 != 0) goto L52
        L50:
            java.lang.String r4 = r6.LJFF
        L52:
            r2 = 0
            if (r0 == 0) goto L5c
            long r0 = r0.c
            float r3 = (float) r0
            int r0 = (r3 > r2 ? 1 : (r3 == r2 ? 0 : -1))
            if (r0 > 0) goto L5e
        L5c:
            float r3 = r6.LJI
        L5e:
            com.bytedance.android.livesdk.interactivity.barrage.widget.BarrageWidgetContext r0 = r6.LIZLLL
            if (r0 == 0) goto Lc8
            X.04Zt r0 = r0.cl1()
            if (r0 == 0) goto Lc8
            java.lang.Object r0 = r0.getValue()
            java.lang.Number r0 = (java.lang.Number) r0
            float r0 = r0.floatValue()
        L72:
            float r3 = r3 * r0
            android.content.Context r1 = r7.LIZJ
            com.bytedance.android.livesdk.interactivity.common.combinedtext.CombinedTextRenderView r2 = new com.bytedance.android.livesdk.interactivity.common.combinedtext.CombinedTextRenderView
            r0 = 6
            r2.<init>(r1, r5, r0)
            X.0rbw r0 = r6.LJII
            X.0rcN r1 = r0.LIZ
            r1.LJI = r4
            float r0 = com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt.getSp(r3)
            r1.LIZ = r0
            com.bytedance.android.live.base.model.message.CombinedText r0 = r7.LIZIZ
            java.util.List r0 = r0.getDisplayItems()
            if (r0 == 0) goto Lb7
            java.util.Iterator r1 = r0.iterator()
        L93:
            boolean r0 = r1.hasNext()
            if (r0 == 0) goto Lb7
            java.lang.Object r0 = r1.next()
            com.bytedance.android.live.base.model.message.DisplayItem r0 = (com.bytedance.android.live.base.model.message.DisplayItem) r0
            boolean r0 = r0.isImageItem()
            if (r0 == 0) goto L93
            kotlin.jvm.internal.ALambdaS306S0300000_32 r1 = new kotlin.jvm.internal.ALambdaS306S0300000_32
            r0 = 20
            r1.<init>(r7, r2, r8, r0)
            r2.setOnImageRenderEndCallback(r1)
            com.bytedance.android.live.base.model.message.CombinedText r1 = r7.LIZIZ
            X.0rbw r0 = r6.LJII
            r2.LIZ(r1, r0)
        Lb6:
            return
        Lb7:
            com.bytedance.android.live.base.model.message.CombinedText r1 = r7.LIZIZ
            X.0rbw r0 = r6.LJII
            r2.LIZ(r1, r0)
            r7.LJII = r2
            boolean r0 = r7.LJI
            if (r0 == 0) goto Lb6
            r8.LIZ(r7)
            return
        Lc8:
            r0 = 1065353216(0x3f800000, float:1.0)
            goto L72
        Lcb:
            r7.LJI = r0
            goto L40
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1599160rbj.LIZIZ(java.lang.Object, X.0raN):void");
    }
}
