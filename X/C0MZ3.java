package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import java.util.LinkedHashMap;
import java.util.Map;

/* renamed from: X.0MZ3, reason: invalid class name */
/* loaded from: classes6.dex */
public final class C0MZ3 {
    public static final Map<Integer, C0MZ4> LIZ;

    static {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        String strLIZ = C0FEA.LIZ(R.string.__res_0x7f114d4b);
        C0MZ5 c0mz5 = new C0MZ5(C0FEA.LIZ(R.string.__res_0x7f114d58), C0FEA.LIZ(R.string.__res_0x7f114d57));
        C0MZ6 c0mz6 = new C0MZ6(C0FEA.LIZ(R.string.__res_0x7f114d5a), C0FEA.LIZ(R.string.__res_0x7f114d59), "");
        C319880CZb c319880CZb = new C319880CZb(C0FEA.LIZ(R.string.__res_0x7f114d56));
        StringBuilder sb = StringBuilderCache.get();
        sb.append(C1754270vdu.LIZ().getProxy().getImPictureChannelPath("im_x_msg_video_tail"));
        sb.append("/im_x_msg_oe_video_tail.mp4");
        linkedHashMap.put(509, new C0MZ4(509, strLIZ, c0mz5, c0mz6, c319880CZb, false, StringBuilderCache.release(sb)));
        String strLIZ2 = C0FEA.LIZ(R.string.__res_0x7f114d4b);
        C0MZ5 c0mz52 = new C0MZ5(C0FEA.LIZ(R.string.__res_0x7f114d68), C0FEA.LIZ(R.string.__res_0x7f114d67));
        C0MZ6 c0mz62 = new C0MZ6(C0FEA.LIZ(R.string.__res_0x7f114d6a), C0FEA.LIZ(R.string.__res_0x7f114d69), "");
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(C1754270vdu.LIZ().getProxy().getImPictureChannelPath("im_x_msg_video_tail"));
        sb2.append("/im_x_msg_video_tail.mp4");
        linkedHashMap.put(30, new C0MZ4(30, strLIZ2, c0mz52, c0mz62, null, false, StringBuilderCache.release(sb2)));
        LIZ = linkedHashMap;
    }
}
