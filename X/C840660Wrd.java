package X;

import com.bytedance.dux.selection.DuxSelectionPanelView;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Wrd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C840660Wrd {
    public final DuxSelectionPanelView.SelectionItemData LIZ;
    public final String LIZIZ;
    public final int LIZJ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, Integer.valueOf(this.LIZJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C840660Wrd) {
            return CheckNpe.checkEqual(((C840660Wrd) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("LPPTranslationSelectionPanelView$SelectionItemData:%s,%s,%s", LIZ());
    }

    public C840660Wrd(DuxSelectionPanelView.SelectionItemData selectionItemData, String subtitle, int i) {
        Intrinsics.checkNotNullParameter(selectionItemData, "selectionItemData");
        Intrinsics.checkNotNullParameter(subtitle, "subtitle");
        this.LIZ = selectionItemData;
        this.LIZIZ = subtitle;
        this.LIZJ = i;
    }
}
