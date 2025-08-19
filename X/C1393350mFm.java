package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.beauty.UlikeBeautyData;
import com.ss.android.ugc.aweme.tools.beauty.env.BeautyContext;
import com.ss.android.ugc.tools.utils.FileUtils;
import java.io.File;
import java.util.ArrayList;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0mFm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1393350mFm {
    public static ArrayList<UlikeBeautyData> LIZ = new ArrayList<>();

    @JvmStatic
    public static final boolean LIZIZ(String resType) {
        Intrinsics.checkNotNullParameter(resType, "resType");
        InterfaceC1394080mGx ulikeAVSetting = BeautyContext.INSTANCE.getUlikeAVSetting();
        if (ulikeAVSetting == null) {
            return false;
        }
        ulikeAVSetting.LIZ();
        String strLIZ = LIZ(resType);
        StringBuilder sb = StringBuilderCache.get();
        sb.append(strLIZ);
        sb.append(File.separator);
        sb.append("config.json");
        return FileUtils.LIZJ(StringBuilderCache.release(sb));
    }

    /* JADX WARN: Removed duplicated region for block: B:131:0x0207  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x01d1 A[EDGE_INSN: B:164:0x01d1->B:112:0x01d1 BREAK  A[LOOP:6: B:95:0x019d->B:167:?], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:167:? A[LOOP:6: B:95:0x019d->B:167:?, LOOP_END, SYNTHETIC] */
    @kotlin.jvm.JvmStatic
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.String LIZ(java.lang.String r10) {
        /*
            Method dump skipped, instructions count: 526
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1393350mFm.LIZ(java.lang.String):java.lang.String");
    }
}
