package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.01Fu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C345901Fu {

    @SerializedName("sync_firstjump_switch")
    public final boolean LIZ;

    @SerializedName("sync_timeout")
    public final long LIZIZ;

    @SerializedName("sync_white_list")
    public final List<String> LIZJ;

    public final Object[] LIZJ() {
        return new Object[]{Boolean.valueOf(this.LIZ), Long.valueOf(this.LIZIZ), this.LIZJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C345901Fu) {
            return CheckNpe.checkEqual(((C345901Fu) obj).LIZJ(), LIZJ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZJ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("SecLinkSwitchSettings$SeclinkSwitch:%s,%s,%s", LIZJ());
    }

    public final boolean LIZIZ() {
        return this.LIZ;
    }

    public final long LIZLLL() {
        return this.LIZIZ;
    }

    public C345901Fu() {
        this(false, 1000L, new ArrayList());
    }

    public final boolean LIZ(String str) {
        Object obj;
        if (str != null && str.length() != 0 && this.LIZ) {
            Iterator<T> it = this.LIZJ.iterator();
            while (true) {
                obj = null;
                if (!it.hasNext()) {
                    break;
                }
                Object next = it.next();
                if (StringsKt__StringsKt.contains$default((CharSequence) str, (CharSequence) next, false, 2, (Object) null)) {
                    obj = next;
                    break;
                }
            }
            CharSequence charSequence = (CharSequence) obj;
            if (charSequence == null || charSequence.length() == 0) {
                return true;
            }
            return false;
        }
        return false;
    }

    public C345901Fu(boolean z, long j, List<String> white_list) {
        Intrinsics.checkNotNullParameter(white_list, "white_list");
        this.LIZ = z;
        this.LIZIZ = j;
        this.LIZJ = white_list;
    }
}
