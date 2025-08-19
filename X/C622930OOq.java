package X;

import com.bytedance.android.ec.model.response.ECBlockTagsDTO;
import com.bytedance.android.ec.model.response.ECRitTag;
import com.google.gson.annotations.SerializedName;
import java.util.List;

/* renamed from: X.0OOq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C622930OOq {

    @SerializedName("name")
    public String LIZ;

    @SerializedName("max_line")
    public long LIZIZ = 1;

    @SerializedName("tag")
    public List<ECRitTag> LIZJ;

    @SerializedName("block_tags")
    public ECBlockTagsDTO LIZLLL;

    public final ECBlockTagsDTO LIZ() {
        return this.LIZLLL;
    }

    public final long LIZIZ() {
        return this.LIZIZ;
    }

    public final String LIZJ() {
        return this.LIZ;
    }

    public final List<ECRitTag> LIZLLL() {
        return this.LIZJ;
    }

    public final void LJ(String str) {
        this.LIZ = str;
    }
}
