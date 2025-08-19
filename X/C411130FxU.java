package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0FxU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C411130FxU implements InterfaceC19245210At {

    @SerializedName(MiPushMessage.KEY_TITLE)
    public final String LIZ;

    @SerializedName("icon")
    public final String LIZIZ;

    @SerializedName("filter_list")
    public final ArrayList<C891603Tr> LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C411130FxU)) {
            return false;
        }
        C411130FxU c411130FxU = (C411130FxU) obj;
        return Intrinsics.areEqual(this.LIZ, c411130FxU.LIZ) && Intrinsics.areEqual(this.LIZIZ, c411130FxU.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c411130FxU.LIZJ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        ArrayList<C891603Tr> arrayList = this.LIZJ;
        return iHashCode2 + (arrayList != null ? arrayList.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FilterHeader(title=");
        sb.append(this.LIZ);
        sb.append(", icon=");
        sb.append(this.LIZIZ);
        sb.append(", filterList=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final ArrayList<C891603Tr> LIZ() {
        return this.LIZJ;
    }

    @Override // X.InterfaceC19245210At
    public final String getIcon() {
        return this.LIZIZ;
    }

    @Override // X.InterfaceC19245210At
    public final String getTitle() {
        return this.LIZ;
    }

    public C411130FxU() {
        this(null, null, null);
    }

    public C411130FxU(String str, String str2, ArrayList<C891603Tr> arrayList) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = arrayList;
    }
}
