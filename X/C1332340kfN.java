package X;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.ss.android.ugc.aweme.shortvideo.AVMusic;
import com.ss.android.ugc.aweme.sticker.prop.model.UriTrackParams;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import java.io.Serializable;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0kfN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1332340kfN {
    public static final /* synthetic */ int LIZ = 0;

    public static String LIZIZ(Intent intent, Uri uri) {
        UriTrackParams uriTrackParams;
        String queryParameter;
        Intrinsics.checkNotNullParameter(intent, "intent");
        String enterFrom = null;
        try {
            Gson gson = GsonUtil.getGson();
            if (uri != null) {
                queryParameter = uri.getQueryParameter("track_params");
            } else {
                queryParameter = null;
            }
            uriTrackParams = (UriTrackParams) gson.fromJson(queryParameter, UriTrackParams.class);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.st.pro10.fra.hal1.hal10", "gstif", "java/lang/Exception", ProfileManager.VERSION);
            uriTrackParams = null;
        }
        String stringExtra = intent.getStringExtra("extra_sticker_from");
        if (TextUtils.isEmpty(stringExtra)) {
            if (uriTrackParams != null) {
                enterFrom = uriTrackParams.getEnterFrom();
            }
            if (TextUtils.equals(enterFrom, "general_search")) {
                stringExtra = "general_search";
            }
        }
        if (stringExtra == null) {
            return "";
        }
        return stringExtra;
    }

    public static Bundle LIZ(ArrayList arrayList, String str, String str2, String str3, String str4, AVMusic aVMusic, Serializable serializable, String str5, Bundle extraBundle, String str6, Boolean bool, Integer num, String str7) {
        Intrinsics.checkNotNullParameter(extraBundle, "extraBundle");
        Bundle bundle = new Bundle(9);
        bundle.putStringArrayList("extra_stickers", arrayList);
        bundle.putString("aweme_id", str);
        bundle.putString("extra_music_from", str2);
        bundle.putString("previous_page", str5);
        bundle.putString("extra_sticker_from", str3);
        bundle.putSerializable("sticker_music", aVMusic);
        bundle.putSerializable("music_model", serializable);
        bundle.putString("extra_log_pb", str4);
        bundle.putString("extra_customized_prop", str6);
        if (bool != null) {
            bundle.putBoolean("extra_is_ai_creation_sticker", bool.booleanValue());
        }
        if (num != null) {
            bundle.putInt("activity_video_type", num.intValue());
        }
        bundle.putString("style_info_extra", str7);
        bundle.putAll(extraBundle);
        return bundle;
    }
}
