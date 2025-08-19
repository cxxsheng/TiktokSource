package X;

import Y.ARunnableS344S0100000_6;
import android.content.res.Resources;
import android.view.View;
import android.view.ViewPropertyAnimator;
import android.widget.TextSwitcher;
import android.widget.TextView;
import com.bytedance.keva.Keva;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.older_guide.OlderGuideManager;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Calendar;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import t.TimonTransmit;

/* renamed from: X.0e2N, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public class C1077520e2N extends AbstractC1321470kNq<String> {
    public final /* synthetic */ C1077430e2E a;

    public C1077520e2N(C1077430e2E c1077430e2E) {
        this.a = c1077430e2E;
    }

    @Override // X.AbstractC1321470kNq
    public final void LIZ(String str) {
        final String str2 = str;
        TimonTransmit.android_view_View_post(this.a.c, new Runnable() { // from class: X.0e2M
            /* JADX WARN: Type inference failed for: r0v28, types: [T, X.0865] */
            /* JADX WARN: Type inference failed for: r2v6, types: [X.086e] */
            @Override // java.lang.Runnable
            public final void run() throws Resources.NotFoundException {
                VideoItemParams videoItemParams;
                C1077520e2N c1077520e2N = this.a;
                String str3 = str2;
                C1077430e2E c1077430e2E = c1077520e2N.a;
                Boolean value = c1077430e2E.A.d.getValue();
                Boolean value2 = c1077430e2E.A.c.getValue();
                Aweme aweme = c1077430e2E.h;
                if (aweme != null && str3 != null && str3.equals(aweme.getAid())) {
                    if (value == null || !value.booleanValue()) {
                        if ((value2 == null || !value2.booleanValue()) && (videoItemParams = c1077430e2E.g) != null) {
                            OlderGuideManager olderGuideManager = OlderGuideManager.LIZ;
                            int iLJIJ = videoItemParams.LJIJ();
                            olderGuideManager.getClass();
                            OlderGuideManager.LJFF = Integer.valueOf(iLJIJ);
                            Keva repo = Keva.getRepo(OlderGuideManager.LJII(true));
                            int i = Calendar.getInstance().get(5);
                            if (repo.getInt("LAST_SHOW_SPIN_DATE", i) == i) {
                                repo.storeInt("LAST_SHOW_SPIN_DATE", i);
                                repo.storeInt("LAST_SHOW_SPIN_COUNT", repo.getInt("LAST_SHOW_SPIN_COUNT", 0) + 1);
                            } else {
                                repo.storeInt("LAST_SHOW_SPIN_DATE", i);
                                repo.storeInt("LAST_SHOW_SPIN_COUNT", 0);
                            }
                            EventMapBuilder eventMapBuilder = new EventMapBuilder();
                            eventMapBuilder.appendParam("enter_from", c1077430e2E.i);
                            eventMapBuilder.appendParam("type", "A");
                            TrackerAttributionWrapper.mobClickHelperOnEventV3("comment_reverse_show", eventMapBuilder.builder(), "com.ss.android.ugc.aweme.feed.quick.presenter.FeedCommentPresenter", "com.ss.android.ugc.aweme.feed.quick.presenter.FeedCommentPresenter", "startSpinAnim", "(Ljava/lang/String;)V", "0");
                            c1077430e2E.A.c.setValue(Boolean.TRUE);
                            if (c1077430e2E.C > 0) {
                                final TextSwitcher textSwitcher = (TextSwitcher) c1077430e2E.b.LJIIJ(R.id.d_k).LJJIJIL();
                                if (textSwitcher.getChildCount() == 0) {
                                    c1077430e2E.LJJJZ(textSwitcher);
                                }
                                final String string = c1077430e2E.z.getResources().getString(R.string.__res_0x7f111617);
                                textSwitcher.setText(string);
                                TimonTransmit.android_view_View_postDelayed(c1077430e2E.c, new Runnable() { // from class: X.0BOZ
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        TextSwitcher textSwitcher2 = textSwitcher;
                                        if (((TextView) textSwitcher2.getCurrentView()).getText().equals(string)) {
                                            textSwitcher2.showNext();
                                        }
                                    }
                                }, 5400L);
                                TimonTransmit.android_view_View_postDelayed(c1077430e2E.c, new ARunnableS344S0100000_6(textSwitcher, 20), 6000L);
                            }
                            C1077500e2L c1077500e2L = C1077500e2L.LIZ;
                            View icon = c1077430e2E.b.LJIIJ(R.id.d_j_res_0x7f0a2055).LJJIJIL();
                            c1077500e2L.getClass();
                            Intrinsics.checkNotNullParameter(icon, "icon");
                            if (!icon.hasTransientState()) {
                                final ViewPropertyAnimator duration = icon.animate().setInterpolator(C1077500e2L.LIZLLL).setDuration(500L);
                                Intrinsics.checkNotNullExpressionValue(duration, "setDuration(...)");
                                final Ref.ObjectRef objectRef = new Ref.ObjectRef();
                                final Ref.IntRef intRef = new Ref.IntRef();
                                final ?? r2 = new Runnable() { // from class: X.086e
                                    public CallbackRunnable _d_p;

                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        ViewPropertyAnimator viewPropertyAnimatorScaleY = duration.scaleX(0.94f).scaleY(0.94f);
                                        final Ref.ObjectRef<Runnable> objectRef2 = objectRef;
                                        viewPropertyAnimatorScaleY.withEndAction(new Runnable() { // from class: X.01bj
                                            public CallbackRunnable _d_p;

                                            @Override // java.lang.Runnable
                                            public final void run() {
                                                Runnable runnable = objectRef2.element;
                                                Intrinsics.checkNotNull(runnable);
                                                runnable.run();
                                            }
                                        }).start();
                                    }
                                };
                                objectRef.element = new Runnable() { // from class: X.0865
                                    public CallbackRunnable _d_p;

                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        ViewPropertyAnimator viewPropertyAnimatorScaleY = duration.scaleX(1.08f).scaleY(1.08f);
                                        final Ref.IntRef intRef2 = intRef;
                                        final Runnable runnable = r2;
                                        final ViewPropertyAnimator viewPropertyAnimator = duration;
                                        viewPropertyAnimatorScaleY.withEndAction(new Runnable() { // from class: X.0864
                                            public CallbackRunnable _d_p;

                                            @Override // java.lang.Runnable
                                            public final void run() {
                                                Ref.IntRef intRef3 = intRef2;
                                                int i2 = intRef3.element + 1;
                                                intRef3.element = i2;
                                                if (i2 < 5) {
                                                    runnable.run();
                                                } else {
                                                    viewPropertyAnimator.scaleX(1.0f).scaleY(1.0f).start();
                                                }
                                            }
                                        }).start();
                                    }
                                };
                                duration.scaleX(1.08f).scaleY(1.08f).withEndAction(new Runnable() { // from class: X.0867
                                    public CallbackRunnable _d_p;

                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        r2.run();
                                    }
                                }).start();
                            }
                            c1077430e2E.LJJL("spin start icon scale anim");
                        }
                    }
                }
            }
        });
    }
}
