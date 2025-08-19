package X;

import com.bytedance.kmp.live.bean.live_tab.LiveTabData;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0EvA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C384210EvA {
    public final LiveTabData LIZ;
    public final C384370EvQ LIZIZ;

    static {
        LiveTabData.Companion companion = LiveTabData.Companion;
    }

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C384210EvA) {
            return CheckNpe.checkEqual(((C384210EvA) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("RevisitResponseCache:%s,%s", LIZ());
    }

    public C384210EvA(LiveTabData data, C384370EvQ refreshInfo) {
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(refreshInfo, "refreshInfo");
        this.LIZ = data;
        this.LIZIZ = refreshInfo;
    }
}
