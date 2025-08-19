package X;

import com.ss.android.ugc.effectmanager.effect.model.Effect;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0RSo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C700390RSo {
    public static final /* synthetic */ int LIZ = 0;

    public static String LIZ(int i, Effect effect) {
        Intrinsics.checkNotNullParameter(effect, "effect");
        C0CXF c0cxfLIZJ = C700440RSt.LIZJ(effect);
        if (c0cxfLIZJ == null) {
            return "";
        }
        String strLIZJ = c0cxfLIZJ.LIZJ();
        if (!Intrinsics.areEqual("picture_in_picture", strLIZJ) && !Intrinsics.areEqual("green_screen", strLIZJ)) {
            if (c0cxfLIZJ.LIZLLL().size() <= i) {
                return "";
            }
            return c0cxfLIZJ.LIZLLL().get(i);
        }
        return c0cxfLIZJ.LIZLLL().get(0);
    }
}
