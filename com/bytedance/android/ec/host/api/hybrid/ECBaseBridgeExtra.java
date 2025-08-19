package com.bytedance.android.ec.host.api.hybrid;

import android.view.View;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class ECBaseBridgeExtra {
    public final View LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof ECBaseBridgeExtra) && Intrinsics.areEqual(this.LIZ, ((ECBaseBridgeExtra) obj).LIZ);
    }

    public final int hashCode() {
        View view = this.LIZ;
        if (view == null) {
            return 0;
        }
        return view.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ECBaseBridgeExtra(hybridView=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final View getHybridView() {
        return this.LIZ;
    }

    public ECBaseBridgeExtra() {
        this(null);
    }

    public ECBaseBridgeExtra(View view) {
        this.LIZ = view;
    }
}
