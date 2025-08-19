package X;

import android.app.Activity;
import android.os.Build;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.sdk.abtest.ImMediaDownloadCommonSetting;
import com.ss.android.ugc.aweme.im.sdk.chat.input.photo.PhotoPermissionChecker;
import com.ss.android.ugc.aweme.im.service.callbacks.Callback;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16Nb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20806016Nb {
    public static final boolean LIZIZ() {
        C1GMR c1gmrLIZ = ((C1GMP) ImMediaDownloadCommonSetting.LIZIZ.getValue()).LIZ();
        if (c1gmrLIZ == null) {
            c1gmrLIZ = new C1GMR(false, false, false, 0, null, 31, null);
        }
        int iLIZIZ = c1gmrLIZ.LIZIZ();
        if (Build.VERSION.SDK_INT >= iLIZIZ) {
            IMModuleTag iMModuleTag = IMModuleTag.IM_MEDIA;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("checkPermission SDK_INT >= ");
            sb.append(iLIZIZ);
            sb.append(" yes");
            IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
            return true;
        }
        PhotoPermissionChecker.newInstance().getClass();
        boolean zLIZLLL = PhotoPermissionChecker.LIZLLL();
        IMModuleTag iMModuleTag2 = IMModuleTag.IM_MEDIA;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("checkPermission hasPermission ");
        sb2.append(zLIZLLL);
        IMLog2.LJIIJ(iMModuleTag2, StringBuilderCache.release(sb2), null);
        return zLIZLLL;
    }

    public static final void LIZ(final Function1 checkCallback) {
        Intrinsics.checkNotNullParameter(checkCallback, "checkCallback");
        Activity topActivity = ActivityStack.getTopActivity();
        if (topActivity == null) {
            checkCallback.invoke(Boolean.FALSE);
            IMLog2.LJIIJ(IMModuleTag.IM_MEDIA, "checkPermission activity is null", null);
            C559630LqQ.LJFF("checkPermission activity is null", false, false, false, 14);
        } else if (LIZIZ()) {
            IMLog2.LJIIJ(IMModuleTag.IM_MEDIA, "checkPermission hasPermission", null);
            checkCallback.invoke(Boolean.TRUE);
        } else {
            PhotoPermissionChecker.newInstance().checkPermission(topActivity, "bpea-im_video_detail_save_to_local", new Callback() { // from class: X.03CU
                @Override // com.ss.android.ugc.aweme.im.service.callbacks.Callback
                public final void run(Object obj) {
                    Boolean bool = (Boolean) obj;
                    Intrinsics.checkNotNull(bool);
                    if (bool.booleanValue()) {
                        IMLog2.LJIIJ(IMModuleTag.IM_MEDIA, "checkPermission apply yes", null);
                        checkCallback.invoke(Boolean.TRUE);
                    } else {
                        IMLog2.LJIIJ(IMModuleTag.IM_MEDIA, "checkPermission apply no", null);
                        checkCallback.invoke(Boolean.FALSE);
                    }
                }
            });
        }
    }
}
