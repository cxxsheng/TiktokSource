package X;

import android.content.Context;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.im.service.share.callback.IImShareCallback;
import com.ss.android.ugc.aweme.im.share.api.sharelist.IMShareContactType;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0cut, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1034440cut implements InterfaceC1034410cuq {
    @Override // X.InterfaceC1034410cuq
    public final void LIZ(Context context, C1034450cuu c1034450cuu, C1082370eAC config, IMContact iMContact, IMShareContactType itemType, C776290UQm c776290UQm) {
        IImShareCallback iImShareCallback;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(itemType, "itemType");
        SharePackage sharePackage = config.LIZLLL;
        if (sharePackage != null && (iImShareCallback = config.LJIIIZ) != null) {
            iImShareCallback.onChannelShare(itemType.getKey(), sharePackage);
        }
    }
}
