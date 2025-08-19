package com.bytedance.android.livesdk.interactivity.publicscreen.topcontainer.manager;

import X.C268590AXu;
import X.C835030WiY;
import android.content.Context;
import com.bytedance.android.live.core.utils.ActivityUtil;
import com.bytedance.android.livesdk.interactivity.publicscreen.topcontainer.likeegg.EasterEggAnimationDialog;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS306S0300000_32;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public final /* synthetic */ class LikeEggManager$initView$1 extends FunctionReferenceImpl implements Function1<C268590AXu, Unit> {
    public LikeEggManager$initView$1(Object obj) {
        super(1, obj, LikeEggManager.class, "onFinish", "onFinish(Lcom/bytedance/android/livesdk/chatroom/likeegg/LikeEggMessage;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(C268590AXu c268590AXu) {
        invoke2(c268590AXu);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(C268590AXu p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        LikeEggManager likeEggManager = (LikeEggManager) this.receiver;
        likeEggManager.getClass();
        ActivityUtil.LIZ.getClass();
        Context contextLIZLLL = ActivityUtil.LIZLLL();
        if (contextLIZLLL == null) {
            contextLIZLLL = likeEggManager.LIZ.getContext();
        }
        C835030WiY c835030WiY = EasterEggAnimationDialog.Companion;
        Intrinsics.checkNotNull(contextLIZLLL);
        ALambdaS306S0300000_32 aLambdaS306S0300000_32 = new ALambdaS306S0300000_32(likeEggManager, contextLIZLLL, p0, 29);
        c835030WiY.getClass();
        C835030WiY.LIZ(contextLIZLLL, aLambdaS306S0300000_32);
        likeEggManager.LIZJ.prepareOnGuideTrayFinish(GuideTray.LikeEgg);
    }
}
