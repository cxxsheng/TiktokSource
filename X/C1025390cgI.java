package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.ArrayList;
import java.util.Objects;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0cgI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1025390cgI {
    public static final C980560bVz LIZIZ = new Object() { // from class: X.0bVz
    };
    public static final ArrayList<String> LIZJ = CollectionsKt__CollectionsKt.arrayListOf("recommend", "follow", "study", "nearby", "nearby_groupbuy", "landscapeVideo", "ShareCommandActivity", "login", "splashAd", "detail", "others", "friend_moment");
    public final String LIZ;

    public final int hashCode() {
        return Objects.hash(this.LIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("PageInfo:%s", this.LIZ);
    }

    public C1025390cgI(String page) {
        Intrinsics.checkNotNullParameter(page, "page");
        this.LIZ = page;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1025390cgI)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C1025390cgI) obj).LIZ}, new Object[]{this.LIZ});
    }
}
