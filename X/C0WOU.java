package X;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import androidx.core.view.ViewCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.dragon.reader.lib.ReaderClient;
import com.dragon.reader.lib.drawlevel.view.AbsReaderLayout;
import com.dragon.reader.lib.pager.FramePager;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0WOU, reason: invalid class name */
/* loaded from: classes14.dex */
public class C0WOU extends AbsReaderLayout {
    @Override // com.dragon.reader.lib.drawlevel.view.AbsReaderLayout
    public int getLayoutId() {
        return R.layout.__res_0x7f0d0a86;
    }

    @Override // com.dragon.reader.lib.drawlevel.view.AbsReaderLayout
    public final void initializeView(ReaderClient readerClient) {
    }

    @Override // com.dragon.reader.lib.drawlevel.view.AbsReaderLayout
    public final void onFixConcave(int i) {
    }

    @Override // com.dragon.reader.lib.drawlevel.view.AbsReaderLayout
    public void onPageTurnModeChanged(boolean z) {
    }

    @Override // com.dragon.reader.lib.drawlevel.view.AbsReaderLayout
    public final void readerInitError(Throwable th) {
    }

    @Override // com.dragon.reader.lib.drawlevel.view.AbsReaderLayout
    public final void readerInitSuccess() {
    }

    @Override // com.dragon.reader.lib.drawlevel.view.AbsReaderLayout
    public final void readerLoading() {
    }

    @Override // com.dragon.reader.lib.drawlevel.view.AbsReaderLayout
    public final void updateEyeProtection() {
    }

    @Override // com.dragon.reader.lib.drawlevel.view.AbsReaderLayout
    public final FramePager createFramePager() {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.j6_);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        return (FramePager) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    @Override // com.dragon.reader.lib.drawlevel.view.AbsReaderLayout, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.bul.rea1.DefaultReaderLayout", "com_ss_android_ugc_aweme_bullet_reader_DefaultReaderLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C0WOU(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0WOU(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        ViewCompat.setOnApplyWindowInsetsListener(this, null);
    }
}
