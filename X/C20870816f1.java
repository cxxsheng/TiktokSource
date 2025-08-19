package X;

import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.memoryx.StringBuilderCache;
import com.xiaomi.mipush.sdk.Constants;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16f1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C20870816f1 {
    public final IBaseUser LIZ;
    public final String LIZIZ;

    public final String LIZ() {
        return this.LIZ.getIdString();
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("InviteeUser{");
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("user=");
        sb2.append(this.LIZ);
        sb.append(StringBuilderCache.release(sb2));
        sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("panelType=");
        sb3.append(this.LIZIZ);
        sb.append(StringBuilderCache.release(sb3));
        sb.append("}");
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    public C20870816f1(IBaseUser user, String str) {
        Intrinsics.checkNotNullParameter(user, "user");
        this.LIZ = user;
        this.LIZIZ = str;
    }
}
