package X;

import Y.AObjectS288S0000000_17;
import android.content.Context;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.editSticker.text.font.ThreadSafeLinkedHashMap;
import com.ss.android.ugc.aweme.experiment.MemoryLowerFontOpt;
import com.ss.android.ugc.aweme.out.AVServiceImpl;
import com.ss.android.ugc.aweme.sticker.mob.PublishTextCoverMobHelper;
import com.ss.android.ugc.effectmanager.common.task.ExceptionResult;
import com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectChannelListener;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.effectmanager.effect.model.EffectChannelResponse;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlinx.coroutines.channels.BufferOverflow;
import kotlinx.coroutines.flow.MutableSharedFlow;
import kotlinx.coroutines.flow.SharedFlowKt;

/* renamed from: X.0T3C, reason: invalid class name */
/* loaded from: classes10.dex */
public final class C0T3C {
    public static C0T3C LIZLLL;
    public C0GU1 LIZ;
    public final MutableSharedFlow<Unit> LIZIZ = SharedFlowKt.MutableSharedFlow(0, 0, BufferOverflow.SUSPEND);
    public final String LIZJ = "videocover_textfont";

    public static C0T3C LIZIZ() {
        if (LIZLLL == null) {
            synchronized (C0T3C.class) {
                if (LIZLLL == null) {
                    LIZLLL = new C0T3C();
                }
            }
        }
        return LIZLLL;
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x0071 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0067 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.util.List LIZ() {
        /*
            com.ss.android.ugc.aweme.editSticker.text.font.ThreadSafeLinkedHashMap r1 = X.C0T3E.LIZ
            int r0 = r1.size()
            if (r0 != 0) goto Le
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            return r0
        Le:
            java.util.Collection r0 = r1.values()
            java.util.Iterator r7 = r0.iterator()
        L16:
            boolean r0 = r7.hasNext()
            if (r0 == 0) goto L77
            java.lang.Object r5 = r7.next()
            X.0lgL r5 = (X.C1371380lgL) r5
            if (r5 == 0) goto L16
            java.lang.String r0 = r5.LJ
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            r6 = 1
            if (r0 != 0) goto L75
            com.ss.android.ugc.aweme.editSticker.text.font.ThreadSafeLinkedHashMap r1 = X.C0T3E.LIZIZ
            java.lang.String r0 = r5.LJ
            java.lang.Object r0 = r1.get(r0)
            if (r0 == 0) goto L75
            r0 = 1
        L38:
            if (r0 == 0) goto L3d
            r5.LJIIL = r6
            goto L16
        L3d:
            java.lang.String r1 = r5.LJIIJJI
            boolean r0 = android.text.TextUtils.isEmpty(r1)
            if (r0 != 0) goto L64
            java.io.File r0 = new java.io.File
            r0.<init>(r1)
            boolean r0 = r0.exists()
            if (r0 == 0) goto L64
            android.graphics.Typeface r2 = com.GlobalProxyLancet.com_bytedance_sysoptimizer_TypeFaceLancet_createFromFile(r1)     // Catch: java.lang.Exception -> L55
            goto L65
        L55:
            r4 = move-exception
            java.lang.String r3 = "java/lang/Exception"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.s.a.u.aw.sho.edi.new4.fea.fon.cov7"
            java.lang.String r0 = "loty"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r4)
        L64:
            r2 = 0
        L65:
            if (r2 == 0) goto L71
            com.ss.android.ugc.aweme.editSticker.text.font.ThreadSafeLinkedHashMap r1 = X.C0T3E.LIZIZ
            java.lang.String r0 = r5.LJ
            r1.put(r0, r2)
            r5.LJIIL = r6
            goto L16
        L71:
            r0 = 2
            r5.LJIIL = r0
            goto L16
        L75:
            r0 = 0
            goto L38
        L77:
            java.util.ArrayList r1 = new java.util.ArrayList
            com.ss.android.ugc.aweme.editSticker.text.font.ThreadSafeLinkedHashMap r0 = X.C0T3E.LIZ
            java.util.Collection r0 = r0.values()
            r1.<init>(r0)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0T3C.LIZ():java.util.List");
    }

    public final void LIZJ(Context context, final Function0<Unit> function0) {
        if (context != null) {
            if (this.LIZ == null) {
                this.LIZ = AVServiceImpl.LIZ().effectService().createFontEffectPlatform(C2268221DjV.LIZIZ());
            }
            this.LIZ.LJIILL(this.LIZJ, false, new IFetchEffectChannelListener() { // from class: X.0T3B
                @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectChannelListener
                public final void onFail(ExceptionResult exceptionResult) {
                    C530450KkS c530450KkS = C530450KkS.LIZIZ;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("prefetch fail err: ");
                    sb.append(exceptionResult.getMsg());
                    C1G59.LJI(c530450KkS, StringBuilderCache.release(sb));
                }

                @Override // com.ss.android.ugc.effectmanager.common.task.IEffectPlatformBaseListener
                public final void onSuccess(EffectChannelResponse effectChannelResponse) {
                    List<Effect> allCategoryEffects = effectChannelResponse.getAllCategoryEffects();
                    ThreadSafeLinkedHashMap threadSafeLinkedHashMap = C0T3E.LIZIZ;
                    ThreadSafeLinkedHashMap threadSafeLinkedHashMap2 = C0T3E.LIZ;
                    C1371370lgK.LIZIZ(allCategoryEffects, threadSafeLinkedHashMap, threadSafeLinkedHashMap2, new AObjectS288S0000000_17(2));
                    C0T3F.LIZ.putAll(threadSafeLinkedHashMap2);
                    C0T3F.LIZIZ.putAll(threadSafeLinkedHashMap);
                    boolean z = false;
                    if (ABManager.getInstance().getBooleanValue(true, "force_pre_download_font", 31744, false) || !MemoryLowerFontOpt.LIZ()) {
                        z = true;
                    }
                    C418520GMl c418520GMl = C418520GMl.LIZIZ;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("TextFontStyleManager#prefetch : ");
                    sb.append(z);
                    sb.append(" MemoryLowerFontOpt.getDisableFontPreload(): ");
                    C1G59.LJI(c418520GMl, StringBuilderCache.release(sb));
                    if (z) {
                        C0T3C c0t3c = this.LIZIZ;
                        c0t3c.getClass();
                        Iterator it = threadSafeLinkedHashMap2.keySet().iterator();
                        while (true) {
                            if (!it.hasNext()) {
                                break;
                            }
                            final String str = (String) it.next();
                            if (C0T3E.LIZIZ.get(str) == null) {
                                C530450KkS c530450KkS = C530450KkS.LIZIZ;
                                StringBuilder sb2 = StringBuilderCache.get();
                                sb2.append("downloadTextFontIfNeedOrigin text font ");
                                sb2.append(str);
                                sb2.append(" is null");
                                C1G59.LJIILIIL(c530450KkS, StringBuilderCache.release(sb2));
                                c0t3c.LIZ.LJIILL(c0t3c.LIZJ, true, new IFetchEffectChannelListener() { // from class: X.0T3D
                                    @Override // com.ss.android.ugc.effectmanager.common.task.IEffectPlatformBaseListener
                                    public final void onSuccess(EffectChannelResponse effectChannelResponse2) {
                                        C1371370lgK.LIZIZ(effectChannelResponse2.getAllCategoryEffects(), C0T3E.LIZIZ, C0T3E.LIZ, new AObjectS288S0000000_17(3));
                                        PublishTextCoverMobHelper.LIZJ(str, true, true);
                                    }

                                    @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectChannelListener
                                    public final void onFail(ExceptionResult exceptionResult) {
                                        C530450KkS c530450KkS2 = C530450KkS.LIZIZ;
                                        StringBuilder sb3 = StringBuilderCache.get();
                                        sb3.append("textFontDownload err: ");
                                        sb3.append(exceptionResult.getMsg());
                                        C1G59.LJI(c530450KkS2, StringBuilderCache.release(sb3));
                                        PublishTextCoverMobHelper.LIZJ(str, false, true);
                                    }
                                });
                                break;
                            }
                        }
                    }
                    function0.invoke();
                }
            });
        }
    }
}
