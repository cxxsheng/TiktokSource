package X;

import Y.ASListenerS13S0200000_40;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.ug.UGFileUtilsKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.143h, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C202450143h extends LinearLayout {
    public static final int k = (int) UGFileUtilsKt.getContext().getResources().getDimension(R.dimen.__res_0x7f070830);
    public static final int l = (int) UGFileUtilsKt.getContext().getResources().getDimension(R.dimen.__res_0x7f07082d);

    /* renamed from: m, reason: collision with root package name */
    public static final int f4133m = (int) UGFileUtilsKt.getContext().getResources().getDimension(R.dimen.__res_0x7f070831);
    public static final int n = (int) UGFileUtilsKt.getContext().getResources().getDimension(R.dimen.__res_0x7f07082f);
    public final RecyclerView.Adapter<? extends RecyclerView.ViewHolder> a;
    public final boolean b;
    public final int c;
    public final RecyclerView d;
    public final LinearLayout e;
    public InterfaceC202452143j f;
    public final GradientDrawable g;
    public final GradientDrawable h;
    public int i;
    public final int j;

    public final RecyclerView.Adapter<? extends RecyclerView.ViewHolder> getAdapter() {
        return this.a;
    }

    public final InterfaceC202452143j getCustomOnScrollListener() {
        return this.f;
    }

    public final int getFirstInterval() {
        return this.j;
    }

    public final int getItemInterval() {
        return this.c;
    }

    public final boolean getNeedIndicator() {
        return this.b;
    }

    public final void setCustomOnScrollListener(InterfaceC202452143j interfaceC202452143j) {
        this.f = interfaceC202452143j;
    }

    public final void LIZ(int i) {
        int itemCount = this.a.getItemCount();
        for (int i2 = 0; i2 < itemCount; i2++) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(this.e, i2);
            if (i2 == i) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getLayoutParams().width = f4133m;
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.setBackground(this.h);
            } else {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getLayoutParams().width = k;
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.setBackground(this.g);
            }
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.requestLayout();
        }
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.min.lan1.fir3.v.RecyclerViewWithIndicator", "com_ss_android_ugc_aweme_miniapp_impl_landingpage_first_page_view_RecyclerViewWithIndicator_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C202450143h(Context context, RecyclerView.Adapter<? extends RecyclerView.ViewHolder> adapter, boolean z, int i) throws Resources.NotFoundException {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(adapter, "adapter");
        this.a = adapter;
        this.b = z;
        this.c = i;
        RecyclerView recyclerView = new RecyclerView(context);
        this.d = recyclerView;
        LinearLayout linearLayout = new LinearLayout(context);
        this.e = linearLayout;
        Drawable drawable = context.getResources().getDrawable(R.drawable.__res_0x7f084747);
        Intrinsics.checkNotNull(drawable, "null cannot be cast to non-null type android.graphics.drawable.GradientDrawable");
        GradientDrawable gradientDrawable = (GradientDrawable) drawable;
        this.g = gradientDrawable;
        Drawable drawable2 = context.getResources().getDrawable(R.drawable.__res_0x7f084747);
        Intrinsics.checkNotNull(drawable2, "null cannot be cast to non-null type android.graphics.drawable.GradientDrawable");
        GradientDrawable gradientDrawable2 = (GradientDrawable) drawable2;
        this.h = gradientDrawable2;
        this.i = -1;
        this.j = (int) context.getResources().getDimension(R.dimen.__res_0x7f070832);
        setOrientation(1);
        recyclerView.setAdapter(adapter);
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(getContext());
        linearLayoutManager.setOrientation(0);
        recyclerView.setLayoutManager(linearLayoutManager);
        recyclerView.addItemDecoration(new RecyclerView.ItemDecoration() { // from class: X.13zG
            @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
            public final void getItemOffsets(Rect outRect, int i2, RecyclerView parent) {
                Intrinsics.checkNotNullParameter(outRect, "outRect");
                Intrinsics.checkNotNullParameter(parent, "parent");
                if (i2 == 0) {
                    outRect.left = this.a.getFirstInterval();
                    return;
                }
                outRect.left = this.a.getItemInterval();
                if (i2 != this.a.getAdapter().getItemCount() - 1) {
                    return;
                }
                outRect.right = this.a.getFirstInterval();
            }
        });
        recyclerView.addOnScrollListener(new ASListenerS13S0200000_40(linearLayoutManager, this, 0));
        addView(recyclerView, new LinearLayout.LayoutParams(-1, -2));
        if (z) {
            int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getContext().getResources(), R.color.__res_0x7f061397);
            gradientDrawable2.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getContext().getResources(), R.color.__res_0x7f061398));
            gradientDrawable.setColor(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor);
            linearLayout.setOrientation(0);
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
            layoutParams.gravity = 1;
            layoutParams.topMargin = n;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(linearLayout, layoutParams);
            adapter.registerAdapterDataObserver(new RecyclerView.AdapterDataObserver() { // from class: X.143i
                @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
                public final void onChanged() {
                    int i2;
                    C202450143h c202450143h = this.LIZ;
                    LinearLayout linearLayout2 = c202450143h.e;
                    int i3 = 0;
                    if (c202450143h.getAdapter().getItemCount() < 2) {
                        i2 = 8;
                    } else {
                        i2 = 0;
                    }
                    linearLayout2.setVisibility(i2);
                    if (this.LIZ.e.getChildCount() < this.LIZ.getAdapter().getItemCount()) {
                        if (this.LIZ.e.getChildCount() == 0) {
                            View view = new View(this.LIZ.getContext());
                            view.setBackground(this.LIZ.h);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, new ViewGroup.LayoutParams(C202450143h.f4133m, C202450143h.l));
                            this.LIZ.e.addView(view);
                        }
                        int itemCount = this.LIZ.getAdapter().getItemCount() - this.LIZ.e.getChildCount();
                        C202450143h c202450143h2 = this.LIZ;
                        while (i3 < itemCount) {
                            View view2 = new View(c202450143h2.getContext());
                            view2.setBackground(c202450143h2.g);
                            ViewGroup.MarginLayoutParams marginLayoutParams = new ViewGroup.MarginLayoutParams(C202450143h.k, C202450143h.l);
                            marginLayoutParams.leftMargin = (int) c202450143h2.getContext().getResources().getDimension(R.dimen.__res_0x7f07082e);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view2, marginLayoutParams);
                            c202450143h2.e.addView(view2);
                            i3++;
                        }
                    } else if (this.LIZ.e.getChildCount() > this.LIZ.getAdapter().getItemCount()) {
                        int childCount = this.LIZ.e.getChildCount() - this.LIZ.getAdapter().getItemCount();
                        C202450143h c202450143h3 = this.LIZ;
                        while (i3 < childCount) {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeViewAt(c202450143h3.e, r1.getChildCount() - 1);
                            i3++;
                        }
                    }
                    RecyclerView.LayoutManager layoutManager = this.LIZ.d.getLayoutManager();
                    Intrinsics.checkNotNull(layoutManager, "null cannot be cast to non-null type androidx.recyclerview.widget.LinearLayoutManager");
                    int iFindFirstCompletelyVisibleItemPosition = ((LinearLayoutManager) layoutManager).findFirstCompletelyVisibleItemPosition();
                    C202450143h c202450143h4 = this.LIZ;
                    if (iFindFirstCompletelyVisibleItemPosition != c202450143h4.i && iFindFirstCompletelyVisibleItemPosition != -1) {
                        c202450143h4.i = iFindFirstCompletelyVisibleItemPosition;
                        c202450143h4.LIZ(iFindFirstCompletelyVisibleItemPosition);
                    }
                }
            });
            addView(linearLayout);
        }
    }
}
