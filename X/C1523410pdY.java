package X;

import android.content.Context;
import com.bytedance.ies.ugc.aweme.tempo.api.IEngineDelegate;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0pdY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1523410pdY {
    public static boolean LIZ;

    public static C1523420pdZ LIZ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        IEngineDelegate iEngineDelegate = (IEngineDelegate) ServiceManager.get().getServiceForReal(IEngineDelegate.class);
        if (iEngineDelegate == null) {
            return null;
        }
        return new C1523420pdZ(context, iEngineDelegate);
    }
}
