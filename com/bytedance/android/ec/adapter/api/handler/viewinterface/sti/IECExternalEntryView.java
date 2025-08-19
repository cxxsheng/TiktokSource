package com.bytedance.android.ec.adapter.api.handler.viewinterface.sti;

import android.view.View;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public final class IECExternalEntryView {
    public final long displayDuration;
    public final View view;

    private Object[] getObjects() {
        return new Object[]{this.view, Long.valueOf(this.displayDuration)};
    }

    public final IECExternalEntryView copy(View view, long j) {
        Intrinsics.checkNotNullParameter(view, "view");
        return new IECExternalEntryView(view, j);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof IECExternalEntryView) {
            return CheckNpe.checkEqual(((IECExternalEntryView) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("IECExternalEntryView:%s,%s", getObjects());
    }

    public final long getDisplayDuration() {
        return this.displayDuration;
    }

    public final View getView() {
        return this.view;
    }

    public IECExternalEntryView(View view, long j) {
        Intrinsics.checkNotNullParameter(view, "view");
        this.view = view;
        this.displayDuration = j;
    }
}
