package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;

/* renamed from: X.0xug, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1841550xug {
    public static void LIZ(String str) {
        IMModuleTag iMModuleTag = IMModuleTag.SHARE_PANEL;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("share panel insert recent share group. ");
        sb.append(str);
        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
    }
}
