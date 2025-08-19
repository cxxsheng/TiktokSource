package X;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import androidx.appcompat.widget.ActionMenuPresenter;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.TooltipCompat;
import androidx.core.graphics.drawable.DrawableCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.lancet.ImageStopLossLanect;
import defpackage.v2;

/* renamed from: X.0Wqh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public class C840080Wqh extends AppCompatImageView implements C1CKH {
    public final /* synthetic */ ActionMenuPresenter a;

    @Override // X.C1CKH
    public final boolean LJI() {
        return false;
    }

    @Override // X.C1CKH
    public final boolean LJII() {
        return false;
    }

    @Override // android.widget.ImageView, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ImageStopLossLanect.clearImage(this);
    }

    @Override // android.view.View
    public final boolean performClick() {
        if (super.performClick()) {
            return true;
        }
        playSoundEffect(0);
        this.a.LIZLLL();
        return true;
    }

    @Override // androidx.appcompat.widget.AppCompatImageView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                }
            } catch (Exception unused) {
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C840080Wqh(ActionMenuPresenter actionMenuPresenter, Context context) {
        super(context, null, R.attr.__res_0x7f040100);
        this.a = actionMenuPresenter;
        setClickable(true);
        setFocusable(true);
        setVisibility(0);
        setEnabled(true);
        TooltipCompat.setTooltipText(this, getContentDescription());
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(this, new C1CKK(this) { // from class: X.1CKC
            @Override // X.C1CKK
            public final C1CK5 LIZIZ() {
                C1CK7 c1ck7 = this.j.a.f5053t;
                if (c1ck7 == null) {
                    return null;
                }
                return c1ck7.LIZ();
            }

            @Override // X.C1CKK
            public final boolean LIZJ() {
                this.j.a.LIZLLL();
                return true;
            }

            @Override // X.C1CKK
            public final boolean LIZLLL() {
                ActionMenuPresenter actionMenuPresenter2 = this.j.a;
                if (actionMenuPresenter2.v != null) {
                    return false;
                }
                actionMenuPresenter2.LIZIZ();
                return true;
            }
        });
    }

    @Override // android.widget.ImageView
    public final boolean setFrame(int i, int i2, int i3, int i4) {
        boolean frame = super.setFrame(i, i2, i3, i4);
        Drawable drawable = getDrawable();
        Drawable background = getBackground();
        if (drawable != null && background != null) {
            int width = getWidth();
            int height = getHeight();
            int iMax = Math.max(width, height) / 2;
            int paddingLeft = (width + (getPaddingLeft() - getPaddingRight())) / 2;
            int paddingTop = (height + (getPaddingTop() - getPaddingBottom())) / 2;
            DrawableCompat.setHotspotBounds(background, paddingLeft - iMax, paddingTop - iMax, paddingLeft + iMax, paddingTop + iMax);
        }
        return frame;
    }
}
