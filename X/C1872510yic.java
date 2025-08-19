package X;

import Y.ACListenerS18S0200000_4;
import android.view.KeyEvent;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.locallife.tempo2.view.holder.NodeHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import defpackage.v2;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0yic, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public class C1872510yic extends AbstractC1870310yf4 {
    @Override // X.AbstractC1870310yf4
    public void LIZLLL() {
        AbstractC1870310yf4.LJIIJ(this, new String[]{"border", "border-radius", "border-top-left-radius", "border-top-right-radius", "border-bottom-right-radius", "border-bottom-left-radius", "border-color", "border-width", "border-style"}, new InterfaceC1870350yf8() { // from class: X.0yit
            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Removed duplicated region for block: B:100:? A[RETURN, SYNTHETIC] */
            /* JADX WARN: Removed duplicated region for block: B:50:0x00e1  */
            @Override // X.InterfaceC1870800yfr
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void LIZ(java.lang.Object r21, com.bytedance.locallife.tempo2.view.holder.NodeHolder r22) {
                /*
                    Method dump skipped, instructions count: 493
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C1872680yit.LIZ(java.lang.Object, com.bytedance.locallife.tempo2.view.holder.NodeHolder):void");
            }
        });
        LJIIIZ("visibility", new InterfaceC1870020yeb() { // from class: X.0yif
            @Override // X.InterfaceC1870800yfr
            public final void LIZ(String str, NodeHolder holder) {
                int i;
                Intrinsics.checkNotNullParameter(holder, "holder");
                View viewLJIILL = holder.LJIILL();
                if (viewLJIILL != null) {
                    if (Intrinsics.areEqual(str, "hidden")) {
                        i = 4;
                    } else {
                        i = 0;
                    }
                    viewLJIILL.setVisibility(i);
                }
            }
        }, null);
        AbstractC1870310yf4.LJIIJ(this, new String[]{"animation-name", "animation-duration", "animation-iteration-count", "animation-timing-function", "animation-fill-mode", "animation-direction", "animation-delay", "animation-play-state", "opacity", "background-color", "background-image", "background"}, new InterfaceC1870340yf7() { // from class: X.0yib
            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Removed duplicated region for block: B:145:0x02a4  */
            /* JADX WARN: Removed duplicated region for block: B:159:0x0300  */
            /* JADX WARN: Removed duplicated region for block: B:165:0x0311  */
            /* JADX WARN: Removed duplicated region for block: B:168:0x0317 A[ADDED_TO_REGION] */
            /* JADX WARN: Removed duplicated region for block: B:98:0x01a1 A[Catch: all -> 0x02e7, TryCatch #1 {all -> 0x02e7, blocks: (B:96:0x019b, B:101:0x01ab, B:107:0x01e2, B:99:0x01a5, B:102:0x01b3, B:104:0x01b9, B:106:0x01c0, B:108:0x01e9, B:109:0x01fd, B:98:0x01a1), top: B:177:0x0182 }] */
            @Override // X.InterfaceC1870800yfr
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void LIZ(java.lang.Object r39, final com.bytedance.locallife.tempo2.view.holder.NodeHolder r40) {
                /*
                    Method dump skipped, instructions count: 872
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C1872500yib.LIZ(java.lang.Object, com.bytedance.locallife.tempo2.view.holder.NodeHolder):void");
            }
        });
        AbstractC1870310yf4.LJII(this, "countdown-display", new InterfaceC1870020yeb() { // from class: X.0yh5
            @Override // X.InterfaceC1870800yfr
            public final void LIZ(String str, NodeHolder holder) {
                Intrinsics.checkNotNullParameter(holder, "holder");
                holder.LJIIIZ.put("countdown-display", str);
            }
        });
        AbstractC1870310yf4.LJII(this, "slot", new InterfaceC1870020yeb() { // from class: X.0ygF
            @Override // X.InterfaceC1870800yfr
            public final void LIZ(String str, NodeHolder holder) {
                String str2 = str;
                Intrinsics.checkNotNullParameter(holder, "holder");
                KeyEvent.Callback callbackLJIILL = holder.LJIILL();
                if (callbackLJIILL instanceof InterfaceC1871030ygE) {
                    ((InterfaceC1871030ygE) callbackLJIILL).setSlot(str2);
                }
            }
        });
        AbstractC1870310yf4.LJII(this, "clips-to-bounds", new InterfaceC1869990yeY() { // from class: X.0ygC
            @Override // X.InterfaceC1870800yfr
            public final void LIZ(Boolean bool, NodeHolder holder) {
                InterfaceC1871030ygE interfaceC1871030ygE;
                boolean zBooleanValue;
                Boolean bool2 = bool;
                Intrinsics.checkNotNullParameter(holder, "holder");
                KeyEvent.Callback callbackLJIILL = holder.LJIILL();
                if ((callbackLJIILL instanceof InterfaceC1871030ygE) && (interfaceC1871030ygE = (InterfaceC1871030ygE) callbackLJIILL) != null) {
                    if (bool2 != null) {
                        zBooleanValue = bool2.booleanValue();
                    } else {
                        zBooleanValue = false;
                    }
                    interfaceC1871030ygE.setClipsToBounds(zBooleanValue);
                }
            }
        });
        AbstractC1870310yf4.LJII(this, "clipsToBounds", new InterfaceC1869990yeY() { // from class: X.0yin
            @Override // X.InterfaceC1870800yfr
            public final void LIZ(Boolean bool, NodeHolder holder) {
                Intrinsics.checkNotNullParameter(holder, "holder");
            }
        });
        LJI(new String[]{"accessibility-enable", "accessibility-label", "accessibility-traits"}, new InterfaceC1870340yf7() { // from class: X.0yix
            /* JADX WARN: Removed duplicated region for block: B:39:0x00a5  */
            /* JADX WARN: Removed duplicated region for block: B:48:0x00cc  */
            @Override // X.InterfaceC1870800yfr
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void LIZ(java.lang.Object r9, com.bytedance.locallife.tempo2.view.holder.NodeHolder r10) {
                /*
                    r8 = this;
                    java.util.List r9 = (java.util.List) r9
                    java.lang.String r0 = "value"
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
                    java.lang.String r0 = "holder"
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r0)
                    android.view.View r1 = r10.LJIILL()
                    if (r1 == 0) goto L82
                    r3 = 0
                    java.lang.Object r2 = kotlin.collections.CollectionsKt.getOrNull(r9, r3)
                    kotlin.Pair r2 = (kotlin.Pair) r2
                    r6 = 0
                    if (r2 == 0) goto Lcc
                    java.lang.Object r0 = r2.getSecond()
                    java.lang.Boolean r0 = (java.lang.Boolean) r0
                    boolean r0 = r0.booleanValue()
                    if (r0 == 0) goto Lb2
                    boolean r0 = r1 instanceof X.InterfaceC1871460ygv
                    if (r0 == 0) goto Laa
                    java.lang.Boolean r4 = java.lang.Boolean.TRUE
                L2e:
                    r5 = 1
                    java.lang.Object r0 = kotlin.collections.CollectionsKt.getOrNull(r9, r5)
                    kotlin.Pair r0 = (kotlin.Pair) r0
                    if (r0 == 0) goto La8
                    java.lang.Object r3 = r0.getFirst()
                    java.lang.String r3 = (java.lang.String) r3
                L3d:
                    r2 = 2
                    java.lang.Object r0 = kotlin.collections.CollectionsKt.getOrNull(r9, r2)
                    kotlin.Pair r0 = (kotlin.Pair) r0
                    if (r0 == 0) goto L6f
                    java.lang.Object r7 = r0.getFirst()
                    java.lang.String r7 = (java.lang.String) r7
                    if (r7 == 0) goto L6f
                    int r6 = r7.hashCode()
                    r0 = -1377687758(0xffffffffade22732, float:-2.5710632E-11)
                    if (r6 == r0) goto L96
                    r0 = 3556653(0x36452d, float:4.983932E-39)
                    if (r6 == r0) goto L87
                    r0 = 100313435(0x5faa95b, float:2.3572098E-35)
                    if (r6 != r0) goto La5
                    java.lang.String r0 = "image"
                    boolean r0 = r7.equals(r0)
                    if (r0 == 0) goto La5
                    java.lang.Class<android.widget.ImageView> r0 = android.widget.ImageView.class
                    java.lang.String r6 = r0.getName()
                L6f:
                    java.lang.Boolean r0 = java.lang.Boolean.TRUE
                    boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r4, r0)
                    if (r0 == 0) goto L83
                    r1.setImportantForAccessibility(r5)
                L7a:
                    X.0nhk r0 = new X.0nhk
                    r0.<init>()
                    androidx.core.view.ViewCompat.setAccessibilityDelegate(r1, r0)
                L82:
                    return
                L83:
                    r1.setImportantForAccessibility(r2)
                    goto L7a
                L87:
                    java.lang.String r0 = "text"
                    boolean r0 = r7.equals(r0)
                    if (r0 == 0) goto La5
                    java.lang.Class<X.0ygv> r0 = X.InterfaceC1871460ygv.class
                    java.lang.String r6 = r0.getName()
                    goto L6f
                L96:
                    java.lang.String r0 = "button"
                    boolean r0 = r7.equals(r0)
                    if (r0 == 0) goto La5
                    java.lang.Class<android.widget.Button> r0 = android.widget.Button.class
                    java.lang.String r6 = r0.getName()
                    goto L6f
                La5:
                    java.lang.String r6 = ""
                    goto L6f
                La8:
                    r3 = r6
                    goto L3d
                Laa:
                    boolean r0 = r1 instanceof android.widget.ImageView
                    if (r0 == 0) goto Lcc
                    java.lang.Boolean r4 = java.lang.Boolean.TRUE
                    goto L2e
                Lb2:
                    java.lang.Object r0 = r2.getSecond()
                    java.lang.Boolean r0 = (java.lang.Boolean) r0
                    boolean r0 = r0.booleanValue()
                    if (r0 != 0) goto Lc6
                    java.lang.Object r0 = r2.getFirst()
                    boolean r3 = X.C1871320ygh.LIZ(r0)
                Lc6:
                    java.lang.Boolean r4 = java.lang.Boolean.valueOf(r3)
                    goto L2e
                Lcc:
                    r4 = r6
                    goto L2e
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C1872720yix.LIZ(java.lang.Object, com.bytedance.locallife.tempo2.view.holder.NodeHolder):void");
            }
        }, null);
        AbstractC1870310yf4.LJII(this, "id", new InterfaceC1870020yeb() { // from class: X.0yfw
            @Override // X.InterfaceC1870800yfr
            public final void LIZ(String str, NodeHolder holder) {
                String str2 = str;
                Intrinsics.checkNotNullParameter(holder, "holder");
                if (str2 == null) {
                    str2 = "";
                }
                holder.LIZLLL = str2;
            }
        });
        AbstractC1870310yf4.LJII(this, "tempo-key", new InterfaceC1870020yeb() { // from class: X.0yg3
            @Override // X.InterfaceC1870800yfr
            public final void LIZ(String str, NodeHolder holder) {
                Intrinsics.checkNotNullParameter(holder, "holder");
                holder.LJ = str;
            }
        });
        AbstractC1870310yf4.LJII(this, "lynx-test-tag", new InterfaceC1870020yeb() { // from class: X.0yil
            @Override // X.InterfaceC1870800yfr
            public final void LIZ(String str, NodeHolder holder) {
                Intrinsics.checkNotNullParameter(holder, "holder");
                View viewLJIILL = holder.LJIILL();
                if (viewLJIILL != null) {
                    viewLJIILL.setTag(str);
                }
            }
        });
        LJIIIIZZ("onClick", new InterfaceC1870330yf6() { // from class: X.08Pp
            @Override // X.InterfaceC1870330yf6
            public final void LIZ(NodeHolder holder, Function1<? super Map<String, ? extends Object>, Unit> action) {
                Intrinsics.checkNotNullParameter(holder, "holder");
                Intrinsics.checkNotNullParameter(action, "action");
                View viewLJIILL = holder.LJIILL();
                if (viewLJIILL != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewLJIILL, new ACListenerS18S0200000_4(holder, action, 80));
                }
            }
        });
        LJIIIIZZ("onAnimationEnd", new InterfaceC1870330yf6() { // from class: X.08Pr
            @Override // X.InterfaceC1870330yf6
            public final void LIZ(NodeHolder holder, Function1<? super Map<String, ? extends Object>, Unit> action) {
                Intrinsics.checkNotNullParameter(holder, "holder");
                Intrinsics.checkNotNullParameter(action, "action");
                View viewLJIILL = holder.LJIILL();
                if (viewLJIILL != null) {
                    viewLJIILL.setTag(R.id.zs3, action);
                }
            }
        });
        LJIIIIZZ("onLongClick", new InterfaceC1870330yf6() { // from class: X.08Pq
            @Override // X.InterfaceC1870330yf6
            public final void LIZ(final NodeHolder holder, final Function1<? super Map<String, ? extends Object>, Unit> action) {
                Intrinsics.checkNotNullParameter(holder, "holder");
                Intrinsics.checkNotNullParameter(action, "action");
                View viewLJIILL = holder.LJIILL();
                if (viewLJIILL != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnLongClickListener(viewLJIILL, new View.OnLongClickListener() { // from class: X.08Ph
                        @Override // android.view.View.OnLongClickListener
                        public final boolean onLongClick(View view) {
                            if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                                return LIZ(this, view);
                            }
                            OperateMonitor.onLongClick(view, ViewOnLongClickListenerC2154208Ph.class.getName());
                            return LIZ(this, view);
                        }

                        public static boolean LIZ(ViewOnLongClickListenerC2154208Ph viewOnLongClickListenerC2154208Ph, View view) {
                            String simpleName;
                            try {
                                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                                    String strLIZ = v2.LIZ();
                                    StringBuilder sb = new StringBuilder();
                                    sb.append(System.currentTimeMillis());
                                    sb.append(",3,");
                                    sb.append(viewOnLongClickListenerC2154208Ph.toString());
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
                                CatcherTrace.reportThrowable(e, "c.b.lo.tempo2.w.TempoViewWidgetBuilder$initWidget$14$1", "com_bytedance_locallife_tempo2_widget_TempoViewWidgetBuilder$initWidget$14$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onLongClick", "java/lang/Exception", ProfileManager.VERSION);
                            }
                            viewOnLongClickListenerC2154208Ph.getClass();
                            LinkedHashMap linkedHashMap = new LinkedHashMap();
                            linkedHashMap.put("id", holder.LIZLLL);
                            Map<String, Object> mapLIZ = C1869800yeF.LIZ(holder);
                            if (mapLIZ != null) {
                                linkedHashMap.put("nodeData", mapLIZ);
                            }
                            action.invoke(linkedHashMap);
                            if (Boolean.TRUE != null) {
                                return true;
                            }
                            throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
                        }
                    });
                }
            }
        });
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1872510yic(String name) {
        super(name);
        Intrinsics.checkNotNullParameter(name, "name");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void LJIIJJI(View view, String str) {
        InterfaceC1871030ygE interfaceC1871030ygE;
        Integer numLIZIZ = C2404891IyS.LIZIZ(str);
        if (numLIZIZ != null) {
            int iIntValue = numLIZIZ.intValue();
            if ((view instanceof InterfaceC1871030ygE) && (interfaceC1871030ygE = (InterfaceC1871030ygE) view) != null) {
                interfaceC1871030ygE.setShaderIDrawer(null);
            }
            view.setBackgroundColor(iIntValue);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void LJIIL(View view, String str, List list) throws Throwable {
        InterfaceC1872950yjK interfaceC1872950yjKLIZ;
        if (view instanceof InterfaceC1871030ygE) {
            InterfaceC1871030ygE interfaceC1871030ygE = (InterfaceC1871030ygE) view;
            if (Intrinsics.areEqual(str, "linear-gradient")) {
                interfaceC1872950yjKLIZ = C1873000yjP.LIZ(list);
            } else if (Intrinsics.areEqual(str, "radial-gradient")) {
                interfaceC1872950yjKLIZ = C1872990yjO.LIZ(list);
            } else {
                interfaceC1872950yjKLIZ = null;
            }
            interfaceC1871030ygE.setShaderIDrawer(interfaceC1872950yjKLIZ);
            view.setBackgroundColor(0);
        }
    }
}
