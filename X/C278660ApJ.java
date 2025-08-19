package X;

import Y.AConsumerS176S0000000_6;
import Y.AConsumerS71S0101000_6;
import Y.AConsumerS94S0100000_6;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.bytedance.android.live.base.model.feed.FeedItem;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.liveinteract.radio.api.IRadioService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.api.IRoomModuleService;
import com.bytedance.android.livesdk.message.linker.utils.ModelXCastToKt;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.feed.ArgumentsBuilder;
import com.bytedance.common.utility.Lists;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Consumer;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* renamed from: X.0ApJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C278660ApJ extends AbstractC272200Aet implements ByteXGenericLifecycleObserver {
    public List<Room> h;
    public final Bundle j;
    public Disposable k;
    public Map<String, IRoom> l;
    public final boolean o;
    public final List<Long> c = new ArrayList();
    public final Map<Long, Integer> d = new HashMap();
    public final List<Boolean> e = new ArrayList();
    public final List<Long> f = new ArrayList();
    public final List<Long> g = new ArrayList();
    public final List<Bundle> i = new ArrayList();

    /* renamed from: m, reason: collision with root package name */
    public boolean f1362m = true;
    public int n = -1;
    public boolean p = false;
    public CompositeDisposable q = new CompositeDisposable();
    public int r = 2;
    public volatile boolean s = false;

    /* renamed from: t, reason: collision with root package name */
    public InterfaceC278680ApL f1363t = ((IRadioService) ServiceManager.getService(IRadioService.class)).createRadioBundleInserter();
    public List<Room> u = new ArrayList();

    @Override // X.AbstractC272200Aet
    public final void LJIJJLI(int i, FeedItem feedItem) {
    }

    @Override // X.AbstractC272200Aet
    public final String LJJIJL() {
        return "MultiRoomIdListProvider";
    }

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_DESTROY) {
            onDestroy();
        }
    }

    @Override // X.AbstractC272200Aet
    public final List<Room> LJJIII() {
        return this.u;
    }

    @Override // X.AbstractC272200Aet
    public final List<Room> LJJIIJ() {
        List<Room> list = this.h;
        if (list == null) {
            return new ArrayList();
        }
        return list;
    }

    @Override // X.InterfaceC272740Afl
    public final int size() {
        return ((ArrayList) this.c).size();
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public void onDestroy() {
        this.p = true;
        Disposable disposable = this.k;
        if (disposable != null) {
            disposable.dispose();
            this.k = null;
        }
        CompositeDisposable compositeDisposable = this.q;
        if (compositeDisposable != null) {
            compositeDisposable.dispose();
            this.q = null;
        }
        this.f1363t = null;
    }

    @Override // X.AbstractC272200Aet
    public final void LJIJJ(List<Room> list) {
        if (Lists.isEmpty(list)) {
            return;
        }
        if (this.u == null) {
            this.u = new ArrayList();
        }
        ((ArrayList) this.u).clear();
        ((ArrayList) this.u).addAll(list);
    }

    public final long LJJJI(int i) {
        LJJIJ(i);
        if (i >= 0 && i < ((ArrayList) this.c).size()) {
            return ((Long) ((ArrayList) this.c).get(i)).longValue();
        }
        return 0L;
    }

    @Override // X.InterfaceC272740Afl
    public final int LJIIIZ(Bundle bundle) {
        List<Boolean> list = this.e;
        if (list != null && ((ArrayList) list).size() == ((ArrayList) this.c).size()) {
            long j = bundle.getLong("live.intent.extra.ROOM_ID");
            boolean z = bundle.getBoolean("live.intent.extra.IS_PSEUDO_LIVING");
            for (int i = 0; i < ((ArrayList) this.c).size(); i++) {
                if (j == ((Long) ((ArrayList) this.c).get(i)).longValue() && z == ((Boolean) ((ArrayList) this.e).get(i)).booleanValue()) {
                    return i;
                }
            }
            return -1;
        }
        long j2 = bundle.getLong("live.intent.extra.ROOM_ID");
        return ((ArrayList) this.c).indexOf(Long.valueOf(j2));
    }

    @Override // X.AbstractC272200Aet
    public final void LJJIJ(final int i) {
        long jLongValue;
        if (this.p || !C275570AkK.LIZ.getValue().booleanValue() || !this.o || this.h == null || this.s || i + 5 < this.h.size() || this.h.size() >= this.c.size() || ServiceManager.getService(IRoomModuleService.class) == null) {
            return;
        }
        final int size = this.h.size();
        int iMin = Math.min(this.c.size(), size + 20) - size;
        final long[] jArr = new long[iMin];
        for (int i2 = 0; i2 < iMin; i2++) {
            Long l = this.c.get(size + i2);
            if (l == null) {
                jLongValue = 0;
            } else {
                jLongValue = l.longValue();
            }
            jArr[i2] = jLongValue;
        }
        this.s = true;
        Disposable disposableSubscribe = ((IRoomModuleService) ServiceManager.getService(IRoomModuleService.class)).getRoomManager().getMultipleRoomInfo(jArr).observeOn(AndroidSchedulers.mainThread()).subscribe(new Consumer() { // from class: X.0ApK
            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                T t2;
                String string;
                String string2;
                Room room;
                C278660ApJ c278660ApJ = this.a;
                long[] jArr2 = jArr;
                int i3 = size;
                int i4 = i;
                C1430760nE7 c1430760nE7 = (C1430760nE7) obj;
                c278660ApJ.getClass();
                if (c1430760nE7 != null && (t2 = c1430760nE7.data) != 0) {
                    Map map = (Map) t2;
                    ArrayList arrayList = new ArrayList();
                    Bundle bundle = c278660ApJ.j;
                    if (bundle != null) {
                        string2 = bundle.getString("live.intent.extra.REQUEST_ID");
                        string = c278660ApJ.j.getString("live.intent.extra.LOG_PB");
                        if (TextUtils.isEmpty(string2)) {
                            string2 = c278660ApJ.j.getString("request_id");
                        }
                        if (TextUtils.isEmpty(string)) {
                            string = c278660ApJ.j.getString("log_pb");
                        }
                    } else {
                        string = "";
                        string2 = "";
                    }
                    for (long j : jArr2) {
                        Long lValueOf = Long.valueOf(j);
                        if (lValueOf != null && map.containsKey(String.valueOf(lValueOf)) && (room = (Room) ModelXCastToKt.toModel((FlexModel) map.get(String.valueOf(lValueOf)))) != null) {
                            room.setLog_pb(string);
                            room.setRequestId(string2);
                            arrayList.add(room);
                        } else {
                            int i5 = c278660ApJ.r;
                            if (i5 > 0) {
                                c278660ApJ.r = i5 - 1;
                                c278660ApJ.LJJIJ(i4);
                                return;
                            }
                            return;
                        }
                    }
                    if (!Lists.isEmpty(arrayList) && i3 >= 0 && i3 < ((ArrayList) c278660ApJ.c).size()) {
                        for (int i6 = 0; i6 < arrayList.size(); i6++) {
                            Room room2 = (Room) arrayList.get(i6);
                            Bundle bundleLIZJ = ArgumentsBuilder.LIZJ(room2);
                            if (C274750Aj0.LIZ.getValue().booleanValue() && room2.isLiveTypeAudio() && room2.voiceLiveTheme != null) {
                                bundleLIZJ.putAll(((IRadioService) ServiceManager.getService(IRadioService.class)).convertVoiceLT2Bundle(room2.voiceLiveTheme));
                                c278660ApJ.f1363t.LIZIZ(room2.voiceLiveTheme, bundleLIZJ);
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("get room");
                                sb.append(room2.voiceLiveTheme);
                                ALogger.i("radio_bg_optim", StringBuilderCache.release(sb));
                            }
                            ((ArrayList) c278660ApJ.i).add(bundleLIZJ);
                        }
                    }
                    c278660ApJ.s = true;
                    ((ArrayList) c278660ApJ.h).addAll(arrayList);
                    c278660ApJ.s = false;
                }
            }
        }, new AConsumerS71S0101000_6(this, i, 0));
        CompositeDisposable compositeDisposable = this.q;
        if (compositeDisposable != null) {
            compositeDisposable.add(disposableSubscribe);
        }
    }

    @Override // X.AbstractC272200Aet
    public final void LJJIZ(long j) {
        if (CollectionUtils.isEmpty(this.c) || ((ArrayList) this.c).size() == 1) {
            return;
        }
        for (int i = 0; i < ((ArrayList) this.c).size(); i++) {
            if (((Long) ((ArrayList) this.c).get(i)).longValue() == j) {
                ((ArrayList) this.c).remove(i);
                if (((ArrayList) this.i).size() > i) {
                    ((ArrayList) this.i).remove(i);
                }
                List<Room> list = this.h;
                if (list != null && ((ArrayList) list).size() > i) {
                    ((ArrayList) this.h).remove(i);
                }
                List<Long> list2 = this.f;
                if (list2 != null && ((ArrayList) list2).size() > i) {
                    ((ArrayList) this.f).remove(i);
                }
                List<Long> list3 = this.g;
                if (list3 != null && ((ArrayList) list3).size() > i) {
                    ((ArrayList) this.g).remove(i);
                }
                LJJI();
                return;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:50:0x019f  */
    @Override // X.InterfaceC272740Afl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final android.os.Bundle LJIIJJI(int r12) {
        /*
            Method dump skipped, instructions count: 419
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C278660ApJ.LJIIJJI(int):android.os.Bundle");
    }

    public C278660ApJ(Lifecycle lifecycle, List<Long> list, List<Integer> list2, List<Boolean> list3, Bundle bundle, boolean z, List<Long> list4, List<Long> list5) {
        ArrayList arrayList;
        long jLongValue;
        this.o = false;
        this.o = z;
        this.j = bundle;
        int i = 0;
        while (true) {
            arrayList = (ArrayList) list;
            if (i >= arrayList.size()) {
                break;
            }
            ((ArrayList) this.c).add(arrayList.get(i));
            ArrayList arrayList2 = (ArrayList) list2;
            if (i < arrayList2.size()) {
                ((HashMap) this.d).put(arrayList.get(i), arrayList2.get(i));
            }
            ArrayList arrayList3 = (ArrayList) list4;
            if (i < arrayList3.size()) {
                ((ArrayList) this.f).add(arrayList3.get(i));
            }
            ArrayList arrayList4 = (ArrayList) list5;
            if (i < arrayList4.size()) {
                ((ArrayList) this.g).add(arrayList4.get(i));
            }
            i++;
        }
        ArrayList arrayList5 = (ArrayList) list3;
        if (arrayList5.size() == ((ArrayList) this.c).size()) {
            for (int i2 = 0; i2 < arrayList5.size(); i2++) {
                ((ArrayList) this.e).add(arrayList5.get(i2));
            }
        }
        lifecycle.addObserver(this);
        if (C275570AkK.LIZ.getValue().booleanValue() && this.o) {
            this.h = new ArrayList();
            LJJIJ(0);
            return;
        }
        long[] jArr = new long[arrayList.size()];
        for (int i3 = 0; i3 < arrayList.size(); i3++) {
            Long l = (Long) ((ArrayList) this.c).get(i3);
            if (l == null) {
                jLongValue = 0;
            } else {
                jLongValue = l.longValue();
            }
            jArr[i3] = jLongValue;
        }
        if (ServiceManager.getService(IRoomModuleService.class) == null) {
            return;
        }
        this.k = ((IRoomModuleService) ServiceManager.getService(IRoomModuleService.class)).getRoomManager().getMultipleRoomInfo(jArr).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS94S0100000_6(this, 426), new AConsumerS176S0000000_6(16));
    }
}
