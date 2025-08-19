package X;

import com.bytedance.bdp.appbase.base.event.BdpAppBatchEventUtils;
import com.bytedance.bdp.appbase.base.ipc.BdpIpcService;
import com.bytedance.bdp.bdpbase.manager.BdpManager;

/* renamed from: X.0JSq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C496570JSq {
    public static final BdpAppBatchEventUtils.ICallHostBatchEvent LIZ = (BdpAppBatchEventUtils.ICallHostBatchEvent) ((BdpIpcService) BdpManager.getInst().getService(BdpIpcService.class)).getMainBdpIPC().create(BdpAppBatchEventUtils.ICallHostBatchEvent.class);
}
