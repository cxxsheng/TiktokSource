package X;

import com.ss.android.ugc.aweme.im.abtest.ABCellViewHolderExpNormal;
import com.ss.android.ugc.aweme.im.abtest.ABCellViewHolderExpPrecise;

/* renamed from: X.0uVv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1710880uVv {
    public static final /* synthetic */ int LIZ = 0;

    public static boolean LIZ() {
        if (ABCellViewHolderExpPrecise.LIZIZ()) {
            if ((ABCellViewHolderExpPrecise.LIZ() & 32) == 32) {
                return true;
            }
            return false;
        }
        return ABCellViewHolderExpNormal.INSTANCE.isInflateOpt();
    }

    public static boolean LIZIZ() {
        if (ABCellViewHolderExpPrecise.LIZIZ()) {
            if ((ABCellViewHolderExpPrecise.LIZ() & 128) == 128) {
                return true;
            }
            return false;
        }
        return ABCellViewHolderExpNormal.INSTANCE.isLazyInteractOpt();
    }
}
