package com.bytedance.android.gamecp.host_api.cloudgame;

import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function6;

/* loaded from: classes8.dex */
public interface ICloudGamePreCheckApi {
    void getAgreementUrl(String str, Function6<? super Integer, ? super String, ? super String, ? super String, ? super String, ? super String, Unit> function6);

    void isActionFinished(String str, int i, Function3<? super Integer, ? super String, ? super Boolean, Unit> function3);

    void uploadAction(String str, int i, Function2<? super Integer, ? super String, Unit> function2);
}
