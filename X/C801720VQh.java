package X;

import android.text.TextUtils;
import android.util.Base64;
import com.bytedance.frameworks.core.encrypt.TTEncryptUtils;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.Constants;
import java.nio.charset.Charset;
import kotlin.TypeCastException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;

/* renamed from: X.0VQh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C801720VQh {

    @SerializedName("sec_user_id")
    public String LIZ;

    @SerializedName("user_name")
    public String LIZIZ;

    @SerializedName("user_avatar")
    public String LIZJ;

    @SerializedName("user_avatar_uri")
    public String LIZLLL;

    @SerializedName("user_session")
    public String LJ;

    @SerializedName("account_type")
    public int LJFF;

    @SerializedName(Constants.APP_ID)
    public int LJI;

    @SerializedName("account_online")
    public int LJII;

    @SerializedName("from_install_id")
    public String LJIIIIZZ;

    @SerializedName("account_extra")
    public String LJIIIZ;

    @SerializedName("error_msg")
    public String LJIIJ;

    @SerializedName("is_key_mode")
    public Boolean LJIIJJI;

    public C801720VQh() {
    }

    public final void LIZ(String str) {
        this.LJIIIZ = str;
    }

    public final void LIZIZ(int i) {
        this.LJFF = i;
    }

    public final void LIZJ(int i) {
        this.LJI = i;
    }

    public final void LIZLLL(String str) {
        this.LJIIJ = str;
    }

    public final void LJ(String str) {
        this.LJIIIIZZ = str;
    }

    public final void LJFF(Boolean bool) {
        this.LJIIJJI = bool;
    }

    public final void LJI(int i) {
        this.LJII = i;
    }

    public final void LJII(String str) {
        this.LIZ = str;
    }

    public final void LJIIIIZZ(String str) {
        this.LIZJ = str;
    }

    public final void LJIIIZ(String str) {
        this.LIZIZ = str;
    }

    public C801720VQh(String str) {
        this.LJIIJ = str;
    }

    public final void LJIIJ(String str) {
        if (!TextUtils.isEmpty(str)) {
            if (str == null) {
                Intrinsics.throwNpe();
            }
            Charset charset = Charsets.UTF_8;
            if (str != null) {
                byte[] bytes = str.getBytes(charset);
                Intrinsics.checkExpressionValueIsNotNull(bytes, "(this as java.lang.String).getBytes(charset)");
                byte[] bytes2 = str.getBytes(charset);
                Intrinsics.checkExpressionValueIsNotNull(bytes2, "(this as java.lang.String).getBytes(charset)");
                this.LJ = Base64.encodeToString(TTEncryptUtils.encrypt(bytes, bytes2.length), 2);
                return;
            }
            throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
        }
    }
}
