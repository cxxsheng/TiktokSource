package com.bytedance.android.ec.common.api.abilities;

import android.view.View;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class EnterCartRequired {
    public final String LIZ;
    public final View LIZIZ;
    public final String LIZJ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof EnterCartRequired) {
            return CheckNpe.checkEqual(((EnterCartRequired) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("EnterCartRequired:%s,%s,%s", LIZ());
    }

    public final String getBtmId() {
        return this.LIZJ;
    }

    public final String getCartUrl() {
        return this.LIZ;
    }

    public final View getView() {
        return this.LIZIZ;
    }

    public EnterCartRequired(String cartUrl, View view, String btmId) {
        Intrinsics.checkNotNullParameter(cartUrl, "cartUrl");
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(btmId, "btmId");
        this.LIZ = cartUrl;
        this.LIZIZ = view;
        this.LIZJ = btmId;
    }
}
