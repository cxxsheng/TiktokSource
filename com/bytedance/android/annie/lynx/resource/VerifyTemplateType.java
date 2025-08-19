package com.bytedance.android.annie.lynx.resource;

/* loaded from: classes26.dex */
public enum VerifyTemplateType {
    EMPTY_FILE("Empty file"),
    BROKEN_FILE("Broken file"),
    VERIFY_SUCCEED("Verify succeed");

    public final String TYPE;

    public final String getTYPE() {
        return this.TYPE;
    }

    VerifyTemplateType(String str) {
        this.TYPE = str;
    }
}
