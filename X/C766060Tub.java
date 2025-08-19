package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.tools.draftui.drafttrans.DraftTransManager;
import com.ss.android.ugc.aweme.tools.draftui.drafttrans.util.FileExtKt;
import java.io.File;
import java.util.UUID;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Tub, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C766060Tub {
    public static final String LIZ(int i) {
        String strRelease;
        String str = null;
        if (i == 2) {
            StringBuilder sb = StringBuilderCache.get();
            String str2 = DraftTransManager.LIZJ;
            if (str2 != null) {
                str = str2;
            } else {
                Intrinsics.throwUninitializedPropertyAccessException("tempWorkspace");
            }
            sb.append(str);
            sb.append(UUID.randomUUID());
            sb.append(".zip");
            strRelease = StringBuilderCache.release(sb);
        } else {
            StringBuilder sb2 = StringBuilderCache.get();
            String str3 = DraftTransManager.LIZJ;
            if (str3 != null) {
                str = str3;
            } else {
                Intrinsics.throwUninitializedPropertyAccessException("tempWorkspace");
            }
            sb2.append(str);
            sb2.append(UUID.randomUUID());
            strRelease = StringBuilderCache.release(sb2);
        }
        FileExtKt.LJ(new File(strRelease));
        return strRelease;
    }
}
