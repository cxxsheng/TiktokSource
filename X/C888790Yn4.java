package X;

import androidx.lifecycle.ViewModel;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import com.ss.android.ugc.aweme.search.utils.SearchTool;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Yn4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C888790Yn4 extends ViewModel {
    public final HashMap<String, C888780Yn3> a = new HashMap<>();

    public final C888780Yn3 Zk1(String str) {
        if (this.a.get(str) == null) {
            this.a.put(str, new C888780Yn3());
        }
        C888780Yn3 c888780Yn3 = this.a.get(str);
        Intrinsics.checkNotNull(c888780Yn3);
        return c888780Yn3;
    }

    public final JsonArray Yk1(String scene) {
        JsonObject jsonObjectDeepCopy;
        Set<String> setKeySet;
        Intrinsics.checkNotNullParameter(scene, "scene");
        C888780Yn3 c888780Yn3Zk1 = Zk1(scene);
        CopyOnWriteArrayList<C888810Yn6> copyOnWriteArrayList = c888780Yn3Zk1.LIZ;
        JsonArray jsonArray = new JsonArray();
        try {
            Iterator<C888810Yn6> it = copyOnWriteArrayList.iterator();
            while (it.hasNext()) {
                C888810Yn6 next = it.next();
                JsonObject jsonObject = c888780Yn3Zk1.LIZIZ.get(next.LIZ);
                if (jsonObject != null) {
                    jsonObjectDeepCopy = jsonObject.deepCopy();
                } else {
                    jsonObjectDeepCopy = null;
                }
                JsonObject jsonObject2 = new JsonObject();
                if (jsonObjectDeepCopy != null && (setKeySet = jsonObjectDeepCopy.keySet()) != null) {
                    for (String str : setKeySet) {
                        jsonObject2.add(str, jsonObjectDeepCopy.get(str));
                    }
                }
                Set<String> setKeySet2 = next.LIZJ.keySet();
                if (setKeySet2 != null) {
                    for (String str2 : setKeySet2) {
                        jsonObject2.add(str2, next.LIZJ.get(str2));
                    }
                }
                jsonArray.add(jsonObject2);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.ui.fee1.mod1.pag.mod.imp4.sea416", "gimp2jlbsce", "java/lang/Exception", ProfileManager.VERSION);
            SearchTool.LIZLLL(e);
            SearchTool.LJIIL("SearchCommonCustomCrash", e);
        }
        return jsonArray;
    }
}
