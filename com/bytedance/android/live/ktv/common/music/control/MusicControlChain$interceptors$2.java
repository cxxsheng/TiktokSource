package com.bytedance.android.live.ktv.common.music.control;

import X.InterfaceC652440Pbj;
import com.bytedance.android.live.ktv.common.music.control.IMusicControlNode;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes8.dex */
public /* synthetic */ class MusicControlChain$interceptors$2 extends FunctionReferenceImpl implements Function0<Map<IMusicControlNode.OperationType, InterfaceC652440Pbj>> {
    public static final MusicControlChain$interceptors$2 INSTANCE = new MusicControlChain$interceptors$2();

    public MusicControlChain$interceptors$2() {
        super(0, MapsKt.class, "mutableMapOf", "mutableMapOf()Ljava/util/Map;", 1);
    }

    @Override // kotlin.jvm.functions.Function0
    public final Map<IMusicControlNode.OperationType, InterfaceC652440Pbj> invoke() {
        return new LinkedHashMap();
    }
}
