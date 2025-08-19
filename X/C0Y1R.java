package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.search.mob.ItemMobParam;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0Y1R, reason: invalid class name */
/* loaded from: classes15.dex */
public final class C0Y1R {
    @JvmStatic
    public static C871920Y2h LIZ(Aweme aweme, ItemMobParam mob, String str, String str2) {
        Object objCreateFailure;
        String strOptString;
        String strOptString2 = str;
        Intrinsics.checkNotNullParameter(mob, "mob");
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        try {
            objCreateFailure = new JSONObject(mob.LJIILIIL);
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.d.h.dou39", "c", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        JSONObject jSONObject = new JSONObject();
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = jSONObject;
        }
        JSONObject jSONObject2 = (JSONObject) objCreateFailure;
        String authorUid = aweme.getAuthorUid();
        String str3 = null;
        if ((authorUid == null || authorUid.length() <= 0) && ((authorUid = mob.LJJLIIIJILLIZJL) == null || authorUid.length() <= 0)) {
            authorUid = jSONObject2.optString("author_id");
        }
        int awemeType = aweme.getAwemeType();
        String str4 = mob.LJII;
        if (strOptString2 == null || strOptString2.length() <= 0) {
            strOptString2 = mob.LJIIIIZZ;
            if (strOptString2.length() <= 0) {
                strOptString2 = jSONObject2.optString("enter_method");
            }
        }
        String aid = aweme.getAid();
        if ((aid == null || aid.length() <= 0) && ((aid = mob.LJJJJLL) == null || aid.length() <= 0)) {
            aid = jSONObject2.optString("group_id");
        }
        String str5 = mob.LJIILJJIL;
        String str6 = mob.LJIILLIIL;
        int i = mob.LJIIZILJ;
        String str7 = mob.LJIIL;
        String str8 = mob.LJFF;
        Object objInvoke = mob.LJJIIJ.invoke();
        if (((String) objInvoke).length() <= 0) {
            objInvoke = null;
        }
        String str9 = (String) objInvoke;
        if (str9 == null) {
            String strInvoke = mob.LJIL.invoke(aweme);
            if (strInvoke.length() > 0) {
                str3 = strInvoke;
            }
            strOptString = str3;
            if (strOptString == null) {
                strOptString = jSONObject2.optString("search_result_id");
            }
        } else {
            strOptString = str9;
        }
        Intrinsics.checkNotNull(authorUid);
        Intrinsics.checkNotNull(strOptString2);
        Intrinsics.checkNotNull(aid);
        Intrinsics.checkNotNull(strOptString);
        return new C871920Y2h(awemeType, authorUid, str4, strOptString2, aid, str5, str6, str7, i, str8, strOptString, str2);
    }
}
