package X;

import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewApi;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ysj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1878780ysj {
    public final InfiniWindowsPreviewApi LIZ;
    public final C740290Su8 LIZIZ;
    public final LifecycleOwner LIZJ;
    public final InterfaceC725620SRp LIZLLL;
    public final FragmentActivity LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1878780ysj)) {
            return false;
        }
        C1878780ysj c1878780ysj = (C1878780ysj) obj;
        return Intrinsics.areEqual(this.LIZ, c1878780ysj.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1878780ysj.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1878780ysj.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1878780ysj.LIZLLL) && Intrinsics.areEqual(this.LJ, c1878780ysj.LJ);
    }

    public final int hashCode() {
        int iHashCode = ((((this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode()) * 31) + this.LIZJ.hashCode()) * 31;
        InterfaceC725620SRp interfaceC725620SRp = this.LIZLLL;
        return ((iHashCode + (interfaceC725620SRp == null ? 0 : interfaceC725620SRp.hashCode())) * 31) + this.LJ.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MusicBeatTaskConfig(previewApi=");
        sb.append(this.LIZ);
        sb.append(", packUUID=");
        sb.append(this.LIZIZ);
        sb.append(", lifecycleOwner=");
        sb.append(this.LIZJ);
        sb.append(", audioPlayApi=");
        sb.append(this.LIZLLL);
        sb.append(", activity=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1878780ysj(InfiniWindowsPreviewApi previewApi, C740290Su8 packUUID, LifecycleOwner lifecycleOwner, InterfaceC725620SRp interfaceC725620SRp, FragmentActivity activity) {
        Intrinsics.checkNotNullParameter(previewApi, "previewApi");
        Intrinsics.checkNotNullParameter(packUUID, "packUUID");
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.LIZ = previewApi;
        this.LIZIZ = packUUID;
        this.LIZJ = lifecycleOwner;
        this.LIZLLL = interfaceC725620SRp;
        this.LJ = activity;
    }
}
