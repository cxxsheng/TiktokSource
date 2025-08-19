package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.im.sdk.abtest.PineappleRedPacketSetting;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ShareAwemeContent;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0v4z, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1732620v4z {
    public static final /* synthetic */ int LIZ = 0;

    @JvmStatic
    public static final boolean LIZ(Aweme aweme) {
        if (PineappleRedPacketSetting.LIZ() && PlatformAbility.LIZIZ.getRelation().LJIIZILJ(aweme)) {
            return true;
        }
        return false;
    }

    @JvmStatic
    public static final boolean LIZIZ(ShareAwemeContent shareAwemeContent) {
        String pineapple;
        if (PineappleRedPacketSetting.LIZ()) {
            String pineapple2 = null;
            if (shareAwemeContent != null) {
                pineapple = shareAwemeContent.getPineapple();
            } else {
                pineapple = null;
            }
            if (!Intrinsics.areEqual(pineapple, ProfileManager.VERSION)) {
                if (shareAwemeContent != null) {
                    pineapple2 = shareAwemeContent.getPineapple();
                }
                if (Intrinsics.areEqual(pineapple2, "2")) {
                    return true;
                }
                return false;
            }
            return true;
        }
        return false;
    }
}
