package X;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.android.ug.Log;
import com.ss.android.ugc.aweme.common.widget.VerticalViewPager;
import com.ss.android.ugc.aweme.detail.ultra.component.base.lifecycle.LifecycleOwnerType;
import com.ss.android.ugc.aweme.feed.event.DeleteAwemeEvent;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.o.c2feed.core.utils.C2VariableStore;
import com.ss.android.ugc.aweme.o.c2feed.core.utils.FixSizeExpirationLinkedList;
import kotlin.jvm.internal.ALambdaS950S0100000_13;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;

/* renamed from: X.0LhY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C554130LhY extends C0LOB implements InterfaceC551290Lcy {
    public boolean b;
    public final C554120LhX c = new InterfaceC21624819dL() { // from class: X.0LhX
        @Override // X.InterfaceC21624819dL
        public final void LIZ(Float f, Float f2, Integer num) {
            Integer numValueOf;
            if (this.LIZ.LJIILL().Iw().LJIJJLI() == 0 && num != null) {
                if (num.intValue() == 1 || num.intValue() == 2) {
                    VerticalViewPager verticalViewPagerLJIL = this.LIZ.LJIILL().kV().LJIL();
                    if (verticalViewPagerLJIL != null) {
                        numValueOf = Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(verticalViewPagerLJIL));
                    } else {
                        numValueOf = null;
                    }
                    if (C0G0D.LJI(numValueOf) > 5) {
                        this.LIZ.b = false;
                    }
                    VerticalViewPager verticalViewPagerLJIL2 = this.LIZ.LJIILL().kV().LJIL();
                    if (verticalViewPagerLJIL2 != null) {
                        verticalViewPagerLJIL2.LJJIJIIJIL(this);
                    }
                }
            }
        }
    };

    @Override // X.C0LOB
    public final boolean LJIILJJIL() {
        return true;
    }

    @Override // X.InterfaceC551290Lcy
    public final void setUserVisibleHint(boolean z) {
    }

    @Override // X.InterfaceC551290Lcy
    public final void onDestroyView() {
        this.b = false;
        VerticalViewPager verticalViewPagerLJIL = LJIILL().kV().LJIL();
        if (verticalViewPagerLJIL != null) {
            verticalViewPagerLJIL.LJIIIIZZ(this.c);
        }
    }

    @Override // X.C0LOB
    public final void LJIIZILJ() {
        Object objLIZ = LJIILL().getConfig().LIZ("has_cache");
        if (!(objLIZ instanceof Boolean)) {
            objLIZ = null;
        }
        boolean zAreEqual = Intrinsics.areEqual(objLIZ, Boolean.TRUE);
        this.b = zAreEqual;
        if (zAreEqual) {
            LJIILL().Fu0().LJJI(new ALambdaS950S0100000_13(this, 14));
            VerticalViewPager verticalViewPagerLJIL = LJIILL().kV().LJIL();
            if (verticalViewPagerLJIL != null) {
                verticalViewPagerLJIL.LJIIIIZZ(this.c);
            }
        }
    }

    @Override // X.InterfaceC551290Lcy
    public final void LIZ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // X.InterfaceC551500LdJ
    public final void LIZJ(LifecycleOwnerType type) {
        Intrinsics.checkNotNullParameter(type, "type");
    }

    @Override // X.InterfaceC551500LdJ
    public final void LJ(LifecycleOwnerType type) {
        Intrinsics.checkNotNullParameter(type, "type");
    }

    @Override // X.InterfaceC551500LdJ
    public final void LJI(LifecycleOwnerType type) {
        Intrinsics.checkNotNullParameter(type, "type");
    }

    @Override // X.InterfaceC551500LdJ
    public final void LJIIIIZZ(LifecycleOwnerType type) {
        Intrinsics.checkNotNullParameter(type, "type");
    }

    @Override // X.InterfaceC551500LdJ
    public final void LJIIIZ(LifecycleOwnerType type) {
        Intrinsics.checkNotNullParameter(type, "type");
    }

    @Override // X.InterfaceC551500LdJ
    public final void LJIIL(LifecycleOwnerType type) {
        Intrinsics.checkNotNullParameter(type, "type");
    }

    @Subscribe
    public final void onAwemeDeleteEvent(DeleteAwemeEvent event) {
        Aweme aweme;
        String aid;
        String strLJFF;
        Intrinsics.checkNotNullParameter(event, "event");
        Log.d("zhang-debug", "dislike");
        if (Intrinsics.areEqual(C549580LaD.LIZ(LJIILL()), event.LIZIZ) && (aweme = event.LIZ) != null && (aid = aweme.getAid()) != null) {
            C2VariableStore.INSTANCE.getClass();
            FixSizeExpirationLinkedList fixSizeExpirationLinkedListLJIILJJIL = C2VariableStore.LJIILJJIL("homepage_square");
            Aweme aweme2 = event.LIZ;
            if (aweme2 != null) {
                strLJFF = C1671410tUG.LJFF(aweme2);
            } else {
                strLJFF = null;
            }
            fixSizeExpirationLinkedListLJIILJJIL.add((FixSizeExpirationLinkedList) new C554140LhZ(aid, strLJFF));
        }
    }

    @Override // X.InterfaceC551290Lcy
    public final void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
    }
}
