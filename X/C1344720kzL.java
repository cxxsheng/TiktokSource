package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.familiar.sticker.api.PromotePublishType;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.music.model.Music;
import com.ss.android.ugc.aweme.sticker.model.NewFaceStickerBean;
import java.util.List;

/* renamed from: X.0kzL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1344720kzL {

    @SerializedName("template_type")
    public final int LIZ = PromotePublishType.DEFAULT.getValue();

    @SerializedName("sticker_infos")
    public List<? extends NewFaceStickerBean> LIZIZ;

    @SerializedName("aweme_info")
    public Aweme LIZJ;

    @SerializedName("music_info")
    public Music LIZLLL;

    @SerializedName("coupon_info")
    public C1340210ks4 LJ;

    public final C1340210ks4 LIZ() {
        return this.LJ;
    }

    public final List<NewFaceStickerBean> LIZIZ() {
        return this.LIZIZ;
    }

    public final int LIZJ() {
        return this.LIZ;
    }
}
