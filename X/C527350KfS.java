package X;

import android.graphics.Bitmap;
import android.media.ExifInterface;
import android.util.Size;
import androidx.lifecycle.ViewModel;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.BitmapUtils;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.utils.FileUtils;
import com.ss.android.ugc.aweme.utils.RelationLog;

/* renamed from: X.0KfS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C527350KfS extends ViewModel {
    public static final /* synthetic */ int d = 0;
    public Size a;
    public String b = "";
    public final boolean c = AccountProxyService.userService().getCurUser().avatarUpdateReminder();

    public static int Yk1(ExifInterface exifInterface) {
        if (HeliosOptimize.shouldSkip(100022, exifInterface)) {
            return exifInterface.getAttributeInt("Orientation", 1);
        }
        Object[] objArr = {"Orientation", 1};
        if (HeliosOptimize.shouldSkip(100022, exifInterface, objArr)) {
            return exifInterface.getAttributeInt("Orientation", 1);
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "(Ljava/lang/String;I)I");
        extraInfo.setHashTokenValue(1153407836);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(100022, "android/media/ExifInterface", "getAttributeInt", exifInterface, objArr, "int", extraInfo);
        return resultPreInvoke.isIntercept() ? ((Integer) resultPreInvoke.getReturnValue()).intValue() : exifInterface.getAttributeInt("Orientation", 1);
    }

    public static Bitmap Zk1(String str) {
        int pictureDegree;
        if (!FileUtils.LIZ(str)) {
            RelationLog.i("ProfileCrop_Log", "loadBitmapFromFile failed, not exist -> ".concat(str));
            return null;
        }
        try {
            pictureDegree = BitmapUtils.readPictureDegree(str);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pr.pre.pro52", "lobitffi", "java/lang/Exception", ProfileManager.VERSION);
            RelationLog.i("ProfileCrop_Log", "readPictureDegree failed, path:".concat(str));
            CrashlyticsWrapper.logException(e);
            pictureDegree = 0;
        }
        Bitmap bitmapFromSD = BitmapUtils.getBitmapFromSD(str, 1080, 1080);
        if (bitmapFromSD == null) {
            RelationLog.i("ProfileCrop_Log", "loadBitmapFromFile failed, bitmap is null, path:".concat(str));
            return null;
        }
        RelationLog.i("ProfileCrop_Log", "loadBitmapFromFile, finish, bmpSize=(" + bitmapFromSD.getWidth() + ',' + bitmapFromSD.getHeight() + "), degree" + pictureDegree);
        return BitmapUtils.rotateBitmap(bitmapFromSD, pictureDegree);
    }
}
