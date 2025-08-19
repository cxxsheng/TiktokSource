package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.commerce.sdk.tagdetail.model.CollectionInfo;
import com.ss.android.ugc.aweme.commerce.sdk.tagdetail.model.EcomTagStruct;
import com.xiaomi.mipush.sdk.MiPushMessage;

/* renamed from: X.15hW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20631515hW {

    @SerializedName("tag_detail")
    public final EcomTagStruct LIZ;

    @SerializedName("status_message")
    public final String LIZIZ;

    @SerializedName("status_code")
    public final Integer LIZJ;

    @SerializedName(MiPushMessage.KEY_EXTRA)
    public final C0EQB LIZLLL;

    @SerializedName("collection")
    public final CollectionInfo LJ;

    public final CollectionInfo LIZ() {
        return this.LJ;
    }

    public final C0EQB LIZIZ() {
        return this.LIZLLL;
    }

    public final String LIZJ() {
        return this.LIZIZ;
    }

    public final Integer LIZLLL() {
        return this.LIZJ;
    }

    public final EcomTagStruct LJ() {
        return this.LIZ;
    }
}
