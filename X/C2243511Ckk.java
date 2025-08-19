package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.api.popview.IDynamicPopViewHandler;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Ckk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2243511Ckk {
    public final C2243471Ckg LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final int LIZLLL;
    public final IDynamicPopViewHandler LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2243511Ckk)) {
            return false;
        }
        C2243511Ckk c2243511Ckk = (C2243511Ckk) obj;
        return Intrinsics.areEqual(this.LIZ, c2243511Ckk.LIZ) && Intrinsics.areEqual(this.LIZIZ, c2243511Ckk.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c2243511Ckk.LIZJ) && this.LIZLLL == c2243511Ckk.LIZLLL && Intrinsics.areEqual(this.LJ, c2243511Ckk.LJ);
    }

    public final int hashCode() {
        int iHashCode = ((((((this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode()) * 31) + this.LIZJ.hashCode()) * 31) + this.LIZLLL) * 31;
        IDynamicPopViewHandler iDynamicPopViewHandler = this.LJ;
        return iHashCode + (iDynamicPopViewHandler == null ? 0 : iDynamicPopViewHandler.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DynamicPopViewWithTriggerConfig(originConfig=");
        sb.append(this.LIZ);
        sb.append(", componentId=");
        sb.append(this.LIZIZ);
        sb.append(", triggerIdentify=");
        sb.append(this.LIZJ);
        sb.append(", priority=");
        sb.append(this.LIZLLL);
        sb.append(", handler=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C2243511Ckk(C2243471Ckg originConfig, String componentId, String triggerIdentify, int i, IDynamicPopViewHandler iDynamicPopViewHandler) {
        Intrinsics.checkNotNullParameter(originConfig, "originConfig");
        Intrinsics.checkNotNullParameter(componentId, "componentId");
        Intrinsics.checkNotNullParameter(triggerIdentify, "triggerIdentify");
        this.LIZ = originConfig;
        this.LIZIZ = componentId;
        this.LIZJ = triggerIdentify;
        this.LIZLLL = i;
        this.LJ = iDynamicPopViewHandler;
    }
}
