package com.bytedance.android.livehostapi.business.flavor.xt;

import X.C14NT;
import X.InterfaceC1407950mdK;
import android.app.Activity;
import com.bytedance.android.live.base.IService;
import com.bytedance.android.livehostapi.business.depend.share.ShareParams;

/* loaded from: classes25.dex */
public interface IHostShareForXT extends IService, InterfaceC1407950mdK {
    boolean isShareAvailable(String str, Activity activity);

    void share(Activity activity, ShareParams shareParams, C14NT c14nt);

    void showShareDialog(Activity activity, ShareParams shareParams, C14NT c14nt);
}
