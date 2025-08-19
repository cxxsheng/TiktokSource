package com.bytedance.android.live.soloktv;

import com.bytedance.android.live.soloktv.karaokestation.SoloKtvOrderSongDataContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes8.dex */
public final /* synthetic */ class SoloKtvActivity$initSoloKtvOrderSongDataContextIfNeed$3 extends FunctionReferenceImpl implements Function0<SoloKtvOrderSongDataContext> {
    public static final SoloKtvActivity$initSoloKtvOrderSongDataContextIfNeed$3 INSTANCE = new SoloKtvActivity$initSoloKtvOrderSongDataContextIfNeed$3();

    public SoloKtvActivity$initSoloKtvOrderSongDataContextIfNeed$3() {
        super(0, SoloKtvOrderSongDataContext.class, "<init>", "<init>()V", 0);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // kotlin.jvm.functions.Function0
    public final SoloKtvOrderSongDataContext invoke() {
        return new SoloKtvOrderSongDataContext();
    }
}
