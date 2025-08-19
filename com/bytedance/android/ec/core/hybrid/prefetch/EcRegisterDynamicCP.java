package com.bytedance.android.ec.core.hybrid.prefetch;

import X.InterfaceC2339661GbR;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.lynx.tasm.LynxView;
import com.lynx.tasm.TemplateBundle;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.concurrent.CancellationException;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.GlobalScope;
import kotlinx.coroutines.Job;

/* loaded from: classes7.dex */
public final class EcRegisterDynamicCP implements InterfaceC2339661GbR {
    public volatile String LIZ;
    public volatile TemplateBundle LIZIZ;
    public View LIZJ;
    public long LIZLLL;
    public long LJ;
    public long LJFF;
    public long LJI;
    public long LJII;
    public boolean LJIIIIZZ;

    public static final class Companion {
    }

    public final void LIZLLL() {
        boolean z;
        LynxView lynxView;
        this.LJI = System.currentTimeMillis();
        NativePrefetchUtil nativePrefetchUtil = NativePrefetchUtil.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("load start view: ");
        boolean z2 = true;
        if (this.LIZJ != null) {
            z = true;
        } else {
            z = false;
        }
        sb.append(z);
        sb.append(", url: ");
        sb.append(this.LIZ);
        sb.append(" , bundle: ");
        if (this.LIZIZ == null) {
            z2 = false;
        }
        sb.append(z2);
        sb.append(' ');
        String strRelease = StringBuilderCache.release(sb);
        nativePrefetchUtil.getClass();
        NativePrefetchUtil.LJIIJ("ECPreloadDynamic", strRelease);
        View view = this.LIZJ;
        Integer num = null;
        if ((view instanceof LynxView) && (lynxView = (LynxView) view) != null) {
            String str = this.LIZ;
            TemplateBundle templateBundle = this.LIZIZ;
            if (str != null && templateBundle != null) {
                boolean zRegisterDynamicComponent = lynxView.registerDynamicComponent(str, templateBundle);
                this.LJII = System.currentTimeMillis();
                String str2 = this.LIZ;
                if (!zRegisterDynamicComponent) {
                    num = -4;
                }
                LIZJ(num, str2, zRegisterDynamicComponent);
                return;
            }
        }
        if (this.LIZLLL > 0) {
            LIZJ(-6, this.LIZ, false);
        }
    }

    @Override // X.InterfaceC2339661GbR
    public final void LIZ(View view) {
        if (view != null) {
            this.LIZJ = view;
            LIZLLL();
        }
    }

    @Override // X.InterfaceC2339661GbR
    public final void LIZIZ(View view) {
        if (view != null) {
            this.LIZJ = view;
            LIZLLL();
        }
    }

    public final void LIZJ(Integer num, String str, boolean z) {
        if (this.LJIIIIZZ) {
            return;
        }
        this.LJIIIIZZ = true;
        final Job jobLaunch$default = BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new EcRegisterDynamicCP$reportPreloadDynamic$scope$1(str, z, num, this, null), 2, null);
        NativePrefetchUtil.INSTANCE.getClass();
        NativePrefetchUtil.LIZJ.postDelayed(new Runnable() { // from class: X.0LPp
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                Job.DefaultImpls.cancel$default(jobLaunch$default, (CancellationException) null, 1, (Object) null);
            }
        }, 1000L);
    }
}
