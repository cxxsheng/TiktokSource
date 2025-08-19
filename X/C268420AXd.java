package X;

import com.bytedance.android.livesdk.interactivity.api.roomintro.api.IntroGuideButton;
import com.bytedance.android.livesdk.interactivity.api.roomintro.api.LabelGroup;
import com.bytedance.android.livesdk.interactivity.api.roomintro.api.PoiInfo;
import com.bytedance.android.livesdkapi.depend.model.live.AnchorLocationPoiInfo;
import com.bytedance.android.livesdkapi.depend.model.live.RoomIntroLabel;
import com.bytedance.android.livesdkapi.service.com.bytedance.android.livesdkapi.message.AppointmentInfo;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import java.util.Map;

/* renamed from: X.0AXd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C268420AXd {

    @SerializedName("status")
    public Integer LIZ;

    @SerializedName("desc")
    public String LIZIZ;

    @SerializedName("intro_switch")
    public boolean LIZJ;

    @SerializedName("is_template")
    public Boolean LIZLLL;

    @SerializedName("introduction")
    public String LJ;

    @SerializedName("labels")
    public List<Object> LJFF;

    @SerializedName("default_labels")
    public Map<String, String> LJI;

    @SerializedName("intro_video_switch")
    public Integer LJII;

    @SerializedName("intro_video_limit_reason")
    public String LJIIIIZZ;

    @SerializedName("intro_video_item_id")
    public Long LJIIIZ;

    @SerializedName("intro_video_title")
    public String LJIIJ;

    @SerializedName("intro_video_cover_url")
    public String LJIIJJI;

    @SerializedName("intro_video_digg_count")
    public Long LJIIL;

    @SerializedName("optional_labels")
    public List<RoomIntroLabel> LJIILIIL;

    @SerializedName("intro_labels")
    public List<RoomIntroLabel> LJIILJJIL;

    @SerializedName("need_pop_up_to_save")
    public Boolean LJIILL;

    @SerializedName("label_groups")
    public List<LabelGroup> LJIILLIIL;

    @SerializedName("intro_guide_buttons")
    public List<IntroGuideButton> LJIIZILJ;

    @SerializedName("poi_info")
    public PoiInfo LJIJ;

    @SerializedName("appointment_info")
    public AppointmentInfo LJIJI;

    @SerializedName("anchor_location_poi_info")
    public AnchorLocationPoiInfo LJIJJ;

    public final AnchorLocationPoiInfo LIZ() {
        return this.LJIJJ;
    }

    public final AppointmentInfo LIZIZ() {
        return this.LJIJI;
    }

    public final String LIZJ() {
        return this.LIZIZ;
    }

    public final List<IntroGuideButton> LIZLLL() {
        return this.LJIIZILJ;
    }

    public final String LJ() {
        return this.LJ;
    }

    public final List<LabelGroup> LJFF() {
        return this.LJIILLIIL;
    }

    public final PoiInfo LJI() {
        return this.LJIJ;
    }

    public final List<RoomIntroLabel> LJII() {
        return this.LJIILIIL;
    }

    public final List<RoomIntroLabel> LJIIIIZZ() {
        return this.LJIILJJIL;
    }

    public final Integer LJIIIZ() {
        return this.LIZ;
    }

    public final boolean LJIIJ() {
        return this.LIZJ;
    }

    public final Boolean LJIIJJI() {
        return this.LIZLLL;
    }

    public C268420AXd(Integer num, String str, boolean z, Boolean bool, String str2, List<Object> list, Map<String, String> map, Integer num2, String str3, Long l, String str4, String str5, Long l2, List<RoomIntroLabel> list2, List<RoomIntroLabel> list3, Boolean bool2, List<LabelGroup> list4, List<IntroGuideButton> list5, PoiInfo poiInfo, AppointmentInfo appointmentInfo, AnchorLocationPoiInfo anchorLocationPoiInfo) {
        this.LIZ = num;
        this.LIZIZ = str;
        this.LIZJ = z;
        this.LIZLLL = bool;
        this.LJ = str2;
        this.LJFF = list;
        this.LJI = map;
        this.LJII = num2;
        this.LJIIIIZZ = str3;
        this.LJIIIZ = l;
        this.LJIIJ = str4;
        this.LJIIJJI = str5;
        this.LJIIL = l2;
        this.LJIILIIL = list2;
        this.LJIILJJIL = list3;
        this.LJIILL = bool2;
        this.LJIILLIIL = list4;
        this.LJIIZILJ = list5;
        this.LJIJ = poiInfo;
        this.LJIJI = appointmentInfo;
        this.LJIJJ = anchorLocationPoiInfo;
    }
}
