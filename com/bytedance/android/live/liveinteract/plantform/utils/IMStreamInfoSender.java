package com.bytedance.android.live.liveinteract.plantform.utils;

import X.AnonymousClass0776;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.liveinteract.plantform.api.LinkApis;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.foundation.IMiddleWareHostContext;
import com.bytedance.android.livesdk.chatroom.model.SyncStreamInfo;
import com.bytedance.android.livesdk.utils.ntp.LiveNtpUtil;
import io.reactivex.disposables.Disposable;
import java.util.LinkedList;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS846S0100000_15;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public final class IMStreamInfoSender implements AnonymousClass0776 {
    public final LinkedList<SyncStreamInfo> LIZ = new LinkedList<>();
    public final int LIZIZ = 25600;
    public final int LIZJ = ((IMiddleWareHostContext) ServiceManager.LJIIJ(IMiddleWareHostContext.class)).liveId();
    public final Lazy LIZLLL = LazyKt__LazyJVMKt.lazy(new ALambdaS846S0100000_15(this, 182));
    public LinkApis LJ;
    public Long LJFF;

    @Override // X.AnonymousClass0776
    public final void onClose() {
        if (!((Disposable) this.LIZLLL.getValue()).isDisposed()) {
            ((Disposable) this.LIZLLL.getValue()).dispose();
        }
    }

    @Override // X.AnonymousClass0776
    public final void LIZ(String str, JSONObject jSONObject) {
        if (!((Disposable) this.LIZLLL.getValue()).isDisposed() && jSONObject != null) {
            synchronized (this.LIZ) {
                LinkedList<SyncStreamInfo> linkedList = this.LIZ;
                long jCurrentTimeMillis = LiveNtpUtil.currentTimeMillis();
                String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
                Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
                linkedList.add(new SyncStreamInfo(jCurrentTimeMillis, str, strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString));
            }
            return;
        }
        ALogger.e("IMStreamInfoPipe", "sendStreamInfo but internalTask is disposed");
    }
}
