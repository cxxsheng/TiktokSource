package Y;

import X.C1267310iyU;
import X.C2268221DjV;
import X.InterfaceC21441818ov;
import X.InterfaceC769990U2g;
import android.graphics.Bitmap;
import android.net.Uri;
import androidx.core.util.Consumer;
import bytedance.io.BdFileSystem;
import bytedance.io.BdMediaFileSystem;
import bytedance.util.BdFileUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.common.executors.CallerThreadExecutor;
import com.facebook.common.references.CloseableReference;
import com.facebook.datasource.DataSource;
import com.facebook.drawee.backends.pipeline.Fresco;
import com.facebook.imagepipeline.datasource.BaseBitmapDataSubscriber;
import com.facebook.imagepipeline.image.CloseableImage;
import com.facebook.imagepipeline.request.ImageRequestBuilder;
import com.ss.android.ugc.aweme.challenge.ChallengeDetailServiceImpl;
import com.ss.android.ugc.aweme.feed.api.FeedActionApi;
import com.ss.android.ugc.aweme.profile.panda.utils.PandaLog;
import com.ss.android.ugc.aweme.shortvideo.AVChallenge;
import com.ss.android.ugc.aweme.ttuploader.BDUploaderManager;
import com.ss.android.ugc.aweme.utils.RelationLog;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public class AOSubscribeS33S1000000_12 implements ObservableOnSubscribe {
    public final int $t;
    public String s0;

    @Override // io.reactivex.ObservableOnSubscribe
    public final void subscribe(ObservableEmitter<String> observableEmitter) throws Exception {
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
        }
    }

    public AOSubscribeS33S1000000_12(String str, int i) {
        this.$t = i;
        this.s0 = str;
    }

    public static final void subscribe$0(AOSubscribeS33S1000000_12 aOSubscribeS33S1000000_12, ObservableEmitter it) {
        Intrinsics.checkNotNullParameter(it, "it");
        String str = aOSubscribeS33S1000000_12.s0;
        FeedActionApi.LIZ(str);
        it.onNext(str);
        it.onComplete();
    }

    public static final void subscribe$2(AOSubscribeS33S1000000_12 aOSubscribeS33S1000000_12, ObservableEmitter it) throws Exception {
        Intrinsics.checkNotNullParameter(it, "it");
        try {
            it.onNext(ChallengeDetailServiceImpl.LIZ().LJIILL(aOSubscribeS33S1000000_12.s0));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.p.br.xb.XPoiPublishCommentPostMethod$handle$1", "sub1", "java/lang/Exception", ProfileManager.VERSION);
            throw e;
        }
    }

    public static final void subscribe$4(AOSubscribeS33S1000000_12 aOSubscribeS33S1000000_12, final ObservableEmitter it) {
        Intrinsics.checkNotNullParameter(it, "it");
        BDUploaderManager bDUploaderManager = BDUploaderManager.LIZIZ;
        BDUploaderManager bDUploaderManager2 = BDUploaderManager.LIZIZ;
        final String str = aOSubscribeS33S1000000_12.s0;
        bDUploaderManager2.LIZIZ(str, 2, false, new InterfaceC21441818ov() { // from class: X.0Ku1
            @Override // X.InterfaceC21441718ou
            public final void LIZ() {
            }

            @Override // X.InterfaceC21441718ou
            public final void onFailed(String str2) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("uploadImageFile onFailed,  ");
                sb.append(str2);
                RelationLog.i("avatar_setting_log", StringBuilderCache.release(sb));
                it.onError(new RuntimeException(str2));
            }

            @Override // X.InterfaceC21441818ov
            public final void onSuccess(String str2) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("uploadImageFile success,  ");
                sb.append(str);
                sb.append("  -> ");
                sb.append(str2);
                RelationLog.i("avatar_setting_log", StringBuilderCache.release(sb));
                if (str2 != null && str2.length() != 0) {
                    ObservableEmitter<String> observableEmitter = it;
                    if (str2 == null) {
                        str2 = "";
                    }
                    observableEmitter.onNext(str2);
                    it.onComplete();
                    return;
                }
                onFailed("call onSuccess but uri empty");
            }
        });
    }

    public static final void subscribe$5(AOSubscribeS33S1000000_12 aOSubscribeS33S1000000_12, final ObservableEmitter emitter) {
        Intrinsics.checkNotNullParameter(emitter, "emitter");
        InterfaceC769990U2g challengeService = C2268221DjV.LIZ().getChallengeService();
        final String str = aOSubscribeS33S1000000_12.s0;
        challengeService.LJFF(str, new Consumer() { // from class: X.0LBM
            @Override // androidx.core.util.Consumer
            public final void accept(Object obj) {
                if (obj == null) {
                    C417920GKd.LIZ("fetchChallenge error: null");
                    ObservableEmitter<AVChallenge> observableEmitter = emitter;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("fetch challenge ");
                    sb.append(str);
                    sb.append(" failed");
                    observableEmitter.tryOnError(new IllegalStateException(StringBuilderCache.release(sb)));
                    return;
                }
                emitter.onNext(obj);
                emitter.onComplete();
            }
        });
    }

    public static final void subscribe$1(AOSubscribeS33S1000000_12 aOSubscribeS33S1000000_12, final ObservableEmitter emitter) {
        Intrinsics.checkNotNullParameter(emitter, "emitter");
        DataSource<CloseableReference<CloseableImage>> dataSourceFetchDecodedImage = Fresco.getImagePipeline().fetchDecodedImage(ImageRequestBuilder.newBuilderWithSource(Uri.parse(aOSubscribeS33S1000000_12.s0)).build(), null);
        final String str = aOSubscribeS33S1000000_12.s0;
        dataSourceFetchDecodedImage.subscribe(new BaseBitmapDataSubscriber() { // from class: X.0L20
            @Override // com.facebook.imagepipeline.datasource.BaseBitmapDataSubscriber
            public final void onNewResultImpl(Bitmap bitmap) {
                emitter.onNext(str);
            }

            @Override // com.facebook.datasource.BaseDataSubscriber
            public final void onFailureImpl(DataSource<CloseableReference<CloseableImage>> dataSource) {
                ObservableEmitter<String> observableEmitter = emitter;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("load ");
                sb.append(str);
                sb.append(" fail");
                observableEmitter.onError(new IllegalAccessException(StringBuilderCache.release(sb)));
            }
        }, CallerThreadExecutor.getInstance());
    }

    public static final void subscribe$3(AOSubscribeS33S1000000_12 aOSubscribeS33S1000000_12, ObservableEmitter emitter) {
        Intrinsics.checkNotNullParameter(emitter, "emitter");
        try {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(new SimpleDateFormat("yyyyMMdd_HHmmssSS", Locale.US).format(new Date()));
            sb.append(".png");
            String strRelease = StringBuilderCache.release(sb);
            AppContextManager appContextManager = AppContextManager.INSTANCE;
            Uri uriCreateImageUri = BdMediaFileSystem.createImageUri(appContextManager.getApplicationContext(), strRelease);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("save image to gallery, coverUri:");
            sb2.append(uriCreateImageUri);
            sb2.append(", filePath:");
            sb2.append(aOSubscribeS33S1000000_12.s0);
            PandaLog.LIZIZ("ProfileImageUtils", StringBuilderCache.release(sb2));
            BdFileSystem.LJFF(new C1267310iyU(aOSubscribeS33S1000000_12.s0), BdFileSystem.getOutputStream(appContextManager.getApplicationContext(), uriCreateImageUri));
            BdMediaFileSystem.LJIIJ(appContextManager.getApplicationContext(), BdFileUtils.convertUriToPath(appContextManager.getApplicationContext(), uriCreateImageUri));
            emitter.onNext(uriCreateImageUri);
            emitter.onComplete();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pr.uti.ProfileImageUtils$saveImageToGallery$1", "sub1", "java/lang/Exception", ProfileManager.VERSION);
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("save image to gallery fail. exception: ");
            sb3.append(e.getMessage());
            PandaLog.LIZIZ("ProfileImageUtils", StringBuilderCache.release(sb3));
            emitter.onError(e);
            emitter.onComplete();
        }
    }
}
