package X;

import android.content.Context;
import com.bytedance.ies.cutsame.util.MediaUtil;
import com.bytedance.ies.nle.editor_jni.NLEPoint;
import com.bytedance.ies.nle.editor_jni.NLEStyClip;
import com.bytedance.ies.nle.editor_jni.NLEStyCrop;
import com.ss.android.ugc.cut_ui.ItemCrop;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0eUV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1094960eUV {
    public static final /* synthetic */ int LIZ = 0;

    public static float LIZJ(float f) {
        if (f < 0.0f) {
            return 0.0f;
        }
        if (f > 1.0f) {
            return 1.0f;
        }
        return f;
    }

    public static ItemCrop LIZ(NLEStyClip clip) {
        Intrinsics.checkNotNullParameter(clip, "clip");
        return new ItemCrop((clip.LIZJ().LIZIZ() * 0.5f) + 0.5f, ((-clip.LIZJ().LIZJ()) * 0.5f) + 0.5f, (clip.LIZLLL().LIZIZ() * 0.5f) + 0.5f, ((-clip.LIZLLL().LIZJ()) * 0.5f) + 0.5f);
    }

    public static NLEStyCrop LJ(ItemCrop itemCrop) {
        Intrinsics.checkNotNullParameter(itemCrop, "itemCrop");
        NLEStyCrop nLEStyCrop = new NLEStyCrop();
        nLEStyCrop.LJIIJ(itemCrop.a);
        nLEStyCrop.LJIILJJIL(itemCrop.b);
        nLEStyCrop.LJIIL(itemCrop.c);
        nLEStyCrop.LJIILLIIL(itemCrop.b);
        nLEStyCrop.LJIIIZ(itemCrop.a);
        nLEStyCrop.LJIILIIL(itemCrop.d);
        nLEStyCrop.LJIIJJI(itemCrop.c);
        nLEStyCrop.LJIILL(itemCrop.d);
        return nLEStyCrop;
    }

    public static NLEStyClip LIZLLL(ItemCrop itemCrop) {
        Intrinsics.checkNotNullParameter(itemCrop, "itemCrop");
        NLEStyClip nLEStyClip = new NLEStyClip();
        NLEPoint nLEPoint = new NLEPoint();
        float f = 2;
        nLEPoint.LIZLLL((itemCrop.a - 0.5f) * f);
        nLEPoint.LJ((0.5f - itemCrop.b) * f);
        nLEStyClip.LJI(nLEPoint);
        NLEPoint nLEPoint2 = new NLEPoint();
        nLEPoint2.LIZLLL((itemCrop.c - 0.5f) * f);
        nLEPoint2.LJ((0.5f - itemCrop.b) * f);
        nLEStyClip.LJIIIIZZ(nLEPoint2);
        NLEPoint nLEPoint3 = new NLEPoint();
        nLEPoint3.LIZLLL((itemCrop.a - 0.5f) * f);
        nLEPoint3.LJ((0.5f - itemCrop.d) * f);
        nLEStyClip.LJFF(nLEPoint3);
        NLEPoint nLEPoint4 = new NLEPoint();
        nLEPoint4.LIZLLL((itemCrop.c - 0.5f) * f);
        nLEPoint4.LJ((0.5f - itemCrop.d) * f);
        nLEStyClip.LJII(nLEPoint4);
        return nLEStyClip;
    }

    public static ItemCrop LIZIZ(Context context, ItemCrop oriCrop, String alignMode, String path, int i, int i2) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(oriCrop, "oriCrop");
        Intrinsics.checkNotNullParameter(alignMode, "alignMode");
        Intrinsics.checkNotNullParameter(path, "path");
        if (Intrinsics.areEqual("align_video", alignMode) && oriCrop.a == 0.0f && oriCrop.b == 0.0f) {
            float fMax = 1.0f;
            if (oriCrop.c == 1.0f && oriCrop.d == 1.0f) {
                C1097210eY8 c1097210eY8LIZ = MediaUtil.LIZ.LIZ(context, path);
                int i3 = c1097210eY8LIZ.LIZIZ;
                int i4 = c1097210eY8LIZ.LIZJ;
                int i5 = c1097210eY8LIZ.LIZLLL;
                if (i5 == 90 || i5 == 270) {
                    i4 = i3;
                    i3 = i4;
                }
                if (i3 > 0 && i4 > 0) {
                    fMax = Math.max(i / i3, i2 / i4);
                }
                float f = i3 * fMax;
                float f2 = i;
                float f3 = i4 * fMax;
                float f4 = i2;
                return new ItemCrop(LIZJ((((int) (f - f2)) * 0.5f) / f), LIZJ((((int) (f3 - f4)) * 0.5f) / f3), LIZJ((((int) (f2 + f)) * 0.5f) / f), LIZJ((((int) (f4 + f3)) * 0.5f) / f3));
            }
            return oriCrop;
        }
        return oriCrop;
    }
}
