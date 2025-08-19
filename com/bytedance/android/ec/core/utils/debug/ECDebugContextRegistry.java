package com.bytedance.android.ec.core.utils.debug;

import android.content.Context;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Lifecycle;
import com.bytedance.android.ec.local.api.IECLocalService;
import com.bytedance.android.ec.local.api.debug.ECDebugScene;
import com.bytedance.android.ec.local.api.debug.IECDebugContext;
import com.bytedance.android.ec.local.api.debug.IECDebugContextRegistry;
import com.bytedance.android.ec.sdk.helper.ECLocalService;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public final class ECDebugContextRegistry implements IECDebugContextRegistry {
    public static final ECDebugContextRegistry INSTANCE = new ECDebugContextRegistry();
    public final /* synthetic */ IECDebugContextRegistry LIZ;

    @Override // com.bytedance.android.ec.local.api.debug.IECDebugContextRegistry
    public void applyTo(Context context, Pair<String, ? extends Object>... properties) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(properties, "properties");
        this.LIZ.applyTo(context, properties);
    }

    @Override // com.bytedance.android.ec.local.api.debug.IECDebugContextRegistry
    public void applyTo(Fragment fragment, Pair<String, ? extends Object>... properties) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(properties, "properties");
        this.LIZ.applyTo(fragment, properties);
    }

    @Override // com.bytedance.android.ec.local.api.debug.IECDebugContextRegistry
    public final void prepare() {
        this.LIZ.prepare();
    }

    @Override // com.bytedance.android.ec.local.api.debug.IECDebugContextRegistry
    public final IECDebugContext register(Context context, Fragment fragment, ECDebugScene scene) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(scene, "scene");
        return this.LIZ.register(context, fragment, scene);
    }

    @Override // com.bytedance.android.ec.local.api.debug.IECDebugContextRegistry
    public final IECDebugContext register(Context context, ECDebugScene scene) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(scene, "scene");
        return this.LIZ.register(context, scene);
    }

    @Override // com.bytedance.android.ec.local.api.debug.IECDebugContextRegistry
    public boolean unregister(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return this.LIZ.unregister(context);
    }

    @Override // com.bytedance.android.ec.local.api.debug.IECDebugContextRegistry
    public boolean unregister(Fragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        return this.LIZ.unregister(fragment);
    }

    @Override // com.bytedance.android.ec.local.api.debug.IECDebugContextRegistry
    public final boolean unregister(Lifecycle lifecycle) {
        Intrinsics.checkNotNullParameter(lifecycle, "lifecycle");
        return this.LIZ.unregister(lifecycle);
    }

    public ECDebugContextRegistry() {
        IECDebugContextRegistry iECDebugContextRegistryDebugContextRegistry;
        IECLocalService eCLocalService = ECLocalService.INSTANCE.getInstance();
        this.LIZ = (eCLocalService == null || (iECDebugContextRegistryDebugContextRegistry = eCLocalService.debugContextRegistry()) == null) ? new IECDebugContextRegistry() { // from class: X.15eb
            @Override // com.bytedance.android.ec.local.api.debug.IECDebugContextRegistry
            public final void applyTo(Context context, Pair<String, ? extends Object>... properties) {
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(properties, "properties");
            }

            @Override // com.bytedance.android.ec.local.api.debug.IECDebugContextRegistry
            public final void applyTo(Fragment fragment, Pair<String, ? extends Object>... properties) {
                Intrinsics.checkNotNullParameter(fragment, "fragment");
                Intrinsics.checkNotNullParameter(properties, "properties");
            }

            @Override // com.bytedance.android.ec.local.api.debug.IECDebugContextRegistry
            public final void prepare() {
            }

            @Override // com.bytedance.android.ec.local.api.debug.IECDebugContextRegistry
            public final IECDebugContext register(Context context, Fragment fragment, ECDebugScene scene) {
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(fragment, "fragment");
                Intrinsics.checkNotNullParameter(scene, "scene");
                return null;
            }

            @Override // com.bytedance.android.ec.local.api.debug.IECDebugContextRegistry
            public final IECDebugContext register(Context context, ECDebugScene scene) {
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(scene, "scene");
                return null;
            }

            @Override // com.bytedance.android.ec.local.api.debug.IECDebugContextRegistry
            public final boolean unregister(Context context) {
                Intrinsics.checkNotNullParameter(context, "context");
                return false;
            }

            @Override // com.bytedance.android.ec.local.api.debug.IECDebugContextRegistry
            public final boolean unregister(Fragment fragment) {
                Intrinsics.checkNotNullParameter(fragment, "fragment");
                return false;
            }

            @Override // com.bytedance.android.ec.local.api.debug.IECDebugContextRegistry
            public final boolean unregister(Lifecycle lifecycle) {
                Intrinsics.checkNotNullParameter(lifecycle, "lifecycle");
                return false;
            }
        } : iECDebugContextRegistryDebugContextRegistry;
    }
}
