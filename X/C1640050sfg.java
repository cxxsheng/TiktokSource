package X;

import com.bytedance.android.live.core.resources.IAssetsModel;
import com.bytedance.android.live.core.resources.ResourceH265Model;
import com.bytedance.android.live.core.resources.ResourceH265SuperModel;
import com.bytedance.android.livesdk.gift.platform.core.scope.service.AssetsService;
import com.bytedance.android.livesdk.padutils.PadConfigUtils;
import com.bytedance.android.livesdk.utils.OrientationUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonSyntaxException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0sfg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1640050sfg {
    public static final C1640320sg7 LIZIZ(String filePath) {
        boolean z;
        Intrinsics.checkNotNullParameter(filePath, "filePath");
        String strLIZJ = C443490HKm.LIZJ(C443490HKm.LIZ(filePath));
        if (strLIZJ != null && strLIZJ.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        if (!z) {
            try {
                return (C1640320sg7) GsonProtectorUtils.fromJson(C0E5W.LIZJ, strLIZJ, C1640320sg7.class);
            } catch (JsonSyntaxException e) {
                CatcherTrace.reportThrowable(e, "c.b.a.li.gi.pla.bu.ef.ut.sr", "gvifi", "com/google/gson/JsonSyntaxException", ProfileManager.VERSION);
                C21223317um.LIZJ(2, "VideoGiftView", null, e);
            }
        }
        return null;
    }

    public static final int LIZJ(String str) {
        if (str == null || str.length() == 0) {
            return 0;
        }
        C1640320sg7 c1640320sg7LIZIZ = LIZIZ(str);
        if (PadConfigUtils.LIZJ()) {
            if (c1640320sg7LIZIZ == null) {
                return 0;
            }
            if (c1640320sg7LIZIZ.LIZ != null) {
                return c1640320sg7LIZIZ.LIZ.LJII;
            }
        }
        if (c1640320sg7LIZIZ == null) {
            return 0;
        }
        if (c1640320sg7LIZIZ.LIZIZ != null && OrientationUtils.LJIIL()) {
            return c1640320sg7LIZIZ.LIZIZ.LJII;
        }
        if (c1640320sg7LIZIZ == null || c1640320sg7LIZIZ.LIZ == null || OrientationUtils.LJIIL()) {
            return 0;
        }
        return c1640320sg7LIZIZ.LIZ.LJII;
    }

    public static final int LIZLLL(String str) {
        if (str == null || str.length() == 0) {
            return 0;
        }
        C1640320sg7 c1640320sg7LIZIZ = LIZIZ(str);
        if (PadConfigUtils.LIZJ()) {
            if (c1640320sg7LIZIZ == null) {
                return 0;
            }
            if (c1640320sg7LIZIZ.LIZ != null) {
                return c1640320sg7LIZIZ.LIZ.LJI;
            }
        }
        if (c1640320sg7LIZIZ == null) {
            return 0;
        }
        if (c1640320sg7LIZIZ.LIZIZ != null && OrientationUtils.LJIIL()) {
            return c1640320sg7LIZIZ.LIZIZ.LJI;
        }
        if (c1640320sg7LIZIZ == null || c1640320sg7LIZIZ.LIZ == null || OrientationUtils.LJIIL()) {
            return 0;
        }
        return c1640320sg7LIZIZ.LIZ.LJI;
    }

    public static final int LIZ(Long l, String str) {
        IAssetsModel iAssetsModelWa;
        boolean z;
        String md5;
        String md52;
        if (l == null || str == null || str.length() == 0 || (iAssetsModelWa = ((AssetsService) C1486800ogV.LIZ(AssetsService.class)).Wa(l.longValue())) == null) {
            return -1;
        }
        String md53 = iAssetsModelWa.getMD5();
        if (md53 != null && md53.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        if (!z) {
            String md54 = iAssetsModelWa.getMD5();
            Intrinsics.checkNotNull(md54);
            if (StringsKt__StringsKt.contains$default((CharSequence) str, (CharSequence) md54, false, 2, (Object) null)) {
                return 0;
            }
        }
        ResourceH265Model h265ResourceModel = iAssetsModelWa.getH265ResourceModel();
        if (h265ResourceModel != null && (md52 = h265ResourceModel.getMd5()) != null && md52.length() != 0 && StringsKt__StringsKt.contains$default((CharSequence) str, (CharSequence) h265ResourceModel.getMd5(), false, 2, (Object) null)) {
            return 1;
        }
        ResourceH265SuperModel h265SuperResourceModel = iAssetsModelWa.getH265SuperResourceModel();
        if (h265SuperResourceModel == null || (md5 = h265SuperResourceModel.getMd5()) == null || md5.length() == 0 || !StringsKt__StringsKt.contains$default((CharSequence) str, (CharSequence) h265SuperResourceModel.getMd5(), false, 2, (Object) null)) {
            return -1;
        }
        return 2;
    }
}
