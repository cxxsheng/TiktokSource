package com.bytedance.android.livesdk.interactivity.publicscreen.strategy.queueutils;

import X.AbstractC1587520rIx;
import X.C1590390rNa;
import Y.AComparatorS812S0100000_32;
import java.util.PriorityQueue;
import java.util.Queue;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS445S0000000_32;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public abstract class PriorityMessageStrategy {
    public final C1590390rNa LIZ;
    public final PriorityQueue<AbstractC1587520rIx<?>> LIZIZ;

    public abstract void LIZ(Queue<AbstractC1587520rIx<?>> queue, Queue<AbstractC1587520rIx<?>> queue2, Queue<AbstractC1587520rIx<?>> queue3, Queue<AbstractC1587520rIx<?>> queue4);

    public PriorityMessageStrategy(C1590390rNa config) {
        Intrinsics.checkNotNullParameter(config, "config");
        this.LIZ = config;
        this.LIZIZ = new PriorityQueue<>(5, new AComparatorS812S0100000_32((Function2) AFLambdaS445S0000000_32.get$arr$(23), 12));
    }
}
