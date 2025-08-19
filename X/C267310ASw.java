package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ASw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C267310ASw {

    @SerializedName("chat_content")
    public final String LIZ;

    @SerializedName("color")
    public final String LIZIZ;

    public final Object[] LIZJ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C267310ASw) {
            return CheckNpe.checkEqual(((C267310ASw) obj).LIZJ(), LIZJ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZJ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("KtvOrderSongSuccessMethod$Params:%s,%s", LIZJ());
    }

    public final String LIZ() {
        return this.LIZ;
    }

    public final String LIZIZ() {
        return this.LIZIZ;
    }

    public C267310ASw(String chatContent, String color) {
        Intrinsics.checkNotNullParameter(chatContent, "chatContent");
        Intrinsics.checkNotNullParameter(color, "color");
        this.LIZ = chatContent;
        this.LIZIZ = color;
    }
}
