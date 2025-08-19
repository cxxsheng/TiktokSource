package com.bytedance.android.ecom.arch.slice.render.event.monitor;

import android.util.Log;
import com.bytedance.android.ecom.arch.slice.render.SliceRender;
import com.bytedance.android.ecom.arch.slice.render.api.ISliceRenderConfig;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.json.JSONObject;

/* loaded from: classes32.dex */
public final class SlcMonitorEvent {
    public final JSONObject LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final String LJ;
    public final JSONObject LJFF;
    public final String LJI;
    public final String LJII;
    public final Throwable LJIIIIZZ;
    public final String LJIIIZ;
    public final String LJIIJ;

    public SlcMonitorEvent() {
        this(null, null, null, null, null, null, null, null, null, null, null, 2047, null);
    }

    public static final class SlcEventMonitorParams {
        public final JSONObject category;
        public final String eventName;
        public final JSONObject extraLog;
        public final JSONObject metric;

        private Object[] getObjects() {
            return new Object[]{this.eventName, this.category, this.metric, this.extraLog};
        }

        public final SlcEventMonitorParams copy(String str, JSONObject jSONObject, JSONObject jSONObject2, JSONObject jSONObject3) {
            return new SlcEventMonitorParams(str, jSONObject, jSONObject2, jSONObject3);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof SlcEventMonitorParams) {
                return CheckNpe.checkEqual(((SlcEventMonitorParams) obj).getObjects(), getObjects());
            }
            return false;
        }

        public int hashCode() {
            return Objects.hash(getObjects());
        }

        public String toString() {
            return CheckNpe.toStringFormat("SlcMonitorEvent$SlcEventMonitorParams:%s,%s,%s,%s", getObjects());
        }

        public final JSONObject getCategory() {
            return this.category;
        }

        public final String getEventName() {
            return this.eventName;
        }

        public final JSONObject getExtraLog() {
            return this.extraLog;
        }

        public final JSONObject getMetric() {
            return this.metric;
        }

        public SlcEventMonitorParams() {
            this("slice_sdk_exception_monitor", null, null, null);
        }

        public SlcEventMonitorParams(String str, JSONObject jSONObject, JSONObject jSONObject2, JSONObject jSONObject3) {
            this.eventName = str;
            this.category = jSONObject;
            this.metric = jSONObject2;
            this.extraLog = jSONObject3;
        }
    }

    public final void report() {
        JSONObject jSONObject = this.LIZ;
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        jSONObject.put("exception_type", this.LIZIZ);
        jSONObject.put("error_code", this.LIZJ);
        jSONObject.put("gecko_version", this.LIZLLL);
        jSONObject.put("gecko_error_code", this.LJ);
        String str = this.LJI;
        if (str != null) {
            jSONObject.put("expression", str);
        }
        JSONObject jSONObject2 = this.LJFF;
        if (jSONObject2 == null) {
            jSONObject2 = new JSONObject();
        }
        jSONObject2.put("error_desc", this.LJII);
        Throwable th = this.LJIIIIZZ;
        if (th != null) {
            jSONObject2.put("stack_trace", Log.getStackTraceString(th));
        }
        String str2 = this.LJIIIZ;
        if (str2 != null) {
            jSONObject2.put("raw_action", str2);
        }
        String str3 = this.LJIIJ;
        if (str3 != null) {
            jSONObject2.put("data_context", str3);
        }
        SlcEventMonitorParams slcEventMonitorParams = new SlcEventMonitorParams("slice_sdk_exception_monitor", jSONObject, null, jSONObject2);
        ISliceRenderConfig config = SliceRender.INSTANCE.getConfig();
        if (config != null) {
            config.reportMonitorEvent(slcEventMonitorParams.getEventName(), slcEventMonitorParams.getCategory(), slcEventMonitorParams.getMetric(), slcEventMonitorParams.getExtraLog());
        }
    }

    public SlcMonitorEvent(JSONObject jSONObject, String str, String str2, String str3, String str4, JSONObject jSONObject2, String str5, String str6, Throwable th, String str7, String str8, int i, DefaultConstructorMarker defaultConstructorMarker) {
        jSONObject = (i & 1) != 0 ? null : jSONObject;
        str = (i & 2) != 0 ? "" : str;
        str2 = (i & 4) != 0 ? "" : str2;
        str3 = (i & 8) != 0 ? null : str3;
        str4 = (i & 16) != 0 ? null : str4;
        jSONObject2 = (i & 32) != 0 ? null : jSONObject2;
        str5 = (i & 64) != 0 ? null : str5;
        str6 = (i & 128) != 0 ? null : str6;
        th = (i & 256) != 0 ? null : th;
        str7 = (i & 512) != 0 ? null : str7;
        str8 = (i & 1024) != 0 ? null : str8;
        this.LIZ = jSONObject;
        this.LIZIZ = str;
        this.LIZJ = str2;
        this.LIZLLL = str3;
        this.LJ = str4;
        this.LJFF = jSONObject2;
        this.LJI = str5;
        this.LJII = str6;
        this.LJIIIIZZ = th;
        this.LJIIIZ = str7;
        this.LJIIJ = str8;
    }
}
