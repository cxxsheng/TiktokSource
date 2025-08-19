package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;

/* renamed from: X.0f32, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1116370f32 extends C1116350f30 {

    @SerializedName("right_button_badge")
    public String LJIJI = "";

    @SerializedName("contents")
    public final List<C1129630fOQ> LJIJJ;

    public final List<C1129630fOQ> LJJ() {
        return this.LJIJJ;
    }

    public final String LJJI() {
        return this.LJIJI;
    }

    @Override // X.C1116350f30
    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("WidgetDesktopInstallData(title=");
        sb.append(LJIILJJIL());
        sb.append(", description=");
        sb.append(LIZ());
        sb.append(", rightButtonText=");
        sb.append(LJIIJ());
        sb.append("') ");
        sb.append(super.toString());
        return StringBuilderCache.release(sb);
    }

    public final void LJJIFFI(String str) {
        this.LJIJI = str;
    }
}
