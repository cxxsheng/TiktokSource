package X;

import android.content.Context;
import android.net.Uri;
import android.view.View;
import com.bytedance.sdk.xbridge.cn.service.IContainerInstance;

/* renamed from: X.0pHs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1509970pHs implements IContainerInstance {
    @Override // com.bytedance.sdk.xbridge.cn.service.IContainerInstance
    public final String bid() {
        return "webcast";
    }

    @Override // com.bytedance.sdk.xbridge.cn.service.IContainerInstance
    public final Uri uri() {
        return null;
    }

    @Override // com.bytedance.sdk.xbridge.cn.service.IContainerInstance
    public final Context context() {
        throw null;
    }

    @Override // com.bytedance.sdk.xbridge.cn.service.IContainerInstance
    public final View view() {
        throw null;
    }

    @Override // com.bytedance.sdk.xbridge.cn.service.IContainerInstance
    public final String sessionId() {
        return IContainerInstance.DefaultImpls.sessionId(this);
    }

    @Override // com.bytedance.sdk.xbridge.cn.service.IContainerInstance
    public final void sendEvent(String str, Object obj) {
        IContainerInstance.DefaultImpls.sendEvent(this, str, obj);
    }
}
