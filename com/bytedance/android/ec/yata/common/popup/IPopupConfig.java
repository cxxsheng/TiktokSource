package com.bytedance.android.ec.yata.common.popup;

import X.C2348591Gpq;
import kotlin.Deprecated;

/* loaded from: classes53.dex */
public interface IPopupConfig {
    Object LIZ(String str);

    void LIZIZ(C2348591Gpq c2348591Gpq);

    String LIZJ();

    String LIZLLL();

    <T> T getData();

    @Deprecated(message = "废弃，仅用于历史兼容性检查")
    <ParamType> ParamType getParam(String str, ParamType paramtype);

    String getUniqueId();

    void putParam(String str, Object obj);
}
