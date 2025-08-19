package X;

import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import androidx.core.view.ViewCompat;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.rips.IllegalPageInfoException;
import com.ss.android.ugc.aweme.rips.IllegalPageInfoStateException;
import com.ss.android.ugc.aweme.rips.RipsUI;
import com.ss.android.ugc.aweme.rips.RipsViewPagerUI;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1DxM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public final class C2276811DxM extends RecyclerView.Adapter<C2276831DxO> {
    public final /* synthetic */ RipsViewPagerUI a;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final long getItemId(int i) {
        return i;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return this.a.pageList.size();
    }

    public C2276811DxM(RipsViewPagerUI ripsViewPagerUI) {
        this.a = ripsViewPagerUI;
        setHasStableIds(true);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onViewAttachedToWindow(RecyclerView.ViewHolder viewHolder) {
        C2276831DxO holder = (C2276831DxO) viewHolder;
        Intrinsics.checkNotNullParameter(holder, "holder");
        LLLLIL(holder);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onViewRecycled(RecyclerView.ViewHolder viewHolder) {
        C2276831DxO holder = (C2276831DxO) viewHolder;
        Intrinsics.checkNotNullParameter(holder, "holder");
        super.onViewRecycled(holder);
        C2276801DxL c2276801DxL = holder.a;
        if (c2276801DxL != null) {
            c2276801DxL.LIZIZ = false;
            FrameLayout frameLayout = c2276801DxL.LIZJ;
            if (frameLayout != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(frameLayout);
            }
            c2276801DxL.LIZJ = null;
            holder.a = null;
        }
    }

    public final void LLLLIL(C2276831DxO c2276831DxO) {
        C2276801DxL c2276801DxL = c2276831DxO.a;
        if (c2276801DxL != null) {
            if (c2276801DxL.LIZIZ) {
                return;
            }
            this.a.ensurePageInflate(c2276801DxL);
            View myView = c2276801DxL.LJ.getMyView();
            View view = c2276831DxO.itemView;
            if (view != null) {
                ViewGroup viewGroup = (ViewGroup) view;
                if (viewGroup.getChildCount() <= 1) {
                    if (myView.getParent() != viewGroup) {
                        if (viewGroup.getChildCount() > 0) {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(viewGroup);
                        }
                        if (myView.getParent() != null) {
                            ViewParent parent = myView.getParent();
                            if (parent != null) {
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView((ViewGroup) parent, myView);
                            } else {
                                throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup");
                            }
                        }
                        viewGroup.addView(myView);
                    }
                    RipsUI<?, ?> ripsUI = c2276801DxL.LJ;
                    if (!ripsUI.getViewInstalled()) {
                        ripsUI.onViewCreated(c2276801DxL.LJ.getMyView());
                    }
                    c2276801DxL.LIZIZ = true;
                    return;
                }
                "Design assumption violated.".toString();
                throw new IllegalStateException("Design assumption violated.");
            }
            throw new NullPointerException("null cannot be cast to non-null type android.widget.FrameLayout");
        }
        "holder 信息异常，未绑定pageInfo".toString();
        throw new IllegalStateException("holder 信息异常，未绑定pageInfo");
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        int i2 = C2276831DxO.b;
        FrameLayout frameLayout = new FrameLayout(parent.getContext());
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(frameLayout, new ViewGroup.LayoutParams(-1, -1));
        return new C2276831DxO(frameLayout);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        final C2276831DxO holder = (C2276831DxO) viewHolder;
        Intrinsics.checkNotNullParameter(holder, "holder");
        Object orNull = CollectionsKt___CollectionsKt.getOrNull(this.a.pageList, i);
        if (orNull != null) {
            C2276801DxL c2276801DxL = holder.a;
            if (c2276801DxL != null) {
                c2276801DxL.LIZIZ = false;
                FrameLayout frameLayout = c2276801DxL.LIZJ;
                if (frameLayout != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(frameLayout);
                }
                c2276801DxL.LIZJ = null;
                holder.a = null;
            }
            C2276801DxL c2276801DxL2 = this.a.pageInfoMap.get(orNull);
            if (c2276801DxL2 != null) {
                if (!c2276801DxL2.LIZIZ) {
                    if (c2276801DxL2.LIZJ == null) {
                        holder.a = c2276801DxL2;
                        View view = holder.itemView;
                        if (view != null) {
                            final FrameLayout frameLayout2 = (FrameLayout) view;
                            if (ViewCompat.isAttachedToWindow(frameLayout2)) {
                                if (frameLayout2.getParent() == null) {
                                    frameLayout2.addOnLayoutChangeListener(new View.OnLayoutChangeListener() { // from class: X.1DxN
                                        @Override // android.view.View.OnLayoutChangeListener
                                        public final void onLayoutChange(View v, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9) {
                                            Intrinsics.checkNotNullParameter(v, "v");
                                            if (frameLayout2.getParent() != null) {
                                                frameLayout2.removeOnLayoutChangeListener(this);
                                                this.a.LLLLIL(holder);
                                            }
                                        }
                                    });
                                    return;
                                } else {
                                    "Design assumption violated.".toString();
                                    throw new IllegalStateException("Design assumption violated.");
                                }
                            }
                            return;
                        }
                        throw new NullPointerException("null cannot be cast to non-null type android.widget.FrameLayout");
                    }
                    throw new IllegalPageInfoStateException(orNull.getClass(), "container 未回收");
                }
                throw new IllegalPageInfoStateException(orNull.getClass(), "重复bind");
            }
            throw new IllegalPageInfoException(orNull.getClass());
        }
        throw new IndexOutOfBoundsException("ViewPager 子组件异常");
    }
}
