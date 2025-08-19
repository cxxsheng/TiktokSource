package com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.loader;

import X.AnonymousClass0799;
import X.C04PL;
import X.C04YG;
import X.C06RW;
import X.C078V;
import X.C07A3;
import X.C07M8;
import X.C1635900sYz;
import X.C1637570sbg;
import X.C1713006gX;
import X.C1771906q2;
import X.C1789106so;
import X.C1792506tM;
import X.C18557078m;
import X.C1863407Bl;
import X.C1951107dq;
import X.C266830ARa;
import X.C270180Abd;
import X.C307070Bu2;
import X.C941030aUE;
import X.C945080aal;
import X.InterfaceC1618680s7D;
import X.InterfaceC1702406ep;
import X.InterfaceC1792606tN;
import X.InterfaceC1951207dr;
import Y.AConsumerS91S0100000_3;
import Y.AFunctionS439S0100000_3;
import android.content.Context;
import android.content.SharedPreferences;
import com.bytedance.android.live.broadcastgame.api.model.SupportLiveMode;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.network.LiveClient;
import com.bytedance.android.live.uikit.base.LiveFlavorUtils;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.chatroom.api.RoomRetrofitApi;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ExtendedToolbarButton;
import com.bytedance.android.livesdk.message.model.TempStateAreaReachMessage;
import com.bytedance.android.livesdk.utils.SPHelper;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.ies.sdk.widgets.KVData;
import com.ss.android.ugc.aweme.R;
import com.ss.ugc.live.sdk.message.data.IMessage;
import com.ss.ugc.live.sdk.message.interfaces.IMessageManager;
import com.ss.ugc.live.sdk.message.interfaces.OnMessageListener;
import io.reactivex.Observable;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS129S1100000_3;
import kotlin.jvm.internal.ALambdaS887S0100000_3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* loaded from: classes34.dex */
public final class TempAreaDynamicLoader extends C06RW implements OnMessageListener {

    /* renamed from: t, reason: collision with root package name */
    public static final /* synthetic */ int f6384t = 0;
    public final C078V h;
    public final Context i;
    public final Function1<String, Unit> j;
    public boolean k;
    public C18557078m l;

    /* renamed from: m, reason: collision with root package name */
    public final ArrayList<ExtendedToolbarButton.NetworkIcon> f6385m;
    public final ArrayList<ExtendedToolbarButton.NetworkIcon> n;
    public final ArrayList<ExtendedToolbarButton> o;
    public IMessageManager p;
    public CompositeDisposable q;
    public boolean r;
    public final String s;

    public final C18557078m LJIIIIZZ() {
        if (this.l == null) {
            this.l = new C18557078m();
        }
        C18557078m c18557078m = this.l;
        Intrinsics.checkNotNull(c18557078m);
        return c18557078m;
    }

    public final boolean LJFF() {
        if (LiveFlavorUtils.isDylite || this.d || this.g == null || this.k) {
            return false;
        }
        Boolean value = AnonymousClass0799.LIZ.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return value.booleanValue();
    }

    @Override // X.C06RW, X.InterfaceC1791606tD
    public final void onUnLoad() {
        super.onUnLoad();
        LJIIIIZZ().LIZIZ();
        CompositeDisposable compositeDisposable = this.q;
        if (compositeDisposable != null) {
            compositeDisposable.dispose();
        }
        this.r = false;
        this.b.removeObserver(this);
        IMessageManager iMessageManager = this.p;
        if (iMessageManager != null) {
            iMessageManager.removeMessageListener(this);
        }
    }

    @Override // X.C06RW, X.InterfaceC1791606tD
    public final void LIZLLL() {
        this.n.clear();
        Room room = this.g;
        if (room != null) {
            if (LJFF()) {
                long id = room.getId();
                this.k = true;
                C1713006gX.LIZLLL().getClass();
                Observable<C941030aUE<C266830ARa>> observableFetchTempStateAreaData = ((RoomRetrofitApi) LiveClient.get().getService(RoomRetrofitApi.class)).fetchTempStateAreaData(id);
                C1637570sbg c1637570sbg = RxUtil.LIZ;
                Disposable disposableSubscribe = observableFetchTempStateAreaData.compose(new C945080aal()).map(new AFunctionS439S0100000_3((Function1) new ALambdaS887S0100000_3(this, 631), 22)).subscribe(new AConsumerS91S0100000_3((Function1) new ALambdaS887S0100000_3(this, 632), 390), new AConsumerS91S0100000_3((Function1) new ALambdaS887S0100000_3(this, 633), 390));
                CompositeDisposable compositeDisposable = this.q;
                if (compositeDisposable != null) {
                    compositeDisposable.add(disposableSubscribe);
                }
            }
            LJI();
        }
    }

