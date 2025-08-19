package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.poi.service.LifeServiceCardStatus;
import io.reactivex.Observable;
import io.reactivex.schedulers.Schedulers;
import java.util.Iterator;
import java.util.concurrent.Callable;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0cKJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1011760cKJ {
    public static final /* synthetic */ int LIZ = 0;

    @JvmStatic
    public static final void LIZ(final Aweme aweme, final LifeServiceCardStatus status, final String str, final String str2) {
        String aid;
        Iterator<String> itKeys;
        Intrinsics.checkNotNullParameter(status, "status");
        if (C220700mQ.LIZ) {
            Observable.fromCallable(new Callable() { // from class: X.0cKK
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    Object objCreateFailure;
                    String aid2;
                    Iterator<String> itKeys2;
                    String str3 = str;
                    LifeServiceCardStatus lifeServiceCardStatus = status;
                    Aweme aweme2 = aweme;
                    String str4 = str2;
                    try {
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("enter_from", str3);
                        jSONObject.put("card_action", lifeServiceCardStatus.getStatus());
                        if (aweme2 != null) {
                            aid2 = aweme2.getAid();
                        } else {
                            aid2 = null;
                        }
                        jSONObject.put("card_id", aid2);
                        jSONObject.put("card_link_type", C1011750cKI.LIZJ(aweme2));
                        if (str4 != null) {
                            jSONObject.put("error_msg", str4);
                        }
                        jSONObject.put("is_alien_card", 1);
                        jSONObject.put("card_scene", C1011750cKI.LIZ(aweme2));
                        jSONObject.put("sub_card_type", C1011750cKI.LIZLLL(aweme2));
                        JSONObject jSONObjectLIZIZ = C1011750cKI.LIZIZ(aweme2);
                        if (jSONObjectLIZIZ != null && (itKeys2 = jSONObjectLIZIZ.keys()) != null) {
                            while (itKeys2.hasNext()) {
                                String next = itKeys2.next();
                                Object objOpt = jSONObjectLIZIZ.opt(next);
                                if (objOpt != null) {
                                    jSONObject.put(next, objOpt);
                                }
                            }
                        }
                        C1002310c54.LIZLLL("life_service_card_status", jSONObject);
                        objCreateFailure = Unit.INSTANCE;
                        Result.m1866constructorimpl(objCreateFailure);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.s.a.u.aw.p.dc.ali2.LifeServiceAlienCardTracker$reportLifeServiceCardStatus$1", "call-xLWZpok", "java/lang/Throwable", ProfileManager.VERSION);
                        objCreateFailure = ResultKt.createFailure(th);
                        Result.m1866constructorimpl(objCreateFailure);
                    }
                    return Result.m1865boximpl(objCreateFailure);
                }
            }).subscribeOn(Schedulers.io()).subscribe();
            return;
        }
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("enter_from", str);
        jSONObject.put("card_action", status.getStatus());
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        jSONObject.put("card_id", aid);
        jSONObject.put("card_link_type", C1011750cKI.LIZJ(aweme));
        if (str2 != null) {
            jSONObject.put("error_msg", str2);
        }
        jSONObject.put("is_alien_card", 1);
        jSONObject.put("card_scene", C1011750cKI.LIZ(aweme));
        jSONObject.put("sub_card_type", C1011750cKI.LIZLLL(aweme));
        JSONObject jSONObjectLIZIZ = C1011750cKI.LIZIZ(aweme);
        if (jSONObjectLIZIZ != null && (itKeys = jSONObjectLIZIZ.keys()) != null) {
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                Object objOpt = jSONObjectLIZIZ.opt(next);
                if (objOpt != null) {
                    jSONObject.put(next, objOpt);
                }
            }
        }
        C1002310c54.LIZLLL("life_service_card_status", jSONObject);
    }
}
