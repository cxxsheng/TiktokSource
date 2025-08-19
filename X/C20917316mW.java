package X;

import com.bytedance.android.livesdk.link.model.IBattleSkinConfig;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16mW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C20917316mW {
    public final long LIZ;
    public final IBattleSkinConfig LIZIZ;

    public C20917316mW() {
        this(0);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C20917316mW)) {
            return false;
        }
        C20917316mW c20917316mW = (C20917316mW) obj;
        return this.LIZ == c20917316mW.LIZ && Intrinsics.areEqual(this.LIZIZ, c20917316mW.LIZIZ);
    }

    public final int hashCode() {
        long j = this.LIZ;
        int i = ((int) (j ^ (j >>> 32))) * 31;
        IBattleSkinConfig iBattleSkinConfig = this.LIZIZ;
        return i + (iBattleSkinConfig == null ? 0 : iBattleSkinConfig.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CompatSkinConfig(skinType=");
        sb.append(this.LIZ);
        sb.append(", skinConfig=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public /* synthetic */ C20917316mW(int i) {
        this(0L, null);
    }

    public C20917316mW(long j, IBattleSkinConfig iBattleSkinConfig) {
        this.LIZ = j;
        this.LIZIZ = iBattleSkinConfig;
    }
}
