package androidx.activity.result.contract;

import X.C1781740wMD;
import android.content.Intent;
import androidx.activity.ComponentActivity;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes46.dex */
public abstract class ActivityResultContract<I, O> {
    public abstract Intent LIZ(ComponentActivity componentActivity, Object obj);

    public C1781740wMD LIZIZ(ComponentActivity context, Object obj) {
        Intrinsics.checkNotNullParameter(context, "context");
        return null;
    }

    public abstract O LIZJ(int i, Intent intent);
}
