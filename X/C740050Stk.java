package X;

import com.ss.android.ugc.aweme.tools.ktv.utils.ReverberationDownloader;
import com.ss.android.ugc.effectmanager.common.task.ExceptionResult;
import com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListener;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Stk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C740050Stk implements IFetchEffectListener {
    @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListener
    public final void onStart(Effect effect) {
    }

    @Override // com.ss.android.ugc.effectmanager.common.task.IEffectPlatformBaseListener
    public final void onSuccess(Effect effect) {
        Effect effect2 = effect;
        if (effect2 != null) {
            ReverberationDownloader.LIZIZ(effect2);
        } else {
            ReverberationDownloader.LIZ("fetch reverberation failed 1");
        }
    }

    @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListener
    public final void onFail(Effect effect, ExceptionResult e) {
        Intrinsics.checkNotNullParameter(e, "e");
        ReverberationDownloader.LIZ("fetch reverberation failed 2");
    }
}
