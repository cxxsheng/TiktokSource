package X;

import android.text.TextUtils;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.livesdkapi.depend.model.live.audio.IVoiceLiveTheme;
import com.google.gson.annotations.SerializedName;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/* renamed from: X.0Pz7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C666940Pz7 {

    @SerializedName("image_uri")
    public String LIZ;

    @SerializedName("static_bg")
    public String LIZIZ;

    @SerializedName("single_static_bg")
    public String LIZJ;

    @SerializedName("animated_bg")
    public String LIZLLL;

    @SerializedName("talk_effect")
    public String LJ;

    public static C666940Pz7 LIZIZ() {
        C666940Pz7 c666940Pz7 = new C666940Pz7();
        c666940Pz7.LIZ = "webcast/audio_bg_3.png";
        c666940Pz7.LIZIZ = "https://lf1-webcastcdn-tos.douyinstatic.com/obj/live-android/audio_bg_3.png";
        c666940Pz7.LIZJ = "https://lf1-webcastcdn-tos.douyinstatic.com/obj/live-android/audio_bg_3_static.png";
        c666940Pz7.LIZLLL = "https://lf1-webcastcdn-tos.douyinstatic.com/obj/live-android/audio_bg_3_animated_1.webp";
        c666940Pz7.LJ = "https://lf1-webcastcdn-tos.douyinstatic.com/obj/live-android/audio_bg_3_normal_avatar_1.webp";
        return c666940Pz7;
    }

    public static IVoiceLiveTheme LIZLLL() {
        IVoiceLiveTheme iVoiceLiveTheme = (IVoiceLiveTheme) C21248617yr.LIZLLL(IVoiceLiveTheme.class);
        iVoiceLiveTheme.setBgType(0);
        iVoiceLiveTheme.setImageUri("webcast/video_bg.png");
        iVoiceLiveTheme.setStaticBackground(LIZ("webcast/video_bg.png", Collections.singletonList(C1812906we.LIZ("obj/live-android/ttlive_video_talk_room_bg_douyin.webp"))));
        iVoiceLiveTheme.setSingleStaticBackground(LIZ("webcast/video_bg.png", Collections.singletonList(C1812906we.LIZ("obj/live-android/ttlive_video_talk_room_bg_douyin.webp"))));
        iVoiceLiveTheme.setFormatType(1);
        return iVoiceLiveTheme;
    }

    public final IVoiceLiveTheme LIZJ() {
        if (!TextUtils.isEmpty(this.LIZ) && !TextUtils.isEmpty(this.LIZIZ)) {
            IVoiceLiveTheme iVoiceLiveTheme = (IVoiceLiveTheme) C21248617yr.LIZLLL(IVoiceLiveTheme.class);
            iVoiceLiveTheme.setImageType(0);
            iVoiceLiveTheme.setImageUri(this.LIZ);
            iVoiceLiveTheme.setStaticBackground(LIZ("webcast/audio_bg_3.png", Arrays.asList(this.LIZIZ)));
            iVoiceLiveTheme.setSingleStaticBackground(LIZ("webcast/audio_bg_3_static.png", Arrays.asList(this.LIZJ)));
            iVoiceLiveTheme.setAnimatedBackground(LIZ("webcast/audio_bg_3_animated_1.webp", Arrays.asList(this.LIZLLL)));
            iVoiceLiveTheme.setEffectAvatarTalk(LIZ("webcast/audio_bg_3_normal_avatar_1.webp", Arrays.asList(this.LJ)));
            iVoiceLiveTheme.setFormatType(2);
            return iVoiceLiveTheme;
        }
        return LIZIZ().LIZJ();
    }

    public static IImageModel LIZ(String str, List<String> list) {
        IImageModel iImageModel = (IImageModel) C21248617yr.LIZLLL(IImageModel.class);
        iImageModel.setUri(str);
        iImageModel.setUrls(list);
        return iImageModel;
    }
}
