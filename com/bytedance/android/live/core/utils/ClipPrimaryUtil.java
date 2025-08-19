package com.bytedance.android.live.core.utils;

import X.C0W7F;
import android.content.ClipData;
import com.bytedance.bpea.basics.Cert;
import com.bytedance.bpea.cert.token.TokenCert;

/* loaded from: classes14.dex */
public class ClipPrimaryUtil {
    static {
        TokenCert.with("bpea-clipprimaryutil_clipboard");
    }

    public static void setPrimaryText(CharSequence charSequence, Cert cert) {
        C0W7F.LIZIZ(ClipData.newPlainText(charSequence, charSequence), cert);
    }
}
