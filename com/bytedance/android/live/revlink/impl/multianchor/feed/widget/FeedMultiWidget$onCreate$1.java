package com.bytedance.android.live.revlink.impl.multianchor.feed.widget;

import X.C21030217Bh;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes39.dex */
public /* synthetic */ class FeedMultiWidget$onCreate$1 extends FunctionReferenceImpl implements Function0<Pair<? extends Integer, ? extends Integer>> {
    public FeedMultiWidget$onCreate$1(Object obj) {
        super(0, obj, FeedMultiWidget.class, "getPlayerWH", "getPlayerWH()Lkotlin/Pair;", 0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final Pair<? extends Integer, ? extends Integer> invoke() {
        C21030217Bh c21030217Bh = ((FeedMultiWidget) this.receiver).a.LJFF;
        if (c21030217Bh != null) {
            return TuplesKt.to(Integer.valueOf(c21030217Bh.LIZ), Integer.valueOf(c21030217Bh.LIZIZ));
        }
        return TuplesKt.to(0, 0);
    }
}
