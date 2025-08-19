package X;

import android.content.Context;
import com.bytedance.android.livesdk.livecommerce.dynamiccontext.LiveDynamicContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Lazy;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.1Gk2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2344991Gk2 {
    public static final /* synthetic */ int LIZ = 0;

    /* JADX WARN: Removed duplicated region for block: B:8:0x001b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean LIZ(java.lang.String r3, java.lang.String r4) {
        /*
            com.bytedance.android.livesdk.livecommerce.ab.ECLiveABUtils r2 = com.bytedance.android.livesdk.livecommerce.ab.ECLiveABUtils.INSTANCE
            java.lang.Integer r0 = r2.getEC_LIVE_ADD_CART_ANIMATION_OPT()
            r1 = 1
            if (r0 == 0) goto L1b
            int r0 = r0.intValue()
            if (r0 != r1) goto L1b
            boolean r0 = com.bytedance.android.livesdk.livecommerce.room.controller.business.EntryController.T1
            com.bytedance.android.livesdk.livecommerce.room.controller.business.EntryController r0 = com.bytedance.android.livesdk.livecommerce.room.controller.ControllerCenter.LJ(r3, r4)
            int r0 = r0.LJJLIIIIJ()
            if (r0 == 0) goto L33
        L1b:
            java.lang.Integer r0 = r2.getEC_LIVE_ADD_CART_ANIMATION_RETAIL_OPT()
            if (r0 == 0) goto L34
            int r0 = r0.intValue()
            if (r0 != r1) goto L34
            boolean r0 = com.bytedance.android.livesdk.livecommerce.room.controller.business.EntryController.T1
            com.bytedance.android.livesdk.livecommerce.room.controller.business.EntryController r0 = com.bytedance.android.livesdk.livecommerce.room.controller.ControllerCenter.LJ(r3, r4)
            int r0 = r0.LJJLIIIIJ()
            if (r0 != r1) goto L34
        L33:
            return r1
        L34:
            r1 = 0
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2344991Gk2.LIZ(java.lang.String, java.lang.String):boolean");
    }

    public static boolean LIZIZ(Context context, float[] sourceLocation, float[] destinationLocation, long j, String str, final Function0 function0) {
        Object obj;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(sourceLocation, "sourceLocation");
        Intrinsics.checkNotNullParameter(destinationLocation, "destinationLocation");
        if (sourceLocation.length != 2 || destinationLocation.length != 2) {
            return false;
        }
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("source_loc_x", ArraysKt___ArraysKt.getOrNull(sourceLocation, 0));
            jSONObject.put("source_loc_y", ArraysKt___ArraysKt.getOrNull(sourceLocation, 1));
            jSONObject.put("destination_loc_x", ArraysKt___ArraysKt.getOrNull(destinationLocation, 0));
            jSONObject.put("destination_loc_y", ArraysKt___ArraysKt.getOrNull(destinationLocation, 1));
            jSONObject.put("delay", j);
            jSONObject.put("animation_image_url", str);
            Result.m1866constructorimpl(jSONObject);
            obj = jSONObject;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.li.liv.pro23.ut.ECLiveNewAddCartMotionHelper", "showNewAddCartMotion", "java/lang/Throwable", ProfileManager.VERSION);
            Object objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
            obj = objCreateFailure;
        }
        boolean zM1872isFailureimpl = Result.m1872isFailureimpl(obj);
        Object obj2 = obj;
        if (zM1872isFailureimpl) {
            obj2 = null;
        }
        Lazy<LiveDynamicContext> lazy = LiveDynamicContext.LIZJ;
        C623880OSh.LIZ().LIZ().LIZ(context, new C0OSP("LiveList", "live_list_show_add_cart_motion", obj2), null, null, new InterfaceC2346711Gmo() { // from class: X.1Gk5
            @Override // X.InterfaceC2346711Gmo
            public final void onFail(int i, String str2) {
            }

            @Override // X.InterfaceC2346711Gmo
            public final void onSuccess() {
                Function0<Unit> function02 = function0;
                if (function02 != null) {
                    function02.invoke();
                }
            }
        });
        return true;
    }
}
