package X;

import com.bytedance.sync.SyncBiz;
import com.bytedance.sync.SyncSDK;
import com.bytedance.sync.interfaze.ISyncClient;
import com.bytedance.sync.interfaze.OnDataUpdateListener;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.14bd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes37.dex */
public final class C20340214bd implements InterfaceC20340614bh {
    public InterfaceC20340414bf LIZ;

    @Override // X.InterfaceC20340614bh
    public final void LIZ(boolean z, C20465814vt callback) {
        long j;
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (!SyncSDK.hasInit()) {
            return;
        }
        this.LIZ = callback;
        if (z) {
            j = 902;
        } else {
            j = 32;
        }
        SyncBiz.Builder builder = new SyncBiz.Builder(j);
        builder.addOnUpdateListener(new OnDataUpdateListener() { // from class: X.14be
            @Override // com.bytedance.sync.interfaze.OnDataUpdateListener
            public final void onDataUpdate(ISyncClient.Data data) {
                byte[] bArr = data.data;
                Intrinsics.checkNotNullExpressionValue(bArr, "byteSyncData.data");
                String str = data.LIZ;
                Intrinsics.checkNotNullExpressionValue(str, "byteSyncData.did");
                String str2 = data.LIZIZ;
                Intrinsics.checkNotNullExpressionValue(str2, "byteSyncData.uid");
                long j2 = 1000;
                C20340714bi c20340714bi = new C20340714bi(str, str2, bArr, data.LIZJ / j2, data.LIZLLL / j2);
                InterfaceC20340414bf interfaceC20340414bf = this.a.LIZ;
                if (interfaceC20340414bf != null) {
                    interfaceC20340414bf.LIZ(c20340714bi);
                }
            }
        });
        SyncSDK.registerBusiness(builder.build());
    }
}
