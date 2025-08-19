package X;

import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;

/* renamed from: X.0Kj1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C529560Kj1 extends C529600Kj5 {

    @SerializedName("signature")
    public String LIZLLL;

    @SerializedName(MiPushMessage.KEY_CONTENT)
    public String LJ;

    @SerializedName("enable")
    public Boolean LJFF;

    public final String LIZLLL() {
        return this.LJ;
    }

    public final Boolean LJ() {
        return this.LJFF;
    }

    public final String LJFF() {
        return this.LIZLLL;
    }

    public final void LJI(String str) {
        this.LJ = str;
    }

    public final void LJII(Boolean bool) {
        this.LJFF = bool;
    }

    public final void LJIIIIZZ(String str) {
        this.LIZLLL = str;
    }
}
