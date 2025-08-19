package com.bytedance.android.ec.store.window.popup;

import X.C357840Dtj;
import X.C615060Nxd;
import X.C615070Nxe;
import X.C616230NzW;
import X.C616240NzX;
import X.C616250NzY;
import X.C616270Nza;
import X.C616300Nzd;
import X.C616360Nzj;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.PopupWindow;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleEventObserver;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* loaded from: classes7.dex */
public final class ShopPopupWindowManager {
    public static final /* synthetic */ int LIZ = 0;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class PopupPosition {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ PopupPosition[] $VALUES;
        public static final PopupPosition ABOVE;
        public static final PopupPosition BELOW;
        public static final C615070Nxe Companion;
        public static final Map<String, PopupPosition> map;
        public final String desc;

        public static EnumEntries<PopupPosition> getEntries() {
            return $ENTRIES;
        }

        public final String getDesc() {
            return this.desc;
        }

        public static PopupPosition[] values() {
            return (PopupPosition[]) $VALUES.clone();
        }

        /* JADX WARN: Type inference failed for: r0v5, types: [X.0Nxe] */
        static {
            PopupPosition popupPosition = new PopupPosition("ABOVE", 0, "above");
            ABOVE = popupPosition;
            PopupPosition popupPosition2 = new PopupPosition("BELOW", 1, "below");
            BELOW = popupPosition2;
            PopupPosition[] popupPositionArr = {popupPosition, popupPosition2};
            $VALUES = popupPositionArr;
            $ENTRIES = EnumEntriesKt.enumEntries(popupPositionArr);
            Companion = new Object() { // from class: X.0Nxe
            };
            PopupPosition[] popupPositionArrValues = values();
            LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt___RangesKt.coerceAtLeast(MapsKt__MapsJVMKt.mapCapacity(popupPositionArrValues.length), 16));
            for (PopupPosition popupPosition3 : popupPositionArrValues) {
                linkedHashMap.put(popupPosition3.desc, popupPosition3);
            }
            map = linkedHashMap;
        }

        public static PopupPosition valueOf(String str) {
            return (PopupPosition) Enum.valueOf(PopupPosition.class, str);
        }

