package X;

import com.bytedance.android.btm.impl.page.model.Flag;
import com.bytedance.android.btm.impl.page.model.PageInfo;
import com.bytedance.android.btm.impl.page.model.PageInfoStack;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.1Ezu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2303871Ezu {
    public static C2303881Ezv LIZ(String str) {
        boolean z;
        if (str != null && str.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            return null;
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            C2303881Ezv c2303881Ezv = new C2303881Ezv();
            PageInfoStack.Companion.getClass();
            PageInfo pageInfoCreate = C2303741Ezh.LIZ().create();
            String strOptString = jSONObject.optString("pageInfo");
            Intrinsics.checkExpressionValueIsNotNull(strOptString, "json.optString(\"pageInfo\")");
            pageInfoCreate.parse(strOptString);
            c2303881Ezv.LIZIZ = pageInfoCreate;
            c2303881Ezv.LIZJ = Flag.NOT_SURE;
            c2303881Ezv.LIZLLL = jSONObject.optBoolean("sentEvent");
            return c2303881Ezv;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.bt.im.pag.mo.PausedInfo$Companion", "fstr", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
            return null;
        }
    }
}
