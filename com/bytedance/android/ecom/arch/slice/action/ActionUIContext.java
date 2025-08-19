package com.bytedance.android.ecom.arch.slice.action;

import android.view.View;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* loaded from: classes53.dex */
public final class ActionUIContext {
    public final View LIZ;
    public final Map<String, Object> LIZIZ;
    public final Map<String, Object> LIZJ;

    public ActionUIContext() {
        throw null;
    }

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof ActionUIContext) {
            return CheckNpe.checkEqual(((ActionUIContext) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ActionUIContext:%s,%s,%s", LIZ());
    }

    public final Map<String, Object> getExtraTrackParams() {
        return this.LIZIZ;
    }

    public final Map<String, Object> getExtraUiParam() {
        return this.LIZJ;
    }

    public final View getView() {
        return this.LIZ;
    }

    static {
        new Object() { // from class: X.0CQA
        };
    }

    public ActionUIContext(View view, Map map, Map map2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        map2 = (i & 4) != 0 ? new HashMap() : map2;
        this.LIZ = view;
        this.LIZIZ = map;
        this.LIZJ = map2;
    }
}
