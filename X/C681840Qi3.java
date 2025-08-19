package X;

import android.os.Bundle;
import bytekn.foundation.logger.Log;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.album.AlbumItemIconMode;
import com.ss.android.ugc.aweme.album.AlbumSelectState;
import com.ss.android.ugc.aweme.music.model.ShootPlaylistAnchorConfig;
import com.ss.android.ugc.aweme.shortvideo.model.AlbumRecommendModel;
import com.ss.android.ugc.aweme.shortvideo.model.AlbumSearchTagModel;
import com.ss.ugc.aweme.commerce.Anchor;
import com.ss.ugc.aweme.pixelplastic.PixelPlasticModel;
import java.util.ArrayList;
import java.util.UUID;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Qi3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C681840Qi3 {
    public final Bundle LIZ;
    public String LIZIZ;
    public String LIZJ;
    public String LIZLLL;
    public String LJ;
    public String LJFF;
    public boolean LJI;
    public boolean LJII;
    public Anchor LJIIIIZZ;
    public String LJIIIZ;
    public ShootPlaylistAnchorConfig LJIIJ;
    public Boolean LJIIJJI;
    public Boolean LJIIL;
    public String LJIILIIL;
    public String LJIILJJIL;
    public Boolean LJIILL;
    public Boolean LJIILLIIL;
    public String LJIIZILJ;

    public final Bundle LIZLLL() {
        if (this.LIZIZ == null) {
            this.LIZIZ = UUID.randomUUID().toString();
        }
        this.LIZ.putString("creation_id", this.LIZIZ);
        String str = this.LIZJ;
        if (str != null) {
            this.LIZ.putString("shoot_way", str);
        }
        String str2 = this.LIZLLL;
        if (str2 != null) {
            this.LIZ.putString("enter_from", str2);
        }
        String str3 = this.LJ;
        if (str3 != null) {
            this.LIZ.putString("from_group_id", str3);
        }
        String str4 = this.LJIILIIL;
        if (str4 != null) {
            this.LIZ.putString("enter_detail_method", str4);
        }
        String str5 = this.LJIILJJIL;
        if (str5 != null) {
            this.LIZ.putString("shoot_enter_mv_detail_method", str5);
        }
        String str6 = this.LJFF;
        if (str6 != null) {
            this.LIZ.putString("enter_method_album", str6);
        }
        Anchor anchor = this.LJIIIIZZ;
        if (anchor != null) {
            this.LIZ.putParcelable("non_commerce_anchor", anchor);
        }
        this.LIZ.putBoolean("is_sync_page", this.LJI);
        this.LIZ.putBoolean("is_draft", this.LJII);
        String str7 = this.LJIIIZ;
        if (str7 != null) {
            this.LIZ.putString("music_id", str7);
        }
        ShootPlaylistAnchorConfig shootPlaylistAnchorConfig = this.LJIIJ;
        if (shootPlaylistAnchorConfig != null) {
            this.LIZ.putParcelable("extra_shoot_playlist_anchor", shootPlaylistAnchorConfig);
        }
        Boolean bool = this.LJIIJJI;
        if (bool != null) {
            this.LIZ.putBoolean("key_ignore_max_count_limit_for_photo", bool.booleanValue());
        }
        Boolean bool2 = this.LJIIL;
        if (bool2 != null) {
            this.LIZ.putBoolean("key_full_screen_show", bool2.booleanValue());
        }
        Boolean bool3 = this.LJIILL;
        if (bool3 != null) {
            this.LIZ.putBoolean("key_album_support_live_photo", bool3.booleanValue());
        }
        Boolean bool4 = this.LJIILLIIL;
        if (bool4 != null) {
            this.LIZ.putBoolean("key_album_add_live_photo_tab", bool4.booleanValue());
        }
        String str8 = this.LJIIZILJ;
        if (str8 != null) {
            this.LIZ.putString("pass_through_mob_params", str8);
        }
        return this.LIZ;
    }

    public final void LIZ(boolean z) {
        this.LJIILLIIL = Boolean.valueOf(z);
    }

    public final void LJIIIIZZ(boolean z) {
        this.LIZ.putBoolean("enable_bottom_docker", z);
    }

    public final void LJIIIZ(boolean z) {
        this.LIZ.putBoolean("enable_bottom_docker", z);
    }

    public final void LJIIJ(boolean z) {
        this.LIZ.putBoolean("key_enable_start_animation", z);
    }

    public final void LJIIJJI(boolean z) {
        this.LIZ.putBoolean("key_selected_media_path_order", z);
    }

    public final void LJIILIIL(float f) {
        this.LIZ.putFloat("key_mv_hint_text_size_sp", f);
    }

    public final void LJJIIJZLJL(boolean z) {
        this.LJIILL = Boolean.valueOf(z);
    }

    public C681840Qi3(int i) {
        Bundle bundle = new Bundle();
        bundle.putInt("key_choose_scene", i);
        this.LIZ = bundle;
    }

    public final void LIZIZ(String str) {
        if (str != null) {
            this.LIZ.putString("ai_upload_entrance", str);
        }
    }

    public final void LIZJ(String content) {
        Intrinsics.checkNotNullParameter(content, "content");
        this.LIZ.putString("key_aigc_legal_hint_content", content);
    }

    public final void LJ(Integer num) {
        int iIntValue;
        Bundle bundle = this.LIZ;
        if (num != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = 3;
        }
        bundle.putInt("columns_count", iIntValue);
    }

    public final void LJIIL(String str) {
        if (str != null) {
            this.LIZ.putString("key_mv_hint_text", str);
        }
    }

    public final void LJIILLIIL(String str) {
        if (str != null) {
            this.LIZ.putString("key_init_tab_name", str);
        }
    }

    public final void LJIJ(String source) {
        Intrinsics.checkNotNullParameter(source, "source");
        this.LIZ.putString("material_source", source);
    }

    public final void LJIJJLI(String photoSource) {
        Intrinsics.checkNotNullParameter(photoSource, "photoSource");
        this.LIZ.putString("photo_source", photoSource);
    }

    public final void LJIL(PixelPlasticModel pixelPlasticModel) {
        Intrinsics.checkNotNullParameter(pixelPlasticModel, "pixelPlasticModel");
        this.LIZ.putParcelable("key_pixel_plastic_model", pixelPlasticModel);
    }

    public final void LJJIFFI(String str) {
        if (str != null) {
            this.LIZ.putString("key_previous_page", str);
        }
    }

    public final void LJJII(AlbumRecommendModel recommendModel) {
        Intrinsics.checkNotNullParameter(recommendModel, "recommendModel");
        this.LIZ.putParcelable("key_album_recommend_model", recommendModel);
    }

    public final void LJJIIZ(String content) {
        Intrinsics.checkNotNullParameter(content, "content");
        this.LIZ.putString("key_item_top_sub_title_content", content);
    }

    public final void LJIIZILJ(AlbumItemIconMode itemIconMode) {
        Intrinsics.checkNotNullParameter(itemIconMode, "itemIconMode");
        this.LIZ.putInt("key_album_icon_mode", itemIconMode.getValue());
    }

    public final void LJJ(ArrayList arrayList) {
        if (arrayList != null && (!arrayList.isEmpty())) {
            this.LIZ.putParcelableArrayList("key_selected_media_model", arrayList);
        }
    }

    public final void LJJIIJ(AlbumSelectState state) {
        Intrinsics.checkNotNullParameter(state, "state");
        this.LIZ.putInt("key_support_flag", state.getValue());
    }

    public final void LJJIII(AlbumSearchTagModel searchTagModel) {
        Intrinsics.checkNotNullParameter(searchTagModel, "searchTagModel");
        Log log = Log.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("searchTagModel:");
        sb.append(searchTagModel);
        log.d("album_search", StringBuilderCache.release(sb));
        this.LIZ.putParcelable("key_album_search_tag_model", searchTagModel);
    }

    public final void LJFF(int i, int i2) {
        if (i != -1) {
            this.LIZ.putInt("key_media_select_min_count", i);
        }
        if (i2 != -1) {
            this.LIZ.putInt("key_media_select_max_count", i2);
        }
    }

    public final void LJII(long j, long j2) {
        if (j != -1) {
            this.LIZ.putLong("Key_min_duration", j);
        }
        if (j2 != -1) {
            this.LIZ.putLong("Key_max_duration", j2);
        }
    }

    public final void LJIILJJIL(float f, String str) {
        this.LIZ.putFloat("key_av_album_image_ratio", f);
        if (str != null) {
            this.LIZ.putString("key_av_album_image_ratio_toast", str);
        }
    }

    public final void LJIILL(int i, int i2) {
        if (i != -1) {
            this.LIZ.putInt("key_media_img_select_min_count", i);
        }
        if (i2 != -1) {
            this.LIZ.putInt("key_media_img_select_max_count", i2);
        }
    }

    public final void LJIJI(long j, String str) {
        this.LIZ.putLong("key_album_max_image_file_size", j);
        if (str != null) {
            this.LIZ.putString("key_album_max_image_file_size_toast", str);
        }
    }

    public final void LJJI(ArrayList arrayList, boolean z) {
        if (arrayList != null && (!arrayList.isEmpty())) {
            this.LIZ.putStringArrayList("key_selected_media_path", arrayList);
        }
        this.LIZ.putBoolean("key_is_selected_really", z);
    }

    public final void LJJIIZI(int i, int i2) {
        if (i != -1) {
            this.LIZ.putInt("key_media_video_select_min_count", i);
        }
        if (i2 != -1) {
            this.LIZ.putInt("key_media_video_select_max_count", i2);
        }
    }

    public final void LJIJJ(int i, int i2, String str) {
        this.LIZ.putInt("upload_photo_min_width", i);
        this.LIZ.putInt("upload_photo_min_height", i2);
        if (str != null) {
            this.LIZ.putString("key_mv_src_limited_toast", str);
        }
    }

    public final void LJI(String str, int i, double d, double d2) {
        if (str != null) {
            this.LIZ.putString("key_media_select_max_toast", str);
        }
        this.LIZ.putInt("key_media_select_max_toast_gravity", i);
        this.LIZ.putDouble("key_media_select_max_toast_offset_x", d);
        this.LIZ.putDouble("key_media_select_max_toast_offset_y", d2);
    }
}
