package X;

import android.widget.TextView;
import com.ss.android.ugc.aweme.inspire.model.MaterialDetail;
import com.ss.android.ugc.aweme.sticker.model.NewFaceStickerBean;
import com.ss.android.ugc.aweme.tools.cutsamemv.model.TemplateResponseItem;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0wkq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1797010wkq {
    public final String LIZ;
    public final MaterialDetail LIZIZ;
    public final C424230GdW LIZJ;
    public final int LIZLLL;
    public final double LJ;
    public final boolean LJFF;
    public final String LJI;
    public String LJII;

    public final int hashCode() {
        int iHashCode = ((this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode()) * 31;
        C424230GdW c424230GdW = this.LIZJ;
        int iHashCode2 = (((iHashCode + (c424230GdW == null ? 0 : c424230GdW.hashCode())) * 31) + this.LIZLLL) * 31;
        long jDoubleToLongBits = Double.doubleToLongBits(this.LJ);
        return ((((((iHashCode2 + ((int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32)))) * 31) + (this.LJFF ? 1231 : 1237)) * 31) + this.LJI.hashCode()) * 31) + this.LJII.hashCode();
    }

    public final String toString() {
        String str;
        Long lValueOf;
        CharSequence text;
        String str2;
        TextView textView;
        StringBuilder sb = new StringBuilder("VideoItem(id=");
        sb.append(this.LIZ);
        sb.append(", materialType = ");
        sb.append(this.LIZIZ.getType());
        sb.append(", effectId=");
        NewFaceStickerBean effect = this.LIZIZ.getEffect();
        String title = null;
        if (effect != null) {
            str = effect.id;
        } else {
            str = null;
        }
        sb.append(str);
        sb.append(", templateId = ");
        TemplateResponseItem template = this.LIZIZ.getTemplate();
        if (template != null) {
            lValueOf = Long.valueOf(template.getId());
        } else {
            lValueOf = null;
        }
        sb.append(lValueOf);
        sb.append(", holder.titleText = ");
        C424230GdW c424230GdW = this.LIZJ;
        if (c424230GdW != null && (textView = c424230GdW.d) != null) {
            text = textView.getText();
        } else {
            text = null;
        }
        sb.append((Object) text);
        sb.append(", data.title = ");
        NewFaceStickerBean effect2 = this.LIZIZ.getEffect();
        if (effect2 != null && (str2 = effect2.name) != null) {
            title = str2;
        } else {
            TemplateResponseItem template2 = this.LIZIZ.getTemplate();
            if (template2 != null) {
                title = template2.getTitle();
            }
        }
        sb.append(title);
        sb.append(", holder.hashCode=");
        sb.append(System.identityHashCode(this.LIZJ));
        sb.append(",  position=");
        sb.append(this.LIZLLL);
        sb.append(", viewTop=");
        sb.append(this.LJ);
        sb.append(", isLeftColumn=");
        sb.append(this.LJFF);
        sb.append(", surfaceTextureId='");
        sb.append(this.LJI);
        sb.append(" )");
        return sb.toString();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1797010wkq)) {
            return false;
        }
        C1797010wkq c1797010wkq = (C1797010wkq) obj;
        if (Intrinsics.areEqual(this.LIZ, c1797010wkq.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1797010wkq.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1797010wkq.LIZJ) && this.LIZLLL == c1797010wkq.LIZLLL && this.LJFF == c1797010wkq.LJFF && Intrinsics.areEqual(this.LJI, c1797010wkq.LJI)) {
            return true;
        }
        return false;
    }

    public C1797010wkq(String id, MaterialDetail data, C424230GdW c424230GdW, int i, double d, boolean z, String surfaceTextureId, String triggerMethod) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(surfaceTextureId, "surfaceTextureId");
        Intrinsics.checkNotNullParameter(triggerMethod, "triggerMethod");
        this.LIZ = id;
        this.LIZIZ = data;
        this.LIZJ = c424230GdW;
        this.LIZLLL = i;
        this.LJ = d;
        this.LJFF = z;
        this.LJI = surfaceTextureId;
        this.LJII = triggerMethod;
    }
}
