package X;

import com.ss.android.ugc.aweme.utils.FileMetaInfoQueryManager;
import com.ss.android.vesdk.VEUtils;
import kotlin.jvm.JvmStatic;
import kotlin.text.StringsKt__StringsJVMKt;

/* renamed from: X.0SAa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C721050SAa {
    public static final /* synthetic */ int LIZ = 0;

    @JvmStatic
    public static final int LIZ(String str) {
        if (str == null) {
            return 0;
        }
        int[] iArr = new int[10];
        if (VEUtils.getAudioFileInfo(str, iArr) == 0) {
            return iArr[3];
        }
        if (StringsKt__StringsJVMKt.startsWith$default(str, "http", false, 2, null)) {
            return -1;
        }
        return FileMetaInfoQueryManager.LJIIJ(17, str);
    }
}
