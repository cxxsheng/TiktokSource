package com.bytedance.android.ec.common.api.abilities;

import android.content.Context;
import android.view.View;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class ECShareResources {
    public final Context LIZ;
    public final View LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof ECShareResources) {
            return CheckNpe.checkEqual(((ECShareResources) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ECShareResources:%s,%s", LIZ());
    }

    public final Context getContext() {
        return this.LIZ;
    }

    public final View getView() {
        return this.LIZIZ;
    }

    public ECShareResources(Context context, View view) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(view, "view");
        this.LIZ = context;
        this.LIZIZ = view;
    }
}
