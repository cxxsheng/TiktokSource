package com.bytedance.android.live.ai.api.engine;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public final class AlgorithmPackageInfo {
    public final String LIZ;
    public final String LIZIZ;
    public final List<InferModelInfo> LIZJ;

    /* JADX WARN: Illegal instructions before constructor call */
    public AlgorithmPackageInfo() {
        String str = null;
        this(str, str, 7);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AlgorithmPackageInfo)) {
            return false;
        }
        AlgorithmPackageInfo algorithmPackageInfo = (AlgorithmPackageInfo) obj;
        return Intrinsics.areEqual(this.LIZ, algorithmPackageInfo.LIZ) && Intrinsics.areEqual(this.LIZIZ, algorithmPackageInfo.LIZIZ) && Intrinsics.areEqual(this.LIZJ, algorithmPackageInfo.LIZJ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        List<InferModelInfo> list = this.LIZJ;
        return iHashCode2 + (list != null ? list.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AlgorithmPackageInfo(name=");
        sb.append(this.LIZ);
        sb.append(", version=");
        sb.append(this.LIZIZ);
        sb.append(", models=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<InferModelInfo> getModels() {
        return this.LIZJ;
    }

    public AlgorithmPackageInfo(String str, String str2, List<InferModelInfo> list) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = list;
    }

    public /* synthetic */ AlgorithmPackageInfo(String str, String str2, int i) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : str2, (List<InferModelInfo>) ((i & 4) != 0 ? CollectionsKt__CollectionsKt.emptyList() : null));
    }
}
