package X;

import com.bytedance.android.gamecp.common.utils.Sp;
import com.bytedance.android.gamecp.host_api.HostProxy;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.gamecp.cloudgame_impl.api.LoginType;
import com.bytedance.gamecp.cloudgame_impl.utils.CloudGameContext;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.12BF, reason: invalid class name */
/* loaded from: classes35.dex */
public final class C12BF {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(String gameId) {
        Intrinsics.checkNotNullParameter(gameId, "gameId");
        if (!C12BS.LIZ.getValue().LIZ()) {
            return;
        }
        C197347123a.LIZLLL("login_session_sp", "clear loginCache");
        Keva kevaLIZ = Sp.LIZ();
        String key = LIZLLL(gameId);
        Intrinsics.checkNotNullParameter(kevaLIZ, "<this>");
        Intrinsics.checkNotNullParameter(key, "key");
        kevaLIZ.storeString(key, "");
    }

    public static String LIZLLL(String str) {
        String strLIZLLL = CloudGameContext.LIZLLL(str);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("login_session#");
        sb.append(HostProxy.getHostService().getUserService().getCurUserId());
        sb.append('#');
        sb.append(strLIZLLL);
        return StringBuilderCache.release(sb);
    }

    public static C962150b2I LIZIZ(String gameId) {
        Object objCreateFailure;
        Object objCreateFailure2;
        float fLIZIZ;
        Intrinsics.checkNotNullParameter(gameId, "gameId");
        if (!C12BS.LIZ.getValue().LIZ()) {
            return null;
        }
        try {
            Gson gson = C19776212Iz.LIZJ;
            Keva kevaLIZ = Sp.LIZ();
            String key = LIZLLL(gameId);
            Intrinsics.checkNotNullParameter(kevaLIZ, "<this>");
            Intrinsics.checkNotNullParameter(key, "key");
            String string = kevaLIZ.getString(key, "");
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            objCreateFailure = (C962150b2I) gson.fromJson(string, C962150b2I.class);
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.g.cl.bus2.tx.txl", "gses", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = null;
        }
        C962150b2I c962150b2I = (C962150b2I) objCreateFailure;
        if (c962150b2I == null) {
            try {
                Gson gson2 = C19776212Iz.LIZJ;
                Keva kevaLIZ2 = Sp.LIZ();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("login_session#");
                sb.append(HostProxy.getHostService().getUserService().getCurUserId());
                sb.append('#');
                sb.append(gameId);
                String key2 = StringBuilderCache.release(sb);
                Intrinsics.checkNotNullParameter(kevaLIZ2, "<this>");
                Intrinsics.checkNotNullParameter(key2, "key");
                String string2 = kevaLIZ2.getString(key2, "");
                Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                objCreateFailure2 = (C962150b2I) gson2.fromJson(string2, C962150b2I.class);
                Result.m1866constructorimpl(objCreateFailure2);
            } catch (Throwable th2) {
                CatcherTrace.reportThrowable(th2, "c.b.g.cl.bus2.tx.txl", "gses", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure2 = ResultKt.createFailure(th2);
                Result.m1866constructorimpl(objCreateFailure2);
            }
            if (Result.m1872isFailureimpl(objCreateFailure2)) {
                objCreateFailure2 = null;
            }
            c962150b2I = (C962150b2I) objCreateFailure2;
            if (c962150b2I == null) {
                return null;
            }
        }
        if (c962150b2I.LIZ <= 0) {
            return null;
        }
        C12BQ c12bq = LoginType.Companion;
        Integer numValueOf = Integer.valueOf(c962150b2I.LIZIZ);
        c12bq.getClass();
        int i = C12BJ.LIZ[C12BQ.LIZ(numValueOf).ordinal()];
        if (i != 1) {
            if (i != 2) {
                fLIZIZ = 0.0f;
            } else {
                fLIZIZ = C12BS.LIZ.getValue().LIZJ();
            }
        } else {
            fLIZIZ = C12BS.LIZ.getValue().LIZIZ();
        }
        long jCurrentTimeMillis = ((System.currentTimeMillis() / 1000) / 60) - c962150b2I.LIZ;
        if (jCurrentTimeMillis < 0 || jCurrentTimeMillis > fLIZIZ * 60) {
            return null;
        }
        return c962150b2I;
    }

    public static void LIZJ(String gameId, LoginType loginType) {
        Object objCreateFailure;
        Intrinsics.checkNotNullParameter(gameId, "gameId");
        Intrinsics.checkNotNullParameter(loginType, "loginType");
        if (!C12BS.LIZ.getValue().LIZ() && !C1921450zzY.LIZ.getValue().booleanValue()) {
            return;
        }
        C962150b2I c962150b2I = new C962150b2I(0L, -1);
        c962150b2I.LIZ = (System.currentTimeMillis() / 1000) / 60;
        c962150b2I.LIZIZ = loginType.getType();
        try {
            objCreateFailure = C1753206n1.LIZ(c962150b2I);
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.g.cl.bus2.tx.txl", "salogca", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = null;
        }
        String str = (String) objCreateFailure;
        if (str == null) {
            str = "";
        }
        C197347123a.LIZLLL("login_session_sp", "save login ".concat(str));
        Keva kevaLIZ = Sp.LIZ();
        String key = LIZLLL(gameId);
        Intrinsics.checkNotNullParameter(kevaLIZ, "<this>");
        Intrinsics.checkNotNullParameter(key, "key");
        kevaLIZ.storeString(key, str);
    }
}
