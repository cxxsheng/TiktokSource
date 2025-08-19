package Y;

import X.C0GU1;
import X.C545480LKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.effectplatform.EffectPlatformExtension;
import com.ss.android.ugc.aweme.tools.draftui.draftbox.utils.ReopenRecordNavigator;
import com.ss.android.ugc.aweme.tools.draftui.draftbox.utils.ReopenRecordNavigatorByDataProvider;
import com.ss.android.ugc.effectmanager.common.task.ExceptionResult;
import com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListener;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public class AOSubscribeS85S1100000_18 implements ObservableOnSubscribe {
    public final int $t;
    public Object l1;
    public String s0;

    @Override // io.reactivex.ObservableOnSubscribe
    public final void subscribe(ObservableEmitter<C545480LKt> observableEmitter) {
        switch (this.$t) {
            case 0:
                subscribe$0(this, observableEmitter);
                break;
            case 1:
                subscribe$1(this, observableEmitter);
                break;
        }
    }

    public static final void subscribe$0(AOSubscribeS85S1100000_18 aOSubscribeS85S1100000_18, final ObservableEmitter emitter) {
        Intrinsics.checkNotNullParameter(emitter, "emitter");
        C0GU1 c0gu1LIZIZ = EffectPlatformExtension.LIZIZ(((ReopenRecordNavigator) aOSubscribeS85S1100000_18.l1).LIZ, true, null);
        String str = aOSubscribeS85S1100000_18.s0;
        final ReopenRecordNavigator reopenRecordNavigator = (ReopenRecordNavigator) aOSubscribeS85S1100000_18.l1;
        c0gu1LIZIZ.LJIIJJI(str, null, new IFetchEffectListener() { // from class: X.0ThT
            @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListener
            public final void onStart(Effect effect) {
            }

            @Override // com.ss.android.ugc.effectmanager.common.task.IEffectPlatformBaseListener
            public final void onSuccess(Effect effect) {
                Effect effect2 = effect;
                if (!emitter.isDisposed()) {
                    if (effect2 == null) {
                        emitter.onError(new Throwable());
                    } else {
                        emitter.onNext(new C545480LKt(effect2, null));
                    }
                    emitter.onComplete();
                }
            }

            @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListener
            public final void onFail(Effect effect, ExceptionResult e) {
                Intrinsics.checkNotNullParameter(e, "e");
                if (emitter.isDisposed()) {
                    return;
                }
                if (e.getErrorCode() != 2002 && e.getErrorCode() != 2004) {
                    emitter.onNext(new C545480LKt(null, reopenRecordNavigator.LIZ.getString(R.string.__res_0x7f112209)));
                } else {
                    emitter.onNext(new C545480LKt(null, reopenRecordNavigator.LIZ.getString(R.string.__res_0x7f11220b)));
                }
                emitter.onComplete();
            }
        });
    }

    public static final void subscribe$1(AOSubscribeS85S1100000_18 aOSubscribeS85S1100000_18, final ObservableEmitter emitter) {
        Intrinsics.checkNotNullParameter(emitter, "emitter");
        C0GU1 c0gu1LIZIZ = EffectPlatformExtension.LIZIZ(((ReopenRecordNavigatorByDataProvider) aOSubscribeS85S1100000_18.l1).LIZ, true, null);
        String str = aOSubscribeS85S1100000_18.s0;
        final ReopenRecordNavigatorByDataProvider reopenRecordNavigatorByDataProvider = (ReopenRecordNavigatorByDataProvider) aOSubscribeS85S1100000_18.l1;
        c0gu1LIZIZ.LJIIJJI(str, null, new IFetchEffectListener() { // from class: X.0ThU
            @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListener
            public final void onStart(Effect effect) {
            }

            @Override // com.ss.android.ugc.effectmanager.common.task.IEffectPlatformBaseListener
            public final void onSuccess(Effect effect) {
                Effect effect2 = effect;
                if (!emitter.isDisposed()) {
                    if (effect2 == null) {
                        emitter.onError(new Throwable());
                    } else {
                        emitter.onNext(new C545480LKt(effect2, null));
                    }
                    emitter.onComplete();
                }
            }

            @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListener
            public final void onFail(Effect effect, ExceptionResult e) {
                Intrinsics.checkNotNullParameter(e, "e");
                if (emitter.isDisposed()) {
                    return;
                }
                if (e.getErrorCode() != 2002 && e.getErrorCode() != 2004) {
                    emitter.onNext(new C545480LKt(null, reopenRecordNavigatorByDataProvider.LIZ.getString(R.string.__res_0x7f112209)));
                } else {
                    emitter.onNext(new C545480LKt(null, reopenRecordNavigatorByDataProvider.LIZ.getString(R.string.__res_0x7f11220b)));
                }
                emitter.onComplete();
            }
        });
    }

    public AOSubscribeS85S1100000_18(Object obj, String str, int i) {
        this.$t = i;
        this.l1 = obj;
        this.s0 = str;
    }
}
