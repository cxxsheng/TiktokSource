package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.14ww, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes37.dex */
public final class C20472314ww {

    @SerializedName("token")
    public final String LIZ;

    @SerializedName("timer_component")
    public final C20486614zF LIZIZ;

    public final Object[] LIZIZ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C20472314ww) {
            return CheckNpe.checkEqual(((C20472314ww) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("LuckyTaskTimerConfig$TimerPendantModel:%s,%s", LIZIZ());
    }

    public final C20486614zF LIZ() {
        return this.LIZIZ;
    }

    public final String LIZJ() {
        return this.LIZ;
    }

    public C20472314ww(String str, C20486614zF c20486614zF) {
        this.LIZ = str;
        this.LIZIZ = c20486614zF;
    }
}
