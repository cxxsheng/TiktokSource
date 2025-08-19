package com.bytedance.android.livesdk.interactivity.comment.newinput.framework;

import X.AbstractC1582200rAN;
import X.AbstractC1582700rBB;
import X.C0XNL;
import X.C1582800rBL;
import X.InterfaceC1582810rBM;
import Y.AComparatorS812S0100000_32;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS445S0000000_32;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public final class InputFunctionManager implements View.OnClickListener {
    public final AbstractC1582200rAN a;
    public final ViewGroup b;
    public final TreeMap<InputFunctionEnum, InterfaceC1582810rBM> c;
    public final TreeMap<InputFunctionEnum, InterfaceC1582810rBM> d;
    public InterfaceC1582810rBM e;
    public final List<InterfaceC1582810rBM> f;
    public final Set<InterfaceC1582810rBM> g;
    public boolean h;

    public final int LIZJ() {
        return this.d.size() + this.c.size();
    }

    public final void LIZIZ() {
        TreeMap<InputFunctionEnum, InterfaceC1582810rBM> treeMap = this.c;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry<InputFunctionEnum, InterfaceC1582810rBM> entry : treeMap.entrySet()) {
            if (entry.getValue().LJIIIZ() == 2) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        Iterator it = linkedHashMap.entrySet().iterator();
        boolean z = false;
        while (it.hasNext()) {
            if (((InterfaceC1582810rBM) ((Map.Entry) it.next()).getValue()).LJI()) {
                z = true;
            }
        }
        TreeMap<InputFunctionEnum, InterfaceC1582810rBM> treeMap2 = this.d;
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        for (Map.Entry<InputFunctionEnum, InterfaceC1582810rBM> entry2 : treeMap2.entrySet()) {
            if (entry2.getValue().LJIIIZ() == 2) {
                linkedHashMap2.put(entry2.getKey(), entry2.getValue());
            }
        }
        Iterator it2 = linkedHashMap2.entrySet().iterator();
        while (it2.hasNext()) {
            if (((InterfaceC1582810rBM) ((Map.Entry) it2.next()).getValue()).LJI()) {
                z = true;
            }
        }
        InterfaceC1582810rBM interfaceC1582810rBM = this.e;
        if (interfaceC1582810rBM != null) {
            interfaceC1582810rBM.LJIIJ(z, true);
        }
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ(this, view);
        } else {
            OperateMonitor.onClick(view, InputFunctionManager.class.getName());
            LIZ(this, view);
        }
    }

    public final void LJ(AbstractC1582700rBB behavior) {
        View view;
        Intrinsics.checkNotNullParameter(behavior, "behavior");
        if (behavior.LJIIJJI() != InputFunctionType.Function && (view = behavior.getView()) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, this);
        }
        int i = C1582800rBL.LIZ[behavior.LJIIJJI().ordinal()];
        if (i != 1) {
            if (i != 2) {
                this.c.put(behavior.LIZ, behavior);
            } else {
                this.e = behavior;
            }
        } else {
            this.d.put(behavior.LIZ, behavior);
        }
        behavior.LIZIZ(this.a);
    }

    public final int LIZLLL(InputFunctionEnum symbol) {
        Intrinsics.checkNotNullParameter(symbol, "symbol");
        for (Map.Entry<InputFunctionEnum, InterfaceC1582810rBM> entry : this.c.entrySet()) {
            if (entry.getKey() == symbol) {
                return entry.getValue().LJIIIZ();
            }
        }
        for (Map.Entry<InputFunctionEnum, InterfaceC1582810rBM> entry2 : this.d.entrySet()) {
            if (entry2.getKey() == symbol) {
                return entry2.getValue().LJIIIZ();
            }
        }
        return 1;
    }

    public InputFunctionManager(AbstractC1582200rAN inputPanelBridges, ViewGroup container) {
        Intrinsics.checkNotNullParameter(inputPanelBridges, "inputPanelBridges");
        Intrinsics.checkNotNullParameter(container, "container");
        this.a = inputPanelBridges;
        this.b = container;
        this.c = new TreeMap<>(new AComparatorS812S0100000_32((Function2) AFLambdaS445S0000000_32.get$arr$(20), 9));
        this.d = new TreeMap<>(new AComparatorS812S0100000_32((Function2) AFLambdaS445S0000000_32.get$arr$(21), 9));
        this.f = new ArrayList();
        this.g = new LinkedHashSet();
    }

    public static void LIZ(InputFunctionManager inputFunctionManager, View view) {
        String simpleName;
        Object tag;
        Object tag2;
        Iterator<Map.Entry<InputFunctionEnum, InterfaceC1582810rBM>> it = inputFunctionManager.c.entrySet().iterator();
        while (true) {
            simpleName = null;
            if (it.hasNext()) {
                Map.Entry<InputFunctionEnum, InterfaceC1582810rBM> next = it.next();
                if (view != null) {
                    tag2 = view.getTag();
                } else {
                    tag2 = null;
                }
                if (tag2 == next.getKey()) {
                    next.getValue().LIZLLL(view, inputFunctionManager.a);
                    break;
                }
            } else {
                Iterator<Map.Entry<InputFunctionEnum, InterfaceC1582810rBM>> it2 = inputFunctionManager.d.entrySet().iterator();
                while (true) {
                    if (it2.hasNext()) {
                        Map.Entry<InputFunctionEnum, InterfaceC1582810rBM> next2 = it2.next();
                        if (view != null) {
                            tag = view.getTag();
                        } else {
                            tag = null;
                        }
                        if (tag == next2.getKey()) {
                            next2.getValue().LIZLLL(view, inputFunctionManager.a);
                            break;
                        }
                    }
                }
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(inputFunctionManager.toString());
                sb.append(',');
                if (view != null) {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.int.com4.new18.fra1.InputFunctionManager", "com_bytedance_android_livesdk_interactivity_comment_newinput_framework_InputFunctionManager_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }
}
