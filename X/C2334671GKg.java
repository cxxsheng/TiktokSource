package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.openplatform.entity.PageInfo;

/* renamed from: X.1GKg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2334671GKg {

    @SerializedName("basic_scopes")
    public PageInfo LIZ;

    @SerializedName("medium_scopes")
    public PageInfo LIZIZ;

    @SerializedName("high_scopes")
    public PageInfo LIZJ;

    public final PageInfo LIZ() {
        return this.LIZ;
    }

    public final PageInfo LIZIZ() {
        return this.LIZJ;
    }

    public final PageInfo LIZJ() {
        return this.LIZIZ;
    }

    public final void LIZLLL(PageInfo pageInfo) {
        this.LIZIZ = pageInfo;
    }
}
