package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.services.composer.tools.IEffectCheckerResult;
import com.ss.android.ugc.aweme.social.tools.ComposerEffectChecker;
import com.ss.android.ugc.effectmanager.common.task.ExceptionResult;
import com.ss.android.ugc.effectmanager.effect.listener.IEffectDownloadProgressListener;
import com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListener;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS232S0300000_9;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0G4C, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C0G4C implements C0G4E {
    public static final String LIZIZ = C243000q1.LIZ();
    public final ComposerEffectChecker LIZ;

    @Override // X.C0G4E
    public final void LIZ() {
    }

    public C0G4C(ComposerEffectChecker effectChecker) {
        Intrinsics.checkNotNullParameter(effectChecker, "effectChecker");
        this.LIZ = effectChecker;
    }

    /* JADX WARN: Type inference failed for: r2v1, types: [X.0G3S] */
    @Override // X.C0G4E
    public final void LIZIZ(Effect effect, List imagePaths, final C0G55 c0g55, C0G56 checkListener, final Function0 function0) {
        Intrinsics.checkNotNullParameter(imagePaths, "imagePaths");
        Intrinsics.checkNotNullParameter(checkListener, "checkListener");
        ComposerEffectChecker composerEffectChecker = this.LIZ;
        String effectId = LIZIZ;
        final ALambdaS232S0300000_9 aLambdaS232S0300000_9 = new ALambdaS232S0300000_9(this, (C0G4C) imagePaths, (List<String>) checkListener, (IEffectCheckerResult) 52);
        composerEffectChecker.getClass();
        Intrinsics.checkNotNullParameter(effectId, "effectId");
        if (effect == null) {
            composerEffectChecker.LIZ(effectId, new IFetchEffectListener() { // from class: X.0G3R
                @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListener
                public final void onStart(Effect effect2) {
                    IFetchEffectListener iFetchEffectListener;
                    Function0<Boolean> function02 = function0;
                    if ((function02 == null || !function02.invoke().booleanValue()) && (iFetchEffectListener = c0g55) != null) {
                        iFetchEffectListener.onStart(effect2);
                    }
                }

                @Override // com.ss.android.ugc.effectmanager.common.task.IEffectPlatformBaseListener
                public final void onSuccess(Effect effect2) {
                    Function0<Boolean> function02 = function0;
                    if (function02 != null && function02.invoke().booleanValue()) {
                        return;
                    }
                    IFetchEffectListener iFetchEffectListener = c0g55;
                    if (iFetchEffectListener != null) {
                        iFetchEffectListener.onSuccess(effect2);
                    }
                    if (effect2 == null) {
                        return;
                    }
                    aLambdaS232S0300000_9.invoke(effect2);
                }

                @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListener
                public final void onFail(Effect effect2, ExceptionResult e) {
                    IFetchEffectListener iFetchEffectListener;
                    Intrinsics.checkNotNullParameter(e, "e");
                    Function0<Boolean> function02 = function0;
                    if ((function02 == null || !function02.invoke().booleanValue()) && (iFetchEffectListener = c0g55) != null) {
                        iFetchEffectListener.onFail(effect2, e);
                    }
                }
            });
            return;
        }
        if (!((C0GDR) composerEffectChecker.LIZ.getValue()).LJIJI(effect)) {
            final ?? r2 = new IEffectDownloadProgressListener() { // from class: X.0G3S
                @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListener
                public final void onStart(Effect effect2) {
                    IFetchEffectListener iFetchEffectListener;
                    Function0<Boolean> function02 = function0;
                    if ((function02 == null || !function02.invoke().booleanValue()) && (iFetchEffectListener = c0g55) != null) {
                        iFetchEffectListener.onStart(effect2);
                    }
                }

                @Override // com.ss.android.ugc.effectmanager.common.task.IEffectPlatformBaseListener
                public final void onSuccess(Effect effect2) {
                    Function0<Boolean> function02 = function0;
                    if (function02 != null && function02.invoke().booleanValue()) {
                        return;
                    }
                    IFetchEffectListener iFetchEffectListener = c0g55;
                    if (iFetchEffectListener != null) {
                        iFetchEffectListener.onSuccess(effect2);
                    }
                    if (effect2 == null) {
                        return;
                    }
                    aLambdaS232S0300000_9.invoke(effect2);
                }

                @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListener
                public final void onFail(Effect effect2, ExceptionResult e) {
                    IFetchEffectListener iFetchEffectListener;
                    Intrinsics.checkNotNullParameter(e, "e");
                    Function0<Boolean> function02 = function0;
                    if ((function02 == null || !function02.invoke().booleanValue()) && (iFetchEffectListener = c0g55) != null) {
                        iFetchEffectListener.onFail(effect2, e);
                    }
                }

                @Override // com.ss.android.ugc.effectmanager.effect.listener.IEffectDownloadProgressListener
                public final void onProgress(Effect effect2, int i, long j) {
                    Function0<Boolean> function02 = function0;
                    if (function02 != null) {
                        function02.invoke().booleanValue();
                    }
                }
            };
            ((C0GDR) composerEffectChecker.LIZ.getValue()).LJIILLIIL(effect, true, new IEffectDownloadProgressListener() { // from class: X.0G3T
                @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListener
                public final void onStart(Effect effect2) {
                    IFetchEffectListener iFetchEffectListener = r2;
                    if (iFetchEffectListener != null) {
                        iFetchEffectListener.onStart(effect2);
                    }
                    C1DWT c1dwt = C1DWT.LIZIZ;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("downloadEffectFirst onStart ");
                    sb.append(effect2);
                    C1G59.LJIILJJIL(c1dwt, "ComposerEffectChecker", StringBuilderCache.release(sb));
                }

                @Override // com.ss.android.ugc.effectmanager.common.task.IEffectPlatformBaseListener
                public final void onSuccess(Effect effect2) {
                    IFetchEffectListener iFetchEffectListener = r2;
                    if (iFetchEffectListener != null) {
                        iFetchEffectListener.onSuccess(effect2);
                    }
                    C1DWT c1dwt = C1DWT.LIZIZ;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("downloadEffectFirst onSuccess ");
                    sb.append(effect2);
                    C1G59.LJIILJJIL(c1dwt, "ComposerEffectChecker", StringBuilderCache.release(sb));
                }

                @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListener
                public final void onFail(Effect effect2, ExceptionResult e) {
                    Intrinsics.checkNotNullParameter(e, "e");
                    IFetchEffectListener iFetchEffectListener = r2;
                    if (iFetchEffectListener != null) {
                        iFetchEffectListener.onFail(effect2, e);
                    }
                    C1DWT c1dwt = C1DWT.LIZIZ;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("downloadEffectFirst onFail ");
                    sb.append(effect2);
                    C1G59.LJIILJJIL(c1dwt, "ComposerEffectChecker", StringBuilderCache.release(sb));
                }

                @Override // com.ss.android.ugc.effectmanager.effect.listener.IEffectDownloadProgressListener
                public final void onProgress(Effect effect2, int i, long j) {
                    IEffectDownloadProgressListener iEffectDownloadProgressListener;
                    IFetchEffectListener iFetchEffectListener = r2;
                    if ((iFetchEffectListener instanceof IEffectDownloadProgressListener) && (iEffectDownloadProgressListener = (IEffectDownloadProgressListener) iFetchEffectListener) != null) {
                        iEffectDownloadProgressListener.onProgress(effect2, i, j);
                    }
                    C1DWT c1dwt = C1DWT.LIZIZ;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("downloadEffectFirst onProgress: ");
                    sb.append(i);
                    sb.append(' ');
                    sb.append(effect2);
                    C1G59.LIZLLL(c1dwt, "ComposerEffectChecker", StringBuilderCache.release(sb));
                }
            });
        } else {
            if (function0 != null && ((Boolean) function0.invoke()).booleanValue()) {
                return;
            }
            c0g55.onSuccess(effect);
            aLambdaS232S0300000_9.invoke(effect);
        }
    }
}
