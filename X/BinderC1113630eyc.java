package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0eyc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public class BinderC1113630eyc extends AbstractBinderC1112620ewz {
    public final String b;

    public BinderC1113630eyc(String logTag) {
        Intrinsics.checkNotNullParameter(logTag, "logTag");
        this.b = logTag;
    }

    @Override // com.ss.android.ugc.cut_reportor_interface.ICutReporter
    public void report(int i, String str, String str2, String str3, String str4, String str5, String str6) {
        String str7 = this.b;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(i);
        sb.append(" : ");
        sb.append((Object) str);
        sb.append(", ");
        sb.append((Object) str2);
        sb.append(", ");
        sb.append((Object) str3);
        sb.append(", ");
        sb.append((Object) str4);
        sb.append(", ");
        sb.append((Object) str5);
        sb.append(", ");
        sb.append((Object) str6);
        C1113830eyw.LIZ(str7, StringBuilderCache.release(sb));
    }
}
