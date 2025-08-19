package X;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.effectmanager.common.task.ExceptionResult;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS18S1101000_16;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Qdk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C679170Qdk {
    public final C0RHL LIZ;
    public final ShortVideoContext LIZIZ;

    public C679170Qdk(C0RHL stickerApiComponent, AppCompatActivity activity, ShortVideoContext shortVideoContext) {
        Intrinsics.checkNotNullParameter(stickerApiComponent, "stickerApiComponent");
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(shortVideoContext, "shortVideoContext");
        this.LIZ = stickerApiComponent;
        this.LIZIZ = shortVideoContext;
    }

    public final void LIZ(final Effect effect, final Function1<? super String, Unit> function1, final Function1<? super String, Unit> function12, final int i) {
        C700060RRh.LJFF(this.LIZ, CollectionsKt__CollectionsJVMKt.listOf(effect), true, true, new C0RVP() { // from class: X.0QND
            @Override // X.C0RVP
            public final void onDownloading(Effect effect2, Bundle bundle) {
            }

            @Override // X.C0RVP
            public final void onProgress(Effect effect2, int i2, Bundle bundle) {
            }

            @Override // X.C0RVP
            public final void onSuccess(Effect effect2, Bundle bundle) {
                String effectId;
                String effectId2;
                String effectId3;
                Function1<String, Unit> function13 = function1;
                if (effect2 == null || (effectId = effect2.getEffectId()) == null) {
                    effectId = effect.getEffectId();
                }
                function13.invoke(effectId);
                ShortVideoContext shortVideoContext = this.LIZIZ;
                if (effect2 == null || (effectId2 = effect2.getEffectId()) == null) {
                    effectId2 = effect.getEffectId();
                }
                shortVideoContext.T5 = effectId2;
                C679170Qdk c679170Qdk = this;
                if (effect2 == null || (effectId3 = effect2.getEffectId()) == null) {
                    effectId3 = effect.getEffectId();
                }
                int i2 = i;
                c679170Qdk.getClass();
                CreativeMonitorExperiment.LJII("prop_try_error_toast_show", new ALambdaS18S1101000_16(c679170Qdk, effectId3, i2, 7));
            }

            @Override // X.C0RVP
            public final void onFailed(Effect effect2, ExceptionResult exceptionResult, Bundle bundle) {
                function12.invoke("default sticker download fail");
            }
        }, 0, null, null, false, null, null, 16360);
    }
}
