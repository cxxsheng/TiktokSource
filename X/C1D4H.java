package X;

import android.os.Bundle;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.familiar.service.FamiliarTabService;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1D4H, reason: invalid class name */
/* loaded from: classes44.dex */
public final class C1D4H {
    public static final boolean LIZJ() {
        return FamiliarTabService.INSTANCE.baseService().LLIZ(ActivityStack.getMainActivity());
    }

    public static final String LIZ(C1D4Z c1d4z) {
        String string;
        if (c1d4z == null || (string = c1d4z.LIZ().getString("component_id")) == null) {
            return "";
        }
        return string;
    }

    public static final String LIZIZ(C1D4Z c1d4z) {
        String string;
        if (c1d4z == null || (string = c1d4z.LIZ().getString("dot_type")) == null) {
            return "";
        }
        return string;
    }

    public static final void LJ(Bundle bundle, String id) {
        Intrinsics.checkNotNullParameter(bundle, "<this>");
        Intrinsics.checkNotNullParameter(id, "id");
        bundle.putString("component_id", id);
    }

    public static final void LIZLLL(Object obj, String msg) {
        Intrinsics.checkNotNullParameter(obj, "<this>");
        Intrinsics.checkNotNullParameter(msg, "msg");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(obj.getClass().getSimpleName());
        sb.append('-');
        sb.append(msg);
        C986103ma.LIZ("FTDUtils", StringBuilderCache.release(sb));
    }
}
