package X;

import com.coremedia.iso.boxes.MetaBox;
import com.google.gson.annotations.SerializedName;
import com.ss.android.excitingvideo.model.AdMeta;
import java.util.List;

/* renamed from: X.18wG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21487318wG {

    @SerializedName("data")
    public C21486618w9 LIZ;

    @SerializedName(MetaBox.TYPE)
    public List<AdMeta> LIZIZ;

    public final C21486618w9 LIZ() {
        return this.LIZ;
    }

    public final AdMeta LIZIZ() {
        List<AdMeta> list = this.LIZIZ;
        if (list != null) {
            return list.get(0);
        }
        return null;
    }
}
