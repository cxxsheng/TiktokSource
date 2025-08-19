package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.services.publish.AnchorTransData;
import java.util.HashMap;
import java.util.Iterator;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0Ukn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C785460Ukn {
    public static void LIZ(AnchorTransData data, String str) {
        Object obj;
        Intrinsics.checkNotNullParameter(data, "data");
        if (str == null) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            HashMap map = new HashMap();
            Iterator<String> itKeys = jSONObject.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                map.put(next, jSONObject.get(next).toString());
            }
            Result.m1866constructorimpl(map);
            obj = map;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.com1.mus92", "aplexfli", "java/lang/Throwable", ProfileManager.VERSION);
            Object objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
            obj = objCreateFailure;
        }
        boolean zM1872isFailureimpl = Result.m1872isFailureimpl(obj);
        Object obj2 = obj;
        if (zM1872isFailureimpl) {
            obj2 = null;
        }
        HashMap map2 = (HashMap) obj2;
        if (map2 != null) {
            String id = data.getId();
            if (id == null) {
                id = "";
            }
            map2.put("star_single_song_meta_song_id", id);
            data.setEventParams(map2);
            data.setFinishEventParams(map2);
        }
    }
}
