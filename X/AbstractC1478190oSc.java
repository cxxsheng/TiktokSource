package X;

import com.bytedance.android.live.broadcastgame.xplay.XplayLog;
import com.bytedance.android.live.core.monitor.LiveTracingMonitor;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.config.SSettingKey;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.xiaomi.mipush.sdk.Constants;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0oSc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public abstract class AbstractC1478190oSc {
    public static final /* synthetic */ int LIZJ = 0;
    public final C1478200oSd LIZ;
    public final C1478220oSf LIZIZ;

    public abstract void LJ();

    public abstract void LJFF();

    public AbstractC1478190oSc(C1478200oSd screenDetectorParams) {
        Intrinsics.checkNotNullParameter(screenDetectorParams, "screenDetectorParams");
        this.LIZ = screenDetectorParams;
        C1478220oSf value = new SSettingKey<C1478220oSf>() { // from class: X.0oSi
            {
                new C1478220oSf();
                new C1478220oSf();
            }
        }.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        this.LIZIZ = value;
    }

    public final void LIZIZ(String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        if (this.LIZIZ.LIZLLL()) {
            XplayLog.LIZJ("XplayScreenDetect", msg);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static JSONObject LIZ(AbstractC1478190oSc abstractC1478190oSc, Function1 block) {
        JSONObject jSONObject;
        JSONObject jSONObject2 = new JSONObject();
        abstractC1478190oSc.getClass();
        Intrinsics.checkNotNullParameter(block, "block");
        try {
            JSONObject jSONObject3 = (JSONObject) block.invoke(jSONObject2);
            Result.m1866constructorimpl(jSONObject3);
            jSONObject = jSONObject3;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.l.bro2.xpl.scr15.abs30", "j", "java/lang/Throwable", ProfileManager.VERSION);
            Object objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
            jSONObject = objCreateFailure;
        }
        if (!Result.m1872isFailureimpl(jSONObject)) {
            jSONObject2 = jSONObject;
        }
        return jSONObject2;
    }

    public final void LIZJ(String serviceName, JSONObject jSONObject, JSONObject jSONObject2, JSONObject jSONObject3) {
        JSONObject jSONObject4;
        Intrinsics.checkNotNullParameter(serviceName, "serviceName");
        if (jSONObject == null) {
            jSONObject4 = new JSONObject();
        } else {
            jSONObject4 = jSONObject;
        }
        try {
            jSONObject4.put("is_anchor", C279740Ar3.LIZIZ(this.LIZ.LIZ));
            jSONObject4.put("room_id", this.LIZ.LIZIZ);
            jSONObject4.put("anchor_id", this.LIZ.LIZJ);
            this.LIZ.getClass();
            jSONObject4.put("user_id", ((IUserService) ServiceManager.LJIIJ(IUserService.class)).user().getCurrentUserIdStr());
            jSONObject4.put("game_id", this.LIZ.LIZLLL);
            jSONObject4.put(Constants.APP_ID, this.LIZ.LJ);
            Result.m1866constructorimpl(jSONObject4.put("game_name", this.LIZ.LJFF));
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.l.bro2.xpl.scr15.abs30", "apcomp", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(serviceName);
        sb.append(": ");
        sb.append(jSONObject);
        sb.append(' ');
        sb.append(jSONObject2);
        sb.append(' ');
        sb.append(jSONObject3);
        LIZIZ(StringBuilderCache.release(sb));
        LiveTracingMonitor.LJ(serviceName, LiveTracingMonitor.EventModule.XPLAY, jSONObject4, jSONObject2, jSONObject3);
    }
}
