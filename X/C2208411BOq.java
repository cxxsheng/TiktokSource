package X;

import com.ss.android.ugc.aweme.homepage.config.TabsPage;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1BOq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2208411BOq {
    public final String LIZ;
    public final String LIZIZ;
    public final int LIZJ;
    public final String LIZLLL;
    public final String LJ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, Integer.valueOf(this.LIZJ), this.LIZLLL, this.LJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C2208411BOq) {
            return CheckNpe.checkEqual(((C2208411BOq) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("TabsPageData:%s,%s,%s,%s,%s", LIZ());
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C2208411BOq(TabsPage tabsPage) {
        this(tabsPage.getId(), tabsPage.getTitle(), tabsPage.getType(), tabsPage.getEventType(), tabsPage.getEnterFrom());
        Intrinsics.checkNotNullParameter(tabsPage, "tabsPage");
    }

    public C2208411BOq(String id, String title, int i, String eventType, String enterFrom) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        this.LIZ = id;
        this.LIZIZ = title;
        this.LIZJ = i;
        this.LIZLLL = eventType;
        this.LJ = enterFrom;
    }
}
