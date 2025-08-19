package com.bytedance.android.live.ktv.common.search.view;

import X.C0XNL;
import X.C1621630sBy;
import Y.ACListenerS40S0100000_2;
import Y.ACListenerS6S0110000_2;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.ktv.common.model.api.HotWord;
import com.bytedance.android.live.ktv.common.ordersong.theme.KtvOrderSongThemeManager;
import com.bytedance.android.live.uikit.layout.WrapLineFlowLayout;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import defpackage.v2;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS833S0100000_2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes23.dex */
public final class CommonHotWordHistoryView extends FrameLayout {
    public final Lazy a;
    public final Lazy b;
    public Function2<? super String, ? super Boolean, Unit> c;
    public Function1<? super String, Unit> d;
    public final boolean e;

    private final WrapLineFlowLayout getContainer() {
        return (WrapLineFlowLayout) this.b.getValue();
    }

    private final TextView getTitle() {
        return (TextView) this.a.getValue();
    }

    public void setHistoryRemoveAction(Function1<? super String, Unit> historyRemoveAction) {
        Intrinsics.checkNotNullParameter(historyRemoveAction, "historyRemoveAction");
        this.d = historyRemoveAction;
    }

    public void setHotWordHistoryClickAction(Function2<? super String, ? super Boolean, Unit> hotWordHistoryClickAction) {
        Intrinsics.checkNotNullParameter(hotWordHistoryClickAction, "hotWordHistoryClickAction");
        this.c = hotWordHistoryClickAction;
    }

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
                CatcherTrace.reportThrowable(e, "c.b.a.l.kt.com.sea.v.CommonHotWordHistoryView", "com_bytedance_android_live_ktv_common_search_view_CommonHotWordHistoryView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CommonHotWordHistoryView(Context context, AttributeSet attributeSet) {
        int i;
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = LazyKt__LazyJVMKt.lazy(new ALambdaS833S0100000_2(this, 61));
        this.b = LazyKt__LazyJVMKt.lazy(new ALambdaS833S0100000_2(this, 60));
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, new int[]{R.attr.__res_0x7f040bf1});
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
        boolean z = typedArrayObtainStyledAttributes.getBoolean(0, false);
        this.e = z;
        typedArrayObtainStyledAttributes.recycle();
        if (z) {
            i = R.layout.__res_0x7f0d3d79;
        } else {
            i = R.layout.__res_0x7f0d3d78;
        }
        LayoutInflater.from(context).inflate(i, this);
    }

    public final void LIZIZ(int i, List<HotWord> list) throws Throwable {
        if (list != null && !list.isEmpty()) {
            UtilityKotlinExtentionsKt.LJIL(this);
            TextView title = getTitle();
            if (title != null) {
                KtvOrderSongThemeManager.LIZLLL(CameraPositionSearchWaitTime.DEFAULT, title);
            }
            if (i != 0) {
                if (i == 1) {
                    TextView title2 = getTitle();
                    if (title2 != null) {
                        title2.setText(C1621630sBy.LJJIII(R.string.__res_0x7f119ef5));
                    }
                    LIZ(list, false);
                    return;
                }
                return;
            }
            TextView title3 = getTitle();
            if (title3 != null) {
                title3.setText(C1621630sBy.LJJIII(R.string.__res_0x7f119ef4));
            }
            LIZ(list, true);
            return;
        }
        UtilityKotlinExtentionsKt.LJIJI(this);
    }

    public final void LIZ(List list, boolean z) throws Throwable {
        int i;
        WrapLineFlowLayout container = getContainer();
        if (container != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(container);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("words:");
        sb.append(list.size());
        ALogger.i("CommonHotWordHistoryView", StringBuilderCache.release(sb));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            HotWord hotWord = (HotWord) it.next();
            if (this.e) {
                if (z) {
                    i = R.layout.__res_0x7f0d3d77;
                } else {
                    i = R.layout.__res_0x7f0d3d7b;
                }
            } else if (z) {
                i = R.layout.__res_0x7f0d3d76;
            } else {
                i = R.layout.__res_0x7f0d3d7a;
            }
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(getContext()), i, getContainer(), false);
            TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.content);
            if (textView != null) {
                KtvOrderSongThemeManager.LIZLLL(KtvOrderSongThemeManager.LJFF, textView);
                KtvOrderSongThemeManager.LIZJ(KtvOrderSongThemeManager.LJI, textView);
                textView.setAlpha(1.0f);
                textView.setTag(hotWord.getContent());
                textView.setText(hotWord.getContent());
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView, new ACListenerS6S0110000_2(this, z, 0));
            }
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.vzj);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                KtvOrderSongThemeManager.LIZJ(KtvOrderSongThemeManager.LJIIJJI, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            }
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.vzd);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setTag(hotWord.getContent());
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, new ACListenerS40S0100000_2(this, 349));
            }
            Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
            WrapLineFlowLayout container2 = getContainer();
            if (container2 != null) {
                container2.addView(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
            }
        }
    }
}