    @Override // X.C06RW, X.InterfaceC1791606tD
    public final void onLoad() {
        this.q = new CompositeDisposable();
        IMessageManager iMessageManager = (IMessageManager) this.b.get("data_message_manager", (String) null);
        this.p = iMessageManager;
        if (iMessageManager != null) {
            iMessageManager.addMessageListener(MessageType.TEMP_STATE_AREA_MESSAGE.getIntType(), this);
        }
        C1713006gX.LIZLLL().LJFF().LJ(this.o, this.e);
        this.b.observe("show_toolbar_red_dot_by_collect_game", this);
        Iterator<ExtendedToolbarButton> it = this.o.iterator();
        while (it.hasNext()) {
            it.next().f = 1;
        }
    }

    @Override // X.InterfaceC1791606tD
    public final List<InterfaceC1792606tN> LJ() {
        List<ExtendedToolbarButton.NetworkIcon> listSubList;
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(this.o);
        ArrayList<ExtendedToolbarButton.NetworkIcon> arrayList2 = this.f6385m;
        ArrayList arrayList3 = new ArrayList();
        Iterator<ExtendedToolbarButton.NetworkIcon> it = arrayList2.iterator();
        while (it.hasNext()) {
            ExtendedToolbarButton.NetworkIcon next = it.next();
            if (next.r != TempStateAreaReachMessage.ELEM_TYPE.OPEN_GAME.type) {
                arrayList3.add(next);
            }
        }
        ArrayList arrayList4 = new ArrayList();
        Iterator it2 = arrayList3.iterator();
        while (it2.hasNext()) {
            Object next2 = it2.next();
            if (((ExtendedToolbarButton.NetworkIcon) next2).r != TempStateAreaReachMessage.ELEM_TYPE.PREDICTOR.type || C07M8.LIZIZ(this.g)) {
                arrayList4.add(next2);
            }
        }
        arrayList.addAll(arrayList4);
        C1863407Bl.LIZJ(arrayList, this.h);
        Collections.sort(arrayList, C07A3.a);
        if (C1789106so.LIZ() && this.n.size() > 5) {
            listSubList = this.n.subList(0, 5);
            Intrinsics.checkNotNull(listSubList);
        } else {
            listSubList = this.n;
        }
        arrayList.addAll(listSubList);
        ArrayList arrayList5 = new ArrayList();
        if (arrayList.size() > 16) {
            arrayList5.addAll(arrayList.subList(0, 16));
            return arrayList5;
        }
        arrayList5.addAll(arrayList);
        return arrayList5;
    }

