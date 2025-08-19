package X;

import com.ss.android.ugc.aweme.detail.ultra.DetailFeedScene;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0LdR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C551580LdR {
    public static DetailFeedScene LIZ(String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        for (DetailFeedScene detailFeedScene : DetailFeedScene.values()) {
            if (Intrinsics.areEqual(detailFeedScene.getValue(), name)) {
                return detailFeedScene;
            }
        }
        return null;
    }
}
