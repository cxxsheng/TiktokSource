package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.sdk.core.UserRequestParam;
import com.ss.android.ugc.aweme.im.service.model.IMUser;

/* renamed from: X.0yDY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1853250yDY {
    public final String LIZ;
    public final String LIZIZ;
    public final IMUser LIZJ;
    public final UserRequestParam.Scene LIZLLL;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("uid: ");
        sb.append(this.LIZ);
        sb.append(" secUid: ");
        sb.append(this.LIZIZ);
        sb.append(" scene: ");
        sb.append(this.LIZLLL);
        return StringBuilderCache.release(sb);
    }

    public C1853250yDY(UserRequestParam.Scene scene, IMUser iMUser, String str, String str2) {
        this.LIZJ = iMUser;
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZLLL = scene;
    }
}
