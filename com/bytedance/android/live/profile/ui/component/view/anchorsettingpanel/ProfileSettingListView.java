package com.bytedance.android.live.profile.ui.component.view.anchorsettingpanel;

import X.C042P;
import X.C0XNL;
import Y.ACListenerS40S0100000_2;
import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.Space;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class ProfileSettingListView extends FrameLayout {
    public Function1<? super Long, Unit> itemClickListener;
    public final Map<Long, C042P> items;
    public LinearLayout root;

    public boolean com_bytedance_android_live_profile_ui_component_view_anchorsettingpanel_ProfileSettingListView__onTouchEvent$___twin___(MotionEvent motionEvent) {
        return super.onTouchEvent(motionEvent);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        return com_bytedance_android_live_profile_ui_component_view_anchorsettingpanel_ProfileSettingListView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(this, motionEvent);
    }

    private final void init() throws Throwable {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(getContext()), R.layout.__res_0x7f0d404e, this, true);
        this.root = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.root);
    }

    public final void layout() {
        int size = this.items.size();
        if (size != 2) {
            if (size == 3) {
                layout(UtilityKotlinExtentionsKt.LJIIJ(40));
                return;
            }
            return;
        }
        layout(UtilityKotlinExtentionsKt.LJIIJ(60));
    }

    public final void setItemClickListener(Function1<? super Long, Unit> action) {
        Intrinsics.checkNotNullParameter(action, "action");
        this.itemClickListener = action;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ProfileSettingListView(Context context) {
        this(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    private final void setSpaceAdaptation(View view) {
        LinearLayout.LayoutParams layoutParams;
        ViewGroup.LayoutParams layoutParams2 = null;
        if (view != null) {
            layoutParams2 = view.getLayoutParams();
        }
        if ((layoutParams2 instanceof LinearLayout.LayoutParams) && (layoutParams = (LinearLayout.LayoutParams) layoutParams2) != null) {
            layoutParams.width = 0;
            layoutParams.weight = 1.0f;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, layoutParams);
        }
    }

    public final void setItemChecked(long j) {
        boolean z;
        for (Map.Entry<Long, C042P> entry : this.items.entrySet()) {
            C042P value = entry.getValue();
            if (entry.getKey().longValue() == j) {
                z = true;
            } else {
                z = false;
            }
            value.setCheckState(z);
        }
    }

    private final void layout(int i) {
        View childAt;
        for (Map.Entry<Long, C042P> entry : this.items.entrySet()) {
            LinearLayout linearLayout = this.root;
            if (linearLayout != null) {
                linearLayout.addView(new Space(getContext()), new LinearLayout.LayoutParams(i, 1));
            }
            LinearLayout linearLayout2 = this.root;
            if (linearLayout2 != null) {
                linearLayout2.addView(entry.getValue());
            }
        }
        LinearLayout linearLayout3 = this.root;
        if (linearLayout3 != null) {
            linearLayout3.addView(new Space(getContext()));
        }
        LinearLayout linearLayout4 = this.root;
        View childAt2 = null;
        if (linearLayout4 != null) {
            childAt = linearLayout4.getChildAt(0);
        } else {
            childAt = null;
        }
        setSpaceAdaptation(childAt);
        LinearLayout linearLayout5 = this.root;
        if (linearLayout5 != null) {
            childAt2 = linearLayout5.getChildAt(linearLayout5.getChildCount() - 1);
        }
        setSpaceAdaptation(childAt2);
    }

    public final void onClick(View view) {
        C042P c042p;
        Long l;
        if ((view instanceof C042P) && (c042p = (C042P) view) != null) {
            Object tag = c042p.getTag();
            if ((tag instanceof Long) && (l = (Long) tag) != null) {
                long jLongValue = l.longValue();
                if (c042p.a) {
                    return;
                }
                c042p.setCheckState(true);
                for (Map.Entry<Long, C042P> entry : this.items.entrySet()) {
                    if (entry.getKey().longValue() != jLongValue) {
                        entry.getValue().setCheckState(false);
                    }
                }
                Function1<? super Long, Unit> function1 = this.itemClickListener;
                if (function1 != null) {
                    function1.invoke(Long.valueOf(jLongValue));
                }
            }
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ProfileSettingListView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public static boolean com_bytedance_android_live_profile_ui_component_view_anchorsettingpanel_ProfileSettingListView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(ProfileSettingListView profileSettingListView, MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(profileSettingListView.com_bytedance_android_live_profile_ui_component_view_anchorsettingpanel_ProfileSettingListView__onTouchEvent$___twin___(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, profileSettingListView);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.l.pr.ui.com3.v.anchorsettingpanel.ProfileSettingListView", "com_bytedance_android_live_profile_ui_component_view_anchorsettingpanel_ProfileSettingListView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ProfileSettingListView(Context context, AttributeSet attributeSet, int i) throws Throwable {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.items = new LinkedHashMap();
        init();
    }

    public final long createItem(long j, String itemText, boolean z) {
        Intrinsics.checkNotNullParameter(itemText, "itemText");
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        C042P c042p = new C042P(context);
        TextView textView = c042p.d;
        if (textView != null) {
            textView.setText(itemText);
        }
        c042p.setCheckState(z);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(c042p, new ACListenerS40S0100000_2(this, 480));
        c042p.setTag(Long.valueOf(j));
        this.items.put(Long.valueOf(j), c042p);
        return j;
    }
}