        public PopupPosition(String str, int i, String str2) {
            this.desc = str2;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void LIZ(View targetView, final PopupContentGroup content, LifecycleOwner lifecycleOwner, PopupPosition relativePosition) {
        C616300Nzd c616300Nzd;
        boolean z;
        Intrinsics.checkNotNullParameter(targetView, "targetView");
        Intrinsics.checkNotNullParameter(content, "content");
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(relativePosition, "relativePosition");
        final C616360Nzj c616360Nzj = new C616360Nzj();
        Context context = targetView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        ViewGroup viewGroupLIZIZ = content.LIZIZ(context, new Runnable() { // from class: X.0Nzi
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                Runnable runnable = c616360Nzj.LIZ;
                if (runnable != null) {
                    runnable.run();
                }
            }
        });
        viewGroupLIZIZ.measure(View.MeasureSpec.makeMeasureSpec(0, 0), View.MeasureSpec.makeMeasureSpec(0, 0));
        C616230NzW c616230NzW = content.b.LIZLLL;
        float fCoerceAtLeast = RangesKt___RangesKt.coerceAtLeast(RangesKt___RangesKt.coerceAtLeast(RangesKt___RangesKt.coerceAtLeast(c616230NzW.LIZ, c616230NzW.LIZIZ), c616230NzW.LIZLLL), c616230NzW.LIZJ);
        int iLIZIZ = C357840Dtj.LIZIZ(Integer.valueOf(((C616270Nza) content.b.LJ).LIZJ));
        E e = content.b.LJ;
        int i = ((C616270Nza) e).LIZLLL;
        int i2 = ((C616270Nza) e).LJFF;
        int[] iArr = {0, 0};
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationInWindow(targetView, iArr);
        int i3 = iArr[0];
        int measuredWidth = ((targetView.getResources().getDisplayMetrics().widthPixels - i3) - viewGroupLIZIZ.getMeasuredWidth()) - iLIZIZ;
        int width = targetView.getWidth() / i2;
        if (measuredWidth >= 0) {
            int measuredWidth2 = (targetView.getMeasuredWidth() / i2) + i3;
            int i4 = C616240NzX.f;
            if (measuredWidth2 < C357840Dtj.LIZIZ(Float.valueOf(fCoerceAtLeast)) + C616240NzX.f + ((C357840Dtj.LIZIZ(Integer.valueOf(i)) * 3) / 2)) {
                c616300Nzd = new C616300Nzd(width - iLIZIZ, (-i3) + iLIZIZ);
            } else {
                c616300Nzd = new C616300Nzd(width - iLIZIZ, iLIZIZ);
            }
        } else {
            int i5 = -iLIZIZ;
            c616300Nzd = new C616300Nzd((width - measuredWidth) - i5, measuredWidth + i5);
        }
        int i6 = C616240NzX.f;
        if (relativePosition == PopupPosition.BELOW) {
            z = true;
        } else {
            z = false;
        }
        int i7 = c616300Nzd.LIZ;
        U uiConfig = content.b;
        Intrinsics.checkNotNullParameter(uiConfig, "uiConfig");
        int i8 = uiConfig.LIZJ;
        C616230NzW c616230NzW2 = uiConfig.LIZLLL;
        C616240NzX c616240NzX = new C616240NzX(viewGroupLIZIZ, new C616250NzY(z, i7, i8, (int) RangesKt___RangesKt.coerceAtLeast(RangesKt___RangesKt.coerceAtLeast(RangesKt___RangesKt.coerceAtLeast(c616230NzW2.LIZ, c616230NzW2.LIZIZ), c616230NzW2.LIZLLL), c616230NzW2.LIZJ), C357840Dtj.LIZIZ(Integer.valueOf(((C616270Nza) uiConfig.LJ).LIZIZ)), C357840Dtj.LIZIZ(Integer.valueOf(((C616270Nza) uiConfig.LJ).LIZLLL))));
        c616240NzX.setWillNotDraw(false);
        boolean z2 = c616240NzX.b.LIZ;
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
        if (z2) {
            layoutParams.gravity = 81;
            layoutParams.topMargin = c616240NzX.c + c616240NzX.b.LJ;
        } else {
            layoutParams.gravity = 49;
            layoutParams.bottomMargin = c616240NzX.c + c616240NzX.b.LJ;
        }
        c616240NzX.addView(c616240NzX.a, layoutParams);
        c616240NzX.measure(View.MeasureSpec.makeMeasureSpec(0, 0), View.MeasureSpec.makeMeasureSpec(0, 0));
        final PopupWindow popupWindow = new PopupWindow();
        popupWindow.setWidth(-2);
        popupWindow.setHeight(-2);
        popupWindow.setContentView(c616240NzX);
        if (((C616270Nza) content.b.LJ).LJ) {
            popupWindow.setOutsideTouchable(true);
        }
        c616360Nzj.LIZ = new Runnable() { // from class: X.0Nzh
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_dismiss_com_ss_android_ugc_aweme_lancet_DebugCheckLancet_popupWindowDismiss(popupWindow);
            }
        };
        lifecycleOwner.getLifecycle().addObserver(new LifecycleEventObserver() { // from class: X.0NzZ
            @Override // androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner source, Lifecycle.Event event) {
                Intrinsics.checkNotNullParameter(source, "source");
                Intrinsics.checkNotNullParameter(event, "event");
                if (source.getLifecycle().getCurrentState() == Lifecycle.State.DESTROYED) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_dismiss_com_ss_android_ugc_aweme_lancet_DebugCheckLancet_popupWindowDismiss(popupWindow);
                    content.dispose();
                }
            }
        });
        int i9 = C615060Nxd.LIZ[relativePosition.ordinal()];
        if (i9 != 1) {
            if (i9 == 2) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_showAsDropDown_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_showAsDropDown_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$PopupWindowLancet_showAsDropDown(popupWindow, targetView, c616300Nzd.LIZIZ, 0, 8388611);
                return;
            }
            throw new NoWhenBranchMatchedException();
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_showAsDropDown_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_showAsDropDown_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$PopupWindowLancet_showAsDropDown(popupWindow, targetView, c616300Nzd.LIZIZ, -(targetView.getMeasuredHeight() + popupWindow.getContentView().getMeasuredHeight()), 8388611);
    }
}
