package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.flowfeed.utils.e;
import com.ss.android.ugc.aweme.flowfeed.utils.f;
import java.util.Deque;
import java.util.Iterator;
import java.util.LinkedList;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0Z2L, reason: invalid class name */
/* loaded from: classes15.dex */
public final class C0Z2L implements f {
    public static boolean LIZIZ;
    public static final C0Z2L LIZ = new C0Z2L();
    public static final Deque<e> LIZJ = new LinkedList();

    public static void LIZJ() throws JSONException {
        if (!Intrinsics.areEqual("live", "live")) {
            return;
        }
        JSONObject jSONObject = new JSONObject();
        jSONObject.put(Scene.SCENE_SERVICE, "live");
        jSONObject.put("type", "onPresenterFailed");
        TrackerAttributionWrapper.appLogNewUtilsOnEventV3("cachalot_debugger", jSONObject, "com.ss.android.ugc.aweme.discover.ui.feedcontainer.SearchCachalotDebug", "com.ss.android.ugc.aweme.discover.ui.feedcontainer.SearchCachalotDebug", "onPresenterFailed", "(Ljava/lang/String;)V", "0");
    }

    public static void LIZLLL() throws JSONException {
        if (!Intrinsics.areEqual("live", "live")) {
            return;
        }
        JSONObject jSONObject = new JSONObject();
        jSONObject.put(Scene.SCENE_SERVICE, "live");
        jSONObject.put("type", "onReceivedSearchResponse");
        TrackerAttributionWrapper.appLogNewUtilsOnEventV3("cachalot_debugger", jSONObject, "com.ss.android.ugc.aweme.discover.ui.feedcontainer.SearchCachalotDebug", "com.ss.android.ugc.aweme.discover.ui.feedcontainer.SearchCachalotDebug", "onReceivedSearchResponse", "(Ljava/lang/String;)V", "0");
    }

    public static void LJ() throws JSONException {
        if (!Intrinsics.areEqual("live", "live")) {
            return;
        }
        JSONObject jSONObject = new JSONObject();
        jSONObject.put(Scene.SCENE_SERVICE, "live");
        jSONObject.put("type", "onSendSearchLoadMoreRequest");
        TrackerAttributionWrapper.appLogNewUtilsOnEventV3("cachalot_debugger", jSONObject, "com.ss.android.ugc.aweme.discover.ui.feedcontainer.SearchCachalotDebug", "com.ss.android.ugc.aweme.discover.ui.feedcontainer.SearchCachalotDebug", "onSendSearchLoadMoreRequest", "(Ljava/lang/String;)V", "0");
    }

    public static void LJFF() throws JSONException {
        if (!Intrinsics.areEqual("live", "live")) {
            return;
        }
        JSONObject jSONObject = new JSONObject();
        jSONObject.put(Scene.SCENE_SERVICE, "live");
        jSONObject.put("type", "onSendSearchRequest");
        TrackerAttributionWrapper.appLogNewUtilsOnEventV3("cachalot_debugger", jSONObject, "com.ss.android.ugc.aweme.discover.ui.feedcontainer.SearchCachalotDebug", "com.ss.android.ugc.aweme.discover.ui.feedcontainer.SearchCachalotDebug", "onSendSearchRequest", "(Ljava/lang/String;)V", "0");
    }

    @Override // com.ss.android.ugc.aweme.flowfeed.utils.f
    public final void LIZ(e call) {
        Intrinsics.checkNotNullParameter(call, "call");
        if (LIZIZ) {
            ((LinkedList) LIZJ).offerLast(call);
        }
    }

