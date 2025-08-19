package com.bytedance.android.ec.model.live.ligo;

import androidx.lifecycle.LifecycleEventObserver;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes43.dex */
public final class DynamicRegionModel {
    public final DynamicRegionIdentifier LIZ;
    public final DynamicRegion LIZIZ;
    public final LifecycleEventObserver LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DynamicRegionModel)) {
            return false;
        }
        DynamicRegionModel dynamicRegionModel = (DynamicRegionModel) obj;
        return Intrinsics.areEqual(this.LIZ, dynamicRegionModel.LIZ) && Intrinsics.areEqual(this.LIZIZ, dynamicRegionModel.LIZIZ) && Intrinsics.areEqual(this.LIZJ, dynamicRegionModel.LIZJ);
    }

    public final int hashCode() {
        int iHashCode = ((this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode()) * 31;
        LifecycleEventObserver lifecycleEventObserver = this.LIZJ;
        return iHashCode + (lifecycleEventObserver == null ? 0 : lifecycleEventObserver.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DynamicRegionModel(identifier=");
        sb.append(this.LIZ);
        sb.append(", model=");
        sb.append(this.LIZIZ);
        sb.append(", lifecycleEventObserver=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final DynamicRegionIdentifier getIdentifier() {
        return this.LIZ;
    }

    public final LifecycleEventObserver getLifecycleEventObserver() {
        return this.LIZJ;
    }

    public final DynamicRegion getModel() {
        return this.LIZIZ;
    }

    public DynamicRegionModel(DynamicRegionIdentifier identifier, DynamicRegion model, LifecycleEventObserver lifecycleEventObserver) {
        Intrinsics.checkNotNullParameter(identifier, "identifier");
        Intrinsics.checkNotNullParameter(model, "model");
        this.LIZ = identifier;
        this.LIZIZ = model;
        this.LIZJ = lifecycleEventObserver;
    }

    public static DynamicRegionModel copy$default(DynamicRegionModel dynamicRegionModel, DynamicRegionIdentifier identifier, DynamicRegion model, LifecycleEventObserver lifecycleEventObserver, int i, Object obj) {
        if ((i & 1) != 0) {
            identifier = dynamicRegionModel.LIZ;
        }
        if ((i & 2) != 0) {
            model = dynamicRegionModel.LIZIZ;
        }
        if ((i & 4) != 0) {
            lifecycleEventObserver = dynamicRegionModel.LIZJ;
        }
        dynamicRegionModel.getClass();
        Intrinsics.checkNotNullParameter(identifier, "identifier");
        Intrinsics.checkNotNullParameter(model, "model");
        return new DynamicRegionModel(identifier, model, lifecycleEventObserver);
    }
}
