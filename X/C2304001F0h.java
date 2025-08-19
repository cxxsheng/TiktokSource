package X;

import android.app.Activity;
import android.view.View;
import androidx.fragment.app.Fragment;
import com.bytedance.android.bcm.api.BcmSDK;
import com.bytedance.android.bcm.api.model.BcmParams;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.android.btm.api.view.BtmViewUtils;
import com.bytedance.caijing.sdk.infra.base.api.btm.CJBtmService;
import com.bytedance.caijing.sdk.infra.base.api.btm.CJPageFinder;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.1F0h, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2304001F0h implements CJBtmService {
    @Override // com.bytedance.caijing.sdk.infra.base.api.btm.CJBtmService
    public final void initBtmSdk() {
        if (!RunnableC2304021F0j.a.get()) {
            new RunnableC2304021F0j().run();
        }
    }

    @Override // com.bytedance.caijing.sdk.infra.base.api.btm.CJBtmService
    public final void btmViewShow(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        BtmViewUtils.INSTANCE.show(view);
    }

    @Override // com.bytedance.caijing.sdk.infra.base.api.btm.CJBtmService
    public final void setInitInActivity(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        BtmSDK.INSTANCE.setInitInActivity(activity);
    }

    public static PageFinder LIZ(CJPageFinder cJPageFinder) {
        PageFinder pageFinder = new PageFinder();
        if (cJPageFinder != null) {
            pageFinder.btmPageId = cJPageFinder.getBtmPageId();
            pageFinder.page = cJPageFinder.getPage();
            pageFinder.view = cJPageFinder.getView();
            pageFinder.fragment = cJPageFinder.getFragment();
        }
        return pageFinder;
    }

    @Override // com.bytedance.caijing.sdk.infra.base.api.btm.CJBtmService
    public final void btmViewHide(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        BtmViewUtils.INSTANCE.hide(view);
    }

    @Override // com.bytedance.caijing.sdk.infra.base.api.btm.CJBtmService
    public final void btmViewHide(View view, boolean z) {
        Intrinsics.checkNotNullParameter(view, "view");
        BtmViewUtils.INSTANCE.hide(view, z);
    }

    @Override // com.bytedance.caijing.sdk.infra.base.api.btm.CJBtmService
    public final void registerBtmView(View view, String btm) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(btm, "btm");
        BtmViewUtils.INSTANCE.registerPage(view, btm);
    }

    @Override // com.bytedance.caijing.sdk.infra.base.api.btm.CJBtmService
    public final Map<String, Object> createFullyReportParams(String btm, CJPageFinder pageFinder) {
        Intrinsics.checkNotNullParameter(btm, "btm");
        Intrinsics.checkNotNullParameter(pageFinder, "pageFinder");
        return BtmSDK.INSTANCE.createFullyReportParams(btm, LIZ(pageFinder));
    }

    @Override // com.bytedance.caijing.sdk.infra.base.api.btm.CJBtmService
    public final Map<String, Object> createReportParams(String btm, CJPageFinder pageFinder) {
        Intrinsics.checkNotNullParameter(btm, "btm");
        Intrinsics.checkNotNullParameter(pageFinder, "pageFinder");
        return BtmSDK.INSTANCE.createReportParams(btm, LIZ(pageFinder));
    }

    @Override // com.bytedance.caijing.sdk.infra.base.api.btm.CJBtmService
    public final void setBcmPageEventParams(CJPageFinder finder, Map<String, ? extends Object> params) {
        Intrinsics.checkNotNullParameter(finder, "finder");
        Intrinsics.checkNotNullParameter(params, "params");
        BcmSDK.LIZ.setPageEventParams(LIZ(finder), params);
    }

    @Override // com.bytedance.caijing.sdk.infra.base.api.btm.CJBtmService
    public final void registerBtmPageOnCreate(Activity page, String pageBtm, String str) {
        Intrinsics.checkNotNullParameter(page, "page");
        Intrinsics.checkNotNullParameter(pageBtm, "pageBtm");
        BtmSDK.INSTANCE.registerBtmPageOnCreate(page, pageBtm, str);
    }

    @Override // com.bytedance.caijing.sdk.infra.base.api.btm.CJBtmService
    public final String createJumpSourceBtmToken(String btm, CJPageFinder pageFinder, JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(btm, "btm");
        Intrinsics.checkNotNullParameter(pageFinder, "pageFinder");
        return BtmSDK.INSTANCE.createJumpSourceBtmToken(btm, LIZ(pageFinder), BcmParams.Companion.fromJSON(jSONObject));
    }

    @Override // com.bytedance.caijing.sdk.infra.base.api.btm.CJBtmService
    public final boolean registerBtmPage(View view, String btm, String str) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(btm, "btm");
        return BtmSDK.INSTANCE.registerBtmPage(view, btm, str);
    }

    @Override // com.bytedance.caijing.sdk.infra.base.api.btm.CJBtmService
    public final void registerBtmPageOnCreate(Fragment page, String pageBtm, String str) {
        Intrinsics.checkNotNullParameter(page, "page");
        Intrinsics.checkNotNullParameter(pageBtm, "pageBtm");
        BtmSDK.INSTANCE.registerBtmPageOnCreate(page, pageBtm, str);
    }
}
