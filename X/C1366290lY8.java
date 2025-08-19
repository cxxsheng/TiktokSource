package X;

import android.content.Context;
import android.view.MotionEvent;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.popover.menu.DuxPopoverMenuView;
import com.bytedance.dux.radio.DuxRadio;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0lY8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1366290lY8 extends DuxPopoverMenuView {
    public ArrayList<C1366320lYB> j;
    public final Map<Integer, DuxRadio> k;
    public final List<ViewGroup> l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1366290lY8(Context context) {
        super(context, null, 0, null);
        Intrinsics.checkNotNullParameter(context, "context");
        this.j = new ArrayList<>();
        this.k = new LinkedHashMap();
        this.l = new ArrayList();
    }

    public final void LIZLLL(int i) {
        boolean z;
        for (Map.Entry entry : ((LinkedHashMap) this.k).entrySet()) {
            int iIntValue = ((Number) entry.getKey()).intValue();
            DuxRadio duxRadio = (DuxRadio) entry.getValue();
            if (i == iIntValue) {
                z = true;
            } else {
                z = false;
            }
            duxRadio.setChecked(z);
        }
    }

    @Override // com.bytedance.dux.popover.menu.DuxPopoverMenuView, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.b.du.pop.men.DuxPopoverFilterMenuView", "com_bytedance_dux_popover_menu_DuxPopoverFilterMenuView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // com.bytedance.dux.popover.menu.DuxPopoverMenuView, android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        int i5;
        ViewGroup.MarginLayoutParams marginLayoutParams2;
        super.onSizeChanged(i, i2, i3, i4);
        for (ViewGroup viewGroup : this.l) {
            ViewGroup.LayoutParams layoutParams = viewGroup.getLayoutParams();
            if (layoutParams != null) {
                ViewGroup.LayoutParams layoutParams2 = viewGroup.getLayoutParams();
                if (layoutParams2 instanceof ViewGroup.MarginLayoutParams) {
                    marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams2;
                } else {
                    marginLayoutParams = null;
                }
                int i6 = 0;
                if (marginLayoutParams != null) {
                    i5 = marginLayoutParams.leftMargin;
                } else {
                    i5 = 0;
                }
                int i7 = i - i5;
                ViewGroup.LayoutParams layoutParams3 = viewGroup.getLayoutParams();
                if ((layoutParams3 instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams3) != null) {
                    i6 = marginLayoutParams2.rightMargin;
                }
                layoutParams.width = i7 - i6;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewGroup, layoutParams);
            } else {
                throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
            }
        }
    }
}
