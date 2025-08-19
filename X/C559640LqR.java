package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0LqR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C559640LqR {
    public static final /* synthetic */ int LIZ = 0;

    @JvmStatic
    public static final boolean LIZIZ(Aweme aweme) {
        if (aweme != null) {
            Aweme forwardItem = aweme.getForwardItem();
            if (forwardItem != null) {
                aweme = forwardItem;
            }
            if (aweme.getOtherParam("aweme_other_params_detail_feed_recommend") != null) {
                return true;
            }
            return false;
        }
        return false;
    }

    @JvmStatic
    public static final void LIZ(InterfaceC559030LpS event, Aweme aweme) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (LIZIZ(aweme)) {
            event.LJJIFFI("is_chat_feed", ProfileManager.VERSION);
        } else {
            event.LJJIFFI("is_chat_feed", "0");
        }
    }
}
