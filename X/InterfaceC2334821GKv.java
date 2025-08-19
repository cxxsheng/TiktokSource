package X;

import com.bytedance.sdk.account.common.model.SendAuth$Response;
import com.ss.android.ugc.aweme.openplatform.entity.PageInfo;

/* renamed from: X.1GKv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public interface InterfaceC2334821GKv {
    void onAuthFailed(SendAuth$Response sendAuth$Response);

    void onAuthSuccess(SendAuth$Response sendAuth$Response);

    void onLynxAuthResult(SendAuth$Response sendAuth$Response);

    void showAuthPage(PageInfo pageInfo);

    void showLynxAuthView();

    void showRelationAuthView(C20847416bF c20847416bF, InterfaceC20610815eB interfaceC20610815eB, C05GI c05gi);

    void showRiskAuthPage();
}
