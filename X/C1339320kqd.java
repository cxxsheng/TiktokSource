package X;

import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.music.model.Music;
import com.ss.ugc.aweme.RelatedMusicAnchorStruct;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0kqd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1339320kqd {
    public static final /* synthetic */ int LIZ = 0;

    public static String LIZIZ(Aweme aweme) {
        if (aweme != null) {
            Music music = aweme.getMusic();
            if (music != null && music.isPgc()) {
                return "PGC";
            }
            Music music2 = aweme.getMusic();
            if (music2 != null && !music2.isPgc()) {
                return "UGC";
            }
            return null;
        }
        return null;
    }

    public static Integer LIZ(Aweme aweme, String str, String str2) {
        String str3;
        boolean z;
        RelatedMusicAnchorStruct relatedMusicAnchorStruct;
        if (aweme != null && (relatedMusicAnchorStruct = aweme.relatedMusicAnchor) != null) {
            str3 = relatedMusicAnchorStruct.type;
        } else {
            str3 = null;
        }
        boolean zAreEqual = Intrinsics.areEqual(str3, "promotion_anchor");
        boolean zAreEqual2 = Intrinsics.areEqual(str, "high_follow");
        if (str2 != null) {
            z = true;
        } else {
            z = false;
        }
        if (zAreEqual) {
            if (zAreEqual2) {
                return 2;
            }
            if (!z) {
                return 3;
            }
        } else if (!z) {
            return null;
        }
        return 1;
    }
}
