package X;

import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ToolbarButton;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.bubble.BubbleEnv;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.bubble.utils.MorePanelBubbleAlog;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar_behavior.command.IconBubbleCommand;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.KVData;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.07D7, reason: invalid class name */
/* loaded from: classes34.dex */
public final class C07D7 extends AbstractC1865907Ck implements Observer<KVData> {
    public ToolbarButton b;
    public final C07D9 c;

    @Override // X.InterfaceC1865607Ch
    public final InterfaceC1865507Cg LIZ() {
        return this.c;
    }

    @Override // X.InterfaceC1865607Ch
    public final void onLoad() {
        DataCenter dataCenter = this.a.LIZIZ;
        if (dataCenter != null) {
            dataCenter.observe("cmd_show_admin_bubble_in_more", this);
        }
    }

    @Override // X.InterfaceC1865607Ch
    public final void onUnload() {
        DataCenter dataCenter = this.a.LIZIZ;
        if (dataCenter != null) {
            dataCenter.removeObserver(this);
        }
    }

    @Override // X.InterfaceC1865607Ch
    public final boolean checkCanLoad() {
        if (!C07AD.LIZ.getValue().booleanValue()) {
            return false;
        }
        C07DM c07dmLIZ = this.a.LIZ();
        getClass();
        C07D8 c07d8LJFF = c07dmLIZ.LJFF(1005);
        if (c07d8LJFF == null || !c07d8LJFF.LJI()) {
            return true;
        }
        MorePanelBubbleAlog.SimpleAlogArgsBuilder simpleAlogArgsBuilder = new MorePanelBubbleAlog.SimpleAlogArgsBuilder();
        simpleAlogArgsBuilder.LIZLLL("AdminPrivilegeBubbleLoader");
        simpleAlogArgsBuilder.LIZJ("管理员权限气泡已经展示过了，不予再展示");
        MorePanelBubbleAlog.LIZ(simpleAlogArgsBuilder.LIZIZ());
        return false;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v2, types: [X.07D9] */
    public C07D7(final BubbleEnv env) {
        super(env);
        Intrinsics.checkNotNullParameter(env, "env");
        this.b = ToolbarButton.MANAGE;
        this.c = new InterfaceC1865507Cg(env) { // from class: X.07D9
            public final IconBubbleCommand LIZ;
            public final C07DA LIZIZ;

            @Override // X.InterfaceC1865507Cg
            public final int getId() {
                return 1005;
            }

            @Override // X.InterfaceC1865507Cg
            public final C07CP getCallback() {
                return this.LIZIZ;
            }

            @Override // X.InterfaceC1865507Cg
            public final IconBubbleCommand getView() {
                return this.LIZ;
            }

            @Override // X.InterfaceC1865507Cg
            public final ToolbarButton LIZ() {
                return this.LIZJ.b;
            }

            /* JADX WARN: Type inference failed for: r0v3, types: [X.07DA] */
            {
                IconBubbleCommand.LJIILJJIL.getClass();
                this.LIZ = IconBubbleCommand.Companion.LIZ("新获得的管理员权限可在这里查看");
                this.LIZIZ = new C07CP() { // from class: X.07DA
                    @Override // X.C07CP
                    public final void LIZ(InterfaceC1865507Cg bubble) {
                        Intrinsics.checkNotNullParameter(bubble, "bubble");
                    }

                    @Override // X.C07CP
                    public final void LIZIZ(InterfaceC1865507Cg bubble) {
                        Intrinsics.checkNotNullParameter(bubble, "bubble");
                    }

                    @Override // X.C07CP
                    public final void LIZJ(InterfaceC1865507Cg bubble) {
                        Intrinsics.checkNotNullParameter(bubble, "bubble");
                        C07DM c07dmLIZ = env.LIZ();
                        getClass();
                        C07D8 c07d8LJFF = c07dmLIZ.LJFF(1005);
                        if (c07d8LJFF != null) {
                            BubbleEnv bubbleEnv = env;
                            c07d8LJFF.LJII();
                            bubbleEnv.LIZ().LJI(c07d8LJFF);
                        }
                    }
                };
            }
        };
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0078  */
    @Override // androidx.lifecycle.Observer
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onChanged(java.lang.Object r6) {
        /*
            r5 = this;
            com.bytedance.ies.sdk.widgets.KVData r6 = (com.bytedance.ies.sdk.widgets.KVData) r6
            r4 = 0
            if (r6 == 0) goto L77
            java.lang.String r2 = r6.getKey()
            if (r2 == 0) goto L77
            int r1 = r2.hashCode()
            r0 = -651182679(0xffffffffd92fbda9, float:-3.0916659E15)
            if (r1 != r0) goto L77
            java.lang.String r0 = "cmd_show_admin_bubble_in_more"
            boolean r0 = r2.equals(r0)
            if (r0 == 0) goto L77
            java.lang.Object r1 = r6.getData()
            boolean r0 = r1 instanceof com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ToolbarButton
            if (r0 == 0) goto L25
            r4 = r1
        L25:
            com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ToolbarButton r4 = (com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ToolbarButton) r4
            if (r4 == 0) goto L77
            com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.bubble.BubbleEnv r0 = r5.a
            X.07DM r1 = r0.LIZ()
            X.07D9 r0 = r5.c
            r0.getClass()
            r0 = 1005(0x3ed, float:1.408E-42)
            X.07D8 r0 = r1.LJFF(r0)
            if (r0 == 0) goto L78
            boolean r0 = r0.LJI()
            r1 = 1
            if (r0 != r1) goto L78
        L43:
            r3 = 12305(0x3011, float:1.7243E-41)
            java.lang.String r0 = "AdminPrivilegeBubbleLoader"
            if (r1 != 0) goto L7a
            r5.b = r4
            com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.bubble.utils.MorePanelBubbleAlog$SimpleAlogArgsBuilder r2 = new com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.bubble.utils.MorePanelBubbleAlog$SimpleAlogArgsBuilder
            r2.<init>()
            r2.LIZLLL(r0)
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "展示管理员权利气泡，关联的按钮为 【"
            r1.append(r0)
            java.lang.String r0 = r4.name()
            r1.append(r0)
            r1.append(r3)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            r2.LIZJ(r0)
            X.07DX r0 = r2.LIZIZ()
            com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.bubble.utils.MorePanelBubbleAlog.LIZ(r0)
            r5.LIZIZ()
        L77:
            return
        L78:
            r1 = 0
            goto L43
        L7a:
            com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.bubble.utils.MorePanelBubbleAlog$SimpleAlogArgsBuilder r2 = new com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.bubble.utils.MorePanelBubbleAlog$SimpleAlogArgsBuilder
            r2.<init>()
            r2.LIZLLL(r0)
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "无法展示管理员权利气泡（受频控限制），关联的按钮为 【"
            r1.append(r0)
            java.lang.String r0 = r4.name()
            r1.append(r0)
            r1.append(r3)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            r2.LIZJ(r0)
            X.07DX r0 = r2.LIZIZ()
            com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.bubble.utils.MorePanelBubbleAlog.LIZ(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C07D7.onChanged(java.lang.Object):void");
    }
}
