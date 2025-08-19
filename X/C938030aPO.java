package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0aPO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C938030aPO extends AbstractC2302801EyB {
    public final String LIZIZ;

    @Override // X.AbstractC2302801EyB
    public final boolean LIZ(JSONObject currentState) {
        Intrinsics.checkNotNullParameter(currentState, "currentState");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("illegal rule for ");
        sb.append(this.LIZIZ);
        String strRelease = StringBuilderCache.release(sb);
        strRelease.toString();
        throw new IllegalStateException(strRelease);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C938030aPO(int i, String msg) {
        super(i);
        Intrinsics.checkNotNullParameter(msg, "msg");
        this.LIZIZ = msg;
    }
}
