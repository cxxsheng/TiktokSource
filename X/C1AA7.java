package X;

import com.bytedance.dux.text.DuxTextView;

/* renamed from: X.1AA7, reason: invalid class name */
/* loaded from: classes42.dex */
public final class C1AA7 {
    public static int LIZ(int i) {
        if (i < 0) {
            return 0;
        }
        Integer[] numArr = DuxTextView.g;
        if (i >= 20) {
            return 0;
        }
        return DuxTextView.g[i].intValue();
    }
}
