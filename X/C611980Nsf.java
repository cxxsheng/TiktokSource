package X;

import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import com.bytedance.android.ec.core.imagex.ImageHelper;
import com.bytedance.android.ec.model.response.RitTagUI;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.shopping.widget.rittag.RitTagPart;
import com.bytedance.android.ui.ec.widget.ecdraweeview.ECDraweeView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.lancet.ImageStopLossLanect;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Nsf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C611980Nsf extends ECDraweeView implements InterfaceC611630Ns6 {
    public static final /* synthetic */ int a = 0;

    @Override // X.InterfaceC611630Ns6
    public final View view() {
        return this;
    }

    @Override // com.facebook.drawee.view.DraweeView, android.widget.ImageView, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ImageStopLossLanect.clearImage(this);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C611980Nsf(Context context) {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        setAdjustMode(1);
    }

    @Override // com.bytedance.android.ui.ec.widget.ecdraweeview.ECDraweeView, com.facebook.drawee.view.GenericDraweeView, com.facebook.drawee.view.DraweeView, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.b.a.sh.w.rittag.viewimpl.RitTagImageView", "com_bytedance_android_shopping_widget_rittag_viewimpl_RitTagImageView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // X.InterfaceC611630Ns6
    public final void LJIIIIZZ(RitTagUI.RitTagUIItem item, RitTagPart part) {
        Intrinsics.checkNotNullParameter(item, "item");
        Intrinsics.checkNotNullParameter(part, "part");
        ImageHelper.LIZIZ(this, item.getImage(), null, null, null, null, null);
    }
}
