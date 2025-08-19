package com.bytedance.android.live.lynx.open;

import android.text.SpannableStringBuilder;
import com.bytedance.android.live.broadcastgame.api.interactgame.IInteractGameService;
import com.bytedance.android.live.utility.ServiceManager;
import com.lynx.tasm.behavior.shadow.text.TextShadowNode;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes32.dex */
public final class OpenNicknameShadowNode extends TextShadowNode {
    @Override // com.lynx.tasm.behavior.shadow.text.TextShadowNode
    public final boolean isBoringSpan() {
        return false;
    }

    @Override // com.lynx.tasm.behavior.shadow.text.BaseTextShadowNode
    public final void appendText(SpannableStringBuilder sb, String str, boolean z) {
        String strDecryptUserInfo;
        Intrinsics.checkNotNullParameter(sb, "sb");
        if (str != null) {
            IInteractGameService iInteractGameService = (IInteractGameService) ServiceManager.getService(IInteractGameService.class);
            if (iInteractGameService == null || (strDecryptUserInfo = iInteractGameService.decryptUserInfo(str)) == null) {
                strDecryptUserInfo = "";
            }
            sb.append((CharSequence) strDecryptUserInfo);
        }
    }
}
