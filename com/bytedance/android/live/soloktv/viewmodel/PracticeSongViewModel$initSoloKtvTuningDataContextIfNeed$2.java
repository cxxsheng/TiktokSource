package com.bytedance.android.live.soloktv.viewmodel;

import com.bytedance.android.live.soloktv.tuningpanel.manager.SoloKtvTuningDataContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes8.dex */
public final /* synthetic */ class PracticeSongViewModel$initSoloKtvTuningDataContextIfNeed$2 extends FunctionReferenceImpl implements Function0<SoloKtvTuningDataContext> {
    public static final PracticeSongViewModel$initSoloKtvTuningDataContextIfNeed$2 INSTANCE = new PracticeSongViewModel$initSoloKtvTuningDataContextIfNeed$2();

    public PracticeSongViewModel$initSoloKtvTuningDataContextIfNeed$2() {
        super(0, SoloKtvTuningDataContext.class, "<init>", "<init>()V", 0);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // kotlin.jvm.functions.Function0
    public final SoloKtvTuningDataContext invoke() {
        return new SoloKtvTuningDataContext();
    }
}
