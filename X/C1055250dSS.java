package X;

import android.content.Context;
import android.graphics.drawable.Drawable;
import com.bytedance.dux.toast.DuxToast;
import com.ss.android.ugc.aweme.comment.root.CommentRoot;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.feed.adapter.dynamicviewholder.bulletviewholder.BulletHolderManager;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import java.util.Set;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0dSS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1055250dSS {
    public static final Set<InterfaceC1055770dTI> LIZ = ServiceManager.get().getServices(InterfaceC1055770dTI.class);

    @JvmStatic
    public static final boolean LIZIZ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (ComplianceServiceProvider.businessService().isGuestMode()) {
            ComplianceServiceProvider.businessService().showExitGuestModeDialog(context);
            return true;
        }
        return false;
    }

    @JvmStatic
    public static final boolean LIZJ(Aweme aweme) {
        if (aweme != null) {
            if (aweme.isAwemeFromXiGua() || aweme.isAwemeFromDongCheDi()) {
                return true;
            }
            return false;
        }
        return false;
    }

    @JvmStatic
    public static final boolean LIZ(CommentRoot<?> commentRoot, Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Aweme awemeLIZIZ = C1052020dNF.LIZIZ(commentRoot);
        Set<InterfaceC1055770dTI> commentInterceptor = LIZ;
        Intrinsics.checkNotNullExpressionValue(commentInterceptor, "commentInterceptor");
        for (InterfaceC1055770dTI interfaceC1055770dTI : commentInterceptor) {
            if (interfaceC1055770dTI.LIZIZ()) {
                interfaceC1055770dTI.LIZ();
                return true;
            }
        }
        if (commentRoot != null && C1052020dNF.LJIILJJIL(commentRoot) && BulletHolderManager.LIZIZ(C1052020dNF.LIZIZ(commentRoot))) {
            DuxToast.showToast(context, BulletHolderManager.LJFF(awemeLIZIZ), (Drawable) null);
            return true;
        }
        return false;
    }
}
