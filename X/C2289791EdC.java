package X;

import com.ss.android.ugc.aweme.basicmodule.shark.impl.dsl.layout.flex.FlexItem;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1EdC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public final class C2289791EdC {
    public static final /* synthetic */ int LIZ = 0;

    @JvmStatic
    public static final int LIZ(FlexItem flexItem, boolean z) {
        Intrinsics.checkNotNullParameter(flexItem, "flexItem");
        if (z) {
            return flexItem.getMarginRight();
        }
        return flexItem.getMarginBottom();
    }

    @JvmStatic
    public static final int LIZIZ(FlexItem flexItem, boolean z) {
        Intrinsics.checkNotNullParameter(flexItem, "flexItem");
        if (z) {
            return flexItem.getMarginLeft();
        }
        return flexItem.getMarginTop();
    }

    @JvmStatic
    public static final boolean LIZJ(int i, int i2, C2289631Ecw flexLine) {
        Intrinsics.checkNotNullParameter(flexLine, "flexLine");
        if (i == i2 - 1 && flexLine.LJII - flexLine.LJIIIIZZ != 0) {
            return true;
        }
        return false;
    }
}
