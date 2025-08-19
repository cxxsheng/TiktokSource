package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.11pK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19660711pK implements InterfaceC19663211pj {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final C19660611pJ LIZLLL;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ, this.LIZLLL};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C19660711pK) {
            return CheckNpe.checkEqual(((C19660711pK) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("GameTabInfo:%s,%s,%s,%s", LIZ());
    }

    @Override // X.InterfaceC19663211pj
    public final String getTabId() {
        return this.LIZ;
    }

    @Override // X.InterfaceC19663211pj
    public final String getTabName() {
        return this.LIZIZ;
    }

    public C19660711pK(String tabId, String tabName, String tabType, C19660611pJ bottomBar) {
        Intrinsics.checkNotNullParameter(tabId, "tabId");
        Intrinsics.checkNotNullParameter(tabName, "tabName");
        Intrinsics.checkNotNullParameter(tabType, "tabType");
        Intrinsics.checkNotNullParameter(bottomBar, "bottomBar");
        this.LIZ = tabId;
        this.LIZIZ = tabName;
        this.LIZJ = tabType;
        this.LIZLLL = bottomBar;
    }
}
