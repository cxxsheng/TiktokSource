package X;

import android.content.Context;
import android.view.MotionEvent;
import android.widget.LinearLayout;
import androidx.core.view.ViewCompat;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.shopping.deepfeed.weights.common.ProductTextView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.timon.scenecontext.util.SceneContextHookUtil;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.04Es, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C1107504Es extends LinearLayout {
    public final ProductTextView a;

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.sh.deepfeed.wei.SalesViewContainer", "com_bytedance_android_shopping_deepfeed_weights_SalesViewContainer_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1107504Es(Context context) {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        ProductTextView productTextView = new ProductTextView(context, null, 6, 0);
        productTextView.setId(ViewCompat.generateViewId());
        SceneContextHookUtil.setViewInvokePoint(productTextView, "com.bytedance.android.shopping.deepfeed.weights.SalesViewContainer.<init>()");
        productTextView.setIncludeFontPadding(false);
        productTextView.setMaxLines(1);
        productTextView.setTextSize(1, 12.0f);
        Integer numLJ = C0N46.LJ("#16182399");
        if (numLJ != null) {
            productTextView.setTextColor(numLJ.intValue());
        }
        this.a = productTextView;
        setGravity(17);
        addView(productTextView, new LinearLayout.LayoutParams(-2, -2));
    }
}
