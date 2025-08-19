package X;

import com.ss.android.ugc.effectmanager.effect.model.Effect;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0lON, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1360240lON {
    public static final boolean LIZ(Effect effect) {
        Intrinsics.checkNotNullParameter(effect, "<this>");
        String extra = effect.getExtra();
        if (extra == null || !StringsKt__StringsKt.contains$default((CharSequence) extra, (CharSequence) "__local__recent_use", false, 2, (Object) null)) {
            return false;
        }
        return true;
    }
}
