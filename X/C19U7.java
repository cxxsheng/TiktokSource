package X;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.text.style.ImageSpan;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.feed.desc.ui.ScrollMentionTextView;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.live.liveat.LiveAtStatusObserver;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.19U7, reason: invalid class name */
/* loaded from: classes40.dex */
public final class C19U7 extends ImageSpan implements C19TR, Drawable.Callback {
    public final C1CI9 a;
    public final Aweme b;
    public final String c;
    public final float d;

    @Override // android.graphics.drawable.Drawable.Callback
    public final void invalidateDrawable(Drawable who) {
        Intrinsics.checkNotNullParameter(who, "who");
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public final void scheduleDrawable(Drawable who, Runnable what, long j) {
        Intrinsics.checkNotNullParameter(who, "who");
        Intrinsics.checkNotNullParameter(what, "what");
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public final void unscheduleDrawable(Drawable who, Runnable what) {
        Intrinsics.checkNotNullParameter(who, "who");
        Intrinsics.checkNotNullParameter(what, "what");
    }

    @Override // android.text.style.ImageSpan, android.text.style.DynamicDrawableSpan
    public final Drawable getDrawable() {
        return this.a;
    }

    @Override // X.C19TR
    public final void clear() {
        LiveAtStatusObserver.LIZ.getClass();
        LiveAtStatusObserver.LJIILLIIL("clear");
        this.a.stop();
    }

    @Override // X.C19TR
    public final void pause() {
        LiveAtStatusObserver.LIZ.getClass();
        LiveAtStatusObserver.LJIILLIIL("pause");
        this.a.stop();
    }

    @Override // X.C19TR
    public final void LIZ() {
        if (!this.a.isRunning()) {
            LiveAtStatusObserver.LIZ.getClass();
            LiveAtStatusObserver.LJIILLIIL("reRender");
            this.a.start();
        }
    }

    @Override // X.C19TR
    public final void LIZIZ() {
        if (!this.a.isRunning()) {
            LiveAtStatusObserver.LIZ.getClass();
            LiveAtStatusObserver.LJIILLIIL("select");
            this.a.start();
        }
        C970703k6.LIZ(this.b, this.c, true);
    }

    @Override // X.C19TR
    public final void LIZLLL() {
        LiveAtStatusObserver.LIZ.getClass();
        LiveAtStatusObserver.LJIILLIIL("unSelect");
        try {
            this.a.stop();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.l.liv125.liv654", "unsel", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    @Override // X.C19TR
    public final void resume() {
        C978530bSi.LIZ.getClass();
        C978530bSi.LIZIZ.postDelayed(new Runnable() { // from class: X.19U6
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                if (!this.a.a.isRunning()) {
                    LiveAtStatusObserver.LIZ.getClass();
                    LiveAtStatusObserver.LJIILLIIL("resume");
                    this.a.a.start();
                }
            }
        }, 50L);
    }

    @Override // android.text.style.DynamicDrawableSpan, android.text.style.ReplacementSpan
    public final int getSize(Paint paint, CharSequence text, int i, int i2, Paint.FontMetricsInt fontMetricsInt) {
        Intrinsics.checkNotNullParameter(paint, "paint");
        Intrinsics.checkNotNullParameter(text, "text");
        return (int) this.d;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C19U7(ScrollMentionTextView textView, C1CI9 drawable, FragmentActivity mContext, Aweme aweme, String enterFrom) {
        super(drawable, 2);
        Intrinsics.checkNotNullParameter(textView, "textView");
        Intrinsics.checkNotNullParameter(drawable, "drawable");
        Intrinsics.checkNotNullParameter(mContext, "mContext");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        this.a = drawable;
        this.b = aweme;
        this.c = enterFrom;
        this.d = UIUtils.dip2Px(mContext, 18.0f);
    }

    @Override // android.text.style.DynamicDrawableSpan, android.text.style.ReplacementSpan
    public final void draw(Canvas canvas, CharSequence charSequence, int i, int i2, float f, int i3, int i4, int i5, Paint paint) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        Intrinsics.checkNotNullParameter(paint, "paint");
        if (!this.a.isRunning()) {
            LiveAtStatusObserver.LIZ.getClass();
            LiveAtStatusObserver.LJIILLIIL("draw _ 1");
            this.a.start();
        }
        canvas.save();
        LiveAtStatusObserver.LIZ.getClass();
        LiveAtStatusObserver.LJIILLIIL("draw_2");
        int i6 = paint.getFontMetricsInt().descent;
        canvas.translate(f, ((i4 + i6) - ((i6 - r0.ascent) / 2)) - (this.a.getBounds().height() / 2));
        this.a.draw(canvas);
        canvas.restore();
    }
}
