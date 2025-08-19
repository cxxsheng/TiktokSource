package X;

import android.view.View;
import android.view.ViewGroup;
import android.widget.ProgressBar;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.02ZF, reason: invalid class name */
/* loaded from: classes.dex */
public final class C02ZF {
    public static int LIZ;

    public static String LIZ(View view) {
        if (view.getContext() != null && view.getContext().getResources() != null) {
            StringBuilder sb = new StringBuilder(128);
            int i = LIZ;
            LIZ = i + 1;
            sb.append(i);
            if (view instanceof ProgressBar) {
                sb.append("#ProgressBar#");
            }
            return sb.toString();
        }
        return "";
    }

    public static JSONObject LIZIZ(ViewGroup viewGroup, List<Integer> list, HashSet<Integer> hashSet) throws JSONException {
        boolean z;
        if (viewGroup == null) {
            return null;
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("id", viewGroup.getId());
            for (int i = 0; i < viewGroup.getChildCount(); i++) {
                View childAt = viewGroup.getChildAt(i);
                if (childAt.getId() != -1) {
                    z = true;
                } else {
                    z = false;
                }
                if (z) {
                    ArrayList arrayList = (ArrayList) list;
                    if (arrayList.contains(Integer.valueOf(childAt.getId()))) {
                        hashSet.add(Integer.valueOf(childAt.getId()));
                    } else {
                        arrayList.add(Integer.valueOf(childAt.getId()));
                    }
                }
                if (childAt instanceof ViewGroup) {
                    jSONObject.put(LIZ(childAt), LIZIZ((ViewGroup) childAt, list, hashSet));
                } else {
                    jSONObject.put(LIZ(childAt), String.valueOf(childAt.getId()));
                }
            }
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.ut.vie26", "gvtre", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        return jSONObject;
    }
}