    public static void LJI(String scene) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        if (!Intrinsics.areEqual(scene, "live")) {
            return;
        }
        JSONObject jSONObject = new JSONObject();
        jSONObject.put(Scene.SCENE_SERVICE, scene);
        jSONObject.put("type", "onSetData");
        TrackerAttributionWrapper.appLogNewUtilsOnEventV3("cachalot_debugger", jSONObject, "com.ss.android.ugc.aweme.discover.ui.feedcontainer.SearchCachalotDebug", "com.ss.android.ugc.aweme.discover.ui.feedcontainer.SearchCachalotDebug", "onSetData", "(Ljava/lang/String;)V", "0");
    }

    public static void LJII(String scene) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        if (!Intrinsics.areEqual(scene, "live")) {
            return;
        }
        JSONObject jSONObject = new JSONObject();
        jSONObject.put(Scene.SCENE_SERVICE, scene);
        jSONObject.put("type", "onSetLoadMoreData");
        TrackerAttributionWrapper.appLogNewUtilsOnEventV3("cachalot_debugger", jSONObject, "com.ss.android.ugc.aweme.discover.ui.feedcontainer.SearchCachalotDebug", "com.ss.android.ugc.aweme.discover.ui.feedcontainer.SearchCachalotDebug", "onSetLoadMoreData", "(Ljava/lang/String;)V", "0");
    }

    public static void LJIIIIZZ(String scene) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        if (!Intrinsics.areEqual(scene, "live")) {
            return;
        }
        JSONObject jSONObject = new JSONObject();
        jSONObject.put(Scene.SCENE_SERVICE, scene);
        jSONObject.put("type", "onShowEmpty");
        TrackerAttributionWrapper.appLogNewUtilsOnEventV3("cachalot_debugger", jSONObject, "com.ss.android.ugc.aweme.discover.ui.feedcontainer.SearchCachalotDebug", "com.ss.android.ugc.aweme.discover.ui.feedcontainer.SearchCachalotDebug", "onShowEmpty", "(Ljava/lang/String;)V", "0");
    }

    @Override // com.ss.android.ugc.aweme.flowfeed.utils.f
    public final void LIZIZ(e call) {
        Intrinsics.checkNotNullParameter(call, "call");
        if (LIZIZ) {
            Deque<e> deque = LIZJ;
            if (!deque.isEmpty()) {
                LinkedList linkedList = (LinkedList) deque;
                if (((e) linkedList.getLast()).LIZIZ == -1) {
                    ((e) linkedList.getLast()).LIZJ = call;
                    return;
                }
            }
            LIZ(call);
        }
    }

    public static void LJIIIZ(String scene) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        if (!Intrinsics.areEqual(scene, "live")) {
            return;
        }
        try {
            try {
                Iterator<e> it = LIZJ.iterator();
                Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
                while (it.hasNext()) {
                    e next = it.next();
                    StringBuilder sb = new StringBuilder();
                    while (true) {
                        sb.append(next.LIZ);
                        sb.append("->");
                        if (next.LIZIZ == -1) {
                            next = next.LIZJ;
                            if (next == null) {
                                break;
                            }
                        } else if (next.LIZIZ != -1) {
                            JSONObject jSONObject = new JSONObject();
                            jSONObject.put(Scene.SCENE_SERVICE, scene);
                            jSONObject.put("type", "firstPositionHasCallPlay");
                            jSONObject.put("position", next.LIZIZ);
                            jSONObject.put("trace", sb.toString());
                            TrackerAttributionWrapper.appLogNewUtilsOnEventV3("cachalot_debugger", jSONObject, "com.ss.android.ugc.aweme.discover.ui.feedcontainer.SearchCachalotDebug", "com.ss.android.ugc.aweme.discover.ui.feedcontainer.SearchCachalotDebug", "stopRecordPlayEvent", "(Ljava/lang/String;)V", "0");
                        }
                    }
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.ui.fee1.sea271", "storecple", "java/lang/Exception", ProfileManager.VERSION);
            }
        } finally {
            ((LinkedList) LIZJ).clear();
            LIZIZ = false;
        }
    }

    public final void onSendSearchEvent(String scene, String str) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        if (!Intrinsics.areEqual(scene, "live")) {
            return;
        }
        JSONObject jSONObject = new JSONObject();
        jSONObject.put(Scene.SCENE_SERVICE, scene);
        jSONObject.put("type", "onSendSearchEvent");
        jSONObject.put("searchId", str);
        TrackerAttributionWrapper.appLogNewUtilsOnEventV3("cachalot_debugger", jSONObject, "com.ss.android.ugc.aweme.discover.ui.feedcontainer.SearchCachalotDebug", "com.ss.android.ugc.aweme.discover.ui.feedcontainer.SearchCachalotDebug", "onSendSearchEvent", "(Ljava/lang/String;Ljava/lang/String;)V", "0");
    }
}
