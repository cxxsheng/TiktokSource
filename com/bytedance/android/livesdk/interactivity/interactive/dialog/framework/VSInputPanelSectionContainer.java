package com.bytedance.android.livesdk.interactivity.interactive.dialog.framework;

import X.AbstractC1607460rp7;
import X.AbstractC1607590rpK;
import X.AnonymousClass0731;
import X.C0XNL;
import X.C1303204wd;
import X.C1503405np;
import X.C1582890rBU;
import X.C1607340rov;
import X.C1621630sBy;
import X.C289910BHu;
import X.InterfaceC1607360rox;
import X.InterfaceC1607370roy;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.EditText;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.live.common.keyboard.KeyBoardObserver;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.livesdk.chatroom.vs_base.base.setting.VSSettingKeys;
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
public final class VSInputPanelSectionContainer extends FrameLayout implements KeyBoardObserver {
    public static final int k = UtilityKotlinExtentionsKt.LJIIJ(275);
    public final Set<VSInputSectionType> a;
    public VSInputSectionType b;
    public VSInputSectionType c;
    public boolean d;
    public int e;
    public AbstractC1607590rpK f;
    public final HashMap<VSInputSectionType, View> g;
    public final HashMap<VSInputSectionType, InterfaceC1607360rox> h;
    public final HashMap<VSInputSectionType, AbstractC1607460rp7> i;
    public final CopyOnWriteArrayList<InterfaceC1607370roy> j;

    public final VSInputSectionType getCurrentSectionType() {
        return this.b;
    }

    public final int getKeyboardHeight() {
        return this.e;
    }

    public final HashMap<VSInputSectionType, AbstractC1607460rp7> getSectionControllers() {
        return this.i;
    }

    public final HashMap<VSInputSectionType, InterfaceC1607360rox> getSectionProviders() {
        return this.h;
    }

    private final boolean getSupportKeyboard() {
        return this.a.contains(VSInputSectionType.KEYBOARD);
    }

    public final View getCurrentSectionView() {
        return this.g.get(this.b);
    }

    public final void LIZJ() {
        Iterator<Map.Entry<VSInputSectionType, View>> it = this.g.entrySet().iterator();
        while (it.hasNext()) {
            UtilityKotlinExtentionsKt.LJIJI(it.next().getValue());
        }
    }

    public final void setCanBlockTouchEvent(boolean z) {
        this.d = z;
    }

