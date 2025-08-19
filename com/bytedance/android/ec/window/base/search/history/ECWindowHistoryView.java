package com.bytedance.android.ec.window.base.search.history;

import X.C0XNL;
import X.C357840Dtj;
import X.C614630Nww;
import X.C614650Nwy;
import X.InterfaceC614730Nx6;
import Y.ACListenerS27S0200000_14;
import Y.ACListenerS40S0100000_2;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.widget.TextViewCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.window.base.search.history.ECWindowHistoryChip;
import com.bytedance.android.ec.window.base.search.history.ECWindowHistoryView;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.android.material.internal.FlowLayout;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes7.dex */
public final class ECWindowHistoryView extends FlowLayout {
    public static final int e = C357840Dtj.LIZIZ(4);
    public static final int f = C357840Dtj.LIZIZ(4);
    public static final int g = C357840Dtj.LIZIZ(8);
    public InterfaceC614730Nx6 a;
    public C614650Nwy b;
    public boolean c;
    public int d;

    public final InterfaceC614730Nx6 getActionListener() {
        return this.a;
    }

    public final void LIZIZ() {
        setChipsAllClosable(false);
        LJFF(false);
        requestLayout();
    }

    public final void LJ() {
        if (this.c) {
            return;
        }
        LIZLLL(true);
        LJFF(true);
        setChipsAllClosable(true);
    }

    public final int getHistoryChipCount() {
        int i;
        int childCount = getChildCount();
        if (this.b == null) {
            i = 0;
        } else {
            i = 1;
        }
        return childCount - i;
    }

    public final View getLastVisibleChild() {
        int childCount;
        if (getChildCount() != 0 && (childCount = getChildCount()) >= 0) {
            while (true) {
                int i = childCount - 1;
                View childAt = getChildAt(childCount);
                if (childAt != null && childAt.getVisibility() != 8) {
                    return childAt;
                }
                if (i < 0) {
                    break;
                }
                childCount = i;
            }
        }
        return null;
    }

    public final void setActionListener(InterfaceC614730Nx6 interfaceC614730Nx6) {
        this.a = interfaceC614730Nx6;
    }

