package com.bytedance.android.live.room.discovery.stable;

import X.AbstractC1620380s9x;
import X.C1438620nQn;
import X.C964010b5I;
import com.bytedance.android.live.broadcast.api.stable.AbsAnchorFactor;
import com.bytedance.ies.sdk.widgets.DataCenter;
import java.util.ArrayList;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS321S0000000_23;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes25.dex */
public final class AnchorStreamFPSLevelFactor extends AbsAnchorFactor<Double> {
    public final DataCenter LIZIZ;
    public final C1438620nQn<Integer> LIZJ;
    public final C1438620nQn<Integer> LIZLLL;
    public final C1438620nQn<Integer> LJ;
    public final C1438620nQn<Integer> LJFF;

    @Override // com.bytedance.android.live.broadcast.api.stable.AbsAnchorFactor
    public final String LIZ() {
        return "anchor_stream_fps";
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x00af  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00c0  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00eb  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0109  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0127  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0130  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x016b  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0174  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x01b6  */
    @Override // com.bytedance.android.live.broadcast.api.stable.AbsAnchorFactor
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Double LIZIZ() {
        /*
            Method dump skipped, instructions count: 465
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.room.discovery.stable.AnchorStreamFPSLevelFactor.LIZIZ():java.lang.Object");
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.android.live.broadcast.api.stable.AbsAnchorFactor
    public final void LIZJ(ArrayList<AbstractC1620380s9x<? extends Object>> list) {
        Intrinsics.checkNotNullParameter(list, "list");
        list.add(this.LIZJ.LIZ.getValue());
        list.add(this.LIZLLL.LIZ.getValue());
        list.add(this.LJ.LIZ.getValue());
        list.add(this.LJFF.LIZ.getValue());
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [X.0nQn, X.0nQn<java.lang.Integer>] */
    /* JADX WARN: Type inference failed for: r2v1, types: [X.0nQn, X.0nQn<java.lang.Integer>] */
    /* JADX WARN: Type inference failed for: r2v2, types: [X.0nQn, X.0nQn<java.lang.Integer>] */
    /* JADX WARN: Type inference failed for: r2v3, types: [X.0nQn, X.0nQn<java.lang.Integer>] */
    public AnchorStreamFPSLevelFactor(DataCenter dataCenter) {
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        this.LIZIZ = dataCenter;
        ((ArrayList) C964010b5I.LIZ).clear();
        C964010b5I.LIZIZ.clear();
        final String str = "anchor_stream_fps_good_count";
        final AFLambdaS321S0000000_23 aFLambdaS321S0000000_23 = AFLambdaS321S0000000_23.get$arr$(13);
        this.LIZJ = new AbsAnchorFactor<T>(str, aFLambdaS321S0000000_23) { // from class: X.0nQn
            public final String LIZIZ;
            public final Function0<T> LIZJ;

            @Override // com.bytedance.android.live.broadcast.api.stable.AbsAnchorFactor
            public final String LIZ() {
                return this.LIZIZ;
            }

            @Override // com.bytedance.android.live.broadcast.api.stable.AbsAnchorFactor
            public final T LIZIZ() {
                return this.LIZJ.invoke();
            }

            /* JADX WARN: Multi-variable type inference failed */
            {
                Intrinsics.checkNotNullParameter(str, "key");
                Intrinsics.checkNotNullParameter(aFLambdaS321S0000000_23, "valueGetter");
                this.LIZIZ = str;
                this.LIZJ = aFLambdaS321S0000000_23;
            }
        };
        final String str2 = "anchor_stream_fps_risk_count";
        final AFLambdaS321S0000000_23 aFLambdaS321S0000000_232 = AFLambdaS321S0000000_23.get$arr$(15);
        this.LIZLLL = new AbsAnchorFactor<T>(str2, aFLambdaS321S0000000_232) { // from class: X.0nQn
            public final String LIZIZ;
            public final Function0<T> LIZJ;

            @Override // com.bytedance.android.live.broadcast.api.stable.AbsAnchorFactor
            public final String LIZ() {
                return this.LIZIZ;
            }

            @Override // com.bytedance.android.live.broadcast.api.stable.AbsAnchorFactor
            public final T LIZIZ() {
                return this.LIZJ.invoke();
            }

            /* JADX WARN: Multi-variable type inference failed */
            {
                Intrinsics.checkNotNullParameter(str2, "key");
                Intrinsics.checkNotNullParameter(aFLambdaS321S0000000_232, "valueGetter");
                this.LIZIZ = str2;
                this.LIZJ = aFLambdaS321S0000000_232;
            }
        };
        final String str3 = "anchor_stream_fps_poor_count";
        final AFLambdaS321S0000000_23 aFLambdaS321S0000000_233 = AFLambdaS321S0000000_23.get$arr$(14);
        this.LJ = new AbsAnchorFactor<T>(str3, aFLambdaS321S0000000_233) { // from class: X.0nQn
            public final String LIZIZ;
            public final Function0<T> LIZJ;

            @Override // com.bytedance.android.live.broadcast.api.stable.AbsAnchorFactor
            public final String LIZ() {
                return this.LIZIZ;
            }

            @Override // com.bytedance.android.live.broadcast.api.stable.AbsAnchorFactor
            public final T LIZIZ() {
                return this.LIZJ.invoke();
            }

            /* JADX WARN: Multi-variable type inference failed */
            {
                Intrinsics.checkNotNullParameter(str3, "key");
                Intrinsics.checkNotNullParameter(aFLambdaS321S0000000_233, "valueGetter");
                this.LIZIZ = str3;
                this.LIZJ = aFLambdaS321S0000000_233;
            }
        };
        final String str4 = "anchor_stream_fps_bad_count";
        final AFLambdaS321S0000000_23 aFLambdaS321S0000000_234 = AFLambdaS321S0000000_23.get$arr$(12);
        this.LJFF = new AbsAnchorFactor<T>(str4, aFLambdaS321S0000000_234) { // from class: X.0nQn
            public final String LIZIZ;
            public final Function0<T> LIZJ;

            @Override // com.bytedance.android.live.broadcast.api.stable.AbsAnchorFactor
            public final String LIZ() {
                return this.LIZIZ;
            }

            @Override // com.bytedance.android.live.broadcast.api.stable.AbsAnchorFactor
            public final T LIZIZ() {
                return this.LIZJ.invoke();
            }

            /* JADX WARN: Multi-variable type inference failed */
            {
                Intrinsics.checkNotNullParameter(str4, "key");
                Intrinsics.checkNotNullParameter(aFLambdaS321S0000000_234, "valueGetter");
                this.LIZIZ = str4;
                this.LIZJ = aFLambdaS321S0000000_234;
            }
        };
    }
}
