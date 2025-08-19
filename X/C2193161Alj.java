package X;

import com.ss.android.ugc.aweme.dsp.MDPageKey;
import java.util.HashMap;
import java.util.Stack;

/* renamed from: X.1Alj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2193161Alj {
    public static final Stack<MDPageKey> LIZ = new Stack<>();

    static {
        new HashMap();
    }

    public static MDPageKey LIZ() {
        Stack<MDPageKey> stack = LIZ;
        if (stack.isEmpty()) {
            return null;
        }
        return stack.peek();
    }
}
