package X;

import Y.AObjectS155S0100000_17;
import android.graphics.Bitmap;
import android.os.Handler;
import android.view.View;
import androidx.core.view.ViewCompat;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.services.apm.api.EnsureManager;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.commercialize.util.HSBUtils;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.adapter.IFeedPlayerView;
import com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS490S0200000_17;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0tX2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1673130tX2 {
    public C1673220tXB LIZ;
    public WeakReference<Handler> LIZIZ;
    public boolean LIZJ;
    public Long LJ;
    public String LJFF;
    public final AObjectS155S0100000_17 LIZLLL = new AObjectS155S0100000_17(this, 0);
    public final List<Pair<String, String>> LJI = new ArrayList();
    public final List<Pair<Long, Pair<String, String>>> LJII = new ArrayList();

    public final void LIZJ() {
        C1673830tYA<Boolean> c1673830tYA;
        Handler handler;
        this.LIZJ = false;
        WeakReference<Handler> weakReference = this.LIZIZ;
        if (weakReference != null && (handler = weakReference.get()) != null) {
            QmiHandler.removeCallbacksAndMessages2(handler, null);
        }
        WeakReference<Handler> weakReference2 = this.LIZIZ;
        if (weakReference2 != null) {
            weakReference2.clear();
        }
        C1673220tXB c1673220tXB = this.LIZ;
        if (c1673220tXB != null && (c1673830tYA = c1673220tXB.c) != null) {
            c1673830tYA.removeObserver(this.LIZLLL);
        }
        Lazy lazy = HSBUtils.LIZ;
        Bitmap bitmapLJ = HSBUtils.LJ();
        if (bitmapLJ != null) {
            bitmapLJ.recycle();
        }
        Bitmap bitmapLIZJ = HSBUtils.LIZJ();
        if (bitmapLIZJ != null) {
            bitmapLIZJ.recycle();
        }
        HSBUtils.LJII = null;
        HSBUtils.LJI = null;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", this.LJFF);
        eventMapBuilderNewBuilder.appendParam("creative_id", this.LJ);
        eventMapBuilderNewBuilder.appendParam("change_count", ((ArrayList) this.LJI).size());
        eventMapBuilderNewBuilder.appendParam("clicked_count", ((ArrayList) this.LJII).size());
        eventMapBuilderNewBuilder.appendParam("change_colors", this.LJI);
        eventMapBuilderNewBuilder.appendParam("clicked_colors", this.LJII);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("dynamic_change_color", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.commercialize.util.ChangeColorTaskManager", "com.ss.android.ugc.aweme.commercialize.util.ChangeColorTaskManager", "logColor", "()V", "0");
        this.LJ = null;
        ((ArrayList) this.LJI).clear();
        ((ArrayList) this.LJII).clear();
    }

    public static final String LIZ(Integer num) {
        if (num != null) {
            num.intValue();
            String str = String.format("#%06X", Arrays.copyOf(new Object[]{Integer.valueOf(num.intValue() & ViewCompat.MEASURED_SIZE_MASK)}, 1));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            return str;
        }
        return null;
    }

    public final void LIZIZ(final C146D c146d, final long j, final Function1<? super Pair<Integer, Integer>, Unit> function1) {
        Long creativeId;
        AwemeRawAd awemeRawAdLIZIZ;
        C1673220tXB c1673220tXB;
        C1673830tYA<Boolean> c1673830tYA;
        if (this.LIZJ) {
            return;
        }
        this.LIZJ = true;
        if (c146d == null) {
            function1.invoke(null);
            EnsureManager.ensureNotReachHere("ChangeColorTaskManager start provider is null");
            return;
        }
        Fragment fragment = c146d.getFragment();
        if (fragment != null) {
            ViewModelProvider viewModelProviderLIZ = C951690alQ.LIZ(fragment, null, true);
            if (viewModelProviderLIZ != null) {
                c1673220tXB = (C1673220tXB) viewModelProviderLIZ.get(C1673220tXB.class);
            } else {
                c1673220tXB = null;
            }
            this.LIZ = c1673220tXB;
            if (c1673220tXB != null && (c1673830tYA = c1673220tXB.c) != null) {
                c1673830tYA.observe(fragment, this.LIZLLL, false);
            }
        }
        Aweme aweme = c146d.getAweme();
        if (aweme != null && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme)) != null) {
            creativeId = awemeRawAdLIZIZ.getCreativeId();
        } else {
            creativeId = null;
        }
        this.LJ = creativeId;
        this.LJFF = c146d.getEventType();
        Handler handlerLJIIIIZZ = c146d.LJIIIIZZ(0, null);
        this.LIZIZ = new WeakReference<>(handlerLJIIIIZZ);
        handlerLJIIIIZZ.post(new Runnable() { // from class: X.0tX3
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                Handler handler;
                Object objLIZIZ;
                IFeedViewHolder iFeedViewHolder;
                IFeedPlayerView feedPlayerView;
                this.a.getClass();
                if (C13E4.LJ()) {
                    C1673130tX2 c1673130tX2 = this.a;
                    C146D c146d2 = c146d;
                    Function1<Pair<Integer, Integer>, Unit> function12 = function1;
                    c1673130tX2.getClass();
                    View videoView = null;
                    if (c146d2 != null) {
                        objLIZIZ = c146d2.LIZIZ();
                    } else {
                        objLIZIZ = null;
                    }
                    if ((objLIZIZ instanceof IFeedViewHolder) && (iFeedViewHolder = (IFeedViewHolder) objLIZIZ) != null && (feedPlayerView = iFeedViewHolder.getFeedPlayerView()) != null) {
                        videoView = feedPlayerView.getVideoView();
                    }
                    Lazy lazy = HSBUtils.LIZ;
                    HSBUtils.LIZLLL(videoView, new ALambdaS490S0200000_17((Function1) function12, (Function1<? super Pair<Integer, Integer>, Unit>) c1673130tX2, (C1673130tX2) 6));
                }
                WeakReference<Handler> weakReference = this.a.LIZIZ;
                if (weakReference != null && (handler = weakReference.get()) != null) {
                    handler.postDelayed(this, j);
                }
            }
        });
    }
}
