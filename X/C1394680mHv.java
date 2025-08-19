package X;

import com.ss.android.ugc.effectmanager.effect.model.Effect;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0mHv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1394680mHv {
    @JvmStatic
    public static final boolean LIZIZ(Effect effect) {
        int i;
        Intrinsics.checkNotNullParameter(effect, "effect");
        List<String> requirements_sec = effect.getRequirements_sec();
        if (requirements_sec == null || requirements_sec.isEmpty()) {
            return false;
        }
        List<String> requirements = effect.getRequirements();
        if ((requirements instanceof Collection) && requirements.isEmpty()) {
            i = 0;
        } else {
            Iterator<T> it = requirements.iterator();
            i = 0;
            while (it.hasNext()) {
                if ((!StringsKt__StringsKt.isBlank((String) it.next())) && (i = i + 1) < 0) {
                    CollectionsKt__CollectionsKt.throwCountOverflow();
                }
            }
        }
        List<String> requirements_sec2 = effect.getRequirements_sec();
        if (requirements_sec2 != null) {
            if ((requirements_sec2 instanceof Collection) && requirements_sec2.isEmpty()) {
                return false;
            }
            Iterator<T> it2 = requirements_sec2.iterator();
            int i2 = 0;
            while (it2.hasNext()) {
                if ((!StringsKt__StringsKt.isBlank((String) it2.next())) && (i2 = i2 + 1) < 0) {
                    CollectionsKt__CollectionsKt.throwCountOverflow();
                }
            }
            if (i2 != 0 && i2 != i) {
                return true;
            }
            return false;
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0072  */
    @kotlin.jvm.JvmStatic
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.String[] LIZ(com.ss.android.ugc.effectmanager.effect.model.Effect r8, com.ss.ugc.effectplatform.bridge.jsonconverter.IJsonConverter r9, java.lang.Object r10) {
        /*
            Method dump skipped, instructions count: 268
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1394680mHv.LIZ(com.ss.android.ugc.effectmanager.effect.model.Effect, com.ss.ugc.effectplatform.bridge.jsonconverter.IJsonConverter, java.lang.Object):java.lang.String[]");
    }
}
