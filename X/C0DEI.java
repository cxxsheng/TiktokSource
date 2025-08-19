package X;

import android.content.Context;
import com.bytedance.android.ec.core.event.BaseMetricsEvent;
import java.util.HashSet;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0DEI, reason: invalid class name */
/* loaded from: classes53.dex */
public abstract class C0DEI {
    public final Context LIZ;
    public final HashSet<String> LIZIZ;

    public abstract void LIZ(BaseMetricsEvent baseMetricsEvent);

    public void LIZIZ() {
    }

    public String LIZJ() {
        return null;
    }

    public C0DEI(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.LIZ = context;
        this.LIZIZ = new HashSet<>();
    }
}
