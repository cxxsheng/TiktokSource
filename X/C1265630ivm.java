package X;

import android.app.Activity;
import android.util.Pair;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.crash.util.FileUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.File;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0ivm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1265630ivm {
    public static void LIZ(File file) throws JSONException {
        Window window;
        View viewPeekDecorView;
        JSONArray jSONArray = new JSONArray();
        ArrayList<WeakReference<Activity>> arrayList = C1265440ivT.LIZJ().LJII;
        if (arrayList != null && arrayList.size() > 0) {
            LinkedList linkedList = new LinkedList();
            Iterator<WeakReference<Activity>> it = arrayList.iterator();
            while (it.hasNext()) {
                Activity activity = it.next().get();
                if (activity != null && (window = activity.getWindow()) != null && (viewPeekDecorView = window.peekDecorView()) != null) {
                    JSONObject jSONObject = new JSONObject();
                    linkedList.add(new Pair(viewPeekDecorView, jSONObject));
                    jSONArray.put(jSONObject);
                }
            }
            while (!linkedList.isEmpty()) {
                Pair pair = (Pair) linkedList.pop();
                View view = (View) pair.first;
                JSONObject jSONObject2 = (JSONObject) pair.second;
                C1265410ivQ.LJIIIZ(jSONObject2, "cls", String.valueOf(view.getClass()));
                if (view instanceof ViewGroup) {
                    ViewGroup viewGroup = (ViewGroup) view;
                    int childCount = viewGroup.getChildCount();
                    JSONArray jSONArray2 = new JSONArray();
                    C1265410ivQ.LJIIIZ(jSONObject2, "children", jSONArray2);
                    for (int i = 0; i < childCount; i++) {
                        try {
                            View childAt = viewGroup.getChildAt(i);
                            if (childAt != null) {
                                JSONObject jSONObject3 = new JSONObject();
                                jSONArray2.put(jSONObject3);
                                linkedList.push(new Pair(childAt, jSONObject3));
                            }
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.b.cr.dumper.ViewTree", "gvtre", "java/lang/Throwable", ProfileManager.VERSION);
                        }
                    }
                }
            }
            try {
                FileUtils.LJII(new File(file, "viewTree.txt"), jSONArray);
            } catch (Throwable th2) {
                CatcherTrace.reportThrowable(th2, "c.b.cr.dumper.ViewTree", "dum", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
    }
}
