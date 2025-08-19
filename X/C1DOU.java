package X;

import Y.ACListenerS43S0100000_6;
import android.content.res.Resources;
import android.graphics.PointF;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.OrientationHelper;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.SnapHelper;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.music.new_model.MusicBuzModel;
import com.ss.android.ugc.aweme.music.uipack.adapter.viewholder.ChooseMusicGeneralViewHolder;
import com.ss.android.ugc.aweme.music.uipack.view.helper.WrapGridLayoutManager;
import com.ss.android.ugc.aweme.settings.FixMusicCardBlankSettings;
import java.util.LinkedList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1DOU, reason: invalid class name */
/* loaded from: classes44.dex */
public final class C1DOU extends RecyclerView.ViewHolder {
    public final InterfaceC2259281DOh a;
    public C1DOG b;
    public final RecyclerView c;
    public final TextView d;
    public final TextView e;
    public final View f;
    public final C1DOT g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v15, types: [X.1DOT, androidx.recyclerview.widget.RecyclerView$Adapter] */
    /* JADX WARN: Type inference failed for: r1v2, types: [X.1DP4] */
    /* JADX WARN: Type inference failed for: r2v0, types: [X.0DVh, androidx.recyclerview.widget.SnapHelper] */
    public C1DOU(View itemView, C1DOW listener) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.a = listener;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._412_res_0x7f0ac911);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        RecyclerView recyclerView = (RecyclerView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        this.c = recyclerView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.xmi);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.d = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.xmq);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        TextView textView = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        this.e = textView;
        this.f = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._4m2_res_0x7f0ac6b5);
        WrapGridLayoutManager wrapGridLayoutManager = new WrapGridLayoutManager(itemView.getContext());
        wrapGridLayoutManager.setInitialPrefetchItemCount(4);
        if (!((Boolean) FixMusicCardBlankSettings.LIZ.getValue()).booleanValue()) {
            wrapGridLayoutManager.setRecycleChildrenOnDetach(true);
        }
        recyclerView.setLayoutManager(wrapGridLayoutManager);
        ?? r0 = new RecyclerView.Adapter<ChooseMusicGeneralViewHolder>() { // from class: X.1DOT
            @Override // androidx.recyclerview.widget.RecyclerView.Adapter
            public final int getItemCount() {
                LinkedList<MusicBuzModel> linkedList;
                C1DOG c1dog = this.a.b;
                if (c1dog != null && (linkedList = c1dog.LIZ) != null) {
                    return linkedList.size();
                }
                return 0;
            }

            @Override // androidx.recyclerview.widget.RecyclerView.Adapter
            public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) {
                Intrinsics.checkNotNullParameter(parent, "parent");
                View viewLIZ = C1344860kzZ.LIZ(parent);
                ChooseMusicGeneralViewHolder.StyleConfig styleConfigJ = this.a.a.j();
                final C1DOU c1dou = this.a;
                return new ChooseMusicGeneralViewHolder(viewLIZ, styleConfigJ, new InterfaceC1344760kzP() { // from class: X.1DOg
                    @Override // X.InterfaceC1344760kzP
                    public final void LJIIIIZZ(MusicBuzModel buzModel, ChooseMusicGeneralViewHolder viewHolder, int i2, int i3) {
                        Intrinsics.checkNotNullParameter(buzModel, "buzModel");
                        Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
                    }

                    @Override // X.InterfaceC1344760kzP
                    public final int LIZJ(MusicBuzModel buzModel) {
                        Intrinsics.checkNotNullParameter(buzModel, "buzModel");
                        return -1;
                    }

                    @Override // X.InterfaceC1344760kzP
                    public final boolean LIZ(MusicBuzModel buzModel) {
                        Intrinsics.checkNotNullParameter(buzModel, "buzModel");
                        return c1dou.a.LIZ(buzModel);
                    }

                    @Override // X.InterfaceC1344760kzP
                    public final boolean LJJLIIIJLLLLLLLZ(MusicBuzModel buzModel) {
                        Intrinsics.checkNotNullParameter(buzModel, "buzModel");
                        return c1dou.a.LJJLIIIJLLLLLLLZ(buzModel);
                    }

                    @Override // X.InterfaceC1344760kzP
                    public final void LIZIZ(MusicBuzModel buzModel, ChooseMusicGeneralViewHolder viewHolder) {
                        Intrinsics.checkNotNullParameter(buzModel, "buzModel");
                        Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
                        C1DOU c1dou2 = c1dou;
                        C1DOG c1dog = c1dou2.b;
                        if (c1dog != null) {
                            c1dou2.a.LJ(buzModel, viewHolder, c1dog, c1dou2);
                        }
                    }

                    @Override // X.InterfaceC1344760kzP
                    public final void LIZLLL(MusicBuzModel buzModel, ChooseMusicGeneralViewHolder viewHolder) {
                        Intrinsics.checkNotNullParameter(buzModel, "buzModel");
                        Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
                        C1DOU c1dou2 = c1dou;
                        C1DOG c1dog = c1dou2.b;
                        if (c1dog != null) {
                            c1dou2.a.LIZJ(buzModel, viewHolder, c1dog, c1dou2);
                        }
                    }

                    @Override // X.InterfaceC1344760kzP
                    public final void LJ(MusicBuzModel buzModel, ChooseMusicGeneralViewHolder viewHolder) {
                        Intrinsics.checkNotNullParameter(buzModel, "buzModel");
                        Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
                        C1DOU c1dou2 = c1dou;
                        C1DOG c1dog = c1dou2.b;
                        if (c1dog != null) {
                            c1dou2.a.LIZIZ(buzModel, viewHolder, c1dog, c1dou2);
                        }
                    }

                    @Override // X.InterfaceC1344760kzP
                    public final void LJII(MusicBuzModel buzModel, ChooseMusicGeneralViewHolder viewHolder) {
                        Intrinsics.checkNotNullParameter(buzModel, "buzModel");
                        Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
                        C1DOU c1dou2 = c1dou;
                        C1DOG c1dog = c1dou2.b;
                        if (c1dog != null) {
                            c1dou2.a.LIZLLL(buzModel, c1dog, c1dou2);
                        }
                    }

                    @Override // X.InterfaceC1344760kzP
                    public final void LJFF(MusicBuzModel buzModel, ChooseMusicGeneralViewHolder viewHolder, C1344750kzO c1344750kzO) {
                        Intrinsics.checkNotNullParameter(buzModel, "buzModel");
                        Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
                        C1DOU c1dou2 = c1dou;
                        C1DOG c1dog = c1dou2.b;
                        if (c1dog != null) {
                            c1dou2.a.LJFF(buzModel, viewHolder, c1dog, c1dou2);
                        }
                    }

                    @Override // X.InterfaceC1344760kzP
                    public final void LJI(MusicBuzModel buzModel, ChooseMusicGeneralViewHolder viewHolder, Integer num) {
                        Intrinsics.checkNotNullParameter(buzModel, "buzModel");
                        Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
                        C1DOU c1dou2 = c1dou;
                        C1DOG c1dog = c1dou2.b;
                        if (c1dog != null) {
                            c1dou2.a.LJII(buzModel, viewHolder, c1dog, c1dou2);
                        }
                    }
                }, null);
            }

            @Override // androidx.recyclerview.widget.RecyclerView.Adapter
            public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) throws Resources.NotFoundException {
                ChooseMusicGeneralViewHolder holder = (ChooseMusicGeneralViewHolder) viewHolder;
                Intrinsics.checkNotNullParameter(holder, "holder");
                C1DOG c1dog = this.a.b;
                Intrinsics.checkNotNull(c1dog);
                LinkedList<MusicBuzModel> linkedList = c1dog.LIZ;
                Intrinsics.checkNotNull(linkedList);
                MusicBuzModel musicBuzModel = linkedList.get(i);
                Intrinsics.checkNotNullExpressionValue(musicBuzModel, "get(...)");
                int i2 = ChooseMusicGeneralViewHolder.Q;
                holder.h2(0, musicBuzModel);
            }
        };
        this.g = r0;
        recyclerView.setAdapter(r0);
        final ?? r2 = new SnapHelper() { // from class: X.0DVh
            public final int LIZ = 3;
            public OrientationHelper LIZIZ;
            public OrientationHelper LIZJ;

            public final OrientationHelper getHorizontalHelper(RecyclerView.LayoutManager layoutManager) {
                if (this.LIZJ == null) {
                    OrientationHelper orientationHelperCreateHorizontalHelper = OrientationHelper.createHorizontalHelper(layoutManager);
                    Intrinsics.checkNotNullExpressionValue(orientationHelperCreateHorizontalHelper, "createHorizontalHelper(...)");
                    this.LIZJ = orientationHelperCreateHorizontalHelper;
                }
                OrientationHelper orientationHelper = this.LIZJ;
                if (orientationHelper == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("horizontalHelper");
                    return null;
                }
                return orientationHelper;
            }

            public final OrientationHelper getVerticalHelper(RecyclerView.LayoutManager layoutManager) {
                if (this.LIZIZ == null) {
                    OrientationHelper orientationHelperCreateVerticalHelper = OrientationHelper.createVerticalHelper(layoutManager);
                    Intrinsics.checkNotNullExpressionValue(orientationHelperCreateVerticalHelper, "createVerticalHelper(...)");
                    this.LIZIZ = orientationHelperCreateVerticalHelper;
                }
                OrientationHelper orientationHelper = this.LIZIZ;
                if (orientationHelper == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("verticalHelper");
                    return null;
                }
                return orientationHelper;
            }

            @Override // androidx.recyclerview.widget.SnapHelper
            public final View findSnapView(RecyclerView.LayoutManager layoutManager) {
                Intrinsics.checkNotNullParameter(layoutManager, "layoutManager");
                if (layoutManager.canScrollVertically()) {
                    return LIZ(layoutManager, getVerticalHelper(layoutManager));
                }
                if (layoutManager.canScrollHorizontally()) {
                    return LIZ(layoutManager, getHorizontalHelper(layoutManager));
                }
                return null;
            }

            @Override // androidx.recyclerview.widget.SnapHelper
            public final int[] calculateDistanceToFinalSnap(RecyclerView.LayoutManager layoutManager, View targetView) {
                Intrinsics.checkNotNullParameter(layoutManager, "layoutManager");
                Intrinsics.checkNotNullParameter(targetView, "targetView");
                int[] iArr = new int[2];
                if (layoutManager.canScrollHorizontally()) {
                    OrientationHelper horizontalHelper = getHorizontalHelper(layoutManager);
                    iArr[0] = horizontalHelper.getDecoratedStart(targetView) - horizontalHelper.getStartAfterPadding();
                } else {
                    iArr[0] = 0;
                }
                if (layoutManager.canScrollVertically()) {
                    OrientationHelper verticalHelper = getVerticalHelper(layoutManager);
                    iArr[1] = verticalHelper.getDecoratedStart(targetView) - verticalHelper.getStartAfterPadding();
                    return iArr;
                }
                iArr[1] = 0;
                return iArr;
            }

            public final View LIZ(RecyclerView.LayoutManager layoutManager, OrientationHelper orientationHelper) {
                boolean z;
                if (layoutManager instanceof LinearLayoutManager) {
                    LinearLayoutManager linearLayoutManager = (LinearLayoutManager) layoutManager;
                    int iFindFirstVisibleItemPosition = linearLayoutManager.findFirstVisibleItemPosition();
                    if (linearLayoutManager.findLastCompletelyVisibleItemPosition() == layoutManager.getItemCount() - 1) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (iFindFirstVisibleItemPosition == -1) {
                        return null;
                    }
                    if (z) {
                        return layoutManager.findViewByPosition(iFindFirstVisibleItemPosition);
                    }
                    LinearLayoutManager linearLayoutManager2 = (LinearLayoutManager) layoutManager;
                    View viewFindViewByPosition = linearLayoutManager2.findViewByPosition(iFindFirstVisibleItemPosition);
                    if (orientationHelper.getDecoratedEnd(viewFindViewByPosition) >= orientationHelper.getDecoratedMeasurement(viewFindViewByPosition) / 2 && orientationHelper.getDecoratedEnd(viewFindViewByPosition) > 0) {
                        return viewFindViewByPosition;
                    }
                    if (linearLayoutManager2.findLastCompletelyVisibleItemPosition() == layoutManager.getItemCount() - 1) {
                        return null;
                    }
                    return linearLayoutManager2.findViewByPosition(iFindFirstVisibleItemPosition + 1);
                }
                return findSnapView(layoutManager);
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // androidx.recyclerview.widget.SnapHelper
            public final int findTargetSnapPosition(RecyclerView.LayoutManager layoutManager, int i, int i2) {
                View viewLIZ;
                int position;
                boolean z;
                PointF pointFComputeScrollVectorForPosition;
                Intrinsics.checkNotNullParameter(layoutManager, "layoutManager");
                int itemCount = layoutManager.getItemCount();
                if (itemCount == 0) {
                    return -1;
                }
                if (layoutManager.canScrollVertically()) {
                    viewLIZ = LIZ(layoutManager, getVerticalHelper(layoutManager));
                } else {
                    if (layoutManager.canScrollHorizontally()) {
                        viewLIZ = LIZ(layoutManager, getHorizontalHelper(layoutManager));
                    }
                    return -1;
                }
                if (viewLIZ == null || (position = layoutManager.getPosition(viewLIZ)) == -1) {
                    return -1;
                }
                if (!layoutManager.canScrollHorizontally() ? i2 > 0 : i > 0) {
                    z = true;
                } else {
                    z = false;
                }
                if ((layoutManager instanceof RecyclerView.SmoothScroller.ScrollVectorProvider) && (pointFComputeScrollVectorForPosition = ((RecyclerView.SmoothScroller.ScrollVectorProvider) layoutManager).computeScrollVectorForPosition(itemCount - 1)) != null && (pointFComputeScrollVectorForPosition.x < 0.0f || pointFComputeScrollVectorForPosition.y < 0.0f)) {
                    if (z) {
                        return position - this.LIZ;
                    }
                    return position;
                }
                if (!z) {
                    return position;
                }
                return position + this.LIZ;
            }
        };
        r2.attachToRecyclerView(recyclerView);
        final ?? r1 = new C1DPC() { // from class: X.1DP4
            @Override // X.C1DPC
            public final void LIZ(RecyclerView recyclerView2) {
                Intrinsics.checkNotNullParameter(recyclerView2, "recyclerView");
            }

            @Override // X.C1DPC
            public final void LIZIZ(RecyclerView recyclerView2) {
                Intrinsics.checkNotNullParameter(recyclerView2, "recyclerView");
            }

            @Override // X.C1DPC
            public final void onPageSelected(int i) {
                C1DOG c1dog = this.LIZ.b;
                if (c1dog != null) {
                    c1dog.LIZIZ = i;
                }
            }
        };
        recyclerView.addOnScrollListener(new RecyclerView.OnScrollListener(r2, r1) { // from class: X.1DP5
            public final SnapHelper a;
            public final C1DPC b;
            public int c;

            {
                Intrinsics.checkNotNullParameter(r2, "snapHelper");
                Intrinsics.checkNotNullParameter(r1, "onPageChangeListener");
                this.a = r2;
                this.b = r1;
                this.c = -1;
            }

            @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
            public final void onScrollStateChanged(RecyclerView recyclerView2, int i) {
                int position;
                Intrinsics.checkNotNullParameter(recyclerView2, "recyclerView");
                super.onScrollStateChanged(recyclerView2, i);
                RecyclerView.LayoutManager layoutManager = recyclerView2.getLayoutManager();
                View viewFindSnapView = this.a.findSnapView(layoutManager);
                if (viewFindSnapView != null && layoutManager != null) {
                    position = layoutManager.getPosition(viewFindSnapView);
                } else {
                    position = 0;
                }
                this.b.LIZIZ(recyclerView2);
                if (i == 0 && this.c != position) {
                    this.c = position;
                    this.b.onPageSelected(position);
                }
            }

            @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
            public final void onScrolled(RecyclerView recyclerView2, int i, int i2) {
                Intrinsics.checkNotNullParameter(recyclerView2, "recyclerView");
                super.onScrolled(recyclerView2, i, i2);
                this.b.LIZ(recyclerView2);
            }
        });
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView, new ACListenerS43S0100000_6(this, 531));
        C05U6.LIZ(textView);
    }
}
