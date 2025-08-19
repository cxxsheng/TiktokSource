package X;

import android.app.Activity;
import com.ss.android.ugc.aweme.account.model.SubAccountCallbackType;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0VKC, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0VKC {
    public final Activity LIZ;
    public Function2<? super SubAccountCallbackType, ? super Map<String, ? extends Object>, Unit> LIZIZ;
    public C0VKD LIZJ;

    public C0VKC(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.LIZ = activity;
        this.LIZJ = new C0VKD(0);
    }
}
