package com.bytedance.android.live.ktv.common.music.control;

import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes8.dex */
public /* synthetic */ class MusicControlChain$runningList$2 extends FunctionReferenceImpl implements Function0<CopyOnWriteArrayList<IMusicControlNode>> {
    public static final MusicControlChain$runningList$2 INSTANCE = new MusicControlChain$runningList$2();

    public MusicControlChain$runningList$2() {
        super(0, CopyOnWriteArrayList.class, "<init>", "<init>()V", 0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final CopyOnWriteArrayList<IMusicControlNode> invoke() {
        return new CopyOnWriteArrayList<>();
    }
}
