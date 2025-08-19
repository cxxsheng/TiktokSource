package X;

import com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import io.reactivex.disposables.Disposable;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* renamed from: X.16kZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public interface InterfaceC20905216kZ extends InterfaceC926170a6G {
    C20938216pt DD0(String str);

    List<ILinkPlayerInfoBridge> G30(boolean z);

    int LLILLIZIL();

    C317130COm UQ0();

    C20938216pt bA(String str);

    String getGuestAnchorLinkMicId();

    C14R4 getPkAudienceLogData();

    String getSelfAnchorLinkMicId();

    void hideInteractDialog();

    boolean isInSelfAnchorLink();

    void leaveChannel();

    void markSwitchToMulti(boolean z);

    Disposable registerOnlineListChange(Function1<? super List<? extends ILinkPlayerInfoBridge>, Unit> function1);

    void registerPkGuestLynxDataObserver(Observer<String> observer);

    void resetLinkData();

    boolean sd0(String str);

    void tryLoadPkAudienceWidget();

    void tryUnLoadPkAudienceWidget();

    void unRegisterPkGuestLynxDataObserver(Observer<String> observer);
}
