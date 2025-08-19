package com.bytedance.android.live.revlink.link.dynamiclayout.defaultconfig;

import X.C170L;
import X.C17F6;
import X.C20983716xE;
import com.bytedance.android.livesdk.link.model.IAnchorUpdateLayoutContent;
import java.util.List;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes39.dex */
public /* synthetic */ class MediaDefaultConfig$enlargeConfig$2 extends FunctionReferenceImpl implements Function0<C17F6> {
    public MediaDefaultConfig$enlargeConfig$2(Object obj) {
        super(0, obj, MediaDefaultConfig.class, "initEnlargeConfig", "initEnlargeConfig()Lcom/bytedance/android/live/revlink/link/dynamiclayout/model/RevLayoutConfig;", 0);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // kotlin.jvm.functions.Function0
    public final C17F6 invoke() {
        MediaDefaultConfig mediaDefaultConfig = (MediaDefaultConfig) this.receiver;
        mediaDefaultConfig.getClass();
        C17F6 c17f6 = new C17F6();
        c17f6.LJI(((C17F6) mediaDefaultConfig.LIZIZ.getValue()).LIZIZ());
        Map<Integer, ? extends List<C170L>> mutableMap = MapsKt__MapsKt.toMutableMap(((C17F6) mediaDefaultConfig.LIZIZ.getValue()).LJ());
        C170L c170l = new C170L();
        c170l.LJIILIIL(0.0f);
        double d = C20983716xE.LIZ;
        float f = (float) d;
        c170l.LJIILJJIL(f);
        c170l.LJIIL(0.6613333f);
        c170l.LJIIIIZZ(0.693f);
        c170l.LJIIIZ(0);
        IAnchorUpdateLayoutContent.AnchorLayoutRange anchorLayoutRange = IAnchorUpdateLayoutContent.AnchorLayoutRange.AnchorLayoutRangeMyRoom;
        c170l.LJIJJ(MapsKt__MapsJVMKt.mapOf(TuplesKt.to(Integer.valueOf(anchorLayoutRange.ordinal()), 3)));
        c170l.LJIJ(MapsKt__MapsJVMKt.mapOf(TuplesKt.to(Integer.valueOf(anchorLayoutRange.ordinal()), 3)));
        C170L c170l2 = new C170L();
        c170l2.LJIILIIL(0.66411114f);
        c170l2.LJIILJJIL(f);
        c170l2.LJIIL(0.3358889f);
        c170l2.LJIIIIZZ(0.22995834f);
        c170l2.LJIIIZ(1);
        c170l2.LJIJJ(MapsKt__MapsJVMKt.mapOf(TuplesKt.to(Integer.valueOf(anchorLayoutRange.ordinal()), 4)));
        c170l2.LJIJ(MapsKt__MapsJVMKt.mapOf(TuplesKt.to(Integer.valueOf(anchorLayoutRange.ordinal()), 4)));
        C170L c170l3 = new C170L();
        c170l3.LJIILIIL(0.66411114f);
        c170l3.LJIILJJIL((float) (0.2299583333333333d + d + 0.0015625d));
        c170l3.LJIIL(0.3358889f);
        c170l3.LJIIIIZZ(0.22995834f);
        c170l3.LJIIIZ(2);
        c170l3.LJIJJ(MapsKt__MapsJVMKt.mapOf(TuplesKt.to(Integer.valueOf(anchorLayoutRange.ordinal()), 3)));
        c170l3.LJIJ(MapsKt__MapsJVMKt.mapOf(TuplesKt.to(Integer.valueOf(anchorLayoutRange.ordinal()), 3)));
        C170L c170l4 = new C170L();
        c170l4.LJIILIIL(0.66411114f);
        c170l4.LJIILJJIL((float) (d + 0.4630416666666666d));
        c170l4.LJIIL(0.3358889f);
        c170l4.LJIIIIZZ(0.22995834f);
        c170l4.LJIIIZ(3);
        c170l4.LJIJJ(MapsKt__MapsJVMKt.mapOf(TuplesKt.to(Integer.valueOf(anchorLayoutRange.ordinal()), 3)));
        c170l4.LJIJ(MapsKt__MapsJVMKt.mapOf(TuplesKt.to(Integer.valueOf(anchorLayoutRange.ordinal()), 3)));
        mutableMap.put(4, CollectionsKt__CollectionsKt.listOf((Object[]) new C170L[]{c170l, c170l2, c170l3, c170l4}));
        c17f6.LJIIIIZZ(mutableMap);
        return c17f6;
    }
}
