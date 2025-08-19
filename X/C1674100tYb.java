package X;

import android.text.TextUtils;
import com.ss.android.ugc.aweme.experiment.ViewPagerPrefetchOptAB;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0tYb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1674100tYb {
    public static final boolean LIZ(String scene) {
        String strLIZ;
        Intrinsics.checkNotNullParameter(scene, "scene");
        Lazy lazy = ViewPagerPrefetchOptAB.LIZIZ;
        if (TextUtils.isEmpty(((C1673870tYE) lazy.getValue()).LIZ()) || (strLIZ = ((C1673870tYE) lazy.getValue()).LIZ()) == null || !StringsKt__StringsKt.contains$default((CharSequence) strLIZ, (CharSequence) scene, false, 2, (Object) null)) {
            return false;
        }
        return true;
    }
}
