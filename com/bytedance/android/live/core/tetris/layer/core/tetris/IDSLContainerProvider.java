package com.bytedance.android.live.core.tetris.layer.core.tetris;

import android.view.ViewGroup;
import java.util.HashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes34.dex */
public interface IDSLContainerProvider {
    HashMap<String, Function1<ViewGroup, Unit>> getOnViewCreatedMap();

    void setAllViewCreatedStatus(int i);
}
