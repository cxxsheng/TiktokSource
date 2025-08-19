package com.bytedance.android.live.ktv.common.music.download;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class DownLoadFailException extends Exception {
    public final int errCode;

    public final int getErrCode() {
        return this.errCode;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DownLoadFailException(int i, String errMsg) {
        super(errMsg);
        Intrinsics.checkNotNullParameter(errMsg, "errMsg");
        this.errCode = i;
    }
}
