package X;

import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.im.IMProxy;
import com.ss.android.ugc.aweme.im.service.share.callback.IImFetchBulletDataCallback;
import com.ss.android.ugc.aweme.im.share.api.data.source.SharePanelScene;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.15q7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20684815q7 implements IImFetchBulletDataCallback {
    public static Function1<? super SharePackage, Unit> LIZ;
    public static SharePackage LIZIZ;

    @Override // com.ss.android.ugc.aweme.im.service.share.callback.IImFetchBulletDataCallback
    public final void onDataNotReady(SharePackage unreadySharePackage, Function1<? super SharePackage, Unit> onDataReady) {
        Intrinsics.checkNotNullParameter(unreadySharePackage, "unreadySharePackage");
        Intrinsics.checkNotNullParameter(onDataReady, "onDataReady");
        synchronized (C20684815q7.class) {
            ALog.i("MiniAppIImFetchBulletDataCallback", "onDataNotReady");
            SharePackage sharePackage = LIZIZ;
            if (sharePackage != null) {
                if (IMProxy.get().getShareService().LJIILJJIL(SharePanelScene.MINI_PROGRAM_SHARE_PANEL.getScene())) {
                    sharePackage.getExtras().putAll(unreadySharePackage.getExtras());
                }
                onDataReady.invoke(sharePackage);
                LIZ = null;
                LIZIZ = null;
            } else {
                LIZ = onDataReady;
            }
        }
    }
}
