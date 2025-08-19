package X;

import android.view.View;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.ChatScreenSizeLogic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0v9I, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1735290v9I {
    public final View LIZ;

    static {
        UnitUtils.dp2px(10.0d);
        UnitUtils.dp2px(32.0d);
        UnitUtils.dp2px(12.0d);
    }

    public C1735290v9I(View barView, ChatScreenSizeLogic chatScreenSizeLogic) {
        Intrinsics.checkNotNullParameter(barView, "barView");
        Intrinsics.checkNotNullParameter(chatScreenSizeLogic, "chatScreenSizeLogic");
        this.LIZ = barView;
    }
}
