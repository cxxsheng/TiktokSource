package com.byted.mgl.merge.dep.privacy.clipboard;

import android.content.ClipData;
import android.content.ClipboardManager;
import com.GlobalProxyLancet;
import com.byted.mgl.merge.service.api.privacy.clipboard.IPrivacyClipboard;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public final class PrivacyClipboardImpl implements IPrivacyClipboard {
    public static final PrivacyClipboardImpl INSTANCE = new PrivacyClipboardImpl();

    @Override // com.byted.mgl.merge.service.api.privacy.clipboard.IPrivacyClipboard
    public ClipData getPrimaryClip(ClipboardManager clipboardManager, String token) {
        Intrinsics.checkNotNullParameter(token, "token");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getPrimaryClip() called with token = ");
        sb.append(token);
        BdpLogger.d("privacy.def.clipboard", StringBuilderCache.release(sb));
        if (clipboardManager != null) {
            return GlobalProxyLancet.com_ss_android_ugc_aweme_backflow_clipboard_ClipboardManagerLancet_getPrimaryClip(clipboardManager);
        }
        return null;
    }

    @Override // com.byted.mgl.merge.service.api.privacy.clipboard.IPrivacyClipboard
    public void setPrimaryClip(ClipboardManager clipboardManager, ClipData data, String token) {
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(token, "token");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setPrimaryClip() called with token = ");
        sb.append(token);
        BdpLogger.d("privacy.def.clipboard", StringBuilderCache.release(sb));
        if (clipboardManager != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_backflow_clipboard_ClipboardManagerLancet_setPrimaryClip(clipboardManager, data);
        }
    }
}
