package X;

import com.bytedance.gamecp.cloudgame_impl.helper.FeedbackType;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.124z, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C197398124z extends C197378124f {
    public final C124W LIZ;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C197398124z(C124W cgTracker) {
        super(cgTracker);
        Intrinsics.checkNotNullParameter(cgTracker, "cgTracker");
        this.LIZ = cgTracker;
    }

    public static String LIZJ(int i) {
        if (i == FeedbackType.NONE.getType()) {
            return "none";
        }
        if (i == FeedbackType.BLACKSCREEN.getType()) {
            return "black_screen";
        }
        if (i == FeedbackType.OPERATIONLAG.getType()) {
            return "lag";
        }
        if (i == FeedbackType.IMAGEBLURRY.getType()) {
            return "bit_rate";
        }
        return "others";
    }
}
