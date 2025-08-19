package Y;

import X.C21223317um;
import com.bytedance.android.live.GsonHelper;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonObject;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes8.dex */
public class AObjectS109S0000000_15 implements Function1 {
    public final int $t;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            case 2:
                return invoke$2(this, obj);
            default:
                return null;
        }
    }

    public AObjectS109S0000000_15(int i) {
        this.$t = i;
    }

    public static final Object invoke$0(AObjectS109S0000000_15 aObjectS109S0000000_15, Object obj) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("createCustomDeal subscribed on thread ");
        sb.append(ThreadMethodProxy.currentThread().getName());
        C21223317um.LIZ("Recharge/AioRechargeDealService", StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static final Object invoke$2(AObjectS109S0000000_15 aObjectS109S0000000_15, Object obj) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("sendDialog error: ");
        sb.append(((Throwable) obj).getMessage());
        C21223317um.LIZJ(4, "RedPacketPlugin", StringBuilderCache.release(sb), null);
        return Unit.INSTANCE;
    }

    public static final Object invoke$1(AObjectS109S0000000_15 aObjectS109S0000000_15, Object obj) {
        String it = (String) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        try {
            JsonObject jsonObject = (JsonObject) GsonHelper.get().fromJson(it, JsonObject.class);
            if (jsonObject == null) {
                return new JsonObject();
            }
            return jsonObject;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.l.rev1.pla.str7.im.SeiServiceImpl", "decodedSeiData$lambda$0", "java/lang/Throwable", ProfileManager.VERSION);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("failed to decode sei data: ");
            sb.append(th);
            sb.append(": ");
            sb.append(it);
            C21223317um.LIZJ(4, "SeiServiceImpl", StringBuilderCache.release(sb), null);
            return new JsonObject();
        }
    }
}
