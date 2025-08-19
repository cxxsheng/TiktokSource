package com.bytedance.android.livesdk.chatroom.indicator.shortterm;

import X.AbstractC1627620sLd;
import X.C1627370sLE;
import X.C1627520sLT;
import X.C1627550sLW;
import X.C1627560sLX;
import X.C1627570sLY;
import X.C1627580sLZ;
import X.C1627590sLa;
import X.C1627610sLc;
import X.C1627630sLe;
import X.C1627640sLf;
import X.C1627650sLg;
import X.C1627700sLl;
import X.C1752906my;
import Y.AActionS592S0100000_32;
import Y.ATListenerS3S0200001_32;
import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.HorizontalScrollView;
import androidx.core.view.animation.PathInterpolatorCompat;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.setting.LiveInfraSettingKeys;
import com.bytedance.android.live.core.utils.AnimatorUtilsKt;
import com.bytedance.android.livesdk.config.PerformanceTestSettings;
import com.bytedance.android.livesdk.config.SSettingKey;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import io.reactivex.disposables.Disposable;
import io.reactivex.disposables.Disposables;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS121S0201000_32;
import kotlin.jvm.internal.ALambdaS151S0400000_32;
import kotlin.jvm.internal.ALambdaS176S0101000_32;
import kotlin.jvm.internal.ALambdaS306S0300000_32;
import kotlin.jvm.internal.ALambdaS68S0301000_32;
import kotlin.jvm.internal.ALambdaS888S0100000_4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes27.dex */
public class PortraitShortTermIndicatorWidget extends AbsShortTermIndicatorWidget {
    public HorizontalScrollView l;

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.android.logsdk.collect.data.ITrackData
    public final String getSpm() {
        return "a100.a100.a187";
    }

    @Override // com.bytedance.android.livesdk.chatroom.indicator.shortterm.AbsShortTermIndicatorWidget, com.bytedance.android.livesdk.chatroom.widget.MiddlewareRoomRecyclableWidget, com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget
    public final int supportClearScene() {
        return 24;
    }

    @Override // com.bytedance.ies.sdk.widgets.Widget
    public int getLayoutId() {
        if (LiveInfraSettingKeys.LIVE_DISABLE_ENHANCED_SHORT_TOUCH.getValue().booleanValue()) {
            return R.layout.__res_0x7f0d3ec3;
        }
        return R.layout.__res_0x7f0d3ec2;
    }

    @Override // com.bytedance.android.livesdk.chatroom.indicator.shortterm.AbsShortTermIndicatorWidget
    public final String getTag() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PortSTIW@");
        sb.append(hashCode());
        return StringBuilderCache.release(sb);
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget
    public final Animator startShowAnimation() {
        if (new SSettingKey<Boolean>() { // from class: X.0sLi
            {
                Boolean bool = Boolean.FALSE;
            }
        }.getValue().booleanValue()) {
            ObjectAnimator duration = ObjectAnimator.ofFloat(this.contentView, "alpha", 0.0f, 1.0f).setDuration(300L);
            Intrinsics.checkNotNullExpressionValue(duration, "setDuration(...)");
            duration.start();
            return duration;
        }
        return null;
    }

    @Override // com.bytedance.android.livesdk.chatroom.indicator.shortterm.AbsShortTermIndicatorWidget, com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onLoad(Object[] objArr) {
        super.onLoad(objArr);
        PerformanceTestSettings.TEST_DISABLE_SHORT_TOUCH.getValue().booleanValue();
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget
    public final void onEnterClear(int i) {
        View view;
        if ((i != 8 && i != 16) || (view = this.contentView) == null) {
            return;
        }
        view.setVisibility(8);
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget
    public final void onExitClear(int i) {
        View view;
        if ((i != 8 && i != 16) || (view = this.contentView) == null) {
            return;
        }
        view.setVisibility(0);
    }

    @Override // com.bytedance.android.livesdk.chatroom.indicator.shortterm.AbsShortTermIndicatorWidget, com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onInit(Object[] objArr) {
        super.onInit(objArr);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.containerView, R.id.x_4_res_0x7f0a9ea0);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.l = (HorizontalScrollView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        Ref.IntRef intRef = new Ref.IntRef();
        float fLIZ = C1752906my.LIZ(this.context, 5.0f);
        HorizontalScrollView horizontalScrollView = this.l;
        if (horizontalScrollView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("scrollView");
            horizontalScrollView = null;
        }
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(horizontalScrollView, new ATListenerS3S0200001_32(intRef, this, fLIZ, 0));
    }

