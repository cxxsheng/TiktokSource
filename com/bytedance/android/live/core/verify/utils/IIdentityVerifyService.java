package com.bytedance.android.live.core.verify.utils;

import X.C941030aUE;
import X.InterfaceC1416020mqL;
import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import com.bytedance.android.live.base.IService;
import com.bytedance.android.live.core.verify.responbean.CertificationSubmit;
import io.reactivex.Observable;
import java.util.Map;

/* loaded from: classes25.dex */
public interface IIdentityVerifyService extends IService {

    public interface GetZhiMaSubmitInterface {
        Observable<C941030aUE<CertificationSubmit>> onGetZhiMaSubmit(Map<String, String> map);
    }

    public interface OnVerifyCallBack {
        void onVerify(boolean z, Map<String, ? extends Object> map);
    }

    String getFaceIdentify();

    String getRealFaceIdentify();

    void getRealFaceIdentifySync(Context context, boolean z, InterfaceC1416020mqL interfaceC1416020mqL);

    int getRealVerifyType();

    String getVerifiedConfirmPageSource();

    boolean hostOCRSdkReady();

    void mobReadSetting(String str, String str2);

    boolean supportTryPreload();

    void verify(Activity activity, CertificationSubmit certificationSubmit, String str, Bundle bundle, int i, String str2, boolean z, OnVerifyCallBack onVerifyCallBack, GetZhiMaSubmitInterface getZhiMaSubmitInterface, boolean z2, boolean z3);
}
