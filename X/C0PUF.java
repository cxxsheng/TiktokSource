package X;

import com.bytedance.android.live.browser.IBaseBrowserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.web.jsbridge2.BaseStatefulMethod;

/* renamed from: X.0PUF, reason: invalid class name */
/* loaded from: classes8.dex */
public final class C0PUF implements BaseStatefulMethod.Provider {
    public final /* synthetic */ DataCenter a;

    public C0PUF(DataCenter dataCenter) {
        this.a = dataCenter;
    }

    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
    public final BaseStatefulMethod provideMethod() {
        return ((IBaseBrowserService) ServiceManager.LJIIJ(IBaseBrowserService.class)).provideRegisterMessageLatchMethod(this.a);
    }
}
