package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.11p1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19658811p1 implements InterfaceC19663211pj {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C19658811p1) {
            return CheckNpe.checkEqual(((C19658811p1) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("NavTabInfo:%s,%s,%s", LIZ());
    }

    @Override // X.InterfaceC19663211pj
    public final String getTabId() {
        return this.LIZ;
    }

    @Override // X.InterfaceC19663211pj
    public final String getTabName() {
        return this.LIZIZ;
    }

    public C19658811p1(String tabId, String tabName, String tabType) {
        Intrinsics.checkNotNullParameter(tabId, "tabId");
        Intrinsics.checkNotNullParameter(tabName, "tabName");
        Intrinsics.checkNotNullParameter(tabType, "tabType");
        this.LIZ = tabId;
        this.LIZIZ = tabName;
        this.LIZJ = tabType;
    }
}
