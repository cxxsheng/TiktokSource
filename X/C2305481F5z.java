package X;

import com.bytedance.salamander.anniex.RedirectException;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1F5z, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2305481F5z {
    public String LIZ;
    public int LIZIZ;
    public String LIZJ;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C2305481F5z(String str) {
        this(str, RedirectException.NO_ERROR, "");
        RedirectException.Companion.getClass();
    }

    public C2305481F5z(String str, int i, String errorMsg) {
        Intrinsics.checkNotNullParameter(errorMsg, "errorMsg");
        this.LIZJ = "";
        this.LIZ = str;
        this.LIZIZ = i;
        this.LIZJ = errorMsg;
    }
}