    private final void setupChip(ECWindowHistoryChip eCWindowHistoryChip) {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnLongClickListener(eCWindowHistoryChip, new View.OnLongClickListener() { // from class: X.051C
            @Override // android.view.View.OnLongClickListener
            public final boolean onLongClick(View view) {
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    return LIZ(this, view);
                }
                OperateMonitor.onLongClick(view, C051C.class.getName());
                return LIZ(this, view);
            }

            public static boolean LIZ(C051C c051c, View view) {
                String simpleName;
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append(",3,");
                        sb.append(c051c.toString());
                        sb.append(',');
                        if (view == null) {
                            simpleName = null;
                        } else {
                            simpleName = view.getClass().getSimpleName();
                        }
                        sb.append(simpleName);
                        sb.append(',');
                        sb.append(strLIZ);
                        C0XNL.LIZJ.LIZ(sb.toString());
                    }
                } catch (Exception e2) {
                    CatcherTrace.reportThrowable(e2, "c.b.a.e.wi.ba.sea.hi.ECWindowHistoryView$setupChip$1", "com_bytedance_android_ec_window_base_search_history_ECWindowHistoryView$setupChip$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onLongClick", "java/lang/Exception", ProfileManager.VERSION);
                }
                c051c.a.LJ();
                if (Boolean.TRUE != null) {
                    return true;
                }
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
            }
        });
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(eCWindowHistoryChip, new ACListenerS27S0200000_14(this, eCWindowHistoryChip, 1));
    }

    public final void LIZ(C614630Nww history) {
        Intrinsics.checkNotNullParameter(history, "history");
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        ECWindowHistoryChip eCWindowHistoryChip = new ECWindowHistoryChip(context, ECWindowHistoryChip.Style.TEXT);
        eCWindowHistoryChip.setHistory(history);
        setupChip(eCWindowHistoryChip);
        Context context2 = eCWindowHistoryChip.getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        View c614650Nwy = new C614650Nwy(context2, eCWindowHistoryChip);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
        int i = e;
        layoutParams.setMargins(0, 0, i, i);
        addView(c614650Nwy, 0, layoutParams);
    }

    public final void LJFF(boolean z) {
        if (this.c == z) {
            return;
        }
        if (z) {
            C614650Nwy c614650Nwy = this.b;
            if (c614650Nwy != null) {
                c614650Nwy.setVisibility(4);
            }
            InterfaceC614730Nx6 interfaceC614730Nx6 = this.a;
            if (interfaceC614730Nx6 != null) {
                interfaceC614730Nx6.LIZJ();
            }
        } else {
            C614650Nwy c614650Nwy2 = this.b;
            if (c614650Nwy2 != null) {
                c614650Nwy2.setVisibility(0);
            }
            InterfaceC614730Nx6 interfaceC614730Nx62 = this.a;
            if (interfaceC614730Nx62 != null) {
                interfaceC614730Nx62.LIZIZ();
            }
        }
        this.c = z;
    }

    @Override // com.google.android.material.internal.FlowLayout, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, "c.b.a.e.wi.ba.sea.hi.ECWindowHistoryView", "com_bytedance_android_ec_window_base_search_history_ECWindowHistoryView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    private final void setChipsAllClosable(boolean z) {
        int childCount = getChildCount();
        if (childCount >= 0) {
            int i = 0;
            while (true) {
                View childAt = getChildAt(i);
                if ((childAt instanceof C614650Nwy) && !Intrinsics.areEqual(childAt, this.b)) {
                    if (z) {
                        C614650Nwy c614650Nwy = (C614650Nwy) childAt;
                        c614650Nwy.setVisibility(0);
                        TextView textView = c614650Nwy.getChip().a;
                        if (textView != null) {
                            TextViewCompat.setCompoundDrawablesRelativeWithIntrinsicBounds(textView, 0, 0, R.drawable.__res_0x7f085b35, 0);
                            textView.requestLayout();
                        }
                    } else {
                        TextView textView2 = ((C614650Nwy) childAt).getChip().a;
                        if (textView2 != null) {
                            TextViewCompat.setCompoundDrawablesRelativeWithIntrinsicBounds(textView2, 0, 0, 0, 0);
                            textView2.requestLayout();
                        }
                    }
                }
                if (i != childCount) {
                    i++;
                } else {
                    return;
                }
            }
        }
    }

    public final int LIZJ(ECWindowHistoryChip eCWindowHistoryChip) {
        int childCount;
        String str;
        if (getChildCount() != 0 && (childCount = getChildCount()) >= 0) {
            int i = 0;
            while (true) {
                View childAt = getChildAt(i);
                if ((childAt instanceof C614650Nwy) && !Intrinsics.areEqual(childAt, this.b)) {
                    C614630Nww history = ((C614650Nwy) childAt).getChip().getHistory();
                    String str2 = null;
                    if (history != null) {
                        str = history.LIZLLL;
                    } else {
                        str = null;
                    }
                    C614630Nww history2 = eCWindowHistoryChip.getHistory();
                    if (history2 != null) {
                        str2 = history2.LIZLLL;
                    }
                    if (Intrinsics.areEqual(str, str2)) {
                        return i;
                    }
                }
                if (i == childCount) {
                    break;
                }
                i++;
            }
        }
        return -1;
    }

    public final void LIZLLL(boolean z) {
        ECWindowHistoryChip chip;
        ECWindowHistoryChip chip2;
        if (this.b == null) {
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            ECWindowHistoryChip eCWindowHistoryChip = new ECWindowHistoryChip(context, ECWindowHistoryChip.Style.ICON);
            Context context2 = eCWindowHistoryChip.getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            this.b = new C614650Nwy(context2, eCWindowHistoryChip);
            TimonTransmit.android_view_View_post(this, new Runnable() { // from class: X.0Nx2
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    ECWindowHistoryView eCWindowHistoryView = this.a;
                    C614650Nwy c614650Nwy = eCWindowHistoryView.b;
                    LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
                    int i = ECWindowHistoryView.e;
                    layoutParams.setMargins(0, 0, i, i);
                    eCWindowHistoryView.addView(c614650Nwy, layoutParams);
                }
            });
            C614650Nwy c614650Nwy = this.b;
            if (c614650Nwy != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(c614650Nwy, new ACListenerS40S0100000_2(this, 61));
            }
        }
        if (!this.c) {
            if (z) {
                C614650Nwy c614650Nwy2 = this.b;
                if (c614650Nwy2 != null && (chip2 = c614650Nwy2.getChip()) != null) {
                    chip2.LIZIZ();
                    return;
                }
                return;
            }
            C614650Nwy c614650Nwy3 = this.b;
            if (c614650Nwy3 == null || (chip = c614650Nwy3.getChip()) == null) {
                return;
            }
            chip.LIZ();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ECWindowHistoryView(Context context, AttributeSet attrs) {
        super(context, attrs);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(attrs, "attrs");
        setLineSpacing(g);
        setItemSpacing(f);
        this.d = 3;
    }

    /* JADX WARN: Removed duplicated region for block: B:76:0x014d  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0168  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x018a  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x01a3  */
    @Override // com.google.android.material.internal.FlowLayout, android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onLayout(boolean r20, int r21, int r22, int r23, int r24) {
        /*
            Method dump skipped, instructions count: 505
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.ec.window.base.search.history.ECWindowHistoryView.onLayout(boolean, int, int, int, int):void");
    }
}
