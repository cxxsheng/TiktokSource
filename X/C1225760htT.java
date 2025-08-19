package X;

import android.view.View;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.search.entrance.mainstruct.homepage.SearchEntrance;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.0htT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1225760htT extends AbstractRunnableC1225840htb {
    public CallbackRunnable _d_p;
    public int b;
    public final /* synthetic */ SearchEntrance c;
    public final /* synthetic */ C1D5G d;
    public final /* synthetic */ C1022190cb8 e;
    public final /* synthetic */ String f = "task_to_feed";

    @Override // java.lang.Runnable
    public final void run() {
        C1D5G c1d5g = this.d;
        if (c1d5g != null) {
            C1022190cb8 c1022190cb8 = this.e;
            final SearchEntrance searchEntrance = this.c;
            final String str = this.f;
            c1d5g.Cb0(c1022190cb8, new InterfaceC1005100c9Z() { // from class: X.0htP
                @Override // X.InterfaceC1005100c9Z
                public final void onDismiss() {
                    searchEntrance.v = false;
                }

                @Override // X.InterfaceC1005100c9Z
                public final void LIZ() {
                    searchEntrance.px0(new C1221070hlu(), false, false, false);
                    searchEntrance.getClass();
                    SearchEntrance.LJJJLZIJ();
                }

                @Override // X.InterfaceC1005100c9Z
                public final void onShow() {
                    searchEntrance.v = true;
                    EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                    eventMapBuilderNewBuilder.appendParam("pop_name", "search_redpack");
                    eventMapBuilderNewBuilder.appendParam("show_way", str);
                    TrackerAttributionWrapper.mobClickHelperOnEventV3("lite_popup_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.search.entrance.mainstruct.homepage.SearchEntrance", "com.ss.android.ugc.aweme.search.entrance.mainstruct.homepage.SearchEntrance$showSearchTaskTipsDouyin$1$run$1", "onShow", "()V", "0");
                }

                @Override // X.InterfaceC1005100c9Z
                public final void onFail(String failMessage) {
                    Intrinsics.checkNotNullParameter(failMessage, "failMessage");
                    if (this.b < 4) {
                        View viewLJJIJIL = searchEntrance.LJJIJIL();
                        if (viewLJJIJIL != null) {
                            C1225760htT c1225760htT = this;
                            c1225760htT.getClass();
                            TimonTransmit.android_view_View_postDelayed(viewLJJIJIL, c1225760htT, 100L);
                        }
                        this.b++;
                    }
                }
            });
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1225760htT(final SearchEntrance searchEntrance, C1D5G c1d5g, C1022190cb8 c1022190cb8) {
        new Runnable() { // from class: X.0htb
            public CallbackRunnable _d_p;
        };
        this.c = searchEntrance;
        this.d = c1d5g;
        this.e = c1022190cb8;
    }
}
