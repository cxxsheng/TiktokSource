package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;

/* renamed from: X.0Jk9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C504780Jk9 {
    public static final void LIZ(String str, String str2) {
        IMModuleTag iMModuleTag = IMModuleTag.IM_MEDIA_ALBUM_DATA;
        StringBuilder sb = StringBuilderCache.get();
        if (str2 == null) {
            str2 = "CursorLoader}";
        }
        sb.append(str2);
        sb.append(' ');
        sb.append(ThreadMethodProxy.currentThread().getName());
        sb.append(' ');
        sb.append(str);
        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
    }
}
