package com.bytedance.android.live.revenue.common.player.vendor.link;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.text.Regex;

/* loaded from: classes52.dex */
public /* synthetic */ class RevSeiFrame$trimmedAppDataString$2 extends FunctionReferenceImpl implements Function0<String> {
    public RevSeiFrame$trimmedAppDataString$2(Object obj) {
        super(0, obj, RevSeiFrame.class, "parseTrimmedAppDataStr", "parseTrimmedAppDataStr()Ljava/lang/String;", 0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        String str = (String) ((RevSeiFrame) this.receiver).LJI.getValue();
        if (str != null) {
            return new Regex("\\\\\"talk\\\\\":[012]").replace(str, "");
        }
        return null;
    }
}
