package X;

import com.bytedance.android.livesdk.gift.model.IGiftTopic;
import com.bytedance.revenue.platform.api.core.List_jvmAndroidSharedKt;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.Constants;
import java.util.List;

/* renamed from: X.0szZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1652380szZ {

    @SerializedName("page_type")
    public long LIZIZ;

    @SerializedName(Constants.EXTRA_KEY_TOPICS)
    public List<? extends IGiftTopic> LIZ = List_jvmAndroidSharedKt.kmpListOf(new IGiftTopic[0]);

    @SerializedName("selected_topic_id")
    public long LIZJ = -1;

    @SerializedName("show_from")
    public String LIZLLL = "";

    public final String LIZ() {
        return this.LIZLLL;
    }

    public final void LIZIZ(long j) {
        this.LIZIZ = j;
    }

    public final void LIZJ(long j) {
        this.LIZJ = j;
    }

    public final void LIZLLL(String str) {
        this.LIZLLL = str;
    }

    public final void LJ(List<? extends IGiftTopic> list) {
        this.LIZ = list;
    }
}
