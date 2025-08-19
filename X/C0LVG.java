package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.im.sdk.chat.model.FileContent;
import java.util.List;

/* renamed from: X.0LVG, reason: invalid class name */
/* loaded from: classes6.dex */
public final class C0LVG extends C393520FOh {

    @SerializedName("file_list")
    public List<FileContent> LIZLLL;

    @SerializedName("has_more")
    public boolean LJ;

    @SerializedName("next_cursor")
    public long LJFF;

    public final List<FileContent> LJ() {
        return this.LIZLLL;
    }

    public final boolean LJFF() {
        return this.LJ;
    }

    public final long LJI() {
        return this.LJFF;
    }
}