    public final void setSupportSections(Set<? extends VSInputSectionType> sections) {
        Intrinsics.checkNotNullParameter(sections, "sections");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(this);
        this.a.clear();
        this.a.add(VSInputSectionType.NONE);
        this.a.addAll(sections);
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        boolean zOnInterceptTouchEvent;
        if (this.d) {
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
                CatcherTrace.reportThrowable(e, "c.b.a.li.int.int5.di.fra1.VSInputPanelSectionContainer", "com_bytedance_android_livesdk_interactivity_interactive_dialog_framework_VSInputPanelSectionContainer_com_bytedance_android_replay_business_touch_TouchEventLancet_onInterceptTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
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
                CatcherTrace.reportThrowable(e, "c.b.a.li.int.int5.di.fra1.VSInputPanelSectionContainer", "com_bytedance_android_livesdk_interactivity_interactive_dialog_framework_VSInputPanelSectionContainer_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void LIZIZ(VSInputSectionType vSInputSectionType, VSInputSectionType vSInputSectionType2) {
        InterfaceC1607360rox interfaceC1607360rox = this.h.get(vSInputSectionType2);
        if (interfaceC1607360rox != null) {
            interfaceC1607360rox.LJ();
        }
        InterfaceC1607360rox interfaceC1607360rox2 = this.h.get(vSInputSectionType);
        if (interfaceC1607360rox2 != null) {
            interfaceC1607360rox2.LIZ();
        }
        Iterator<InterfaceC1607370roy> it = this.j.iterator();
        while (it.hasNext()) {
            InterfaceC1607370roy next = it.next();
            this.g.get(vSInputSectionType);
            this.g.get(vSInputSectionType2);
            next.LIZ(vSInputSectionType, vSInputSectionType2);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VSInputPanelSectionContainer(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        VSInputSectionType vSInputSectionType = VSInputSectionType.NONE;
        this.a = SetsKt__SetsKt.hashSetOf(vSInputSectionType);
        this.b = vSInputSectionType;
        this.c = vSInputSectionType;
        this.g = new HashMap<>();
        this.h = new HashMap<>();
        this.i = new HashMap<>();
        this.j = new CopyOnWriteArrayList<>();
        new CopyOnWriteArrayList();
        LIZLLL(this, vSInputSectionType, null, 4);
    }

    public final void LIZ(AbstractC1607590rpK panelBridge, InterfaceC1607360rox provider) {
        Intrinsics.checkNotNullParameter(panelBridge, "panelBridge");
        Intrinsics.checkNotNullParameter(provider, "provider");
        VSInputSectionType vSInputSectionTypeLIZIZ = provider.LIZIZ();
        View viewLJIIIZ = provider.LJIIIZ(panelBridge);
        if (viewLJIIIZ == null) {
            return;
        }
        if (!this.a.contains(vSInputSectionTypeLIZIZ)) {
            provider.LJI(vSInputSectionTypeLIZIZ, viewLJIIIZ);
            return;
        }
        if (this.g.get(vSInputSectionTypeLIZIZ) != null) {
            return;
        }
        this.f = panelBridge;
        this.h.put(vSInputSectionTypeLIZIZ, provider);
        this.g.put(vSInputSectionTypeLIZIZ, viewLJIIIZ);
        this.i.put(vSInputSectionTypeLIZIZ, provider.LIZJ());
        addView(viewLJIIIZ);
        viewLJIIIZ.setVisibility(8);
    }

    @Override // com.bytedance.android.live.common.keyboard.KeyBoardObserver
    public final void updateSoftKeyboardState(boolean z, int i) {
        int iLIZ;
        if (z) {
            if (i < C1621630sBy.LJIL()) {
                if (VSSettingKeys.LIVE_INPUT_KEYBOARD_HEIGHT_STATUS_BAR_ADJUST.getValue().booleanValue()) {
                    iLIZ = C1503405np.LIZ(getContext());
                } else {
                    iLIZ = 0;
                }
                if (this.e <= 0) {
                    this.e = i - iLIZ;
                }
                AbstractC1607590rpK abstractC1607590rpK = this.f;
                if (abstractC1607590rpK != null) {
                    abstractC1607590rpK.LJIJJ();
                    PluginProperty<Integer> pluginProperty = AnonymousClass0731.LJIJJ;
                    Integer numValueOf = Integer.valueOf(this.e);
                    pluginProperty.getClass();
                    C289910BHu.LJ(pluginProperty, numValueOf);
                } else {
                    PluginProperty<Integer> pluginProperty2 = AnonymousClass0731.LJIJJLI;
                    Integer numValueOf2 = Integer.valueOf(this.e);
                    pluginProperty2.getClass();
                    C289910BHu.LJ(pluginProperty2, numValueOf2);
                }
            }
            VSInputSectionType vSInputSectionType = this.b;
            VSInputSectionType vSInputSectionType2 = this.c;
            VSInputSectionType vSInputSectionType3 = VSInputSectionType.KEYBOARD;
            if (vSInputSectionType2 == vSInputSectionType3) {
                this.c = VSInputSectionType.NONE;
            }
            this.b = vSInputSectionType3;
            LIZJ();
            UtilityKotlinExtentionsKt.LJIJI(this);
            LIZIZ(vSInputSectionType, this.b);
            return;
        }
        VSInputSectionType vSInputSectionType4 = this.b;
        VSInputSectionType vSInputSectionType5 = VSInputSectionType.KEYBOARD;
        if (vSInputSectionType4 != vSInputSectionType5) {
            return;
        }
        View view = this.g.get(this.c);
        if (view != null) {
            UtilityKotlinExtentionsKt.LJIL(view);
        }
        this.b = this.c;
        this.c = VSInputSectionType.NONE;
        UtilityKotlinExtentionsKt.LJIL(this);
        LIZIZ(vSInputSectionType5, this.b);
    }

    public static void LIZLLL(VSInputPanelSectionContainer vSInputPanelSectionContainer, VSInputSectionType sectionType, EditText editText, int i) {
        boolean z;
        VSInputSectionType vSInputSectionType;
        View view;
        EditText editText2 = null;
        if ((i & 2) != 0) {
            editText = null;
        }
        if ((i & 4) != 0) {
            z = true;
        } else {
            z = false;
        }
        vSInputPanelSectionContainer.getClass();
        Intrinsics.checkNotNullParameter(sectionType, "sectionType");
        if (vSInputPanelSectionContainer.a.contains(sectionType) && (vSInputSectionType = vSInputPanelSectionContainer.b) != sectionType) {
            vSInputPanelSectionContainer.c = sectionType;
            if (editText == null) {
                AbstractC1607590rpK abstractC1607590rpK = vSInputPanelSectionContainer.f;
                if (abstractC1607590rpK != null) {
                    editText2 = abstractC1607590rpK.LJFF;
                }
            } else {
                editText2 = editText;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("switch to section: ");
            sb.append(sectionType.getTypeName());
            sb.append(", current panel: ");
            sb.append(vSInputPanelSectionContainer.b.getTypeName());
            C1582890rBU.LIZIZ(StringBuilderCache.release(sb));
            int i2 = C1607340rov.LIZ[sectionType.ordinal()];
            if (i2 != 1) {
                if (i2 != 2) {
                    if (vSInputPanelSectionContainer.b == VSInputSectionType.KEYBOARD) {
                        C1303204wd.LIZ(vSInputPanelSectionContainer.getContext(), editText2);
                        return;
                    }
                    vSInputPanelSectionContainer.LIZJ();
                    if (z && (view = vSInputPanelSectionContainer.g.get(vSInputPanelSectionContainer.c)) != null) {
                        UtilityKotlinExtentionsKt.LJIL(view);
                    }
                    vSInputPanelSectionContainer.c = VSInputSectionType.NONE;
                    vSInputPanelSectionContainer.b = sectionType;
                    UtilityKotlinExtentionsKt.LJIL(vSInputPanelSectionContainer);
                    vSInputPanelSectionContainer.LIZIZ(vSInputSectionType, sectionType);
                    return;
                }
                C1303204wd.LIZIZ(vSInputPanelSectionContainer.getContext(), editText2);
                return;
            }
            vSInputPanelSectionContainer.b = VSInputSectionType.NONE;
            if (vSInputPanelSectionContainer.getSupportKeyboard()) {
                C1303204wd.LIZ(vSInputPanelSectionContainer.getContext(), editText2);
            }
            UtilityKotlinExtentionsKt.LJIJI(vSInputPanelSectionContainer);
        }
    }
}
