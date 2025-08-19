package X;

import com.bytedance.ott.sourceui.api.CastSourceUIManager;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoControl;
import com.ss.android.ugc.aweme.teen.TeenAlbumInfo;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0k81, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1311660k81 {
    public static final /* synthetic */ int LIZ = 0;

    public static boolean LIZ(Aweme aweme) {
        VideoControl videoControl;
        if (aweme != null && (videoControl = aweme.getVideoControl()) != null) {
            return Intrinsics.areEqual(videoControl.allowProjectScreen, Boolean.TRUE);
        }
        return false;
    }

    public static String LIZIZ(Aweme aweme) {
        String albumId;
        if (aweme == null) {
            return null;
        }
        String groupIdForMob = aweme.getGroupIdForMob();
        if (groupIdForMob == null) {
            TeenAlbumInfo teenAlbumInfo = aweme.teenAlbumInfo;
            if (teenAlbumInfo == null || (albumId = teenAlbumInfo.getAlbumId()) == null) {
                return aweme.getAid();
            }
            return albumId;
        }
        return groupIdForMob;
    }

    public static boolean LIZJ(Aweme aweme) {
        String aid;
        if (aweme == null || CastSourceUIManager.INSTANCE.getCastingDevice() == null) {
            return false;
        }
        C1312800k9r.a.getClass();
        Aweme aweme2 = C1312800k9r.f;
        if (aweme2 != null) {
            aid = aweme2.getAid();
        } else {
            aid = null;
        }
        return Intrinsics.areEqual(aid, aweme.getAid());
    }
}
