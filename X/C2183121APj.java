package X;

import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1APj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2183121APj {
    public static final View LIZ(LinearLayoutManager linearLayoutManager, int i) {
        Intrinsics.checkNotNullParameter(linearLayoutManager, "<this>");
        return linearLayoutManager.findOneVisibleChild(0, i, false, true);
    }
}
