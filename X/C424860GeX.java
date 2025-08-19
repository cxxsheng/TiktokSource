package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.ugc.aweme.EditorInstancesShowType;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0GeX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C424860GeX {
    public final List<String> LIZ;
    public final EditorInstancesShowType LIZIZ;

    public C424860GeX() {
        this((EditorInstancesShowType) null, 3);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C424860GeX)) {
            return false;
        }
        C424860GeX c424860GeX = (C424860GeX) obj;
        return Intrinsics.areEqual(this.LIZ, c424860GeX.LIZ) && this.LIZIZ == c424860GeX.LIZIZ;
    }

    public final int hashCode() {
        List<String> list = this.LIZ;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        EditorInstancesShowType editorInstancesShowType = this.LIZIZ;
        return iHashCode + (editorInstancesShowType != null ? editorInstancesShowType.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("InfiniMediaExtraInfo(originVoicePathList=");
        sb.append(this.LIZ);
        sb.append(", showType=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public /* synthetic */ C424860GeX(EditorInstancesShowType editorInstancesShowType, int i) {
        this((List<String>) null, (i & 2) != 0 ? EditorInstancesShowType.INSTANCES_TO_SINGLE_VIDEO : editorInstancesShowType);
    }

    public C424860GeX(List<String> list, EditorInstancesShowType editorInstancesShowType) {
        this.LIZ = list;
        this.LIZIZ = editorInstancesShowType;
    }
}
