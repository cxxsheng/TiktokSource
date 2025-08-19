package com.bytedance.android.annie.service.latch;

import X.C1536700pyz;
import X.InterfaceC1483720obX;
import X.InterfaceC646602Xl;
import android.content.Context;
import android.net.Uri;
import android.view.View;
import kotlin.Pair;

/* loaded from: classes25.dex */
public interface ILatchService extends InterfaceC646602Xl {

    public enum PrefetchStrategy {
        Prefetch,
        Latch,
        Nothing
    }

    C1536700pyz LIZLLL(long j, String str, String str2, String str3);

    Pair<PrefetchStrategy, String> LJFF(Uri uri, String str);

    boolean LJI(View view);

    void LJII(String str, boolean z);

    String LJIIJJI(Uri uri);

    String LJJJJZI(View view);

    int LJJL(Context context, String str, Uri uri, C1536700pyz c1536700pyz);

    void LJJZ(Uri uri);

    InterfaceC1483720obX LJLLILLLL(Context context, String str, Uri uri, long j, C1536700pyz c1536700pyz, boolean z);

    boolean LL(View view);

    void LLD(String str);

    void LLF(String str);

    void initPrefetch();
}
