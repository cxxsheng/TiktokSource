package X;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.Build;
import com.GlobalProxyLancet;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.foundation.IHostApp;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS861S0100000_30;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0oXk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1481370oXk {
    public final Context LIZ;
    public final Function0<Unit> LIZIZ;
    public AbstractBinderC454560HlL LIZJ;
    public final AtomicBoolean LIZLLL;
    public final Lazy LJ;

    public final void LIZ() {
        if (this.LIZLLL.get()) {
            return;
        }
        Context context = this.LIZ;
        Intent intent = new Intent();
        intent.setComponent(new ComponentName(context, ((IHostApp) ServiceManager.LJIIJ(IHostApp.class)).getRecordServiceName()));
        intent.putExtra("data", intent.getData());
        if (Build.VERSION.SDK_INT >= 26) {
            this.LIZ.startForegroundService(intent);
        } else {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_StartServiceLancet_startService(this.LIZ, intent);
        }
        this.LIZLLL.set(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_StartServiceLancet_bindService(this.LIZ, intent, (ServiceConnection) this.LJ.getValue(), 1));
    }

    public C1481370oXk(Context context, C1481390oXm record) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(record, "record");
        this.LIZ = context;
        this.LIZIZ = record;
        this.LIZLLL = new AtomicBoolean(false);
        this.LJ = LazyKt__LazyJVMKt.lazy(new ALambdaS861S0100000_30(this, 663));
    }
}
