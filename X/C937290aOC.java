package X;

import X.InterfaceC925640a5P;
import android.content.Context;
import com.ss.android.ugc.aweme.proxy.service.ILiveSDKService;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0aOC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C937290aOC<T extends InterfaceC925640a5P> {
    public final Context LIZ;
    public final T LIZIZ;

    public C937290aOC(Context context, ILiveSDKService service) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(service, "service");
        this.LIZ = context;
        this.LIZIZ = service;
    }
}
