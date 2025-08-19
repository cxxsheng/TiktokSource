package X;

import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.effectmanager.common.task.ExceptionResult;
import com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListListener;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.effectmanager.effect.model.net.EffectListResponse;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0RRa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C699990RRa implements IFetchEffectListListener {
    public final /* synthetic */ C0RRX LIZ;
    public final /* synthetic */ EffectListResponse LIZIZ;
    public final /* synthetic */ StringBuilder LIZJ;

    @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListListener
    public final void onFail(ExceptionResult e) {
        Intrinsics.checkNotNullParameter(e, "e");
    }

    @Override // com.ss.android.ugc.effectmanager.common.task.IEffectPlatformBaseListener
    /* renamed from: LIZ, reason: merged with bridge method [inline-methods] */
    public final void onSuccess(List<? extends Effect> effectList) {
        Intrinsics.checkNotNullParameter(effectList, "effectList");
        if (!this.LIZ.LIZ.invoke().LJ) {
            final C0RRX c0rrx = this.LIZ;
            HandlerC285110Azi handlerC285110Azi = c0rrx.LJI;
            final EffectListResponse effectListResponse = this.LIZIZ;
            final StringBuilder sb = this.LIZJ;
            handlerC285110Azi.postDelayed(new Runnable() { // from class: X.0RRd
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    c0rrx.LIZLLL(effectListResponse, sb);
                }
            }, 2000L);
            return;
        }
        this.LIZ.LIZLLL(this.LIZIZ, this.LIZJ);
    }

    public C699990RRa(C0RRX c0rrx, EffectListResponse effectListResponse, StringBuilder sb) {
        this.LIZ = c0rrx;
        this.LIZIZ = effectListResponse;
        this.LIZJ = sb;
    }
}
