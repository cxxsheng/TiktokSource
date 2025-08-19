package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;

/* renamed from: X.0etT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1110440etT extends C1110340etJ {

    @SerializedName("shortcut_id")
    public final String LJ = "";

    @SerializedName("shortcut_icon_url")
    public final String LJFF = "";

    @SerializedName("shortcut_label")
    public final String LJI = "";

    @SerializedName("shortcut_schema")
    public final String LJII = "";

    @SerializedName("install_page_url_for_ios")
    public final String LJIIIIZZ = "";

    public final String LJIIIIZZ() {
        return this.LJFF;
    }

    public final String LJIIIZ() {
        return this.LJ;
    }

    public final String LJIIJ() {
        return this.LJI;
    }

    public final String LJIIJJI() {
        return this.LJII;
    }

    @Override // X.C1110340etJ
    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ShortcutDesktopInstallData(shortcutId=");
        sb.append(this.LJ);
        sb.append(", shortcutIconUrl=");
        sb.append(this.LJFF);
        sb.append(", shortcutLabel=");
        sb.append(this.LJI);
        sb.append(", shortcutSchema=");
        sb.append(this.LJII);
        sb.append(", installPageUrlForIos=");
        sb.append(this.LJIIIIZZ);
        sb.append(") ");
        sb.append(super.toString());
        return StringBuilderCache.release(sb);
    }
}
