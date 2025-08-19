package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0axc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C959250axc {

    @SerializedName("panel_title_text")
    public final String LIZ;

    @SerializedName("privacy_setting_items_text")
    public final String LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C959250axc)) {
            return false;
        }
        C959250axc c959250axc = (C959250axc) obj;
        return Intrinsics.areEqual(this.LIZ, c959250axc.LIZ) && Intrinsics.areEqual(this.LIZIZ, c959250axc.LIZIZ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CopyPanelTextData(panelTitle=");
        sb.append(this.LIZ);
        sb.append(", privacySettingItemsText=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZ;
    }

    public final String LIZIZ() {
        return this.LIZIZ;
    }

    public C959250axc() {
        this(null, null);
    }

    public C959250axc(String str, String str2) {
        this.LIZ = str;
        this.LIZIZ = str2;
    }
}
