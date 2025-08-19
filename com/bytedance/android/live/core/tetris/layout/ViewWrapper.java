package com.bytedance.android.live.core.tetris.layout;

import android.view.View;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public final class ViewWrapper {
    public final View LIZ;
    public ViewState LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof ViewWrapper) {
            return CheckNpe.checkEqual(((ViewWrapper) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ViewWrapper:%s,%s", LIZ());
    }

    public final View getView() {
        return this.LIZ;
    }

    public final ViewState getViewState() {
        return this.LIZIZ;
    }

    public final void setViewState(ViewState viewState) {
        Intrinsics.checkNotNullParameter(viewState, "<set-?>");
        this.LIZIZ = viewState;
    }

    public ViewWrapper(View view, ViewState viewState) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(viewState, "viewState");
        this.LIZ = view;
        this.LIZIZ = viewState;
    }
}
