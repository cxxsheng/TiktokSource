package X;

import android.text.TextUtils;
import com.bytedance.user.engagement.common.exception.DataInvalidException;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Hzu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C463590Hzu {
    public static final void LIZIZ(Object obj, String fieldName) throws DataInvalidException {
        Intrinsics.checkNotNullParameter(fieldName, "fieldName");
        if (obj != null) {
            return;
        }
        LIZJ(fieldName, "cur field value is null!");
        throw null;
    }

    public static final void LIZJ(String fieldName, String errorMsg) throws DataInvalidException {
        Intrinsics.checkNotNullParameter(fieldName, "fieldName");
        Intrinsics.checkNotNullParameter(errorMsg, "errorMsg");
        throw new DataInvalidException(fieldName, errorMsg);
    }

    public static final void LIZ(String fieldName, String str) throws DataInvalidException {
        Intrinsics.checkNotNullParameter(fieldName, "fieldName");
        if (!TextUtils.isEmpty(str)) {
            return;
        }
        LIZJ(fieldName, "cur string value is empty!");
        throw null;
    }
}
