package X;

import android.content.Context;
import com.bytedance.android.ec.core.legacy.StatusBarUtils;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Dsg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C357190Dsg {
    public final Map<String, Map<String, Object>> LIZ;

    public C357190Dsg(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        C357840Dtj.LIZLLL(Integer.valueOf(StatusBarUtils.getStatusBarHeight(context))).toString();
        this.LIZ = new LinkedHashMap();
    }
}
