package com.bytedance.android.live.ai.api.engine;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public final class InferModelInfo {
    public final String LIZ;
    public final String LIZIZ;
    public final int LIZJ;
    public final String LIZLLL;
    public final String LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof InferModelInfo)) {
            return false;
        }
        InferModelInfo inferModelInfo = (InferModelInfo) obj;
        return Intrinsics.areEqual(this.LIZ, inferModelInfo.LIZ) && Intrinsics.areEqual(this.LIZIZ, inferModelInfo.LIZIZ) && this.LIZJ == inferModelInfo.LIZJ && Intrinsics.areEqual(this.LIZLLL, inferModelInfo.LIZLLL) && Intrinsics.areEqual(this.LJ, inferModelInfo.LJ);
    }

    public final int hashCode() {
        int iHashCode = ((((this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode()) * 31) + this.LIZJ) * 31;
        String str = this.LIZLLL;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LJ;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("InferModelInfo(name=");
        sb.append(this.LIZ);
        sb.append(", version=");
        sb.append(this.LIZIZ);
        sb.append(", engineType=");
        sb.append(this.LIZJ);
        sb.append(", modelGroup=");
        sb.append(this.LIZLLL);
        sb.append(", originModelPath=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getOriginModelPath() {
        return this.LJ;
    }

    public InferModelInfo(String name, String version, int i, String str, String str2) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(version, "version");
        this.LIZ = name;
        this.LIZIZ = version;
        this.LIZJ = i;
        this.LIZLLL = str;
        this.LJ = str2;
    }
}
