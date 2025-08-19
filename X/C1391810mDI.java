package X;

import android.os.Looper;
import com.GlobalProxyLancet;
import com.google.common.base.Stopwatch;
import com.ss.android.ugc.aweme.core.CKBeautyDataFetcher;
import com.ss.android.ugc.aweme.core.CKBeautyDataFetcherKt$beautyRunOnBackgroundThread$1;
import com.ss.android.ugc.effectmanager.common.task.ExceptionResult;
import com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectChannelListener;
import com.ss.android.ugc.effectmanager.effect.model.EffectChannelResponse;
import java.util.concurrent.TimeUnit;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScopeKt;

/* renamed from: X.0mDI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1391810mDI implements IFetchEffectChannelListener {
    public final Stopwatch LIZ = Stopwatch.createStarted();
    public final boolean LIZIZ;
    public final boolean LIZJ;
    public final /* synthetic */ boolean LIZLLL;
    public final /* synthetic */ CKBeautyDataFetcher LJ;
    public final /* synthetic */ InterfaceC698250RKi LJFF;

    @Override // com.ss.android.ugc.effectmanager.common.task.IEffectPlatformBaseListener
    public final void onSuccess(EffectChannelResponse effectChannelResponse) {
        final EffectChannelResponse effectChannelResponse2 = effectChannelResponse;
        final CKBeautyDataFetcher cKBeautyDataFetcher = this.LJ;
        final boolean z = this.LIZLLL;
        final InterfaceC698250RKi interfaceC698250RKi = this.LJFF;
        Function0<Unit> function0 = new Function0<Unit>() { // from class: com.ss.android.ugc.aweme.core.CKBeautyDataFetcher$createListener$1$onSuccess$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Removed duplicated region for block: B:36:0x0129  */
            @Override // kotlin.jvm.functions.Function0
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public /* bridge */ /* synthetic */ kotlin.Unit invoke() {
                /*
                    Method dump skipped, instructions count: 1966
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.core.CKBeautyDataFetcher$createListener$1$onSuccess$1.invoke():java.lang.Object");
            }
        };
        if (!Intrinsics.areEqual(Looper.myLooper(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper())) {
            function0.invoke();
        } else {
            BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO()), null, null, new CKBeautyDataFetcherKt$beautyRunOnBackgroundThread$1(function0, null), 3, null);
        }
    }

    @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectChannelListener
    public final void onFail(ExceptionResult exceptionResult) {
        String msg;
        String msg2;
        CKBeautyDataFetcher cKBeautyDataFetcher = this.LJ;
        InterfaceC1391570mCu interfaceC1391570mCu = cKBeautyDataFetcher.LIZIZ.LJFF;
        if (interfaceC1391570mCu != null) {
            int i = cKBeautyDataFetcher.LIZ.LIZ;
            boolean z = this.LIZLLL;
            long jElapsed = this.LIZ.elapsed(TimeUnit.MILLISECONDS);
            if (exceptionResult == null || (msg2 = exceptionResult.getMsg()) == null) {
                msg2 = "";
            }
            interfaceC1391570mCu.LJIIJJI(i, jElapsed, z, -1, "fail", msg2);
        }
        this.LJ.LIZIZ.LIZIZ.LJIIIIZZ(1, this.LIZ.elapsed(TimeUnit.MILLISECONDS), this.LJ.LIZLLL(Boolean.valueOf(this.LIZJ), this.LIZIZ));
        CKBeautyDataFetcher cKBeautyDataFetcher2 = this.LJ;
        if (exceptionResult == null || (msg = exceptionResult.getMsg()) == null) {
            msg = "request fail";
        }
        cKBeautyDataFetcher2.LIZJ(msg, this.LJFF, this.LIZIZ);
    }

    public C1391810mDI(boolean z, CKBeautyDataFetcher cKBeautyDataFetcher, InterfaceC698250RKi interfaceC698250RKi) {
        this.LIZLLL = z;
        this.LJ = cKBeautyDataFetcher;
        this.LJFF = interfaceC698250RKi;
        this.LIZIZ = z;
        this.LIZJ = cKBeautyDataFetcher.LIZIZ.LIZ.invoke().LJJIZ(cKBeautyDataFetcher.LJ().LIZIZ());
    }
}
