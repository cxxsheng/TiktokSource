package com.bytedance.android.ec.sdk.helper;

import com.bytedance.android.ec.sdk.log.ECLogService;
import com.bytedance.android.ec.sdk.log.ILogger;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public final class ECommerceLogUtil {
    public static final ECommerceLogUtil INSTANCE = new ECommerceLogUtil();

    public static void LIZIZ(String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        ECLogService eCLogService = ECLogService.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(ECommerceScene.WERITE_COMMENT.getTag());
        sb.append('_');
        sb.append("HostUploadMultiFileAbility");
        eCLogService.tag(StringBuilderCache.release(sb)).i(msg);
    }

    public final void dForCommentScene(String str, String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        ECLogService eCLogService = ECLogService.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(ECommerceScene.COMMENT.getTag());
        sb.append('_');
        if (str == null) {
            str = "";
        }
        sb.append(str);
        eCLogService.tag(StringBuilderCache.release(sb)).d(msg);
    }

    public final void iForCommentScene(String str, String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        ECLogService eCLogService = ECLogService.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(ECommerceScene.COMMENT.getTag());
        sb.append('_');
        if (str == null) {
            str = "";
        }
        sb.append(str);
        eCLogService.tag(StringBuilderCache.release(sb)).i(msg);
    }

    public static void LIZ(String str, String msg, Exception e) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        Intrinsics.checkNotNullParameter(e, "e");
        ECLogService eCLogService = ECLogService.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(ECommerceScene.WERITE_COMMENT.getTag());
        sb.append('_');
        sb.append(str);
        ECLogService.ECLogger eCLoggerTag = eCLogService.tag(StringBuilderCache.release(sb));
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(msg);
        sb2.append(",error:");
        sb2.append(e.getMessage());
        ILogger.DefaultImpls.e$default(eCLoggerTag, StringBuilderCache.release(sb2), null, 2, null);
    }
}
