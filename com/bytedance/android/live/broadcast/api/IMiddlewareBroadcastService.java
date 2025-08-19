package com.bytedance.android.live.broadcast.api;

import X.C0C78;
import X.C0C7A;
import X.C0CDJ;
import X.C0PL2;
import X.C1442240nWd;
import X.C312720C7n;
import X.C639220OvV;
import X.InterfaceC1450060njF;
import X.InterfaceC269820Ab3;
import X.InterfaceC313390CAc;
import X.InterfaceC314190CDe;
import X.InterfaceC314930CGa;
import X.InterfaceC639450Ovs;
import android.content.Context;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.android.live.base.IService;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import io.reactivex.disposables.Disposable;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes52.dex */
public interface IMiddlewareBroadcastService extends IService {
    InterfaceC1450060njF broadcastFloatWindowManager();

    Disposable checkToolbarPermission(Context context, Long l, String str, InterfaceC269820Ab3 interfaceC269820Ab3);

    InterfaceC314930CGa createDigitAvatarPreView(Context context);

    InterfaceC314190CDe createLinkInRoomView(InterfaceC639450Ovs interfaceC639450Ovs, Context context, int i);

    C0C78 createLinkVideoView(Context context, C312720C7n c312720C7n, String str, boolean z);

    InterfaceC313390CAc createVideoTalkView(Context context, String str, boolean z, boolean z2, boolean z3, C0PL2 c0pl2);

    C0CDJ createVoiceRoomVideoView(Context context, String str);

    int getCastingType();

    String getLiveCoreVersion();

    boolean hasPoiPermission();

    void init();

    boolean isAudienceCasting();

    boolean isCasting();

    boolean isPlayingGame();

    void justReportRoomEvent(int i, long j, int i2, String str);

    C0C7A linkEffectHelper();

    void markPopupShown(int i);

    void minimizeCast();

    void openRoomIntroDialog(FragmentActivity fragmentActivity, IRoom iRoom, LiveMode liveMode, Long l, C1442240nWd c1442240nWd, Function1<? super C1442240nWd, Unit> function1, Function1<? super Boolean, Unit> function12);

    void pauseCast(Integer num);

    void resumeCast(Integer num);

    boolean shouldShowGuidePromptBubble(int i);

    void startCast(C639220OvV c639220OvV);

    void stopCast(Integer num);

    void stopCast(Integer num, String str);

    void updateCastSize(float f, float f2, float f3, float f4, int i, int i2);

    void updateCastSize(String str, float f, float f2, float f3, float f4, int i, int i2);
}
