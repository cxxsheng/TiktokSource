package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.10Vx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19300210Vx {

    @SerializedName("remove_familiar_panel_title")
    public final String LIZ;

    @SerializedName("remove_familiar_panel_desc")
    public final String LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C19300210Vx)) {
            return false;
        }
        C19300210Vx c19300210Vx = (C19300210Vx) obj;
        return Intrinsics.areEqual(this.LIZ, c19300210Vx.LIZ) && Intrinsics.areEqual(this.LIZIZ, c19300210Vx.LIZIZ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RemoveFriendConfirmPanelSettings(title=");
        sb.append(this.LIZ);
        sb.append(", desc=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZIZ;
    }

    public final String LIZIZ() {
        return this.LIZ;
    }

    public C19300210Vx() {
        this("将 Ta 从朋友中移除", "移除后你不会在朋友页看到 Ta，Ta 不会收到通知。你可以继续在关注页查看 Ta 的内容，也可以在 Ta 的主页中重新添加为朋友。");
    }

    public C19300210Vx(String str, String str2) {
        this.LIZ = str;
        this.LIZIZ = str2;
    }
}
