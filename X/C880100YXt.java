package X;

import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.timon.scenecontext.SceneContextTracker;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.search.components.dynamic.SearchMediaCenter;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.SearchResultActivityStack;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import t.TimonTransmit;

/* renamed from: X.0YXt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C880100YXt extends BaseModule {
    public C0YR8 d;
    public InterfaceC891850Ys0<?> e;
    public InterfaceC884120YfX f;
    public boolean g;
    public InterfaceC887870Yla<Object> h;
    public int i = -1;
    public int j;

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule, com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule
    public final void onDetach() {
        super.onDetach();
        EventBusWrapper.unregister(this);
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule, X.C0ZHJ
    public final void onResume() {
        Fragment fragment;
        C0ZHL c0zhlB0;
        final Fragment fragment2;
        boolean zPush = SceneContextTracker.push(this, "onResume", "business");
        super.onResume();
        SceneContextTracker.pop(zPush);
        C0ZHL c0zhlB02 = B0();
        if (c0zhlB02 != null && c0zhlB02.LIZIZ != null) {
            C0ZHL c0zhlB03 = B0();
            if (c0zhlB03 != null) {
                fragment = c0zhlB03.LIZIZ;
            } else {
                fragment = null;
            }
            Intrinsics.checkNotNull(fragment);
            if (C860970XjI.LIZ(fragment) != null && (c0zhlB0 = B0()) != null && (fragment2 = c0zhlB0.LIZIZ) != null) {
                final int i = this.i;
                final boolean z = this.g;
                this.i = -1;
                this.g = false;
                if (this.j > 0) {
                    if (i <= 0) {
                        i = 1;
                    }
                } else if (i < 0) {
                    return;
                }
                C860970XjI.LIZ(fragment2);
                View view = fragment2.getView();
                if (view != null) {
                    TimonTransmit.android_view_View_post(view, new Runnable() { // from class: X.0YXu
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            if (fragment2.getActivity() != null && !fragment2.isDetached()) {
                                FragmentActivity activity = fragment2.getActivity();
                                if (activity != null && activity.isFinishing()) {
                                    return;
                                }
                                C880100YXt c880100YXt = this;
                                int i2 = i;
                                boolean z2 = z;
                                if (c880100YXt.f == null) {
                                    return;
                                }
                                int iLJFF = SearchMediaCenter.LJFF(i2) + c880100YXt.j;
                                if (!z2) {
                                    EventBusWrapper.post(new C883320YeF(1, "tryScroll", 0));
                                    InterfaceC884120YfX interfaceC884120YfX = c880100YXt.f;
                                    if (interfaceC884120YfX != null) {
                                        interfaceC884120YfX.scrollToPositionWithOffset(i2, iLJFF);
                                    }
                                    EventBusWrapper.post(new C883320YeF(3, "tryScroll", i2));
                                    StringBuilder sb = StringBuilderCache.get();
                                    sb.append("tryScroll success! position: ");
                                    sb.append(i2);
                                    sb.append("    offset: ");
                                    sb.append(iLJFF);
                                    C1181120gjT.LIZLLL("VSVideoEvent", StringBuilderCache.release(sb));
                                    return;
                                }
                                EventBusWrapper.post(new C883320YeF(3, "tryScrollToAnchor", i2));
                                StringBuilder sb2 = StringBuilderCache.get();
                                sb2.append("tryScrollToAnchor: isSameAweme, position=");
                                sb2.append(i2);
                                sb2.append(", offset=");
                                sb2.append(iLJFF);
                                C1181120gjT.LIZ("VSVideoEvent", StringBuilderCache.release(sb2));
                            }
                        }
                    });
                }
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule, com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule
    public final void u(C0ZHL moduleContext) {
        Intrinsics.checkNotNullParameter(moduleContext, "moduleContext");
        super.u(moduleContext);
        EventBusWrapper.register(this);
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule, com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule
    public final void LLLLLLLZIL(C0ZHL moduleContext) {
        Object obj;
        Object next;
        C0YR8 c0yr8LLJJIJIIJIL;
        InterfaceC884120YfX interfaceC884120YfXLJJLIIIJJIZ;
        Object next2;
        Intrinsics.checkNotNullParameter(moduleContext, "moduleContext");
        super.LLLLLLLZIL(moduleContext);
        Iterator<T> it = moduleContext.LIZLLL.LIZIZ().iterator();
        while (true) {
            obj = null;
            if (it.hasNext()) {
                next = it.next();
                if (next == null || (next instanceof InterfaceC891850Ys0)) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        if (!(next instanceof InterfaceC891850Ys0)) {
            next = null;
        }
        InterfaceC891850Ys0<?> interfaceC891850Ys0 = (InterfaceC891850Ys0) next;
        this.e = interfaceC891850Ys0;
        if (interfaceC891850Ys0 != null) {
            c0yr8LLJJIJIIJIL = interfaceC891850Ys0.LLJJIJIIJIL();
        } else {
            c0yr8LLJJIJIIJIL = null;
        }
        this.d = c0yr8LLJJIJIIJIL;
        InterfaceC891850Ys0<?> interfaceC891850Ys02 = this.e;
        if (interfaceC891850Ys02 != null) {
            interfaceC884120YfXLJJLIIIJJIZ = interfaceC891850Ys02.LJJLIIIJJIZ();
        } else {
            interfaceC884120YfXLJJLIIIJJIZ = null;
        }
        this.f = interfaceC884120YfXLJJLIIIJJIZ;
        Iterator<T> it2 = moduleContext.LIZLLL.LIZIZ().iterator();
        while (true) {
            if (it2.hasNext()) {
                next2 = it2.next();
                if (next2 instanceof InterfaceC887870Yla) {
                    break;
                }
            } else {
                next2 = null;
                break;
            }
        }
        if (next2 instanceof InterfaceC887870Yla) {
            obj = next2;
        }
        this.h = (InterfaceC887870Yla) obj;
    }

    @Subscribe
    public final void onVideoEvent(C21629419e5 event) {
        Fragment fragment;
        InterfaceC884120YfX interfaceC884120YfX;
        int iYk1;
        int iHashCode;
        int iHashCode2;
        Intrinsics.checkNotNullParameter(event, "event");
        C0ZHL c0zhlB0 = B0();
        if (c0zhlB0 != null && (fragment = c0zhlB0.LIZIZ) != null) {
            boolean z = true;
            if (event.LIZ == 21) {
                SearchMediaCenter searchMediaCenter = SearchMediaCenter.LIZ;
                FragmentActivity activity = fragment.getActivity();
                if (activity != null) {
                    iHashCode = activity.hashCode();
                } else {
                    iHashCode = 0;
                }
                if (SearchMediaCenter.LIZJ != iHashCode) {
                    if (fragment.getActivity() != null) {
                        FragmentActivity activity2 = fragment.getActivity();
                        if (activity2 != null) {
                            iHashCode2 = activity2.hashCode();
                        } else {
                            iHashCode2 = 0;
                        }
                        if (iHashCode2 != event.LJIJJ) {
                            return;
                        }
                    } else {
                        return;
                    }
                }
            }
            if (event.LIZ == 21) {
                Object obj = event.LIZIZ;
                if (obj instanceof Aweme) {
                    Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.ss.android.ugc.aweme.feed.model.Aweme");
                    Aweme aweme = (Aweme) obj;
                    int iI0 = I0(aweme, event);
                    EventBusWrapper.post(new C883320YeF(3, "anchor2Feed", iI0));
                    if (event.LJIIJ) {
                        if (aweme != null && !C881070Yac.LIZ(aweme)) {
                            int iI02 = I0(aweme, event);
                            String aid = aweme.getAid();
                            InterfaceC1181330gjo interfaceC1181330gjoLIZ = SearchResultActivityStack.LIZ();
                            if (interfaceC1181330gjoLIZ == null) {
                                iYk1 = 0;
                            } else {
                                iYk1 = interfaceC1181330gjoLIZ.C1().Yk1(aid);
                            }
                            if (iI02 >= 0 || iYk1 > 0) {
                                this.j = iYk1;
                                this.i = iI02;
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("anchor2Feed: update position=");
                                sb.append(iI02);
                                C1181120gjT.LIZ("VSVideoEvent", StringBuilderCache.release(sb));
                            }
                        }
                        if (!event.LJIILL || (interfaceC884120YfX = this.f) == null || interfaceC884120YfX.LJI(iI0) < 2) {
                            z = false;
                        }
                        this.g = z;
                    }
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:105:0x01c7  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x0203  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x023f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int I0(com.ss.android.ugc.aweme.feed.model.Aweme r11, X.C21629419e5 r12) {
        /*
            Method dump skipped, instructions count: 722
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C880100YXt.I0(com.ss.android.ugc.aweme.feed.model.Aweme, X.19e5):int");
    }
}
