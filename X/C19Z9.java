package X;

import Y.ARunnableS380S0100000_44;
import android.graphics.drawable.Drawable;
import android.view.ViewPropertyAnimator;
import androidx.core.content.ContextCompat;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.19Z9, reason: invalid class name */
/* loaded from: classes40.dex */
public final class C19Z9 implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ int a = R.drawable.__res_0x7f08159f;
    public final /* synthetic */ String b;
    public final /* synthetic */ Aweme c;
    public final /* synthetic */ C19Z4 d;

    @Override // java.lang.Runnable
    public final void run() {
        ViewPropertyAnimator duration = this.d.u.animate().scaleX(0.0f).scaleY(0.0f).setDuration(300L);
        final int i = this.a;
        final String str = this.b;
        final Aweme aweme = this.c;
        duration.withEndAction(new Runnable() { // from class: X.19ZA
            @Override // java.lang.Runnable
            public final void run() {
                RemoteImageView remoteImageView;
                C19Z9 c19z9 = this.a;
                int i2 = i;
                String str2 = str;
                Aweme aweme2 = aweme;
                Drawable drawable = ContextCompat.getDrawable(c19z9.d.i, i2);
                if (drawable != null && (remoteImageView = c19z9.d.s) != null) {
                    remoteImageView.setImageDrawable(drawable);
                    EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                    eventMapBuilderNewBuilder.appendParam("enter_from", str2);
                    eventMapBuilderNewBuilder.appendParam("group_id", C16EO.LIZIZ(aweme2));
                    eventMapBuilderNewBuilder.appendParam("author_id", C16EO.LIZJ(aweme2));
                    TrackerAttributionWrapper.mobClickHelperOnEventV3("show_dou_plus_highlight", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feed.ui.VideoShareView", "com.ss.android.ugc.aweme.feed.ui.VideoShareView$9", "lambda$run$2", "(ILjava/lang/String;Lcom/ss/android/ugc/aweme/feed/model/Aweme;)V", "0");
                }
                c19z9.d.u.animate().scaleX(1.02f).scaleY(1.02f).setDuration(150L).withEndAction(new ARunnableS380S0100000_44(c19z9, 68)).start();
            }
        }).start();
    }

    public C19Z9(C19Z4 c19z4, String str, Aweme aweme) {
        this.d = c19z4;
        this.b = str;
        this.c = aweme;
    }
}
