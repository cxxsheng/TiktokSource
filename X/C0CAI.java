package X;

import com.bytedance.android.live.liveinteract.multianchor.model.LinkmicPositionItem;
import com.bytedance.android.live.liveinteract.plantform.base.ILinkUserInfo;
import com.bytedance.android.live.liveinteract.plantform.model.ILinkMicQuickInteract;
import com.bytedance.android.live.liveinteract.plantform.model.IWaitingListUser;
import java.util.List;

/* renamed from: X.0CAI, reason: invalid class name */
/* loaded from: classes52.dex */
public interface C0CAI<T extends ILinkUserInfo> {
    void LJIIIIZZ(String str, String str2);

    void LJIIJ(List<T> list);

    void LJIIJJI(String str, String str2, boolean z);

    void LJIIL(List<T> list, List<T> list2);

    void LJIILIIL(List<LinkmicPositionItem> list);

    void LJIILJJIL(List<T> list);

    void LJIILL(String str, long j, String str2, ILinkMicQuickInteract iLinkMicQuickInteract);

    void LJIILLIIL();

    void LJIIZILJ(List<T> list, long j, IWaitingListUser iWaitingListUser);
}
