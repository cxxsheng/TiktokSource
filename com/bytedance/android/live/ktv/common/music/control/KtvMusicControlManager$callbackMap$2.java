package com.bytedance.android.live.ktv.common.music.control;

import X.InterfaceC652450Pbk;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes8.dex */
public /* synthetic */ class KtvMusicControlManager$callbackMap$2 extends FunctionReferenceImpl implements Function0<Map<IMusicControlNode, List<InterfaceC652450Pbk>>> {
    public static final KtvMusicControlManager$callbackMap$2 INSTANCE = new KtvMusicControlManager$callbackMap$2();

    public KtvMusicControlManager$callbackMap$2() {
        super(0, MapsKt.class, "mutableMapOf", "mutableMapOf()Ljava/util/Map;", 1);
    }

    @Override // kotlin.jvm.functions.Function0
    public final Map<IMusicControlNode, List<InterfaceC652450Pbk>> invoke() {
        return new LinkedHashMap();
    }
}
