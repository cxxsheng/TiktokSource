package X;

import Y.ACListenerS16S0200000_2;
import android.content.Context;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.ies.lynx.lynx_adapter.wrapper.ReadableMapWrapper;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.aspect.utils.NoDoubleClickUtils;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.search.model.HotSpotParam;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0kWb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public abstract class AbstractC1326900kWb extends RecyclerView.ViewHolder {
    public C1326920kWd a;
    public String b;
    public Aweme c;
    public List<? extends Aweme> d;
    public int e;
    public final C1326910kWc f;
    public final Rect g;
    public final int[] h;

    public abstract void LIZLLL();

    public void onDestroy() {
    }

    public void onResume() {
    }

    public void onViewAttachedToWindow() {
    }

    public void onViewDetachedFromWindow() {
    }

    public abstract void pausePlay();

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v3, types: [X.0kWc] */
    public AbstractC1326900kWb(View itemView) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.a = new C1326920kWd();
        this.b = "";
        this.f = new AbstractC1326990kWk() { // from class: X.0kWc
            @Override // X.AbstractC1326990kWk
            public final Aweme LIZ() {
                return this.LIZIZ.c;
            }

            @Override // X.AbstractC1326990kWk
            public final int LIZIZ() {
                return this.LIZIZ.e;
            }

            @Override // X.AbstractC1326990kWk
            public final void LIZLLL() {
                this.LIZIZ.pausePlay();
            }

            @Override // X.AbstractC1326990kWk
            public final void LJ() {
                this.LIZIZ.LIZLLL();
            }

            @Override // X.AbstractC1326990kWk
            public final Rect LIZJ() {
                AbstractC1326900kWb abstractC1326900kWb = this.LIZIZ;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(abstractC1326900kWb.itemView, abstractC1326900kWb.h);
                Rect rect = abstractC1326900kWb.g;
                int[] iArr = abstractC1326900kWb.h;
                int i = iArr[0];
                int i2 = iArr[1];
                C1326920kWd c1326920kWd = abstractC1326900kWb.a;
                rect.set(i, i2, c1326920kWd.LIZIZ + i, c1326920kWd.LIZ + i2);
                return abstractC1326900kWb.g;
            }
        };
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(itemView, new ACListenerS16S0200000_2(this, itemView, 608));
        this.g = new Rect();
        this.h = new int[2];
    }

    public final void i2(View itemView) {
        String aid;
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        if (NoDoubleClickUtils.isDoubleClick(itemView)) {
            return;
        }
        C1321460kNp.LIZJ = this.d;
        ReadableMapWrapper readableMapWrapper = this.a.LJFF;
        if (readableMapWrapper == null) {
            return;
        }
        String aid2 = null;
        HotSpotParam hotSpotParamLIZIZ = new C1320440kMB(null, null, null, readableMapWrapper.getString("schema")).LIZIZ();
        if (hotSpotParamLIZIZ == null) {
            hotSpotParamLIZIZ = new HotSpotParam();
        }
        hotSpotParamLIZIZ.setEnterMethod("trending_card");
        hotSpotParamLIZIZ.setEnterFrom("homepage_hot");
        Context context = itemView.getContext();
        Aweme aweme = this.c;
        if (aweme != null) {
            aid2 = aweme.getAid();
        }
        C1320450kMC.LIZJ(context, hotSpotParamLIZIZ, aid2, 56);
        String string = readableMapWrapper.getString("keyWord");
        String string2 = readableMapWrapper.getString("cardType");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", "homepage_hot");
        eventMapBuilderNewBuilder.appendParam("trending_topic", string);
        Aweme aweme2 = this.c;
        String str = "";
        if (aweme2 == null || (aid = aweme2.getAid()) == null) {
            aid = "";
        }
        eventMapBuilderNewBuilder.appendParam("group_id", aid);
        eventMapBuilderNewBuilder.appendParam("card_type", string2);
        eventMapBuilderNewBuilder.appendParam("hot_task_id", this.b);
        Aweme aweme3 = this.c;
        if (aweme3 != null && aweme3.isLive()) {
            str = "3";
        }
        C1044620dBJ.LIZ("type", str, eventMapBuilderNewBuilder);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("trending_explode_video_click", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.hotspot.lynx.horizontallist.HotSpotHorizontalBaseViewHolder", "com.ss.android.ugc.aweme.hotspot.lynx.horizontallist.HotSpotHorizontalBaseViewHolder", "performClick", "(Landroid/view/View;)V", "0");
    }

    public void h2(Aweme aweme, List<? extends Aweme> awemeList, C1326920kWd mViewParam, String taskId, int i) {
        boolean z;
        Intrinsics.checkNotNullParameter(awemeList, "awemeList");
        Intrinsics.checkNotNullParameter(mViewParam, "mViewParam");
        Intrinsics.checkNotNullParameter(taskId, "taskId");
        View itemView = this.itemView;
        Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
        itemView.setClipToOutline(true);
        itemView.setOutlineProvider(new C10838045p(UnitUtils.dp2px(4.0d)));
        this.a = mViewParam;
        ViewGroup.LayoutParams layoutParams = this.itemView.getLayoutParams();
        int i2 = layoutParams.height;
        C1326920kWd c1326920kWd = this.a;
        int i3 = c1326920kWd.LIZ;
        if (i2 != i3) {
            layoutParams.height = i3;
            z = true;
        } else {
            z = false;
        }
        int i4 = layoutParams.width;
        int i5 = c1326920kWd.LIZIZ;
        if (i4 != i5) {
            layoutParams.width = i5;
            z = true;
        }
        if (this.itemView.getPaddingRight() != this.a.LJ) {
            Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
            ((ViewGroup.MarginLayoutParams) layoutParams).setMarginEnd(this.a.LJ);
        } else {
            if (z) {
            }
            this.e = i;
            this.c = aweme;
            this.b = taskId;
            this.d = awemeList;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.itemView, layoutParams);
        this.e = i;
        this.c = aweme;
        this.b = taskId;
        this.d = awemeList;
    }
}
