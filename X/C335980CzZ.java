package X;

import com.bytedance.android.ec.core.abtest.ECSettingKeys;
import com.bytedance.android.ec.core.utils.ECUrlUtil;
import com.bytedance.android.shopping.anchorv4.vm.AnchorV4VM;
import com.bytedance.common.profilesdk.ProfileManager;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0CzZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C335980CzZ {
    public static final boolean LIZ;
    public static final int LIZIZ;
    public static final int LIZJ;

    static {
        boolean z = true;
        if (ECSettingKeys.getIESEC_HALF_PDP_TITLE_SINGLE_LINE() != 1) {
            z = false;
        }
        LIZ = z;
        LIZIZ = ECSettingKeys.getIESEC_HALF_PDP_HEAD_HAS_COMMENT();
        LIZJ = ECSettingKeys.getIESEC_HALF_PDP_TITLE_SINGLE_LINE();
    }

    public static boolean LIZIZ(AnchorV4VM anchorV4VM) {
        Intrinsics.checkNotNullParameter(anchorV4VM, "anchorV4VM");
        if (!anchorV4VM.sl1().LIZ && anchorV4VM.rl1() > 73) {
            return true;
        }
        return false;
    }

    public static String LIZ(AnchorV4VM anchorV4VM, String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(anchorV4VM, "anchorV4VM");
        if (LIZJ(anchorV4VM, url)) {
            ECUrlUtil eCUrlUtil = ECUrlUtil.INSTANCE;
            return eCUrlUtil.replaceOrAppend(eCUrlUtil.replaceOrAppend(url, "height_percent", "80"), "use_real_screen_height", ProfileManager.VERSION);
        }
        return url;
    }

    public static boolean LIZJ(AnchorV4VM anchorV4VM, String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(anchorV4VM, "anchorV4VM");
        if (!LIZIZ(anchorV4VM) || !StringsKt__StringsKt.contains$default((CharSequence) url, (CharSequence) "height_percent", false, 2, (Object) null)) {
            return false;
        }
        Iterator<T> it = ECSettingKeys.getPDP_ADJUST_SCHEMA_HEIGHT_WHITE_LIST().iterator();
        while (it.hasNext()) {
            if (StringsKt__StringsKt.contains$default((CharSequence) url, (CharSequence) it.next(), false, 2, (Object) null)) {
                return true;
            }
        }
        return false;
    }
}
