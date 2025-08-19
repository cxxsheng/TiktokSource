package X;

import android.view.View;
import com.bytedance.android.live.base.IService;
import com.bytedance.android.live.player.ILivePlatformPlayerManagerAdapter;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdkapi.depend.player.ILivePlatformPlayerProxy;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0PsU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C662830PsU implements ILivePlatformPlayerManagerAdapter {
    public static final C662830PsU a = new C662830PsU();
    public static final ILivePlatformPlayerManagerAdapter b;

    @Override // com.bytedance.android.live.player.ILivePlatformPlayerManagerAdapter
    public final ILivePlatformPlayerProxy curRoomPlayer() {
        return b.curRoomPlayer();
    }

    @Override // com.bytedance.android.live.player.ILivePlatformPlayerManagerAdapter
    public final ILivePlayerClient getCurrentClient() {
        return b.getCurrentClient();
    }

    @Override // com.bytedance.android.live.player.ILivePlatformPlayerManagerAdapter
    public final View getCurrentLivePlayerParent() {
        return b.getCurrentLivePlayerParent();
    }

    static {
        IService iServiceLJIIJ = ServiceManager.LJIIJ(ILivePlatformPlayerManagerAdapter.class);
        Intrinsics.checkNotNullExpressionValue(iServiceLJIIJ, "requireService(...)");
        b = (ILivePlatformPlayerManagerAdapter) iServiceLJIIJ;
    }
}
