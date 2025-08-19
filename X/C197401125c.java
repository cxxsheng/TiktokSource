package X;

import android.content.Intent;
import android.content.res.Configuration;
import android.os.Bundle;
import com.bytedance.android.gamecp.host_api.cloudgame.IXPlayApiForLive;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.gamecp.cloudgame_impl.model.ActivityLifecycleState;
import com.bytedance.gamecp.cloudgame_impl.providerv2.CGRuntimeProvider;
import com.bytedance.gamecp.cloudgame_impl.providerv2.base.CloudGameRuntimeProvider;
import com.bytedance.gamecp.cloudgame_impl.providerv2.monitor.CGCoreMonitor;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import org.json.JSONObject;

@CloudGameRuntimeProvider(isLazyInit = false, priority = -2147483646)
/* renamed from: X.125c, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C197401125c extends C123Y implements C0X5S {
    public boolean b;
    public ActivityLifecycleState c;

    @Override // X.C0X5S
    public final void LIZJ() {
    }

    @Override // X.C0X5S
    public final void LJ() {
        LJJJJZI(ActivityLifecycleState.ON_RESUME);
    }

    @Override // X.C0X5S
    public final void LJIIL() {
        LJJJJZI(ActivityLifecycleState.ON_START);
    }

    @Override // X.C0X5S
    public final void LJJIIZI() {
        LJJJJZI(ActivityLifecycleState.ON_DESTROY);
    }

    @Override // X.C0X5S
    public final void LJJJJLL() {
        LJJJJZI(ActivityLifecycleState.ON_STOP);
    }

    @Override // X.C0X5S
    public final void LJJJJZ() {
        LJJJJZI(ActivityLifecycleState.ON_PAUSE);
    }

    @Override // X.C0X5S
    public final void LJIILLIIL(Bundle outState) {
        Intrinsics.checkNotNullParameter(outState, "outState");
    }

    @Override // X.C0X5S
    public final void LJJI(Bundle bundle) {
        LJJJJZI(ActivityLifecycleState.ON_CREATE);
    }

    @Override // X.C0X5S
    public final void LJJJJ(Configuration newConfig) {
        Intrinsics.checkNotNullParameter(newConfig, "newConfig");
    }

    @Override // X.C0X5S
    public final void dg(Intent intent) {
        Intrinsics.checkNotNullParameter(intent, "intent");
    }

    public final void LJJJJZI(ActivityLifecycleState activityLifecycleState) {
        CGRuntimeProvider cGRuntimeProvider;
        IXPlayApiForLive iXPlayApiForLiveLJFF;
        String str;
        C197407125i c197407125i;
        CGCoreMonitor cGCoreMonitor;
        CGRuntimeProvider cGRuntimeProvider2;
        IXPlayApiForLive iXPlayApiForLiveLJFF2;
        this.c = activityLifecycleState;
        int i = AnonymousClass1271.LIZ[activityLifecycleState.ordinal()];
        if (i != 1) {
            if (i == 2) {
                this.b = true;
                long jNanoTime = System.nanoTime() / 1000;
                boolean z = this.b;
                C19758012Bz c19758012Bz = this.a;
                if (c19758012Bz != null && (cGRuntimeProvider2 = (CGRuntimeProvider) c19758012Bz.LIZIZ(Reflection.getOrCreateKotlinClass(CGRuntimeProvider.class))) != null && (iXPlayApiForLiveLJFF2 = cGRuntimeProvider2.LJFF()) != null) {
                    iXPlayApiForLiveLJFF2.notifyContainerState(jNanoTime, z);
                }
            }
        } else {
            this.b = false;
            long jNanoTime2 = System.nanoTime() / 1000;
            boolean z2 = this.b;
            C19758012Bz c19758012Bz2 = this.a;
            if (c19758012Bz2 != null && (cGRuntimeProvider = (CGRuntimeProvider) c19758012Bz2.LIZIZ(Reflection.getOrCreateKotlinClass(CGRuntimeProvider.class))) != null && (iXPlayApiForLiveLJFF = cGRuntimeProvider.LJFF()) != null) {
                iXPlayApiForLiveLJFF.notifyContainerState(jNanoTime2, z2);
            }
        }
        if (this.c == ActivityLifecycleState.ON_RESUME) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        AnonymousClass1254.LIZ(this, "is_container_foreground", str);
        C19758012Bz c19758012Bz3 = this.a;
        if (c19758012Bz3 != null && (c197407125i = (C197407125i) c19758012Bz3.LIZIZ(Reflection.getOrCreateKotlinClass(C197407125i.class))) != null && (cGCoreMonitor = c197407125i.d) != null) {
            String lifecycleState = activityLifecycleState.name();
            Intrinsics.checkNotNullParameter(lifecycleState, "lifecycleState");
            C197407125i c197407125i2 = cGCoreMonitor.a;
            JSONObject jSONObject = new JSONObject();
            try {
                Result.m1866constructorimpl(jSONObject.put("lifecycle_state", lifecycleState));
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.g.cl.pro6.mon.cgc", "monitorContainerLifecycle", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
            }
            c197407125i2.LJIILIIL("cg_container", "cg_container_lifecycle", null, null, null, jSONObject);
        }
    }
}
