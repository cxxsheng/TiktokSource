package com.aweme.im.platform.host.business.flow;

import X.C1745370vPY;
import X.InterfaceC1752370vaq;
import android.content.Context;
import com.bd.im.model.IIMContact;
import com.bytedance.ies.ugc.aweme.plugin.v2.ext.Hive;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import com.ss.android.ugc.flow.api.IFlowBizService;
import com.ss.android.ugc.flow.api.IFlowPluginService;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS932S0100000_48;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes44.dex */
public final class FlowBizAbilityImpl implements InterfaceC1752370vaq {
    public static final FlowBizAbilityImpl LIZ = new FlowBizAbilityImpl();
    public static final String LIZIZ;
    public static final String LIZJ;

    @Override // X.InterfaceC1752370vaq
    public final String LJI() {
        return LIZIZ;
    }

    @Override // X.InterfaceC1752370vaq
    public final String LJIIIZ() {
        return LIZJ;
    }

    @Override // X.InterfaceC1752370vaq
    public final boolean LIZ() {
        return IFlowBizService.Companion.get().LIZ();
    }

    @Override // X.InterfaceC1752370vaq
    public final boolean LIZIZ() {
        return IFlowBizService.Companion.get().LIZIZ();
    }

    @Override // X.InterfaceC1752370vaq
    public final boolean LIZLLL() {
        return IFlowBizService.Companion.get().LIZLLL();
    }

    @Override // X.InterfaceC1752370vaq
    public final IMContact LJFF() {
        return IFlowBizService.Companion.get().LJFF();
    }

    static {
        IFlowBizService.Companion companion = IFlowBizService.Companion;
        companion.getClass();
        LIZIZ = IFlowBizService.Companion.LIZIZ;
        companion.getClass();
        LIZJ = IFlowBizService.Companion.LIZJ;
    }

    @Override // X.InterfaceC1752370vaq
    public final String getDefaultConversationId() {
        String defaultConversationId;
        Hive.INSTANCE.getClass();
        IFlowPluginService iFlowPluginService = (IFlowPluginService) Hive.LIZIZ(IFlowPluginService.class);
        if (iFlowPluginService == null || (defaultConversationId = iFlowPluginService.getDefaultConversationId()) == null) {
            return "";
        }
        return defaultConversationId;
    }

    @Override // X.InterfaceC1752370vaq
    public final void LJII(Context appContext) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        IFlowBizService.Companion companion = IFlowBizService.Companion;
        boolean zLJIIL = companion.get().LJIIL();
        boolean zLIZ = companion.get().LIZ();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("runFlowInitTask isFlowEnable: ");
        sb.append(zLJIIL);
        sb.append(", showImCell: ");
        sb.append(zLIZ);
        ALog.i("FlowBizAbilityImpl", StringBuilderCache.release(sb));
        if (zLJIIL && zLIZ) {
            companion.get().LJIIIZ().run(appContext);
        }
    }

    @Override // X.InterfaceC1752370vaq
    public final boolean LJ(Aweme aweme, String enterFrom) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        return IFlowBizService.Companion.get().LJ(aweme, enterFrom);
    }

    @Override // X.InterfaceC1752370vaq
    public final void LIZJ(Context context, SharePackage sharePackage, IMContact imContact, Function1 callback) {
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        Intrinsics.checkNotNullParameter(imContact, "imContact");
        Intrinsics.checkNotNullParameter(callback, "callback");
        IFlowBizService.Companion.get().LIZJ(context, sharePackage, imContact, new ALambdaS932S0100000_48(callback, (Function1<? super C1745370vPY, Unit>) 2));
    }

    @Override // X.InterfaceC1752370vaq
    public final void LJIIIIZZ(IIMContact iIMContact, String from, String enterMethod, String fromItemId) {
        Intrinsics.checkNotNullParameter(from, "from");
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        Intrinsics.checkNotNullParameter(fromItemId, "fromItemId");
        IFlowBizService.Companion.get().LJIIJ(from, enterMethod, fromItemId);
    }

    @Override // X.InterfaceC1752370vaq
    public final void LJIIJ(String text, IIMContact imContact, String enterFrom, String enterMethod, Function1<? super C1745370vPY, Unit> callback) {
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(imContact, "imContact");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        Intrinsics.checkNotNullParameter(callback, "callback");
        IFlowBizService.Companion.get().LJIJJ(text, (IMContact) imContact, enterFrom, enterMethod, new ALambdaS932S0100000_48(callback, (Function1<? super C1745370vPY, Unit>) 3));
    }
}
