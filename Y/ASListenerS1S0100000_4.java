package Y;

import X.C1298460jmj;
import X.C2397109Ks;
import X.C2397209Kt;
import X.C2397409Kv;
import X.C2397509Kw;
import X.C2397609Kx;
import android.util.TypedValue;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.lvideo.theater.LVTheaterPageFragmentV2;
import com.ss.android.ugc.aweme.lvideo.theater.dynamic.presenter.TheaterDynamicPageListLoadPresenter;
import com.ss.android.ugc.aweme.lvideo.theater.newui.presenter.TheaterPageListLoadPresenter;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.teen.recommendfeed.fetchfeed.model.TeenRecommendAuthorAndWorks;
import com.ss.android.ugc.aweme.teen.recommendfeed.fetchfeed.model.TeenRecommendAuthorVideo;
import com.ss.android.ugc.aweme.teen.recommendfeed.ui.viewholder.TeenRecommendAuthorHolder;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.math.MathKt__MathJVMKt;
import t.TimonTransmit;

/* loaded from: classes45.dex */
public class ASListenerS1S0100000_4 extends RecyclerView.OnScrollListener {
    public final int $t;
    public Object l0;

    @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
    public final void onScrollStateChanged(RecyclerView recyclerView, int i) {
        switch (this.$t) {
            case 3:
                onScrollStateChanged$0(this, recyclerView, i);
                break;
            case 4:
                onScrollStateChanged$1(this, recyclerView, i);
                break;
            default:
                super.onScrollStateChanged(recyclerView, i);
                break;
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
    public final void onScrolled(RecyclerView recyclerView, int i, int i2) {
        switch (this.$t) {
            case 0:
                onScrolled$0(this, recyclerView, i, i2);
                break;
            case 1:
                onScrolled$1(this, recyclerView, i, i2);
                break;
            case 2:
                onScrolled$2(this, recyclerView, i, i2);
                break;
            default:
                super.onScrolled(recyclerView, i, i2);
                break;
        }
    }

    public ASListenerS1S0100000_4(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }

    public static final void onScrollStateChanged$0(ASListenerS1S0100000_4 aSListenerS1S0100000_4, RecyclerView recyclerView, int i) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrollStateChanged(recyclerView, i);
        Ref.IntRef intRef = (Ref.IntRef) aSListenerS1S0100000_4.l0;
        if (intRef.element == 0 && i == 1) {
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("enter_from", "homepage_pad_game");
            TrackerAttributionWrapper.mobClickHelperOnEventV3("slide_skylight", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.pad_impl.channel.game.skylight.mob.PadGameSkyLightMobHelper", "com.ss.android.ugc.aweme.pad_impl.channel.game.skylight.mob.PadGameSkyLightMobHelper", "mobSkyLightSlide", "()V", "0");
            ((Ref.IntRef) aSListenerS1S0100000_4.l0).element = i;
            return;
        }
        if (i != 0) {
            return;
        }
        intRef.element = i;
    }

    public static final void onScrollStateChanged$1(ASListenerS1S0100000_4 aSListenerS1S0100000_4, RecyclerView recyclerView, int i) {
        int size;
        int width;
        String uid;
        User author;
        TeenRecommendAuthorAndWorks teenRecommendAuthorAndWorks;
        Function2<? super TeenRecommendAuthorAndWorks, ? super Boolean, Unit> function2;
        ArrayList<TeenRecommendAuthorVideo> videoList;
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrollStateChanged(recyclerView, i);
        if (i != 0) {
            if (i == 1) {
                ((TeenRecommendAuthorHolder) aSListenerS1S0100000_4.l0).o = true;
                return;
            }
            return;
        }
        final int iK2 = ((TeenRecommendAuthorHolder) aSListenerS1S0100000_4.l0).k2();
        TeenRecommendAuthorHolder teenRecommendAuthorHolder = (TeenRecommendAuthorHolder) aSListenerS1S0100000_4.l0;
        TeenRecommendAuthorAndWorks teenRecommendAuthorAndWorks2 = teenRecommendAuthorHolder.j;
        if (teenRecommendAuthorAndWorks2 != null && (videoList = teenRecommendAuthorAndWorks2.getVideoList()) != null) {
            size = videoList.size();
        } else {
            size = 1;
        }
        int i2 = ((size - 1) * teenRecommendAuthorHolder.k) + teenRecommendAuthorHolder.l + teenRecommendAuthorHolder.f13001m;
        if (teenRecommendAuthorHolder.itemView.getWidth() <= 0) {
            width = teenRecommendAuthorHolder.n;
        } else {
            width = teenRecommendAuthorHolder.itemView.getWidth();
        }
        final int i3 = i2 - width;
        if (i3 < 0) {
            i3 = 0;
        }
        TeenRecommendAuthorHolder teenRecommendAuthorHolder2 = (TeenRecommendAuthorHolder) aSListenerS1S0100000_4.l0;
        if (iK2 > (teenRecommendAuthorHolder2.k / 2) + i3 && (teenRecommendAuthorAndWorks = teenRecommendAuthorHolder2.j) != null && (function2 = teenRecommendAuthorHolder2.a) != null) {
            function2.invoke(teenRecommendAuthorAndWorks, Boolean.TRUE);
        }
        if (iK2 > i3) {
            final TeenRecommendAuthorHolder teenRecommendAuthorHolder3 = (TeenRecommendAuthorHolder) aSListenerS1S0100000_4.l0;
            TimonTransmit.android_view_View_post(teenRecommendAuthorHolder3.itemView, new Runnable() { // from class: X.08jf
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    teenRecommendAuthorHolder3.h.smoothScrollBy(-(iK2 - i3), 0);
                }
            });
        }
        if (iK2 < i3) {
            i3 = iK2;
        }
        TeenRecommendAuthorAndWorks teenRecommendAuthorAndWorks3 = ((TeenRecommendAuthorHolder) aSListenerS1S0100000_4.l0).j;
        if (teenRecommendAuthorAndWorks3 != null) {
            teenRecommendAuthorAndWorks3.setTargetScrollDx(i3);
        }
        ((TeenRecommendAuthorHolder) aSListenerS1S0100000_4.l0).j2(iK2);
        TeenRecommendAuthorHolder teenRecommendAuthorHolder4 = (TeenRecommendAuthorHolder) aSListenerS1S0100000_4.l0;
        if (!teenRecommendAuthorHolder4.o) {
            return;
        }
        teenRecommendAuthorHolder4.o = false;
        C1298460jmj c1298460jmj = C1298460jmj.LIZ;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", "homepage_follow");
        TeenRecommendAuthorAndWorks teenRecommendAuthorAndWorks4 = ((TeenRecommendAuthorHolder) aSListenerS1S0100000_4.l0).j;
        if (teenRecommendAuthorAndWorks4 != null && (author = teenRecommendAuthorAndWorks4.getAuthor()) != null) {
            uid = author.getUid();
        } else {
            uid = null;
        }
        eventMapBuilderNewBuilder.appendParam("author_id", uid);
        Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
        Intrinsics.checkNotNullExpressionValue(mapBuilder, "builder(...)");
        c1298460jmj.onEvent("teen_recom_author_video_scroll", mapBuilder);
    }

    public static final void onScrolled$1(ASListenerS1S0100000_4 aSListenerS1S0100000_4, RecyclerView recyclerView, int i, int i2) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrolled(recyclerView, i, i2);
        if (i2 > 0) {
            C2397509Kw c2397509KwLLJL = ((TheaterDynamicPageListLoadPresenter) aSListenerS1S0100000_4.l0).LLJL();
            C2397209Kt direction = C2397209Kt.LIZ;
            c2397509KwLLJL.getClass();
            Intrinsics.checkNotNullParameter(direction, "direction");
            C2397609Kx c2397609Kx = c2397509KwLLJL.C;
            c2397609Kx.getClass();
            c2397609Kx.LIZIZ = direction;
            return;
        }
        C2397509Kw c2397509KwLLJL2 = ((TheaterDynamicPageListLoadPresenter) aSListenerS1S0100000_4.l0).LLJL();
        C2397109Ks direction2 = C2397109Ks.LIZ;
        c2397509KwLLJL2.getClass();
        Intrinsics.checkNotNullParameter(direction2, "direction");
        C2397609Kx c2397609Kx2 = c2397509KwLLJL2.C;
        c2397609Kx2.getClass();
        c2397609Kx2.LIZIZ = direction2;
    }

