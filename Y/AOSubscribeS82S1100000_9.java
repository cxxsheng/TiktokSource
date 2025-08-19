package Y;

import X.C0GDR;
import X.C0GU1;
import X.C0HQ8;
import X.C430020Gmr;
import X.C500380Jd3;
import X.C520620KNd;
import X.InterfaceC2259851DQm;
import android.text.TextUtils;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.shortvideo.AVMusic;
import com.ss.android.ugc.aweme.social.music.MusicVideoEditGenerator;
import com.ss.android.ugc.aweme.tools.infini.smartbeauty.InfiniSmartBeautyUIComponent;
import com.ss.android.ugc.aweme.tools.live.sticker.LiveStickerModule;
import com.ss.android.ugc.aweme.video.FileHelper;
import com.ss.android.ugc.effectmanager.common.task.ExceptionResult;
import com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListener;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.musicprovider.dependencies.IMusicExternalServiceKt;
import com.ss.android.ugc.tools.utils.FileAdapterUtils;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;
import java.io.File;
import java.util.List;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public class AOSubscribeS82S1100000_9 implements ObservableOnSubscribe {
    public final int $t;
    public Object l1;
    public String s0;

    @Override // io.reactivex.ObservableOnSubscribe
    public final void subscribe(ObservableEmitter<C430020Gmr> observableEmitter) {
        switch (this.$t) {
            case 0:
                subscribe$0(this, observableEmitter);
                break;
            case 1:
                subscribe$1(this, observableEmitter);
                break;
            case 2:
                subscribe$2(this, observableEmitter);
                break;
            case 3:
                subscribe$3(this, observableEmitter);
                break;
            case 4:
                subscribe$4(this, observableEmitter);
                break;
            case 5:
                subscribe$5(this, observableEmitter);
                break;
            case 6:
                subscribe$6(this, observableEmitter);
                break;
        }
    }

    public static final void subscribe$2(AOSubscribeS82S1100000_9 aOSubscribeS82S1100000_9, final ObservableEmitter it) {
        Intrinsics.checkNotNullParameter(it, "it");
        ((C0GDR) ((MusicVideoEditGenerator) aOSubscribeS82S1100000_9.l1).LJIIIIZZ.getValue()).LJIIJJI(aOSubscribeS82S1100000_9.s0, null, new IFetchEffectListener() { // from class: X.0G2d
            @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListener
            public final void onStart(Effect effect) {
            }

            @Override // com.ss.android.ugc.effectmanager.common.task.IEffectPlatformBaseListener
            public final void onSuccess(Effect effect) {
                ObservableEmitter<List<Effect>> observableEmitter = it;
                Intrinsics.checkNotNull(effect);
                observableEmitter.onNext(CollectionsKt__CollectionsJVMKt.listOf(effect));
                it.onComplete();
            }

            @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListener
            public final void onFail(Effect effect, ExceptionResult e) {
                Intrinsics.checkNotNullParameter(e, "e");
                it.onNext(CollectionsKt__CollectionsKt.emptyList());
                it.onComplete();
            }
        });
    }

    public static final void subscribe$5(AOSubscribeS82S1100000_9 aOSubscribeS82S1100000_9, final ObservableEmitter it) {
        Intrinsics.checkNotNullParameter(it, "it");
        ((InfiniSmartBeautyUIComponent) aOSubscribeS82S1100000_9.l1).f.downloadEffect(aOSubscribeS82S1100000_9.s0, new IFetchEffectListener() { // from class: X.0G2x
            @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListener
            public final void onStart(Effect effect) {
                C1G59.LIZLLL(C1776250wDM.LIZIZ, "InfiniSmartBeauty", "downloadEffectByID start");
            }

            @Override // com.ss.android.ugc.effectmanager.common.task.IEffectPlatformBaseListener
            public final void onSuccess(Effect effect) {
                C1776250wDM c1776250wDM = C1776250wDM.LIZIZ;
                C1G59.LIZLLL(c1776250wDM, "InfiniSmartBeauty", "downloadEffectByID onSuccess");
                if (!it.isDisposed()) {
                    if (effect != null) {
                        it.onNext(effect);
                    } else {
                        it.onError(new Throwable("effect is empty!"));
                    }
                    it.onComplete();
                    return;
                }
                C1G59.LJII(c1776250wDM, "InfiniSmartBeauty", "downloadEffectByID onSuccess observable is disposed");
            }

            @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListener
            public final void onFail(Effect effect, ExceptionResult e) {
                Intrinsics.checkNotNullParameter(e, "e");
                C1776250wDM c1776250wDM = C1776250wDM.LIZIZ;
                C1G59.LIZLLL(c1776250wDM, "InfiniSmartBeauty", "downloadEffectByID onFail");
                if (!it.isDisposed()) {
                    it.onError(new Throwable(e.toString()));
                    it.onComplete();
                } else {
                    C1G59.LJII(c1776250wDM, "InfiniSmartBeauty", "downloadEffectByID onFail observable is disposed");
                }
            }
        });
    }

    public static final void subscribe$3(AOSubscribeS82S1100000_9 aOSubscribeS82S1100000_9, final ObservableEmitter emitter) {
        Intrinsics.checkNotNullParameter(emitter, "emitter");
        if (TextUtils.isEmpty(aOSubscribeS82S1100000_9.s0)) {
            emitter.onError(new Throwable("effectId is empty"));
            emitter.onComplete();
        } else {
            ((C0GU1) aOSubscribeS82S1100000_9.l1).LJIIJJI(aOSubscribeS82S1100000_9.s0, null, new IFetchEffectListener() { // from class: X.0G2w
                @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListener
                public final void onStart(Effect effect) {
                }

                @Override // com.ss.android.ugc.effectmanager.common.task.IEffectPlatformBaseListener
                public final void onSuccess(Effect effect) {
                    if (effect == null) {
                        emitter.onError(new Throwable("response is null"));
                    } else {
                        emitter.onNext(effect);
                    }
                    emitter.onComplete();
                }

                @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListener
                public final void onFail(Effect effect, ExceptionResult e) {
                    Intrinsics.checkNotNullParameter(e, "e");
                    emitter.onError(new Throwable(e.getException()));
                    emitter.onComplete();
                }
            });
        }
    }

    public static final void subscribe$4(AOSubscribeS82S1100000_9 aOSubscribeS82S1100000_9, ObservableEmitter it) {
        Intrinsics.checkNotNullParameter(it, "it");
        AVMusic aVMusic = (AVMusic) aOSubscribeS82S1100000_9.l1;
        InterfaceC2259851DQm interfaceC2259851DQmLJ = IMusicExternalServiceKt.LIZ().LJ();
        String strLIZIZ = null;
        if (interfaceC2259851DQmLJ != null) {
            String str = aOSubscribeS82S1100000_9.s0;
            UrlModel urlModel = ((AVMusic) aOSubscribeS82S1100000_9.l1).playUrl;
            if (urlModel != null) {
                strLIZIZ = urlModel.getUrlKey();
            }
            strLIZIZ = interfaceC2259851DQmLJ.LIZIZ(str, strLIZIZ);
        }
        it.onNext(TuplesKt.to(aVMusic, String.valueOf(strLIZIZ)));
        it.onComplete();
    }

    public static final void subscribe$6(AOSubscribeS82S1100000_9 aOSubscribeS82S1100000_9, ObservableEmitter emitter) {
        Intrinsics.checkNotNullParameter(emitter, "emitter");
        MutableLiveData mutableLiveDataLJIJJ = ((LiveStickerModule) aOSubscribeS82S1100000_9.l1).r.i.LJIIIZ().LJIJJ(null, aOSubscribeS82S1100000_9.s0, true, false);
        mutableLiveDataLJIJJ.observe(((LiveStickerModule) aOSubscribeS82S1100000_9.l1).o, new AObjectS69S0200000_9(mutableLiveDataLJIJJ, emitter, 3));
    }

    public static final void subscribe$0(AOSubscribeS82S1100000_9 aOSubscribeS82S1100000_9, ObservableEmitter emitter) {
        Object objCreateFailure;
        String strRelease;
        String strRelease2;
        Intrinsics.checkNotNullParameter(emitter, "emitter");
        List list = (List) aOSubscribeS82S1100000_9.l1;
        String str = aOSubscribeS82S1100000_9.s0;
        try {
            int i = 0;
            for (Object obj : list) {
                int i2 = i + 1;
                if (i < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                String str2 = (String) obj;
                boolean z = true;
                if (str2.length() == 0) {
                    emitter.onNext(new C430020Gmr(str2, false, i, str2));
                } else {
                    String path = new File(str2).getPath();
                    Intrinsics.checkNotNullExpressionValue(path, "getPath(...)");
                    String strLJIILIIL = C0HQ8.LJIILIIL(path);
                    if (strLJIILIIL.length() == 0) {
                        strRelease = "";
                    } else {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append('.');
                        sb.append(strLJIILIIL);
                        strRelease = StringBuilderCache.release(sb);
                    }
                    C520620KNd c520620KNd = (C520620KNd) SettingsManager.getInstance().getValueSafely("poi_comment_settings", C520620KNd.class, null);
                    if (c520620KNd == null || c520620KNd.LJI() != 1) {
                        z = false;
                    }
                    if (!z) {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append(str);
                        sb2.append('/');
                        sb2.append(C500380Jd3.LIZ());
                        sb2.append(strRelease);
                        strRelease2 = StringBuilderCache.release(sb2);
                    } else {
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append(str);
                        sb3.append('/');
                        sb3.append(System.currentTimeMillis());
                        sb3.append(strRelease);
                        strRelease2 = StringBuilderCache.release(sb3);
                    }
                    boolean zLIZIZ = FileHelper.LIZIZ(str2, strRelease2);
                    if (!zLIZIZ) {
                        strRelease2 = str2;
                    }
                    emitter.onNext(new C430020Gmr(str2, zLIZIZ, i, strRelease2));
                }
                i = i2;
            }
            emitter.onComplete();
            objCreateFailure = Unit.INSTANCE;
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.p.br.h.PoiCommentDraftHelper$copyMaterialsToDir$disposable$1", "sub1", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
        if (thM1869exceptionOrNullimpl != null) {
            emitter.onError(thM1869exceptionOrNullimpl);
        }
    }

    public static final void subscribe$1(AOSubscribeS82S1100000_9 aOSubscribeS82S1100000_9, ObservableEmitter emitter) {
        Object objCreateFailure;
        Intrinsics.checkNotNullParameter(emitter, "emitter");
        List list = (List) aOSubscribeS82S1100000_9.l1;
        String str = aOSubscribeS82S1100000_9.s0;
        try {
            int i = 0;
            for (Object obj : list) {
                int i2 = i + 1;
                if (i < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                Pair pair = (Pair) obj;
                String str2 = (String) pair.getSecond();
                String str3 = (String) pair.getFirst();
                String strLJIILIIL = C0HQ8.LJIILIIL(str3);
                StringBuilder sb = StringBuilderCache.get();
                sb.append(str);
                sb.append('/');
                sb.append(C500380Jd3.LIZ());
                sb.append('.');
                sb.append(strLJIILIIL);
                String strRelease = StringBuilderCache.release(sb);
                FileHelper.LIZJ(strRelease, true);
                boolean zLIZJ = FileAdapterUtils.LIZJ(str2, strRelease);
                if (zLIZJ) {
                    str3 = strRelease;
                }
                emitter.onNext(new C430020Gmr(str2, zLIZJ, i, str3));
                i = i2;
            }
            emitter.onComplete();
            objCreateFailure = Unit.INSTANCE;
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.p.br.h.PoiCommentDraftHelper$copyMaterialsByUri$disposable$1", "sub1", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
        if (thM1869exceptionOrNullimpl != null) {
            emitter.onError(thM1869exceptionOrNullimpl);
        }
    }

    public AOSubscribeS82S1100000_9(Object obj, String str, int i) {
        this.$t = i;
        this.s0 = str;
        this.l1 = obj;
    }
}
