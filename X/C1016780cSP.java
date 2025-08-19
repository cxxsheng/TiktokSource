package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0cSP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1016780cSP {

    @SerializedName("edit_panel_title")
    public final AnonymousClass0344 LIZ;

    @SerializedName("edit_panel_confirm_text")
    public final AnonymousClass0344 LIZIZ;

    @SerializedName("bottom_tip_bubble_text")
    public final AnonymousClass0344 LIZJ;

    @SerializedName("top_tip_bubble_text")
    public final AnonymousClass0344 LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1016780cSP)) {
            return false;
        }
        C1016780cSP c1016780cSP = (C1016780cSP) obj;
        return Intrinsics.areEqual(this.LIZ, c1016780cSP.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1016780cSP.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1016780cSP.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1016780cSP.LIZLLL);
    }

    public final int hashCode() {
        AnonymousClass0344 anonymousClass0344 = this.LIZ;
        int iHashCode = (anonymousClass0344 == null ? 0 : anonymousClass0344.hashCode()) * 31;
        AnonymousClass0344 anonymousClass03442 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (anonymousClass03442 == null ? 0 : anonymousClass03442.hashCode())) * 31;
        AnonymousClass0344 anonymousClass03443 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (anonymousClass03443 == null ? 0 : anonymousClass03443.hashCode())) * 31;
        AnonymousClass0344 anonymousClass03444 = this.LIZLLL;
        return iHashCode3 + (anonymousClass03444 != null ? anonymousClass03444.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Bottom2UIConfig(editPanelTitle=");
        sb.append(this.LIZ);
        sb.append(", editPanelConfirmText=");
        sb.append(this.LIZIZ);
        sb.append(", bottomTipBubbleText=");
        sb.append(this.LIZJ);
        sb.append(", topTipBubbleText=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final AnonymousClass0344 LIZ() {
        return this.LIZJ;
    }

    public final AnonymousClass0344 LIZIZ() {
        return this.LIZIZ;
    }

    public final AnonymousClass0344 LIZJ() {
        return this.LIZ;
    }

    public final AnonymousClass0344 LIZLLL() {
        return this.LIZLLL;
    }

    public C1016780cSP() {
        this(null, null, null, null);
    }

    public C1016780cSP(AnonymousClass0344 anonymousClass0344, AnonymousClass0344 anonymousClass03442, AnonymousClass0344 anonymousClass03443, AnonymousClass0344 anonymousClass03444) {
        this.LIZ = anonymousClass0344;
        this.LIZIZ = anonymousClass03442;
        this.LIZJ = anonymousClass03443;
        this.LIZLLL = anonymousClass03444;
    }
}
