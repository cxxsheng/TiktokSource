package X;

import android.graphics.Rect;
import com.ss.android.ugc.aweme.im.service.service.ActionType;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0yEe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1853930yEe {
    public final ActionType LIZ;
    public final int LIZIZ;
    public final String LIZJ;
    public final Rect LIZLLL;
    public final String LJ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, Integer.valueOf(this.LIZIZ), this.LIZJ, this.LIZLLL, this.LJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1853930yEe) {
            return CheckNpe.checkEqual(((C1853930yEe) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ItemData:%s,%s,%s,%s,%s", LIZ());
    }

    public C1853930yEe(ActionType actionType, int i, String iconUrl, Rect iconPosition, String title) {
        Intrinsics.checkNotNullParameter(actionType, "actionType");
        Intrinsics.checkNotNullParameter(iconUrl, "iconUrl");
        Intrinsics.checkNotNullParameter(iconPosition, "iconPosition");
        Intrinsics.checkNotNullParameter(title, "title");
        this.LIZ = actionType;
        this.LIZIZ = i;
        this.LIZJ = iconUrl;
        this.LIZLLL = iconPosition;
        this.LJ = title;
    }
}
