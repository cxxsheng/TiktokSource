package com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.bubble.business;

import X.AbstractC1865907Ck;
import X.C07AD;
import X.C07D8;
import X.C07DG;
import X.C07DM;
import X.InterfaceC1865507Cg;
import Y.AConsumerS91S0100000_3;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.user.IMiddlewareUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ToolbarButton;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.bubble.BubbleEnv;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.bubble.utils.MorePanelBubbleAlog;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar_behavior.command.IconBubbleCommand;
import com.bytedance.android.livesdk.user.IMiddlewareUserCenter;
import io.reactivex.disposables.CompositeDisposable;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS887S0100000_3;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public final class LiveAdminBubbleLoader extends AbstractC1865907Ck {
    public final CompositeDisposable b;
    public final C07DG c;

    @Override // X.InterfaceC1865607Ch
    public final InterfaceC1865507Cg LIZ() {
        return this.c;
    }

    @Override // X.InterfaceC1865607Ch
    public final void onUnload() {
        this.b.clear();
    }

    public final void LIZJ() {
        C07DM c07dmLIZ = this.a.LIZ();
        getClass();
        C07D8 c07d8LJFF = c07dmLIZ.LJFF(1004);
        if (c07d8LJFF != null && c07d8LJFF.LJI()) {
            return;
        }
        MorePanelBubbleAlog.SimpleAlogArgsBuilder simpleAlogArgsBuilder = new MorePanelBubbleAlog.SimpleAlogArgsBuilder();
        simpleAlogArgsBuilder.LIZLLL("LiveAdminBubbleLoader");
        simpleAlogArgsBuilder.LIZJ("展示管理员功能引导气泡");
        MorePanelBubbleAlog.LIZ(simpleAlogArgsBuilder.LIZIZ());
        LIZIZ();
    }

    @Override // X.InterfaceC1865607Ch
    public final boolean checkCanLoad() {
        if (!C07AD.LIZ.getValue().booleanValue()) {
            return false;
        }
        C07DM c07dmLIZ = this.a.LIZ();
        getClass();
        C07D8 c07d8LJFF = c07dmLIZ.LJFF(1004);
        if (c07d8LJFF == null || !c07d8LJFF.LJI()) {
            return true;
        }
        MorePanelBubbleAlog.SimpleAlogArgsBuilder simpleAlogArgsBuilder = new MorePanelBubbleAlog.SimpleAlogArgsBuilder();
        simpleAlogArgsBuilder.LIZLLL("LiveAdminBubbleLoader");
        simpleAlogArgsBuilder.LIZJ("管理员功能气泡已经展示过了，不予再展示");
        MorePanelBubbleAlog.LIZ(simpleAlogArgsBuilder.LIZIZ());
        return false;
    }

    @Override // X.InterfaceC1865607Ch
    public final void onLoad() {
        IMiddlewareUserCenter iMiddlewareUserCenterUser = ((IMiddlewareUserService) ServiceManager.LJIIJ(IMiddlewareUserService.class)).user();
        if (iMiddlewareUserCenterUser.isAdmin()) {
            LIZJ();
            return;
        }
        MorePanelBubbleAlog.SimpleAlogArgsBuilder simpleAlogArgsBuilder = new MorePanelBubbleAlog.SimpleAlogArgsBuilder();
        simpleAlogArgsBuilder.LIZLLL("LiveAdminBubbleLoader");
        simpleAlogArgsBuilder.LIZJ("进房检测到当前用户非管理员，监听身份变化消息");
        MorePanelBubbleAlog.LIZ(simpleAlogArgsBuilder.LIZIZ());
        RxUtilKt.LIZIZ(iMiddlewareUserCenterUser.observeCurrentUserAttr().subscribe(new AConsumerS91S0100000_3((Function1) new ALambdaS887S0100000_3(this, 605), 378)), this.b);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v2, types: [X.07DG] */
    public LiveAdminBubbleLoader(final BubbleEnv env) {
        super(env);
        Intrinsics.checkNotNullParameter(env, "env");
        this.b = new CompositeDisposable();
        this.c = new InterfaceC1865507Cg(env) { // from class: X.07DG
            public final ToolbarButton LIZ = ToolbarButton.MANAGE;
            public final IconBubbleCommand LIZIZ;
            public final C07DF LIZJ;

            @Override // X.InterfaceC1865507Cg
            public final int getId() {
                return 1004;
            }

            @Override // X.InterfaceC1865507Cg
            public final ToolbarButton LIZ() {
                return this.LIZ;
            }

            @Override // X.InterfaceC1865507Cg
            public final C07CP getCallback() {
                return this.LIZJ;
            }

            @Override // X.InterfaceC1865507Cg
            public final IconBubbleCommand getView() {
                return this.LIZIZ;
            }

            /* JADX WARN: Type inference failed for: r0v4, types: [X.07DF] */
            {
                IconBubbleCommand.LJIILJJIL.getClass();
                this.LIZIZ = IconBubbleCommand.Companion.LIZ("管理员功能可在这里查看");
                this.LIZJ = new C07CP() { // from class: X.07DF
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
                        C07D8 c07d8LJFF = env.LIZ().LJFF(bubble.getId());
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
}
