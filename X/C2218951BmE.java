package X;

import android.app.Activity;
import android.content.Context;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.keva.Keva;
import com.bytedance.router.OpenResultCallback;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.multi_device_resume.utils.MultiDeviceLogParams;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1BmE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public final class C2218951BmE {
    public static String LIZ;
    public static final String LIZIZ;
    public static final String LIZJ;
    public static final Keva LIZLLL;

    static {
        Context applicationContext = AppContextManager.INSTANCE.getApplicationContext();
        String string = applicationContext.getString(R.string.__res_0x7f1165e0);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        LIZ = string;
        String string2 = applicationContext.getString(R.string.__res_0x7f1165e1);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        LIZIZ = string2;
        String string3 = applicationContext.getString(R.string.__res_0x7f1165df);
        Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
        LIZJ = string3;
        LIZLLL = Keva.getRepo("pad_cast_screen_repo");
    }

    public static void LIZ(final String str) {
        SmartRoute smartRouteBuildRoute;
        Activity currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
        if (currentActivity != null && (smartRouteBuildRoute = SmartRouter.buildRoute(currentActivity, str)) != null) {
            C0IIG.LIZIZ("pad_cast", "pad_cast", str, smartRouteBuildRoute, new OpenResultCallback() { // from class: X.1Bn2
                @Override // com.bytedance.router.OpenResultCallback
                public final void onActionResult(Object obj) {
                }

                @Override // com.bytedance.router.OpenResultCallback
                public final void onFail(String str2, String str3) {
                }

                @Override // com.bytedance.router.OpenResultCallback
                public final void onIntercept(String str2) {
                }

                @Override // com.bytedance.router.OpenResultCallback
                public final void onMatched(String str2) {
                }

                @Override // com.bytedance.router.OpenResultCallback
                public final void onMissed(String str2) {
                }

                @Override // com.bytedance.router.OpenResultCallback
                public final void onSuccess() {
                    String str2;
                    String str3;
                    String str4;
                    String str5;
                    String str6;
                    String str7;
                    String str8;
                    String str9;
                    String str10;
                    MultiDeviceLogParams.LIZIZ = true;
                    C2219461Bn3 c2219461Bn3LIZ = C2219441Bn1.LIZ(str);
                    EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                    String str11 = null;
                    if (c2219461Bn3LIZ != null) {
                        str2 = c2219461Bn3LIZ.LIZ;
                    } else {
                        str2 = null;
                    }
                    eventMapBuilderNewBuilder.appendParam("author_id", str2);
                    if (c2219461Bn3LIZ != null) {
                        str3 = c2219461Bn3LIZ.LIZIZ;
                    } else {
                        str3 = null;
                    }
                    eventMapBuilderNewBuilder.appendParam("room_id", str3);
                    if (c2219461Bn3LIZ != null) {
                        str4 = c2219461Bn3LIZ.LIZJ;
                    } else {
                        str4 = null;
                    }
                    eventMapBuilderNewBuilder.appendParam("from_device_id", str4);
                    if (c2219461Bn3LIZ != null) {
                        str5 = c2219461Bn3LIZ.LIZLLL;
                    } else {
                        str5 = null;
                    }
                    eventMapBuilderNewBuilder.appendParam("from_user_id", str5);
                    if (c2219461Bn3LIZ != null) {
                        str6 = c2219461Bn3LIZ.LJ;
                    } else {
                        str6 = null;
                    }
                    eventMapBuilderNewBuilder.appendParam(Scene.SCENE_SERVICE, str6);
                    if (c2219461Bn3LIZ != null) {
                        str7 = c2219461Bn3LIZ.LJFF;
                    } else {
                        str7 = null;
                    }
                    eventMapBuilderNewBuilder.appendParam("enter_from_on_cellphone", str7);
                    if (c2219461Bn3LIZ != null) {
                        str8 = c2219461Bn3LIZ.LJI;
                    } else {
                        str8 = null;
                    }
                    eventMapBuilderNewBuilder.appendParam("previous_page_on_cellphone", str8);
                    if (c2219461Bn3LIZ != null) {
                        str9 = c2219461Bn3LIZ.LJII;
                    } else {
                        str9 = null;
                    }
                    eventMapBuilderNewBuilder.appendParam("is_landscape_status_on_cellphone", str9);
                    if (c2219461Bn3LIZ != null) {
                        str10 = c2219461Bn3LIZ.LJIIIIZZ;
                    } else {
                        str10 = null;
                    }
                    eventMapBuilderNewBuilder.appendParam("enter_method_on_cellphone", str10);
                    if (c2219461Bn3LIZ != null) {
                        str11 = c2219461Bn3LIZ.LJIIIZ;
                    }
                    eventMapBuilderNewBuilder.appendParam("aweme_type", str11);
                    TrackerAttributionWrapper.mobClickHelperOnEventV3("continuing_remind_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.pad_impl.screen_cast.mob.PadProjectScreenMobHelper", "com.ss.android.ugc.aweme.pad_impl.screen_cast.mob.PadProjectScreenMobHelper", "mobPadScreenRemind", "(Ljava/lang/String;)V", "0");
                }
            });
            if (Unit.INSTANCE != null) {
                return;
            }
        }
        C109X.LIZIZ("PadCastController", "context is Null!!");
    }
}
