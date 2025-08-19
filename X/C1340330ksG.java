package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonSyntaxException;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.sticker.data.InteractStickerStruct;
import com.ss.android.ugc.aweme.sticker.data.StickerAttrStruct;
import com.ss.android.ugc.aweme.utils.GsonProvider;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ksG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1340330ksG {
    public static final Aweme LIZ(Aweme aweme) {
        if (aweme == null) {
            return null;
        }
        if (aweme.getAwemeType() == 13) {
            return aweme.getForwardItem();
        }
        return aweme;
    }

    public static final StickerAttrStruct LIZIZ(InteractStickerStruct interactStickerStruct) {
        try {
            return (StickerAttrStruct) GsonProtectorUtils.fromJson(GsonProvider.CC.get().getGson(), interactStickerStruct.getAttr(), StickerAttrStruct.class);
        } catch (JsonSyntaxException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.st.inf2.int3.con9.int51", "getStickerAttr", "com/google/gson/JsonSyntaxException", ProfileManager.VERSION);
            return null;
        }
    }

    public static final String LIZJ(Aweme aweme) {
        if (aweme == null) {
            return "";
        }
        if (aweme.getAwemeType() == 13 && aweme.getForwardItem() != null) {
            Aweme forwardItem = aweme.getForwardItem();
            Intrinsics.checkNotNull(forwardItem);
            return forwardItem.getAid();
        }
        return aweme.getAid();
    }

    public static final User LIZLLL(Aweme aweme) {
        if (aweme == null) {
            return null;
        }
        if (aweme.getAwemeType() == 13 && aweme.getForwardItem() != null) {
            Aweme forwardItem = aweme.getForwardItem();
            Intrinsics.checkNotNull(forwardItem);
            return forwardItem.getAuthor();
        }
        return aweme.getAuthor();
    }
}