    @Override // com.bytedance.android.livesdk.chatroom.indicator.shortterm.AbsShortTermIndicatorWidget
    public List<Rect> th(List<? extends View> views) {
        Intrinsics.checkNotNullParameter(views, "views");
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(views, 10));
        int measuredWidth = 0;
        for (View view : views) {
            if (!Intrinsics.areEqual(view.getParent(), Lg().LIZ)) {
                vh(view);
            }
            Rect rect = new Rect(measuredWidth, 0, view.getMeasuredWidth() + measuredWidth, view.getMeasuredHeight());
            measuredWidth += view.getMeasuredWidth() + this.h;
            arrayList.add(rect);
        }
        return arrayList;
    }

    @Override // com.bytedance.android.livesdk.chatroom.indicator.shortterm.AbsShortTermIndicatorWidget
    public final void xh(AbstractC1627620sLd plan, Function0<Unit> finish) {
        Intrinsics.checkNotNullParameter(plan, "plan");
        Intrinsics.checkNotNullParameter(finish, "finish");
        if (plan instanceof C1627640sLf) {
            HorizontalScrollView horizontalScrollView = this.l;
            if (horizontalScrollView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("scrollView");
                horizontalScrollView = null;
            }
            ObjectAnimator objectAnimatorOfInt = ObjectAnimator.ofInt(horizontalScrollView, "scrollX", ((C1627640sLf) plan).LIZ);
            objectAnimatorOfInt.setDuration(500L);
            objectAnimatorOfInt.setInterpolator(PathInterpolatorCompat.create(0.4f, 0.73f, 0.74f, 1.0f));
            AnimatorUtilsKt.doOnEnd(objectAnimatorOfInt, new ALambdaS888S0100000_4(finish, (Function0<Unit>) 43));
            Disposable disposableLIZ = Disposables.LIZ(new AActionS592S0100000_32(objectAnimatorOfInt, 15));
            Intrinsics.checkNotNullExpressionValue(disposableLIZ, "fromAction(...)");
            Ig(disposableLIZ);
            objectAnimatorOfInt.start();
        }
    }

    @Override // com.bytedance.android.livesdk.chatroom.indicator.shortterm.AbsShortTermIndicatorWidget
    public final void uh(List<C1627370sLE> oldState, List<C1627370sLE> newState) {
        C1627370sLE c1627370sLE;
        int iIndexOf;
        View view;
        Intrinsics.checkNotNullParameter(oldState, "oldState");
        Intrinsics.checkNotNullParameter(newState, "newState");
        if (newState.size() > oldState.size()) {
            List listMinus = CollectionsKt___CollectionsKt.minus((Iterable) newState, (Iterable) oldState);
            if (listMinus.size() == 1 && !((C1627370sLE) CollectionsKt___CollectionsKt.first(listMinus)).LJ) {
                int iIndexOf2 = newState.indexOf(CollectionsKt___CollectionsKt.first(listMinus));
                C1627370sLE c1627370sLE2 = newState.get(iIndexOf2);
                List<C1627370sLE> listSubList = newState.subList(0, iIndexOf2);
                List<C1627370sLE> listSubList2 = newState.subList(iIndexOf2 + 1, newState.size());
                List<Pair> listZip = CollectionsKt___CollectionsKt.zip(oldState, CollectionsKt___CollectionsKt.plus((Collection) listSubList, (Iterable) listSubList2));
                if (!(listZip instanceof Collection) || !listZip.isEmpty()) {
                    for (Pair pair : listZip) {
                        if (!Intrinsics.areEqual(pair.getFirst(), pair.getSecond())) {
                        }
                    }
                }
                View view2 = c1627370sLE2.LIZIZ;
                vh(view2);
                int measuredWidth = view2.getMeasuredWidth() + this.h;
                ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(newState, 10));
                Iterator<T> it = newState.iterator();
                while (it.hasNext()) {
                    arrayList.add(((C1627370sLE) it.next()).LIZIZ);
                }
                Rect rect = th(arrayList).get(iIndexOf2);
                Rect rect2 = new Rect(rect);
                HorizontalScrollView horizontalScrollView = this.l;
                HorizontalScrollView horizontalScrollView2 = null;
                if (horizontalScrollView == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("scrollView");
                    horizontalScrollView = null;
                }
                rect2.offset(-horizontalScrollView.getScrollX(), 0);
                HorizontalScrollView horizontalScrollView3 = this.l;
                if (horizontalScrollView3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("scrollView");
                    horizontalScrollView3 = null;
                }
                int width = horizontalScrollView3.getWidth();
                HorizontalScrollView horizontalScrollView4 = this.l;
                if (horizontalScrollView4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("scrollView");
                    horizontalScrollView4 = null;
                }
                Rect rect3 = new Rect(0, 0, width, horizontalScrollView4.getHeight());
                if (!rect3.contains(rect2)) {
                    int iCenterX = rect3.centerX() - (rect.width() / 2);
                    HorizontalScrollView horizontalScrollView5 = this.l;
                    if (horizontalScrollView5 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("scrollView");
                    } else {
                        horizontalScrollView2 = horizontalScrollView5;
                    }
                    int scrollX = horizontalScrollView2.getScrollX();
                    int i = rect.left - iCenterX;
                    Ref.IntRef intRef = new Ref.IntRef();
                    intRef.element = UserPublishActiveness.INVALID_VALUE;
                    ALambdaS176S0101000_32 aLambdaS176S0101000_32 = new ALambdaS176S0101000_32(i, intRef, 0);
                    LinkedList linkedList = (LinkedList) this.d;
                    linkedList.add(new C1627580sLZ(new ALambdaS68S0301000_32(intRef, this, rect3, measuredWidth, 0)));
                    linkedList.add(new C1627580sLZ(new ALambdaS151S0400000_32(this, (PortraitShortTermIndicatorWidget) rect, (Rect) aLambdaS176S0101000_32, (Function0<Integer>) c1627370sLE2, (C1627370sLE) 1)));
                    if ((!oldState.isEmpty()) && ((view = ((C1627370sLE) CollectionsKt___CollectionsKt.last((List) oldState)).LIZIZ) == null || !Intrinsics.areEqual(view.getTag(), Boolean.TRUE))) {
                        linkedList.add(new C1627610sLc(view, measuredWidth));
                    }
                    linkedList.add(C1627700sLl.LIZ);
                    linkedList.add(new C1627640sLf(((Number) aLambdaS176S0101000_32.invoke()).intValue()));
                    if (c1627370sLE2.LIZJ > 0) {
                        linkedList.add(new C1627650sLg(300L));
                    }
                    linkedList.add(new C1627550sLW(listSubList2, measuredWidth));
                    if (new SSettingKey<Boolean>() { // from class: X.0sLj
                        {
                            Boolean bool = Boolean.FALSE;
                        }
                    }.getValue().booleanValue()) {
                        linkedList.add(new C1627650sLg(c1627370sLE2.LIZJ - LivePhotoEditExperiments.DEFAULT));
                        if (!(this instanceof C1627520sLT)) {
                            linkedList.add(new C1627560sLX(c1627370sLE2, rect));
                        }
                    } else {
                        linkedList.add(new C1627650sLg(c1627370sLE2.LIZJ));
                    }
                    linkedList.add(new C1627590sLa(newState));
                    linkedList.add(new C1627630sLe(500L));
                    linkedList.add(new C1627640sLf(scrollX));
                    return;
                }
                ((LinkedList) this.d).add(new C1627580sLZ(new ALambdaS306S0300000_32(this, rect, c1627370sLE2, 7)));
                ((LinkedList) this.d).add(C1627700sLl.LIZ);
                if (c1627370sLE2.LIZJ > 0) {
                    ((LinkedList) this.d).add(new C1627650sLg(300L));
                }
                ((LinkedList) this.d).add(new C1627550sLW(listSubList2, measuredWidth));
                if (new SSettingKey<Boolean>() { // from class: X.0sLj
                    {
                        Boolean bool = Boolean.FALSE;
                    }
                }.getValue().booleanValue()) {
                    ((LinkedList) this.d).add(new C1627650sLg(c1627370sLE2.LIZJ - LivePhotoEditExperiments.DEFAULT));
                    if (!(this instanceof C1627520sLT)) {
                        ((LinkedList) this.d).add(new C1627560sLX(c1627370sLE2, rect));
                    }
                } else {
                    ((LinkedList) this.d).add(new C1627650sLg(c1627370sLE2.LIZJ));
                }
                ((LinkedList) this.d).add(new C1627590sLa(newState));
                return;
            }
        } else if (newState.size() == oldState.size()) {
            if (newState.size() >= 2) {
                Iterator it2 = CollectionsKt___CollectionsKt.zip(oldState, newState).iterator();
                int i2 = 0;
                while (true) {
                    if (!it2.hasNext()) {
                        break;
                    }
                    Pair pair2 = (Pair) it2.next();
                    if (!Intrinsics.areEqual(pair2.getFirst(), pair2.getSecond())) {
                        if (i2 != -1 && (iIndexOf = oldState.indexOf((c1627370sLE = newState.get(i2)))) != -1) {
                            C1627370sLE c1627370sLE3 = oldState.get(iIndexOf);
                            ArrayList arrayList2 = new ArrayList();
                            for (Object obj : newState) {
                                if (!Intrinsics.areEqual(obj, c1627370sLE)) {
                                    arrayList2.add(obj);
                                }
                            }
                            ArrayList arrayList3 = new ArrayList();
                            for (Object obj2 : oldState) {
                                if (!Intrinsics.areEqual(obj2, c1627370sLE3)) {
                                    arrayList3.add(obj2);
                                }
                            }
                            if (Intrinsics.areEqual(arrayList2, arrayList3)) {
                                ArrayList arrayList4 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(newState, 10));
                                Iterator<T> it3 = newState.iterator();
                                while (it3.hasNext()) {
                                    arrayList4.add(((C1627370sLE) it3.next()).LIZIZ);
                                }
                                List<Rect> listTh = th(arrayList4);
                                int measuredWidth2 = c1627370sLE.LIZIZ.getMeasuredWidth() + this.h;
                                List<C1627370sLE> listSubList3 = oldState.subList(i2, iIndexOf);
                                LinkedList linkedList2 = (LinkedList) this.d;
                                linkedList2.add(new C1627570sLY(CollectionsKt__CollectionsKt.listOf((Object[]) new AbstractC1627620sLd[]{new C1627550sLW(listSubList3, measuredWidth2), new C1627580sLZ(new ALambdaS121S0201000_32((List) listTh, (List<Rect>) i2, (int) c1627370sLE, (C1627370sLE) 0))})));
                                linkedList2.add(new C1627590sLa(newState));
                                return;
                            }
                        }
                    } else {
                        i2++;
                    }
                }
            }
        } else if (new SSettingKey<Boolean>() { // from class: X.0sLk
            {
                Boolean bool = Boolean.FALSE;
            }
        }.getValue().booleanValue() && newState.size() < oldState.size()) {
            List listMinus2 = CollectionsKt___CollectionsKt.minus((Iterable) oldState, (Iterable) newState);
            int iIndexOf3 = oldState.indexOf(CollectionsKt___CollectionsKt.first(listMinus2));
            C1627370sLE c1627370sLE4 = oldState.get(iIndexOf3);
            List<C1627370sLE> listSubList4 = oldState.subList(iIndexOf3 + 1, oldState.size());
            if (iIndexOf3 != -1) {
                int i3 = -(c1627370sLE4.LIZIZ.getMeasuredWidth() + this.h);
                Queue<AbstractC1627620sLd> queue = this.d;
                if (new SSettingKey<Boolean>() { // from class: X.0OkM
                    {
                        Boolean bool = Boolean.TRUE;
                    }
                }.getValue().booleanValue()) {
                    if ((listMinus2 instanceof Collection) && listMinus2.isEmpty()) {
                        ((LinkedList) queue).add(new C1627550sLW(listSubList4, i3));
                    } else {
                        Iterator it4 = listMinus2.iterator();
                        while (it4.hasNext()) {
                            if (((C1627370sLE) it4.next()).LJ) {
                                break;
                            }
                        }
                        ((LinkedList) queue).add(new C1627550sLW(listSubList4, i3));
                    }
                } else {
                    ((LinkedList) queue).add(new C1627550sLW(listSubList4, i3));
                }
                ((LinkedList) queue).add(new C1627590sLa(newState));
                return;
            }
        }
        ((LinkedList) this.d).add(new C1627590sLa(newState));
    }

    @Override // com.bytedance.android.livesdk.chatroom.indicator.shortterm.AbsShortTermIndicatorWidget
    public final void wh(int i, int i2, View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) layoutParams;
        if (layoutParams2.leftMargin != i || layoutParams2.topMargin != i2 || layoutParams2.rightMargin != 0 || layoutParams2.bottomMargin != 0 || layoutParams2.gravity != 3) {
            layoutParams2.leftMargin = i;
            layoutParams2.topMargin = i2;
            layoutParams2.rightMargin = 0;
            layoutParams2.bottomMargin = 0;
            layoutParams2.gravity = 3;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, layoutParams2);
        }
    }
}
