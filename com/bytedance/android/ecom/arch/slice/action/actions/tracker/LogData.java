package com.bytedance.android.ecom.arch.slice.action.actions.tracker;

import X.C0CS7;
import com.bytedance.android.ecom.arch.slice.action.utils.ExtensionsKt;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Map;
import java.util.Objects;

/* loaded from: classes53.dex */
public final class LogData {
    public static final C0CS7 LJIIIIZZ = new Object() { // from class: X.0CS7
    };

    @SerializedName("event_name")
    public final String LIZ;

    @SerializedName("btm_id")
    public final String LIZIZ;

    @SerializedName("ad_label")
    public final String LIZJ;

    @SerializedName("id")
    public final String LIZLLL;

    @SerializedName("allow_duplicate")
    public final boolean LJ;

    @SerializedName("params")
    public final Map<String, String> LJFF;

    @SerializedName("bst_report_type")
    public final Integer LJI;

    @SerializedName("standard")
    public final Integer LJII;

    public final Object[] LIZIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ, this.LIZLLL, Boolean.valueOf(this.LJ), this.LJFF, this.LJI, this.LJII};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof LogData) {
            return CheckNpe.checkEqual(((LogData) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("LogData:%s,%s,%s,%s,%s,%s,%s,%s", LIZIZ());
    }

    public final Integer LIZJ() {
        return this.LJII;
    }

    public final String getAdLabel() {
        return this.LIZJ;
    }

    public final boolean getAllowDuplicate() {
        return this.LJ;
    }

    public final Integer getBstReportType() {
        return this.LJI;
    }

    public final String getBtmId() {
        return this.LIZIZ;
    }

    public final String getEventName() {
        return this.LIZ;
    }

    public final String getId() {
        return this.LIZLLL;
    }

    public final Map<String, String> getParams() {
        return this.LJFF;
    }

    public final String getEventNameNotNull() {
        String str = this.LIZ;
        if (str == null) {
            return "";
        }
        return str;
    }

    public LogData() {
        this(null, null, null, null, true, null, null, null);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public LogData(Map<String, ? extends Object> map) {
        Integer numValueOf;
        String string = ExtensionsKt.getString(map, "event_name", null);
        String string2 = ExtensionsKt.getString(map, "btm_id", null);
        String string3 = ExtensionsKt.getString(map, "ad_label", null);
        String string4 = ExtensionsKt.getString(map, "id", null);
        boolean z = ExtensionsKt.getBoolean(map, "allow_duplicate", true);
        Map<String, String> stringMap = ExtensionsKt.getStringMap(map, "params");
        Object obj = map.get("bst_report_type");
        if (obj != null) {
            numValueOf = Integer.valueOf(ExtensionsKt.asInt(obj, 0));
        } else {
            numValueOf = null;
        }
        Object obj2 = map.get("standard");
        this(string, string2, string3, string4, z, stringMap, numValueOf, obj2 != null ? Integer.valueOf(ExtensionsKt.asInt(obj2, 0)) : null);
    }

    public static LogData LIZ(LogData logData, String str, String str2) {
        String str3 = logData.LIZIZ;
        String str4 = logData.LIZJ;
        boolean z = logData.LJ;
        Map<String, String> map = logData.LJFF;
        Integer num = logData.LJI;
        Integer num2 = logData.LJII;
        logData.getClass();
        return new LogData(str, str3, str4, str2, z, map, num, num2);
    }

    public LogData(String str, String str2, String str3, String str4, boolean z, Map<String, String> map, Integer num, Integer num2) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
        this.LIZLLL = str4;
        this.LJ = z;
        this.LJFF = map;
        this.LJI = num;
        this.LJII = num2;
    }
}
