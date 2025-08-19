package X;

import com.bytedance.android.livesdk.gift.model.IGift;
import com.bytedance.android.livesdk.gift.model.IGiftBaseData;
import com.bytedance.android.livesdk.gift.model.IGiftPage;
import com.bytedance.android.livesdk.gift.model.IGiftSortStrategy;
import com.bytedance.android.livesdk.gift.model.IImageTemplate;
import com.bytedance.android.livesdk.gift.platform.core.model.IGiftsInfo;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import java.util.Map;

/* renamed from: X.0slM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1643570slM {

    @SerializedName("gifts")
    public List<IGift> LIZ;

    @SerializedName("gifts_info")
    public IGiftsInfo LIZIZ;

    @SerializedName("pages")
    public List<IGiftPage> LIZJ;

    @SerializedName("default_tab_id")
    public Long LIZLLL;

    @SerializedName("gift_base_data")
    public IGiftBaseData LJ;

    @SerializedName("gift_sort_strategy")
    public List<IGiftSortStrategy> LJFF;

    @SerializedName("image_template")
    public IImageTemplate LJI;

    @SerializedName("event_track")
    public Map<String, String> LJII;
}
