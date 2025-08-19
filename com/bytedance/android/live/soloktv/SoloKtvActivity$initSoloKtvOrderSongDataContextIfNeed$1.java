package com.bytedance.android.live.soloktv;

import com.bytedance.android.live.soloktv.karaokestation.SoloKtvOrderSongDataContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes8.dex */
public final /* synthetic */ class SoloKtvActivity$initSoloKtvOrderSongDataContextIfNeed$1 extends FunctionReferenceImpl implements Function0<SoloKtvOrderSongDataContext> {
    public static final SoloKtvActivity$initSoloKtvOrderSongDataContextIfNeed$1 INSTANCE = new SoloKtvActivity$initSoloKtvOrderSongDataContextIfNeed$1();

    public SoloKtvActivity$initSoloKtvOrderSongDataContextIfNeed$1() {
        super(0, SoloKtvOrderSongDataContext.class, "<init>", "<init>()V", 0);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // kotlin.jvm.functions.Function0
    public final SoloKtvOrderSongDataContext invoke() {
        return new SoloKtvOrderSongDataContext();
    }
}
