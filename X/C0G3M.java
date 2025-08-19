package X;

import com.ss.android.ugc.effectmanager.common.task.ExceptionResult;
import com.ss.android.ugc.effectmanager.common.task.IEffectPlatformBaseListener;
import com.ss.android.ugc.effectmanager.effect.listener.IEffectDownloadProgressListener;
import com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListener;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0G3M, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C0G3M {
    public static final C0G3L LIZ = new IEffectDownloadProgressListener() { // from class: X.0G3L
        @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListener
        public final void onStart(Effect effect) {
            String effect_id;
            Map<String, List<IEffectDownloadProgressListener>> map = C0G3M.LIZIZ;
            if (effect != null) {
                effect_id = effect.getEffect_id();
            } else {
                effect_id = null;
            }
            List list = (List) ((LinkedHashMap) map).get(effect_id);
            if (list != null) {
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    ((IFetchEffectListener) it.next()).onStart(effect);
                }
            }
        }

        @Override // com.ss.android.ugc.effectmanager.common.task.IEffectPlatformBaseListener
        public final void onSuccess(Effect effect) {
            String effect_id;
            Effect effect2 = effect;
            Map<String, List<IEffectDownloadProgressListener>> map = C0G3M.LIZIZ;
            if (effect2 != null) {
                effect_id = effect2.getEffect_id();
            } else {
                effect_id = null;
            }
            List list = (List) ((LinkedHashMap) map).get(effect_id);
            if (list != null) {
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    ((IEffectPlatformBaseListener) it.next()).onSuccess(effect2);
                }
            }
        }

        @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListener
        public final void onFail(Effect effect, ExceptionResult e) {
            String effect_id;
            Intrinsics.checkNotNullParameter(e, "e");
            Map<String, List<IEffectDownloadProgressListener>> map = C0G3M.LIZIZ;
            if (effect != null) {
                effect_id = effect.getEffect_id();
            } else {
                effect_id = null;
            }
            List list = (List) ((LinkedHashMap) map).get(effect_id);
            if (list != null) {
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    ((IFetchEffectListener) it.next()).onFail(effect, e);
                }
            }
        }

        @Override // com.ss.android.ugc.effectmanager.effect.listener.IEffectDownloadProgressListener
        public final void onProgress(Effect effect, int i, long j) {
            String effect_id;
            Map<String, List<IEffectDownloadProgressListener>> map = C0G3M.LIZIZ;
            if (effect != null) {
                effect_id = effect.getEffect_id();
            } else {
                effect_id = null;
            }
            List list = (List) ((LinkedHashMap) map).get(effect_id);
            if (list != null) {
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    ((IEffectDownloadProgressListener) it.next()).onProgress(effect, i, j);
                }
            }
        }
    };
    public static final Map<String, List<IEffectDownloadProgressListener>> LIZIZ = new LinkedHashMap();
}
