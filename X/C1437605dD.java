package X;

import android.content.Context;
import android.graphics.Rect;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.ugc.aha.util.AhaUtil;
import com.im.infra.utils.DuxUnitExtensionKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.05dD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public final class C1437605dD {
    public static Rect LIZ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        AhaUtil.Companion.getClass();
        float screenWidth = UIUtils.getScreenWidth(context) - (DuxUnitExtensionKt.LJFF(16) * 2);
        return new Rect(0, 0, (int) screenWidth, (int) (0.22740525f * screenWidth));
    }
}
