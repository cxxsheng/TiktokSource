package X;

import com.ss.android.ugc.aweme.emoji.smallemoji.online.model.OnlineSmallEmojiResInfo;
import com.ss.android.ugc.aweme.im.sdk.utils.IMKevaConfig;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0vLt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public class C1743100vLt implements InterfaceC1743090vLs {
    @Override // X.InterfaceC1743090vLs
    public final void LJIIJJI(String key, OnlineSmallEmojiResInfo onlineSmallEmojiResInfo) {
        Intrinsics.checkNotNullParameter(key, "key");
        IMKevaConfig.Companion.getClass();
        C1750190vXK.LIZ().saveByParcel(key, onlineSmallEmojiResInfo, false);
    }
}
