package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.shortvideo.ui.TimeSpeedModelExtension;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0RLA, reason: invalid class name */
/* loaded from: classes9.dex */
public final class C0RLA {
    public static final /* synthetic */ int LIZ = 0;

    @JvmStatic
    public static final String LIZ(ArrayList<TimeSpeedModelExtension> arrayList) {
        JSONArray jSONArray = new JSONArray();
        if (arrayList != null) {
            try {
                Iterator<TimeSpeedModelExtension> it = arrayList.iterator();
                while (it.hasNext()) {
                    ArrayList<String> stringArrayList = it.next().recordExtras.getStringArrayList("sticker_transparent_publish_message");
                    if (stringArrayList != null) {
                        Iterator<String> it2 = stringArrayList.iterator();
                        while (it2.hasNext()) {
                            jSONArray.put(new JSONObject(it2.next()));
                        }
                    }
                }
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.up.sti29", "paviseg1", "org/json/JSONException", ProfileManager.VERSION);
            }
        }
        String string = jSONArray.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }
}
