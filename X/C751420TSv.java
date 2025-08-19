package X;

import com.ss.android.ugc.aweme.draft.model.AwemeDraft;
import com.ss.android.ugc.aweme.draft.model.SaveLocal;
import java.lang.reflect.Field;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0TSv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C751420TSv {
    public static final C751420TSv LIZ = new C751420TSv();
    public static final Set<String> LIZIZ = new LinkedHashSet();

    public final synchronized void LIZ() {
        if (!LIZIZ.isEmpty()) {
            return;
        }
        Field[] declaredFields = AwemeDraft.class.getDeclaredFields();
        Intrinsics.checkNotNullExpressionValue(declaredFields, "getDeclaredFields(...)");
        ArrayList arrayList = new ArrayList();
        for (Field field : declaredFields) {
            if (field.isAnnotationPresent(SaveLocal.class) && !Modifier.isStatic(field.getModifiers())) {
                arrayList.add(field);
            }
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            Field field2 = (Field) it.next();
            field2.setAccessible(true);
            SaveLocal saveLocal = (SaveLocal) field2.getAnnotation(SaveLocal.class);
            if (saveLocal == null) {
                LIZIZ.clear();
                return;
            } else {
                String strDbColumn = saveLocal.dbColumn();
                if (strDbColumn.length() > 0) {
                    LIZIZ.add(strDbColumn);
                }
            }
        }
    }
}
