package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.ConfigCenter;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.reflect.TypeToken;
import com.ss.android.ugc.aweme.poi.bean.PreloadConfig;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;

@ABKey("poi_search_preload_config")
/* renamed from: X.0p0f, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1499300p0f {
    public static final C407930FsK LIZ;

    static {
        C407930FsK c407930FsK = (C407930FsK) ABManager.getInstance().getValueSafely(true, "poi_search_preload_config", 31744, C407930FsK.class, null);
        if (c407930FsK == null) {
            c407930FsK = null;
        }
        LIZ = c407930FsK;
    }

    public static PreloadConfig.Switch LIZ() {
        int iLIZJ;
        PreloadConfig.Switch[] switchArrValues = PreloadConfig.Switch.values();
        C407930FsK c407930FsK = LIZ;
        if (c407930FsK != null) {
            iLIZJ = c407930FsK.LIZJ();
            if (iLIZJ >= 0) {
            }
            return PreloadConfig.Switch.OFF;
        }
        iLIZJ = 0;
        if (iLIZJ < switchArrValues.length) {
            return switchArrValues[iLIZJ];
        }
        return PreloadConfig.Switch.OFF;
    }

    public static boolean LIZIZ(String bizcode, String method) {
        Object objCreateFailure;
        Integer numLIZ;
        Intrinsics.checkNotNullParameter(bizcode, "bizcode");
        Intrinsics.checkNotNullParameter(method, "method");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("poi_detail_preload_config_");
        sb.append(bizcode);
        sb.append('_');
        sb.append(method);
        Object obj = null;
        try {
            Object valueByKey = ConfigCenter.getInstance().getValueByKey(StringBuilderCache.release(sb));
            if (valueByKey != null) {
                objCreateFailure = (C407940FsL) GsonUtil.fromJson(valueByKey.toString(), new TypeToken<C407940FsL>() { // from class: X.0p0g
                }.getType());
            } else {
                objCreateFailure = null;
            }
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.con4.set1.poi125", "gconf", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (!Result.m1872isFailureimpl(objCreateFailure)) {
            obj = objCreateFailure;
        }
        C407940FsL c407940FsL = (C407940FsL) obj;
        if (c407940FsL != null && (numLIZ = c407940FsL.LIZ()) != null && numLIZ.intValue() == 1) {
            return true;
        }
        return false;
    }
}
