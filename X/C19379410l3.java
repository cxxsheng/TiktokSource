package X;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.10l3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19379410l3 implements InterfaceC1334190kiM {
    public C19379310l2 LIZ;
    public final C19379510l4 LIZIZ = new C19379510l4();
    public boolean LIZJ;
    public boolean LIZLLL;
    public boolean LJ;

    @Override // X.InterfaceC1334190kiM
    public final TextView LIZIZ(View emptyView) {
        Intrinsics.checkNotNullParameter(emptyView, "emptyView");
        return null;
    }

    @Override // X.InterfaceC1334190kiM
    public final Integer LIZJ() {
        return null;
    }

    public final void LIZLLL() {
        String str;
        C19379310l2 c19379310l2 = this.LIZ;
        if (c19379310l2 == null) {
            return;
        }
        c19379310l2.setContext(this.LIZIZ);
        c19379310l2.LIZJ(this.LIZJ);
        c19379310l2.LJ(this.LIZLLL);
        if (this.LIZJ && !this.LJ) {
            this.LJ = true;
            EventMapBuilder builder = EventMapBuilder.newBuilder();
            Intrinsics.checkNotNull(builder);
            Intrinsics.checkNotNullParameter(builder, "builder");
            if (C19362310iI.LIZIZ.LJIIIIZZ()) {
                str = "joined_group";
            } else {
                str = "no_join_group";
            }
            builder.appendParam("status", str);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("story_add_friend_btn_show", builder.builder(), "com.ss.android.ugc.aweme.storytab.ui.other.StoryTabLoadMoreViewManager", "com.ss.android.ugc.aweme.storytab.ui.other.StoryTabLoadMoreViewManager", "mobMateGuideShow", "()V", "0");
        }
    }

    @Override // X.InterfaceC1334190kiM
    public final View LIZ(ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        Context context = parent.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        C19379310l2 c19379310l2 = new C19379310l2(context);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(c19379310l2, new ViewGroup.LayoutParams(-1, -2));
        this.LIZ = c19379310l2;
        LIZLLL();
        return c19379310l2;
    }
}
