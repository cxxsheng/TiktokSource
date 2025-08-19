package X;

import android.content.Context;
import android.os.Bundle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.foundation.IMiddleWareHostContext;
import com.bytedance.ies.sdk.widgets.DataCenter;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.070v, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C18358070v {
    public Context LIZ;
    public long LIZIZ;
    public String LIZJ;
    public DataCenter LIZLLL;
    public LifecycleOwner LJ;
    public Bundle LJFF;

    public C18358070v() {
        Context context = ((IMiddleWareHostContext) ServiceManager.LJIIJ(IMiddleWareHostContext.class)).context();
        Intrinsics.checkNotNullExpressionValue(context, "context(...)");
        this.LIZ = context;
        this.LIZJ = "0";
        this.LJFF = new Bundle();
    }
}
