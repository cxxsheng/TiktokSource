package X;

import com.ss.android.ugc.aweme.tools.draft.database.tables.base.BaseTableEntity;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0TSf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C751260TSf {
    public final Map<Object, BaseTableEntity> LIZ;

    public C751260TSf(Class<?>... tableClazzArr) throws IllegalAccessException, InstantiationException {
        Intrinsics.checkNotNullParameter(tableClazzArr, "tableClazzArr");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Class<?> cls : tableClazzArr) {
            if (BaseTableEntity.class.isAssignableFrom(cls)) {
                Object objNewInstance = cls.newInstance();
                Intrinsics.checkNotNull(objNewInstance, "null cannot be cast to non-null type com.ss.android.ugc.aweme.tools.draft.database.tables.base.BaseTableEntity");
                linkedHashMap.put(cls, objNewInstance);
            }
        }
        this.LIZ = linkedHashMap;
    }
}
