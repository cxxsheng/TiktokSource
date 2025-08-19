package com.bytedance.android.ec.store.search.history;

import X.C0XNL;
import X.C357840Dtj;
import X.C614440Nwd;
import X.C614520Nwl;
import X.InterfaceC614420Nwb;
import X.InterfaceC614530Nwm;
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
import com.bytedance.android.ec.store.search.history.HistoryChip;
import com.bytedance.android.ec.store.search.history.HistoryView;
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
public final class HistoryView extends FlowLayout {
    public static final int f = C357840Dtj.LIZIZ(4);
    public static final int g = C357840Dtj.LIZIZ(4);
    public static final int h = C357840Dtj.LIZIZ(8);
    public InterfaceC614420Nwb a;
    public C614520Nwl b;
    public boolean c;
    public int d;
    public InterfaceC614530Nwm e;

    public final InterfaceC614420Nwb getActionListener() {
        return this.a;
    }

    public final InterfaceC614530Nwm getHistoryChipInitializer() {
        return this.e;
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

    public final void setActionListener(InterfaceC614420Nwb interfaceC614420Nwb) {
        this.a = interfaceC614420Nwb;
    }

    public final void setHistoryChipInitializer(InterfaceC614530Nwm interfaceC614530Nwm) {
        this.e = interfaceC614530Nwm;
    }

    private final void setupChip(HistoryChip historyChip) {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnLongClickListener(historyChip, new View.OnLongClickListener() { // from class: X.051B
            @Override // android.view.View.OnLongClickListener
            public final boolean onLongClick(View view) {
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    return LIZ(this, view);
                }
                OperateMonitor.onLongClick(view, C051B.class.getName());
                return LIZ(this, view);
            }

            public static boolean LIZ(C051B c051b, View view) {
                String simpleName;
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append(",3,");
                        sb.append(c051b.toString());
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
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.e.sto.sea.hi.HistoryView$setupChip$1", "com_bytedance_android_ec_store_search_history_HistoryView$setupChip$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onLongClick", "java/lang/Exception", ProfileManager.VERSION);
                }
                c051b.a.LJ();
                if (Boolean.TRUE != null) {
                    return true;
                }
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
            }
        });
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(historyChip, new ACListenerS27S0200000_14(this, historyChip, 0));
    }

    public final void LIZ(C614440Nwd history) {
        View viewLIZJ;
        Intrinsics.checkNotNullParameter(history, "history");
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        HistoryChip historyChip = new HistoryChip(context, HistoryChip.Style.TEXT);
        historyChip.setHistory(history);
        setupChip(historyChip);
        InterfaceC614530Nwm interfaceC614530Nwm = this.e;
        if (interfaceC614530Nwm == null || (viewLIZJ = interfaceC614530Nwm.LIZ(historyChip)) == null) {
            viewLIZJ = HistoryChip.LIZJ(historyChip);
        }
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
        int i = f;
        layoutParams.setMargins(0, 0, i, i);
        addView(viewLIZJ, 0, layoutParams);
    }

    public final void LJFF(boolean z) {
        if (this.c == z) {
            return;
        }
        if (z) {
            C614520Nwl c614520Nwl = this.b;
            if (c614520Nwl != null) {
                c614520Nwl.setVisibility(4);
            }
            InterfaceC614420Nwb interfaceC614420Nwb = this.a;
            if (interfaceC614420Nwb != null) {
                interfaceC614420Nwb.LIZJ();
            }
        } else {
            C614520Nwl c614520Nwl2 = this.b;
            if (c614520Nwl2 != null) {
                c614520Nwl2.setVisibility(0);
            }
            InterfaceC614420Nwb interfaceC614420Nwb2 = this.a;
            if (interfaceC614420Nwb2 != null) {
                interfaceC614420Nwb2.LIZIZ();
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
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.e.sto.sea.hi.HistoryView", "com_bytedance_android_ec_store_search_history_HistoryView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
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
                if ((childAt instanceof C614520Nwl) && !Intrinsics.areEqual(childAt, this.b)) {
                    if (z) {
                        C614520Nwl c614520Nwl = (C614520Nwl) childAt;
                        c614520Nwl.setVisibility(0);
                        TextView textView = c614520Nwl.getChip().b;
                        if (textView != null) {
                            TextViewCompat.setCompoundDrawablesRelativeWithIntrinsicBounds(textView, 0, 0, R.drawable.__res_0x7f085b35, 0);
                            textView.requestLayout();
                        }
                    } else {
                        TextView textView2 = ((C614520Nwl) childAt).getChip().b;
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

    public final int LIZJ(HistoryChip historyChip) {
        int childCount;
        String str;
        if (getChildCount() != 0 && (childCount = getChildCount()) >= 0) {
            int i = 0;
            while (true) {
                View childAt = getChildAt(i);
                if ((childAt instanceof C614520Nwl) && !Intrinsics.areEqual(childAt, this.b)) {
                    C614440Nwd history = ((C614520Nwl) childAt).getChip().getHistory();
                    String str2 = null;
                    if (history != null) {
                        str = history.LIZLLL;
                    } else {
                        str = null;
                    }
                    C614440Nwd history2 = historyChip.getHistory();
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
        HistoryChip chip;
        HistoryChip chip2;
        C614520Nwl c614520NwlLIZJ;
        if (this.b == null) {
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            HistoryChip historyChip = new HistoryChip(context, HistoryChip.Style.ICON);
            InterfaceC614530Nwm interfaceC614530Nwm = this.e;
            if (interfaceC614530Nwm == null || (c614520NwlLIZJ = interfaceC614530Nwm.LIZ(historyChip)) == null) {
                c614520NwlLIZJ = HistoryChip.LIZJ(historyChip);
            }
            this.b = c614520NwlLIZJ;
            TimonTransmit.android_view_View_post(this, new Runnable() { // from class: X.0Nwf
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    HistoryView historyView = this.a;
                    C614520Nwl c614520Nwl = historyView.b;
                    LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
                    int i = HistoryView.f;
                    layoutParams.setMargins(0, 0, i, i);
                    historyView.addView(c614520Nwl, layoutParams);
                }
            });
            C614520Nwl c614520Nwl = this.b;
            if (c614520Nwl != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(c614520Nwl, new ACListenerS40S0100000_2(this, 59));
            }
        }
        if (!this.c) {
            if (z) {
                C614520Nwl c614520Nwl2 = this.b;
                if (c614520Nwl2 != null && (chip2 = c614520Nwl2.getChip()) != null) {
                    chip2.LIZIZ();
                    return;
                }
                return;
            }
            C614520Nwl c614520Nwl3 = this.b;
            if (c614520Nwl3 == null || (chip = c614520Nwl3.getChip()) == null) {
                return;
            }
            chip.LIZ();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HistoryView(Context context, AttributeSet attrs) {
        super(context, attrs);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(attrs, "attrs");
        setLineSpacing(h);
        setItemSpacing(g);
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
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.ec.store.search.history.HistoryView.onLayout(boolean, int, int, int, int):void");
    }
}
