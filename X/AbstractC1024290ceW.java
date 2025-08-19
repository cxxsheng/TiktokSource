package X;

import Y.AConsumerS110S0100000_23;
import Y.AFunctionS456S0100000_23;
import bytedance.io.BdFile;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.feed.preload.refactor.CacheVideoMethod;
import com.ss.android.ugc.aweme.feed.preload.refactor.FamiliarFeedStashType;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.io.File;
import java.io.FilenameFilter;
import java.util.concurrent.TimeUnit;
import kotlin.io.FilesKt__UtilsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS250S0300000_27;
import kotlin.jvm.internal.ALambdaS496S0200000_23;
import kotlin.jvm.internal.ALambdaS907S0100000_23;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import kotlin.text.StringsKt__StringsJVMKt;

/* renamed from: X.0ceW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public abstract class AbstractC1024290ceW implements InterfaceC1024300ceX {
    public static final /* synthetic */ KProperty<Object>[] LIZJ;
    public final C1024180ceL LIZ = new C1024180ceL(10, "familiar_last_download_video_path", true);
    public Disposable LIZIZ;

    public abstract long LJIIIIZZ();

    @Override // X.InterfaceC1024300ceX
    public final void LJFF() {
        Disposable disposable = this.LIZIZ;
        if (disposable != null) {
            disposable.dispose();
        }
    }

    static {
        MutablePropertyReference1Impl mutablePropertyReference1Impl = new MutablePropertyReference1Impl(AbstractC1024290ceW.class, "lastDownloadVideoPath", "getLastDownloadVideoPath()Ljava/lang/String;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl);
        LIZJ = new KProperty[]{mutablePropertyReference1Impl};
    }

    public static Keva LJII(String uid) {
        Intrinsics.checkNotNullParameter(uid, "uid");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("familiar_keva_v1_");
        sb.append(uid);
        Keva repo = Keva.getRepo(StringBuilderCache.release(sb));
        Intrinsics.checkNotNullExpressionValue(repo, "getRepo(...)");
        return repo;
    }

    @Override // X.InterfaceC1024300ceX
    public final boolean LIZ(String str) {
        if (str == null || !Intrinsics.areEqual(this.LIZ.LIZ(this, LIZJ[0]), str) || !new BdFile(str).exists()) {
            return false;
        }
        return true;
    }

    public final void LJIIJ(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(getDownloadType());
        sb.append(" | downloader - ");
        sb.append(str);
        C986103ma.LIZ("FamiliarFeedStash", StringBuilderCache.release(sb));
    }

    @Override // X.InterfaceC1024300ceX
    public final void LIZIZ(final CacheVideoMethod method, final String str) {
        Intrinsics.checkNotNullParameter(method, "method");
        LJIIJ("clean disk download video");
        BdFile[] bdFileArrListFiles = new BdFile("y+2X0bfqfIqkZDbYHfFiN/8XI5L6pbEB5c+baWVP2GFL6LH940HpM7zcbGmHdDg2LtpV6a/S").listFiles(new FilenameFilter() { // from class: X.0ceY
            @Override // java.io.FilenameFilter
            public final boolean accept(File file, String str2) {
                if (str2 == null || !StringsKt__StringsJVMKt.startsWith$default(str2, this.LIZ.LJI(method, str), false, 2, null)) {
                    return false;
                }
                return true;
            }
        });
        if (bdFileArrListFiles != null) {
            for (BdFile bdFile : bdFileArrListFiles) {
                if (bdFile.isDirectory()) {
                    Intrinsics.checkNotNull(bdFile);
                    FilesKt__UtilsKt.deleteRecursively(bdFile);
                } else {
                    bdFile.delete();
                }
            }
        }
        LJIIJJI(method, str);
    }

    public void LJIIJJI(CacheVideoMethod method, String str) {
        Intrinsics.checkNotNullParameter(method, "method");
        if (str != null && str.length() != 0) {
            if (Intrinsics.areEqual(str, AccountProxyService.userService().getCurUserId())) {
                this.LIZ.LIZIZ(this, LIZJ[0], "");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("resetDownloadPath: current user, uid=");
                sb.append(str);
                LJIIJ(StringBuilderCache.release(sb));
                return;
            }
            LJII(str).erase("familiar_last_download_video_path");
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("resetDownloadPath: other user, uid=");
            sb2.append(str);
            LJIIJ(StringBuilderCache.release(sb2));
            return;
        }
        LJIIJ("resetDownloadPath failed, uid is null");
    }

    @Override // X.InterfaceC1024300ceX
    public final Disposable LIZLLL(Video video, Aweme aweme) {
        if (aweme == null || video == null) {
            return null;
        }
        Disposable disposable = this.LIZIZ;
        if (disposable != null) {
            disposable.dispose();
        }
        Observable observableDoOnNext = Observable.just(video).subscribeOn(Schedulers.io()).map(new AFunctionS456S0100000_23(new ALambdaS496S0200000_23(video, aweme, 49), 13)).doOnNext(new AConsumerS110S0100000_23((Function1) new ALambdaS907S0100000_23(this, 383), 57));
        if (getDownloadType() == FamiliarFeedStashType.CACHE) {
            observableDoOnNext = observableDoOnNext.delay(3L, TimeUnit.MINUTES);
        }
        Disposable disposableSubscribe = observableDoOnNext.map(new AFunctionS456S0100000_23(new ALambdaS250S0300000_27(aweme, this, video, 4), 13)).subscribe(new AConsumerS110S0100000_23((Function1) new ALambdaS907S0100000_23(this, 384), 57), new AConsumerS110S0100000_23((Function1) new ALambdaS907S0100000_23(this, 385), 57));
        this.LIZIZ = disposableSubscribe;
        return disposableSubscribe;
    }

    public static void LJIIIZ(int i, Long l, String type) {
        Intrinsics.checkNotNullParameter(type, "type");
        if (l != null) {
            l.longValue();
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("cache_type", i);
            eventMapBuilderNewBuilder.appendParam("download_type", type);
            eventMapBuilderNewBuilder.appendParam("file_size", l.longValue());
            TrackerAttributionWrapper.mobClickHelperOnEventV3("familiar_feed_stash_download", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feed.preload.refactor.FamiliarBaseDiskDownloader", "com.ss.android.ugc.aweme.feed.preload.refactor.FamiliarBaseDiskDownloader", "mobDownload", "(Ljava/lang/Long;ILjava/lang/String;)V", "0");
        }
    }
}
