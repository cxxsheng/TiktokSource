package X;

import androidx.core.view.MotionEventCompat;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.gamora.editor.toolbar.optimize.OptimizeEditSettingsList;
import com.ss.android.ugc.gamora.editor.toolbar.optimize.OptimizeEditToolbarLocalPosition;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0SDg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C721890SDg extends C721870SDe {
    @Override // X.C721870SDe, X.InterfaceC696430RDi
    public final int C4(C0RDW id) {
        Intrinsics.checkNotNullParameter(id, "id");
        if (!this.LIZ) {
            return LIZIZ(id);
        }
        List listLIZ = OptimizeEditSettingsList.LIZ();
        if (listLIZ != null && !listLIZ.isEmpty()) {
            String confName = id.getConfName();
            if (StringsKt__StringsKt.isBlank(confName)) {
                return LIZIZ(id);
            }
            int iIndexOf = listLIZ.indexOf(confName);
            if (iIndexOf == -1) {
                return LIZIZ(id);
            }
            return iIndexOf;
        }
        return LIZIZ(id);
    }

    public final int LIZIZ(C0RDW c0rdw) {
        if ((c0rdw instanceof OptimizeEditToolbarLocalPosition) && c0rdw != null) {
            switch (C721900SDh.LIZ[((OptimizeEditToolbarLocalPosition) c0rdw).ordinal()]) {
                case 1:
                    return 0;
                case 2:
                    return 1;
                case 3:
                    return 2;
                case 4:
                    return 3;
                case 5:
                    return 4;
                case 6:
                    return 5;
                case 7:
                    return 6;
                case 8:
                    return 8;
                case 9:
                    return 9;
                case 10:
                    return 10;
                case 11:
                    return 11;
                case 12:
                    return 12;
                case 13:
                    return 13;
                case 14:
                    return 14;
                case 15:
                    return 15;
                case 16:
                    return 17;
                case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                    return 18;
                case 18:
                    return 19;
                case 19:
                case 20:
                    return 20;
                case 21:
                    return 21;
                case MotionEventCompat.AXIS_GAS /* 22 */:
                    return 22;
                case MotionEventCompat.AXIS_BRAKE /* 23 */:
                    return 23;
                case 24:
                    return 24;
                case MotionEventCompat.AXIS_TILT /* 25 */:
                    return 25;
                case 26:
                    return 26;
                case GsonReflectExperiment.GSON_REDEX_CACHE_NEED /* 27 */:
                    return 27;
                case 28:
                    return 28;
                case 29:
                    return 29;
                case 30:
                    return 30;
                case 31:
                    return 31;
                case 32:
                    return 32;
                case MotionEventCompat.AXIS_GENERIC_2 /* 33 */:
                    return 33;
                case MotionEventCompat.AXIS_GENERIC_3 /* 34 */:
                    return 34;
                case MotionEventCompat.AXIS_GENERIC_4 /* 35 */:
                    return 35;
                case MotionEventCompat.AXIS_GENERIC_5 /* 36 */:
                    return 36;
                case MotionEventCompat.AXIS_GENERIC_6 /* 37 */:
                    return 38;
                case MotionEventCompat.AXIS_GENERIC_7 /* 38 */:
                    return 39;
                case MotionEventCompat.AXIS_GENERIC_8 /* 39 */:
                    return 40;
                case 40:
                    return 41;
                case MotionEventCompat.AXIS_GENERIC_10 /* 41 */:
                    return 42;
                case MotionEventCompat.AXIS_GENERIC_11 /* 42 */:
                    return 43;
                case MotionEventCompat.AXIS_GENERIC_12 /* 43 */:
                    return 44;
                case MotionEventCompat.AXIS_GENERIC_13 /* 44 */:
                    return 45;
                case MotionEventCompat.AXIS_GENERIC_14 /* 45 */:
                    return 46;
                case MotionEventCompat.AXIS_GENERIC_15 /* 46 */:
                    return 47;
                case MotionEventCompat.AXIS_GENERIC_16 /* 47 */:
                    return 48;
                case 48:
                    return 49;
                case 49:
                    return 50;
                case 50:
                    return 51;
                case 51:
                    return 52;
                case 52:
                    return 53;
                case 53:
                    return 54;
                default:
                    throw new NoWhenBranchMatchedException();
            }
        }
        return super.C4(c0rdw);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C721890SDg(ObjectContainer objectContainer, boolean z, Function1<? super C0RDW, Integer> function1) {
        super(objectContainer, z, function1);
        Intrinsics.checkNotNullParameter(objectContainer, "objectContainer");
    }
}
