package X;

import android.content.Context;
import android.view.ViewGroup;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.dux.window.DuxWindowAdaptManager;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.im.abtest.ABIMExperienceOptPart1;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.panel.KeyboardHelper;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.panel.SoftInputResizeFuncLayoutView;
import com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.ChatScreenSizeLogic;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.zoom.ZoomUtils;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS865S0100000_34;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0v8g, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1734910v8g implements InterfaceC1734730v8O {
    public final ViewGroup a;
    public final SessionInfo b;
    public final ChatScreenSizeLogic c;
    public final Lazy d;
    public final Lazy e;

    @Override // X.InterfaceC1734730v8O
    public final int LIZ() {
        ChatScreenSizeLogic chatScreenSizeLogic;
        int keyboardHeight = KeyboardHelper.Companion.getKeyboardHeight();
        int screenHeight = UIUtils.getScreenHeight(this.a.getContext());
        if (this.b.isInPadMode() && (chatScreenSizeLogic = this.c) != null && chatScreenSizeLogic.g) {
            return (int) (chatScreenSizeLogic.LJIJ() * 0.5d);
        }
        if (PlatformAbility.LIZIZ.getPad().isFold()) {
            DuxWindowAdaptManager.INSTANCE.getClass();
            if (DuxWindowAdaptManager.LJI(null).getHeight() < 444.0f) {
                return ((Number) this.e.getValue()).intValue();
            }
        }
        if (ABIMExperienceOptPart1.LIZJ()) {
            Context context = this.a.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            return ZoomUtils.LJFF(context, 330.0f);
        }
        if (keyboardHeight > 0) {
            double d = keyboardHeight;
            double d2 = screenHeight;
            if (d <= 0.6d * d2 && d >= d2 * 0.3d) {
                return keyboardHeight;
            }
        }
        return ((Number) this.d.getValue()).intValue();
    }

    public C1734910v8g(SoftInputResizeFuncLayoutView parent, SessionInfo sessionInfo, ChatScreenSizeLogic chatScreenSizeLogic) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(sessionInfo, "sessionInfo");
        this.a = parent;
        this.b = sessionInfo;
        this.c = chatScreenSizeLogic;
        this.d = LazyKt__LazyJVMKt.lazy(new ALambdaS865S0100000_34(this, 293));
        this.e = LazyKt__LazyJVMKt.lazy(new ALambdaS865S0100000_34(this, 294));
    }
}
