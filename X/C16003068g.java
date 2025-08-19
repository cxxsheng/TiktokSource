package X;

import com.GlobalProxyLancet;
import com.bytedance.android.live.core.utils.GlobalHandler;
import com.bytedance.android.live.pushstream.IPushStreamService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.068g, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C16003068g {
    public static final RunnableC16004068h LIZ = RunnableC16004068h.a;

    public static void LIZ(boolean z) {
        Object objValueOf;
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("key_mg_in_cast", z);
            String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
            Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
            if (!z) {
                LIZIZ(1, null, false);
                LIZIZ(-1, strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, true);
                objValueOf = Boolean.valueOf(GlobalHandler.LIZIZ().postDelayed(LIZ, 5000L));
            } else {
                QmiHandler.removeCallbacks2(GlobalHandler.LIZIZ(), LIZ);
                LIZIZ(-1, strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, true);
                objValueOf = Unit.INSTANCE;
            }
            Result.m1866constructorimpl(objValueOf);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.l.o.im.min61.cas.MiniGameCastSeiUtil", "sendMiniGameCastStatusSEI", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }

    public static void LIZIZ(int i, String str, boolean z) {
        InterfaceC639450Ovs pushLiveStream = ((IPushStreamService) ServiceManager.LJIIJ(IPushStreamService.class)).getPushLiveStream();
        if (pushLiveStream != null) {
            pushLiveStream.addSeiField("key_game_in_cast", str, i, z, true);
        }
    }
}
