package X;

import X.C676610QZc;
import android.os.Bundle;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.als.ui.UIScene;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.shortvideo.edit.chapter.edit.ChapterInjectVideoTrackView;
import com.ss.android.ugc.aweme.shortvideo.edit.chapter.view.FrameHorizontalScrollView;
import kotlin.jvm.internal.ALambdaS868S0100000_37;
import kotlin.jvm.internal.ALambdaS906S0100000_22;
import kotlin.jvm.internal.ALambdaS921S0100000_37;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.math.MathKt__MathJVMKt;

/* renamed from: X.0zNM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1897770zNM extends UIScene<C676610QZc, C1897780zNN> {
    public final ObjectContainer a;
    public ChapterInjectVideoTrackView b;

    public C1897770zNM(ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = diContainer;
    }

    @Override // com.bytedance.scene.Scene
    public final void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        ChapterInjectVideoTrackView chapterInjectVideoTrackView = (ChapterInjectVideoTrackView) findViewById(R.id.dda);
        this.b = chapterInjectVideoTrackView;
        if (chapterInjectVideoTrackView != null) {
            chapterInjectVideoTrackView.LIZ(this.a);
            getUiActions().LIZ.invoke(chapterInjectVideoTrackView);
        }
        View viewFindViewById = findViewById(R.id.deg);
        if (viewFindViewById != null) {
            ViewGroup.LayoutParams layoutParams = viewFindViewById.getLayoutParams();
            layoutParams.width = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 5, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            layoutParams.height = -1;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewFindViewById, layoutParams);
        }
        FrameHorizontalScrollView frameHorizontalScrollView = (FrameHorizontalScrollView) findViewById(R.id.jjx);
        if (frameHorizontalScrollView != null) {
            ViewGroup.LayoutParams layoutParams2 = frameHorizontalScrollView.getLayoutParams();
            Intrinsics.checkNotNull(layoutParams2, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams2;
            float f = 7;
            marginLayoutParams.topMargin = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            marginLayoutParams.bottomMargin = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(frameHorizontalScrollView, marginLayoutParams);
            UIScene.observeEvent$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.shortvideo.edit.chapterdetail.edit.ChapterDetailProgressScene$initView$3$1
                @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
                public Object get(Object obj) {
                    return ((C676610QZc) obj).LIZ;
                }
            }, null, new ALambdaS921S0100000_37(frameHorizontalScrollView, 468), 2, null);
        }
        ViewOnTouchListenerC1897510zMw viewOnTouchListenerC1897510zMw = (ViewOnTouchListenerC1897510zMw) findViewById(R.id.ddb);
        if (viewOnTouchListenerC1897510zMw != null) {
            getUiActions().LIZ.invoke(viewOnTouchListenerC1897510zMw);
            viewOnTouchListenerC1897510zMw.setUpdateChapterCallback(new ALambdaS921S0100000_37(this, 469));
            viewOnTouchListenerC1897510zMw.setDraggedCallback(new ALambdaS868S0100000_37(this, 396));
            viewOnTouchListenerC1897510zMw.setBeginDragCallback(new ALambdaS868S0100000_37(this, 397));
        }
        UIScene.observe$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.shortvideo.edit.chapterdetail.edit.ChapterDetailProgressScene$initState$1
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C676610QZc) obj).LIZIZ;
            }
        }, null, new ALambdaS906S0100000_22(this, 662), 2, null);
    }

    @Override // X.AbstractC2201941Azt, X.AbstractC2274651Dts, com.bytedance.scene.Scene
    public final ViewGroup onCreateView(LayoutInflater inflater, ViewGroup container, Bundle bundle) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Intrinsics.checkNotNullParameter(container, "container");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d0187, container, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "null cannot be cast to non-null type android.view.ViewGroup");
        return (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}
