package X;

import android.view.View;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.IToolbarManager$IToolbarBehavior$CC;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ToolbarButton;
import com.bytedance.android.livesdk.ktvimpl.base.logger.KtvLoggerHelper;
import com.bytedance.android.livesdk.ktvimpl.ktvroom.view.card.KtvRoomCardWidget;
import com.bytedance.android.livesdk.reddot.RedDot;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import java.util.HashMap;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0AZT, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C0AZT implements LifecycleOwner {
    public final C0PR3 a;
    public final HashMap<ToolbarButton, C078W> b;

    @Override // androidx.lifecycle.LifecycleOwner
    public final Lifecycle getLifecycle() {
        return this.a.getLifecycle();
    }

    public C0AZT(KtvRoomCardWidget widget) {
        Intrinsics.checkNotNullParameter(widget, "widget");
        this.a = widget;
        this.b = new HashMap<>();
    }

    public final void LIZ(final ToolbarButton type) {
        Intrinsics.checkNotNullParameter(type, "type");
        final C0PR3 c0pr3 = this.a;
        C078W c078w = new C078W(c0pr3, type) { // from class: X.0C2o
            public final C0PR3 a;
            public final ToolbarButton b;
            public DataCenter c;

            @Override // X.C078W
            public final /* synthetic */ void Fq(C1888507Lc c1888507Lc) {
                IToolbarManager$IToolbarBehavior$CC.$default$onShow(c1888507Lc, this);
            }

            @Override // X.C078W
            public final /* synthetic */ void KC(C1888507Lc c1888507Lc) {
                IToolbarManager$IToolbarBehavior$CC.$default$onBehaviorUpdate(c1888507Lc, this);
            }

            @Override // X.C078W
            public final /* synthetic */ void j0(View view, DataCenter dataCenter) {
                IToolbarManager$IToolbarBehavior$CC.$default$onUnload(this, view, dataCenter);
            }

            @Override // X.C078W
            public final /* synthetic */ void onDialogClose() {
                IToolbarManager$IToolbarBehavior$CC.$default$onDialogClose(this);
            }

            @Override // X.C078W
            public final /* synthetic */ void onHide(boolean z) {
                IToolbarManager$IToolbarBehavior$CC.$default$onHide(this, z);
            }

            @Override // X.C078W
            public final /* synthetic */ RedDot q() {
                return IToolbarManager$IToolbarBehavior$CC.$default$configRedDot(this);
            }

            @Override // X.C078W
            public final /* synthetic */ void ry(ToolbarButton toolbarButton) {
                IToolbarManager$IToolbarBehavior$CC.$default$setCurToolbarButton(this, toolbarButton);
            }

            @Override // X.C078W
            public final /* synthetic */ void setAlpha(float f) {
                IToolbarManager$IToolbarBehavior$CC.$default$setAlpha(this, f);
            }

            @Override // X.C078W
            public final /* synthetic */ boolean showRedDot() {
                return IToolbarManager$IToolbarBehavior$CC.$default$showRedDot(this);
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    LIZ(this, view);
                } else {
                    OperateMonitor.onClick(view, C311430C2o.class.getName());
                    LIZ(this, view);
                }
            }

            @Override // X.C078W
            public final void qd(AbstractC1128204Mr command) {
                Intrinsics.checkNotNullParameter(command, "command");
                IToolbarManager$IToolbarBehavior$CC.$default$onCommand(this, command);
                if (C1826106ym.LIZ[this.b.ordinal()] == 1) {
                    boolean zLJIIIIZZ = C270760AcZ.LJIIIIZZ();
                    if (command instanceof C078Z) {
                        if (zLJIIIIZZ) {
                            KtvLoggerHelper.LJJJJLI("livesdk_ktv_friends_group_interact_panel_icon_show", null);
                        } else {
                            KtvLoggerHelper.LJJJJLI("livesdk_ktv_friends_group_more_function_icon_show", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("user_type", KtvLoggerHelper.LJJIJIIJIL())));
                        }
                    }
                }
            }

            {
                Intrinsics.checkNotNullParameter(type, "type");
                this.a = c0pr3;
                this.b = type;
            }

            @Override // X.C078W
            public final void LLLLLLIL(View view, DataCenter dataCenter) {
                Intrinsics.checkNotNullParameter(view, "view");
                Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
                IToolbarManager$IToolbarBehavior$CC.$default$onLoad(this, view, dataCenter);
                this.c = dataCenter;
            }

            /* JADX WARN: Removed duplicated region for block: B:31:0x008c  */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public static void LIZ(X.C311430C2o r8, android.view.View r9) {
                /*
                    Method dump skipped, instructions count: 296
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C311430C2o.LIZ(X.0C2o, android.view.View):void");
            }
        };
        if (this.b.containsKey(type)) {
            String strLIZIZ = C269880Ab9.LIZIZ();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("load ToolbarBehavior repeatedly");
            sb.append(", invoke class :");
            sb.append(C0AZT.class.getSimpleName());
            ALogger.i(strLIZIZ, StringBuilderCache.release(sb));
            return;
        }
        this.b.put(type, c078w);
        C1673506aA.LIZJ().LIZJ(c078w, type);
    }
}
