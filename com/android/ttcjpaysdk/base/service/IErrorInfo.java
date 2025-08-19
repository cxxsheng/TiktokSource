package com.android.ttcjpaysdk.base.service;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public interface IErrorInfo {
    public static final Companion Companion = Companion.$$INSTANCE;

    int getCode();

    String getMsg();

    public static final class Companion {
        public static final /* synthetic */ Companion $$INSTANCE = new Companion();

        public final IErrorInfo failed(String msg) {
            Intrinsics.checkNotNullParameter(msg, "msg");
            return error(1, msg);
        }

        public final IErrorInfo success(String msg) {
            Intrinsics.checkNotNullParameter(msg, "msg");
            return error(0, msg);
        }

        public final IErrorInfo error(final int i, final String msg) {
            Intrinsics.checkNotNullParameter(msg, "msg");
            return new IErrorInfo() { // from class: com.android.ttcjpaysdk.base.service.IErrorInfo$Companion$error$1
                @Override // com.android.ttcjpaysdk.base.service.IErrorInfo
                public int getCode() {
                    return i;
                }

                @Override // com.android.ttcjpaysdk.base.service.IErrorInfo
                public String getMsg() {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("PayComponent:");
                    sb.append(msg);
                    return StringBuilderCache.release(sb);
                }
            };
        }
    }
}
