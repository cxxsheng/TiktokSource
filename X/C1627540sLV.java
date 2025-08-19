package X;

import Y.ATListenerS3S0200001_32;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ScrollView;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.setting.LiveInfraSettingKeys;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.livesdk.chatroom.indicator.shortterm.AbsShortTermIndicatorWidget;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* renamed from: X.0sLV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1627540sLV extends AbsShortTermIndicatorWidget {
    public ScrollView l;

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.android.logsdk.collect.data.ITrackData
    public final String getSpm() {
        return "a100.a100.a277";
    }

    @Override // com.bytedance.android.livesdk.chatroom.indicator.shortterm.AbsShortTermIndicatorWidget, com.bytedance.android.livesdk.chatroom.widget.MiddlewareRoomRecyclableWidget, com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.ies.sdk.widgets.Widget
    public final int getLayoutId() {
        if (LiveInfraSettingKeys.LIVE_DISABLE_ENHANCED_SHORT_TOUCH.getValue().booleanValue()) {
            return R.layout.__res_0x7f0d3e5a;
        }
        return R.layout.__res_0x7f0d3e59;
    }

    @Override // com.bytedance.android.livesdk.chatroom.indicator.shortterm.AbsShortTermIndicatorWidget
    public final String getTag() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LandSTIW@");
        sb.append(hashCode());
        return StringBuilderCache.release(sb);
    }

    @Override // com.bytedance.android.livesdk.chatroom.indicator.shortterm.AbsShortTermIndicatorWidget, com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onInit(Object[] objArr) {
        super.onInit(objArr);
        this.h = (int) C1752906my.LIZ(this.context, 10.0f);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.containerView, R.id.x_4_res_0x7f0a9ea0);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.l = (ScrollView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        Ref.IntRef intRef = new Ref.IntRef();
        float fLIZ = C1752906my.LIZ(this.context, 5.0f);
        ScrollView scrollView = this.l;
        if (scrollView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("scrollView");
            scrollView = null;
        }
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(scrollView, new ATListenerS3S0200001_32(intRef, this, fLIZ, 1));
    }

    @Override // com.bytedance.android.livesdk.chatroom.indicator.shortterm.AbsShortTermIndicatorWidget
    public final List<Rect> th(List<? extends View> views) {
        int i;
        Rect rect;
        int measuredWidth;
        int i2;
        Intrinsics.checkNotNullParameter(views, "views");
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(views, 10));
        int i3 = 0;
        for (View view : views) {
            if (!Intrinsics.areEqual(view.getParent(), Lg().LIZ)) {
                vh(view);
            }
            if (!isScreenPortrait()) {
                rect = new Rect(0, i3, view.getMeasuredWidth(), view.getMeasuredHeight() + i3);
                measuredWidth = view.getMeasuredHeight();
                i2 = this.h;
            } else {
                rect = new Rect(i3, 0, view.getMeasuredWidth() + i3, view.getMeasuredHeight());
                measuredWidth = view.getMeasuredWidth();
                i2 = this.h;
            }
            i3 += measuredWidth + i2;
            arrayList.add(rect);
        }
        if (!isScreenPortrait()) {
            ScrollView scrollView = this.l;
            ScrollView scrollView2 = null;
            if (scrollView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("scrollView");
                scrollView = null;
            }
            ViewGroup.LayoutParams layoutParams = scrollView.getLayoutParams();
            if (((ArrayList) views).size() > 3) {
                i = ((Rect) arrayList.get(3)).bottom;
            } else {
                i = -2;
            }
            layoutParams.height = i;
            ScrollView scrollView3 = this.l;
            if (scrollView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("scrollView");
            } else {
                scrollView2 = scrollView3;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(scrollView2, layoutParams);
        }
        return arrayList;
    }

    @Override // com.bytedance.android.livesdk.chatroom.indicator.shortterm.AbsShortTermIndicatorWidget
    public final void xh(AbstractC1627620sLd plan, Function0<Unit> finish) {
        Intrinsics.checkNotNullParameter(plan, "plan");
        Intrinsics.checkNotNullParameter(finish, "finish");
        if (plan instanceof C1627640sLf) {
            ScrollView scrollView = this.l;
            if (scrollView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("scrollView");
                scrollView = null;
            }
            scrollView.smoothScrollBy(0, ((C1627640sLf) plan).LIZ);
            finish.invoke();
        }
    }

    @Override // com.bytedance.android.livesdk.chatroom.indicator.shortterm.AbsShortTermIndicatorWidget
    public final void uh(List<C1627370sLE> oldState, List<C1627370sLE> newState) {
        Intrinsics.checkNotNullParameter(oldState, "oldState");
        Intrinsics.checkNotNullParameter(newState, "newState");
        if (!isScreenPortrait()) {
            ((LinkedList) this.d).add(new C1627590sLa(CollectionsKt___CollectionsKt.reversed(newState)));
            int i = 0;
            if (!(newState instanceof Collection) || !newState.isEmpty()) {
                Iterator<T> it = newState.iterator();
                while (it.hasNext()) {
                    if ((!((C1627370sLE) it.next()).LJ) && (i = i + 1) < 0) {
                        CollectionsKt__CollectionsKt.throwCountOverflow();
                    }
                }
            }
            ((LinkedList) this.d).add(new C1627640sLf(i * UtilityKotlinExtentionsKt.LJIIJ(40)));
        }
    }

    @Override // com.bytedance.android.livesdk.chatroom.indicator.shortterm.AbsShortTermIndicatorWidget
    public final void wh(int i, int i2, View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) layoutParams;
        if (layoutParams2.leftMargin != i || layoutParams2.topMargin != i2 || layoutParams2.rightMargin != 0 || layoutParams2.bottomMargin != 0 || layoutParams2.gravity != 5) {
            layoutParams2.leftMargin = i;
            layoutParams2.topMargin = i2;
            layoutParams2.rightMargin = 0;
            layoutParams2.bottomMargin = 0;
            layoutParams2.gravity = 5;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, layoutParams2);
        }
    }
}
