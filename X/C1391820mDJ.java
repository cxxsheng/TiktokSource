package X;

import android.os.Looper;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.tools.infini.beauty.mob.InfiniBeautyMonitor;
import com.ss.android.ugc.aweme.tools.infini.beauty.network.InfiniBeautyDataFetcher;
import com.ss.android.ugc.aweme.tools.infini.beauty.network.InfiniBeautyDataFetcherKt$beautyRunOnBackgroundThread$1;
import com.ss.android.ugc.effectmanager.common.task.ExceptionResult;
import com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectChannelListener;
import com.ss.android.ugc.effectmanager.effect.model.EffectChannelResponse;
import kotlin.jvm.internal.ALambdaS148S0400000_29;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScopeKt;

/* renamed from: X.0mDJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1391820mDJ implements IFetchEffectChannelListener {
    public final boolean LIZ;
    public final /* synthetic */ boolean LIZIZ;
    public final /* synthetic */ InfiniBeautyDataFetcher LIZJ;
    public final /* synthetic */ long LIZLLL;
    public final /* synthetic */ InterfaceC698250RKi LJ;

    @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectChannelListener
    public final void onFail(ExceptionResult exceptionResult) {
        String msg;
        String msg2;
        InfiniBeautyDataFetcher infiniBeautyDataFetcher = this.LIZJ;
        CreationData creationData = infiniBeautyDataFetcher.LIZJ;
        int i = infiniBeautyDataFetcher.LIZ.LIZ;
        boolean z = this.LIZIZ;
        long jCurrentTimeMillis = System.currentTimeMillis() - this.LIZLLL;
        if (exceptionResult == null || (msg = exceptionResult.getMsg()) == null) {
            msg = "";
        }
        InfiniBeautyMonitor.LIZJ(creationData, "fail", i, z, jCurrentTimeMillis, -1, msg);
        InfiniBeautyDataFetcher infiniBeautyDataFetcher2 = this.LIZJ;
        if (exceptionResult == null || (msg2 = exceptionResult.getMsg()) == null) {
            msg2 = "request fail";
        }
        infiniBeautyDataFetcher2.LIZJ(msg2, this.LJ, this.LIZ);
    }

    @Override // com.ss.android.ugc.effectmanager.common.task.IEffectPlatformBaseListener
    public final void onSuccess(EffectChannelResponse effectChannelResponse) {
        InfiniBeautyDataFetcher infiniBeautyDataFetcher = this.LIZJ;
        InfiniBeautyMonitor.LIZJ(infiniBeautyDataFetcher.LIZJ, "success", infiniBeautyDataFetcher.LIZ.LIZ, this.LIZIZ, System.currentTimeMillis() - this.LIZLLL, 0, "");
        ALambdaS148S0400000_29 aLambdaS148S0400000_29 = new ALambdaS148S0400000_29(effectChannelResponse, this.LIZJ, this.LJ, this, 4);
        if (!Intrinsics.areEqual(Looper.myLooper(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper())) {
            aLambdaS148S0400000_29.invoke();
        } else {
            BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO()), null, null, new InfiniBeautyDataFetcherKt$beautyRunOnBackgroundThread$1(aLambdaS148S0400000_29, null), 3, null);
        }
    }

    public C1391820mDJ(boolean z, InfiniBeautyDataFetcher infiniBeautyDataFetcher, long j, InterfaceC698250RKi interfaceC698250RKi) {
        this.LIZIZ = z;
        this.LIZJ = infiniBeautyDataFetcher;
        this.LIZLLL = j;
        this.LJ = interfaceC698250RKi;
        this.LIZ = z;
    }
}
