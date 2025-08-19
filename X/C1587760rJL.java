package X;

import com.bytedance.android.livesdk.interactivity.api.entity.SpannableType;
import com.bytedance.android.livesdk.interactivity.api.utils.MessageStyleFormatter;
import com.bytedance.android.livesdkapi.depend.live.MessageSceneType;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0rJL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1587760rJL {
    public static final /* synthetic */ int LIZ = 0;

    @JvmStatic
    public static final int LIZ(SpannableType type, boolean z) {
        Intrinsics.checkNotNullParameter(type, "type");
        if (type == SpannableType.MESSAGE_FILTER) {
            return MessageStyleFormatter.LIZ(MessageStyleFormatter.StyleType.GIFT, z).LIZIZ;
        }
        return C1587660rJB.LIZ(R.color.__res_0x7f061ff7);
    }

    @JvmStatic
    public static final int LIZIZ(SpannableType type, boolean z, MessageSceneType mSceneType) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(mSceneType, "mSceneType");
        if (type == SpannableType.MESSAGE_FILTER) {
            return MessageStyleFormatter.LIZ(MessageStyleFormatter.StyleType.GIFT, z).LIZ;
        }
        return C1587660rJB.LIZ(R.color.__res_0x7f061ff4);
    }
}
