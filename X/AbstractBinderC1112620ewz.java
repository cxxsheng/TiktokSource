package X;

import android.content.Intent;
import android.os.Binder;
import com.ss.android.ugc.cut_reportor_interface.ICutReporter;
import com.ss.android.ugc.cut_ui.IBinderWrapper;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ewz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public abstract class AbstractBinderC1112620ewz extends Binder implements ICutReporter {
    public static final /* synthetic */ int a = 0;

    public final void LIZ(Intent intent) {
        Intrinsics.checkNotNullParameter(intent, "intent");
        intent.putExtra("reporter", new IBinderWrapper(this));
    }
}
