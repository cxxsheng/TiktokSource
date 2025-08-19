package Y;

import X.C1339120kqJ;
import X.C1898770zOy;
import X.C1FNK;
import X.C1G59;
import X.C2268221DjV;
import X.C2317371Fga;
import X.C418520GMl;
import android.net.Uri;
import android.text.TextUtils;
import bolts.Continuation;
import bolts.Task;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.location.SimpleLocationHelper;
import com.ss.android.ugc.aweme.search.entrance.poi.search.searchbar.discount.MallDiscountsApi;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory;
import com.ss.android.ugc.aweme.sticker.model.NewFaceStickerListBean;
import com.ss.android.ugc.aweme.sticker.prop.api.StickerPropApi;
import com.ss.android.ugc.aweme.sticker.prop.api.StickerPropServiceImpl;
import com.ss.android.ugc.tools.image.AVFrescoHelper;
import com.ss.android.ugc.tools.utils.FileUtils;
import java.io.File;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import kotlin.Unit;
import kotlin.io.FilesKt__UtilsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public class ACallableS2S1000000_9 implements Callable {
    public final int $t;
    public String s0;

    @Override // java.util.concurrent.Callable
    public final Object call() {
        switch (this.$t) {
            case 0:
                return call$0(this);
            case 1:
                return call$1(this);
            case 2:
                return call$2(this);
            case 3:
                return call$3(this);
            case 4:
                return call$4(this);
            case 5:
                return call$5(this);
            case 6:
                return call$6(this);
            case 7:
                return call$7(this);
            case 8:
                return call$8(this);
            case 9:
                return call$9(this);
            default:
                return null;
        }
    }

    public static final Object call$2(ACallableS2S1000000_9 aCallableS2S1000000_9) {
        CreativeStyleToastFactory.LIZLLL(C2317371Fga.LIZ, aCallableS2S1000000_9.s0, CreativeStyleToastFactory.ToastScene.PUBLISH);
        return 0;
    }

    public static final Object call$0(ACallableS2S1000000_9 aCallableS2S1000000_9) {
        try {
            AVFrescoHelper.tryDownloadImageToBitmapCache(aCallableS2S1000000_9.s0);
            return Unit.INSTANCE;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ext.abi.AVEffectServiceImpl$preloadHintIconIfNeed$1", "cal", "java/lang/Exception", ProfileManager.VERSION);
            e.getMessage();
            return 0;
        }
    }

    public static final Object call$3(ACallableS2S1000000_9 aCallableS2S1000000_9) {
        try {
            FileUtils.LJIIZILJ(new File(aCallableS2S1000000_9.s0));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.st.SavePhotoStickerFileUtils$delete$1", "cal", "java/lang/Exception", ProfileManager.VERSION);
            C1G59.LJIIIZ(C418520GMl.LIZIZ, e);
        }
        return Unit.INSTANCE;
    }

    public static final Object call$6(ACallableS2S1000000_9 aCallableS2S1000000_9) {
        boolean zIsDownloaded;
        String str = aCallableS2S1000000_9.s0;
        if (str == null) {
            zIsDownloaded = true;
        } else {
            zIsDownloaded = AVFrescoHelper.isDownloaded(Uri.parse(str));
        }
        return Boolean.valueOf(!zIsDownloaded);
    }

    public static final Object call$7(ACallableS2S1000000_9 aCallableS2S1000000_9) {
        return C2268221DjV.LIZ().getAccountService().queryUser(aCallableS2S1000000_9.s0, "");
    }

    public static final Object call$1(ACallableS2S1000000_9 aCallableS2S1000000_9) {
        MallDiscountsApi.LIZ.getClass();
        MallDiscountsApi value = MallDiscountsApi.Companion.LIZIZ.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        Task<String> mallDiscounts = value.getMallDiscounts(SimpleLocationHelper.Companion.isLocationEnabled(), aCallableS2S1000000_9.s0);
        final String str = aCallableS2S1000000_9.s0;
        return mallDiscounts.continueWith(new Continuation() { // from class: X.0G7v
            /* JADX WARN: Multi-variable type inference failed */
            @Override // bolts.Continuation
            public final Object then(Task task) {
                if (task.isCompleted() && !task.isFaulted() && !task.isCancelled()) {
                    Map<String, String> map = C414730G7w.LIZ;
                    String str2 = str;
                    Object result = task.getResult();
                    Intrinsics.checkNotNullExpressionValue(result, "getResult(...)");
                    map.put(str2, result);
                }
                return Unit.INSTANCE;
            }
        });
    }

    public static final Object call$4(ACallableS2S1000000_9 aCallableS2S1000000_9) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(C1FNK.LIZJ.LIZ);
        sb.append('/');
        sb.append(aCallableS2S1000000_9.s0);
        return Boolean.valueOf(FilesKt__UtilsKt.deleteRecursively(C1898770zOy.LIZ(StringBuilderCache.release(sb), false)));
    }

    public static final Object call$5(ACallableS2S1000000_9 aCallableS2S1000000_9) {
        try {
            if (!TextUtils.isEmpty(aCallableS2S1000000_9.s0)) {
                FileUtils.LJIIZILJ(new File(aCallableS2S1000000_9.s0));
                return null;
            }
            return null;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.st.co.RecordStickerLogicComponent$loadSticker$3", "cal", "java/lang/Exception", ProfileManager.VERSION);
            C1G59.LJI(C1339120kqJ.LIZIZ, "delete failed");
            return null;
        }
    }

    public static final Object call$8(ACallableS2S1000000_9 aCallableS2S1000000_9) {
        FileUtils.LJIJ(aCallableS2S1000000_9.s0);
        FileUtils.LJIJI(aCallableS2S1000000_9.s0);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("remove files in path: ");
        sb.append(aCallableS2S1000000_9.s0);
        StringBuilderCache.release(sb);
        return 0;
    }

    public static final Object call$9(ACallableS2S1000000_9 aCallableS2S1000000_9) throws ExecutionException, InterruptedException {
        String stickerIds = aCallableS2S1000000_9.s0;
        StickerPropServiceImpl stickerPropServiceImpl = (StickerPropServiceImpl) C2268221DjV.LIZ().getIStickerPropService();
        stickerPropServiceImpl.getClass();
        Intrinsics.checkNotNullParameter(stickerIds, "stickerIds");
        NewFaceStickerListBean newFaceStickerListBean = ((StickerPropApi) stickerPropServiceImpl.LIZ.getValue()).getStickerDetail(stickerIds, "").get();
        Intrinsics.checkNotNullExpressionValue(newFaceStickerListBean, "get(...)");
        return newFaceStickerListBean;
    }

    public ACallableS2S1000000_9(String str, int i) {
        this.$t = i;
        switch (i) {
            case 0:
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
                this.s0 = str;
                break;
            default:
                this.s0 = str;
                break;
        }
    }
}
