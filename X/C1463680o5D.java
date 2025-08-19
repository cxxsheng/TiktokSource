package X;

import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.google.gson.annotations.SerializedName;

@ProtoMessage("webcast.api.room.LiveSenarioMessage")
/* renamed from: X.0o5D, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1463680o5D {

    @SerializedName("enable_live_audio")
    public boolean LIZ;

    @SerializedName("enable_live_third_party")
    public boolean LIZIZ;

    @SerializedName("enable_live_screenshot")
    public boolean LIZJ;

    @SerializedName("toast")
    public C1463650o5A LIZLLL;

    public C1463680o5D() {
    }

    public final int hashCode() {
        return super.hashCode();
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C1463680o5D)) {
            return false;
        }
        C1463680o5D c1463680o5D = (C1463680o5D) obj;
        if (this.LIZ != c1463680o5D.LIZ || this.LIZIZ != c1463680o5D.LIZIZ || this.LIZJ != c1463680o5D.LIZJ) {
            return false;
        }
        return true;
    }

    public C1463680o5D(boolean z, boolean z2, boolean z3) {
        this.LIZ = z;
        this.LIZIZ = z2;
        this.LIZJ = z3;
    }
}
