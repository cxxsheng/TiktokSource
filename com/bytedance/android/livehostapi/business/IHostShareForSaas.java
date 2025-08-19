package com.bytedance.android.livehostapi.business;

import X.C14NT;
import android.app.Activity;
import com.bytedance.android.livehostapi.business.depend.share.ShareParams;

/* loaded from: classes25.dex */
public interface IHostShareForSaas {

    /* renamed from: com.bytedance.android.livehostapi.business.IHostShareForSaas$-CC, reason: invalid class name */
    public final /* synthetic */ class CC {
        public static boolean $default$isSupportLiveShare(IHostShareForSaas iHostShareForSaas) {
            return false;
        }

        public static void $default$showNativeShareDialog(IHostShareForSaas iHostShareForSaas, Activity activity, ShareParams shareParams, C14NT c14nt) {
        }
    }

    boolean isSupportLiveShare();

    void showNativeShareDialog(Activity activity, ShareParams shareParams, C14NT c14nt);
}
