package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.account.model.AccountListenerParam;
import com.ss.android.ugc.aweme.account.service.IAccountService;
import com.ss.android.ugc.aweme.profile.model.User;
import java.util.Calendar;
import java.util.Iterator;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.1Axp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2200661Axp {
    public static final C2200661Axp LIZ = new C2200661Axp();
    public static JSONObject LIZIZ = LIZIZ();

    static {
        AccountProxyService.get().addLoginOrLogoutListener(new IAccountService.ILoginOrLogoutListener() { // from class: X.1Axq
            @Override // com.ss.android.ugc.aweme.account.service.IAccountService.ILoginOrLogoutListener
            public final /* synthetic */ AccountListenerParam getListenerParam() {
                return IAccountService.ILoginOrLogoutListener.CC.$default$getListenerParam(this);
            }

            @Override // com.ss.android.ugc.aweme.account.service.IAccountService.ILoginOrLogoutListener
            public final String getListenerTag() {
                return "LogisticsFrequencyHelper";
            }

            @Override // com.ss.android.ugc.aweme.account.service.IAccountService.ILoginOrLogoutListener
            public final void onAccountResult(int i, boolean z, int i2, User user) {
                C2200661Axp.LIZ.getClass();
                C2200661Axp.LIZIZ = C2200661Axp.LIZIZ();
            }
        });
    }

    public static String LIZ() {
        String curSecUserId = AccountProxyService.userService().getCurSecUserId();
        curSecUserId.toString();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("logistics_dot_frequency_record_");
        sb.append(curSecUserId);
        return StringBuilderCache.release(sb);
    }

    public static JSONObject LIZIZ() {
        String str = "{}";
        JSONObject jSONObject = new JSONObject();
        try {
            C0NHX c0nhx = C0NHX.LIZ;
            LIZ.getClass();
            String string = c0nhx.getString(LIZ(), "{}");
            if (string != null) {
                str = string;
            }
            JSONObject jSONObject2 = new JSONObject(str);
            try {
                Result.m1866constructorimpl(Unit.INSTANCE);
                return jSONObject2;
            } catch (Throwable th) {
                th = th;
                jSONObject = jSONObject2;
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.com2.sd.ord2.log18", "gfrejobj", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
                return jSONObject;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    public static boolean LIZJ() {
        boolean z;
        long jCurrentTimeMillis;
        long jOptLong;
        int iOptInt;
        Iterator<String> itKeys = LIZIZ.keys();
        Intrinsics.checkNotNull(itKeys);
        boolean z2 = false;
        while (itKeys.hasNext()) {
            JSONObject jSONObjectOptJSONObject = LIZIZ.optJSONObject(itKeys.next());
            if (jSONObjectOptJSONObject == null) {
                jSONObjectOptJSONObject = new JSONObject();
            }
            try {
                jCurrentTimeMillis = System.currentTimeMillis();
                jOptLong = jSONObjectOptJSONObject.optLong("logistics_yellow_dot_last_time", 0L);
                iOptInt = jSONObjectOptJSONObject.optInt("logistics_yellow_dot_shown_times", 0);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.com2.sd.ord2.log18", "isrea5limtim1", "java/lang/Throwable", ProfileManager.VERSION);
                Object objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
                Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
                if (thM1869exceptionOrNullimpl != null) {
                    EnsureManager.ensureNotReachHere(thM1869exceptionOrNullimpl);
                }
            }
            if (LIZLLL(jOptLong, jCurrentTimeMillis) && iOptInt >= 3) {
                z = true;
            } else {
                z = false;
            }
            z2 |= z;
        }
        return z2;
    }

    public static boolean LIZLLL(long j, long j2) {
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis(j);
        Calendar calendar2 = Calendar.getInstance();
        calendar2.setTimeInMillis(j2);
        if (calendar.get(1) == calendar2.get(1) && calendar.get(2) == calendar2.get(2) && calendar.get(5) == calendar2.get(5)) {
            return true;
        }
        return false;
    }
}
