package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;

/* renamed from: X.0v9p, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1735620v9p {
    public static void LIZ(InterfaceC1735610v9o interfaceC1735610v9o, int i, long j) {
        int iLJ = interfaceC1735610v9o.LJ();
        if (iLJ <= i) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("trimCacheDb2Size, beforeLines=");
            sb.append(iLJ);
            sb.append(",maxCacheCount=");
            sb.append(i);
            sb.append("  return ");
            IMLog.i("AutoEmojiCache", StringBuilderCache.release(sb));
            return;
        }
        interfaceC1735610v9o.LIZIZ(j);
        int iLJ2 = interfaceC1735610v9o.LJ();
        if (iLJ2 <= i) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("trimCacheDb2Size,maxCacheCount=");
            sb2.append(i);
            sb2.append(",beforeLines=");
            sb2.append(iLJ);
            sb2.append(",step1Lines=");
            sb2.append(iLJ2);
            sb2.append("  return ");
            IMLog.i("AutoEmojiCache", StringBuilderCache.release(sb2));
            interfaceC1735610v9o.LJIIJ();
            return;
        }
        interfaceC1735610v9o.LIZJ(iLJ2 - i);
        int iLJ3 = interfaceC1735610v9o.LJ();
        if (iLJ3 <= i) {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("trimCacheDb2Size,maxCacheCount=");
            sb3.append(i);
            sb3.append(",beforeLines=");
            sb3.append(iLJ);
            sb3.append(",step1Lines=");
            sb3.append(iLJ2);
            sb3.append(",step2Lines=");
            sb3.append(iLJ3);
            sb3.append("  return ");
            IMLog.i("AutoEmojiCache", StringBuilderCache.release(sb3));
            interfaceC1735610v9o.LJIIJ();
            return;
        }
        int i2 = iLJ3 - i;
        interfaceC1735610v9o.LIZ(i2);
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append("trimCacheDb2Size,maxCacheCount=");
        sb4.append(i);
        sb4.append(",beforeLines=");
        sb4.append(iLJ);
        sb4.append(",step1Lines=");
        sb4.append(iLJ2);
        sb4.append(",step2Lines=");
        sb4.append(iLJ3);
        sb4.append(",step3NeedDelCount=");
        sb4.append(i2);
        sb4.append(" return ");
        IMLog.i("AutoEmojiCache", StringBuilderCache.release(sb4));
        interfaceC1735610v9o.LJIIJ();
    }
}
