package X;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.locallife.aweme.groupon.struct.CloseAnimationConfig;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.basic.experiment.GrouponTopToolEntranceExp;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0c4B, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1001760c4B {
    public static final Bitmap LIZ(View view) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        try {
            Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(view.getWidth(), view.getHeight(), Bitmap.Config.ARGB_8888);
            Intrinsics.checkNotNullExpressionValue(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, "createBitmap(...)");
            view.draw(new Canvas(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap));
            return bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.lo.aw.groupon.bi.hal.dis17.ani.com276", "capbit", "java/lang/Throwable", ProfileManager.VERSION);
            if (th instanceof OutOfMemoryError) {
                System.gc();
                return null;
            }
            return null;
        }
    }

    public static final boolean LIZIZ(CloseAnimationConfig closeAnimationConfig, NearbyPageType pageType) {
        String module;
        String targetId;
        C990460blx lifecycleOwner;
        Intrinsics.checkNotNullParameter(pageType, "pageType");
        if (closeAnimationConfig == null || (module = closeAnimationConfig.getModule()) == null || (targetId = closeAnimationConfig.getTargetId()) == null || LIZLLL(closeAnimationConfig, pageType)) {
            return false;
        }
        InterfaceC983780bbB interfaceC983780bbBLIZ = C981170bWy.LIZ(pageType);
        if (interfaceC983780bbBLIZ != null) {
            lifecycleOwner = interfaceC983780bbBLIZ.getLifecycleOwner();
        } else {
            lifecycleOwner = null;
        }
        return C1001790c4E.LIZ("", module, targetId, lifecycleOwner);
    }

    public static final boolean LIZJ(CloseAnimationConfig closeAnimationConfig, NearbyPageType pageType) {
        String module;
        String targetId;
        Intrinsics.checkNotNullParameter(pageType, "pageType");
        if (closeAnimationConfig == null || (module = closeAnimationConfig.getModule()) == null || (targetId = closeAnimationConfig.getTargetId()) == null) {
            return false;
        }
        boolean zLIZLLL = LIZLLL(closeAnimationConfig, pageType);
        if ((!Intrinsics.areEqual("life_header_entrance", module) || !Intrinsics.areEqual(targetId, "life_search")) && !zLIZLLL) {
            return false;
        }
        return true;
    }

    public static final boolean LIZLLL(CloseAnimationConfig closeAnimationConfig, NearbyPageType pageType) {
        String targetId;
        InterfaceC983780bbB interfaceC983780bbBLIZ;
        C990460blx lifecycleOwner;
        Boolean boolValueOf;
        Intrinsics.checkNotNullParameter(pageType, "pageType");
        if (closeAnimationConfig == null || (targetId = closeAnimationConfig.getTargetId()) == null || !GrouponTopToolEntranceExp.LIZIZ(pageType) || (interfaceC983780bbBLIZ = C981170bWy.LIZ(pageType)) == null || (lifecycleOwner = interfaceC983780bbBLIZ.getLifecycleOwner()) == null) {
            return false;
        }
        InterfaceC987320bgt interfaceC987320bgtLIZ = C982030bYM.LIZIZ.LIZ(lifecycleOwner);
        if (interfaceC987320bgtLIZ != null) {
            boolValueOf = Boolean.valueOf(interfaceC987320bgtLIZ.ab0(targetId));
        } else {
            boolValueOf = null;
        }
        return C547560LSt.LIZLLL(boolValueOf, false);
    }
}
