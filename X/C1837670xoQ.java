package X;

import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0xoQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1837670xoQ {
    public static final /* synthetic */ int LIZ = 0;

    public static Object LIZ(Class clazz) {
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        return ServiceManager.get().getService(clazz);
    }
}
