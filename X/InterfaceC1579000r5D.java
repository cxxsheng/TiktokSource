package X;

import com.bytedance.android.live.core.arch.mvvm.PropertyOwner;
import com.bytedance.android.livesdk.interactivity.api.chatchannel.api.RoomChannelRetrofitApi;
import com.bytedance.android.livesdk.interactivity.api.chatchannel.model.ChannelInviteMessageItem;
import com.bytedance.android.livesdk.interactivity.api.publicscreen.viewpager.PublicScreenAreaPageChangeSource;
import com.bytedance.android.livesdk.interactivity.base.im.RoomChannelIMManager;
import com.bytedance.android.livesdk.interactivity.chatchannel.manager.ChatChannel;
import com.bytedance.android.livesdk.interactivity.chatchannel.manager.ChatChannelAnimManager;
import com.bytedance.android.livesdk.interactivity.chatchannel.manager.ChatChannelGreetingManager;
import io.reactivex.Observable;
import java.util.List;

/* renamed from: X.0r5D, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public interface InterfaceC1579000r5D extends InterfaceC1580430r7W {
    void Bk0(C1578980r5B c1578980r5B);

    void EY0(long j);

    Observable Ef1(int i, int i2, long j);

    void Gk1(ChatChannel chatChannel, int i);

    Observable<C941030aUE<C1580030r6s>> Gr(long j, String str, String str2);

    Observable<C941030aUE<C1580070r6w>> HK0(long j);

    List<InterfaceC1579180r5V> I30();

    InterfaceC1579180r5V IR();

    void J31(long j);

    void L30(long j);

    InterfaceC1579180r5V PB(long j);

    void RO(C0AQ5 c0aq5);

    void Sr0(InterfaceC1578860r4z interfaceC1578860r4z);

    void Tk1(long j, boolean z, boolean z2);

    void Tz(C1578720r4l c1578720r4l);

    AnonymousClass0784 Yd();

    RoomChannelRetrofitApi api();

    C1579050r5I ee();

    ChatChannelGreetingManager f61();

    ChatChannelAnimManager fG();

    void g80(long j);

    RoomChannelIMManager gF();

    C1579190r5W getConfig();

    @Override // X.InterfaceC1580430r7W
    long getRoomId();

    C1578600r4Z getWidgetManager();

    void hL(AbstractC1579450r5w abstractC1579450r5w);

    void ic0(InterfaceC1578860r4z interfaceC1578860r4z);

    void jE0(long j, long j2, Long l, Long l2);

    void kl0();

    void onLoginSuccess();

    void rm0(long j, List<? extends ChannelInviteMessageItem> list);

    void sI0(long j, PublicScreenAreaPageChangeSource publicScreenAreaPageChangeSource);

    ChatChannel vj0(C1579700r6L c1579700r6L);

    void wz0(Object obj, String str);

    PropertyOwner x3();

    void yT0(long j);
}
