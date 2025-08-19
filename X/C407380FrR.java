package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Objects;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0FrR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C407380FrR {

    @SerializedName("list")
    public final List<String> LIZ;

    public final List<String> LIZ() {
        return this.LIZ;
    }

    public C407380FrR() {
        this(CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"com.ss.android.ugc.aweme.contact.ui.ContactPermissionRouteActivity", "com.ss.android.socialbase.appdownloader.view.DownloadTaskDeleteActivity"}));
    }

    public final int hashCode() {
        return Objects.hash(this.LIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("DuxBlackListConfig:%s", this.LIZ);
    }

    public C407380FrR(List<String> list) {
        Intrinsics.checkNotNullParameter(list, "list");
        this.LIZ = list;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C407380FrR)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C407380FrR) obj).LIZ}, new Object[]{this.LIZ});
    }
}
