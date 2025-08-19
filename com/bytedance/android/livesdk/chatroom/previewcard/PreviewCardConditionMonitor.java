package com.bytedance.android.livesdk.chatroom.previewcard;

import X.C04KO;
import X.C0B3B;
import X.C275970Aky;
import X.C918490Zts;
import X.C924990a4M;
import X.C925110a4Y;
import X.C925220a4j;
import X.InterfaceC1616790s4A;
import Y.AConsumerS109S0100000_22;
import android.view.View;
import androidx.drawerlayout.widget.DrawerLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.live.core.utils.screen.FoldScreenUtils;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.business.IHostBusiness;
import com.bytedance.android.livesdk.chatroom.model.PreviewCardConditionRecord;
import com.bytedance.android.livesdk.chatroom.previewcard.PreviewCardConditionMonitor;
import com.bytedance.android.livesdk.chatroom.viewmodel.UserRoomActionContext;
import com.bytedance.android.livesdk.padutils.PadConfigUtils;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.scene.Scene;
import com.google.gson.reflect.TypeToken;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Consumer;
import io.reactivex.subjects.PublishSubject;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS380S0000000_22;
import kotlin.jvm.internal.ALambdaS125S0101000_22;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public final class PreviewCardConditionMonitor implements ByteXGenericLifecycleObserver {
    public static PreviewCardConditionRecord e;
    public static C925110a4Y f;
    public static long g = -1;
    public static int h;
    public final FragmentActivity a;
    public Disposable c;
    public final CompositeDisposable b = new CompositeDisposable();
    public final C925220a4j d = new C04KO() { // from class: X.0a4j
        @Override // androidx.drawerlayout.widget.DrawerLayout.SimpleDrawerListener, androidx.drawerlayout.widget.DrawerLayout.DrawerListener
        public final void onDrawerClosed(View p0) {
            Intrinsics.checkNotNullParameter(p0, "p0");
            ALogger.d("PreviewCardConditionMonitorWidget", "drawer close");
        }

        @Override // androidx.drawerlayout.widget.DrawerLayout.SimpleDrawerListener, androidx.drawerlayout.widget.DrawerLayout.DrawerListener
        public final void onDrawerOpened(View p0) {
            Intrinsics.checkNotNullParameter(p0, "p0");
            PreviewCardConditionRecord previewCardConditionRecord = PreviewCardConditionMonitor.e;
            if (previewCardConditionRecord != null) {
                previewCardConditionRecord.LJI = true;
            }
            ALogger.d("PreviewCardConditionMonitorWidget", "drawer open");
        }
    };

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_DESTROY) {
            onDestroy();
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public final void onDestroy() {
        long jLJIIJ;
        Disposable disposable = this.c;
        if (disposable != null) {
            disposable.dispose();
        }
        this.b.clear();
        C925110a4Y c925110a4Y = f;
        if (c925110a4Y != null) {
            jLJIIJ = c925110a4Y.LJIIJ();
        } else {
            jLJIIJ = -1;
        }
        g = jLJIIJ;
        h = 0;
        C925220a4j c925220a4j = this.d;
        if (c925220a4j != null) {
            List<DrawerLayout.DrawerListener> list = C0B3B.LIZ;
            if (list != null) {
                ((ArrayList) list).remove(c925220a4j);
                return;
            }
            return;
        }
        List<DrawerLayout.DrawerListener> list2 = C0B3B.LIZ;
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [X.0a4j] */
    public PreviewCardConditionMonitor(FragmentActivity fragmentActivity, Map<String, String> map) {
        C925110a4Y c925110a4Y;
        String str;
        int iLJII;
        long jLJIIJ;
        InterfaceC1616790s4A<Boolean> interfaceC1616790s4AAl1;
        PublishSubject publishSubjectOnEvent;
        Disposable disposableSubscribe;
        InterfaceC1616790s4A<Object> interfaceC1616790s4ABl1;
        PublishSubject publishSubjectOnEvent2;
        Disposable disposableSubscribe2;
        InterfaceC1616790s4A<Room> interfaceC1616790s4AZk1;
        PublishSubject publishSubjectOnEvent3;
        Disposable disposableSubscribe3;
        PreviewCardConditionRecord previewCardConditionRecord;
        Long l;
        Long l2;
        String str2;
        Object next;
        Object next2;
        this.a = fragmentActivity;
        String str3 = (map == null || (str3 = map.get(Scene.SCENE_SERVICE)) == null) ? "default" : str3;
        List<? extends C925110a4Y> value = new SettingKey<List<? extends C925110a4Y>>() { // from class: X.0a4i
            {
                new TypeToken<List<? extends C925110a4Y>>() { // from class: X.0a4k
                }.getType();
            }
        }.getValue();
        String str4 = null;
        if (value != null && !value.isEmpty()) {
            Iterator<T> it = value.iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    if (Intrinsics.areEqual(((C925110a4Y) next).LJIIIZ(), str3)) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            c925110a4Y = (C925110a4Y) next;
            if (c925110a4Y == null) {
                Iterator<T> it2 = value.iterator();
                while (true) {
                    if (it2.hasNext()) {
                        next2 = it2.next();
                        if (Intrinsics.areEqual(((C925110a4Y) next2).LJIIIZ(), "default")) {
                            break;
                        }
                    } else {
                        next2 = null;
                        break;
                    }
                }
                c925110a4Y = (C925110a4Y) next2;
            }
        } else {
            c925110a4Y = null;
        }
        f = c925110a4Y;
        h = 0;
        e = C924990a4M.LIZIZ(Long.valueOf(C918490Zts.LJI((map == null || (str2 = map.get("room_id")) == null) ? "0L" : str2, 0L)));
        long j = PreviewCardConditionRecord.LJIIIIZZ;
        if (j != 0 && (previewCardConditionRecord = e) != null && (l = previewCardConditionRecord.LIZLLL) != null && j == l.longValue()) {
            PreviewCardConditionRecord previewCardConditionRecord2 = e;
            if (previewCardConditionRecord2 != null) {
                l2 = previewCardConditionRecord2.LIZLLL;
            } else {
                l2 = null;
            }
            C924990a4M.LIZ(l2);
            ((IHostBusiness) ServiceManager.LJIIJ(IHostBusiness.class)).sendBackRoomCardEvent(false, f, false);
            e = null;
        }
        if (map != null) {
            str = map.get("enter_from_merge");
            str4 = map.get("enter_method");
        } else {
            str = null;
        }
        if (Intrinsics.areEqual("homepage_hot", str) && Intrinsics.areEqual("live_cell", str4) && this.a != null && e != null) {
            C925110a4Y c925110a4Y2 = f;
            if (!PadConfigUtils.LIZ() && !FoldScreenUtils.LJFF() && c925110a4Y2 != null && c925110a4Y2.LIZLLL() && c925110a4Y2.LJIIJ() > 0 && c925110a4Y2.LJII() > 0) {
                C925110a4Y c925110a4Y3 = f;
                if (c925110a4Y3 != null) {
                    iLJII = c925110a4Y3.LJII();
                } else {
                    iLJII = -1;
                }
                C925110a4Y c925110a4Y4 = f;
                if (c925110a4Y4 != null) {
                    jLJIIJ = c925110a4Y4.LJIIJ();
                } else {
                    jLJIIJ = -1;
                }
                g = jLJIIJ;
                this.a.getLifecycle().addObserver(this);
                C275970Aky c275970Aky = UserRoomActionContext.f;
                FragmentActivity fragmentActivity2 = this.a;
                c275970Aky.getClass();
                C275970Aky.LIZIZ(fragmentActivity2);
                UserRoomActionContext userRoomActionContextLIZ = C275970Aky.LIZ();
                if (userRoomActionContextLIZ != null && (interfaceC1616790s4AZk1 = userRoomActionContextLIZ.Zk1()) != null && (publishSubjectOnEvent3 = interfaceC1616790s4AZk1.onEvent()) != null && (disposableSubscribe3 = publishSubjectOnEvent3.subscribe(new AConsumerS109S0100000_22((Function1) new ALambdaS125S0101000_22(iLJII, this, 4), 58))) != null) {
                    this.b.add(disposableSubscribe3);
                }
                UserRoomActionContext userRoomActionContextLIZ2 = C275970Aky.LIZ();
                if (userRoomActionContextLIZ2 != null && (interfaceC1616790s4ABl1 = userRoomActionContextLIZ2.bl1()) != null && (publishSubjectOnEvent2 = interfaceC1616790s4ABl1.onEvent()) != null && (disposableSubscribe2 = publishSubjectOnEvent2.subscribe((Consumer) new Consumer() { // from class: X.0a4h
                    @Override // io.reactivex.functions.Consumer
                    public final void accept(Object obj) {
                        PreviewCardConditionRecord previewCardConditionRecord3 = PreviewCardConditionMonitor.e;
                        if (previewCardConditionRecord3 != null) {
                            previewCardConditionRecord3.LJFF = true;
                        }
                        ALogger.d("PreviewCardConditionMonitorWidget", "onSlide");
                    }
                })) != null) {
                    this.b.add(disposableSubscribe2);
                }
                UserRoomActionContext userRoomActionContextLIZ3 = C275970Aky.LIZ();
                if (userRoomActionContextLIZ3 != null && (interfaceC1616790s4AAl1 = userRoomActionContextLIZ3.al1()) != null && (publishSubjectOnEvent = interfaceC1616790s4AAl1.onEvent()) != null && (disposableSubscribe = publishSubjectOnEvent.subscribe(new AConsumerS109S0100000_22((Function1) AFLambdaS380S0000000_22.get$arr$(79), 58))) != null) {
                    this.b.add(disposableSubscribe);
                }
                C0B3B.LIZ(this.d);
            }
        }
    }
}
