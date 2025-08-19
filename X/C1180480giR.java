package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.framework.tab.TabFeedModel;
import com.ss.android.ugc.aweme.search.tabguide.model.GuideIconInfo;
import java.util.List;
import java.util.Map;

/* renamed from: X.0giR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1180480giR {

    @SerializedName("enable_tab_image_info")
    public int LIZ = 1;

    @SerializedName("tab_image_info")
    public Map<String, C1180550giY> LIZIZ;

    @SerializedName("guide_icon_info")
    public GuideIconInfo LIZJ;

    @SerializedName("dynamic_tab_info")
    public List<TabFeedModel> LIZLLL;

    @SerializedName("intent_info")
    public Map<String, String> LJ;

    public final List<TabFeedModel> LIZ() {
        return this.LIZLLL;
    }

    public final int LIZIZ() {
        return this.LIZ;
    }

    public final GuideIconInfo LIZJ() {
        return this.LIZJ;
    }

    public final Map<String, C1180550giY> LIZLLL() {
        return this.LIZIZ;
    }
}
