package com.bytedance.android.gamecp.host_api.platform;

import X.C19691411uH;
import X.C2273481Drz;
import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import com.bytedance.android.gamecp.host_api.service.IBaseHostService;
import com.bytedance.bpea.basics.Cert;

/* loaded from: classes35.dex */
public interface IHostAction extends IBaseHostService {
    void LJJJIL(Activity activity, C2273481Drz c2273481Drz, Cert cert, String... strArr);

    void LLF(Object obj);

    void LLILLL(String str, String str2, Long l, String str3, C19691411uH c19691411uH);

    boolean handleSchema(Context context, String str, Bundle bundle);

    boolean isGranted(Context context, String... strArr);

    void smartRouterJump(Context context, String str);
}
