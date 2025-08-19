package X;

import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import com.ss.android.ugc.aweme.goldbooster_api.entrance.IOperatorGenerator;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0fl5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1143680fl5 {
    public static final C1143700fl7 LIZ;

    static {
        Object service = ServiceManager.get().getService(IOperatorGenerator.class);
        Intrinsics.checkNotNull(service, "null cannot be cast to non-null type com.ss.android.ugc.aweme.goldbooster.entrance.OperatorProxy");
        LIZ = (C1143700fl7) service;
    }
}
