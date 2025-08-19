package X;

import Y.AActionS118S1100000_47;
import Y.AConsumerS106S0100000_19;
import Y.AConsumerS291S0200000_47;
import android.util.LruCache;
import com.bytedance.memoryx.StringBuilderCache;
import com.dragon.reader.lib.ReaderClient;
import com.dragon.reader.lib.datalevel.model.ChapterInfo;
import com.dragon.reader.lib.datalevel.model.OriginalContentResult;
import com.dragon.reader.lib.datalevel.model.Result;
import com.dragon.reader.lib.exception.ReaderException;
import com.dragon.reader.lib.interfaces.IReaderConfig;
import com.dragon.reader.lib.model.LayoutType;
import com.dragon.reader.lib.parserlevel.ChapterParserProxy;
import com.dragon.reader.lib.parserlevel.ReaderCacheManager;
import com.dragon.reader.lib.parserlevel.model.page.IDragonPage;
import com.dragon.reader.lib.support.OperationCanceledException;
import com.dragon.reader.lib.support.navigation.IRedirectProcessor;
import com.dragon.reader.lib.util.log.LogHelper;
import io.reactivex.Maybe;
import io.reactivex.MaybeEmitter;
import io.reactivex.MaybeOnSubscribe;
import io.reactivex.ObservableEmitter;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Consumer;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicLong;
import kotlin.TypeCastException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1BiW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public final class C2216651BiW implements InterfaceC2216111Bhe {
    public final LogHelper LIZIZ;
    public final AtomicLong LIZJ;
    public final LruCache<String, Maybe<OriginalContentResult>> LIZLLL;
    public final C2216691Bia LJ;
    public ChapterParserProxy LJFF;
    public C2216531BiK LJI;
    public final ReaderClient LJII;

    @Override // X.InterfaceC2216111Bhe
    public final void LIZIZ() {
        LogHelper logHelper = this.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("cleanOnDestroy ");
        sb.append(this);
        logHelper.info(StringBuilderCache.release(sb));
        LIZJ();
        this.LJFF = null;
        this.LJI = null;
    }

    @Override // X.InterfaceC2216111Bhe
    public final void LIZJ() {
        ArrayList arrayList;
        this.LIZIZ.info("disposeAllLayoutTask");
        C2216691Bia c2216691Bia = this.LJ;
        synchronized (c2216691Bia) {
            arrayList = new ArrayList();
            arrayList.addAll(C2216741Bif.LIZ(c2216691Bia.LIZIZ));
            Collection<C2216661BiX> collectionValues = c2216691Bia.LIZJ.values();
            Intrinsics.checkExpressionValueIsNotNull(collectionValues, "waitFinishTasks.values");
            arrayList.addAll(collectionValues);
            c2216691Bia.LIZJ.clear();
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            LJ((C2216661BiX) it.next());
        }
    }

    @Override // X.InterfaceC2216111Bhe
    public final void LIZ(String str) {
        C2216661BiX c2216661BiXRemove;
        if (str != null && str.length() != 0) {
            C2216691Bia c2216691Bia = this.LJ;
            synchronized (c2216691Bia) {
                c2216661BiXRemove = c2216691Bia.LIZIZ.remove(str);
                if (c2216661BiXRemove == null) {
                    c2216661BiXRemove = c2216691Bia.LIZJ.remove(str);
                }
            }
            if (c2216661BiXRemove != null) {
                LJ(c2216661BiXRemove);
            }
        }
    }

    public C2216651BiW(ReaderClient readerClient) {
        C2216531BiK c2216531BiK;
        this.LJII = readerClient;
        LogHelper logHelper = new LogHelper("ReaderLog-LoadingTaskManager");
        this.LIZIZ = logHelper;
        this.LIZJ = new AtomicLong(1L);
        this.LIZLLL = new LruCache<>(10);
        this.LJ = new C2216691Bia();
        this.LJFF = ChapterParserProxy.LJFF.LIZ(readerClient);
        C2216521BiJ c2216521BiJ = C2216531BiK.LIZJ;
        if (!readerClient.l && !readerClient.f8156m) {
            synchronized (c2216521BiJ) {
                if (!readerClient.l && !readerClient.f8156m) {
                    HashMap<ReaderClient, C2216531BiK> map = C2216531BiK.LIZIZ;
                    C2216531BiK c2216531BiK2 = map.get(readerClient);
                    if (c2216531BiK2 == null) {
                        c2216531BiK2 = new C2216531BiK(readerClient);
                        map.put(readerClient, c2216531BiK2);
                    }
                    c2216531BiK = c2216531BiK2;
                } else {
                    c2216531BiK = null;
                }
            }
        } else {
            c2216531BiK = null;
        }
        this.LJI = c2216531BiK;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("init ");
        sb.append(this);
        logHelper.info(StringBuilderCache.release(sb));
    }

    public final void LJ(C2216661BiX c2216661BiX) {
        if (c2216661BiX.LJ()) {
            return;
        }
        LogHelper logHelper = this.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("cancel ");
        sb.append(c2216661BiX);
        logHelper.info(StringBuilderCache.release(sb));
        Disposable disposable = c2216661BiX.LIZ;
        if (disposable != null) {
            disposable.dispose();
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("load chapter ");
        sb2.append(c2216661BiX.LJII.getChapterId());
        sb2.append(" canceled");
        c2216661BiX.LIZJ(new OperationCanceledException(StringBuilderCache.release(sb2)));
        ChapterParserProxy chapterParserProxy = this.LJFF;
        if (chapterParserProxy != null) {
            chapterParserProxy.LIZJ(c2216661BiX.LJII);
        }
    }

    public final void LJI(C2216661BiX c2216661BiX, Throwable th) {
        LogHelper logHelper = this.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("dispatchLoadError ");
        sb.append(c2216661BiX);
        sb.append(", cost:");
        c2216661BiX.getClass();
        sb.append(System.currentTimeMillis() - c2216661BiX.LJFF);
        sb.append(" isFinished:");
        sb.append(c2216661BiX.LJ());
        logHelper.info(StringBuilderCache.release(sb));
        this.LJ.LIZ(c2216661BiX);
        c2216661BiX.LIZJ(th);
    }

    public final void LJFF(C2216661BiX c2216661BiX, List<? extends IDragonPage> list) {
        ObservableEmitter<IDragonPage> observableEmitter;
        LogHelper logHelper = this.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("loadComplete ");
        sb.append(c2216661BiX);
        sb.append(", cost:");
        c2216661BiX.getClass();
        sb.append(System.currentTimeMillis() - c2216661BiX.LJFF);
        logHelper.info(StringBuilderCache.release(sb));
        this.LJ.LIZ(c2216661BiX);
        for (C2216661BiX c2216661BiX2 : c2216661BiX.LIZLLL()) {
            LogHelper logHelper2 = this.LIZIZ;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("emitSharedResult: ");
            sb2.append(c2216661BiX);
            sb2.append(" to ");
            sb2.append(c2216661BiX2);
            logHelper2.info(StringBuilderCache.release(sb2));
            IDragonPage iDragonPageLJIIIIZZ = LJIIIIZZ(c2216661BiX2.LJIIJ, c2216661BiX2.LJII, list);
            if (!c2216661BiX2.LJ() && c2216661BiX2.LIZJ.compareAndSet(false, true) && (observableEmitter = c2216661BiX2.LJIIIZ) != null && !observableEmitter.isDisposed()) {
                observableEmitter.onNext(iDragonPageLJIIIIZZ);
            }
        }
        c2216661BiX.LIZIZ();
    }

    public final void LJII(C2216661BiX c2216661BiX, IDragonPage iDragonPage) {
        ObservableEmitter<IDragonPage> observableEmitter;
        LogHelper logHelper = this.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("loadResult ");
        sb.append(c2216661BiX);
        sb.append(", cost:");
        c2216661BiX.getClass();
        sb.append(System.currentTimeMillis() - c2216661BiX.LJFF);
        logHelper.info(StringBuilderCache.release(sb));
        C2216691Bia c2216691Bia = this.LJ;
        synchronized (c2216691Bia) {
            C2216661BiX c2216661BiXRemove = c2216691Bia.LIZIZ.remove(c2216661BiX.LJI);
            if (c2216661BiXRemove != null && !Intrinsics.areEqual(c2216661BiXRemove, c2216661BiX)) {
                if (!c2216661BiX.LJ()) {
                    LogHelper logHelper2 = c2216691Bia.LIZLLL;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("discarded task:");
                    sb2.append(c2216661BiX);
                    sb2.append(' ');
                    sb2.append(c2216661BiXRemove);
                    logHelper2.error(StringBuilderCache.release(sb2));
                }
            } else {
                c2216691Bia.LIZJ.put(c2216661BiX.LJI, c2216661BiX);
            }
        }
        if (!c2216661BiX.LJ() && c2216661BiX.LIZJ.compareAndSet(false, true) && (observableEmitter = c2216661BiX.LJIIIZ) != null && !observableEmitter.isDisposed()) {
            observableEmitter.onNext(iDragonPage);
        }
    }

    public final IDragonPage LJIIIIZZ(IRedirectProcessor iRedirectProcessor, IDragonPage iDragonPage, List<? extends IDragonPage> list) {
        IDragonPage redirectTargetPage = iRedirectProcessor.getRedirectTargetPage(list);
        if (redirectTargetPage != null) {
            return redirectTargetPage;
        }
        IDragonPage iDragonPage2 = (IDragonPage) CollectionsKt___CollectionsKt.getOrNull(list, iDragonPage.getIndex());
        if (iDragonPage2 == null && (iDragonPage2 = (IDragonPage) CollectionsKt___CollectionsKt.getOrNull(list, 0)) == null) {
            iDragonPage2 = iDragonPage;
        }
        LogHelper logHelper = this.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("redirect processor reject. init page:");
        sb.append(iDragonPage);
        sb.append(", default:");
        sb.append(iDragonPage2);
        logHelper.warn(StringBuilderCache.release(sb));
        return iDragonPage2;
    }

    @Override // X.InterfaceC2216111Bhe
    public final void LIZLLL(long j, IDragonPage iDragonPage, ObservableEmitter<IDragonPage> observableEmitter, LayoutType layoutType, IRedirectProcessor iRedirectProcessor, final boolean z) {
        C2216661BiX c2216661BiX;
        String chapterId = iDragonPage.getChapterId();
        long andAdd = this.LIZJ.getAndAdd(1L);
        IReaderConfig readerConfig = this.LJII.getReaderConfig();
        Intrinsics.checkExpressionValueIsNotNull(readerConfig, "client.readerConfig");
        readerConfig.getParaTextSize();
        readerConfig.getLineSpacingMode();
        readerConfig.getPageTurnMode();
        final C2216661BiX c2216661BiX2 = new C2216661BiX(andAdd, j, chapterId, iDragonPage, layoutType, observableEmitter, iRedirectProcessor);
        C2216691Bia c2216691Bia = this.LJ;
        synchronized (c2216691Bia) {
            C2216661BiX c2216661BiX3 = c2216691Bia.LIZIZ.get(chapterId);
            if (c2216661BiX3 == null) {
                c2216661BiX3 = c2216691Bia.LIZJ.get(chapterId);
            }
            c2216661BiX = null;
            if (c2216661BiX3 != null && !c2216661BiX3.LJ()) {
                LogHelper logHelper = c2216691Bia.LIZLLL;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Share ");
                sb.append(c2216661BiX3);
                sb.append(" result with ");
                sb.append(c2216661BiX2);
                logHelper.info(StringBuilderCache.release(sb));
                c2216661BiX3.LIZ(c2216661BiX2);
            } else {
                c2216691Bia.LIZ = null;
                c2216691Bia.LIZIZ.put(chapterId, c2216661BiX2);
                c2216661BiX = c2216691Bia.LIZ;
            }
        }
        if (c2216661BiX != null) {
            LJ(c2216661BiX);
        }
        c2216661BiX2.LIZ = Maybe.create(new MaybeOnSubscribe<T>() { // from class: X.1BiY
            @Override // io.reactivex.MaybeOnSubscribe
            public final void subscribe(MaybeEmitter<OriginalContentResult> maybeEmitter) {
                Maybe<OriginalContentResult> maybeCache;
                List<IDragonPage> pageList;
                final C2216651BiW c2216651BiW = this.LIZ;
                C2216661BiX c2216661BiX4 = c2216661BiX2;
                boolean z2 = z;
                c2216651BiW.getClass();
                final String str = c2216661BiX4.LJI;
                final boolean z3 = false;
                if (!z2 && (pageList = ReaderCacheManager.Companion.getInstance(c2216651BiW.LJII).getPageList(str)) != null && !pageList.isEmpty()) {
                    OriginalContentResult originalContentResult = new OriginalContentResult(new ChapterInfo(str, ""), "", pageList);
                    if (maybeEmitter != null && !maybeEmitter.isDisposed()) {
                        maybeEmitter.onSuccess(originalContentResult);
                        return;
                    }
                    return;
                }
                synchronized (c2216651BiW.LIZLLL) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append(str);
                    sb2.append('_');
                    sb2.append(c2216661BiX4.LJIIIIZZ);
                    String strRelease = StringBuilderCache.release(sb2);
                    maybeCache = c2216651BiW.LIZLLL.get(strRelease);
                    if (maybeCache == null) {
                        if (c2216661BiX4.LJIIIIZZ == LayoutType.RE_LOAD) {
                            z3 = true;
                        }
                        Maybe maybeCreate = Maybe.create(new MaybeOnSubscribe<T>() { // from class: X.1BiZ
                            /* JADX WARN: Multi-variable type inference failed */
                            @Override // io.reactivex.MaybeOnSubscribe
                            public final void subscribe(MaybeEmitter<OriginalContentResult> maybeEmitter2) throws Throwable {
                                C2216531BiK c2216531BiK = c2216651BiW.LJI;
                                if (c2216531BiK == null) {
                                    StringBuilder sb3 = StringBuilderCache.get();
                                    sb3.append("fail to get content data, cid:");
                                    sb3.append(str);
                                    sb3.append(", repository is null");
                                    maybeEmitter2.onError(new ReaderException(-6, StringBuilderCache.release(sb3)));
                                    return;
                                }
                                String str2 = str;
                                boolean z4 = z3;
                                if (str2 != null) {
                                    Result originalContentAsync = c2216531BiK.LIZ.getBookProviderProxy().getOriginalContentAsync(str2, z4);
                                    if (originalContentAsync != null) {
                                        maybeEmitter2.onSuccess(originalContentAsync);
                                        return;
                                    }
                                    throw new TypeCastException("null cannot be cast to non-null type com.dragon.reader.lib.datalevel.model.OriginalContentResult");
                                }
                                StringBuilder sb4 = StringBuilderCache.get();
                                sb4.append("fail to get content data, cid:");
                                sb4.append(str);
                                maybeEmitter2.onError(new ReaderException(-6, StringBuilderCache.release(sb4)));
                            }
                        });
                        Intrinsics.checkExpressionValueIsNotNull(maybeCreate, "Maybe.create {\n         …}\n            }\n        }");
                        maybeCache = maybeCreate.doFinally(new AActionS118S1100000_47(c2216651BiW, strRelease, 1)).cache();
                        c2216651BiW.LIZLLL.put(strRelease, maybeCache);
                    }
                }
                maybeCache.subscribeOn(Schedulers.io()).subscribe(new AConsumerS106S0100000_19(maybeEmitter, 32), new AConsumerS106S0100000_19(maybeEmitter, 33));
            }
        }).map(new C2216631BiU(this, z, layoutType, chapterId, iRedirectProcessor, c2216661BiX2, iDragonPage)).subscribeOn(Schedulers.io()).subscribe(new Consumer<Unit>() { // from class: X.0Uo3
            @Override // io.reactivex.functions.Consumer
            public final /* bridge */ /* synthetic */ void accept(Unit unit) {
            }
        }, new AConsumerS291S0200000_47(c2216661BiX2, this, 3));
        LogHelper logHelper2 = this.LIZIZ;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("startLoad, ");
        sb2.append(c2216661BiX2);
        logHelper2.info(StringBuilderCache.release(sb2));
    }
}
