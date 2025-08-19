package com.bytedance.android.livesdk.interactivity.comment.newinput.framework;

import X.AbstractC1581920r9v;
import X.AbstractC1582200rAN;
import X.C0XNL;
import X.C1303204wd;
import X.C1582570rAy;
import X.C1582890rBU;
import X.C1621630sBy;
import X.C289910BHu;
import X.InterfaceC1582650rB6;
import X.InterfaceC1582660rB7;
import X.InterfaceC1582680rB9;
import X.InterfaceC1584170rDY;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.EditText;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.live.common.keyboard.KeyBoardObserver;
import com.bytedance.android.live.core.utils.LayoutParamExtensionsKt;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.livesdk.sharedpref.PluginProperty;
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
public final class InputPanelSectionContainer extends FrameLayout implements KeyBoardObserver {

    /* renamed from: m, reason: collision with root package name */
    public static final int f6609m = UtilityKotlinExtentionsKt.LJIIJ(275);
    public static final Set<InputSectionType> n = SetsKt__SetsKt.setOf((Object[]) new InputSectionType[]{InputSectionType.DANMAKU, InputSectionType.CONTENT, InputSectionType.CONTROL_PORTRAIT, InputSectionType.SEND_PORTRAIT, InputSectionType.MENTION});
    public final Set<InputSectionType> a;
    public InputSectionType b;
    public InputSectionType c;
    public InputSectionType d;
    public boolean e;
    public int f;
    public AbstractC1582200rAN g;
    public final HashMap<InputSectionType, View> h;
    public final HashMap<InputSectionType, InterfaceC1582650rB6<?, ?>> i;
    public final HashMap<InputSectionType, AbstractC1581920r9v> j;
    public final CopyOnWriteArrayList<InterfaceC1582660rB7> k;
    public final CopyOnWriteArrayList<InterfaceC1582680rB9> l;

    public final InputSectionType getCurrentSectionType() {
        return this.b;
    }

    public final int getKeyboardHeight() {
        return this.f;
    }

    public final HashMap<InputSectionType, AbstractC1581920r9v> getSectionControllers() {
        return this.j;
    }

    public final HashMap<InputSectionType, InterfaceC1582650rB6<?, ?>> getSectionProviders() {
        return this.i;
    }

    private final boolean getSupportKeyboard() {
        return this.a.contains(InputSectionType.KEYBOARD);
    }

    public final View getCurrentSectionView() {
        return this.h.get(this.b);
    }

    public final void LIZLLL() {
        Iterator<Map.Entry<InputSectionType, View>> it = this.h.entrySet().iterator();
        while (it.hasNext()) {
            UtilityKotlinExtentionsKt.LJIJI(it.next().getValue());
        }
    }

    public final void setCanBlockTouchEvent(boolean z) {
        this.e = z;
    }

