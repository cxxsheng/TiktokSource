package com.bytedance.android.anniex.utils;

import X.InterfaceC1527610pkK;
import android.content.Context;
import android.net.Uri;
import com.bytedance.android.anniex.base.service.IAnnieXService;

/* loaded from: classes26.dex */
public interface IAnnieXLatchService extends IAnnieXService {

    /* loaded from: classes25.dex */
    public enum PrefetchStrategy {
        Latch,
        Nothing
    }

    void LJ(String str);

    void LJIJJ(Uri uri, String str, Context context);

    InterfaceC1527610pkK LJJIIZI(String str);

    boolean LJJJLZIJ(Uri uri);

    void LJJLIIIJILLIZJL(String str);
}
