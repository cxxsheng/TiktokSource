package com.bytedance.android.live.lynx.open;

import com.bytedance.android.live.broadcastgame.api.interactgame.IInteractGameService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.lynx.tasm.behavior.LynxContext;
import com.lynx.tasm.ui.image.FrescoImageView;
import com.lynx.tasm.ui.image.UIImage;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes32.dex */
public final class OpenAvatar extends UIImage<FrescoImageView> {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OpenAvatar(LynxContext context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // com.lynx.tasm.ui.image.UIImage, com.lynx.tasm.behavior.ui.image.AbsUIImage
    public final void setSource(String str) {
        String strRelease;
        if (str == null) {
            return;
        }
        IInteractGameService iInteractGameService = (IInteractGameService) ServiceManager.getService(IInteractGameService.class);
        if (iInteractGameService == null || (strRelease = iInteractGameService.decryptUserInfo(str)) == null || strRelease.length() == 0) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("res:///");
            sb.append(R.drawable.__res_0x7f08170d);
            strRelease = StringBuilderCache.release(sb);
        }
        super.setSource(strRelease);
    }
}
