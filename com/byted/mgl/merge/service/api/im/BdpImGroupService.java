package com.byted.mgl.merge.service.api.im;

import android.app.Activity;
import com.bytedance.bdp.bdpbase.service.IBdpService;

/* loaded from: classes30.dex */
public interface BdpImGroupService extends IBdpService {

    public interface JoinUnionGroupListener {
        void onCancel();

        void onDismiss();

        void onFailed(int i, int i2, String str, String str2);

        void onSuccess();
    }

    void joinUnionGroup(Activity activity, String str, String str2, int i, String str3, String str4, int i2, JoinUnionGroupListener joinUnionGroupListener);
}
