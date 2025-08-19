package com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.bubble.business;

import X.AbstractC1865907Ck;
import X.C07D8;
import X.C1817206xL;
import X.C1867807Dd;
import X.InterfaceC1865507Cg;
import Y.AActionS405S0200000_2;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.android.live.platformplayer.LivePlatformPlayerManager;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ToolbarButton;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.bubble.BubbleEnv;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.bubble.utils.MorePanelBubbleAlog;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar_behavior.command.IconBubbleCommand;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient;
import com.bytedance.android.livesdkapi.roomplayer.IRoomEventHub;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposables;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS299S0000000_3;
import kotlin.jvm.internal.ALambdaS834S0100000_3;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public final class ShareBubbleLoader extends AbstractC1865907Ck {
    public final String b;
    public final CompositeDisposable c;
    public final Lazy d;

    @Override // X.InterfaceC1865607Ch
    public final InterfaceC1865507Cg LIZ() {
        return new InterfaceC1865507Cg(this) { // from class: X.07DJ
            public final ToolbarButton LIZ = ToolbarButton.SHARE;
            public final IconBubbleCommand LIZIZ;

            @Override // X.InterfaceC1865507Cg
            public final C07CP getCallback() {
                return null;
            }

            @Override // X.InterfaceC1865507Cg
            public final int getId() {
                return 1002;
            }

            @Override // X.InterfaceC1865507Cg
            public final ToolbarButton LIZ() {
                return this.LIZ;
            }

            @Override // X.InterfaceC1865507Cg
            public final IconBubbleCommand getView() {
                return this.LIZIZ;
            }

            {
                IconBubbleCommand.Companion.Builder builder = IconBubbleCommand.LJIILJJIL.builder(((C1867807Dd) this.d.getValue()).LIZ());
                builder.duration((int) ((C1867807Dd) this.d.getValue()).LIZIZ());
                this.LIZIZ = builder.build();
            }
        };
    }

    @Override // X.InterfaceC1865607Ch
    public final void onUnload() {
        this.c.clear();
    }

    @Override // X.InterfaceC1865607Ch
    public final boolean checkCanLoad() {
        boolean z;
        DataCenter dataCenter = this.a.LIZIZ;
        if (dataCenter != null && !C1817206xL.LIZ(dataCenter) && ((C1867807Dd) this.d.getValue()).LIZJ() == 1) {
            z = true;
        } else {
            z = false;
        }
        C07D8 c07d8LJFF = this.a.LIZ().LJFF(1002);
        if (c07d8LJFF != null && c07d8LJFF.LJI()) {
            MorePanelBubbleAlog.SimpleAlogArgsBuilder simpleAlogArgsBuilder = new MorePanelBubbleAlog.SimpleAlogArgsBuilder();
            simpleAlogArgsBuilder.LIZLLL(this.b);
            simpleAlogArgsBuilder.LIZJ("因频控无法加载分享引导气泡");
            MorePanelBubbleAlog.LIZ(simpleAlogArgsBuilder.LIZIZ());
            return false;
        }
        MorePanelBubbleAlog.SimpleAlogArgsBuilder simpleAlogArgsBuilder2 = new MorePanelBubbleAlog.SimpleAlogArgsBuilder();
        simpleAlogArgsBuilder2.LIZLLL(this.b);
        simpleAlogArgsBuilder2.LIZJ("checkCanLoad");
        simpleAlogArgsBuilder2.LIZ(Boolean.valueOf(z), "enable");
        MorePanelBubbleAlog.LIZ(simpleAlogArgsBuilder2.LIZIZ());
        return z;
    }

    @Override // X.InterfaceC1865607Ch
    public final void onLoad() {
        MutableLiveData<Boolean> firstFrame;
        IRoomEventHub eventHub;
        final ALambdaS834S0100000_3 aLambdaS834S0100000_3 = new ALambdaS834S0100000_3(this, 273);
        ILivePlayerClient currentClient = LivePlatformPlayerManager.getCurrentClient();
        if (currentClient != null && (eventHub = currentClient.getEventHub()) != null) {
            firstFrame = eventHub.getFirstFrame();
            if (firstFrame != null && Intrinsics.areEqual(firstFrame.getValue(), Boolean.TRUE)) {
                aLambdaS834S0100000_3.invoke();
                return;
            }
        } else {
            firstFrame = null;
        }
        Observer observer = new Observer() { // from class: X.01WV
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                if (Intrinsics.areEqual(obj, Boolean.TRUE)) {
                    aLambdaS834S0100000_3.invoke();
                }
            }
        };
        if (firstFrame != null) {
            firstFrame.observeForever(observer);
        }
        this.c.add(Disposables.LIZ(new AActionS405S0200000_2(firstFrame, observer, 1)));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ShareBubbleLoader(BubbleEnv env) {
        super(env);
        Intrinsics.checkNotNullParameter(env, "env");
        this.b = "ShareBubbleLoader";
        this.c = new CompositeDisposable();
        this.d = LazyKt__LazyJVMKt.lazy(AFLambdaS299S0000000_3.get$arr$(205));
    }
}
