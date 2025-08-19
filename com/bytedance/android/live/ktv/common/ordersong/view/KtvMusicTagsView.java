package com.bytedance.android.live.ktv.common.ordersong.view;

import X.C0XNL;
import X.C1621630sBy;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.bytedance.android.live.ktv.common.ordersong.theme.KtvOrderSongThemeManager;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class KtvMusicTagsView extends LinearLayout {
    public static final /* synthetic */ int a = 0;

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
                CatcherTrace.reportThrowable(e, "c.b.a.l.kt.com.ordersong.v.KtvMusicTagsView", "com_bytedance_android_live_ktv_common_ordersong_view_KtvMusicTagsView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public KtvMusicTagsView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public final void LIZ(List<String> tags, boolean z) {
        boolean z2;
        int iLIZJ;
        Intrinsics.checkNotNullParameter(tags, "tags");
        if (tags.isEmpty()) {
            setVisibility(8);
            return;
        }
        setVisibility(0);
        int size = tags.size();
        if (getChildCount() > size) {
            int childCount = getChildCount() - size;
            for (int i = 0; i < childCount; i++) {
                getChildAt((getChildCount() - i) - 1).setVisibility(8);
            }
        } else if (getChildCount() < size) {
            int iLIZJ2 = C1621630sBy.LIZJ(2.0f);
            int childCount2 = size - getChildCount();
            for (int i2 = 0; i2 < childCount2; i2++) {
                if (getChildCount() == 0 && i2 == 0) {
                    z2 = false;
                } else {
                    z2 = true;
                }
                LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
                if (z2) {
                    iLIZJ = C1621630sBy.LIZJ(3.0f);
                } else {
                    iLIZJ = 0;
                }
                layoutParams.leftMargin = iLIZJ;
                TextView textView = new TextView(getContext());
                textView.setGravity(17);
                textView.setBackground(C1621630sBy.LJIIJJI(KtvOrderSongThemeManager.LIZ(104)));
                KtvOrderSongThemeManager.LIZLLL(105, textView);
                textView.setPadding(iLIZJ2, 0, iLIZJ2, 0);
                if (z) {
                    textView.setTextSize(2, 9.0f);
                } else {
                    textView.setTextSize(1, 9.0f);
                }
                addView(textView, layoutParams);
            }
        }
        int i3 = 0;
        for (Object obj : tags) {
            int i4 = i3 + 1;
            if (i3 < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            View childAt = getChildAt(i3);
            Intrinsics.checkNotNull(childAt, "null cannot be cast to non-null type android.widget.TextView");
            TextView textView2 = (TextView) childAt;
            textView2.setVisibility(0);
            textView2.setText((String) obj);
            i3 = i4;
        }
    }
}
