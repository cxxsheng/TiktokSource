package X;

import com.bytedance.ies.ugc.aweme.hangout.ab.HangoutDesktopWidgetAdaptiveLayoutAB;
import com.bytedance.ies.ugc.aweme.hangout.desktopguide.utils.HangoutWidgetDeviceUtils;
import com.example.ug.explore.api.widget.AppWidgetKey;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Eu4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C383530Eu4 extends AbstractC383540Eu5<C2016307oM> {
    public static final C383530Eu4 LIZLLL = new C383530Eu4();

    @Override // X.C0FG1
    public final String LIZJ() {
        return "adaptive_config";
    }

    @Override // X.C0FG1
    public final Object LIZ() {
        return HangoutDesktopWidgetAdaptiveLayoutAB.LIZ;
    }

    @Override // X.C0FG1
    public final Class<C2016307oM> LIZLLL() {
        return C2016307oM.class;
    }

    @Override // X.C0FG1
    public final Object LIZIZ() {
        return HangoutDesktopWidgetAdaptiveLayoutAB.LIZIZ.getValue();
    }

    public final C383550Eu6 LJI(AppWidgetKey appWidgetKey) {
        String strLIZJ;
        List<C383550Eu6> listLIZ = LJ().LIZ();
        Object obj = null;
        if (listLIZ == null) {
            return null;
        }
        Iterator<T> it = listLIZ.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            C383550Eu6 c383550Eu6 = (C383550Eu6) next;
            if (c383550Eu6 != null) {
                strLIZJ = c383550Eu6.LIZJ();
            } else {
                strLIZJ = null;
            }
            if (Intrinsics.areEqual(strLIZJ, appWidgetKey.getValue())) {
                obj = next;
                break;
            }
        }
        return (C383550Eu6) obj;
    }

    public final float LJFF(AppWidgetKey widgetKey) {
        Float fLIZ;
        Intrinsics.checkNotNullParameter(widgetKey, "widgetKey");
        C383550Eu6 c383550Eu6LJI = LJI(widgetKey);
        if (c383550Eu6LJI != null && (fLIZ = c383550Eu6LJI.LIZ()) != null && fLIZ.floatValue() > 0.0f) {
            return fLIZ.floatValue();
        }
        int i = C374860Eg5.LIZ[widgetKey.ordinal()];
        if (i != 1) {
            if (i == 2) {
                return 2.0f;
            }
            return 1.0f;
        }
        if (!HangoutWidgetDeviceUtils.LIZ()) {
            if (((Boolean) HangoutWidgetDeviceUtils.LIZLLL.getValue()).booleanValue()) {
                return 0.9f;
            }
            if (!((Boolean) HangoutWidgetDeviceUtils.LJ.getValue()).booleanValue() && !((Boolean) HangoutWidgetDeviceUtils.LJFF.getValue()).booleanValue()) {
                return 0.82f;
            }
            return 1.0f;
        }
        return 1.0f;
    }

    public final boolean LJII(AppWidgetKey widgetKey) {
        Integer numValueOf;
        Intrinsics.checkNotNullParameter(widgetKey, "widgetKey");
        C383550Eu6 c383550Eu6LJI = LJI(widgetKey);
        if (c383550Eu6LJI != null) {
            numValueOf = Integer.valueOf(c383550Eu6LJI.LIZIZ());
        } else {
            numValueOf = null;
        }
        if (numValueOf == null || numValueOf.intValue() != 1) {
            if (numValueOf != null && numValueOf.intValue() == 2) {
                return false;
            }
            int i = C374860Eg5.LIZ[widgetKey.ordinal()];
            if (i != 1) {
                if (i != 2 && i != 3) {
                    return false;
                }
            } else if (!HangoutWidgetDeviceUtils.LIZ() && !((Boolean) HangoutWidgetDeviceUtils.LIZLLL.getValue()).booleanValue() && (((Boolean) HangoutWidgetDeviceUtils.LJ.getValue()).booleanValue() || ((Boolean) HangoutWidgetDeviceUtils.LJFF.getValue()).booleanValue() || ((Boolean) HangoutWidgetDeviceUtils.LIZIZ.getValue()).booleanValue())) {
                return false;
            }
        }
        return true;
    }
}
