package X;

import android.content.Context;
import android.os.Bundle;
import java.util.List;
import kotlin.jvm.internal.ALambdaS59S0301000_10;

/* renamed from: X.0I3v, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C464640I3v {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(Context context, int i, List list, Bundle bundle) {
        if (i >= 0 && i < list.size()) {
            ((AbstractC464630I3u) list.get(i)).LIZIZ(context, new ALambdaS59S0301000_10(context, i, list, bundle, 0), new ALambdaS59S0301000_10(context, i, list, bundle, 1), bundle);
        }
    }
}
