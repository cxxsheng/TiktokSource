package X;

import android.animation.ObjectAnimator;
import android.content.Intent;
import android.view.View;
import android.widget.ScrollView;
import com.bytedance.ies.dmt.ui.common.views.CommonItemView;
import com.bytedance.ies.uikit.base.AbsActivity;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.base.utils.ScreenUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.1CxU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2251411CxU implements C0W6E {
    public static final C2251411CxU LIZ = new C2251411CxU();

    @JvmStatic
    public static final View LIZ(View view, Intent intent) {
        String stringExtra;
        ALog.i("HighLightItemView", "getHighlightItemView called01");
        if (intent == null) {
            return null;
        }
        ALog.i("HighLightItemView", "getHighlightItemView called02");
        if (view == null || (stringExtra = intent.getStringExtra("highlight_id")) == null) {
            return null;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getHighlightItemView ");
        sb.append(stringExtra);
        ALog.i("HighLightItemView", StringBuilderCache.release(sb));
        return view.findViewWithTag(stringExtra);
    }

    @JvmStatic
    public static final void LIZIZ(final ScrollView parentScrollView, final CommonItemView itemView, final AbsActivity container) {
        Intrinsics.checkNotNullParameter(container, "container");
        Intrinsics.checkNotNullParameter(parentScrollView, "parentScrollView");
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("mutualViewItemHighlight visibility=");
        sb.append(itemView.getVisibility());
        ALog.i("HighLightItemView", StringBuilderCache.release(sb));
        if (itemView.getVisibility() == 8) {
            return;
        }
        TimonTransmit.android_view_View_post(parentScrollView, new Runnable() { // from class: X.1CxP
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                int screenHeight = ScreenUtils.getScreenHeight();
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("mutualViewItemHighlight parentScrollView scroll isViewValid=");
                sb2.append(container.isViewValid());
                sb2.append(" itemTop=");
                sb2.append(itemView.getTop());
                sb2.append(" screenHeight=");
                sb2.append(screenHeight);
                ALog.i("HighLightItemView", StringBuilderCache.release(sb2));
                if (container.isViewValid() && itemView.getTop() >= screenHeight * 0.5d) {
                    ObjectAnimator objectAnimatorOfInt = ObjectAnimator.ofInt(parentScrollView, "scrollY", itemView.getTop());
                    objectAnimatorOfInt.setDuration(320L);
                    objectAnimatorOfInt.start();
                }
            }
        });
        if (C19512111Fk.LIZIZ.getPostCacheSerialType().isStaggerLayoutSupported()) {
            TimonTransmit.android_view_View_postDelayed(itemView, new RunnableC2238041Cbv(itemView, container), 320L);
            TimonTransmit.android_view_View_postDelayed(itemView, new RunnableC2238051Cbw(itemView, container), 720L);
        } else {
            TimonTransmit.android_view_View_postDelayed(itemView, new RunnableC2251391CxS(itemView, container), 320L);
            TimonTransmit.android_view_View_postDelayed(itemView, new RunnableC2251401CxT(itemView, container), 1820L);
        }
    }
}
