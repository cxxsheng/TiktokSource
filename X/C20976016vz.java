package X;

import com.bytedance.android.live.revlink.impl.multianchor.ui.UILayout;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16vz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C20976016vz {
    public static final String LIZ(AbstractC20975316vs abstractC20975316vs) {
        Intrinsics.checkNotNullParameter(abstractC20975316vs, "<this>");
        if (abstractC20975316vs instanceof C20976216w1) {
            return ((C20976216w1) abstractC20975316vs).LJFF;
        }
        if (abstractC20975316vs instanceof C20975916vy) {
            return ((C20975916vy) abstractC20975316vs).LJFF;
        }
        if (abstractC20975316vs instanceof C20976116w0) {
            return ((C20976116w0) abstractC20975316vs).LJI;
        }
        return null;
    }

    public static final String LIZIZ(AbstractC20975316vs abstractC20975316vs) {
        Intrinsics.checkNotNullParameter(abstractC20975316vs, "<this>");
        if (abstractC20975316vs instanceof C20976216w1) {
            return ((C20976216w1) abstractC20975316vs).LJ;
        }
        if (abstractC20975316vs instanceof C20975916vy) {
            return ((C20975916vy) abstractC20975316vs).LJ;
        }
        if (abstractC20975316vs instanceof C20976116w0) {
            return ((C20976116w0) abstractC20975316vs).LJFF;
        }
        return null;
    }

    public static final UILayout LIZJ(AbstractC20975316vs abstractC20975316vs) {
        Intrinsics.checkNotNullParameter(abstractC20975316vs, "<this>");
        if (abstractC20975316vs instanceof C20976816w7) {
            return UILayout.Normal;
        }
        if (abstractC20975316vs instanceof C20975916vy) {
            return UILayout.Enlarge;
        }
        if (!(abstractC20975316vs instanceof C20976216w1) && !(abstractC20975316vs instanceof C20976116w0)) {
            return UILayout.Normal;
        }
        return UILayout.FULL;
    }
}
