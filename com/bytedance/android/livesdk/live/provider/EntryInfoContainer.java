package com.bytedance.android.livesdk.live.provider;

import X.C273120AgN;

/* loaded from: classes52.dex */
public class EntryInfoContainer {
    public static volatile EntryInfoContainer LIZIZ = new EntryInfoContainer();
    public C273120AgN LIZ;

    public static void setEntryInfo(C273120AgN c273120AgN) {
        LIZIZ.LIZ = c273120AgN;
    }

    public static C273120AgN getEntryInfo(boolean z) {
        C273120AgN c273120AgN = LIZIZ.LIZ;
        if (z) {
            LIZIZ.LIZ = null;
        }
        return c273120AgN;
    }
}
