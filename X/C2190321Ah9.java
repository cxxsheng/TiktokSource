package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.dsp.anchor.PublishPlaylistAnchorInfo;
import com.ss.android.ugc.aweme.dsp.anchor.PublishPlaylistAnchorUserInfo;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Ah9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2190321Ah9 {
    public static final String LIZJ(boolean z) {
        return z ? ProfileManager.VERSION : "0";
    }

    public static final void LIZIZ(EventMapBuilder eventMapBuilder, PublishPlaylistAnchorUserInfo publishPlaylistAnchorUserInfo) {
        Intrinsics.checkNotNullParameter(eventMapBuilder, "<this>");
        boolean z = false;
        if (publishPlaylistAnchorUserInfo == null) {
            publishPlaylistAnchorUserInfo = new PublishPlaylistAnchorUserInfo(false, false);
        }
        eventMapBuilder.appendParam("is_musician_verify", LIZJ(publishPlaylistAnchorUserInfo.a));
        eventMapBuilder.appendParam("is_music_fans_tag", LIZJ(publishPlaylistAnchorUserInfo.b));
        if (publishPlaylistAnchorUserInfo.a || publishPlaylistAnchorUserInfo.b) {
            z = true;
        }
        eventMapBuilder.appendParam("is_music_target", LIZJ(z));
    }

    public static final void LIZ(EventMapBuilder eventMapBuilder, PublishPlaylistAnchorInfo publishPlaylistAnchorInfo) {
        String str;
        Intrinsics.checkNotNullParameter(eventMapBuilder, "<this>");
        if (publishPlaylistAnchorInfo == null) {
            publishPlaylistAnchorInfo = new PublishPlaylistAnchorInfo(0);
        }
        Boolean bool = publishPlaylistAnchorInfo.a;
        if (bool != null) {
            eventMapBuilder.appendParam("is_new_create", LIZJ(bool.booleanValue()));
        }
        String str2 = publishPlaylistAnchorInfo.d;
        if (Intrinsics.areEqual(str2, "playlist_auto_product_entrance")) {
            str = "auto_product";
        } else if (Intrinsics.areEqual(str2, "playlist_content_upload_entrance")) {
            str = "upload";
        } else {
            str = "shoot";
        }
        eventMapBuilder.appendParam("content_source", str);
        eventMapBuilder.appendParam("creation_id", publishPlaylistAnchorInfo.c);
        eventMapBuilder.appendParam("shoot_way", publishPlaylistAnchorInfo.d);
        eventMapBuilder.appendParam("num_of_playlist", publishPlaylistAnchorInfo.e);
        LIZIZ(eventMapBuilder, publishPlaylistAnchorInfo.f);
    }
}
