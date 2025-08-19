package com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.dynamic;

import X.AbstractC1941107cE;
import X.C078V;
import X.C078W;
import X.C1623170sES;
import X.C1623450sEu;
import X.C1673506aA;
import X.C1813906wo;
import X.C1888507Lc;
import X.C669060Q6b;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.livesdk.chatroom.event.ApmTraceEvent;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdk.utils.OrientationUtils;
import com.bytedance.android.livesdkapi.toolbar.ToolbarBehaviorData;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.memoryx.StringBuilderCache;
import com.googlecode.mp4parser.boxes.apple.TrackLoadSettingsAtom;
import java.util.ArrayList;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.ALambdaS14S1200100_3;
import kotlin.jvm.internal.ALambdaS255S0300000_32;
import kotlin.jvm.internal.ALambdaS306S0300000_32;
import kotlin.jvm.internal.ALambdaS505S0200000_32;
import kotlin.jvm.internal.ALambdaS863S0100000_32;
import kotlin.jvm.internal.ALambdaS8S1100100_3;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public final class ToolbarOperateManager {
    public final DataCenter LIZ;
    public final Lazy LIZIZ;
    public C1813906wo LIZJ;
    public final ArrayList<C1888507Lc> LIZLLL;

    public final boolean LJ() {
        Object value = this.LIZIZ.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return ((Boolean) value).booleanValue();
    }

    public ToolbarOperateManager(DataCenter dataCenter) {
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        this.LIZ = dataCenter;
        this.LIZIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS863S0100000_32(this, 91));
        this.LIZLLL = new ArrayList<>();
    }

    public final void LJI(C1888507Lc toolbarButton) {
        Intrinsics.checkNotNullParameter(toolbarButton, "toolbarButton");
        LJFF(true, false, toolbarButton, new ToolbarOperateManager$removeFromMorePanel$1(C1673506aA.LIZJ()));
    }

    public final void LJII(C1888507Lc toolbarButton) {
        Intrinsics.checkNotNullParameter(toolbarButton, "toolbarButton");
        this.LIZLLL.remove(toolbarButton);
        C078V c078vLJFF = C1673506aA.LJFF();
        Intrinsics.checkNotNull(c078vLJFF, "null cannot be cast to non-null type com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ToolbarManager");
        LJFF(false, false, toolbarButton, new ToolbarOperateManager$removeFromToolbar$1(c078vLJFF));
    }

    public final void LIZIZ(C1888507Lc toolbarButton) {
        Intrinsics.checkNotNullParameter(toolbarButton, "toolbarButton");
        if (!LIZJ(toolbarButton, "toToolbar")) {
            C1623170sES.LIZ(toolbarButton.LIZ, ToolbarReasonTag.NORMAL, " by orientation check");
            return;
        }
        C078V c078vLJFF = C1673506aA.LJFF();
        Intrinsics.checkNotNull(c078vLJFF, "null cannot be cast to non-null type com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ToolbarManager");
        LJFF(false, true, toolbarButton, new ToolbarOperateManager$addToToolbar$1(c078vLJFF));
    }

    public final void LIZ(C1888507Lc toolbarButton) {
        C1813906wo c1813906wo;
        AbstractC1941107cE abstractC1941107cE;
        Intrinsics.checkNotNullParameter(toolbarButton, "toolbarButton");
        if (!LIZJ(toolbarButton, "toMore")) {
            return;
        }
        if (C669060Q6b.LIZ.getValue().booleanValue() && (c1813906wo = this.LIZJ) != null && (abstractC1941107cE = c1813906wo.a.get(toolbarButton.LIZ)) != null && abstractC1941107cE.LJIILJJIL()) {
            LIZLLL("more", toolbarButton, new ALambdaS505S0200000_32(this, toolbarButton, 64));
        } else {
            LJFF(true, true, toolbarButton, new ToolbarOperateManager$addToMorePanel$2(C1673506aA.LIZJ()));
        }
    }

    public final boolean LIZJ(C1888507Lc c1888507Lc, String str) {
        Boolean bool = (Boolean) this.LIZ.get("data_is_portrait", (String) Boolean.TRUE);
        if (c1888507Lc.LJI == 2 && bool.booleanValue()) {
            if (c1888507Lc.LIZ == 38 && OrientationUtils.LJIIL()) {
                return true;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append(c1888507Lc);
            sb.append(" is only horizon ");
            sb.append(str);
            ALogger.d("NewToolbarLog", StringBuilderCache.release(sb));
            return false;
        }
        if (c1888507Lc.LJI != 1 || bool.booleanValue()) {
            return true;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(c1888507Lc);
        sb2.append(" is only portrait ");
        sb2.append(str);
        ALogger.d("NewToolbarLog", StringBuilderCache.release(sb2));
        return false;
    }

    public final void LIZLLL(String actionName, C1888507Lc toolbarButton, Function1<? super C1888507Lc, Unit> action) {
        Intrinsics.checkNotNullParameter(actionName, "actionName");
        Intrinsics.checkNotNullParameter(toolbarButton, "toolbarButton");
        Intrinsics.checkNotNullParameter(action, "action");
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (C1623450sEu.LIZ.getValue().booleanValue()) {
            C1623170sES.LIZJ = toolbarButton.LIZ;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("checkThenDoAction ");
        sb.append(actionName);
        sb.append(" - ");
        sb.append(toolbarButton);
        sb.append(" - ");
        sb.append(jCurrentTimeMillis);
        ALogger.i("NewToolbarLog", StringBuilderCache.release(sb));
        Lazy lazy = ToolbarComponentCheckManager.LIZ;
        DataCenter dataCenter = this.LIZ;
        ALambdaS14S1200100_3 aLambdaS14S1200100_3 = new ALambdaS14S1200100_3(actionName, toolbarButton, jCurrentTimeMillis, action, 0);
        ALambdaS8S1100100_3 aLambdaS8S1100100_3 = new ALambdaS8S1100100_3(toolbarButton, actionName, jCurrentTimeMillis, 2);
        ToolbarComponentCheckManager.LJII(dataCenter, new ALambdaS306S0300000_32(toolbarButton, (C1888507Lc) aLambdaS14S1200100_3, (Function0<Unit>) aLambdaS8S1100100_3, (Function1<? super String, Unit>) 10), new ALambdaS255S0300000_32(toolbarButton, (C1888507Lc) aLambdaS14S1200100_3, (Function0<Unit>) aLambdaS8S1100100_3, (Function1<? super String, Unit>) 14));
    }

    public final void LJFF(boolean z, boolean z2, C1888507Lc c1888507Lc, Function2<? super C1888507Lc, ? super C078W, Unit> function2) {
        String str;
        Function3 toolbarOperateManager$realInvokeFunc$1$getBehaviorFunc$2;
        String strLJIIIIZZ;
        String str2;
        String str3;
        String str4;
        String str5;
        C1813906wo c1813906wo = this.LIZJ;
        if (c1813906wo != null) {
            c1888507Lc.LJIIJJI.LIZ = Boolean.valueOf(z);
            if (z2) {
                str = "cmd_specific_behavior_loaded";
            } else {
                str = "cmd_specific_behavior_un_loaded";
            }
            if (z2) {
                toolbarOperateManager$realInvokeFunc$1$getBehaviorFunc$2 = new ToolbarOperateManager$realInvokeFunc$1$getBehaviorFunc$1(c1813906wo);
            } else {
                toolbarOperateManager$realInvokeFunc$1$getBehaviorFunc$2 = new ToolbarOperateManager$realInvokeFunc$1$getBehaviorFunc$2(c1813906wo);
            }
            Object behavior = toolbarOperateManager$realInvokeFunc$1$getBehaviorFunc$2.invoke(c1888507Lc, Boolean.valueOf(z), Boolean.valueOf(LJ()));
            String str6 = "more";
            String str7 = TrackLoadSettingsAtom.TYPE;
            String simpleName = "null";
            if (behavior != null) {
                function2.invoke(c1888507Lc, behavior);
                boolean zLJ = LJ();
                AbstractC1941107cE abstractC1941107cE = c1813906wo.a.get(c1888507Lc.LIZ);
                if (abstractC1941107cE == null || (strLJIIIIZZ = abstractC1941107cE.LJIIIIZZ(z, zLJ)) == null) {
                    strLJIIIIZZ = "null";
                }
                this.LIZ.lambda$put$1(str, new ToolbarBehaviorData(strLJIIIIZZ, z, c1888507Lc.LJIIJJI.LIZIZ, c1888507Lc.LIZ, c1888507Lc.LIZLLL));
                if (z2) {
                    boolean zLJ2 = LJ();
                    Intrinsics.checkNotNullParameter(behavior, "behavior");
                    AbstractC1941107cE abstractC1941107cE2 = c1813906wo.a.get(c1888507Lc.LIZ);
                    if (abstractC1941107cE2 != null) {
                        abstractC1941107cE2.LIZ(c1813906wo.LIZJ(c1888507Lc, z, zLJ2));
                    }
                } else {
                    boolean zLJ3 = LJ();
                    Intrinsics.checkNotNullParameter(behavior, "behavior");
                    AbstractC1941107cE abstractC1941107cE3 = c1813906wo.a.get(c1888507Lc.LIZ);
                    if (abstractC1941107cE3 != null) {
                        abstractC1941107cE3.LIZIZ(c1813906wo.LIZJ(c1888507Lc, z, zLJ3));
                    }
                }
                boolean zLJ4 = LJ();
                if (!z2) {
                    str2 = "unload";
                } else {
                    str2 = TrackLoadSettingsAtom.TYPE;
                }
                String strValueOf = String.valueOf(c1888507Lc.LIZ);
                if (z) {
                    str3 = "more";
                } else {
                    str3 = "toolbar";
                }
                if (zLJ4) {
                    str4 = "anchor";
                } else {
                    str4 = "audience";
                }
                if (c1888507Lc.LJIIJJI.LIZIZ) {
                    str5 = "msg";
                } else {
                    str5 = "room";
                }
                RxBus rxBusLIZJ = RxBus.LIZJ();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("path: ");
                sb.append(str2);
                sb.append(' ');
                sb.append(strValueOf);
                sb.append(' ');
                sb.append(str3);
                sb.append(' ');
                sb.append(str4);
                sb.append(' ');
                sb.append(str5);
                rxBusLIZJ.LIZ(new ApmTraceEvent("ToolbarCheck", StringBuilderCache.release(sb)));
            } else {
                behavior = null;
            }
            String string = c1888507Lc.toString();
            if (behavior != null) {
                simpleName = behavior.getClass().getSimpleName();
            }
            Intrinsics.checkNotNull(simpleName);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(" in ");
            if (!z) {
                str6 = "toolbar";
            }
            sb2.append(str6);
            String strRelease = StringBuilderCache.release(sb2);
            if (!z2) {
                str7 = "unload";
            }
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("realInvokeFunc ");
            sb3.append(string);
            sb3.append(' ');
            sb3.append(str7);
            sb3.append(' ');
            sb3.append(simpleName);
            sb3.append(' ');
            sb3.append(strRelease);
            ALogger.i("NewToolbarLog", StringBuilderCache.release(sb3));
        }
    }
}
