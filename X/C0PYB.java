package X;

import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.livesdk.ktvimpl.base.KtvContext;
import com.bytedance.android.livesdk.message.model.MusicPanel;
import com.bytedance.ies.sdk.widgets.NextLiveData;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0PYB, reason: invalid class name */
/* loaded from: classes8.dex */
public final class C0PYB {
    public static final C0PYB LIZ = new C0PYB();

    public static C0PYA LIZIZ(MusicPanel musicPanel) {
        String str;
        C0PYK c0pyl;
        InterfaceC1162204Zt<Integer> interfaceC1162204ZtBl1;
        Intrinsics.checkNotNullParameter(musicPanel, "musicPanel");
        long jLJIILIIL = musicPanel.getMusic().LJIILIIL();
        String localPath = musicPanel.getLrcLocalPath();
        List<String> listLJIILLIIL = musicPanel.getMusic().LJIILLIIL();
        if (listLJIILLIIL == null || (str = (String) CollectionsKt___CollectionsKt.firstOrNull((List) listLJIILLIIL)) == null) {
            str = "";
        }
        int iLJIILL = musicPanel.getMusic().LJIILL();
        Intrinsics.checkNotNullParameter(localPath, "localPath");
        C0PYA c0pyaLIZ = LIZ(iLJIILL, jLJIILIIL, localPath, str);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("开始解析歌词，id: ");
        sb.append(jLJIILIIL);
        String strRelease = StringBuilderCache.release(sb);
        String strLIZIZ = C269880Ab9.LIZIZ();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(strRelease);
        sb2.append(", invoke class :");
        sb2.append(C0PYA.class.getSimpleName());
        ALogger.i(strLIZIZ, StringBuilderCache.release(sb2));
        KtvContext.L1.getClass();
        NextLiveData<C0PYK> nextLiveData = C0PWP.LJI().R;
        if (c0pyaLIZ.LIZJ.isEmpty()) {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("歌词解析失败 ");
            sb3.append(jLJIILIIL);
            sb3.append("---");
            String strRelease2 = StringBuilderCache.release(sb3);
            String strLIZIZ2 = C269880Ab9.LIZIZ();
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append(strRelease2);
            sb4.append(", invoke class :");
            sb4.append(C0PYA.class.getSimpleName());
            ALogger.i(strLIZIZ2, StringBuilderCache.release(sb4));
            c0pyl = new C0PYH(c0pyaLIZ.LIZ);
        } else {
            StringBuilder sb5 = StringBuilderCache.get();
            sb5.append("歌词解析成功 ");
            sb5.append(jLJIILIIL);
            sb5.append("--");
            sb5.append(c0pyaLIZ.LIZJ.size());
            String strRelease3 = StringBuilderCache.release(sb5);
            String strLIZIZ3 = C269880Ab9.LIZIZ();
            StringBuilder sb6 = StringBuilderCache.get();
            sb6.append(strRelease3);
            sb6.append(", invoke class :");
            sb6.append(C0PYA.class.getSimpleName());
            ALogger.i(strLIZIZ3, StringBuilderCache.release(sb6));
            C650040PUx.o.getClass();
            C650040PUx c650040PUxLIZ = C269190Aa2.LIZ();
            if (c650040PUxLIZ != null && (interfaceC1162204ZtBl1 = c650040PUxLIZ.bl1()) != null) {
                interfaceC1162204ZtBl1.setValue(Integer.valueOf(c0pyaLIZ.LIZJ.size()));
            }
            c0pyl = new C0PYL(c0pyaLIZ.LIZJ, c0pyaLIZ.LIZIZ, c0pyaLIZ.LIZ);
        }
        nextLiveData.setValue(c0pyl);
        return c0pyaLIZ;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0076 A[Catch: Exception -> 0x00ba, TRY_LEAVE, TryCatch #0 {Exception -> 0x00ba, blocks: (B:30:0x0076, B:15:0x003e, B:17:0x0049, B:19:0x0054, B:21:0x0058, B:23:0x005e, B:27:0x006a, B:29:0x0070, B:25:0x0064, B:16:0x0044), top: B:64:0x002d }] */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00d7  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0103  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static X.C0PYA LIZ(int r15, long r16, java.lang.String r18, java.lang.String r19) {
        /*
            Method dump skipped, instructions count: 410
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0PYB.LIZ(int, long, java.lang.String, java.lang.String):X.0PYA");
    }
}
