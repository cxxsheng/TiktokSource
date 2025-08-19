package X;

import android.net.Uri;
import android.text.TextUtils;
import com.bytedance.android.livesdk.chatroom.vs_base.util.DataCenterExtensionsKt;
import com.bytedance.android.livesdkapi.depend.model.live.episode.BaseEpisodeMod;
import com.bytedance.android.livesdkapi.depend.model.live.episode.IEpisodeExtraInfo;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.06os, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1764706os {
    public static final /* synthetic */ int LIZ = 0;

    public static Uri LIZIZ(DataCenter dataCenter, Uri.Builder builder) {
        String string;
        BaseEpisodeMod episodeMod;
        IEpisodeExtraInfo episodeExtra = DataCenterExtensionsKt.LJ(dataCenter).getEpisodeExtra();
        if (episodeExtra != null && (episodeMod = episodeExtra.getEpisodeMod()) != null) {
            string = Integer.valueOf(episodeMod.episodeType).toString();
        } else {
            string = null;
        }
        builder.appendQueryParameter("tab", string).appendQueryParameter("is_hor", String.valueOf(!DataCenterExtensionsKt.LIZLLL(dataCenter, true) ? 1 : 0));
        Uri uriBuild = builder.build();
        Intrinsics.checkNotNullExpressionValue(uriBuild, "build(...)");
        return uriBuild;
    }

    public static Uri LIZ(DataCenter dataCenter, Uri.Builder builder) {
        String str;
        if (DataCenterExtensionsKt.LIZLLL(dataCenter, true)) {
            builder.appendQueryParameter("web_bg_color", "#CC161616");
        } else {
            if (TextUtils.isEmpty(builder.build().getQueryParameter("horizontal_width"))) {
                builder.appendQueryParameter("horizontal_width", "491").build();
            }
            builder.appendQueryParameter("web_bg_color", "#00000000");
        }
        if (DataCenterExtensionsKt.LJ(dataCenter).isPaidRoom()) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        builder.appendQueryParameter("is_paidlive", str);
        Uri uriBuild = builder.build();
        Intrinsics.checkNotNullExpressionValue(uriBuild, "build(...)");
        return uriBuild;
    }
}
