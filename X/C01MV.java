package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.permission.description.experiments.PermissionTextMutualFollowUpdate;
import com.ss.android.ugc.aweme.permission.description.experiments.PermissionTextShareSubTitleOthers;
import com.ss.android.ugc.aweme.permission.description.experiments.PermissionTextShareSubTitleSelf;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01MV, reason: invalid class name */
/* loaded from: classes.dex */
public final class C01MV {
    public static final /* synthetic */ int LIZ = 0;

    public static String LIZIZ() {
        if (PermissionTextMutualFollowUpdate.LIZ()) {
            String strLJFF = C817760Vvn.LJFF(R.string.__res_0x7f116c00);
            Intrinsics.checkNotNull(strLJFF);
            return strLJFF;
        }
        String strLJFF2 = C817760Vvn.LJFF(R.string.__res_0x7f116bec);
        Intrinsics.checkNotNull(strLJFF2);
        return strLJFF2;
    }

    public static String LIZ() {
        if (PermissionTextMutualFollowUpdate.LIZ()) {
            String strLJFF = C817760Vvn.LJFF(R.string.__res_0x7f116bfd);
            Intrinsics.checkNotNull(strLJFF);
            return strLJFF;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(C817760Vvn.LJFF(R.string.__res_0x7f116bed));
        sb.append(" · ");
        sb.append(C817760Vvn.LJFF(R.string.__res_0x7f116bee));
        return StringBuilderCache.release(sb);
    }

    public static String LIZJ(Integer num) {
        String strLJFF;
        if (PermissionTextMutualFollowUpdate.LIZ()) {
            String strLJFF2 = C817760Vvn.LJFF(R.string.__res_0x7f118d3d);
            Intrinsics.checkNotNull(strLJFF2);
            return strLJFF2;
        }
        if (num != null && num.intValue() == 146) {
            strLJFF = C817760Vvn.LJFF(R.string.__res_0x7f118d2d);
        } else {
            strLJFF = C817760Vvn.LJFF(R.string.__res_0x7f118d3b);
        }
        Intrinsics.checkNotNull(strLJFF);
        return strLJFF;
    }

    public static String LIZLLL(int i, boolean z) {
        if (z) {
            Map<String, String> map = PermissionTextShareSubTitleSelf.LIZ;
            if (PermissionTextShareSubTitleSelf.LIZ(Integer.valueOf(i))) {
                return "";
            }
            return (String) ((Map) PermissionTextShareSubTitleSelf.LIZIZ.getValue()).get(String.valueOf(i));
        }
        return (String) ((Map) PermissionTextShareSubTitleOthers.LIZIZ.getValue()).get(String.valueOf(i));
    }
}
