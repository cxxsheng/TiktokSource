package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.streak.fake.define.ContinueChatAction;

/* renamed from: X.0UcP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C780260UcP {
    public static final /* synthetic */ int LJ = 0;
    public final C20582415Zb LIZ;
    public final ContinueChatAction LIZIZ;
    public C780260UcP LIZJ;
    public C780260UcP LIZLLL;

    public final String toString() {
        Integer value;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("flameInfo:");
        sb.append(this.LIZ);
        sb.append(";continueChatAction:");
        ContinueChatAction continueChatAction = this.LIZIZ;
        if (continueChatAction != null) {
            value = continueChatAction.getValue();
        } else {
            value = null;
        }
        sb.append(value);
        return StringBuilderCache.release(sb);
    }

    public C780260UcP(C20582415Zb c20582415Zb, ContinueChatAction continueChatAction) {
        this.LIZ = c20582415Zb;
        this.LIZIZ = continueChatAction;
    }
}
