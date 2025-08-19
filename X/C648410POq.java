package X;

import com.bytedance.android.live.api.IImageModel;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0POq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C648410POq {
    public final String LIZ;
    public final int LIZIZ;
    public final List<IImageModel> LIZJ;

    public final int hashCode() {
        return (((this.LIZ.hashCode() * 31) + this.LIZIZ) * 31) + this.LIZJ.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ChorusUserInfoData(chorusNumStr='");
        sb.append(this.LIZ);
        sb.append("', chorusNum=");
        sb.append(this.LIZIZ);
        sb.append(", chorusUserAvatarList=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final boolean equals(Object obj) {
        Class<?> cls;
        if (this == obj) {
            return true;
        }
        if (obj != null) {
            cls = obj.getClass();
        } else {
            cls = null;
        }
        if (!Intrinsics.areEqual(C648410POq.class, cls)) {
            return false;
        }
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.bytedance.android.livesdk.ktvapi.model.ChorusUserInfoData");
        C648410POq c648410POq = (C648410POq) obj;
        if (Intrinsics.areEqual(this.LIZ, c648410POq.LIZ) && this.LIZIZ == c648410POq.LIZIZ && Intrinsics.areEqual(this.LIZJ, c648410POq.LIZJ)) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C648410POq(String chorusNumStr, int i, List<? extends IImageModel> chorusUserAvatarList) {
        Intrinsics.checkNotNullParameter(chorusNumStr, "chorusNumStr");
        Intrinsics.checkNotNullParameter(chorusUserAvatarList, "chorusUserAvatarList");
        this.LIZ = chorusNumStr;
        this.LIZIZ = i;
        this.LIZJ = chorusUserAvatarList;
    }
}
