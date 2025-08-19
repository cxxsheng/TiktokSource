package X;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.MotionEvent;
import android.view.View;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.mix.card.DividerCard;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0YlC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C887630YlC extends View {
    public final View a;
    public InterfaceC887640YlD b;
    public int c;
    public int d;
    public int e;
    public int f;
    public final Paint g;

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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.ui.fee1.mix1.car.DividerView", "com_ss_android_ugc_aweme_discover_ui_feedcontainer_mix_card_DividerView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        int paddingLeft;
        int i;
        int width;
        int width2;
        int i2;
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        super.onDraw(canvas);
        if (!this.b.LJ(this.c)) {
            return;
        }
        if (this.b.LIZJ()) {
            this.g.setColor(this.e);
        } else {
            this.g.setColor(this.d);
        }
        if (this.b.LJFF() != -1) {
            this.g.setColor(this.b.LJFF());
        }
        int paddingRight = 0;
        if (C899050Z8q.LIZ) {
            i = this.f;
            width2 = getWidth();
            i2 = this.f;
        } else {
            View view = this.a;
            if (view != null) {
                paddingLeft = view.getPaddingLeft();
            } else {
                paddingLeft = 0;
            }
            i = paddingLeft + this.f;
            View view2 = this.a;
            if (view2 != null) {
                width = view2.getWidth();
            } else {
                width = getWidth();
            }
            View view3 = this.a;
            if (view3 != null) {
                paddingRight = view3.getPaddingRight();
            }
            width2 = width - paddingRight;
            i2 = this.f;
        }
        canvas.drawRect(i, 0.0f, width2 - i2, getHeight(), this.g);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C887630YlC(Context mContext, View view, DividerCard dividerNeedConsultant) {
        super(mContext);
        Intrinsics.checkNotNullParameter(mContext, "mContext");
        Intrinsics.checkNotNullParameter(dividerNeedConsultant, "dividerNeedConsultant");
        this.a = view;
        this.b = dividerNeedConsultant;
        this.g = new Paint();
    }
}
