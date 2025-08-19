package com.bytedance.android.ec.local.api.debug;

import android.content.Context;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Lifecycle;
import kotlin.Pair;

/* loaded from: classes38.dex */
public interface IECDebugContextRegistry {
    void applyTo(Context context, Pair<String, ? extends Object>... pairArr);

    void applyTo(Fragment fragment, Pair<String, ? extends Object>... pairArr);

    void prepare();

    IECDebugContext register(Context context, Fragment fragment, ECDebugScene eCDebugScene);

    IECDebugContext register(Context context, ECDebugScene eCDebugScene);

    boolean unregister(Context context);

    boolean unregister(Fragment fragment);

    boolean unregister(Lifecycle lifecycle);
}
