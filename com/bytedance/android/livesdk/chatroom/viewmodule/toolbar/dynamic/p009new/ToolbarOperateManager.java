package com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.dynamic.p009new;

import X.AbstractC1617200s4p;
import X.AbstractC1941107cE;
import X.C1617190s4o;
import X.C1617210s4q;
import X.C1622050sCe;
import X.C1623080sEJ;
import X.C1623170sES;
import X.C1623220sEX;
import X.C1888507Lc;
import X.C1940607c9;
import X.C313670CBe;
import X.InterfaceC1617040s4Z;
import X.InterfaceC1953607eF;
import X.InterfaceC212618182j;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.monitor.SafetyGuard;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.dynamic.ErrorReason;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.dynamic.ToolbarReasonTag;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.dynamic.container.ContainerContextEnv;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.dynamic.container.ListActionEnum;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.dynamic.container.ToolbarQuickLoader;
import com.bytedance.android.livesdk.utils.OrientationUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS132S0101000_32;
import kotlin.jvm.internal.ALambdaS14S1200100_3;
import kotlin.jvm.internal.ALambdaS505S0200000_32;
import kotlin.jvm.internal.ALambdaS863S0100000_32;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public final class ToolbarOperateManager {
    public final DataCenter LIZ;
    public final Lazy LIZIZ;
    public InterfaceC1617040s4Z LIZJ;
    public ComponentConfigManager LIZLLL;
    public final HashMap<AbstractC1617200s4p, ContainerContextEnv> LJ;
    public final ArrayList<C1888507Lc> LJFF;
    public final HashMap<Integer, Disposable> LJI;
    public C1623220sEX LJII;

    public ToolbarOperateManager(DataCenter dataCenter) {
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        this.LIZ = dataCenter;
        this.LIZIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS863S0100000_32(this, 96));
        this.LJ = new HashMap<>();
        this.LJFF = new ArrayList<>();
        this.LJI = new HashMap<>();
    }

    public final void LIZ(C1888507Lc toolbarButton) {
        AbstractC1941107cE abstractC1941107cE;
        Intrinsics.checkNotNullParameter(toolbarButton, "toolbarButton");
        if (!LIZJ(toolbarButton, "toMore")) {
            return;
        }
        ComponentConfigManager componentConfigManager = this.LIZLLL;
        if (componentConfigManager != null && (abstractC1941107cE = componentConfigManager.a.get(toolbarButton.LIZ)) != null && abstractC1941107cE.LJIILJJIL()) {
            LIZLLL("more", toolbarButton, new ALambdaS505S0200000_32(this, toolbarButton, 69), null);
        } else {
            LJI(ListActionEnum.ADD, C1617210s4q.LIZ, toolbarButton);
        }
    }

    public final void LIZIZ(C1888507Lc toolbarButton) {
        Intrinsics.checkNotNullParameter(toolbarButton, "toolbarButton");
        if (!LIZJ(toolbarButton, "toToolbar")) {
            C1623170sES.LIZ(toolbarButton.LIZ, ToolbarReasonTag.NORMAL, " by orientation check");
            C1940607c9.LIZ(String.valueOf(toolbarButton.LIZ), this.LIZ, toolbarButton.LJIIJJI.LIZIZ, ErrorReason.ORIENTATION_CHECK.getValue(), null);
        } else {
            LJI(ListActionEnum.ADD, C1617190s4o.LIZ, toolbarButton);
        }
    }

    public final void LJII(C1888507Lc toolbarButton) {
        Intrinsics.checkNotNullParameter(toolbarButton, "toolbarButton");
        this.LJFF.remove(toolbarButton);
        Disposable disposableRemove = this.LJI.remove(Integer.valueOf(toolbarButton.LIZ));
        if (disposableRemove != null) {
            disposableRemove.dispose();
        }
        LJI(ListActionEnum.REMOVE, C1617190s4o.LIZ, toolbarButton);
    }

    public final boolean LJFF(C1888507Lc toolbarButton) {
        boolean zBooleanValue;
        Intrinsics.checkNotNullParameter(toolbarButton, "toolbarButton");
        Boolean boolLJJJJZI = C313670CBe.LJI(0L, this.LIZ).LJJJJZI();
        if (boolLJJJJZI != null) {
            zBooleanValue = boolLJJJJZI.booleanValue();
        } else {
            zBooleanValue = true;
        }
        if (C1622050sCe.LIZ.getValue().LIZIZ() && zBooleanValue) {
            Object value = this.LIZIZ.getValue();
            Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
            if (!((Boolean) value).booleanValue()) {
                Set<Integer> set = ToolbarQuickLoader.LIZ;
                if (ToolbarQuickLoader.LIZ.contains(Integer.valueOf(toolbarButton.LIZ))) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return false;
    }

    public final List<C1888507Lc> LJ(AbstractC1617200s4p containerType, String key) {
        InterfaceC1953607eF<C1888507Lc> interfaceC1953607eF;
        List<C1888507Lc> listLIZIZ;
        Intrinsics.checkNotNullParameter(containerType, "containerType");
        Intrinsics.checkNotNullParameter(key, "key");
        ContainerContextEnv containerContextEnv = this.LJ.get(containerType);
        if (containerContextEnv == null || (interfaceC1953607eF = containerContextEnv.e) == null || (listLIZIZ = interfaceC1953607eF.LIZIZ(key)) == null) {
            return new ArrayList();
        }
        return listLIZIZ;
    }

    public final boolean LIZJ(final C1888507Lc toolbarButton, final String action) {
        Intrinsics.checkNotNullParameter(toolbarButton, "toolbarButton");
        Intrinsics.checkNotNullParameter(action, "action");
        Boolean bool = (Boolean) this.LIZ.get("data_is_portrait", (String) Boolean.TRUE);
        if (toolbarButton.LJI == 2 && bool.booleanValue()) {
            if (toolbarButton.LIZ == 38 && OrientationUtils.LJIIL()) {
                return true;
            }
            ALogger.d(C1623080sEJ.LIZIZ.LLIZ(), new InterfaceC212618182j() { // from class: X.0sEl
                @Override // X.InterfaceC212618182j
                public final String generate() {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(toolbarButton);
                    sb.append(" is only horizon ");
                    sb.append(action);
                    return StringBuilderCache.release(sb);
                }
            });
            return false;
        }
        if (toolbarButton.LJI != 1 || bool.booleanValue()) {
            return true;
        }
        ALogger.d(C1623080sEJ.LIZIZ.LLIZ(), new InterfaceC212618182j() { // from class: X.0sEm
            @Override // X.InterfaceC212618182j
            public final String generate() {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(toolbarButton);
                sb.append(" is only portrait ");
                sb.append(action);
                return StringBuilderCache.release(sb);
            }
        });
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00c5  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00c8  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00df  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x015e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJI(com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.dynamic.container.ListActionEnum r11, X.AbstractC1617200s4p r12, X.C1888507Lc r13) {
        /*
            Method dump skipped, instructions count: 403
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.dynamic.p009new.ToolbarOperateManager.LJI(com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.dynamic.container.ListActionEnum, X.0s4p, X.07Lc):void");
    }

    public final void LIZLLL(final String actionName, final C1888507Lc toolbarButton, Function1<? super C1888507Lc, Unit> action, final Function1<? super C1888507Lc, Unit> function1) {
        Intrinsics.checkNotNullParameter(actionName, "actionName");
        Intrinsics.checkNotNullParameter(toolbarButton, "toolbarButton");
        Intrinsics.checkNotNullParameter(action, "action");
        final long jCurrentTimeMillis = System.currentTimeMillis();
        int i = toolbarButton.LIZ;
        C1623170sES.LIZJ = i;
        if (toolbarButton.LJIIJJI.LIZIZ) {
            Disposable disposableRemove = this.LJI.remove(Integer.valueOf(i));
            if (disposableRemove != null) {
                disposableRemove.dispose();
            }
            Disposable disposableLIZLLL = C1623080sEJ.LIZIZ.LIZLLL(i, new ALambdaS132S0101000_32(this, i, 4));
            this.LJI.put(Integer.valueOf(i), disposableLIZLLL);
        }
        C1623080sEJ c1623080sEJ = C1623080sEJ.LIZIZ;
        String strLLIZ = c1623080sEJ.LLIZ();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("checkThenDoAction ");
        sb.append(actionName);
        sb.append(" - ");
        sb.append(toolbarButton);
        sb.append(" - ");
        sb.append(jCurrentTimeMillis);
        ALogger.i(strLLIZ, StringBuilderCache.release(sb));
        try {
            if (this.LJII == null) {
                c1623080sEJ.LJII(c1623080sEJ.LIZIZ(), c1623080sEJ.LJ(), "CheckManagerNewNull");
            }
            C1623220sEX c1623220sEX = this.LJII;
            if (c1623220sEX != null) {
                c1623220sEX.LJFF(actionName, toolbarButton, new ALambdaS14S1200100_3(actionName, toolbarButton, jCurrentTimeMillis, action, 1), new Function1<String, Unit>() { // from class: com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.dynamic.new.ToolbarOperateManager$checkThenDo$2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    /* JADX WARN: Multi-variable type inference failed */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(String str) {
                        String it = str;
                        Intrinsics.checkNotNullParameter(it, "it");
                        C1623170sES.LIZ(toolbarButton.LIZ, ToolbarReasonTag.COMPONENT, it);
                        Function1<C1888507Lc, Unit> function12 = function1;
                        if (function12 != null) {
                            function12.invoke(toolbarButton);
                        }
                        String strLLIZ2 = C1623080sEJ.LIZIZ.LLIZ();
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("stop action ");
                        sb2.append(actionName);
                        sb2.append(' ');
                        sb2.append(toolbarButton);
                        sb2.append(" - ");
                        sb2.append(jCurrentTimeMillis);
                        sb2.append(", reason: ");
                        sb2.append(it);
                        ALogger.i(strLLIZ2, StringBuilderCache.release(sb2));
                        return Unit.INSTANCE;
                    }
                });
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.ch.vie2.to.dy.new27.too49", "chthe2do", "java/lang/Exception", ProfileManager.VERSION);
            ALogger.e(C1623080sEJ.LIZIZ.LLIZ(), "Handle data Crash.");
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("Load ");
            sb2.append(toolbarButton.LIZ);
            sb2.append(" Component Crash.");
            C1623170sES.LIZIZ(StringBuilderCache.release(sb2));
            SafetyGuard.ensureNotReachHere(e, "NewToolbarLog Action Crash");
        }
    }
}
