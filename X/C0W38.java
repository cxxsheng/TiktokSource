package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0W38, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0W38 {

    @SerializedName("turn_on")
    public final C0W37 LIZ;

    @SerializedName("turn_off")
    public final C0W39 LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0W38)) {
            return false;
        }
        C0W38 c0w38 = (C0W38) obj;
        return Intrinsics.areEqual(this.LIZ, c0w38.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0w38.LIZIZ);
    }

    public final int hashCode() {
        C0W37 c0w37 = this.LIZ;
        int iHashCode = (c0w37 == null ? 0 : c0w37.hashCode()) * 31;
        C0W39 c0w39 = this.LIZIZ;
        return iHashCode + (c0w39 != null ? c0w39.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PrivateAccountSwitchDialogTextConfig(turnOnConfig=");
        sb.append(this.LIZ);
        sb.append(", turnOffConfig=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final C0W39 LIZ() {
        return this.LIZIZ;
    }

    public final C0W37 LIZIZ() {
        return this.LIZ;
    }

    public C0W38() {
        this(new C0W37("开启私密账号？", "开启后陌生人无法找到你，你的名片和作品不会被推荐。你的作品只有粉丝可见，他人关注你需要向你申请。", "创建新账号", "确定开启", "再想想", "继续"), new C0W39("关闭私密账号？", "关闭后任何人都能查看你的作品，关注你无须申请。请注意：待处理的关注申请会直接通过。", "再想想", "确认关闭"));
    }

    public C0W38(C0W37 c0w37, C0W39 c0w39) {
        this.LIZ = c0w37;
        this.LIZIZ = c0w39;
    }
}
