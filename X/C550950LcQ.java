package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import com.ss.android.ugc.gamora.editor.image.ui.SelectionItemMode;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0LcQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C550950LcQ {
    public final String LIZ;
    public final SelectionItemMode LIZIZ;
    public final int LIZJ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, Integer.valueOf(this.LIZJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C550950LcQ) {
            return CheckNpe.checkEqual(((C550950LcQ) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("SelectionData:%s,%s,%s", LIZ());
    }

    public C550950LcQ(String imgUrl, SelectionItemMode itemMode, int i) {
        Intrinsics.checkNotNullParameter(imgUrl, "imgUrl");
        Intrinsics.checkNotNullParameter(itemMode, "itemMode");
        this.LIZ = imgUrl;
        this.LIZIZ = itemMode;
        this.LIZJ = i;
    }
}
