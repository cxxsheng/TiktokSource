package X;

import com.ss.android.ugc.aweme.dependence.beauty.BeautyLog;
import com.ss.android.ugc.aweme.tools.beauty.BeautyCategory;
import com.ss.android.ugc.aweme.tools.beauty.BeautyCategoryExtra;
import com.ss.android.ugc.aweme.tools.beauty.BeautyCategoryGender;
import com.ss.android.ugc.aweme.tools.beauty.env.BeautyContext;
import com.ss.android.ugc.aweme.tools.beauty.service.BeautyFilterConfig;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0mF5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1392920mF5 implements InterfaceC1392960mF9 {
    @Override // X.InterfaceC1392960mF9
    public final boolean LIZIZ(BeautyFilterConfig config, BeautyCategoryExtra extra) {
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(extra, "extra");
        return BeautyContext.INSTANCE.isCorrectRegion(extra);
    }

    @Override // X.InterfaceC1392960mF9
    public final boolean LIZ(BeautyFilterConfig config, BeautyCategoryExtra extra) {
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(extra, "extra");
        if (C1393170mFU.LJIIJJI(extra.getAbGroup()) != config.getAbGroup() && config.getAbGroup() != -1) {
            return false;
        }
        return true;
    }

    @Override // X.InterfaceC1392960mF9
    public final boolean LIZJ(BeautyFilterConfig config, List<BeautyCategory> beautyList) {
        Object next;
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6;
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(beautyList, "beautyList");
        Iterator<T> it = beautyList.iterator();
        do {
            next = null;
            if (!it.hasNext()) {
                break;
            }
            next = it.next();
        } while (!Intrinsics.areEqual(((BeautyCategory) next).getBeautyCategoryExtra().getPanelType(), BeautyCategoryGender.ALL.getFlag()));
        if (next != null) {
            z = true;
        } else {
            z = false;
        }
        Iterator<T> it2 = beautyList.iterator();
        while (true) {
            if (!it2.hasNext()) {
                break;
            }
            Object next2 = it2.next();
            if (Intrinsics.areEqual(((BeautyCategory) next2).getBeautyCategoryExtra().getPanelType(), BeautyCategoryGender.MALE.getFlag())) {
                if (next2 != null) {
                    z2 = true;
                }
            }
        }
        z2 = false;
        Iterator<T> it3 = beautyList.iterator();
        while (true) {
            if (!it3.hasNext()) {
                break;
            }
            Object next3 = it3.next();
            if (Intrinsics.areEqual(((BeautyCategory) next3).getBeautyCategoryExtra().getPanelType(), BeautyCategoryGender.FEMALE.getFlag())) {
                if (next3 != null) {
                    z3 = true;
                }
            }
        }
        z3 = false;
        Iterator<T> it4 = beautyList.iterator();
        while (true) {
            if (!it4.hasNext()) {
                break;
            }
            Object next4 = it4.next();
            if (LIZ(config, ((BeautyCategory) next4).getBeautyCategoryExtra())) {
                if (next4 != null) {
                    z4 = true;
                }
            }
        }
        z4 = false;
        Iterator<T> it5 = beautyList.iterator();
        while (true) {
            if (!it5.hasNext()) {
                break;
            }
            Object next5 = it5.next();
            if (LIZIZ(config, ((BeautyCategory) next5).getBeautyCategoryExtra())) {
                if (next5 != null) {
                    z5 = true;
                }
            }
        }
        z5 = false;
        if (z || (z2 && z3)) {
            z6 = true;
        } else {
            z6 = false;
        }
        BeautyLog.LIZ.getClass();
        BeautyLog.LIZIZ("LJT isPanelValid: validG:" + z6 + " all:" + z + " m:" + z2 + " f:" + z3 + " group:" + z4 + " region:" + z5);
        if ((!beautyList.isEmpty()) && z6 && z4 && z5) {
            return true;
        }
        return false;
    }
}
