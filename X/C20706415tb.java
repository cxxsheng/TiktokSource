package X;

import android.app.Activity;
import com.bytedance.ies.popviewmanager.PopViewManager;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.im.IMProxy;
import com.ss.android.ugc.aweme.im.service.IIMService;
import com.ss.android.ugc.aweme.im.service.service.IExternalInnerPushService;
import com.ss.android.ugc.aweme.refactor.clipboard.TopClipboardPermissionDialog;
import com.ss.android.ugc.aweme.utils.ActivityStack;

/* renamed from: X.15tb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20706415tb {
    public boolean LIZ;

    public final void LIZ() {
        IExternalInnerPushService innerPushService;
        if (this.LIZ || PopViewManager.LJFF().contains("TeenagerDialogRegistry")) {
            return;
        }
        if (C1109220erV.LIZ()) {
            CrashlyticsWrapper.log(4, "ClipboardRunnable", "is in need avoid scenes, return");
            return;
        }
        Activity validTopActivity = ActivityStack.getValidTopActivity();
        if (validTopActivity == null) {
            return;
        }
        this.LIZ = true;
        IIMService iIMService = IMProxy.get();
        if (iIMService != null && (innerPushService = iIMService.getInnerPushService()) != null) {
            innerPushService.LJJIJIL(new TopClipboardPermissionDialog(validTopActivity));
        }
    }
}
