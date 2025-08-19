package X;

import android.view.ViewGroup;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.LiveToolbarWidget;
import com.bytedance.android.livesdk.toolbarservice.api.IToolbarService;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.memoryx.StringBuilderCache;
import io.reactivex.disposables.Disposable;

/* renamed from: X.0r2g, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public class C1577430r2g implements InterfaceC1577450r2i {
    public int LIZ;
    public final int LIZIZ;
    public final /* synthetic */ Room LIZJ;
    public final /* synthetic */ LiveToolbarWidget LIZLLL;

    public final void LIZ(C1888507Lc c1888507Lc) {
        ViewGroup viewGroup;
        if (C1576390r10.LIZ(this.LIZJ, this.LIZLLL.isScreenPortrait())) {
            int i = this.LIZ + 1;
            this.LIZ = i;
            if (i >= this.LIZIZ) {
                RoomContext dataContext = this.LIZLLL.getDataContext();
                if (C1674706aM.LIZ(this.LIZLLL.dataCenter, dataContext) != null && C1674706aM.LIZ(this.LIZLLL.dataCenter, dataContext).yl0().getValue() != null) {
                    ALogger.i("LiveToolbarWidget", "IToolbarInitLoadListener onComponentLoadFinish call ToolbarAndCommentShowCtrlManager notifyToolbarReady");
                    C1674706aM.LIZ(this.LIZLLL.dataCenter, dataContext).yl0().getValue().LIZ();
                }
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("IToolbarInitLoadListener onComponentLoadFinish, id: ");
            sb.append(c1888507Lc.LIZ);
            sb.append(", finishedComponentCount: ");
            sb.append(this.LIZ);
            sb.append(", maskViewCount: ");
            sb.append(this.LIZIZ);
            ALogger.i("LiveToolbarWidget", StringBuilderCache.release(sb));
            return;
        }
        if (!C1576390r10.LIZJ(this.LIZJ, this.LIZLLL.isScreenPortrait()) || (viewGroup = this.LIZLLL.maskContainer) == null || viewGroup.getVisibility() == 8) {
            return;
        }
        this.LIZ++;
        int childCount = this.LIZLLL.maskContainer.getChildCount();
        int i2 = this.LIZ;
        if (i2 < childCount) {
            UIUtils.setViewVisibility(this.LIZLLL.maskContainer.getChildAt(childCount - i2), 4);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("IToolbarInitLoadListener set children INVISIBLE, index: ");
            sb2.append(childCount - this.LIZ);
            ALogger.i("LiveToolbarWidget", StringBuilderCache.release(sb2));
        } else {
            ALogger.i("LiveToolbarWidget", "IToolbarInitLoadListener set maskContainer GONE");
            UIUtils.setViewVisibility(this.LIZLLL.maskContainer, 8);
            Disposable disposable = this.LIZLLL.maskContainerGoneDisposable;
            if (disposable != null) {
                disposable.dispose();
            }
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("IToolbarInitLoadListener onComponentLoadFinish, id: ");
        sb3.append(c1888507Lc.LIZ);
        sb3.append(", finishedComponentCount: ");
        sb3.append(this.LIZ);
        sb3.append(", maskViewCount: ");
        sb3.append(childCount);
        ALogger.i("LiveToolbarWidget", StringBuilderCache.release(sb3));
    }

    public C1577430r2g(LiveToolbarWidget liveToolbarWidget, Room room) {
        this.LIZLLL = liveToolbarWidget;
        this.LIZJ = room;
        InterfaceC1577440r2h interfaceC1577440r2h = ((IToolbarService) ServiceManager.getService(IToolbarService.class)).toolbarUtil();
        this.LIZIZ = Math.min(interfaceC1577440r2h.LIZIZ(liveToolbarWidget.dataCenter, liveToolbarWidget.isScreenPortrait()), interfaceC1577440r2h.LIZ(liveToolbarWidget.dataCenter, liveToolbarWidget.isScreenPortrait()));
    }
}
