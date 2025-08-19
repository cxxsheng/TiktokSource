package X;

import com.ss.android.ugc.aweme.im.share.aweme.only.sharepanel.bean.ShareFunctionFontStyle;
import com.ss.android.ugc.aweme.im.share.aweme.only.sharepanel.bean.ShareFunctionStyle;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0eMS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1089970eMS {
    public final AbstractC1089880eMJ LIZ;
    public final ShareFunctionStyle LIZIZ;
    public final ShareFunctionFontStyle LIZJ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1089970eMS) {
            return CheckNpe.checkEqual(((C1089970eMS) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ShareFunctionData:%s,%s,%s", LIZ());
    }

    public /* synthetic */ C1089970eMS(AbstractC1089880eMJ abstractC1089880eMJ, ShareFunctionStyle shareFunctionStyle) {
        this(abstractC1089880eMJ, shareFunctionStyle, ShareFunctionFontStyle.NORMAL);
    }

    public C1089970eMS(AbstractC1089880eMJ shareFunction, ShareFunctionStyle shareFunctionStyle, ShareFunctionFontStyle fontStyle) {
        Intrinsics.checkNotNullParameter(shareFunction, "shareFunction");
        Intrinsics.checkNotNullParameter(shareFunctionStyle, "shareFunctionStyle");
        Intrinsics.checkNotNullParameter(fontStyle, "fontStyle");
        this.LIZ = shareFunction;
        this.LIZIZ = shareFunctionStyle;
        this.LIZJ = fontStyle;
    }
}
