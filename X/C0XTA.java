package X;

import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.services.NitaOptAB;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0XTA, reason: invalid class name */
/* loaded from: classes14.dex */
public final class C0XTA {
    public final String LIZ;
    public final String LIZIZ;
    public final Bitmap LIZJ;
    public final Drawable LIZLLL;
    public final boolean LJ;
    public final String LJFF;
    public final C0XTF LJI;

    /* JADX WARN: Multi-variable type inference failed */
    public C0XTA() {
        this(null, 0 == true ? 1 : 0, 0 == true ? 1 : 0, 0 == true ? 1 : 0, 0 == true ? 1 : 0, NitaOptAB.OPEN_ALL);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0XTA)) {
            return false;
        }
        C0XTA c0xta = (C0XTA) obj;
        return Intrinsics.areEqual(this.LIZ, c0xta.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0xta.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c0xta.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c0xta.LIZLLL) && this.LJ == c0xta.LJ && Intrinsics.areEqual(this.LJFF, c0xta.LJFF) && Intrinsics.areEqual(this.LJI, c0xta.LJI);
    }

    public final int hashCode() {
        int iHashCode = ((this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode()) * 31;
        Bitmap bitmap = this.LIZJ;
        int iHashCode2 = (iHashCode + (bitmap == null ? 0 : bitmap.hashCode())) * 31;
        Drawable drawable = this.LIZLLL;
        return ((((((iHashCode2 + (drawable != null ? drawable.hashCode() : 0)) * 31) + (this.LJ ? 1231 : 1237)) * 31) + this.LJFF.hashCode()) * 31) + this.LJI.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SideBarEntryAnimConfig(businessId=");
        sb.append(this.LIZ);
        sb.append(", itemId=");
        sb.append(this.LIZIZ);
        sb.append(", bitMap=");
        sb.append(this.LIZJ);
        sb.append(", drawable=");
        sb.append(this.LIZLLL);
        sb.append(", useCellBubble=");
        sb.append(this.LJ);
        sb.append(", cellBubbleContent=");
        sb.append(this.LJFF);
        sb.append(", animUiStyle=");
        sb.append(this.LJI);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C0XTA(String businessId, String itemId, Bitmap bitmap) {
        this(businessId, itemId, bitmap, null, true, "", C0XTD.LIZ);
        Intrinsics.checkNotNullParameter(businessId, "businessId");
        Intrinsics.checkNotNullParameter(itemId, "itemId");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ C0XTA(String str, String str2, Bitmap bitmap, String str3, C0XTE c0xte, int i) {
        boolean z;
        Bitmap bitmap2 = bitmap;
        C0XTF c0xtf = c0xte;
        String str4 = str2;
        String str5 = (i & 1) != 0 ? "" : str;
        str4 = (i & 2) != 0 ? "" : str4;
        bitmap2 = (i & 4) != 0 ? null : bitmap2;
        if ((i & 16) != 0) {
            z = true;
        } else {
            z = false;
        }
        this(str5, str4, bitmap2, null, z, (i & 32) == 0 ? str3 : "", (i & 64) != 0 ? C0XTD.LIZ : c0xtf);
    }

    public C0XTA(String businessId, String itemId, Bitmap bitmap, Drawable drawable, boolean z, String cellBubbleContent, C0XTF animUiStyle) {
        Intrinsics.checkNotNullParameter(businessId, "businessId");
        Intrinsics.checkNotNullParameter(itemId, "itemId");
        Intrinsics.checkNotNullParameter(cellBubbleContent, "cellBubbleContent");
        Intrinsics.checkNotNullParameter(animUiStyle, "animUiStyle");
        this.LIZ = businessId;
        this.LIZIZ = itemId;
        this.LIZJ = bitmap;
        this.LIZLLL = drawable;
        this.LJ = z;
        this.LJFF = cellBubbleContent;
        this.LJI = animUiStyle;
    }
}
