package com.bytedance.android.ec.model.response;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class StandardEventTrack implements Serializable {

    @SerializedName("chain_param")
    public final Map<String, String> chainParams;

    @SerializedName("track_param")
    public final Map<String, String> trackParams;

    public final StandardEventTrack copy(Map<String, String> map, Map<String, String> map2) {
        return new StandardEventTrack(map, map2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof StandardEventTrack)) {
            return false;
        }
        StandardEventTrack standardEventTrack = (StandardEventTrack) obj;
        return Intrinsics.areEqual(this.trackParams, standardEventTrack.trackParams) && Intrinsics.areEqual(this.chainParams, standardEventTrack.chainParams);
    }

    public int hashCode() {
        Map<String, String> map = this.trackParams;
        int iHashCode = (map == null ? 0 : map.hashCode()) * 31;
        Map<String, String> map2 = this.chainParams;
        return iHashCode + (map2 != null ? map2.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("StandardEventTrack(trackParams=");
        sb.append(this.trackParams);
        sb.append(", chainParams=");
        sb.append(this.chainParams);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Map<String, String> getChainParams() {
        return this.chainParams;
    }

    public final Map<String, String> getChainParamsMap() {
        return this.chainParams;
    }

    public final Map<String, String> getTrackParams() {
        return this.trackParams;
    }

    public StandardEventTrack() {
        this(null, null);
    }

    public final String getTrackParamsJSONStr() {
        Object objCreateFailure;
        Object obj = null;
        if (this.trackParams == null) {
            return null;
        }
        try {
            objCreateFailure = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(new JSONObject(this.trackParams));
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.e.mo.res4.sta76", "gtrapjsonstr2", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (!Result.m1872isFailureimpl(objCreateFailure)) {
            obj = objCreateFailure;
        }
        return (String) obj;
    }

    public StandardEventTrack(Map<String, String> map, Map<String, String> map2) {
        this.trackParams = map;
        this.chainParams = map2;
    }
}
