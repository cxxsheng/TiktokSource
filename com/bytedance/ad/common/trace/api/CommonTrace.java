package com.bytedance.ad.common.trace.api;

import X.C938240aPj;
import X.InterfaceC938210aPg;
import X.InterfaceC938220aPh;
import X.InterfaceC938230aPi;
import X.InterfaceC938250aPk;
import X.InterfaceC939210aRI;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public final class CommonTrace implements InterfaceC938230aPi {
    public static final CommonTrace INSTANCE = new CommonTrace();
    public static InterfaceC938230aPi impl = C938240aPj.LIZ;

    @Override // X.InterfaceC938230aPi
    public InterfaceC938210aPg getCommonComponentTraceMobCenter() {
        return get().getCommonComponentTraceMobCenter();
    }

    @Override // X.InterfaceC938230aPi
    public InterfaceC938220aPh getCommonFeedUnshowMobCenter() {
        return get().getCommonFeedUnshowMobCenter();
    }

    @Override // X.InterfaceC938230aPi
    /* renamed from: getCommonTraceMobCenter */
    public InterfaceC938250aPk mo257getCommonTraceMobCenter() {
        return get().mo257getCommonTraceMobCenter();
    }

    private final synchronized InterfaceC938230aPi get() {
        InterfaceC938230aPi interfaceC938230aPi;
        Object objNewInstance;
        if (!Intrinsics.areEqual(impl, C938240aPj.LIZ)) {
            return impl;
        }
        try {
            objNewInstance = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.bytedance.ad.common.trace.impl.CommonTraceServiceImpl").newInstance();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ad.com.tra2.api.CommonTrace", "g", "java/lang/Exception", ProfileManager.VERSION);
            interfaceC938230aPi = C938240aPj.LIZ;
        }
        if (objNewInstance != null) {
            interfaceC938230aPi = (InterfaceC938230aPi) objNewInstance;
            impl = interfaceC938230aPi;
            return interfaceC938230aPi;
        }
        throw new NullPointerException("null cannot be cast to non-null type com.bytedance.ad.common.trace.api.common.ICommonTraceService");
    }

    @Override // X.InterfaceC938230aPi
    public void init(InterfaceC939210aRI depend) {
        Intrinsics.checkNotNullParameter(depend, "depend");
        get().init(depend);
    }
}
