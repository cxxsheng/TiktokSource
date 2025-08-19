package X;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.activitytab.data.ActivityTopicTabInfo;

/* renamed from: X.1BNU, reason: invalid class name */
/* loaded from: classes42.dex */
public final class C1BNU {

    @SerializedName("tab_info")
    public C1BNV LIZ;

    @SerializedName("activity")
    public ActivityTopicTabInfo LIZIZ;

    @SerializedName("common")
    public JsonElement LIZJ;

    public final ActivityTopicTabInfo LIZ() {
        return this.LIZIZ;
    }

    public final JsonElement LIZIZ() {
        return this.LIZJ;
    }

    public final C1BNV LIZJ() {
        return this.LIZ;
    }

    public C1BNU() {
        this(null, null, null);
    }

    public final void LIZLLL(JsonObject jsonObject) {
        this.LIZJ = jsonObject;
    }

    public C1BNU(C1BNV c1bnv, ActivityTopicTabInfo activityTopicTabInfo, JsonElement jsonElement) {
        this.LIZ = c1bnv;
        this.LIZIZ = activityTopicTabInfo;
        this.LIZJ = jsonElement;
    }
}
