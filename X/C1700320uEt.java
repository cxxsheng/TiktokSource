package X;

import android.content.Context;
import android.text.TextUtils;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0uEt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1700320uEt {
    public static final /* synthetic */ int LIZJ = 0;
    public final boolean LIZ;
    public int LIZIZ;

    public C1700320uEt(boolean z) {
        this.LIZ = z;
    }

    public final boolean LIZ(Context context, String str) {
        int i;
        String canonicalName = null;
        if (!this.LIZ) {
            if (context != null) {
                canonicalName = context.getClass().getCanonicalName();
            }
            if (!Intrinsics.areEqual(canonicalName, "com.ss.android.ugc.aweme.main.MainActivity") && !TextUtils.equals(str, "general_search")) {
                return false;
            }
            return true;
        }
        if (this.LIZIZ == 0) {
            if (context != null) {
                canonicalName = context.getClass().getCanonicalName();
            }
            if (!Intrinsics.areEqual(canonicalName, "com.ss.android.ugc.aweme.main.MainActivity") && !TextUtils.equals(str, "general_search")) {
                i = 2;
            } else {
                i = 1;
            }
            this.LIZIZ = i;
        }
        if (this.LIZIZ != 1) {
            return false;
        }
        return true;
    }
}
