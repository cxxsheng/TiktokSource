package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aweme.plugin.v2.ext.ServiceManagerExt;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.log.ActionType;
import com.ss.android.ugc.aweme.log.ToolsLogService;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0RLH, reason: invalid class name */
/* loaded from: classes9.dex */
public final class C0RLH {
    public static final /* synthetic */ int LJIIIZ = 0;

    @SerializedName("action_name")
    public final String LIZ;

    @SerializedName("action_type")
    public final ActionType LIZIZ;

    @SerializedName("creation_id")
    public final String LIZJ;

    @SerializedName("trace_id")
    public final String LIZLLL;

    @SerializedName("parent_trace_id")
    public List<String> LJ;

    @SerializedName("thread_name")
    public final String LJFF;

    @SerializedName("jvm_time_stamp")
    public final long LJI;

    @SerializedName("error_msg")
    public final String LJII;

    @SerializedName("extra_msg")
    public final Map<String, Object> LJIIIIZZ;

    static {
        new C0RLG();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0RLH)) {
            return false;
        }
        C0RLH c0rlh = (C0RLH) obj;
        return Intrinsics.areEqual(this.LIZ, c0rlh.LIZ) && this.LIZIZ == c0rlh.LIZIZ && Intrinsics.areEqual(this.LIZJ, c0rlh.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c0rlh.LIZLLL) && Intrinsics.areEqual(this.LJ, c0rlh.LJ) && Intrinsics.areEqual(this.LJFF, c0rlh.LJFF) && this.LJI == c0rlh.LJI && Intrinsics.areEqual(this.LJII, c0rlh.LJII);
    }

    public final int hashCode() {
        int iHashCode = ((((((((((this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode()) * 31) + this.LIZJ.hashCode()) * 31) + this.LIZLLL.hashCode()) * 31) + this.LJ.hashCode()) * 31) + this.LJFF.hashCode()) * 31;
        long j = this.LJI;
        return ((iHashCode + ((int) (j ^ (j >>> 32)))) * 31) + this.LJII.hashCode();
    }

    public final String LIZIZ() {
        return this.LIZ;
    }

    public final String LIZJ() {
        return this.LIZJ;
    }

    public final List<String> LIZLLL() {
        return this.LJ;
    }

    public final String LJ() {
        return this.LIZLLL;
    }

    public final String toString() {
        try {
            String string = LJFF().toString();
            Intrinsics.checkNotNull(string);
            return string;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.log.tra69", "tstr", "java/lang/Throwable", ProfileManager.VERSION);
            ToolsLogService toolsLogService = (ToolsLogService) ServiceManagerExt.getOrNull(ToolsLogService.class);
            if (toolsLogService != null) {
                toolsLogService.LJIIIZ(C530450KkS.LIZIZ, th);
                return "";
            }
            return "";
        }
    }

    public final JsonObject LJFF() {
        JsonObject jsonObject = new JsonObject();
        jsonObject.addProperty("action_name", this.LIZ);
        jsonObject.addProperty("action_type", this.LIZIZ.getType());
        jsonObject.addProperty("creation_id", this.LIZJ);
        jsonObject.addProperty("trace_id", this.LIZLLL);
        List<String> list = this.LJ;
        Intrinsics.checkNotNullParameter(list, "<this>");
        JsonArray jsonArray = new JsonArray();
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            jsonArray.add((String) it.next());
        }
        jsonObject.add("parent_trace_id", jsonArray);
        jsonObject.addProperty("thread_name", this.LJFF);
        jsonObject.addProperty("jvm_time_stamp", Long.valueOf(this.LJI));
        if (this.LJII.length() > 0) {
            jsonObject.addProperty("error_msg", this.LJII);
        }
        for (Map.Entry<String, Object> entry : this.LJIIIIZZ.entrySet()) {
            String key = entry.getKey();
            Object value = entry.getValue();
            if (value instanceof Number) {
                jsonObject.addProperty(key, (Number) value);
            } else if (value instanceof Boolean) {
                jsonObject.addProperty(key, (Boolean) value);
            } else {
                jsonObject.addProperty(key, value.toString());
            }
        }
        return jsonObject;
    }

    public final void LIZ(Map<String, ? extends Object> msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        this.LJIIIIZZ.putAll(msg);
    }

    public C0RLH(String actionName, ActionType actionType, String creationID, String traceId, List<String> parentTraceId, String threadName, long j, String errorMsg) {
        Intrinsics.checkNotNullParameter(actionName, "actionName");
        Intrinsics.checkNotNullParameter(actionType, "actionType");
        Intrinsics.checkNotNullParameter(creationID, "creationID");
        Intrinsics.checkNotNullParameter(traceId, "traceId");
        Intrinsics.checkNotNullParameter(parentTraceId, "parentTraceId");
        Intrinsics.checkNotNullParameter(threadName, "threadName");
        Intrinsics.checkNotNullParameter(errorMsg, "errorMsg");
        this.LIZ = actionName;
        this.LIZIZ = actionType;
        this.LIZJ = creationID;
        this.LIZLLL = traceId;
        this.LJ = parentTraceId;
        this.LJFF = threadName;
        this.LJI = j;
        this.LJII = errorMsg;
        this.LJIIIIZZ = new LinkedHashMap();
    }
}
