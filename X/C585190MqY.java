package X;

import com.bytedance.android.ec.hybrid.ECHybrid;
import com.bytedance.android.ec.hybrid.hostapi.IHybridHostABService;
import com.bytedance.android.ec.hybrid.hostapi.IHybridHostService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.drawee.view.SimpleDraweeView;
import java.util.HashMap;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0MqY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C585190MqY {
    public static Integer LIZ;

    public static void LIZJ(SimpleDraweeView draweeView, String url, String sceneTag) {
        Intrinsics.checkNotNullParameter(draweeView, "draweeView");
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(sceneTag, "sceneTag");
        boolean zLIZIZ = false;
        try {
            zLIZIZ = LIZIZ(draweeView, url, "ec_na_mall", sceneTag);
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.sh.ma.ho.t.UIUtilsKt", "bindByImageX", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
        if (!zLIZIZ) {
            draweeView.setImageURI(url);
        }
    }

    public static final boolean LIZIZ(SimpleDraweeView draweeView, String url, String bizTag, String sceneTag) {
        Intrinsics.checkNotNullParameter(draweeView, "draweeView");
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(bizTag, "bizTag");
        Intrinsics.checkNotNullParameter(sceneTag, "sceneTag");
        return LIZ(draweeView, null, url, bizTag, sceneTag);
    }

    public static final boolean LIZ(SimpleDraweeView draweeView, C346890Dc4 c346890Dc4, String url, String bizTag, String sceneTag) {
        InterfaceC589740Mxt iHybridHostFrescoService;
        Boolean boolValueOf;
        IHybridHostABService hostAB;
        C584300Mp7 c584300Mp7LJIIJJI;
        String str;
        String str2;
        Intrinsics.checkNotNullParameter(draweeView, "draweeView");
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(bizTag, "bizTag");
        Intrinsics.checkNotNullParameter(sceneTag, "sceneTag");
        HashMap<String, Object> map = new HashMap<>();
        ECHybrid eCHybrid = ECHybrid.INSTANCE;
        IHybridHostService iHybridHostServiceObtainECHostService = eCHybrid.obtainECHostService();
        if (iHybridHostServiceObtainECHostService != null && (hostAB = iHybridHostServiceObtainECHostService.getHostAB()) != null && (c584300Mp7LJIIJJI = hostAB.LJIIJJI()) != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("");
            boolean z = c584300Mp7LJIIJJI.LIZ;
            String str3 = ProfileManager.VERSION;
            if (!z) {
                str = "0";
            } else {
                str = ProfileManager.VERSION;
            }
            sb.append(str);
            String strRelease = StringBuilderCache.release(sb);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(strRelease);
            if (!c584300Mp7LJIIJJI.LIZIZ) {
                str2 = "0";
            } else {
                str2 = ProfileManager.VERSION;
            }
            sb2.append(str2);
            String strRelease2 = StringBuilderCache.release(sb2);
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append(strRelease2);
            sb3.append(c584300Mp7LJIIJJI.LIZ());
            String strRelease3 = StringBuilderCache.release(sb3);
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append(strRelease3);
            if (!c584300Mp7LJIIJJI.LJ) {
                str3 = "0";
            }
            sb4.append(str3);
            map.put("ec_na_mall_preload_image_opt", StringBuilderCache.release(sb4));
        }
        IHybridHostService iHybridHostServiceObtainECHostService2 = eCHybrid.obtainECHostService();
        if (iHybridHostServiceObtainECHostService2 != null && (iHybridHostFrescoService = iHybridHostServiceObtainECHostService2.getIHybridHostFrescoService()) != null && (boolValueOf = Boolean.valueOf(iHybridHostFrescoService.LIZLLL(draweeView, c346890Dc4, url, bizTag, sceneTag, map, null, null))) != null && !Intrinsics.areEqual(boolValueOf, Boolean.FALSE)) {
            return true;
        }
        return false;
    }
}
