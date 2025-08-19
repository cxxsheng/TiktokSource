package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.ss.android.ugc.aweme.ml.video.channel.abtest.MLChannelFeedDataOpt;
import com.ss.android.ugc.aweme.utils.GsonProvider;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.18QS, reason: invalid class name */
/* loaded from: classes40.dex */
public final class C18QS {
    public static final C18QS LIZ = new C18QS();
    public static volatile Gson LIZIZ;
    public static volatile Gson LIZJ;

    public static Gson LIZIZ() {
        LIZJ();
        Gson gson = LIZIZ;
        Intrinsics.checkNotNull(gson);
        return gson;
    }

    public static void LIZJ() {
        Gson gson;
        if (LIZIZ == null) {
            synchronized (C18QS.class) {
                if (LIZIZ == null) {
                    if (MLChannelFeedDataOpt.LIZ().LIZJ() != 1 || (gson = GsonProvider.CC.get().getGson()) == null) {
                        gson = GsonUtil.getGson();
                    }
                    LIZIZ = gson;
                }
            }
        }
    }

    public static Gson LIZ(C18QS c18qs) {
        c18qs.getClass();
        LIZJ();
        if (MLChannelFeedDataOpt.LIZ().LIZJ() == 2) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (LIZJ == null) {
                synchronized (C18QS.class) {
                    if (LIZJ == null) {
                        C18QS c18qs2 = LIZ;
                        Gson gson = LIZIZ;
                        Intrinsics.checkNotNull(gson);
                        c18qs2.getClass();
                        try {
                            Gson gsonCreate = gson.newBuilder().create();
                            Intrinsics.checkNotNullExpressionValue(gsonCreate, "optGson(...)");
                            gson = gsonCreate;
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ml.vi.cha1.new9.rep.MLGsonOpt", "optgs", "java/lang/Throwable", ProfileManager.VERSION);
                        }
                        LIZJ = gson;
                    }
                }
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("getAwemeGson cost:");
            sb.append(System.currentTimeMillis() - jCurrentTimeMillis);
            C21331418Td.LIZIZ(StringBuilderCache.release(sb));
            Gson gson2 = LIZJ;
            Intrinsics.checkNotNull(gson2);
            return gson2;
        }
        Gson gson3 = LIZIZ;
        Intrinsics.checkNotNull(gson3);
        return gson3;
    }
}
