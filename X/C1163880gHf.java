package X;

import androidx.core.app.ActivityCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.xbridge.event.Event;
import com.bytedance.ies.xbridge.event.EventCenter;
import com.bytedance.ies.xbridge.model.collections.defaultimpl.DefaultXReadableMapImpl;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.discover.model.suggest.SuggestViewModel;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0gHf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1163880gHf {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(FragmentActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        ((SuggestViewModel) ViewModelProviders.of(activity).get(SuggestViewModel.class)).cl1().clear();
        ActivityCompat.finishAfterTransition(activity);
    }

    public static void LIZIZ(String str, String str2, String str3, String str4) {
        Event event;
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("keyword", str);
            jSONObject.put("word_id", str3);
            jSONObject.put("keyword_source", str2);
            jSONObject.put("impr_id", str4);
            event = new Event("hotelMiddlePageSearchKeywordChange", System.currentTimeMillis(), new DefaultXReadableMapImpl(jSONObject));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ut.get60", "ghot4midpagseakey2chae", "java/lang/Exception", ProfileManager.VERSION);
            event = null;
        }
        EventCenter.enqueueEvent(event);
    }
}
