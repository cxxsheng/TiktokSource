package X;

import android.widget.RelativeLayout;
import com.bytedance.android.ad.sdk.api.IAppContextDepend;
import com.bytedance.sdk.adinnovation.loki.manager.AdInnovationContainerManager;
import com.ss.android.ugc.bytex.pthread.base.proxy.PthreadTimer;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.18bb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21359218bb {
    public final IAppContextDepend LIZ;
    public final InterfaceC1095180eUr LIZIZ;
    public final RelativeLayout LIZJ;
    public final InterfaceC21359618bf LIZLLL;
    public boolean LJ;
    public PthreadTimer LJFF;
    public AdInnovationContainerManager LJI;

    public C21359218bb(IAppContextDepend mContextDepend, InterfaceC1095180eUr mEventListener, RelativeLayout mContainerLayout, C21357818bN mListener) {
        Intrinsics.checkNotNullParameter(mContextDepend, "mContextDepend");
        Intrinsics.checkNotNullParameter(mEventListener, "mEventListener");
        Intrinsics.checkNotNullParameter(mContainerLayout, "mContainerLayout");
        Intrinsics.checkNotNullParameter(mListener, "mListener");
        this.LIZ = mContextDepend;
        this.LIZIZ = mEventListener;
        this.LIZJ = mContainerLayout;
        this.LIZLLL = mListener;
    }
}
