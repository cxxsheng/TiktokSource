package X;

import O.O;
import androidx.collection.RenamedArrayMap;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.locallife.model.response.Required;
import com.bytedance.locallife.model.response.exceptions.ApiServerException;
import com.bytedance.locallife.model.response.exceptions.JSONParseException;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonParseException;
import com.google.gson.JsonSyntaxException;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ExecutionException;

/* renamed from: X.0jau, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public abstract class AbstractC1291130jau {
    public static final Object LOCK = new Object();
    public static final Map<Class<?>, List<Field>> REQUIRED_MAP = Collections.synchronizedMap(new RenamedArrayMap());

    /* JADX WARN: Multi-variable type inference failed */
    public <T> T checkValid() {
        Class<?> cls = getClass();
        initRequiredFieldMap(cls);
        List<Field> list = REQUIRED_MAP.get(cls);
        int size = list.size();
        for (int i = 0; i < size; i++) {
            try {
                Field field = list.get(i);
                if (field.get(this) == null) {
                    new StringBuilder();
                    throw new JsonSyntaxException(O.C("Unexpected null value in ", cls.getName(), ", required field: ", field.getName()));
                }
            } catch (IllegalAccessException e) {
                CatcherTrace.reportThrowable(e, "c.b.lo.mo.res4.mod27", "chval", "java/lang/IllegalAccessException", ProfileManager.VERSION);
                throw new AssertionError();
            }
        }
        return this;
    }

    public static RuntimeException getCompatibleException(ExecutionException executionException) throws Throwable {
        Throwable cause = executionException.getCause();
        if (cause instanceof ApiServerException) {
            return (RuntimeException) cause;
        }
        if (cause instanceof JsonParseException) {
            return new JSONParseException(cause);
        }
        throw cause;
    }

    public static void initRequiredFieldMap(Class<?> cls) {
        if (REQUIRED_MAP.get(cls) == null) {
            synchronized (LOCK) {
                Field[] declaredFields = cls.getDeclaredFields();
                ArrayList arrayList = new ArrayList(declaredFields.length);
                for (Field field : declaredFields) {
                    if (field.getAnnotation(Required.class) != null) {
                        field.setAccessible(true);
                        arrayList.add(field);
                    }
                }
                REQUIRED_MAP.put(cls, Collections.unmodifiableList(arrayList));
            }
        }
    }
}
