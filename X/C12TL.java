package X;

import android.app.Activity;
import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import com.bytedance.android.xrtc.proxy.IMXRtcProxyImpl;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.toast.DuxToastContent;
import com.bytedance.dux.toast.DuxToastLocation;
import com.bytedance.dux.toast.DuxToastV2;
import com.bytedance.ies.bullet.service.base.utils.ExtKt;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.ability.IAppContextAbility;
import com.ss.android.ugc.aweme.common.ability.AppContextAbility;
import com.ss.android.ugc.aweme.hamlet.impl.test.DebugHelper;
import com.ss.android.ugc.aweme.hamlet.impl.util.LogUtil;
import com.ss.android.ugc.aweme.utils.Md5Utils;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.12TL, reason: invalid class name */
/* loaded from: classes35.dex */
public final class C12TL {
    public static Boolean LIZ;
    public static String LIZIZ;

    public static boolean LIZ() {
        if (DebugHelper.LIZ() && DebugHelper.LJFF) {
            if (!DebugHelper.LIZ()) {
                return false;
            }
            return DebugHelper.LJI;
        }
        return IMXRtcProxyImpl.LJJJLZIJ().isOnTheCall();
    }

    @JvmStatic
    public static final boolean LIZIZ() {
        if (LIZIZ == null) {
            try {
                IAppContextAbility iAppContextAbilityLIZ = AppContextAbility.LIZ();
                Intrinsics.checkNotNull(iAppContextAbilityLIZ, "null cannot be cast to non-null type com.ss.android.ugc.aweme.ability.IAppContextAbility");
                LIZIZ = iAppContextAbilityLIZ.getChannel();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ham.im.uti.com22", "getAppChannel", "java/lang/Throwable", ProfileManager.VERSION);
                LogUtil.LIZJ("CommonUtil", "getAppChannel", th);
            }
        }
        return Intrinsics.areEqual(LIZIZ, "hamlet");
    }

    @JvmStatic
    public static final boolean LIZJ() {
        Boolean bool;
        if (LIZ == null) {
            try {
                bool = Boolean.FALSE;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ham.im.uti.com22", "checkLocalTest", "java/lang/Throwable", ProfileManager.VERSION);
                LogUtil.LIZJ("CommonUtil", "checkLocalTest", th);
                bool = null;
            }
            LIZ = bool;
        }
        Boolean bool2 = LIZ;
        if (bool2 == null) {
            return false;
        }
        Intrinsics.checkNotNull(bool2);
        return bool2.booleanValue();
    }

    public static String LIZLLL(String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        try {
            Uri uri = Uri.parse(url);
            Intrinsics.checkNotNullExpressionValue(uri, "parse(...)");
            String strHexDigest = Md5Utils.hexDigest(ExtKt.removeQuery(uri));
            Intrinsics.checkNotNullExpressionValue(strHexDigest, "hexDigest(...)");
            return strHexDigest;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ham.im.uti.com22", "md5Url", "java/lang/Throwable", ProfileManager.VERSION);
            LogUtil.LIZJ("CommonUtil", "md5Url failed", th);
            return url;
        }
    }

    public static void LJ(Context context, String msg, DuxToastLocation location) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(msg, "msg");
        Intrinsics.checkNotNullParameter(location, "location");
        if (!TextUtils.isEmpty(msg)) {
            if (context instanceof Activity) {
                DuxToastV2.INSTANCE.LJFF((Activity) context, new DuxToastContent.DuxToastTextContent(msg), null, location, 3000, false, false, false);
            } else {
                DuxToastV2.makeShowSystemToast$default(DuxToastV2.INSTANCE, context, msg, null, null, 0, false, location, false, 172, null);
            }
        }
    }
}
