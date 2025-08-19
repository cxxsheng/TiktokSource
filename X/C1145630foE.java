package X;

import android.content.Context;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.incentive_publish.shortvideo.videoredpack.VideoRedPacketShareDialog;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0foE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1145630foE extends AbstractC1106090emS {
    public static final C1145630foE LIZ = new C1145630foE();

    public final boolean LIZ(Context context, JSONObject jSONObject, JSONObject jSONObject2) throws NumberFormatException {
        int i;
        String strOptString = jSONObject.optString("redpacket_num", "0");
        String strOptString2 = jSONObject.optString("item_id", "");
        String strOptString3 = jSONObject.optString("schema", "");
        String strOptString4 = jSONObject.optString("schema_type", ProfileManager.VERSION);
        String strOptString5 = jSONObject.optString("object_id", "");
        String strOptString6 = jSONObject.optString("extra_params");
        int i2 = 0;
        if (context == null || !(context instanceof FragmentActivity)) {
            return false;
        }
        try {
            Intrinsics.checkNotNull(strOptString4);
            i = Integer.parseInt(strOptString4);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.js.luc19", "dorea1pr", "java/lang/Exception", ProfileManager.VERSION);
            i = 1;
        }
        C1147410fr6 c1147410fr6 = new C1147410fr6(strOptString3, Integer.valueOf(i), strOptString5, strOptString6);
        C1145640foF c1145640foF = VideoRedPacketShareDialog.Companion;
        FragmentActivity fragmentActivity = (FragmentActivity) context;
        try {
            Intrinsics.checkNotNull(strOptString);
            i2 = Integer.parseInt(strOptString);
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.js.luc19", "dorea1pr", "java/lang/Exception", ProfileManager.VERSION);
        }
        Integer numValueOf = Integer.valueOf(i2);
        c1145640foF.getClass();
        C1145640foF.LIZ(fragmentActivity, numValueOf, strOptString2, c1147410fr6, null);
        return true;
    }
}
