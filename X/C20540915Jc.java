package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.15Jc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20540915Jc {

    @SerializedName(MiPushMessage.KEY_CONTENT)
    public final String LIZ;

    @SerializedName("highlight")
    public final String LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C20540915Jc)) {
            return false;
        }
        C20540915Jc c20540915Jc = (C20540915Jc) obj;
        return Intrinsics.areEqual(this.LIZ, c20540915Jc.LIZ) && Intrinsics.areEqual(this.LIZIZ, c20540915Jc.LIZIZ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("IMMessageTopPushGuideOptV3Config(content=");
        sb.append(this.LIZ);
        sb.append(", highContent=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZ;
    }

    public final String LIZIZ() {
        return this.LIZIZ;
    }

    public C20540915Jc() {
        this("当前无法接收朋友的消息通知 去设置 ", "去设置");
    }

    public C20540915Jc(String str, String str2) {
        this.LIZ = str;
        this.LIZIZ = str2;
    }
}