    public static final void onScrolled$2(ASListenerS1S0100000_4 aSListenerS1S0100000_4, RecyclerView recyclerView, int i, int i2) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrolled(recyclerView, i, i2);
        if (i2 > 0) {
            C2397409Kv c2397409KvLLJL = ((TheaterPageListLoadPresenter) aSListenerS1S0100000_4.l0).LLJL();
            C2397209Kt direction = C2397209Kt.LIZ;
            c2397409KvLLJL.getClass();
            Intrinsics.checkNotNullParameter(direction, "direction");
            C2397609Kx c2397609Kx = c2397409KvLLJL.B;
            c2397609Kx.getClass();
            c2397609Kx.LIZIZ = direction;
            return;
        }
        C2397409Kv c2397409KvLLJL2 = ((TheaterPageListLoadPresenter) aSListenerS1S0100000_4.l0).LLJL();
        C2397109Ks direction2 = C2397109Ks.LIZ;
        c2397409KvLLJL2.getClass();
        Intrinsics.checkNotNullParameter(direction2, "direction");
        C2397609Kx c2397609Kx2 = c2397409KvLLJL2.B;
        c2397609Kx2.getClass();
        c2397609Kx2.LIZIZ = direction2;
    }

    public static final void onScrolled$0(ASListenerS1S0100000_4 aSListenerS1S0100000_4, RecyclerView recyclerView, int i, int i2) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrolled(recyclerView, i, i2);
        LVTheaterPageFragmentV2 lVTheaterPageFragmentV2 = (LVTheaterPageFragmentV2) aSListenerS1S0100000_4.l0;
        lVTheaterPageFragmentV2.D = lVTheaterPageFragmentV2.D - i2;
        float f = 300;
        if ((-(r1 + lVTheaterPageFragmentV2.E)) / (MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())) * 1.0f) < 1.0f) {
            View view_$_findCachedViewById = ((LVTheaterPageFragmentV2) aSListenerS1S0100000_4.l0)._$_findCachedViewById(R.id._0m1_res_0x7f0aad71);
            LVTheaterPageFragmentV2 lVTheaterPageFragmentV22 = (LVTheaterPageFragmentV2) aSListenerS1S0100000_4.l0;
            view_$_findCachedViewById.setAlpha((-(lVTheaterPageFragmentV22.D + lVTheaterPageFragmentV22.E)) / (MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())) * 1.0f));
        }
        LVTheaterPageFragmentV2 lVTheaterPageFragmentV23 = (LVTheaterPageFragmentV2) aSListenerS1S0100000_4.l0;
        if (lVTheaterPageFragmentV23.D + lVTheaterPageFragmentV23.E > (-lVTheaterPageFragmentV23._$_findCachedViewById(R.id.yhb).getHeight())) {
            View view_$_findCachedViewById2 = ((LVTheaterPageFragmentV2) aSListenerS1S0100000_4.l0)._$_findCachedViewById(R.id.yhb);
            LVTheaterPageFragmentV2 lVTheaterPageFragmentV24 = (LVTheaterPageFragmentV2) aSListenerS1S0100000_4.l0;
            view_$_findCachedViewById2.setTranslationY((lVTheaterPageFragmentV24.D + lVTheaterPageFragmentV24.E) * 1.0f);
        }
    }
}
