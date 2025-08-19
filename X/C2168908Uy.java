package X;

import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.widget.LinearLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.utils.ViewExtensionFunctionsKt;
import com.ss.android.ugc.tools.utils.UIUtils;
import defpackage.v2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS888S0100000_4;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.08Uy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2168908Uy extends LinearLayout {
    public final ArrayList<C2169008Uz> a;
    public final ArrayList<DuxTextView> b;
    public int c;
    public C08V0 d;
    public Function0<Boolean> e;

    public final Function0<Boolean> getClickCondition() {
        return this.e;
    }

    public final int getCurrentPos() {
        return this.c;
    }

    public final C08V0 getSelectedListener() {
        return this.d;
    }

    private final int getSelectedTextColor() {
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getContext().getResources(), R.color.TextPrimary);
    }

    private final int getUnselectedTextColor() {
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getContext().getResources(), R.color.__res_0x7f060198);
    }

    public final void setClickCondition(Function0<Boolean> function0) {
        this.e = function0;
    }

    public final void setSelectedListener(C08V0 c08v0) {
        this.d = c08v0;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2168908Uy(Context context) {
        super(context, null);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = new ArrayList<>();
        this.b = new ArrayList<>();
        this.c = -1;
        setOrientation(0);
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pr.wid.ProfileHorizontalGroup", "com_ss_android_ugc_aweme_profile_widgets_ProfileHorizontalGroup_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void LIZJ(List<C2169008Uz> items) {
        int iDip2Px;
        float fDip2Px;
        Intrinsics.checkNotNullParameter(items, "items");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(this);
        this.b.clear();
        this.a.addAll(items);
        Iterator<C2169008Uz> it = this.a.iterator();
        int i = 0;
        while (it.hasNext()) {
            C2169008Uz next = it.next();
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            C2169008Uz c2169008Uz = next;
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            DuxTextView duxTextView = new DuxTextView(context, null, 0);
            LIZIZ(duxTextView, c2169008Uz.LIZJ);
            duxTextView.setText(c2169008Uz.LIZ);
            duxTextView.setGravity(17);
            duxTextView.setTextSize(2, 13.0f);
            int iDip2Px2 = (int) UIUtils.dip2Px(11.0f);
            int iDip2Px3 = (int) UIUtils.dip2Px(11.0f);
            if (i == 0) {
                iDip2Px = (int) UIUtils.dip2Px(16.0f);
                fDip2Px = UIUtils.dip2Px(10.0f);
            } else if (i == this.a.size() - 1) {
                iDip2Px = (int) UIUtils.dip2Px(10.0f);
                fDip2Px = UIUtils.dip2Px(16.0f);
            } else {
                iDip2Px = (int) UIUtils.dip2Px(10.0f);
                fDip2Px = UIUtils.dip2Px(10.0f);
            }
            duxTextView.setPadding(iDip2Px, iDip2Px2, (int) fDip2Px, iDip2Px3);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(duxTextView, new LinearLayout.LayoutParams(-2, -2));
            ViewExtensionFunctionsKt.onDebounceClick(500L, duxTextView, new ALambdaS888S0100000_4(this, 657));
            this.b.add(duxTextView);
            addView(duxTextView);
            if (c2169008Uz.LIZJ) {
                this.c = i;
            }
            i = i2;
        }
    }

    public final void LIZIZ(DuxTextView duxTextView, boolean z) {
        if (z) {
            duxTextView.setTextColor(getSelectedTextColor());
        } else {
            duxTextView.setTextColor(getUnselectedTextColor());
        }
    }

    public final void LIZ(View view, Boolean bool) {
        int i;
        C08V0 c08v0;
        if (view == null || (i = this.c) < 0 || i >= this.b.size() || Intrinsics.areEqual(view, this.b.get(this.c))) {
            return;
        }
        Iterator<DuxTextView> it = this.b.iterator();
        int i2 = 0;
        while (it.hasNext()) {
            DuxTextView next = it.next();
            int i3 = i2 + 1;
            if (i2 < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            DuxTextView duxTextView = next;
            if (duxTextView instanceof DuxTextView) {
                if (Intrinsics.areEqual(view, duxTextView)) {
                    this.c = i2;
                    LIZIZ(duxTextView, true);
                    if (Intrinsics.areEqual(bool, Boolean.TRUE) && (c08v0 = this.d) != null) {
                        C2169008Uz c2169008Uz = this.a.get(i2);
                        Intrinsics.checkNotNullExpressionValue(c2169008Uz, "get(...)");
                        c08v0.LJIIIZ(i2, c2169008Uz);
                    }
                } else {
                    LIZIZ(duxTextView, false);
                }
            }
            i2 = i3;
        }
    }
}
