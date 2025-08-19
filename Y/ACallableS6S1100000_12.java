package Y;

import X.C0GE0;
import X.C1120920fAN;
import X.C1267310iyU;
import X.C1729970v0i;
import X.C1736990vC2;
import X.C1G59;
import X.C525130Kbs;
import X.C531710KmU;
import X.C539520Kz5;
import android.app.Activity;
import android.graphics.Bitmap;
import androidx.fragment.app.FragmentActivity;
import bytedance.io.BdFileSystem;
import bytedance.io.BdMediaFileSystem;
import bytedance.util.DtfsUtils;
import com.airbnb.lottie.LottieCompositionFactory;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.BitmapUtils;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.app.api.Api;
import com.ss.android.ugc.aweme.base.FrescoHelper;
import com.ss.android.ugc.aweme.enterprise.bridge.bullet.UploadBusinessLicenseBulletMethod;
import com.ss.android.ugc.aweme.enterprise.bridge.crossplatform.UploadBusinessLicenseMethod;
import com.ss.android.ugc.aweme.familiar.presenter.AvatarStoryPublishClickPresenter;
import com.ss.android.ugc.aweme.fe.method.upload.VideoUploadFeature;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.framework.services.dyext.ServiceManagerExt;
import com.ss.android.ugc.aweme.im.sdk.chat.model.EncryptedFileItem;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ImResCacheModel;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.shortvideo.sticker.AsyncAIEffectUtils;
import com.ss.android.ugc.aweme.teen.profile.editprofile.crop.TeenProfileCoverPreviewActivity;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import java.util.concurrent.Callable;
import java.util.concurrent.ConcurrentHashMap;
import java.util.zip.ZipInputStream;
import kotlin.Unit;
import kotlin.jvm.internal.ALambdaS137S1100000_12;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes5.dex */
public class ACallableS6S1100000_12 implements Callable {
    public final int $t;
    public Object l1;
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
            case 10:
                return call$10(this);
            default:
                return null;
        }
    }

    public static final Object call$0(ACallableS6S1100000_12 aCallableS6S1100000_12) {
        return LottieCompositionFactory.fromJsonInputStreamSync((InputStream) aCallableS6S1100000_12.l1, aCallableS6S1100000_12.s0);
    }

    public static final Object call$1(ACallableS6S1100000_12 aCallableS6S1100000_12) {
        return LottieCompositionFactory.fromZipStreamSync((ZipInputStream) aCallableS6S1100000_12.l1, aCallableS6S1100000_12.s0);
    }

    public static final Object call$2(ACallableS6S1100000_12 aCallableS6S1100000_12) {
        return Api.LJFF(aCallableS6S1100000_12.s0, 20971520, ((UploadBusinessLicenseBulletMethod) aCallableS6S1100000_12.l1).d, C531710KmU.class, "data", null);
    }

    public static final Object call$3(ACallableS6S1100000_12 aCallableS6S1100000_12) {
        return Api.LJFF(aCallableS6S1100000_12.s0, 20971520, ((UploadBusinessLicenseMethod) aCallableS6S1100000_12.l1).d, C531710KmU.class, "data", null);
    }

    public static final Object call$4(ACallableS6S1100000_12 aCallableS6S1100000_12) {
        ServiceManagerExt.asyncService(Reflection.getOrCreateKotlinClass(IExternalService.class)).execute(new ALambdaS137S1100000_12(aCallableS6S1100000_12.s0, (VideoUploadFeature) aCallableS6S1100000_12.l1, 22));
        return null;
    }

    public static final Object call$10(ACallableS6S1100000_12 aCallableS6S1100000_12) {
        ImResCacheModel imResCacheModel = new ImResCacheModel();
        String str = aCallableS6S1100000_12.s0;
        EncryptedFileItem encryptedFileItem = (EncryptedFileItem) aCallableS6S1100000_12.l1;
        imResCacheModel.setMd5(str);
        imResCacheModel.setType(4);
        imResCacheModel.setEncryptedFileItem(encryptedFileItem);
        ConcurrentHashMap<String, ImResCacheModel> concurrentHashMap = C525130Kbs.LIZ;
        C525130Kbs.LIZLLL(aCallableS6S1100000_12.s0, imResCacheModel, 4);
        return Boolean.valueOf(C1729970v0i.LJ(imResCacheModel));
    }

    public static final Object call$5(ACallableS6S1100000_12 aCallableS6S1100000_12) {
        try {
            ((C1736990vC2) aCallableS6S1100000_12.l1).LIZIZ(0L, aCallableS6S1100000_12.s0, false);
            ((C1736990vC2) aCallableS6S1100000_12.l1).LIZJ = true;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.com16.CommonResourceLoader$handleSpecialResourceTask$1", "cal", "java/lang/Exception", ProfileManager.VERSION);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("handleCommonResourceTask fail,");
            sb.append(e);
            IMLog.i(StringBuilderCache.release(sb));
        }
        return Unit.INSTANCE;
    }

    public static final Object call$6(ACallableS6S1100000_12 aCallableS6S1100000_12) {
        FragmentActivity fragmentActivity;
        AvatarStoryPublishClickPresenter avatarStoryPublishClickPresenter = new AvatarStoryPublishClickPresenter(C539520Kz5.LJFF);
        String str = aCallableS6S1100000_12.s0;
        File file = (File) aCallableS6S1100000_12.l1;
        try {
            Activity currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
            if ((currentActivity instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) currentActivity) != null) {
                Bitmap bitmapFromSD = BitmapUtils.getBitmapFromSD(file.getPath(), 1080, 1080);
                Intrinsics.checkNotNullExpressionValue(bitmapFromSD, "getBitmapFromSD(...)");
                avatarStoryPublishClickPresenter.LIZIZ(fragmentActivity, str, bitmapFromSD, C539520Kz5.LJ);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pr.ui.AsyncPublishStoryPresenter$onUserUpdateSuccess$1", "cal", "java/lang/Exception", ProfileManager.VERSION);
            CrashlyticsWrapper.catchException("AsyncUploadAvatarAndPublishStoryPresenter error by ", e);
        }
        return Unit.INSTANCE;
    }

    public static final Object call$7(ACallableS6S1100000_12 aCallableS6S1100000_12) {
        C1120920fAN.LIZLLL(60, Bitmap.CompressFormat.JPEG, (Bitmap) aCallableS6S1100000_12.l1, new File(aCallableS6S1100000_12.s0));
        AsyncAIEffectUtils asyncAIEffectUtils = AsyncAIEffectUtils.LIZ;
        String str = aCallableS6S1100000_12.s0;
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        AsyncAIEffectUtils.LJI = str;
        C0GE0 c0ge0 = C0GE0.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("saveShotScreen path:");
        sb.append(aCallableS6S1100000_12.s0);
        sb.append(" bitmap:");
        sb.append((Bitmap) aCallableS6S1100000_12.l1);
        C1G59.LJIILIIL(c0ge0, StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static final Object call$8(ACallableS6S1100000_12 aCallableS6S1100000_12) throws IOException {
        String strRelease = new SimpleDateFormat("yyyyMMdd_HHmmssSS", Locale.US).format(new Date());
        if (!DtfsUtils.isAndroidQOrLater()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(strRelease);
            sb.append(".png");
            strRelease = StringBuilderCache.release(sb);
        }
        BdFileSystem.LJFF(new C1267310iyU(FrescoHelper.getImageFilePath(aCallableS6S1100000_12.s0)), ((TeenProfileCoverPreviewActivity) aCallableS6S1100000_12.l1).getContentResolver().openOutputStream(BdMediaFileSystem.createImageUri((TeenProfileCoverPreviewActivity) aCallableS6S1100000_12.l1, strRelease)));
        return null;
    }

    public static final Object call$9(ACallableS6S1100000_12 aCallableS6S1100000_12) throws IOException {
        String strRelease = new SimpleDateFormat("yyyyMMdd_HHmmssSS", Locale.US).format(new Date());
        if (!DtfsUtils.isAndroidQOrLater()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(strRelease);
            sb.append(".png");
            strRelease = StringBuilderCache.release(sb);
        }
        BdFileSystem.LJFF(new C1267310iyU(FrescoHelper.getImageFilePath(aCallableS6S1100000_12.s0)), ((TeenProfileCoverPreviewActivity) aCallableS6S1100000_12.l1).getContentResolver().openOutputStream(BdMediaFileSystem.createImageUri((TeenProfileCoverPreviewActivity) aCallableS6S1100000_12.l1, strRelease)));
        return null;
    }

    public ACallableS6S1100000_12(Object obj, String str, int i) {
        this.$t = i;
        this.l1 = obj;
        this.s0 = str;
    }
}
