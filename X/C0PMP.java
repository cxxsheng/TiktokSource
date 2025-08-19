package X;

import com.bytedance.android.livesdk.link.model.IBattleLargeMatchBizExtra;
import com.bytedance.android.livesdk.link.model.IBattleNotifyPointMessage;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.revenue.platform.api.serialize.Json;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.TypesJVMKt;

/* renamed from: X.0PMP, reason: invalid class name */
/* loaded from: classes8.dex */
public final class C0PMP {
    public static final IBattleLargeMatchBizExtra LIZ(IBattleNotifyPointMessage iBattleNotifyPointMessage) {
        Object objCreateFailure;
        String bizExtraStr = iBattleNotifyPointMessage.getBizExtraStr();
        Object obj = null;
        if (bizExtraStr == null) {
            return null;
        }
        try {
            objCreateFailure = (IBattleLargeMatchBizExtra) Json.getGson().fromJson(bizExtraStr, TypesJVMKt.getJavaType(Reflection.typeOf(IBattleLargeMatchBizExtra.class)));
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.l.rev.im.mo.iba3", "gbizex", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (!Result.m1872isFailureimpl(objCreateFailure)) {
            obj = objCreateFailure;
        }
        return (IBattleLargeMatchBizExtra) obj;
    }
}
