package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.sticker.model.NewFaceStickerBean;
import java.util.List;

/* renamed from: X.0kub, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1341780kub {

    @SerializedName("sticker_list")
    public List<NewFaceStickerBean> LIZ;

    @SerializedName("cursor")
    public int LIZIZ;

    @SerializedName("has_more")
    public int LIZJ;

    public final int LIZ() {
        return this.LIZIZ;
    }

    public final List<NewFaceStickerBean> LIZIZ() {
        return this.LIZ;
    }

    public final boolean LIZJ() {
        if (this.LIZJ == 1) {
            return true;
        }
        return false;
    }

    public final void LIZLLL(int i) {
        this.LIZIZ = i;
    }

    public final void LJ(boolean z) {
        this.LIZJ = z ? 1 : 0;
    }

    public final void LJFF(List<NewFaceStickerBean> list) {
        this.LIZ = list;
    }
}
