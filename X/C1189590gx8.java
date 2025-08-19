package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.search.abtest.experiment.GroupBuySearchInboxWordCacheExp;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import kotlin.Lazy;

/* renamed from: X.0gx8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1189590gx8 {

    @SerializedName("request_word_interval_time")
    public final int LIZ;

    @SerializedName("post_delay_opt")
    public final boolean LIZIZ;

    public final boolean LIZ() {
        return this.LIZIZ;
    }

    public final int LIZIZ() {
        return this.LIZ;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C1189590gx8() {
        this(LivePhotoEditExperiments.DEFAULT, false);
        Lazy lazy = GroupBuySearchInboxWordCacheExp.LIZ;
    }

    public C1189590gx8(int i, boolean z) {
        this.LIZ = i;
        this.LIZIZ = z;
    }
}
