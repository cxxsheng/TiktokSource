package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.model.wechat.WeChatMiniAppInfo;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0qRl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1554540qRl {
    public final Function0<Unit> LIZ;
    public WeChatMiniAppInfo LIZIZ;
    public final boolean LIZJ;

    public C1554540qRl() {
        this(null);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1554540qRl)) {
            return false;
        }
        C1554540qRl c1554540qRl = (C1554540qRl) obj;
        return Intrinsics.areEqual(this.LIZ, c1554540qRl.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1554540qRl.LIZIZ) && this.LIZJ == c1554540qRl.LIZJ;
    }

    public final int hashCode() {
        Function0<Unit> function0 = this.LIZ;
        int iHashCode = (function0 == null ? 0 : function0.hashCode()) * 31;
        WeChatMiniAppInfo weChatMiniAppInfo = this.LIZIZ;
        return ((iHashCode + (weChatMiniAppInfo != null ? weChatMiniAppInfo.hashCode() : 0)) * 31) + (this.LIZJ ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("WechatData(fallbackFun=");
        sb.append(this.LIZ);
        sb.append(", weChatMiniAppInfo=");
        sb.append(this.LIZIZ);
        sb.append(", forbiddenJump=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1554540qRl(Object obj) {
        this.LIZ = null;
        this.LIZIZ = null;
        this.LIZJ = false;
    }
}
