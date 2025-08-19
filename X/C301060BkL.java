package X;

import android.content.Context;
import android.graphics.Rect;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.LinearSnapHelper;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.reflect.TypeToken;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.aspect.utils.NoDoubleClickUtils;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.hotspot.lynx.horizontallist.CardItemHolder;
import com.ss.android.ugc.aweme.hotspot.lynx.horizontallist.ScaleCenterItemLayoutManager;
import com.ss.android.ugc.aweme.utils.GsonHolder;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import defpackage.v2;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.0BkL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C301060BkL extends FrameLayout {
    public final InterfaceC301110BkQ a;
    public RecyclerView b;
    public LinearSnapHelper c;
    public int d;
    public C301030BkI e;
    public float f;
    public float g;
    public float h;
    public float i;
    public int j;

    public final C301030BkI getAdapter() {
        return this.e;
    }

    public final InterfaceC301110BkQ getChangeCallback() {
        return this.a;
    }

    public final int getCurrentPosition() {
        return this.d;
    }

    public final RecyclerView getHorizontalList() {
        return this.b;
    }

    public final float getImgHeight() {
        return this.g;
    }

    public final float getImgRadius() {
        return this.h;
    }

    public final float getImgScale() {
        return this.i;
    }

    public final float getImgWidth() {
        return this.f;
    }

    public final int getInitIndex() {
        return this.j;
    }

    public final LinearSnapHelper getLinerSnapHelper() {
        return this.c;
    }

    public final void setAdapter(C301030BkI c301030BkI) {
        this.e = c301030BkI;
    }

    public final void setCurrentPosition(int i) {
        this.d = i;
    }

    public final void setHorizontalList(RecyclerView recyclerView) {
        this.b = recyclerView;
    }

    public final void setImgHeight(float f) {
        this.g = f;
    }

    public final void setImgRadius(float f) {
        this.h = f;
    }

    public final void setImgScale(float f) {
        this.i = f;
    }

    public final void setImgWidth(float f) {
        this.f = f;
    }

    public final void setInitIndex(int i) {
        this.j = i;
    }

    public final void setLinerSnapHelper(LinearSnapHelper linearSnapHelper) {
        Intrinsics.checkNotNullParameter(linearSnapHelper, "<set-?>");
        this.c = linearSnapHelper;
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.hot.ly.horizontallist.HorizontalCardPicker", "com_ss_android_ugc_aweme_hotspot_lynx_horizontallist_HorizontalCardPicker_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void setData(String str) {
        List<C0DDM> list = (List) GsonProtectorUtils.fromJson(GsonHolder.LIZIZ().getGson(), str, new TypeToken<List<C0DDM>>() { // from class: X.0BkJ
        }.getType());
        if (list != null && (!list.isEmpty())) {
            C301030BkI c301030BkI = this.e;
            if (c301030BkI != null) {
                c301030BkI.e = list;
            }
            C301030BkI c301030BkI2 = this.e;
            if (c301030BkI2 != null) {
                c301030BkI2.notifyDataSetChanged();
            }
            RecyclerView recyclerView = this.b;
            if (recyclerView != null) {
                TimonTransmit.android_view_View_postDelayed(recyclerView, new Runnable() { // from class: X.0BkO
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        RecyclerView horizontalList = this.a.getHorizontalList();
                        if (horizontalList != null) {
                            horizontalList.smoothScrollToPosition(this.a.getInitIndex());
                        }
                    }
                }, 250L);
            }
            LIZ(this.j, Boolean.FALSE);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v16, types: [X.0BkN] */
    public C301060BkL(Context context, C301130BkS changeCallback) throws Throwable {
        super(context, null);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(changeCallback, "changeCallback");
        this.a = changeCallback;
        this.c = new LinearSnapHelper();
        this.d = -1;
        this.i = 0.85f;
        this.f = UIUtils.dip2Px(context, 104.0f);
        this.g = UIUtils.dip2Px(context, 143.0f);
        this.h = UIUtils.dip2Px(context, 10.0f);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(getContext()), R.layout.__res_0x7f0d15e3, this, true);
        RecyclerView recyclerView = (RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.kqt);
        this.b = recyclerView;
        this.c.attachToRecyclerView(recyclerView);
        C301030BkI c301030BkI = new C301030BkI(this.f, this.g, this.h, new C0BCJ() { // from class: X.0BkN
            @Override // X.C0BCJ
            public final void LIZ(int i, RemoteImageView view) {
                C0DDM c0ddm;
                List<C0DDM> list;
                Intrinsics.checkNotNullParameter(view, "view");
                if (!NoDoubleClickUtils.isDoubleClick(view) && i != this.LIZ.getCurrentPosition()) {
                    RecyclerView horizontalList = this.LIZ.getHorizontalList();
                    if (horizontalList != null) {
                        horizontalList.smoothScrollToPosition(i);
                    }
                    this.LIZ.LIZ(i, Boolean.FALSE);
                    InterfaceC301110BkQ changeCallback2 = this.LIZ.getChangeCallback();
                    C301030BkI adapter = this.LIZ.getAdapter();
                    if (adapter != null && (list = adapter.e) != null) {
                        c0ddm = list.get(i);
                    } else {
                        c0ddm = null;
                    }
                    changeCallback2.LIZ(i, c0ddm);
                }
            }
        });
        this.e = c301030BkI;
        RecyclerView recyclerView2 = this.b;
        if (recyclerView2 != null) {
            recyclerView2.setAdapter(c301030BkI);
        }
        final ScaleCenterItemLayoutManager scaleCenterItemLayoutManager = new ScaleCenterItemLayoutManager(getContext(), Float.valueOf(this.i));
        RecyclerView recyclerView3 = this.b;
        if (recyclerView3 != null) {
            recyclerView3.setLayoutManager(scaleCenterItemLayoutManager);
        }
        RecyclerView recyclerView4 = this.b;
        if (recyclerView4 != null) {
            final float f = this.f;
            recyclerView4.addItemDecoration(new RecyclerView.ItemDecoration(f) { // from class: X.05SW
                public final float a;

                {
                    this.a = f;
                }

                @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
                public final void getItemOffsets(Rect outRect, View view, RecyclerView parent, RecyclerView.State state) {
                    int itemCount;
                    Intrinsics.checkNotNullParameter(outRect, "outRect");
                    Intrinsics.checkNotNullParameter(view, "view");
                    Intrinsics.checkNotNullParameter(parent, "parent");
                    Intrinsics.checkNotNullParameter(state, "state");
                    RecyclerView.Adapter adapter = parent.getAdapter();
                    if (adapter != null && (itemCount = adapter.getItemCount()) > 0) {
                        int childAdapterPosition = parent.getChildAdapterPosition(view);
                        if (childAdapterPosition == 0) {
                            outRect.left = (int) ((parent.getWidth() - this.a) / 2);
                        } else {
                            if (childAdapterPosition != itemCount - 1) {
                                return;
                            }
                            outRect.right = (int) ((parent.getWidth() - this.a) / 2);
                        }
                    }
                }
            });
        }
        RecyclerView recyclerView5 = this.b;
        if (recyclerView5 != null) {
            recyclerView5.addOnScrollListener(new RecyclerView.OnScrollListener() { // from class: X.0BkM
                public boolean a;

                @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
                public final void onScrollStateChanged(RecyclerView recyclerView6, int i) {
                    C0DDM c0ddm;
                    List<C0DDM> list;
                    Intrinsics.checkNotNullParameter(recyclerView6, "recyclerView");
                    super.onScrollStateChanged(recyclerView6, i);
                    if (i == 0) {
                        if (this.a) {
                            this.a = false;
                            View viewFindSnapView = this.b.getLinerSnapHelper().findSnapView(scaleCenterItemLayoutManager);
                            ScaleCenterItemLayoutManager scaleCenterItemLayoutManager2 = scaleCenterItemLayoutManager;
                            Intrinsics.checkNotNull(viewFindSnapView);
                            int position = scaleCenterItemLayoutManager2.getPosition(viewFindSnapView);
                            this.b.LIZ(position, Boolean.FALSE);
                            InterfaceC301110BkQ changeCallback2 = this.b.getChangeCallback();
                            C301030BkI adapter = this.b.getAdapter();
                            if (adapter != null && (list = adapter.e) != null) {
                                c0ddm = list.get(position);
                            } else {
                                c0ddm = null;
                            }
                            changeCallback2.LIZ(position, c0ddm);
                            return;
                        }
                        return;
                    }
                    if (i != 1) {
                        return;
                    }
                    C301060BkL c301060BkL = this.b;
                    c301060BkL.LIZ(c301060BkL.getCurrentPosition(), Boolean.TRUE);
                }

                @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
                public final void onScrolled(RecyclerView recyclerView6, int i, int i2) {
                    Intrinsics.checkNotNullParameter(recyclerView6, "recyclerView");
                    super.onScrolled(recyclerView6, i, i2);
                    if (i != 0 || i2 != 0) {
                        this.a = true;
                    }
                }
            });
        }
    }

    public final void LIZ(int i, Boolean bool) {
        List<C0DDM> list;
        CardItemHolder cardItemHolder;
        boolean z;
        this.d = i;
        C301030BkI c301030BkI = this.e;
        if (c301030BkI != null && (list = c301030BkI.e) != null) {
            Iterator<T> it = list.iterator();
            int i2 = 0;
            while (it.hasNext()) {
                it.next();
                int i3 = i2 + 1;
                if (i2 < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                RecyclerView recyclerView = this.b;
                RecyclerView.ViewHolder viewHolderFindViewHolderForAdapterPosition = null;
                if (recyclerView != null) {
                    viewHolderFindViewHolderForAdapterPosition = recyclerView.findViewHolderForAdapterPosition(i2);
                }
                if ((viewHolderFindViewHolderForAdapterPosition instanceof CardItemHolder) && (cardItemHolder = (CardItemHolder) viewHolderFindViewHolderForAdapterPosition) != null) {
                    if (!Intrinsics.areEqual(bool, Boolean.TRUE) && i2 == i) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (z != cardItemHolder.d) {
                        if (z) {
                            cardItemHolder.d = true;
                            ((View) cardItemHolder.c.getValue()).setAlpha(0.0f);
                            ((View) cardItemHolder.c.getValue()).setVisibility(0);
                            ((View) cardItemHolder.c.getValue()).animate().alpha(1.0f).setDuration(100L).start();
                        } else {
                            cardItemHolder.d = false;
                            ((View) cardItemHolder.c.getValue()).setVisibility(4);
                        }
                    }
                }
                i2 = i3;
            }
        }
    }
}
