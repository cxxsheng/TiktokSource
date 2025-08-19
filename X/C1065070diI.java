package X;

import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModel;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0diI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1065070diI {
    public static final <T extends ViewModel> T LIZ(C1069070dok c1069070dok, Class<T> modelClass, Fragment fragment) {
        Intrinsics.checkNotNullParameter(c1069070dok, "<this>");
        Intrinsics.checkNotNullParameter(modelClass, "modelClass");
        AbstractC1069060doj abstractC1069060doj = c1069070dok.l;
        if (abstractC1069060doj != null) {
            return (T) abstractC1069060doj.LIZJ(modelClass, fragment);
        }
        return null;
    }
}
