package X;

import android.content.DialogInterface;
import android.view.View;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.liveinteract.plantform.base.ILinkUserInfoCenter;
import com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge;
import com.bytedance.android.live.ui.BaseLiveBackground;
import com.bytedance.ies.sdk.widgets.Widget;
import com.google.gson.JsonObject;
import io.reactivex.disposables.Disposable;
import io.reactivex.subjects.BehaviorSubject;
import io.reactivex.subjects.PublishSubject;
import java.util.List;

/* renamed from: X.0C3E, reason: invalid class name */
/* loaded from: classes52.dex */
public interface C0C3E {
    public static final PublishSubject<C0C3E> LJJJJIZL = PublishSubject.create();

    int LIZJ();

    View LJJIJIIJIL();

    boolean LJLJJLL(int i);

    void Mg();

    BehaviorSubject<Boolean> Ng();

    void Og(int i, int i2, String str, boolean z);

    void Pg(String str, boolean z);

    boolean Qg();

    boolean Rg();

    void Sg(int i);

    void Tg(int i, String str);

    void Ug();

    void Vg(C293010BTs c293010BTs);

    void Xg(boolean z);

    void Yg(int i);

    Widget Zg();

    void bc(int i, boolean z);

    void bh(boolean z);

    void ch(Disposable disposable);

    boolean dh();

    void eh(String str);

    void fastMatchJump(long j, String str, String str2);

    void fh(int i, int i2, int i3, String str, int i4, boolean z);

    ILinkUserInfoCenter<ILinkPlayerInfoBridge> getLinkUserInfoCenter();

    void getUserWaitingInfo(String str, int i, ILinkUserInfoCenter.IUserWaitingInfoCallback iUserWaitingInfoCallback);

    void gh(int i);

    void handleInteractClick();

    void hh(String str, int i, int i2, DialogInterface.OnDismissListener onDismissListener);

    void initAndTurnOnChorusKTV();

    void initAndTurnOnKTV();

    void initAndTurnOnRadioLinkmicRoom(Runnable runnable, Runnable runnable2);

    void initAndTurnOnVoiceChatRoom();

    boolean isMicRoomHost(String str);

    void jh(int i, long j, String str, String str2);

    void kh();

    BaseLiveBackground m();

    void mh(int i, String str);

    void multiAnchorLoadVideoTalk();

    void multiAnchorUnloadVideoTalk();

    void nh(int i, int i2, int i3, String str);

    boolean oh();

    void permitPrepareApply(long j, String str);

    boolean ph();

    void pkInviteFailLoadWidget();

    void pkInviteUnloadWidget();

    void prepareApply(String str);

    void prepareInvite(long j, IBaseUser iBaseUser, String str);

    void qh();

    void rh(int i, int i2, List<Integer> list);

    void sh();

    void updateLinkMicStatus(C668030Q2c c668030Q2c, C0C3W c0c3w, InterfaceC945780abt interfaceC945780abt);

    void updateViewInLiveBg(String str, JsonObject jsonObject, C0C3W c0c3w);

    void y9(int i, boolean z);
}
