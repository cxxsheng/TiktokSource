package X;

import android.content.Context;
import android.graphics.Rect;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.miniapp_impl.landingpage.first_page.adapter.DraggableMiniAppRecyclerViewAdapter;
import com.ss.android.ugc.aweme.miniapp_impl.landingpage.first_page.adapter.c;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0QZd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C676620QZd extends RecyclerView {
    public final c a;
    public final DraggableMiniAppRecyclerViewAdapter b;
    public final int c;
    public final int d;
    public final int e;
    public final int f;

    public final c getLandingPageAdapter() {
        return this.a;
    }

    public final DraggableMiniAppRecyclerViewAdapter getViewAdapter() {
        return this.b;
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.min.lan1.fir3.v.DraggableMiniAppRecyclerView", "com_ss_android_ugc_aweme_miniapp_impl_landingpage_first_page_view_DraggableMiniAppRecyclerView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C676620QZd(Context context, c landingPageAdapter) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(landingPageAdapter, "landingPageAdapter");
        this.a = landingPageAdapter;
        int screenWidth = UIUtils.getScreenWidth(context);
        int dimension = (int) context.getResources().getDimension(R.dimen.__res_0x7f070837);
        this.c = dimension;
        int dimension2 = (int) context.getResources().getDimension(R.dimen.__res_0x7f070832);
        int dimension3 = (int) context.getResources().getDimension(R.dimen.__res_0x7f070829);
        this.d = dimension3;
        int i = screenWidth - (dimension2 * 2);
        this.e = ((i - (dimension3 * 2)) - (dimension * 4)) / 3;
        this.f = i / 4;
        setBackground(context.getResources().getDrawable(R.drawable.__res_0x7f08474e));
        ViewGroup.MarginLayoutParams marginLayoutParams = new ViewGroup.MarginLayoutParams(-1, -2);
        marginLayoutParams.leftMargin = dimension2;
        marginLayoutParams.rightMargin = dimension2;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this, marginLayoutParams);
        int dimension4 = (int) context.getResources().getDimension(R.dimen.__res_0x7f07082b);
        final int dimension5 = (int) context.getResources().getDimension(R.dimen.__res_0x7f07082a);
        setPadding(0, dimension4, 0, dimension4);
        setLayoutManager(new GridLayoutManager(context, 4));
        addItemDecoration(new RecyclerView.ItemDecoration() { // from class: X.0QZe
            @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
            public final void getItemOffsets(Rect outRect, View view, RecyclerView parent, RecyclerView.State state) {
                Intrinsics.checkNotNullParameter(outRect, "outRect");
                Intrinsics.checkNotNullParameter(view, "view");
                Intrinsics.checkNotNullParameter(parent, "parent");
                Intrinsics.checkNotNullParameter(state, "state");
                super.getItemOffsets(outRect, view, parent, state);
                int childAdapterPosition = parent.getChildAdapterPosition(view) % 4;
                if (childAdapterPosition != 0) {
                    if (childAdapterPosition != 1) {
                        if (childAdapterPosition != 2) {
                            if (childAdapterPosition == 3) {
                                C676620QZd c676620QZd = this.a;
                                int i2 = c676620QZd.f;
                                int i3 = c676620QZd.d;
                                outRect.left = (i2 - i3) - c676620QZd.c;
                                outRect.right = i3;
                            }
                        } else {
                            C676620QZd c676620QZd2 = this.a;
                            int i4 = c676620QZd2.f;
                            int i5 = c676620QZd2.c;
                            int i6 = c676620QZd2.e;
                            int i7 = c676620QZd2.d;
                            outRect.left = (i4 - i5) - (i6 - ((i4 - i7) - i5));
                            outRect.right = i6 - ((i4 - i7) - i5);
                        }
                    } else {
                        C676620QZd c676620QZd3 = this.a;
                        int i8 = c676620QZd3.e;
                        int i9 = c676620QZd3.f;
                        int i10 = c676620QZd3.d;
                        int i11 = c676620QZd3.c;
                        outRect.left = i8 - ((i9 - i10) - i11);
                        outRect.right = (i9 - i11) - (i8 - ((i9 - i10) - i11));
                    }
                } else {
                    C676620QZd c676620QZd4 = this.a;
                    int i12 = c676620QZd4.d;
                    outRect.left = i12;
                    outRect.right = (c676620QZd4.f - i12) - c676620QZd4.c;
                }
                int i13 = dimension5;
                outRect.top = i13;
                outRect.bottom = i13;
            }
        });
        DraggableMiniAppRecyclerViewAdapter draggableMiniAppRecyclerViewAdapter = new DraggableMiniAppRecyclerViewAdapter(context, landingPageAdapter);
        this.b = draggableMiniAppRecyclerViewAdapter;
        setAdapter(draggableMiniAppRecyclerViewAdapter);
    }
}
