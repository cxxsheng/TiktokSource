package X;

import android.view.MotionEvent;
import android.view.View;
import com.bytedance.android.livesdk.gift.platform.core.scope.GiftScope;
import com.bytedance.android.livesdk.gift.platform.core.scope.service.FePageAfterSendService;
import com.bytedance.android.scope.ScopeManager;

/* renamed from: X.0su1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class ViewOnTouchListenerC1648940su1 implements View.OnTouchListener {
    public static final ViewOnTouchListenerC1648940su1 a = new ViewOnTouchListenerC1648940su1();

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        Object objLJFF;
        GiftScope giftScopeLIZIZ = C1650630swk.LIZIZ();
        if (giftScopeLIZIZ != null) {
            ScopeManager.LIZ.getClass();
            objLJFF = ScopeManager.LJFF(giftScopeLIZIZ, FePageAfterSendService.class);
        } else {
            objLJFF = null;
        }
        FePageAfterSendService fePageAfterSendService = (FePageAfterSendService) objLJFF;
        if (fePageAfterSendService != null) {
            fePageAfterSendService.LIZIZ();
            fePageAfterSendService.LIZ();
            return false;
        }
        return false;
    }
}
