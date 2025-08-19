package X;

import android.graphics.drawable.Drawable;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.livesdk.chatroom.utils.LiveImageUtils;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0rWO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1595850rWO implements InterfaceC1595860rWP<C039N>, InterfaceC1595720rWB<C039N> {
    @Override // X.InterfaceC1595720rWB
    public final Drawable LIZ(C1594230rTm loadConfig, C039O resourceInfo, InterfaceC1589480rM7 content) {
        Intrinsics.checkNotNullParameter(resourceInfo, "resourceInfo");
        Intrinsics.checkNotNullParameter(loadConfig, "loadConfig");
        Intrinsics.checkNotNullParameter(content, "content");
        IImageModel iImageModel = (IImageModel) C21248617yr.LIZLLL(IImageModel.class);
        iImageModel.setUrls(null);
        return LiveImageUtils.LJ(false, iImageModel);
    }

    @Override // X.InterfaceC1595860rWP
    public final void LIZIZ(C1594230rTm loadConfig, C039O resourceInfo, InterfaceC1589480rM7 content, C1595820rWL callback) {
        Intrinsics.checkNotNullParameter(resourceInfo, "resourceInfo");
        Intrinsics.checkNotNullParameter(loadConfig, "loadConfig");
        Intrinsics.checkNotNullParameter(content, "content");
        Intrinsics.checkNotNullParameter(callback, "callback");
        IImageModel iImageModel = (IImageModel) C21248617yr.LIZLLL(IImageModel.class);
        iImageModel.setUrls(null);
        Drawable drawableLJ = LiveImageUtils.LJ(false, iImageModel);
        if (drawableLJ != null) {
            callback.LIZ(drawableLJ);
        } else {
            callback.LIZIZ("drawable is null", null);
        }
    }
}
