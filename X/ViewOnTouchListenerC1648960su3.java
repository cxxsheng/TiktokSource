package X;

import android.view.MotionEvent;
import android.view.View;
import com.bytedance.android.livesdk.gift.platform.core.scope.GiftScope;
import com.bytedance.android.livesdk.gift.platform.core.scope.service.DialogAfterSendService;
import com.bytedance.android.scope.ScopeManager;

/* renamed from: X.0su3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class ViewOnTouchListenerC1648960su3 implements View.OnTouchListener {
    public static final ViewOnTouchListenerC1648960su3 a = new ViewOnTouchListenerC1648960su3();

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        Object objLJFF;
        GiftScope giftScopeLIZIZ = C1650630swk.LIZIZ();
        if (giftScopeLIZIZ != null) {
            ScopeManager.LIZ.getClass();
            objLJFF = ScopeManager.LJFF(giftScopeLIZIZ, DialogAfterSendService.class);
        } else {
            objLJFF = null;
        }
        DialogAfterSendService dialogAfterSendService = (DialogAfterSendService) objLJFF;
        if (dialogAfterSendService != null) {
            dialogAfterSendService.LIZ();
            return false;
        }
        return false;
    }
}
