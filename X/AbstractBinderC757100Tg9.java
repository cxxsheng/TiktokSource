package X;

import android.app.Activity;
import android.content.Intent;
import android.os.Binder;
import com.ss.android.ugc.cut_ui.IBinderWrapper;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Tg9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public abstract class AbstractBinderC757100Tg9 extends Binder {
    public static final /* synthetic */ int a = 0;

    public abstract Intent LIZ(Activity activity, Intent intent);

    public final void LIZIZ(Intent intent) {
        Intrinsics.checkNotNullParameter(intent, "intent");
        intent.putExtra("result_receiver", new IBinderWrapper(this));
    }
}
