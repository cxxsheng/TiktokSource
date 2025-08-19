package com.bytedance.android.livehostapi.business;

import X.InterfaceC1416170mqa;
import X.InterfaceC1416200mqd;
import X.InterfaceC1416230mqg;
import X.InterfaceC2219301Bmn;
import android.content.Context;
import com.bytedance.android.live.base.IService;
import java.util.HashMap;
import org.json.JSONObject;

/* loaded from: classes25.dex */
public interface IHostAliYunVerifyProxy extends IService, InterfaceC1416230mqg, InterfaceC1416170mqa {
    String getMetaInfos(Context context);

    JSONObject getSession(Context context);

    void install(Context context);

    /* synthetic */ boolean isSDKReady();

    /* synthetic */ void tryPreload(Context context, boolean z, InterfaceC2219301Bmn interfaceC2219301Bmn);

    void verify(Context context, String str, boolean z, InterfaceC1416200mqd interfaceC1416200mqd);

    void verify(Context context, String str, boolean z, HashMap<String, String> map, InterfaceC1416200mqd interfaceC1416200mqd);
}
