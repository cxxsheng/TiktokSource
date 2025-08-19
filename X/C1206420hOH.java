package X;

import android.view.View;
import android.view.ViewGroup;
import com.bytedance.ies.bullet.ui.common.DebugTagTextView;
import com.bytedance.ies.xbridge.event.EventCenter;
import com.ss.android.ugc.aweme.search.utils.SearchTool;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.Deprecated;
import kotlin.ReplaceWith;
import kotlin.jvm.internal.ALambdaS857S0100000_26;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

@Deprecated(message = "迁移Lynx", replaceWith = @ReplaceWith(expression = "AiStreamMessageAbility", imports = {}))
/* renamed from: X.0hOH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1206420hOH extends AbstractC1210300hUX {
    public static final /* synthetic */ int b = 0;

    @Override // X.AbstractC1210300hUX, X.C1IWY
    public final void onDestroy() {
        EventBusWrapper.unregister(this);
    }

    @Override // X.AbstractC1210300hUX, X.C1IWY, X.InterfaceC887500Ykz
    public final void onViewRecycled() {
        throw null;
    }

    @Override // X.AbstractC1210300hUX, X.C1IWY
    public final void RK() {
        SearchTool.LJIILJJIL(new Runnable() { // from class: X.0hOJ
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.getClass();
                throw null;
            }
        });
        if (SearchTool.LJIIJJI()) {
            SearchTool.LJII().postDelayed(new Runnable() { // from class: X.0hOI
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    View view;
                    if (this.a.LIZ().f.isAttachedToWindow() && (view = (View) C0YN2.LIZIZ(this.a.LIZ().f.getBulletContainerView(), DebugTagTextView.class)) != null) {
                        view.setVisibility(0);
                    }
                }
            }, 100L);
        }
    }

    @Override // X.AbstractC1210300hUX, X.C1IWY
    public final void Ug() {
        LIZ().f.setOnRetryClickListener(new ALambdaS857S0100000_26(this, 650));
    }

    @Override // X.AbstractC1210300hUX, X.C1IWY
    public final void onShowLoading() {
        View view;
        if (SearchTool.LJIIJJI() && (view = (View) C0YN2.LIZIZ(LIZ().f.getBulletContainerView(), DebugTagTextView.class)) != null) {
            view.setVisibility(8);
        }
        throw null;
    }

    @Override // X.AbstractC1210300hUX, X.C1IWY
    public final void onLoadFail(String str) {
        throw null;
    }

    @Override // X.AbstractC1210300hUX, X.C1IWY
    public final void Gr(ViewGroup.LayoutParams layoutParams) {
        if (layoutParams == null) {
        } else {
            throw null;
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onEvent(C1205670hN4 event) {
        Intrinsics.checkNotNullParameter(event, "event");
        throw null;
    }

    @Override // X.AbstractC1210300hUX, X.C1IWY, android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View v) {
        Intrinsics.checkNotNullParameter(v, "v");
        EventCenter.registerJsEventSubscriber("card_render_finish", null);
        EventCenter.registerJsEventSubscriber("ai_card_render_first_word", null);
        EventCenter.registerJsEventSubscriber("search_webview_resize", null);
        EventCenter.registerJsEventSubscriber("ai_card_stuck_sync", null);
        EventCenter.registerJsEventSubscriber("ai_card_render_reference", null);
    }

    @Override // X.AbstractC1210300hUX, X.C1IWY, android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View v) {
        Intrinsics.checkNotNullParameter(v, "v");
        EventCenter.unregisterJsEventSubscriber("card_render_finish", null);
        EventCenter.unregisterJsEventSubscriber("ai_card_render_first_word", null);
        EventCenter.unregisterJsEventSubscriber("search_webview_resize", null);
        EventCenter.unregisterJsEventSubscriber("ai_card_stuck_sync", null);
        EventCenter.unregisterJsEventSubscriber("ai_card_render_reference", null);
        throw null;
    }
}
