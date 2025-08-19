package X;

import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0aFW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C931910aFW {

    @SerializedName("appointment_list")
    public List<C931890aFU> LIZ;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public String LIZIZ = "";

    @SerializedName("schema")
    public String LIZJ = "";

    public final List<C931890aFU> LIZ() {
        return this.LIZ;
    }

    public final String LIZIZ() {
        return this.LIZJ;
    }

    public final String LIZJ() {
        return this.LIZIZ;
    }

    public final void LIZLLL(List<C931890aFU> list) {
        this.LIZ = list;
    }

    public final void LJ(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.LIZJ = str;
    }

    public final void LJFF(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.LIZIZ = str;
    }
}
