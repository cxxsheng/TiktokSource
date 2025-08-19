package X;

import android.view.View;
import android.view.ViewGroup;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Cfo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C323730Cfo {
    public static final C327710CmE LIZ(View view) {
        C327710CmE c327710CmE;
        Intrinsics.checkNotNullParameter(view, "<this>");
        Object tag = view.getTag(R.id.s9q);
        if ((tag instanceof C327710CmE) && (c327710CmE = (C327710CmE) tag) != null) {
            return c327710CmE;
        }
        Object parent = view.getParent();
        if (!(parent instanceof ViewGroup)) {
            return null;
        }
        return LIZ((View) parent);
    }
}
