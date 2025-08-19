package X;

import android.content.Context;
import com.bytedance.ies.ugc.aweme.tempo.api.IEngineDelegate;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0pdZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1523420pdZ {
    public final Context LIZ;
    public final IEngineDelegate LIZIZ;
    public final Object LIZJ;

    public C1523420pdZ(Context context, IEngineDelegate engineDelegateImpl) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(engineDelegateImpl, "engineDelegateImpl");
        this.LIZ = context;
        this.LIZIZ = engineDelegateImpl;
        this.LIZJ = engineDelegateImpl.create(context);
    }
}
