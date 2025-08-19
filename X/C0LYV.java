package X;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.view.MotionEvent;
import android.view.View;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.nle.editor_jni.NLETrackSlot;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0LYV, reason: invalid class name */
/* loaded from: classes6.dex */
public final class C0LYV extends View implements InterfaceC726240STz {
    public int a;
    public NLETrackSlot b;
    public final Rect c;
    public boolean d;
    public boolean e;
    public float f;
    public float g;
    public float h;
    public int i;

    @Override // X.InterfaceC726240STz
    public final void LIZ(int i) {
    }

    @Override // X.InterfaceC726240STz
    public void setClipping(boolean z) {
    }

    @Override // X.InterfaceC726240STz
    public void setDragging(boolean z) {
    }

    @Override // X.InterfaceC726240STz
    public final boolean LIZIZ() {
        return this.e;
    }

    @Override // X.InterfaceC726240STz
    public int getBgColor() {
        return this.a;
    }

    public int getBgRadius() {
        return this.i;
    }

    public float getClipLeft() {
        return this.f;
    }

    public float getClipLength() {
        return this.g;
    }

    @Override // X.InterfaceC726240STz
    public boolean getDrawDivider() {
        return this.d;
    }

    public float getTimelineScale() {
        return this.h;
    }

    @Override // X.InterfaceC726240STz
    public void setBgColor(int i) {
        this.a = i;
    }

    public void setBgRadius(int i) {
        this.i = i;
    }

    @Override // X.InterfaceC726240STz
    public void setClipLeft(float f) {
        this.f = f;
    }

    @Override // X.InterfaceC726240STz
    public void setClipLength(float f) {
        this.g = f;
    }

    @Override // X.InterfaceC726240STz
    public void setDrawDivider(boolean z) {
        this.d = z;
    }

    @Override // X.InterfaceC726240STz
    public void setItemSelected(boolean z) {
        this.e = z;
    }

    @Override // X.InterfaceC726240STz
    public void setTimelineScale(float f) {
        this.h = f;
    }

    @Override // X.InterfaceC726240STz
    public void setSegment(NLETrackSlot slot) {
        Intrinsics.checkNotNullParameter(slot, "slot");
        this.b = slot;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        LIZJ(canvas);
    }

    @Override // X.InterfaceC726240STz
    public final void LIZJ(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        canvas.getClipBounds(this.c);
        Paint paint = new Paint();
        paint.setColor(getBgColor());
        canvas.drawRect(this.c, paint);
    }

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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.inf.adv.v2.tra47.itemholder.MergeSubTrackItemView", "com_ss_android_ugc_aweme_tools_infini_advanceeditor_v2_trackpanel_itemholder_MergeSubTrackItemView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0LYV(Context context, int i) {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = i;
        this.c = new Rect();
        this.h = C726000STb.LIZIZ();
    }
}
