package X;

import android.app.Activity;
import android.content.Context;
import com.bytedance.objectcontainer.ObjectContainer;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0QRC, reason: invalid class name */
/* loaded from: classes9.dex */
public final class C0QRC {
    public static final /* synthetic */ int LIZ = 0;

    public static final String LIZ(int i, ObjectContainer objectContainer) {
        String string = ((Context) objectContainer.LJII(null, Activity.class)).getString(i);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }
}
