package com.bytedance.android.live.liveinteract.voicechat.radio.asr;

import X.C2279281E3f;
import X.InterfaceC945780abt;
import android.content.Context;
import com.bytedance.android.live.liveinteract.voicechat.radio.asr.AsrStateChangeEvent;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.vcloud.vctrace.BuildConfig;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS846S0100000_15;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes8.dex */
public final class MultiLinkAsrManager {
    public final Context LIZ;
    public final String LIZIZ;
    public C2279281E3f LIZJ;
    public final Lazy LIZLLL;

    public MultiLinkAsrManager(Context context, DataCenter dataCenter) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        this.LIZ = context;
        this.LIZIZ = "asrStateChange";
        this.LIZLLL = LazyKt__LazyJVMKt.lazy(new ALambdaS846S0100000_15(this, BuildConfig.VERSION_CODE));
    }

    public final void LIZ(AsrStateChangeEvent.Type type, String str, InterfaceC945780abt interfaceC945780abt) {
        if (interfaceC945780abt != null) {
            String str2 = this.LIZIZ;
            AsrStateChangeEvent asrStateChangeEvent = new AsrStateChangeEvent();
            asrStateChangeEvent.LIZIZ(type);
            asrStateChangeEvent.LIZ(str);
            interfaceC945780abt.sendJsEvent(str2, asrStateChangeEvent.LIZJ());
        }
    }
}
