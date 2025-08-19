package X;

import android.content.res.Configuration;
import android.graphics.Rect;
import android.view.View;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.Appointment;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.business.IMiddlewareHostBusiness;
import com.bytedance.android.livesdk.chatroom.end.LiveEndRecommendWidget;
import com.bytedance.android.livesdk.padutils.PadConfigUtils;
import com.bytedance.android.livesdk.utils.OrientationUtils;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.ss.android.ugc.aweme.R;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.05Vb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public final class C1404805Vb extends LiveEndRecommendWidget {
    public RecyclerView E;

    @Override // com.bytedance.android.livesdk.chatroom.end.LiveEndRecommendWidget, com.bytedance.ies.sdk.widgets.Widget
    public final int getLayoutId() {
        return R.layout.__res_0x7f0d3e65;
    }

    @Override // com.bytedance.android.livesdk.chatroom.end.LiveEndRecommendWidget, com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.android.livesdk.chatroom.end.LiveEndRecommendWidget, com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onUnload() {
        super.onUnload();
        RecyclerView recyclerView = this.E;
        if (recyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("recommendLiveContainerRecyclerView");
            recyclerView = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(recyclerView);
    }

    public final void zh() {
        int i;
        float f;
        if (OrientationUtils.LJIIL()) {
            i = 4;
            f = 200.0f;
        } else {
            i = 2;
            f = 400.0f;
        }
        RecyclerView recyclerView = this.E;
        RecyclerView recyclerView2 = null;
        if (recyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("recommendLiveContainerRecyclerView");
            recyclerView = null;
        }
        recyclerView.setLayoutManager(new StaggeredGridLayoutManager(i, 1));
        RecyclerView recyclerView3 = this.E;
        if (recyclerView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("recommendLiveContainerRecyclerView");
        } else {
            recyclerView2 = recyclerView3;
        }
        recyclerView2.getLayoutParams().height = C1621630sBy.LIZJ(f);
    }

    @Override // com.bytedance.ies.sdk.widgets.Widget
    public final void onConfigurationChanged(Configuration newConfig) {
        Intrinsics.checkNotNullParameter(newConfig, "newConfig");
        super.onConfigurationChanged(newConfig);
        zh();
    }

    @Override // com.bytedance.android.livesdk.chatroom.end.LiveEndRecommendWidget, com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onInit(Object[] objArr) {
        super.onInit(objArr);
        View viewFindViewById = findViewById(R.id.vl3);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.E = (RecyclerView) viewFindViewById;
    }

    @Override // com.bytedance.android.livesdk.chatroom.end.LiveEndRecommendWidget
    public final void vh(List<? extends Room> list) {
        int i;
        if (isViewValid() && list != null && !list.isEmpty()) {
            IMiddlewareHostBusiness iMiddlewareHostBusiness = (IMiddlewareHostBusiness) ServiceManager.getService(IMiddlewareHostBusiness.class);
            if (iMiddlewareHostBusiness != null && iMiddlewareHostBusiness.isEnablePersonalRecommend()) {
                i = R.string.__res_0x7f11a0fc;
            } else {
                i = R.string.__res_0x7f11a0fd;
            }
            wh(C1621630sBy.LJJIII(i));
            this.r = true;
            UtilityKotlinExtentionsKt.LJIJI(Lg());
            UtilityKotlinExtentionsKt.LJIJI(Ig());
            UtilityKotlinExtentionsKt.LJIJI(Jg());
            RecyclerView recyclerView = this.E;
            RecyclerView recyclerView2 = null;
            if (recyclerView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("recommendLiveContainerRecyclerView");
                recyclerView = null;
            }
            UtilityKotlinExtentionsKt.LJIL(recyclerView);
            zh();
            C13354054j c13354054j = new C13354054j(this);
            ((ArrayList) c13354054j.a).clear();
            if (PadConfigUtils.LIZJ()) {
                ((ArrayList) c13354054j.a).addAll(list);
            }
            c13354054j.notifyDataSetChanged();
            RecyclerView recyclerView3 = this.E;
            if (recyclerView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("recommendLiveContainerRecyclerView");
                recyclerView3 = null;
            }
            recyclerView3.addItemDecoration(new RecyclerView.ItemDecoration() { // from class: X.05S0
                @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
                public final void getItemOffsets(Rect outRect, View view, RecyclerView parent, RecyclerView.State state) {
                    Intrinsics.checkNotNullParameter(outRect, "outRect");
                    Intrinsics.checkNotNullParameter(view, "view");
                    Intrinsics.checkNotNullParameter(parent, "parent");
                    Intrinsics.checkNotNullParameter(state, "state");
                    super.getItemOffsets(outRect, view, parent, state);
                    outRect.left = 1;
                    outRect.right = 1;
                    outRect.bottom = 2;
                }
            });
            RecyclerView recyclerView4 = this.E;
            if (recyclerView4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("recommendLiveContainerRecyclerView");
            } else {
                recyclerView2 = recyclerView4;
            }
            recyclerView2.setAdapter(c13354054j);
            return;
        }
        UtilityKotlinExtentionsKt.LJIJI(Kg());
    }

    @Override // com.bytedance.android.livesdk.chatroom.end.LiveEndRecommendWidget
    public final void uh(List<? extends Appointment> list, List<? extends Room> list2) {
        super.uh(list, list2);
        RecyclerView recyclerView = this.E;
        if (recyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("recommendLiveContainerRecyclerView");
            recyclerView = null;
        }
        UtilityKotlinExtentionsKt.LJIJI(recyclerView);
    }
}
