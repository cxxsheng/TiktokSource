package cn.ever.cloud.network.entity;

import com.google.gson.annotations.SerializedName;
import java.util.List;

/* loaded from: classes6.dex */
public final class NPostSyncCommandResponseData {

    @SerializedName("results")
    public final List<NCommandResult> results;

    public final List<NCommandResult> getResults() {
        return this.results;
    }

    public NPostSyncCommandResponseData(List<NCommandResult> list) {
        this.results = list;
    }
}
