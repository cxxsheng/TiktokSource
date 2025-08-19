package X;

import Y.AConsumerS109S0100000_22;
import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.livesdk.chatroom.event.UserProfileEvent;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.ies.sdk.widgets.DataCenter;
import io.reactivex.disposables.Disposable;

/* renamed from: X.0atc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public interface InterfaceC956770atc {
    void LIZ(Context context, Throwable th);

    InterfaceC1162204Zt<Long> LIZIZ();

    void LIZJ(FragmentActivity fragmentActivity);

    InterfaceC1162204Zt<Integer> LIZLLL();

    Disposable LJ(DataCenter dataCenter, String str);

    boolean LJFF();

    InterfaceC1162204Zt<Boolean> LJI();

    InterfaceC1162204Zt<Long> LJII();

    Disposable LJIIIIZZ(long j, boolean z, C956880atn c956880atn, AConsumerS109S0100000_22 aConsumerS109S0100000_22);

    Dialog LJIIIZ(FragmentActivity fragmentActivity, IRoom iRoom, IBaseUser iBaseUser, boolean z, boolean z2, UserProfileEvent userProfileEvent, Bundle bundle);

    void LJIIJ(FragmentActivity fragmentActivity);

    Dialog getEnsureKickOutDialog(Context context, long j, String str, String str2, String str3);

    boolean isRecording();

    void userInfoAutoAntiDeterioration();
}
