package X;

import android.app.Application;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.effectplatform.EffectPlatformExtension;
import com.ss.android.ugc.aweme.tools.infini.im.IMRecognizeSenseLogger;
import com.ss.android.ugc.effectmanager.common.task.ExceptionResult;
import com.ss.android.ugc.effectmanager.effect.listener.IEffectDownloadProgressListener;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import java.util.HashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0L9q, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C542590L9q {
    public static volatile HashMap<String, Effect> LIZ = new HashMap<>();

    public static C0GU1 LIZIZ() {
        Application applicationLIZIZ = C2268221DjV.LIZIZ();
        Intrinsics.checkNotNullExpressionValue(applicationLIZIZ, "getApplication(...)");
        return EffectPlatformExtension.LIZIZ(applicationLIZIZ, true, null);
    }

    public static void LIZ(final String effectId, final Function1 function1) {
        final Effect effect;
        Intrinsics.checkNotNullParameter(effectId, "effectId");
        HashMap<String, Effect> map = LIZ;
        if (map != null && (effect = map.get(effectId)) != null) {
            if (LIZIZ().LJIJJ(effect)) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("isEffectDownload effect path: ");
                sb.append(effect.getUnzipPath());
                IMRecognizeSenseLogger.LIZIZ(StringBuilderCache.release(sb));
                function1.invoke(effect);
                return;
            }
            LIZIZ().LJIILLIIL(effect, true, new IEffectDownloadProgressListener() { // from class: X.0L9r
                @Override // com.ss.android.ugc.effectmanager.effect.listener.IEffectDownloadProgressListener
                public final void onProgress(Effect effect2, int i, long j) {
                }

                @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListener
                public final void onStart(Effect effect2) {
                }

                @Override // com.ss.android.ugc.effectmanager.common.task.IEffectPlatformBaseListener
                public final void onSuccess(Effect effect2) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append(" download effect onSuccess, effect path: ");
                    sb2.append(effect.getUnzipPath());
                    IMRecognizeSenseLogger.LIZIZ(StringBuilderCache.release(sb2));
                    if (effect2 != null) {
                        HashMap<String, Effect> map2 = C542590L9q.LIZ;
                        if (map2 != null) {
                            map2.put(effectId, effect2);
                        }
                        Function1<Effect, Unit> function12 = function1;
                        if (function12 != null) {
                            function12.invoke(effect);
                        }
                    }
                }

                @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListener
                public final void onFail(Effect effect2, ExceptionResult e) {
                    Intrinsics.checkNotNullParameter(e, "e");
                    IMRecognizeSenseLogger.LIZ("download effect onSuccess, onFail");
                }
            });
            return;
        }
        LIZIZ().downloadEffect(effectId, new IEffectDownloadProgressListener() { // from class: X.0L9p
            @Override // com.ss.android.ugc.effectmanager.effect.listener.IEffectDownloadProgressListener
            public final void onProgress(Effect effect2, int i, long j) {
            }

            @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListener
            public final void onStart(Effect effect2) {
            }

            @Override // com.ss.android.ugc.effectmanager.common.task.IEffectPlatformBaseListener
            public final void onSuccess(Effect effect2) {
                String unzipPath;
                Effect effect3 = effect2;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("fetch and download effect onSuccess, effect path ");
                if (effect3 != null) {
                    unzipPath = effect3.getUnzipPath();
                } else {
                    unzipPath = null;
                }
                sb2.append(unzipPath);
                IMRecognizeSenseLogger.LIZIZ(StringBuilderCache.release(sb2));
                if (effect3 != null) {
                    HashMap<String, Effect> map2 = C542590L9q.LIZ;
                    if (map2 != null) {
                        map2.put(effectId, effect3);
                    }
                    Function1<Effect, Unit> function12 = function1;
                    if (function12 != null) {
                        function12.invoke(effect3);
                    }
                }
            }

            @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListener
            public final void onFail(Effect effect2, ExceptionResult e) {
                Intrinsics.checkNotNullParameter(e, "e");
                IMRecognizeSenseLogger.LIZ("fetch and download effect onFail");
            }
        });
    }
}
