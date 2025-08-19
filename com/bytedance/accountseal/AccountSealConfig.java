package com.bytedance.accountseal;

import X.InterfaceC296550Bd4;
import android.content.Context;
import android.os.Build;
import android.os.Looper;
import com.bytedance.accountseal.domain.RegionType;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.android.ugc.bytex.pthread.base.proxy.PthreadHandlerThreadV2;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import org.json.JSONObject;

/* loaded from: classes14.dex */
public final class AccountSealConfig {
    public String LIZ;
    public String LIZIZ;
    public String LIZJ;
    public String LIZLLL;
    public String LJFF;
    public String LJII;
    public JSONObject LJIIIIZZ;
    public InterfaceC296550Bd4 LJIIIZ;
    public Context LJIIJJI;
    public RegionType LJ = RegionType.REGION_CN;
    public String LJI = "";
    public final Lazy LJIIJ = LazyKt__LazyJVMKt.lazy((AccountSealConfig$innerLooper$2) new Function0<Looper>() { // from class: com.bytedance.accountseal.AccountSealConfig$innerLooper$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Looper invoke() {
            PthreadHandlerThreadV2 pthreadHandlerThreadV2 = new PthreadHandlerThreadV2("AccountSealThread");
            ThreadMethodProxy.start(pthreadHandlerThreadV2);
            return pthreadHandlerThreadV2.getLooper();
        }
    });
    public final String LJIIL = "4.0.2.cn";
    public final String LJIILIIL = Build.MODEL;
    public final String LJIILJJIL = Build.BRAND;
    public final String LJIILL = String.valueOf(Build.VERSION.SDK_INT);
    public final String LJIILLIIL = "android";
}
