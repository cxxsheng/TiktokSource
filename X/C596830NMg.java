package X;

import Y.ASListenerS7S0100000_14;
import android.graphics.Rect;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.android.ec.store.utils.playable.controller.RestrictMarginAreaProcessor;
import com.bytedance.android.ec.store.utils.playable.controller.playcontrol.PlayControlStrategy;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS845S0100000_14;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0NMg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C596830NMg {
    public final AbstractC596810NMe LIZ;
    public final InterfaceC596850NMi LIZIZ;
    public final RestrictMarginAreaProcessor LIZJ;
    public final PlayControlStrategy LIZLLL;
    public RecyclerView LJ;
    public final Lazy LJFF;
    public final Rect LJI;
    public final ASListenerS7S0100000_14 LJII;

    /* JADX WARN: Code restructure failed: missing block: B:30:0x009b, code lost:
    
        if (r6 != false) goto L14;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZ() {
        /*
            r7 = this;
            androidx.recyclerview.widget.RecyclerView r5 = r7.LJ
            if (r5 != 0) goto L5
            return
        L5:
            int r0 = r5.getScrollState()
            if (r0 == 0) goto Lc
            return
        Lc:
            X.0NMi r1 = r7.LIZIZ
            com.bytedance.android.ec.store.utils.playable.controller.RestrictMarginAreaProcessor r0 = r7.LIZJ
            java.util.List r0 = r1.LIZ(r0)
            java.util.List r4 = kotlin.collections.CollectionsKt.toMutableList(r0)
            X.0NMe r0 = r7.LIZ
            java.util.List r0 = r0.LIZ()
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r4, r0)
            if (r0 == 0) goto L3a
            boolean r6 = r4 instanceof java.util.Collection
            if (r6 == 0) goto L58
            r0 = r4
            java.util.Collection r0 = (java.util.Collection) r0
            boolean r0 = r0.isEmpty()
            if (r0 == 0) goto L58
        L31:
            r0 = r4
            java.util.Collection r0 = (java.util.Collection) r0
            boolean r0 = r0.isEmpty()
            if (r0 == 0) goto L9e
        L3a:
            android.graphics.Rect r0 = r7.LJI
            r5.getGlobalVisibleRect(r0)
            com.bytedance.android.ec.store.utils.playable.controller.RestrictMarginAreaProcessor r1 = r7.LIZJ
            if (r1 == 0) goto L48
            android.graphics.Rect r0 = r7.LJI
            r1.LIZ(r0)
        L48:
            kotlin.Lazy r0 = r7.LJFF
            java.lang.Object r2 = r0.getValue()
            X.0NN6 r2 = (X.C0NN6) r2
            X.0NMe r1 = r7.LIZ
            android.graphics.Rect r0 = r7.LJI
            r2.LIZLLL(r4, r1, r0)
            return
        L58:
            java.util.Iterator r3 = r4.iterator()
        L5c:
            boolean r0 = r3.hasNext()
            if (r0 == 0) goto L9b
            java.lang.Object r2 = r3.next()
            X.0NN9 r2 = (X.C0NN9) r2
            com.bytedance.android.ec.store.utils.playable.PlayAbleType r1 = r2.LJLJJLL()
            com.bytedance.android.ec.store.utils.playable.PlayAbleType r0 = com.bytedance.android.ec.store.utils.playable.PlayAbleType.MAIN_IMAGE
            if (r1 != r0) goto L5c
            boolean r0 = r2.isPlaying()
            if (r0 == 0) goto L5c
        L76:
            com.bytedance.android.ec.sdk.log.ECLogService r1 = com.bytedance.android.ec.sdk.log.ECLogService.INSTANCE
            java.lang.String r0 = "测试播放范围"
            com.bytedance.android.ec.sdk.log.ECLogService$ECLogger r2 = r1.tag(r0)
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "可播放个数:"
            r1.append(r0)
            int r0 = r4.size()
            r1.append(r0)
            java.lang.String r0 = ",由于播放内容没变,且目前有卡在播,return"
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            r2.d(r0)
            return
        L9b:
            if (r6 == 0) goto L9e
            goto L31
        L9e:
            java.util.Iterator r3 = r4.iterator()
        La2:
            boolean r0 = r3.hasNext()
            if (r0 == 0) goto L3a
            java.lang.Object r2 = r3.next()
            X.0NN9 r2 = (X.C0NN9) r2
            com.bytedance.android.ec.store.utils.playable.PlayAbleType r1 = r2.LJLJJLL()
            com.bytedance.android.ec.store.utils.playable.PlayAbleType r0 = com.bytedance.android.ec.store.utils.playable.PlayAbleType.VIDEO
            if (r1 != r0) goto La2
            boolean r0 = r2.isPlaying()
            if (r0 == 0) goto La2
            goto L76
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C596830NMg.LIZ():void");
    }

    public C596830NMg(C0NN7 mgr, C596840NMh adapter, RestrictMarginAreaProcessor restrictMarginAreaProcessor, PlayControlStrategy playControlStrategy) {
        Intrinsics.checkNotNullParameter(mgr, "mgr");
        Intrinsics.checkNotNullParameter(adapter, "adapter");
        Intrinsics.checkNotNullParameter(playControlStrategy, "playControlStrategy");
        this.LIZ = mgr;
        this.LIZIZ = adapter;
        this.LIZJ = restrictMarginAreaProcessor;
        this.LIZLLL = playControlStrategy;
        this.LJFF = LazyKt__LazyJVMKt.lazy(new ALambdaS845S0100000_14(this, 359));
        this.LJI = new Rect();
        this.LJII = new ASListenerS7S0100000_14(this, 9);
    }
}