    public final void LJI() {
        long id;
        String ownerUserIdString;
        InterfaceC1702406ep<InterfaceC1618680s7D> interfaceC1702406epNl1;
        if (this.e && !this.r) {
            this.r = true;
            String string = SPHelper.getSp().getString("live_collect_game_and_should_show_hot_dot", "");
            InterfaceC1618680s7D value = null;
            RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3);
            if (roomContextLIZLLL != null && (interfaceC1702406epNl1 = roomContextLIZLLL.nl1()) != null) {
                value = interfaceC1702406epNl1.getValue();
            }
            if (value instanceof InterfaceC1618680s7D) {
                int iBW0 = 0;
                if (value != null && value.oe(6)) {
                    InterfaceC1951207dr interfaceC1951207drLJI = C1635900sYz.LJI();
                    if (interfaceC1951207drLJI != null) {
                        iBW0 = interfaceC1951207drLJI.bW0();
                    }
                    C1713006gX.LIZLLL().getClass();
                    RoomRetrofitApi roomRetrofitApi = (RoomRetrofitApi) LiveClient.get().getService(RoomRetrofitApi.class);
                    Room room = this.g;
                    if (room != null) {
                        id = room.getId();
                    } else {
                        id = -1;
                    }
                    Room room2 = this.g;
                    if (room2 == null || (ownerUserIdString = room2.getOwnerUserIdString()) == null) {
                        ownerUserIdString = GeckoXAdapter.INVALID_BUCKET_ID;
                    }
                    Observable<R> map = roomRetrofitApi.fetchProfitCollectList(id, ownerUserIdString, 1L, iBW0).map(new AFunctionS439S0100000_3((Function1) new ALambdaS129S1100000_3(this, string, 11), 22));
                    Intrinsics.checkNotNullExpressionValue(map, "map(...)");
                    Disposable disposableSubscribe = RxUtilKt.LJ(map).subscribe(new AConsumerS91S0100000_3((Function1) new ALambdaS129S1100000_3(this, string, 12), 390), new AConsumerS91S0100000_3((Function1) new ALambdaS887S0100000_3(this, 630), 390));
                    CompositeDisposable compositeDisposable = this.q;
                    if (compositeDisposable != null) {
                        compositeDisposable.add(disposableSubscribe);
                    }
                }
            }
        }
    }

    @Override // X.C06RW, androidx.lifecycle.Observer
    public final /* bridge */ /* synthetic */ void onChanged(Object obj) {
        onChanged((KVData) obj);
    }

    @Override // X.C06RW
    /* renamed from: LIZ */
    public final void onChanged(KVData kVData) {
        String key;
        String str = null;
        if (kVData != null) {
            key = kVData.getKey();
        } else {
            key = null;
        }
        if (StringsKt__StringsJVMKt.equals$default(key, "show_toolbar_red_dot_by_collect_game", false, 2, null)) {
            SharedPreferences.Editor editor = SPHelper.getEditor();
            if (kVData != null) {
                str = (String) kVData.getData();
            }
            editor.putString("live_collect_game_and_should_show_hot_dot", str).apply();
            LJI();
        }
    }

    public final boolean LJII(List<Integer> list) {
        int i;
        int value;
        LiveMode liveMode = (LiveMode) this.b.get("data_live_mode", (String) LiveMode.VIDEO);
        if (liveMode == null) {
            i = -1;
        } else {
            i = C04PL.LIZ[liveMode.ordinal()];
        }
        int currentScene = 3;
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i != 4) {
                        if (i != 5) {
                            value = SupportLiveMode.UNKNOWN.getValue();
                        } else {
                            value = SupportLiveMode.MEDIA.getValue();
                        }
                    } else {
                        value = SupportLiveMode.SCREEN_RECORD.getValue();
                    }
                } else {
                    value = SupportLiveMode.AUDIO.getValue();
                }
            } else {
                value = SupportLiveMode.OBS.getValue();
            }
        } else {
            value = SupportLiveMode.VIDEO.getValue();
        }
        Integer num = (Integer) this.b.get("data_link_state", (String) 0);
        Intrinsics.checkNotNull(num);
        if (C270180Abd.LIZ(num.intValue(), 4)) {
            currentScene = 1;
        } else if (C270180Abd.LIZ(num.intValue(), 2) && ((C307070Bu2) ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).getInteractAudienceService()).LJJIJL()) {
            currentScene = 4;
        } else if (!C270180Abd.LIZ(num.intValue(), 16)) {
            if (C270180Abd.LIZ(num.intValue(), 32)) {
                currentScene = 8;
            } else if (C270180Abd.LIZ(num.intValue(), 64)) {
                currentScene = 7;
            } else if (C270180Abd.LIZ(num.intValue(), 8)) {
                currentScene = ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).getCurrentScene();
            } else {
                currentScene = ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).getCurrentScene();
                if (currentScene == 4) {
                    currentScene = 0;
                }
            }
        }
        return C1951107dq.LIZIZ(currentScene, value, list);
    }

    @Override // com.ss.ugc.live.sdk.message.interfaces.OnMessageListener
    public final void onMessage(IMessage iMessage) {
        if (iMessage instanceof TempStateAreaReachMessage) {
            TempStateAreaReachMessage tempStateAreaReachMessage = (TempStateAreaReachMessage) iMessage;
            if (tempStateAreaReachMessage.getIntType() == MessageType.TEMP_STATE_AREA_MESSAGE.getIntType() && tempStateAreaReachMessage.e != null && LJFF()) {
                long j = tempStateAreaReachMessage.d;
                ExtendedToolbarButton.NetworkIcon networkIcon = null;
                if (j == TempStateAreaReachMessage.Status.ADD.value) {
                    String iconUrl = tempStateAreaReachMessage.e.LIZIZ;
                    Intrinsics.checkNotNullExpressionValue(iconUrl, "iconUrl");
                    String name = tempStateAreaReachMessage.e.LIZ;
                    Intrinsics.checkNotNullExpressionValue(name, "name");
                    String description = tempStateAreaReachMessage.e.LIZJ;
                    Intrinsics.checkNotNullExpressionValue(description, "description");
                    ExtendedToolbarButton.NetworkIcon networkIconLJIIIZ = LJIIIZ(iconUrl, name, description, tempStateAreaReachMessage.a, tempStateAreaReachMessage.b, false, String.valueOf(tempStateAreaReachMessage.c));
                    long j2 = tempStateAreaReachMessage.a;
                    Context context = this.i;
                    boolean z = this.e;
                    long j3 = tempStateAreaReachMessage.c;
                    long j4 = tempStateAreaReachMessage.b;
                    String name2 = tempStateAreaReachMessage.e.LIZ;
                    Intrinsics.checkNotNullExpressionValue(name2, "name");
                    LJIIIIZZ().LIZ(networkIconLJIIIZ, new C1771906q2(j2, context, z, j3, j4, name2));
                    Iterator<ExtendedToolbarButton.NetworkIcon> it = this.f6385m.iterator();
                    while (it.hasNext()) {
                        ExtendedToolbarButton.NetworkIcon next = it.next();
                        if (Intrinsics.areEqual(next.l, networkIconLJIIIZ.l) && next.q == networkIconLJIIIZ.q && next.r == networkIconLJIIIZ.r && Intrinsics.areEqual(next.p, networkIconLJIIIZ.p)) {
                            return;
                        }
                    }
                    Iterator<ExtendedToolbarButton.NetworkIcon> it2 = this.f6385m.iterator();
                    while (true) {
                        if (!it2.hasNext()) {
                            break;
                        }
                        ExtendedToolbarButton.NetworkIcon next2 = it2.next();
                        ExtendedToolbarButton.NetworkIcon networkIcon2 = next2;
                        if (networkIcon2.r == networkIconLJIIIZ.r && networkIcon2.q == networkIconLJIIIZ.q && !Intrinsics.areEqual(networkIcon2.l, networkIconLJIIIZ.l)) {
                            if (next2 != null) {
                                this.f6385m.remove(next2);
                            }
                        }
                    }
                    this.f6385m.add(0, networkIconLJIIIZ);
                } else if (j == TempStateAreaReachMessage.Status.DELETE.value) {
                    Iterator<ExtendedToolbarButton.NetworkIcon> it3 = this.f6385m.iterator();
                    while (true) {
                        if (!it3.hasNext()) {
                            break;
                        }
                        ExtendedToolbarButton.NetworkIcon next3 = it3.next();
                        if (Intrinsics.areEqual(next3.l, String.valueOf(tempStateAreaReachMessage.c))) {
                            if (next3 != null) {
                                this.f6385m.remove(next3);
                            }
                        }
                    }
                    LJIIIIZZ().LIZJ(tempStateAreaReachMessage.c);
                } else if (j == TempStateAreaReachMessage.Status.UPDATE.value) {
                    Iterator<ExtendedToolbarButton.NetworkIcon> it4 = this.f6385m.iterator();
                    while (true) {
                        if (!it4.hasNext()) {
                            break;
                        }
                        ExtendedToolbarButton.NetworkIcon next4 = it4.next();
                        if (Intrinsics.areEqual(next4.l, String.valueOf(tempStateAreaReachMessage.c))) {
                            networkIcon = next4;
                            break;
                        }
                    }
                    ExtendedToolbarButton.NetworkIcon networkIcon3 = networkIcon;
                    if (networkIcon3 != null) {
                        ArrayList arrayList = new ArrayList();
                        String iconUrl2 = tempStateAreaReachMessage.e.LIZIZ;
                        Intrinsics.checkNotNullExpressionValue(iconUrl2, "iconUrl");
                        arrayList.add(iconUrl2);
                        networkIcon3.i = arrayList;
                        String name3 = tempStateAreaReachMessage.e.LIZ;
                        Intrinsics.checkNotNullExpressionValue(name3, "name");
                        networkIcon3.j = name3;
                        String description2 = tempStateAreaReachMessage.e.LIZJ;
                        Intrinsics.checkNotNullExpressionValue(description2, "description");
                        networkIcon3.p = description2;
                    }
                }
                this.j.invoke("temp area message");
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public TempAreaDynamicLoader(C1792506tM env, C078V mToolbarManager, Context context, Function1<? super String, Unit> update) {
        super(env);
        Intrinsics.checkNotNullParameter(env, "env");
        Intrinsics.checkNotNullParameter(mToolbarManager, "mToolbarManager");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(update, "update");
        this.h = mToolbarManager;
        this.i = context;
        this.j = update;
        this.f6385m = new ArrayList<>();
        this.n = new ArrayList<>();
        this.o = new ArrayList<>();
        this.s = "TempAreaDynamicLoader";
    }

    public static ExtendedToolbarButton.NetworkIcon LJIIIZ(String str, String str2, String str3, long j, long j2, boolean z, String str4) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(str);
        ExtendedToolbarButton.NetworkIcon networkIcon = new ExtendedToolbarButton.NetworkIcon(str2, str4, arrayList, z);
        Intrinsics.checkNotNullParameter(str3, "<set-?>");
        networkIcon.p = str3;
        networkIcon.c = j;
        networkIcon.r = j;
        networkIcon.q = j2;
        networkIcon.f6380m = R.drawable.__res_0x7f086f40;
        return networkIcon;
    }
}
