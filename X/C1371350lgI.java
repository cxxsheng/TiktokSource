package X;

import O.O;
import Y.AConsumerS116S0100000_29;
import Y.AOSubscribeS370S0200000_29;
import Y.AObjectS826S0100000_29;
import android.graphics.Typeface;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.editSticker.text.font.ThreadSafeLinkedHashMap;
import com.ss.android.ugc.effectmanager.common.task.ExceptionResult;
import com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListener;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.tools.CukaieManifest;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.ALambdaS107S0400000_29;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0lgI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1371350lgI implements IFetchEffectListener {
    public final /* synthetic */ InterfaceC1371330lgG LIZ;
    public final /* synthetic */ C1371380lgL LIZIZ;
    public final /* synthetic */ C0T36 LIZJ;

    @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListener
    public final void onStart(Effect effect) {
    }

    @Override // com.ss.android.ugc.effectmanager.common.task.IEffectPlatformBaseListener
    public final void onSuccess(Effect effect) {
        Effect effect2 = effect;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[EditStickerFontStyleManager:startDownload] download success ");
        sb.append(effect2.getUnzipPath());
        C737430SpW.LIZ(StringBuilderCache.release(sb));
        C1371340lgH c1371340lgH = new C1371340lgH(this);
        ThreadSafeLinkedHashMap typeFontMaps = C0T3F.LIZIZ;
        ThreadSafeLinkedHashMap typeDataMaps = C0T3F.LIZ;
        AObjectS826S0100000_29 aObjectS826S0100000_29 = new AObjectS826S0100000_29(this, 1);
        Intrinsics.checkNotNullParameter(typeFontMaps, "typeFontMaps");
        Intrinsics.checkNotNullParameter(typeDataMaps, "typeDataMaps");
        Observable.create(new AOSubscribeS370S0200000_29(effect2, typeFontMaps, 1)).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS116S0100000_29((Function1) new ALambdaS107S0400000_29((InterfaceC1371360lgJ) c1371340lgH, (InterfaceC1371360lgJ) typeFontMaps, (Map<String, Typeface>) typeDataMaps, (Map<String, C1371380lgL>) aObjectS826S0100000_29, (Function3<? super C1371380lgL, ? super Boolean, ? super Exception, Unit>) 2), 48));
    }

    @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListener
    public final void onFail(Effect effect, ExceptionResult exceptionResult) {
        if (effect != null) {
            try {
                C1371380lgL c1371380lgL = (C1371380lgL) CukaieManifest.LJ().fromJson(effect.getExtra(), C1371380lgL.class);
                ThreadSafeLinkedHashMap threadSafeLinkedHashMap = C0T3F.LIZ;
                if (threadSafeLinkedHashMap.get(c1371380lgL.LJ) != null) {
                    ((C1371380lgL) threadSafeLinkedHashMap.get(c1371380lgL.LJ)).LJIIL = 2;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.edi1.tex.fon.EditStickerFontStyleManager$4", "ofa", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
        this.LIZJ.LJIILLIIL(this.LIZIZ, false, exceptionResult.getException());
        InterfaceC1371330lgG interfaceC1371330lgG = this.LIZ;
        if (interfaceC1371330lgG != null) {
            interfaceC1371330lgG.onError();
        }
        CukaieManifest.LJFF().e(O.C("EditStickerFontStyleManager:startDownload: ", exceptionResult.getMsg()));
    }

    public C1371350lgI(C0T36 c0t36, C1371430lgQ c1371430lgQ, C1371380lgL c1371380lgL) {
        this.LIZJ = c0t36;
        this.LIZ = c1371430lgQ;
        this.LIZIZ = c1371380lgL;
    }
}
