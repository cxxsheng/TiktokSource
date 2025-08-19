package Y;

import X.C871860Y2b;
import android.view.MotionEvent;
import android.view.View;
import com.ss.android.ugc.aweme.base.SearchCardParams;
import com.ss.android.ugc.aweme.base.module.player.speedplay.SearchDoubleSpeedPlayBackPresenter;
import com.ss.android.ugc.aweme.discover.helper.DoubleSpeedPlaybackHelper;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.BaseSearchExperienceImageViewHolder;
import com.ss.android.ugc.aweme.flowfeed.utils.h;
import com.ss.android.ugc.aweme.flowfeed.utils.r;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public class ATListenerS449S0200000_21 implements View.OnTouchListener {
    public final int $t;
    public Object l0;
    public Object l1;

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        switch (this.$t) {
            case 0:
                return onTouch$0(this, view, motionEvent);
            case 1:
                return onTouch$1(this, view, motionEvent);
            default:
                return false;
        }
    }

    public ATListenerS449S0200000_21(Object obj, Object obj2, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
    }

    public static final boolean onTouch$0(ATListenerS449S0200000_21 aTListenerS449S0200000_21, View view, MotionEvent motionEvent) {
        Intrinsics.checkNotNull(view);
        DoubleSpeedPlaybackHelper.LJI(((SearchCardParams) aTListenerS449S0200000_21.l0).f8617m, view, ((SearchDoubleSpeedPlayBackPresenter) aTListenerS449S0200000_21.l1).c0());
        C871860Y2b.LIZIZ(((SearchDoubleSpeedPlayBackPresenter) aTListenerS449S0200000_21.l1).c0());
        return false;
    }

    public static final boolean onTouch$1(ATListenerS449S0200000_21 aTListenerS449S0200000_21, View view, MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        if (action != 0) {
            if (action == 1) {
                ((BaseSearchExperienceImageViewHolder) aTListenerS449S0200000_21.l0).getClass();
                MotionEvent motionEvent2 = ((BaseSearchExperienceImageViewHolder) aTListenerS449S0200000_21.l0).f9500m;
                if (motionEvent2 != null && !r.LIZIZ(motionEvent2, motionEvent, ((View) aTListenerS449S0200000_21.l1).getContext())) {
                    BaseSearchExperienceImageViewHolder baseSearchExperienceImageViewHolder = (BaseSearchExperienceImageViewHolder) aTListenerS449S0200000_21.l0;
                    baseSearchExperienceImageViewHolder.getClass();
                    if (h.LIZ()) {
                        baseSearchExperienceImageViewHolder.A2(baseSearchExperienceImageViewHolder.o);
                        return false;
                    }
                    return false;
                }
                return false;
            }
            return false;
        }
        MotionEvent motionEvent3 = ((BaseSearchExperienceImageViewHolder) aTListenerS449S0200000_21.l0).f9500m;
        if (motionEvent3 != null) {
            Intrinsics.checkNotNull(motionEvent3);
            motionEvent3.recycle();
        }
        ((BaseSearchExperienceImageViewHolder) aTListenerS449S0200000_21.l0).f9500m = MotionEvent.obtain(motionEvent);
        return false;
    }
}
