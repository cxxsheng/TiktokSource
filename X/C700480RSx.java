package X;

import com.ss.android.ugc.effectmanager.effect.model.Effect;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0RSx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C700480RSx {
    public static Effect LIZ;
    public static boolean LIZIZ;
    public static int LIZJ;
    public static final C700500RSz LIZLLL = new C700500RSz();
    public static final C700490RSy LJ = new C700490RSy();

    public static void LIZ(List list, Function1 isHorizontal, Function1 isVertical) {
        Intrinsics.checkNotNullParameter(isHorizontal, "isHorizontal");
        Intrinsics.checkNotNullParameter(isVertical, "isVertical");
        if (list == null) {
            return;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            Effect effect = (Effect) it.next();
            if (((Boolean) isHorizontal.invoke(effect)).booleanValue()) {
                C700490RSy c700490RSy = LJ;
                Intrinsics.checkNotNullParameter(effect, "effect");
                c700490RSy.LIZ = effect;
            } else if (((Boolean) isVertical.invoke(effect)).booleanValue()) {
                C700500RSz c700500RSz = LIZLLL;
                Intrinsics.checkNotNullParameter(effect, "effect");
                c700500RSz.LIZ = effect;
                LIZ = effect;
            }
        }
    }
}
