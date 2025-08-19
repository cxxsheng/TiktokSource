package com.bytedance.android.livesdk.interactivity.comment.input.framework;

import X.C0XNL;
import X.C1303204wd;
import X.C1503405np;
import X.C1582890rBU;
import X.C1584610rEG;
import X.C1621630sBy;
import X.C1635900sYz;
import X.InterfaceC1162204Zt;
import X.InterfaceC1576830r1i;
import X.InterfaceC1584680rEN;
import X.InterfaceC1584690rEO;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.EditText;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.live.common.keyboard.KeyBoardObserver;
import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public final class InputPanelLayout extends FrameLayout implements KeyBoardObserver {
    public PanelType a;
    public PanelType b;
    public int c;
    public final HashMap<PanelType, View> d;
    public final HashMap<PanelType, InterfaceC1584680rEN> e;
    public final CopyOnWriteArrayList<InterfaceC1584690rEO> f;
    public final Set<PanelType> g;
    public boolean h;
    public String i;

    public final PanelType getCurrentPanelType() {
        return this.a;
    }

    public final int getKeyboardHeight() {
        return this.c;
    }

    public final String getPanelLayoutName() {
        return this.i;
    }

    private final boolean getSupportKeyboard() {
        return this.g.contains(PanelType.KEYBOARD);
    }

    public final View getCurrentPanelView() {
        return this.d.get(getCurrentPanelType());
    }

    public final void setIsPortrait(boolean z) {
        this.h = z;
    }

    public final void setPanelLayoutName(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.i = str;
    }

    public final void setSupportPanels(Set<? extends PanelType> panels) {
        Intrinsics.checkNotNullParameter(panels, "panels");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(this);
        this.g.clear();
        this.g.add(PanelType.NONE);
        this.g.addAll(panels);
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
                CatcherTrace.reportThrowable(e, "c.b.a.li.int.com4.inp.fra1.InputPanelLayout", "com_bytedance_android_livesdk_interactivity_comment_input_framework_InputPanelLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InputPanelLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        PanelType panelType = PanelType.NONE;
        this.a = panelType;
        this.b = panelType;
        this.d = new HashMap<>();
        this.e = new HashMap<>();
        this.f = new CopyOnWriteArrayList<>();
        this.g = SetsKt__SetsKt.hashSetOf(panelType);
        this.i = "PanelLayout";
        LIZIZ(panelType, null);
    }

    public final void LIZ(PanelType panelType, PanelType panelType2) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.i);
        sb.append(" dispatch panel switch, previous: ");
        sb.append(panelType.getTypeName());
        sb.append(", current: ");
        sb.append(panelType2.getTypeName());
        C1582890rBU.LIZIZ(StringBuilderCache.release(sb));
        InterfaceC1584680rEN interfaceC1584680rEN = this.e.get(panelType);
        if (interfaceC1584680rEN != null) {
            interfaceC1584680rEN.onPanelClose();
        }
        InterfaceC1584680rEN interfaceC1584680rEN2 = this.e.get(panelType2);
        if (interfaceC1584680rEN2 != null) {
            interfaceC1584680rEN2.LIZ();
        }
        Iterator<InterfaceC1584690rEO> it = this.f.iterator();
        while (it.hasNext()) {
            InterfaceC1584690rEO next = it.next();
            this.d.get(panelType);
            this.d.get(panelType2);
            next.LIZ(panelType, panelType2);
        }
    }

    public final void LIZIZ(PanelType panelType, EditText editText) {
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtQH0;
        boolean z;
        Intrinsics.checkNotNullParameter(panelType, "panelType");
        if (!this.g.contains(panelType) || getCurrentPanelType() == panelType) {
            return;
        }
        PanelType currentPanelType = getCurrentPanelType();
        this.b = panelType;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.i);
        sb.append(" switch to panel: ");
        sb.append(panelType.getTypeName());
        sb.append(", current panel: ");
        sb.append(getCurrentPanelType().getTypeName());
        C1582890rBU.LIZIZ(StringBuilderCache.release(sb));
        InterfaceC1576830r1i interfaceC1576830r1iLJIIJJI = C1635900sYz.LJIIJJI();
        if (interfaceC1576830r1iLJIIJJI != null && (interfaceC1162204ZtQH0 = interfaceC1576830r1iLJIIJJI.QH0()) != null) {
            if (panelType == PanelType.EMOJI) {
                z = true;
            } else {
                z = false;
            }
            interfaceC1162204ZtQH0.setValue(Boolean.valueOf(z));
        }
        int i = C1584610rEG.LIZ[panelType.ordinal()];
        if (i != 1) {
            if (i != 2) {
                InterfaceC1584680rEN interfaceC1584680rEN = this.e.get(panelType);
                if (interfaceC1584680rEN != null) {
                    interfaceC1584680rEN.LIZJ();
                    if (getCurrentPanelType() == PanelType.KEYBOARD) {
                        C1303204wd.LIZ(getContext(), editText);
                        return;
                    }
                    View view = this.d.get(getCurrentPanelType());
                    if (view != null) {
                        UtilityKotlinExtentionsKt.LJIJI(view);
                    }
                    View view2 = this.d.get(this.b);
                    if (view2 != null) {
                        UtilityKotlinExtentionsKt.LJIL(view2);
                    }
                    this.b = PanelType.NONE;
                    this.a = panelType;
                    UtilityKotlinExtentionsKt.LJIL(this);
                    LIZ(currentPanelType, getCurrentPanelType());
                    return;
                }
                return;
            }
            C1303204wd.LIZIZ(getContext(), editText);
            return;
        }
        PanelType panelType2 = PanelType.NONE;
        this.a = panelType2;
        if (getSupportKeyboard()) {
            C1303204wd.LIZ(getContext(), editText);
        }
        UtilityKotlinExtentionsKt.LJIJI(this);
        if (currentPanelType != PanelType.KEYBOARD) {
            LIZ(currentPanelType, panelType2);
        }
    }

    @Override // com.bytedance.android.live.common.keyboard.KeyBoardObserver
    public final void updateSoftKeyboardState(boolean z, int i) {
        boolean z2;
        if (z) {
            int iLJIL = C1621630sBy.LJIL();
            int iLIZ = 0;
            if (this.h ? i < (iLJIL / 3) * 2 : i < iLJIL) {
                z2 = true;
            } else {
                z2 = false;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append(this.i);
            sb.append(" check keyboard valid: ");
            sb.append(z2);
            sb.append(", is portrait: ");
            sb.append(this.h);
            sb.append(", keyboard height: ");
            sb.append(i);
            sb.append(", screen height: ");
            sb.append(iLJIL);
            C1582890rBU.LIZIZ(StringBuilderCache.release(sb));
            if (z2) {
                if (new SettingKey<Boolean>() { // from class: X.07OL
                    {
                        Boolean bool = Boolean.FALSE;
                    }
                }.getValue().booleanValue()) {
                    iLIZ = C1503405np.LIZ(getContext());
                }
                this.c = i - iLIZ;
            }
            PanelType panelType = this.a;
            PanelType panelType2 = this.b;
            PanelType panelType3 = PanelType.KEYBOARD;
            if (panelType2 == panelType3) {
                this.b = PanelType.NONE;
            }
            this.a = panelType3;
            Iterator<Map.Entry<PanelType, View>> it = this.d.entrySet().iterator();
            while (it.hasNext()) {
                UtilityKotlinExtentionsKt.LJIJI(it.next().getValue());
            }
            UtilityKotlinExtentionsKt.LJIJI(this);
            LIZ(panelType, getCurrentPanelType());
            return;
        }
        PanelType currentPanelType = getCurrentPanelType();
        PanelType panelType4 = PanelType.KEYBOARD;
        if (currentPanelType == panelType4) {
            View view = this.d.get(this.b);
            if (view != null) {
                UtilityKotlinExtentionsKt.LJIL(view);
            }
            this.a = this.b;
            this.b = PanelType.NONE;
            UtilityKotlinExtentionsKt.LJIL(this);
            LIZ(panelType4, getCurrentPanelType());
        }
    }
}
