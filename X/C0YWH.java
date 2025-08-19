package X;

import android.content.Context;
import androidx.lifecycle.ViewModel;
import com.ss.android.ugc.aweme.metrics.DefaultExtraEventParam;
import java.util.HashMap;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0YWH, reason: invalid class name */
/* loaded from: classes15.dex */
public final class C0YWH extends ViewModel {
    public static final /* synthetic */ int b = 0;
    public final HashMap<String, String> a = new HashMap<>();

    @JvmStatic
    public static final DefaultExtraEventParam Zk1(Context context) {
        return C0YWG.LIZIZ(context);
    }

    public final void Yk1(String key, String value) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        this.a.put(key, value);
    }
}
