package X;

import android.app.Activity;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.im.sdk.media.choose.model.MediaChooseParameters;
import java.util.Map;

/* renamed from: X.0LgJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C553360LgJ {
    public static final /* synthetic */ int LIZ = 0;

    static {
        SettingsManager.getInstance().getIntValue("im_upload_gif_max_size", 2);
    }

    public static void LIZIZ(Activity activity) {
        C553460LgT.LIZLLL();
        C553460LgT.LIZJ();
        MediaChooseParameters mediaChooseParameters = new MediaChooseParameters(257);
        mediaChooseParameters.setSupportMultiSelect(true);
        mediaChooseParameters.setSupportEdit(false);
        mediaChooseParameters.setSupportVideo(false);
        mediaChooseParameters.setSupportOnceView(false);
        mediaChooseParameters.setStartClickTime(System.currentTimeMillis());
        mediaChooseParameters.setSupportAlbumAddExchange(false);
        mediaChooseParameters.addExtraParam("enterFrom", "life_service");
        C0M67.LIZ(activity, mediaChooseParameters, 1);
        C1848800y6N.LJIIJ("EmojiUploadHelper#openMediaChoosePageFromLSP");
    }

    public static void LIZ(Activity activity, Map<String, String> map) {
        C553460LgT.LIZLLL();
        C553460LgT.LIZJ();
        MediaChooseParameters mediaChooseParameters = new MediaChooseParameters(257);
        mediaChooseParameters.setSupportMultiSelect(true);
        mediaChooseParameters.setStartClickTime(System.currentTimeMillis());
        mediaChooseParameters.setScene(5);
        if (map != null) {
            mediaChooseParameters.setFromConversationId(map.get("conversation_id"));
            mediaChooseParameters.setExtraParams(map);
            C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
            c1849320y7D.LJJIFFI("chat_type", map.get("chat_type"));
            c1849320y7D.LJJIFFI(Scene.SCENE_SERVICE, map.get(Scene.SCENE_SERVICE));
            C1866710yZG.LJFF("click_add_favorite_emoji", c1849320y7D.builder());
        }
        C0M67.LIZ(activity, mediaChooseParameters, 1);
        C1848800y6N.LJIIJ("EmojiUploadHelper#openMediaChoosePage");
    }
}
