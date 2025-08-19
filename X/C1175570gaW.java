package X;

import androidx.fragment.app.DialogFragment;
import com.ss.android.ugc.aweme.search.common.ECSearchDialogFragment;
import java.lang.reflect.Field;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0gaW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1175570gaW {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(ECSearchDialogFragment obj, Object fieldValue, String fieldName) throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException {
        Intrinsics.checkNotNullParameter(obj, "obj");
        Intrinsics.checkNotNullParameter(fieldName, "fieldName");
        Intrinsics.checkNotNullParameter(fieldValue, "fieldValue");
        Field declaredField = DialogFragment.class.getDeclaredField(fieldName);
        declaredField.setAccessible(true);
        declaredField.set(obj, fieldValue);
    }
}
