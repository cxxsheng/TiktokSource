package X;

import com.ss.android.ugc.aweme.model.TextExtraStruct;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0dmu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1067930dmu {
    public static final boolean LIZ(TextExtraStruct textExtraStruct) {
        Intrinsics.checkNotNullParameter(textExtraStruct, "<this>");
        if (textExtraStruct.type == 1) {
            if (textExtraStruct.getSubtype() == 11 || textExtraStruct.getSubtype() == 12) {
                return true;
            }
            return false;
        }
        return false;
    }

    public static final boolean LIZIZ(TextExtraStruct textExtraStruct) {
        Intrinsics.checkNotNullParameter(textExtraStruct, "<this>");
        if (textExtraStruct.type == 1 && textExtraStruct.getSubtype() == 11) {
            return true;
        }
        return false;
    }
}
