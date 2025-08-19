package X;

import Y.AFunctionS461S0100000_28;
import android.content.Context;
import android.text.TextUtils;
import com.ss.android.ugc.aweme.music.tools.download.MusicAndEffectDownload__MusicAndEffectDownloadExtensionKt$provideEffectDownloadObservable$1;
import com.ss.android.ugc.aweme.shortvideo.model.MusicModel;
import com.ss.android.ugc.aweme.shortvideo.model.MusicWaveBean;
import com.ss.android.ugc.aweme.shortvideo.model.ReuseMobParamModel;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.music_legacy.DownloadException;
import io.reactivex.Observable;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.BiFunction;
import io.reactivex.functions.Consumer;
import io.reactivex.subjects.PublishSubject;
import java.util.Map;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS441S0000000_28;
import kotlin.jvm.internal.ALambdaS912S0100000_28;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0kxd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public abstract class AbstractC1343660kxd implements InterfaceC1343540kxR {
    public final Context LIZ;
    public String LIZIZ;
    public final MusicModel LIZJ;
    public final C1DRP LIZLLL;
    public final boolean LJ;
    public Effect LJFF;
    public Disposable LJI;
    public Disposable LJII;
    public C1343650kxc LJIIIIZZ;

    public abstract void LIZIZ(Map<String, String> map, InterfaceC1343690kxg interfaceC1343690kxg, boolean z);

    public abstract Consumer<C1343670kxe> LIZJ();

    public abstract Consumer<C1343680kxf> LIZLLL();

    @Override // X.InterfaceC1343540kxR
    public final void dispose() {
        Disposable disposable = this.LJI;
        if (disposable != null && (!disposable.isDisposed())) {
            disposable.dispose();
        }
        Disposable disposable2 = this.LJII;
        if (disposable2 != null && (!disposable2.isDisposed())) {
            disposable2.dispose();
        }
    }

    public final void LJ(Map<String, String> map, final ReuseMobParamModel reuseMobParamModel) {
        final PublishSubject publishSubjectCreate = PublishSubject.create();
        Intrinsics.checkNotNullExpressionValue(publishSubjectCreate, "create(...)");
        Disposable disposableSubscribe = publishSubjectCreate.subscribe(LIZJ());
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
        this.LJI = disposableSubscribe;
        final C1DRP musicFetcher = this.LIZLLL;
        final MusicModel musicModel = this.LIZJ;
        final boolean z = this.LJ;
        Intrinsics.checkNotNullParameter(musicFetcher, "musicFetcher");
        Observable observableCreate = Observable.create(new ObservableOnSubscribe(reuseMobParamModel, musicFetcher, publishSubjectCreate, z) { // from class: X.0kxi
            public final /* synthetic */ ReuseMobParamModel LIZIZ;
            public final /* synthetic */ C1DRP LIZJ;
            public final /* synthetic */ AbstractC1633080sUR<C1343670kxe> LIZLLL;

            @Override // io.reactivex.ObservableOnSubscribe
            public final void subscribe(final ObservableEmitter<C1343680kxf> emitter) {
                Intrinsics.checkNotNullParameter(emitter, "emitter");
                MusicModel musicModel2 = this.LIZ;
                if (musicModel2 == null) {
                    emitter.onNext(new C1343680kxf(null, null, -103, null, null, null, null, 123));
                    emitter.onComplete();
                    ReuseMobParamModel reuseMobParamModel2 = this.LIZIZ;
                    if (reuseMobParamModel2 != null) {
                        reuseMobParamModel2.setDownloadMusicDuration(-1L);
                        return;
                    }
                    return;
                }
                C1DRP c1drp = this.LIZJ;
                final AbstractC1633080sUR<C1343670kxe> abstractC1633080sUR = this.LIZLLL;
                final ReuseMobParamModel reuseMobParamModel3 = this.LIZIZ;
                if (!c1drp.LIZ(musicModel2, new InterfaceC20148213ll() { // from class: X.0kxj
                    @Override // X.InterfaceC20148213ll
                    public final void onCancel() {
                    }

                    @Override // X.InterfaceC20148213ll
                    public final void onStart() {
                        abstractC1633080sUR.onNext(new C1343670kxe(-100, -102, (Effect) null, 12));
                    }

                    @Override // X.InterfaceC20148213ll
                    public final void onProgress(int i) {
                        abstractC1633080sUR.onNext(new C1343670kxe(-100, i, (Effect) null, 12));
                    }

                    @Override // X.InterfaceC20148213ll
                    public final void LIZIZ(DownloadException error) {
                        Intrinsics.checkNotNullParameter(error, "error");
                        emitter.onNext(new C1343680kxf(null, null, -103, error, null, null, null, 115));
                        emitter.onComplete();
                        ReuseMobParamModel reuseMobParamModel4 = reuseMobParamModel3;
                        if (reuseMobParamModel4 != null) {
                            reuseMobParamModel4.setDownloadMusicDuration(-1L);
                        }
                    }

                    @Override // X.InterfaceC20148213ll
                    public final void LIZ(String musicFile, MusicWaveBean musicWaveBean) {
                        Intrinsics.checkNotNullParameter(musicFile, "musicFile");
                        emitter.onNext(new C1343680kxf(musicFile, musicWaveBean, 100, null, null, null, null, 120));
                        emitter.onComplete();
                        ReuseMobParamModel reuseMobParamModel4 = reuseMobParamModel3;
                        if (reuseMobParamModel4 != null) {
                            reuseMobParamModel4.setDownloadMusicDuration(System.currentTimeMillis() - reuseMobParamModel4.getStartPreloadTime());
                        }
                    }
                }, true)) {
                    emitter.onNext(new C1343680kxf(null, null, -103, new DownloadException(-1, "don`t start download music"), null, null, null, 115));
                    emitter.onComplete();
                }
            }
        });
        Intrinsics.checkNotNullExpressionValue(observableCreate, "create(...)");
        Context context = this.LIZ;
        String str = this.LIZIZ;
        Effect effect = this.LJFF;
        Intrinsics.checkNotNullParameter(context, "context");
        Observable observableCreate2 = Observable.create(new MusicAndEffectDownload__MusicAndEffectDownloadExtensionKt$provideEffectDownloadObservable$1(context, reuseMobParamModel, effect, publishSubjectCreate, str, map));
        Intrinsics.checkNotNullExpressionValue(observableCreate2, "create(...)");
        Observable map2 = observableCreate2.map(new AFunctionS461S0100000_28(new ALambdaS912S0100000_28(this, 264), 8));
        final AFLambdaS441S0000000_28 aFLambdaS441S0000000_28 = AFLambdaS441S0000000_28.get$arr$(5);
        Disposable disposableSubscribe2 = Observable.zip(observableCreate, map2, new BiFunction(aFLambdaS441S0000000_28) { // from class: X.0kxh
            public final /* synthetic */ Function2 LIZ;

            {
                Intrinsics.checkNotNullParameter(aFLambdaS441S0000000_28, "function");
                this.LIZ = aFLambdaS441S0000000_28;
            }

            @Override // io.reactivex.functions.BiFunction
            public final /* synthetic */ Object apply(Object obj, Object obj2) {
                return this.LIZ.invoke(obj, obj2);
            }
        }).subscribe(LIZLLL());
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe2, "subscribe(...)");
        this.LJII = disposableSubscribe2;
    }

    @Override // X.InterfaceC1343540kxR
    public final void LIZ(Map<String, String> map, InterfaceC1343690kxg interfaceC1343690kxg, ReuseMobParamModel reuseMobParamModel, String str) {
        String id;
        if (this.LJIIIIZZ != null && interfaceC1343690kxg == null) {
            if (!TextUtils.isEmpty(str)) {
                this.LIZIZ = str;
                return;
            }
            return;
        }
        if (this.LJI != null && this.LJII != null && Intrinsics.areEqual(this.LIZIZ, str)) {
            if (!TextUtils.isEmpty(str)) {
                this.LIZIZ = str;
            }
            Disposable disposable = this.LJII;
            Intrinsics.checkNotNull(disposable);
            if (disposable.isDisposed()) {
                C1343650kxc c1343650kxc = this.LJIIIIZZ;
                if (c1343650kxc != null) {
                    c1343650kxc.LIZLLL(interfaceC1343690kxg);
                }
                this.LJI = null;
                this.LJII = null;
                return;
            }
            LIZIZ(map, interfaceC1343690kxg, this.LJ);
            return;
        }
        Effect effect = this.LJFF;
        if (effect != null) {
            id = effect.getId();
        } else {
            id = null;
        }
        if (!TextUtils.equals(id, str)) {
            this.LJFF = null;
        }
        if (!TextUtils.isEmpty(str)) {
            this.LIZIZ = str;
        }
        this.LJIIIIZZ = new C1343650kxc(interfaceC1343690kxg);
        LJ(map, reuseMobParamModel);
    }

    public AbstractC1343660kxd(Context context, String str, MusicModel musicModel, C1DRP musicFetcher, boolean z) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(musicFetcher, "musicFetcher");
        this.LIZ = context;
        this.LIZIZ = str;
        this.LIZJ = musicModel;
        this.LIZLLL = musicFetcher;
        this.LJ = z;
    }
}
