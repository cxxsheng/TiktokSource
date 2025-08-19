package X;

import com.ss.android.ugc.aweme.shortvideo.flowcontrol.service.RecordService;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0R4w, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C694230R4w {
    @JvmStatic
    public static RecordService.RecordConfig LIZ(Function1 block) {
        Intrinsics.checkNotNullParameter(block, "block");
        RecordService.RecordConfig.Builder builder = new RecordService.RecordConfig.Builder();
        block.invoke(builder);
        return new RecordService.RecordConfig(builder);
    }
}
