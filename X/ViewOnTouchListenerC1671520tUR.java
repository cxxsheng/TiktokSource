package X;

import android.view.MotionEvent;
import android.view.View;
import com.bytedance.android.ec.hybrid.list.util.ECDensityUtil;
import com.ss.android.ugc.aweme.seekbar.SeekBarThumbPreviewPresenter;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0tUR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class ViewOnTouchListenerC1671520tUR implements View.OnTouchListener {
    public final InterfaceC1671530tUS a;
    public float b;
    public float c;
    public long d;
    public boolean e;
    public boolean f;
    public final /* synthetic */ SeekBarThumbPreviewPresenter g;

    public ViewOnTouchListenerC1671520tUR(SeekBarThumbPreviewPresenter seekBarThumbPreviewPresenter, InterfaceC1671530tUS listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.g = seekBarThumbPreviewPresenter;
        this.a = listener;
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent event) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(event, "event");
        if (this.g.LJIL != 0) {
            return true;
        }
        if (event.getActionMasked() != 0 && this.d == 0) {
            return true;
        }
        int actionMasked = event.getActionMasked();
        if (actionMasked != 0) {
            if (actionMasked != 1) {
                if (actionMasked != 2) {
                    if (actionMasked != 3) {
                        if (actionMasked == 5) {
                            this.f = true;
                        }
                    } else {
                        this.d = 0L;
                        return true;
                    }
                } else {
                    float x = event.getX() - this.b;
                    float y = event.getY() - this.c;
                    if (Math.abs(x) > 50.0f || Math.abs(y) > 50.0f) {
                        this.e = true;
                    }
                    if (!this.f && y > 50.0f && y > Math.abs(x)) {
                        this.a.LIZIZ();
                        return true;
                    }
                }
                return true;
            }
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (!this.e && jCurrentTimeMillis - this.d < 200) {
                float f = this.c;
                int top = this.g.LIZ.getTop();
                ECDensityUtil eCDensityUtil = ECDensityUtil.INSTANCE;
                if (f > top + eCDensityUtil.getDp(10) || this.c < this.g.LIZ.getTop() - eCDensityUtil.getDp(38)) {
                    this.a.LIZ();
                }
            }
            this.d = 0L;
            return true;
        }
        this.d = System.currentTimeMillis();
        this.e = false;
        this.f = false;
        this.b = event.getX();
        this.c = event.getY();
        return true;
    }
}
