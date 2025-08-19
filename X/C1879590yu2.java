package X;

import Y.ACallableS130S0200000_37;
import Y.ACallableS4S2000000_17;
import Y.AConsumerS124S0100000_37;
import Y.AContinuationS300S0200000_12;
import android.content.Context;
import android.text.TextUtils;
import androidx.fragment.app.FragmentActivity;
import bolts.Task;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.socialbase.downloader.downloader.Downloader;
import com.ss.android.socialbase.downloader.model.DownloadTask;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.music.MusicServiceV2Impl;
import com.ss.android.ugc.aweme.music.service.IMusicServiceV2;
import com.ss.android.ugc.aweme.musicStream.MusicDownloadUseUrlKey;
import com.ss.android.ugc.aweme.musicStream.MusicSupportStreamDownload;
import com.ss.android.ugc.aweme.out.AVServiceImpl;
import com.ss.android.ugc.aweme.services.IFoundationAVService;
import com.ss.android.ugc.aweme.shortvideo.AVMusic;
import com.ss.android.ugc.aweme.shortvideo.StickPointMusicAlg;
import com.ss.android.ugc.aweme.shortvideo.cut.stickingpoint.StickPointMobUtilsKt;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.ss.android.ugc.music_legacy.MusicProviderConfig;
import com.ss.android.ugc.tools.utils.FileUtils;
import com.ss.android.vesdk.VEUtils;
import io.reactivex.Observable;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS1S1210100_17;
import kotlin.jvm.internal.ALambdaS31S0200100_17;
import kotlin.jvm.internal.ALambdaS510S0200000_37;
import kotlin.jvm.internal.ALambdaS99S1200000_17;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0yu2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1879590yu2 {
    public static final CompositeDisposable LIZ = new CompositeDisposable();
    public static final List<DownloadTask> LIZIZ = new ArrayList();
    public static final CopyOnWriteArrayList<C1879530ytw> LIZJ = new CopyOnWriteArrayList<>();

    public static void LJ(final IFoundationAVService.IFetchResourcesListener iFetchResourcesListener) {
        if (C1900810zSG.LIZJ) {
            if (iFetchResourcesListener != null) {
                iFetchResourcesListener.onSuccess(C1900810zSG.LIZLLL);
            }
        } else {
            AVServiceImpl.LIZIZ().fetchResourcesNeededByRequirements(new String[]{"VideoMontage"}, new IFoundationAVService.IFetchResourcesListener() { // from class: X.0yu3
                @Override // com.ss.android.ugc.aweme.services.IFoundationAVService.IFetchResourcesListener
                public final void onFailed(Exception e) {
                    Intrinsics.checkNotNullParameter(e, "e");
                    Task.call(new ACallableS130S0200000_37(e, iFetchResourcesListener, 7), Task.UI_THREAD_EXECUTOR);
                }

                @Override // com.ss.android.ugc.aweme.services.IFoundationAVService.IFetchResourcesListener
                public final void onSuccess(String[] requirements) {
                    Intrinsics.checkNotNullParameter(requirements, "requirements");
                    Task.call(new ACallableS130S0200000_37(iFetchResourcesListener, requirements, 8), Task.UI_THREAD_EXECUTOR);
                }
            });
        }
    }

    public static void LJI(Context context) {
        LIZ.clear();
        Iterator it = ((ArrayList) LIZIZ).iterator();
        while (it.hasNext()) {
            Downloader.getInstance(context).cancel(((DownloadTask) it.next()).getDownloadId());
        }
    }

    public static void LJFF(AVMusic aVMusic, C1879540ytx c1879540ytx) {
        String strLJFF = C1900810zSG.LJFF(aVMusic);
        String strLJ = C1900810zSG.LJ(aVMusic);
        C0S6S c0s6s = C0S6S.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getMusicDefaultAlgorithm start ");
        sb.append(strLJFF);
        sb.append(" - ");
        sb.append(strLJ);
        C1G59.LJIILIIL(c0s6s, StringBuilderCache.release(sb));
        if (!C720120S6l.LIZ(strLJFF) && !FileUtils.LIZJ(strLJFF)) {
            c1879540ytx.LIZ(aVMusic, false);
        } else if (TextUtils.isEmpty(strLJ)) {
            c1879540ytx.LIZ(aVMusic, false);
        } else {
            Task.callInBackground(new ACallableS4S2000000_17(strLJFF, strLJ, 1)).continueWith(new AContinuationS300S0200000_12(c1879540ytx, aVMusic, 6), Task.UI_THREAD_EXECUTOR);
        }
    }

    public static Disposable LIZJ(Context context, AVMusic aVMusic, final InterfaceC1879520ytv interfaceC1879520ytv) {
        final WeakReference weakReference = new WeakReference(context);
        Disposable disposableLIZIZ = LIZIZ(false, weakReference, aVMusic, false, new C1879540ytx() { // from class: X.0ytt
            @Override // X.C1879540ytx, X.InterfaceC1879520ytv
            public final void LIZIZ(AVMusic aVMusic2, boolean z) {
                C0S6S c0s6s = C0S6S.LIZIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("musicDownloadFinish ");
                sb.append(z);
                C1G59.LJIILIIL(c0s6s, StringBuilderCache.release(sb));
                if (z) {
                    InterfaceC1879520ytv interfaceC1879520ytv2 = interfaceC1879520ytv;
                    if (interfaceC1879520ytv2 != null) {
                        interfaceC1879520ytv2.LIZIZ(aVMusic2, true);
                    }
                    CompositeDisposable compositeDisposable = C1879590yu2.LIZ;
                    WeakReference<Context> weakReference2 = weakReference;
                    final InterfaceC1879520ytv interfaceC1879520ytv3 = interfaceC1879520ytv;
                    C1879590yu2.LIZ(weakReference2, aVMusic2, new C1879540ytx() { // from class: X.0ytu
                        @Override // X.C1879540ytx, X.InterfaceC1879520ytv
                        public final void LIZ(AVMusic aVMusic3, boolean z2) {
                            InterfaceC1879520ytv interfaceC1879520ytv4 = interfaceC1879520ytv3;
                            if (interfaceC1879520ytv4 != null) {
                                interfaceC1879520ytv4.LIZ(aVMusic3, z2);
                            }
                        }
                    });
                    return;
                }
                InterfaceC1879520ytv interfaceC1879520ytv4 = interfaceC1879520ytv;
                if (interfaceC1879520ytv4 == null) {
                    return;
                }
                interfaceC1879520ytv4.LIZIZ(aVMusic2, false);
            }
        });
        if (disposableLIZIZ != null) {
            LIZ.add(disposableLIZIZ);
        }
        return disposableLIZIZ;
    }

    public static void LIZ(WeakReference context, final AVMusic aVMusic, final C1879540ytx c1879540ytx) {
        Intrinsics.checkNotNullParameter(context, "context");
        C0S6S c0s6s = C0S6S.LIZIZ;
        C1G59.LJIILIIL(c0s6s, "downloadMusicAlgorithmFile start");
        if (aVMusic != null && aVMusic.getStickPointMusicAlg() != null) {
            C1900370zRY c1900370zRY = new C1900370zRY();
            c1900370zRY.LIZLLL = new InterfaceC1879410ytk() { // from class: X.0ytm
                @Override // X.InterfaceC1879410ytk
                public final void LIZ(StickPointMusicAlg stickPointMusicAlg, boolean z) {
                    Boolean boolValueOf;
                    C0S6S c0s6s2 = C0S6S.LIZIZ;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("downloadMusicAlgorithmFile end ");
                    sb.append(z);
                    C1G59.LJIILIIL(c0s6s2, StringBuilderCache.release(sb));
                    if (z) {
                        if (stickPointMusicAlg != null) {
                            boolValueOf = Boolean.valueOf(stickPointMusicAlg.existOnSetAlgFile());
                        } else {
                            boolValueOf = null;
                        }
                        Intrinsics.checkNotNull(boolValueOf);
                        if (boolValueOf.booleanValue()) {
                            InterfaceC1879520ytv interfaceC1879520ytv = c1879540ytx;
                            if (interfaceC1879520ytv != null) {
                                interfaceC1879520ytv.LIZ(aVMusic, true);
                                return;
                            }
                            return;
                        }
                        C1G59.LJIILIIL(c0s6s2, "downloadMusicAlgorithmFile file not exist");
                        CompositeDisposable compositeDisposable = C1879590yu2.LIZ;
                        AVMusic aVMusic2 = aVMusic;
                        final InterfaceC1879520ytv interfaceC1879520ytv2 = c1879540ytx;
                        C1879590yu2.LJFF(aVMusic2, new C1879540ytx() { // from class: X.0ytn
                            @Override // X.C1879540ytx, X.InterfaceC1879520ytv
                            public final void LIZ(AVMusic aVMusic3, boolean z2) {
                                InterfaceC1879520ytv interfaceC1879520ytv3 = interfaceC1879520ytv2;
                                if (interfaceC1879520ytv3 != null) {
                                    interfaceC1879520ytv3.LIZ(aVMusic3, z2);
                                }
                            }
                        });
                        return;
                    }
                    C1G59.LJIILIIL(c0s6s2, "downloadMusicAlgorithmFile download failed");
                    CompositeDisposable compositeDisposable2 = C1879590yu2.LIZ;
                    AVMusic aVMusic3 = aVMusic;
                    final InterfaceC1879520ytv interfaceC1879520ytv3 = c1879540ytx;
                    C1879590yu2.LJFF(aVMusic3, new C1879540ytx() { // from class: X.0yto
                        @Override // X.C1879540ytx, X.InterfaceC1879520ytv
                        public final void LIZ(AVMusic aVMusic4, boolean z2) {
                            InterfaceC1879520ytv interfaceC1879520ytv4 = interfaceC1879520ytv3;
                            if (interfaceC1879520ytv4 != null) {
                                interfaceC1879520ytv4.LIZ(aVMusic4, z2);
                            }
                        }
                    });
                }
            };
            c1900370zRY.LIZIZ(aVMusic.getStickPointMusicAlg());
        } else {
            c1879540ytx.LIZ(aVMusic, false);
            C1G59.LJI(c0s6s, "downloadMusicAlgorithmFile error musicModel.stickPointMusicAlg is null");
        }
    }

    public static void LIZLLL(FragmentActivity context, AVMusic aVMusic, InterfaceC1879520ytv interfaceC1879520ytv, boolean z) {
        final C1879530ytw c1879530ytw;
        Intrinsics.checkNotNullParameter(context, "context");
        final WeakReference weakReference = new WeakReference(context);
        if (interfaceC1879520ytv == null) {
            c1879530ytw = null;
        } else {
            c1879530ytw = new C1879530ytw(interfaceC1879520ytv, weakReference);
            LIZJ.add(c1879530ytw);
        }
        Disposable disposableLIZIZ = LIZIZ(z, weakReference, aVMusic, true, new C1879540ytx() { // from class: X.0yts
            @Override // X.C1879540ytx, X.InterfaceC1879520ytv
            public final void LIZIZ(AVMusic aVMusic2, boolean z2) {
                C0S6S c0s6s = C0S6S.LIZIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("musicDownloadFinish ");
                sb.append(z2);
                C1G59.LJIILIIL(c0s6s, StringBuilderCache.release(sb));
                if (z2) {
                    InterfaceC1879520ytv interfaceC1879520ytv2 = c1879530ytw;
                    if (interfaceC1879520ytv2 != null) {
                        interfaceC1879520ytv2.LIZIZ(aVMusic2, true);
                    }
                    CompositeDisposable compositeDisposable = C1879590yu2.LIZ;
                    WeakReference<Context> weakReference2 = weakReference;
                    final InterfaceC1879520ytv interfaceC1879520ytv3 = c1879530ytw;
                    C1879590yu2.LIZ(weakReference2, aVMusic2, new C1879540ytx() { // from class: X.0ytp
                        @Override // X.C1879540ytx, X.InterfaceC1879520ytv
                        public final void LIZ(AVMusic aVMusic3, boolean z3) {
                            StickPointMusicAlg stickPointMusicAlg;
                            if (z3) {
                                if (aVMusic3 != null && (stickPointMusicAlg = aVMusic3.getStickPointMusicAlg()) != null && stickPointMusicAlg.existOnSetAlgFile()) {
                                    InterfaceC1879520ytv interfaceC1879520ytv4 = interfaceC1879520ytv3;
                                    if (interfaceC1879520ytv4 != null) {
                                        interfaceC1879520ytv4.LIZ(aVMusic3, true);
                                        return;
                                    }
                                    return;
                                }
                                C1G59.LJIILIIL(C0S6S.LIZIZ, "downloadMusicAlgorithmFile file not exist");
                                CompositeDisposable compositeDisposable2 = C1879590yu2.LIZ;
                                final InterfaceC1879520ytv interfaceC1879520ytv5 = interfaceC1879520ytv3;
                                C1879590yu2.LJFF(aVMusic3, new C1879540ytx() { // from class: X.0ytq
                                    @Override // X.C1879540ytx, X.InterfaceC1879520ytv
                                    public final void LIZ(AVMusic aVMusic4, boolean z4) {
                                        InterfaceC1879520ytv interfaceC1879520ytv6 = interfaceC1879520ytv5;
                                        if (interfaceC1879520ytv6 != null) {
                                            interfaceC1879520ytv6.LIZ(aVMusic4, z4);
                                        }
                                    }
                                });
                                return;
                            }
                            CompositeDisposable compositeDisposable3 = C1879590yu2.LIZ;
                            final InterfaceC1879520ytv interfaceC1879520ytv6 = interfaceC1879520ytv3;
                            C1879590yu2.LJFF(aVMusic3, new C1879540ytx() { // from class: X.0ytr
                                @Override // X.C1879540ytx, X.InterfaceC1879520ytv
                                public final void LIZ(AVMusic aVMusic4, boolean z4) {
                                    InterfaceC1879520ytv interfaceC1879520ytv7 = interfaceC1879520ytv6;
                                    if (interfaceC1879520ytv7 != null) {
                                        interfaceC1879520ytv7.LIZ(aVMusic4, z4);
                                    }
                                }
                            });
                        }
                    });
                    return;
                }
                InterfaceC1879520ytv interfaceC1879520ytv4 = c1879530ytw;
                if (interfaceC1879520ytv4 == null) {
                    return;
                }
                interfaceC1879520ytv4.LIZIZ(aVMusic2, false);
            }
        });
        if (disposableLIZIZ != null) {
            LIZ.add(disposableLIZIZ);
        }
    }

    public static Disposable LIZIZ(boolean z, WeakReference weakReference, final AVMusic aVMusic, boolean z2, C1879540ytx c1879540ytx) {
        final String strLIZJ;
        boolean z3;
        Observable observableCreate;
        String urlKey;
        final long jCurrentTimeMillis = System.currentTimeMillis();
        C0S6S c0s6s = C0S6S.LIZIZ;
        C1G59.LJIILIIL(c0s6s, "downloadMusicFile start");
        String urlKey2 = null;
        if (aVMusic != null && !TextUtils.isEmpty(aVMusic.getMusicId())) {
            UrlModel urlModel = aVMusic.playUrl;
            if (urlModel != null) {
                strLIZJ = C2259911DQs.LIZJ(urlModel);
            } else {
                strLIZJ = null;
            }
            if (MusicSupportStreamDownload.LIZ() && strLIZJ != null && !StringsKt__StringsKt.isBlank(strLIZJ)) {
                if (z2) {
                    MusicProviderConfig musicProviderConfig = MusicProviderConfig.getInstance();
                    UrlModel urlModel2 = aVMusic.playUrl;
                    String musicId = aVMusic.getMusicId();
                    musicProviderConfig.getClass();
                    String strLIZJ2 = MusicProviderConfig.LIZJ(urlModel2, musicId);
                    C730780Sen c730780Sen = C730780Sen.LIZ;
                    UrlModel urlModel3 = aVMusic.playUrl;
                    if (urlModel3 != null) {
                        urlKey = urlModel3.getUrlKey();
                    } else {
                        urlKey = null;
                    }
                    String strLJFF = c730780Sen.LJFF(strLIZJ, urlKey);
                    if (!z) {
                        if (com.ss.android.ugc.aweme.utils.FileUtils.LIZ(strLIZJ2)) {
                            strLIZJ = strLIZJ2;
                        } else if (StringExtKt.isNotNullOrEmpty(strLJFF)) {
                            strLIZJ = strLJFF;
                        }
                        aVMusic.path = strLIZJ;
                    }
                    C432510Gqs c432510Gqs = C432510Gqs.LIZIZ;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("skip stream download, musicModel.path=$");
                    sb.append(aVMusic.path);
                    C1G59.LJIILJJIL(c432510Gqs, "EditMusicStream", StringBuilderCache.release(sb));
                    c1879540ytx.LIZIZ(aVMusic, true);
                    return null;
                }
                C1G59.LJIILJJIL(C432510Gqs.LIZIZ, "EditMusicStream", "stick point use music stream");
                C730780Sen c730780Sen2 = C730780Sen.LIZ;
                UrlModel urlModel4 = aVMusic.playUrl;
                if (urlModel4 != null) {
                    urlKey2 = urlModel4.getUrlKey();
                }
                String strLJFF2 = c730780Sen2.LJFF(strLIZJ, urlKey2);
                if (strLJFF2 != null && !StringsKt__StringsKt.isBlank(strLJFF2)) {
                    observableCreate = Observable.fromCallable(new Callable() { // from class: X.0SFk
                        @Override // java.util.concurrent.Callable
                        public final Object call() {
                            String urlKey3;
                            String musicId2 = aVMusic.getMusicId();
                            Intrinsics.checkNotNullExpressionValue(musicId2, "<get-musicId>(...)");
                            String str = strLIZJ;
                            str.toString();
                            StickPointMobUtilsKt.LIZ(musicId2, str, true, System.currentTimeMillis() - jCurrentTimeMillis, true, true, null);
                            AVMusic aVMusic2 = aVMusic;
                            C730780Sen c730780Sen3 = C730780Sen.LIZ;
                            String str2 = strLIZJ;
                            UrlModel urlModel5 = aVMusic2.playUrl;
                            if (urlModel5 != null) {
                                urlKey3 = urlModel5.getUrlKey();
                            } else {
                                urlKey3 = null;
                            }
                            return TuplesKt.to(aVMusic2, String.valueOf(c730780Sen3.LJFF(str2, urlKey3)));
                        }
                    });
                    Intrinsics.checkNotNullExpressionValue(observableCreate, "fromCallable(...)");
                } else {
                    observableCreate = Observable.create(new ObservableOnSubscribe() { // from class: X.0SAd
                        @Override // io.reactivex.ObservableOnSubscribe
                        public final void subscribe(final ObservableEmitter<Pair<AVMusic, String>> it) {
                            UrlModel urlModel5;
                            Intrinsics.checkNotNullParameter(it, "it");
                            final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
                            C730780Sen c730780Sen3 = C730780Sen.LIZ;
                            String str = strLIZJ;
                            String urlKey3 = null;
                            if (MusicDownloadUseUrlKey.LIZ() && (urlModel5 = aVMusic.playUrl) != null) {
                                urlKey3 = urlModel5.getUrlKey();
                            }
                            final AVMusic aVMusic2 = aVMusic;
                            final long j = jCurrentTimeMillis;
                            c730780Sen3.LJI(new InterfaceC730810Seq() { // from class: X.0Riz
                                public boolean LIZ;

                                @Override // X.InterfaceC730810Seq
                                public final void onConnected(String str2) {
                                }

                                @Override // X.InterfaceC730810Seq
                                public final void onProgress(String str2, float f) {
                                }

                                @Override // X.InterfaceC730810Seq
                                public final void onFinished(String str2) {
                                    if (!this.LIZ) {
                                        if (str2 != null && !StringsKt__StringsKt.isBlank(str2)) {
                                            it.onNext(TuplesKt.to(aVMusic2, str2));
                                            it.onComplete();
                                        } else {
                                            it.tryOnError(new Exception("onFinished failed"));
                                        }
                                    }
                                    this.LIZ = true;
                                    String musicId2 = aVMusic2.getMusicId();
                                    Intrinsics.checkNotNullExpressionValue(musicId2, "<get-musicId>(...)");
                                    StickPointMobUtilsKt.LIZ(musicId2, String.valueOf(str2), true, System.currentTimeMillis() - j, true, false, null);
                                }

                                @Override // X.InterfaceC730810Seq
                                public final void onOpenResult(String str2, boolean z4) {
                                    if (str2 != null && !StringsKt__StringsKt.isBlank(str2) && z4) {
                                        it.onNext(TuplesKt.to(aVMusic2, str2));
                                        it.onComplete();
                                    } else {
                                        it.tryOnError(new Exception("onOpenResult failed"));
                                    }
                                    this.LIZ = true;
                                    booleanRef.element = true;
                                    String musicId2 = aVMusic2.getMusicId();
                                    Intrinsics.checkNotNullExpressionValue(musicId2, "<get-musicId>(...)");
                                    StickPointMobUtilsKt.LIZJ(musicId2, String.valueOf(str2), true, System.currentTimeMillis() - j, true, null);
                                }

                                @Override // X.InterfaceC730810Seq
                                public final void onError(String str2, int i, int i2, String str3) {
                                    it.tryOnError(new Exception(str3));
                                    StickPointMobUtilsKt.LIZIZ(aVMusic2.getMusicId(), String.valueOf(str2), booleanRef.element, System.currentTimeMillis() - j, true, null);
                                }
                            }, str, urlKey3);
                        }
                    });
                    Intrinsics.checkNotNullExpressionValue(observableCreate, "create(...)");
                }
                return observableCreate.subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS124S0100000_37((Function1) new ALambdaS99S1200000_17(aVMusic, strLIZJ, c1879540ytx, 2), 40), new AConsumerS124S0100000_37((Function1) new ALambdaS510S0200000_37(c1879540ytx, aVMusic, 70), 40));
            }
            String strLJFF3 = C1900810zSG.LJFF(aVMusic);
            if (strLJFF3 != null && FileUtils.LIZJ(strLJFF3) && VEUtils.getAudioFileInfo(strLJFF3) != null) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (z3) {
                if (!z) {
                    aVMusic.path = strLJFF3;
                }
                String musicId2 = aVMusic.getMusicId();
                Intrinsics.checkNotNullExpressionValue(musicId2, "<get-musicId>(...)");
                UrlModel playUrl = aVMusic.playUrl;
                Intrinsics.checkNotNullExpressionValue(playUrl, "playUrl");
                StickPointMobUtilsKt.LIZ(musicId2, String.valueOf(C2259911DQs.LIZJ(playUrl)), false, System.currentTimeMillis() - jCurrentTimeMillis, true, true, null);
                c1879540ytx.LIZIZ(aVMusic, true);
                C1G59.LJIILIIL(c0s6s, "downloadMusicFile checkAudioFileValidity success");
                return null;
            }
            FileUtils.LJIJI(strLJFF3);
            IMusicServiceV2 iMusicServiceV2LIZJ = MusicServiceV2Impl.LIZJ();
            String musicId3 = aVMusic.getMusicId();
            Intrinsics.checkNotNullExpressionValue(musicId3, "<get-musicId>(...)");
            return iMusicServiceV2LIZJ.fetchMusicDetailWithDownload(musicId3, 3, false, null).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS124S0100000_37((Function1) new ALambdaS1S1210100_17(strLJFF3, c1879540ytx, aVMusic, z, jCurrentTimeMillis, 0), 40), new AConsumerS124S0100000_37((Function1) new ALambdaS31S0200100_17(c1879540ytx, aVMusic, jCurrentTimeMillis, 0), 40));
        }
        c1879540ytx.LIZIZ(aVMusic, false);
        C1G59.LJIILIIL(c0s6s, "downloadMusicFile error musicModel is null");
        return null;
    }
}
