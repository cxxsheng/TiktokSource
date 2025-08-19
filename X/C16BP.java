package X;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.bytedance.sdk.xbridge.cn.protocol.StatefulMethod;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;

/* renamed from: X.16BP, reason: invalid class name */
/* loaded from: classes38.dex */
public final class C16BP extends C16BY implements StatefulMethod, ByteXGenericLifecycleObserver {
    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_START) {
            onStart();
        } else if (event == Lifecycle.Event.ON_STOP) {
            onStop();
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_START)
    public final void onStart() {
        EventBusWrapper.register(this);
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_STOP)
    public final void onStop() {
        EventBusWrapper.unregister(this);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0042 A[Catch: Exception -> 0x011c, TryCatch #0 {Exception -> 0x011c, blocks: (B:3:0x0017, B:5:0x0020, B:7:0x002a, B:9:0x0034, B:11:0x003a, B:12:0x003e, B:14:0x0042, B:16:0x004f, B:18:0x0055, B:20:0x005f, B:26:0x0079, B:28:0x007f, B:30:0x0083, B:32:0x0088, B:34:0x008e, B:35:0x0091, B:37:0x00e6, B:41:0x00fb, B:43:0x0106, B:22:0x0069, B:24:0x006f, B:45:0x0111), top: B:50:0x0017 }] */
    @Override // com.bytedance.ies.xbridge.bridgeInterfaces.XCoreIDLBridgeMethod
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void handle(com.bytedance.ies.xbridge.model.idl.XBaseParamModel r18, com.bytedance.ies.xbridge.model.idl.CompletionBlock r19, com.bytedance.ies.xbridge.XBridgePlatformType r20) {
        /*
            Method dump skipped, instructions count: 337
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C16BP.handle(com.bytedance.ies.xbridge.model.idl.XBaseParamModel, com.bytedance.ies.xbridge.model.idl.CompletionBlock, com.bytedance.ies.xbridge.XBridgePlatformType):void");
    }
}
