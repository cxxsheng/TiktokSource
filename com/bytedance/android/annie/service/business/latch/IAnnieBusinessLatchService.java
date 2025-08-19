package com.bytedance.android.annie.service.business.latch;

import X.C1536710pz0;
import X.InterfaceC1483710obW;
import X.InterfaceC646602Xl;
import android.content.Context;
import android.net.Uri;
import kotlin.Pair;

/* loaded from: classes25.dex */
public interface IAnnieBusinessLatchService extends InterfaceC646602Xl {

    public enum PrefetchStrategy {
        Latch,
        Nothing
    }

    C1536710pz0 LIZLLL(long j, String str, String str2, String str3);

    Pair<PrefetchStrategy, String> LJFF(Uri uri, String str);

    void LJII(String str, boolean z);

    String LJIIJJI(Uri uri);

    void LJJJJZ(Uri uri);

    InterfaceC1483710obW LJLLLL(Context context, String str, String str2, Uri uri, long j, C1536710pz0 c1536710pz0, boolean z);

    int LLIIIJ(Context context, String str, Uri uri, C1536710pz0 c1536710pz0);
}
