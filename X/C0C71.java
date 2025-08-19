package X;

import android.content.Context;
import com.bytedance.android.live.liveinteract.videotalk.selfdiscipline.SelfDisciplineContext;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.schema.interfaces.IBaseLiveActionHandler;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0C71, reason: invalid class name */
/* loaded from: classes52.dex */
public final class C0C71 {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZIZ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        String str = C0Q6W.LJLJL().introScheme;
        if (str == null) {
            str = "";
        }
        C07Y1 c07y1 = new C07Y1(str);
        SelfDisciplineContext.i.getClass();
        if (C311330C2e.LIZJ() == 1) {
            C07Y1 c07y1LIZLLL = c07y1.LIZLLL("url");
            c07y1LIZLLL.LIZIZ("mode_name", C311330C2e.LJ());
            c07y1LIZLLL.LIZIZ("intro_type", "15");
        }
        ((IBaseLiveActionHandler) ServiceManager.LJIIJ(IBaseLiveActionHandler.class)).handle(context, c07y1.LIZJ());
    }

    public static void LIZ(Context context, String userId) {
        String str;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(userId, "userId");
        String str2 = C0Q6W.LJLJL().recordScheme;
        String str3 = "";
        if (str2 == null) {
            str2 = "";
        }
        C07Y1 c07y1 = new C07Y1(str2);
        SelfDisciplineContext.i.getClass();
        if (C311330C2e.LIZJ() != 1 ? (str = C0Q6W.LJLJL().recordUrl) != null : (str = C0Q6W.LJLJL().recordUrlV2) != null) {
            str3 = str;
        }
        c07y1.LIZIZ("url", str3);
        if (Intrinsics.areEqual(C309430Bxq.LJJJJZI(), userId)) {
            c07y1.LIZIZ("height", "480");
        } else {
            c07y1.LIZIZ("height", "420");
        }
        C07Y1 c07y1LIZLLL = c07y1.LIZLLL("url");
        userId.toString();
        c07y1LIZLLL.LIZIZ("to_user_id", userId);
        ((IBaseLiveActionHandler) ServiceManager.LJIIJ(IBaseLiveActionHandler.class)).handle(context, c07y1.LIZJ());
    }
}