    public final void setSupportSections(Set<? extends InputSectionType> sections) {
        Intrinsics.checkNotNullParameter(sections, "sections");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(this);
        this.a.clear();
        this.a.add(InputSectionType.NONE);
        this.a.addAll(sections);
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        boolean zOnInterceptTouchEvent;
        if (this.e) {
            zOnInterceptTouchEvent = true;
        } else {
            zOnInterceptTouchEvent = super.onInterceptTouchEvent(motionEvent);
        }
        Boolean boolValueOf = Boolean.valueOf(zOnInterceptTouchEvent);
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZIZ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.li.int.com4.new18.fra1.InputPanelSectionContainer", "com_bytedance_android_livesdk_interactivity_comment_newinput_framework_InputPanelSectionContainer_com_bytedance_android_replay_business_touch_TouchEventLancet_onInterceptTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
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
                CatcherTrace.reportThrowable(e, "c.b.a.li.int.com4.new18.fra1.InputPanelSectionContainer", "com_bytedance_android_livesdk_interactivity_comment_newinput_framework_InputPanelSectionContainer_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void LIZIZ(InputSectionType inputSectionType, InputSectionType inputSectionType2) {
        InterfaceC1582650rB6<?, ?> interfaceC1582650rB6 = this.i.get(inputSectionType2);
        if (interfaceC1582650rB6 != null) {
            interfaceC1582650rB6.LJ();
        }
        InterfaceC1582650rB6<?, ?> interfaceC1582650rB62 = this.i.get(inputSectionType);
        if (interfaceC1582650rB62 != null) {
            interfaceC1582650rB62.LIZ();
        }
        Iterator<InterfaceC1582660rB7> it = this.k.iterator();
        while (it.hasNext()) {
            InterfaceC1582660rB7 next = it.next();
            this.h.get(inputSectionType);
            this.h.get(inputSectionType2);
            next.LIZ(inputSectionType, inputSectionType2);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InputPanelSectionContainer(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        InputSectionType inputSectionType = InputSectionType.NONE;
        this.a = SetsKt__SetsKt.hashSetOf(inputSectionType);
        this.b = inputSectionType;
        this.c = inputSectionType;
        this.d = inputSectionType;
        this.h = new HashMap<>();
        this.i = new HashMap<>();
        this.j = new HashMap<>();
        this.k = new CopyOnWriteArrayList<>();
        this.l = new CopyOnWriteArrayList<>();
        LJ(this, inputSectionType, null, false, 4);
    }

    public final void LIZ(AbstractC1582200rAN panelBridge, InterfaceC1582650rB6<?, ?> provider) {
        View viewLJII;
        Intrinsics.checkNotNullParameter(panelBridge, "panelBridge");
        Intrinsics.checkNotNullParameter(provider, "provider");
        InputSectionType inputSectionTypeLIZIZ = provider.LIZIZ();
        if (!this.a.contains(inputSectionTypeLIZIZ) || this.h.get(inputSectionTypeLIZIZ) != null) {
            return;
        }
        this.g = panelBridge;
        this.i.put(inputSectionTypeLIZIZ, provider);
        if (!n.contains(inputSectionTypeLIZIZ) || (viewLJII = provider.LJII(panelBridge)) == null) {
            return;
        }
        this.j.put(inputSectionTypeLIZIZ, provider.LIZJ());
        this.h.put(inputSectionTypeLIZIZ, viewLJII);
        addView(viewLJII);
        viewLJII.setVisibility(8);
    }

    @Override // com.bytedance.android.live.common.keyboard.KeyBoardObserver
    public final void updateSoftKeyboardState(boolean z, int i) {
        if (z) {
            if (i < C1621630sBy.LJIL()) {
                this.f = i;
                AbstractC1582200rAN abstractC1582200rAN = this.g;
                if (abstractC1582200rAN != null && abstractC1582200rAN.LJJLI()) {
                    PluginProperty<Integer> pluginProperty = InterfaceC1584170rDY.LJIIJJI;
                    Integer numValueOf = Integer.valueOf(this.f);
                    pluginProperty.getClass();
                    C289910BHu.LJ(pluginProperty, numValueOf);
                } else {
                    PluginProperty<Integer> pluginProperty2 = InterfaceC1584170rDY.LJIIL;
                    Integer numValueOf2 = Integer.valueOf(this.f);
                    pluginProperty2.getClass();
                    C289910BHu.LJ(pluginProperty2, numValueOf2);
                }
            }
            InputSectionType inputSectionType = this.b;
            InputSectionType inputSectionType2 = this.c;
            InputSectionType inputSectionType3 = InputSectionType.KEYBOARD;
            if (inputSectionType2 == inputSectionType3) {
                this.c = InputSectionType.NONE;
            }
            this.b = inputSectionType3;
            LIZLLL();
            UtilityKotlinExtentionsKt.LJIJI(this);
            LIZIZ(inputSectionType, this.b);
            return;
        }
        InputSectionType inputSectionType4 = this.b;
        InputSectionType inputSectionType5 = InputSectionType.KEYBOARD;
        if (inputSectionType4 != inputSectionType5) {
            return;
        }
        View view = this.h.get(this.c);
        if (view != null) {
            UtilityKotlinExtentionsKt.LJIL(view);
        }
        this.b = this.c;
        this.c = InputSectionType.NONE;
        UtilityKotlinExtentionsKt.LJIL(this);
        LIZIZ(inputSectionType5, this.b);
    }

    public final void LIZJ(InputSectionType sectionType, EditText editText, boolean z) {
        InputSectionType inputSectionType;
        Intrinsics.checkNotNullParameter(sectionType, "sectionType");
        if (!this.a.contains(sectionType) || this.b == sectionType) {
            return;
        }
        if (z) {
            this.d = sectionType;
            View view = this.h.get(sectionType);
            if (view != null) {
                LayoutParamExtensionsKt.LJIIJ(view, getHeight());
                view.bringToFront();
            }
            View view2 = this.h.get(this.d);
            if (view2 != null) {
                UtilityKotlinExtentionsKt.LJIL(view2);
            }
            if (editText != null) {
                editText.setClickable(false);
            }
        } else {
            View view3 = this.h.get(this.d);
            if (view3 != null) {
                UtilityKotlinExtentionsKt.LJIJI(view3);
            }
            this.d = InputSectionType.NONE;
            if (editText != null) {
                editText.setClickable(true);
            }
        }
        InputSectionType inputSectionType2 = this.b;
        InputSectionType inputSectionType3 = this.d;
        HashMap<InputSectionType, InterfaceC1582650rB6<?, ?>> map = this.i;
        if (z) {
            inputSectionType = inputSectionType3;
        } else {
            inputSectionType = inputSectionType2;
        }
        InterfaceC1582650rB6<?, ?> interfaceC1582650rB6 = map.get(inputSectionType);
        if (interfaceC1582650rB6 != null) {
            interfaceC1582650rB6.LJI(z);
        }
        Iterator<InterfaceC1582680rB9> it = this.l.iterator();
        while (it.hasNext()) {
            InterfaceC1582680rB9 next = it.next();
            this.h.get(inputSectionType2);
            this.h.get(inputSectionType3);
            next.LIZ();
        }
    }

    public static void LJ(InputPanelSectionContainer inputPanelSectionContainer, InputSectionType sectionType, EditText editText, boolean z, int i) {
        InputSectionType inputSectionType;
        View view;
        InterfaceC1582650rB6<?, ?> interfaceC1582650rB6;
        AbstractC1582200rAN abstractC1582200rAN;
        EditText editText2 = null;
        if ((i & 2) != 0) {
            editText = null;
        }
        if ((i & 4) != 0) {
            z = true;
        }
        inputPanelSectionContainer.getClass();
        Intrinsics.checkNotNullParameter(sectionType, "sectionType");
        if (inputPanelSectionContainer.a.contains(sectionType) && (inputSectionType = inputPanelSectionContainer.b) != sectionType) {
            inputPanelSectionContainer.c = sectionType;
            if (editText == null) {
                AbstractC1582200rAN abstractC1582200rAN2 = inputPanelSectionContainer.g;
                if (abstractC1582200rAN2 != null) {
                    editText2 = abstractC1582200rAN2.LJIIIZ;
                }
            } else {
                editText2 = editText;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("switch to section: ");
            sb.append(sectionType.getTypeName());
            sb.append(", current panel: ");
            sb.append(inputPanelSectionContainer.b.getTypeName());
            C1582890rBU.LIZJ(StringBuilderCache.release(sb), true);
            C1582890rBU.LIZLLL = sectionType.getTypeName();
            int i2 = C1582570rAy.LIZ[sectionType.ordinal()];
            if (i2 != 1) {
                if (i2 != 2) {
                    if (inputPanelSectionContainer.h.get(sectionType) == null && (interfaceC1582650rB6 = inputPanelSectionContainer.i.get(sectionType)) != null && (abstractC1582200rAN = inputPanelSectionContainer.g) != null) {
                        View viewLJII = interfaceC1582650rB6.LJII(abstractC1582200rAN);
                        if (viewLJII != null) {
                            inputPanelSectionContainer.j.put(sectionType, interfaceC1582650rB6.LIZJ());
                            inputPanelSectionContainer.h.put(sectionType, viewLJII);
                            inputPanelSectionContainer.addView(viewLJII);
                            viewLJII.setVisibility(8);
                        } else {
                            return;
                        }
                    }
                    if (inputPanelSectionContainer.b == InputSectionType.KEYBOARD) {
                        C1303204wd.LIZ(inputPanelSectionContainer.getContext(), editText2);
                        return;
                    }
                    inputPanelSectionContainer.LIZLLL();
                    if (z && (view = inputPanelSectionContainer.h.get(inputPanelSectionContainer.c)) != null) {
                        UtilityKotlinExtentionsKt.LJIL(view);
                    }
                    inputPanelSectionContainer.c = InputSectionType.NONE;
                    inputPanelSectionContainer.b = sectionType;
                    UtilityKotlinExtentionsKt.LJIL(inputPanelSectionContainer);
                    inputPanelSectionContainer.LIZIZ(inputSectionType, sectionType);
                    return;
                }
                C1303204wd.LIZIZ(inputPanelSectionContainer.getContext(), editText2);
                C1582890rBU.LIZLLL = "keyboard";
                return;
            }
            inputPanelSectionContainer.b = InputSectionType.NONE;
            if (inputPanelSectionContainer.getSupportKeyboard()) {
                C1303204wd.LIZ(inputPanelSectionContainer.getContext(), editText2);
            }
            UtilityKotlinExtentionsKt.LJIJI(inputPanelSectionContainer);
        }
    }
}
