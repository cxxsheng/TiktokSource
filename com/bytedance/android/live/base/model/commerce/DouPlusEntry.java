package com.bytedance.android.live.base.model.commerce;

import java.io.Serializable;
import java.util.HashMap;

/* loaded from: classes34.dex */
public class DouPlusEntry implements Serializable {
    public String douPlusEntry;
    public boolean enableShareEntry;
    public boolean hasDouPlusEntry;
    public boolean isEcpEntryMode;
    public HashMap<String, String> urlParams = new HashMap<>();
    public HashMap<String, String> dialogParams = new HashMap<>();

    public static DouPlusEntry defaultOne() {
        return new DouPlusEntry(false, "");
    }

    public DouPlusEntry(boolean z, String str) {
        this.hasDouPlusEntry = z;
        this.douPlusEntry = str;
    }
}
