package com.bytedance.android.live.liveinteract.videotalk.selfdiscipline.dialog;

import X.C05F3;
import X.C05YJ;
import Y.ACListenerS40S0100000_2;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.LinearSnapHelper;
import androidx.recyclerview.widget.OrientationHelper;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdk.widget.CommonBottomDialog;
import com.ss.android.ugc.aweme.R;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.ALambdaS886S0100000_2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes23.dex */
public final class SelfDisciplineDurationSelectDialog extends CommonBottomDialog {
    public final C05YJ callback;
    public TextView cancelBtn;
    public TextView confirmBtn;
    public int currentDuration;
    public RecyclerView durationListView;

    @Override // com.bytedance.android.livesdk.widget.CommonBottomDialog
    public int getLayoutId() {
        return R.layout.__res_0x7f0d39d5;
    }

    private final List<Integer> getDurationList() {
        return getDefaultDurationList();
    }

    private final List<Integer> getDefaultDurationList() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(60);
        int i = 1;
        do {
            arrayList.add(Integer.valueOf(i * 5 * 60));
            i++;
        } while (i < 25);
        return arrayList;
    }

    @Override // com.bytedance.android.livesdk.widget.CommonBottomDialog, com.bytedance.android.livesdk.widget.LiveBottomSheetDialog, androidx.appcompat.app.AppCompatDialog, android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.confirmBtn = (TextView) findViewById(R.id.c_b);
        this.cancelBtn = (TextView) findViewById(R.id.cancel_btn);
        this.durationListView = (RecyclerView) findViewById(R.id._0jc_res_0x7f0aace0);
        final LinearLayoutManager linearLayoutManager = new LinearLayoutManager(getContext());
        RecyclerView recyclerView = this.durationListView;
        if (recyclerView != null) {
            recyclerView.setLayoutManager(linearLayoutManager);
        }
        RecyclerView recyclerView2 = this.durationListView;
        if (recyclerView2 != null) {
            final List<Integer> durationList = getDurationList();
            final int i = this.currentDuration;
            recyclerView2.setAdapter(new RecyclerView.Adapter<RecyclerView.ViewHolder>(durationList, i) { // from class: X.05YG
                public final List<Integer> a;
                public final int b;
                public boolean c;

                @Override // androidx.recyclerview.widget.RecyclerView.Adapter
                public final int getItemCount() {
                    return this.a.size() + 2;
                }

                @Override // androidx.recyclerview.widget.RecyclerView.Adapter
                public final int getItemViewType(int i2) {
                    if (i2 == 0) {
                        return 0;
                    }
                    if (1 <= i2 && i2 <= this.a.size()) {
                        return 1;
                    }
                    return 2;
                }

                {
                    Intrinsics.checkNotNullParameter(durationList, "durationList");
                    this.a = durationList;
                    this.b = i;
                    this.c = true;
                }

                @Override // androidx.recyclerview.widget.RecyclerView.Adapter
                public final void onBindViewHolder(RecyclerView.ViewHolder holder, int i2) {
                    Intrinsics.checkNotNullParameter(holder, "holder");
                    if (holder instanceof C05YF) {
                        C05YF c05yf = (C05YF) holder;
                        int i3 = i2 - 1;
                        int iIntValue = this.a.get(i3).intValue();
                        c05yf.b = iIntValue;
                        c05yf.a.setText(C05YH.LIZ(iIntValue));
                        c05yf.a.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#80161823"));
                        if (this.c && this.a.get(i3).intValue() == this.b) {
                            c05yf.setSelected(true);
                            this.c = false;
                        }
                    }
                }

                @Override // androidx.recyclerview.widget.RecyclerView.Adapter
                public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i2) throws Throwable {
                    Intrinsics.checkNotNullParameter(parent, "parent");
                    if (i2 != 0) {
                        if (i2 != 1) {
                            final View view = new View(parent.getContext());
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, new ViewGroup.LayoutParams(-1, C1621630sBy.LIZJ(81.0f)));
                            return new RecyclerView.ViewHolder(view) { // from class: X.05YI
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(view);
                                    Intrinsics.checkNotNullParameter(view, "itemView");
                                }
                            };
                        }
                        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d3cae, parent, false);
                        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                        return new C05YF(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                    }
                    final View view2 = new View(parent.getContext());
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view2, new ViewGroup.LayoutParams(-1, C1621630sBy.LIZJ(48.0f)));
                    return new RecyclerView.ViewHolder(view2) { // from class: X.05YI
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(view2);
                            Intrinsics.checkNotNullParameter(view2, "itemView");
                        }
                    };
                }
            });
        }
        RecyclerView recyclerView3 = this.durationListView;
        if (recyclerView3 != null) {
            recyclerView3.addItemDecoration(new RecyclerView.ItemDecoration() { // from class: X.05WI
                public final Paint a;

                {
                    Paint paint = new Paint();
                    this.a = paint;
                    paint.setAntiAlias(true);
                    paint.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#1F161823"));
                }

                @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
                public final void onDrawOver(Canvas c, RecyclerView parent, RecyclerView.State state) {
                    Intrinsics.checkNotNullParameter(c, "c");
                    Intrinsics.checkNotNullParameter(parent, "parent");
                    Intrinsics.checkNotNullParameter(state, "state");
                    super.onDrawOver(c, parent, state);
                    float fLIZJ = C1621630sBy.LIZJ(48.0f);
                    float paddingLeft = parent.getPaddingLeft();
                    float f = fLIZJ * 2;
                    float width = parent.getWidth() - parent.getPaddingRight();
                    float f2 = 1;
                    c.drawRect(paddingLeft, fLIZJ, width, fLIZJ + f2, this.a);
                    c.drawRect(paddingLeft, f, width, f2 + f, this.a);
                }
            });
        }
        new LinearSnapHelper() { // from class: X.0DVn
            public OrientationHelper LIZJ;
            public OrientationHelper LIZLLL;

            @Override // androidx.recyclerview.widget.LinearSnapHelper, androidx.recyclerview.widget.SnapHelper
            public final View findSnapView(RecyclerView.LayoutManager layoutManager) {
                OrientationHelper orientationHelper;
                boolean z;
                int decoratedEnd;
                Intrinsics.checkNotNullParameter(layoutManager, "layoutManager");
                if (layoutManager instanceof LinearLayoutManager) {
                    LinearLayoutManager linearLayoutManager2 = (LinearLayoutManager) layoutManager;
                    if (linearLayoutManager2.canScrollVertically()) {
                        OrientationHelper orientationHelper2 = this.LIZJ;
                        if (orientationHelper2 == null || !Intrinsics.areEqual(orientationHelper2.getLayoutManager(), layoutManager)) {
                            this.LIZJ = OrientationHelper.createVerticalHelper(layoutManager);
                        }
                        orientationHelper = this.LIZJ;
                    } else {
                        OrientationHelper orientationHelper3 = this.LIZLLL;
                        if (orientationHelper3 == null || !Intrinsics.areEqual(orientationHelper3.getLayoutManager(), layoutManager)) {
                            this.LIZLLL = OrientationHelper.createHorizontalHelper(layoutManager);
                        }
                        orientationHelper = this.LIZLLL;
                    }
                    int decoratedMeasurement = 0;
                    if (linearLayoutManager2.findLastCompletelyVisibleItemPosition() == layoutManager.getItemCount() - 1) {
                        z = true;
                    } else {
                        z = false;
                    }
                    LinearLayoutManager linearLayoutManager3 = (LinearLayoutManager) layoutManager;
                    int iFindFirstVisibleItemPosition = linearLayoutManager3.findFirstVisibleItemPosition();
                    if (!z && iFindFirstVisibleItemPosition != -1) {
                        View viewFindViewByPosition = linearLayoutManager3.findViewByPosition(iFindFirstVisibleItemPosition);
                        if (orientationHelper != null) {
                            decoratedEnd = orientationHelper.getDecoratedEnd(viewFindViewByPosition);
                            decoratedMeasurement = orientationHelper.getDecoratedMeasurement(viewFindViewByPosition);
                        } else {
                            decoratedEnd = 0;
                        }
                        if (decoratedEnd >= decoratedMeasurement / 2 && decoratedEnd > 0) {
                            return viewFindViewByPosition;
                        }
                        return linearLayoutManager3.findViewByPosition(iFindFirstVisibleItemPosition + 1);
                    }
                    return null;
                }
                return super.findSnapView(layoutManager);
            }

            @Override // androidx.recyclerview.widget.LinearSnapHelper, androidx.recyclerview.widget.SnapHelper
            public final int[] calculateDistanceToFinalSnap(RecyclerView.LayoutManager layoutManager, View targetView) {
                int decoratedStart;
                Intrinsics.checkNotNullParameter(layoutManager, "layoutManager");
                Intrinsics.checkNotNullParameter(targetView, "targetView");
                int[] iArr = {0, 0};
                int decoratedStart2 = 0;
                if (layoutManager.canScrollHorizontally()) {
                    OrientationHelper orientationHelper = this.LIZLLL;
                    if (orientationHelper == null || !Intrinsics.areEqual(orientationHelper.getLayoutManager(), layoutManager)) {
                        this.LIZLLL = OrientationHelper.createHorizontalHelper(layoutManager);
                    }
                    OrientationHelper orientationHelper2 = this.LIZLLL;
                    if (orientationHelper2 != null) {
                        decoratedStart = orientationHelper2.getDecoratedStart(targetView) - orientationHelper2.getStartAfterPadding();
                    } else {
                        decoratedStart = 0;
                    }
                    iArr[0] = decoratedStart;
                }
                if (layoutManager.canScrollVertically()) {
                    OrientationHelper orientationHelper3 = this.LIZJ;
                    if (orientationHelper3 == null || !Intrinsics.areEqual(orientationHelper3.getLayoutManager(), layoutManager)) {
                        this.LIZJ = OrientationHelper.createVerticalHelper(layoutManager);
                    }
                    OrientationHelper orientationHelper4 = this.LIZJ;
                    if (orientationHelper4 != null) {
                        decoratedStart2 = orientationHelper4.getDecoratedStart(targetView) - orientationHelper4.getStartAfterPadding();
                    }
                    iArr[1] = decoratedStart2;
                }
                return iArr;
            }
        }.attachToRecyclerView(this.durationListView);
        RecyclerView recyclerView4 = this.durationListView;
        if (recyclerView4 != null) {
            recyclerView4.addOnScrollListener(new RecyclerView.OnScrollListener() { // from class: X.05YE
                @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
                public final void onScrollStateChanged(RecyclerView recyclerView5, int i2) {
                    int iFindFirstVisibleItemPosition;
                    int iFindLastVisibleItemPosition;
                    C05YF c05yf;
                    Intrinsics.checkNotNullParameter(recyclerView5, "recyclerView");
                    if (i2 == 0 && (iFindFirstVisibleItemPosition = linearLayoutManager.findFirstVisibleItemPosition()) <= (iFindLastVisibleItemPosition = linearLayoutManager.findLastVisibleItemPosition())) {
                        int i3 = iFindFirstVisibleItemPosition;
                        while (true) {
                            RecyclerView.ViewHolder viewHolderFindViewHolderForAdapterPosition = recyclerView5.findViewHolderForAdapterPosition(i3);
                            if ((viewHolderFindViewHolderForAdapterPosition instanceof C05YF) && (c05yf = (C05YF) viewHolderFindViewHolderForAdapterPosition) != null) {
                                if (i3 == iFindFirstVisibleItemPosition + 1) {
                                    c05yf.setSelected(true);
                                    this.currentDuration = c05yf.b;
                                } else {
                                    c05yf.setSelected(false);
                                }
                            }
                            if (i3 != iFindLastVisibleItemPosition) {
                                i3++;
                            } else {
                                return;
                            }
                        }
                    }
                }
            });
        }
        int iIndexOf = getDurationList().indexOf(Integer.valueOf(this.currentDuration));
        RecyclerView recyclerView5 = this.durationListView;
        if (recyclerView5 != null) {
            if (iIndexOf == -1) {
                iIndexOf = 1;
            }
            recyclerView5.scrollToPosition(iIndexOf);
        }
        TextView textView = this.confirmBtn;
        if (textView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView, C05F3.LIZ(500L, new ALambdaS886S0100000_2(this, 44)));
        }
        TextView textView2 = this.cancelBtn;
        if (textView2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView2, new ACListenerS40S0100000_2(this, 416));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SelfDisciplineDurationSelectDialog(Context context, C05YJ callback, int i) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.callback = callback;
        this.currentDuration = i;
    }
}
