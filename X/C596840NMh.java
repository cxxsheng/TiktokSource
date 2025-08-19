package X;

import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.android.ec.sdk.log.ECLogService;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0NMh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C596840NMh extends C596880NMl {
    @Override // X.C596880NMl
    public final void LIZLLL() {
        ECLogService eCLogService = ECLogService.INSTANCE;
        ECLogService.ECLogger eCLoggerTag = eCLogService.tag("测试播放范围");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("before:top:");
        sb.append(this.LIZJ.top);
        sb.append(";right:");
        sb.append(this.LIZJ.right);
        sb.append(";bottom:");
        sb.append(this.LIZJ.bottom);
        sb.append(";left:");
        sb.append(this.LIZJ.left);
        eCLoggerTag.d(StringBuilderCache.release(sb));
        ECLogService.ECLogger eCLoggerTag2 = eCLogService.tag("测试播放范围");
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("after:top:");
        sb2.append(this.LIZJ.top);
        sb2.append(";right:");
        sb2.append(this.LIZJ.right);
        sb2.append(";bottom:");
        sb2.append(this.LIZJ.bottom);
        sb2.append(";left:");
        sb2.append(this.LIZJ.left);
        eCLoggerTag2.d(StringBuilderCache.release(sb2));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C596840NMh(RecyclerView recyclerView) {
        super(recyclerView);
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
    }
}
