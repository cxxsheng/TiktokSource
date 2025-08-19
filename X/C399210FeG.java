package X;

import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0FeG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C399210FeG {
    public final Message LIZ;
    public final SharePackage LIZIZ;
    public final BaseContent LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C399210FeG)) {
            return false;
        }
        C399210FeG c399210FeG = (C399210FeG) obj;
        return Intrinsics.areEqual(this.LIZ, c399210FeG.LIZ) && Intrinsics.areEqual(this.LIZIZ, c399210FeG.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c399210FeG.LIZJ);
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        SharePackage sharePackage = this.LIZIZ;
        int iHashCode2 = (iHashCode + (sharePackage == null ? 0 : sharePackage.hashCode())) * 31;
        BaseContent baseContent = this.LIZJ;
        return iHashCode2 + (baseContent != null ? baseContent.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MoleShareLuggage(message=");
        sb.append(this.LIZ);
        sb.append(", sharePackage=");
        sb.append(this.LIZIZ);
        sb.append(", content=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C399210FeG(Message message, SharePackage sharePackage, BaseContent baseContent) {
        Intrinsics.checkNotNullParameter(message, "message");
        this.LIZ = message;
        this.LIZIZ = sharePackage;
        this.LIZJ = baseContent;
    }
}
