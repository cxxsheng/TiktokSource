package X;

import android.app.Activity;
import android.content.Context;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.material.IFamiliarVideoCutService;
import com.ss.android.ugc.aweme.material.service.FamiliarVideoCutServiceImpl;
import com.ss.android.ugc.aweme.material.videocut.TemplateInfo;
import com.ss.android.ugc.aweme.material.videocut.VideoCutDetailBottomPresenter;
import java.util.Iterator;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONObject;

/* renamed from: X.0kU3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1325320kU3 {
    public static final JSONObject LIZJ(VideoCutDetailBottomPresenter videoCutDetailBottomPresenter) {
        int itemType;
        Object authorId;
        JSONObject jSONObject = new JSONObject();
        IFamiliarVideoCutService iFamiliarVideoCutServiceLJIJJ = FamiliarVideoCutServiceImpl.LJIJJ();
        Context contextP = videoCutDetailBottomPresenter.getFeedContext().getContextP();
        if (contextP == null) {
            return new JSONObject();
        }
        jSONObject.put("is_install", iFamiliarVideoCutServiceLJIJJ.LJIILJJIL(contextP) ? 1 : 0);
        TemplateInfo templateInfo = videoCutDetailBottomPresenter.getFeedParam().getTemplateInfo();
        if (templateInfo != null) {
            itemType = templateInfo.getItemType();
        } else {
            itemType = 0;
        }
        jSONObject.put("video_type_id", itemType);
        jSONObject.put("template_id", videoCutDetailBottomPresenter.getFeedParam().getTemplateId());
        TemplateInfo templateInfo2 = videoCutDetailBottomPresenter.getFeedParam().getTemplateInfo();
        if (templateInfo2 != null) {
            authorId = templateInfo2.getAuthorId();
        } else {
            authorId = null;
        }
        jSONObject.put("author_id", authorId);
        jSONObject.put("item_id", videoCutDetailBottomPresenter.getFeedParam().getItemId());
        jSONObject.put("enter_from", videoCutDetailBottomPresenter.getFeedParam().getPreviousPage());
        return jSONObject;
    }

    public static final Map<String, String> LIZLLL(Activity activity) {
        Object objCreateFailure;
        boolean z;
        String str;
        Intrinsics.checkNotNullParameter(activity, "<this>");
        String stringExtra = activity.getIntent().getStringExtra("enter_from");
        if (stringExtra == null) {
            stringExtra = "other";
        }
        String stringExtra2 = activity.getIntent().getStringExtra("search_params");
        Object obj = "";
        if (stringExtra2 == null) {
            stringExtra2 = "";
        }
        try {
            if (stringExtra2.length() > 0) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                str = stringExtra2;
            } else {
                str = null;
            }
            if (str == null || (objCreateFailure = new JSONObject(str).optString("search_keyword", "")) == null) {
                objCreateFailure = "";
            }
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.mat.vid45.vid260", "gseap", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (!Result.m1872isFailureimpl(objCreateFailure)) {
            obj = objCreateFailure;
        }
        return MapsKt__MapsKt.mapOf(TuplesKt.to("enter_from", stringExtra), TuplesKt.to("search_params", stringExtra2), TuplesKt.to("search_keyword", obj));
    }

    public static final void LIZIZ(Map map, EventMapBuilder eventMapBuilder) {
        Intrinsics.checkNotNullParameter(eventMapBuilder, "<this>");
        if (map != null) {
            for (Map.Entry entry : map.entrySet()) {
                eventMapBuilder.appendParam((String) entry.getKey(), (String) entry.getValue());
            }
        }
    }

    public static final void LIZ(String str, EventMapBuilder eventMapBuilder) {
        Object objCreateFailure;
        Iterator<String> itKeys;
        Intrinsics.checkNotNullParameter(eventMapBuilder, "<this>");
        if (str != null && !StringsKt__StringsKt.isBlank(str)) {
            try {
                objCreateFailure = new JSONObject(str);
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.mat.vid45.vid260", "appendLvLogExtra", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            if (Result.m1872isFailureimpl(objCreateFailure)) {
                objCreateFailure = null;
            }
            JSONObject jSONObject = (JSONObject) objCreateFailure;
            if (jSONObject != null && (itKeys = jSONObject.keys()) != null) {
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    try {
                        if (!eventMapBuilder.containsKey(next)) {
                            eventMapBuilder.appendParam(next, jSONObject.optString(next, ""));
                        }
                        Result.m1866constructorimpl(Unit.INSTANCE);
                    } catch (Throwable th2) {
                        CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.mat.vid45.vid260", "appendLvLogExtra", "java/lang/Throwable", ProfileManager.VERSION);
                        Result.m1866constructorimpl(ResultKt.createFailure(th2));
                    }
                }
            }
        }
    }
}
