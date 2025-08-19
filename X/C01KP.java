package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01KP, reason: invalid class name */
/* loaded from: classes.dex */
public final class C01KP {

    @SerializedName("foreverClose")
    public String LIZ;

    @SerializedName("setting")
    public List<Integer> LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C01KP)) {
            return false;
        }
        C01KP c01kp = (C01KP) obj;
        return Intrinsics.areEqual(this.LIZ, c01kp.LIZ) && Intrinsics.areEqual(this.LIZIZ, c01kp.LIZIZ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        List<Integer> list = this.LIZIZ;
        return iHashCode + (list != null ? list.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("IMStrangerAcceptTextConfig(foreverClose=");
        sb.append(this.LIZ);
        sb.append(", setting=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<Integer> LIZ() {
        return this.LIZIZ;
    }

    public C01KP() {
        this("永久关闭陌生人消息", CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{0, 3, 7, 30}));
    }

    public C01KP(String str, List<Integer> list) {
        this.LIZ = str;
        this.LIZIZ = list;
    }
}
