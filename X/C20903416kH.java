package X;

import com.bytedance.android.live.revlink.impl.model.BizType;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16kH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C20903416kH {
    public static final boolean LIZ(AbstractC20956016sl abstractC20956016sl) {
        Intrinsics.checkNotNullParameter(abstractC20956016sl, "<this>");
        if (C20864816e3.LIZ()) {
            if (abstractC20956016sl.LIZJ != BizType.PK.ordinal() && abstractC20956016sl.LIZJ != BizType.OpenGame.ordinal()) {
                return false;
            }
        } else if (abstractC20956016sl.LIZIZ != 1) {
            return false;
        }
        return true;
    }
}
