package X;

import com.ss.android.ugc.aweme.c2page.common.newarchitecture.card.base.C2Section;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;

/* renamed from: X.1BAV, reason: invalid class name */
/* loaded from: classes42.dex */
public final class C1BAV {
    public static final void LIZ(KClass clazz, List list) {
        Intrinsics.checkNotNullParameter(list, "<this>");
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        for (Object obj : list) {
            if (Intrinsics.areEqual(Reflection.getOrCreateKotlinClass(obj.getClass()), clazz)) {
                list.remove(obj);
                return;
            }
        }
    }

    public static final <T extends C2Section> void LIZIZ(List<C2Section> list, KClass<T> clazz, C2Section section) {
        Intrinsics.checkNotNullParameter(list, "<this>");
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        Intrinsics.checkNotNullParameter(section, "section");
        for (Object obj : list) {
            if (Intrinsics.areEqual(Reflection.getOrCreateKotlinClass(obj.getClass()), clazz)) {
                list.set(list.indexOf(obj), section);
                return;
            }
        }
        list.add(section);
    }

    public static final <T extends AbstractC2204171B8i> void LIZJ(List<AbstractC2204171B8i> list, KClass<T> clazz, AbstractC2204171B8i presenter) {
        Intrinsics.checkNotNullParameter(list, "<this>");
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        Intrinsics.checkNotNullParameter(presenter, "presenter");
        for (Object obj : list) {
            if (Intrinsics.areEqual(Reflection.getOrCreateKotlinClass(obj.getClass()), clazz)) {
                list.set(list.indexOf(obj), presenter);
                return;
            }
        }
        list.add(presenter);
    }
}
