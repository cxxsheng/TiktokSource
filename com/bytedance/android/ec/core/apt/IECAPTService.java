package com.bytedance.android.ec.core.apt;

import X.AbstractC322250CdQ;
import X.C0CSJ;
import kotlin.Deprecated;

/* loaded from: classes53.dex */
public interface IECAPTService {
    void diff(String str, String str2, String str3);

    @Deprecated(message = "use tracker")
    void record(AbstractC322250CdQ abstractC322250CdQ);

    void registerPlugin(C0CSJ c0csj);
}
