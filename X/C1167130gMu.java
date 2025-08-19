package X;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0gMu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1167130gMu extends AbstractC1506330pC0 {
    public final String a;

    @Override // X.AbstractC1506330pC0, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.ies.bullet.service.base.bridge.IGenericBridgeMethod
    public final String getName() {
        return this.a;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1167130gMu(ContextProviderFactory contextProviderFactory) {
        super(contextProviderFactory);
        Intrinsics.checkNotNullParameter(contextProviderFactory, "contextProviderFactory");
        this.a = "deleteSearchHistory";
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x00a8 A[Catch: Exception -> 0x0217, TryCatch #0 {Exception -> 0x0217, blocks: (B:3:0x000e, B:5:0x0022, B:6:0x0024, B:8:0x0048, B:9:0x004c, B:14:0x005f, B:16:0x0063, B:18:0x0069, B:20:0x006f, B:21:0x0077, B:23:0x007b, B:102:0x0201, B:103:0x020d, B:26:0x0083, B:28:0x0089, B:30:0x008f, B:32:0x009d, B:33:0x00a8, B:35:0x00b3, B:37:0x00b9, B:39:0x00bd, B:41:0x00c2, B:42:0x00c5, B:44:0x00cc, B:46:0x00d2, B:48:0x00d8, B:50:0x00dc, B:52:0x00e1, B:53:0x00e4, B:54:0x00e9, B:55:0x00f8, B:57:0x010f, B:59:0x0115, B:61:0x011b, B:62:0x012c, B:64:0x0130, B:67:0x0138, B:68:0x0149, B:70:0x014f, B:72:0x0155, B:75:0x0165, B:77:0x016b, B:78:0x016e, B:80:0x017b, B:82:0x0181, B:83:0x0184, B:85:0x0188, B:87:0x0193, B:89:0x0199, B:91:0x019d, B:93:0x01a2, B:94:0x01aa, B:95:0x01ae, B:97:0x01c7, B:98:0x01d2, B:100:0x01e5, B:101:0x01fa, B:10:0x0053), top: B:108:0x000e }] */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0179  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x01ae A[Catch: Exception -> 0x0217, TryCatch #0 {Exception -> 0x0217, blocks: (B:3:0x000e, B:5:0x0022, B:6:0x0024, B:8:0x0048, B:9:0x004c, B:14:0x005f, B:16:0x0063, B:18:0x0069, B:20:0x006f, B:21:0x0077, B:23:0x007b, B:102:0x0201, B:103:0x020d, B:26:0x0083, B:28:0x0089, B:30:0x008f, B:32:0x009d, B:33:0x00a8, B:35:0x00b3, B:37:0x00b9, B:39:0x00bd, B:41:0x00c2, B:42:0x00c5, B:44:0x00cc, B:46:0x00d2, B:48:0x00d8, B:50:0x00dc, B:52:0x00e1, B:53:0x00e4, B:54:0x00e9, B:55:0x00f8, B:57:0x010f, B:59:0x0115, B:61:0x011b, B:62:0x012c, B:64:0x0130, B:67:0x0138, B:68:0x0149, B:70:0x014f, B:72:0x0155, B:75:0x0165, B:77:0x016b, B:78:0x016e, B:80:0x017b, B:82:0x0181, B:83:0x0184, B:85:0x0188, B:87:0x0193, B:89:0x0199, B:91:0x019d, B:93:0x01a2, B:94:0x01aa, B:95:0x01ae, B:97:0x01c7, B:98:0x01d2, B:100:0x01e5, B:101:0x01fa, B:10:0x0053), top: B:108:0x000e }] */
    @Override // X.AbstractC1506330pC0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void handle(org.json.JSONObject r16, X.InterfaceC537170KvI r17) {
        /*
            Method dump skipped, instructions count: 564
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1167130gMu.handle(org.json.JSONObject, X.0KvI):void");
    }
}
