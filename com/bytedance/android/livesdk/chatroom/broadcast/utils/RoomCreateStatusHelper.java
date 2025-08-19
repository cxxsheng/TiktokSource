package com.bytedance.android.livesdk.chatroom.broadcast.utils;

import Y.AConsumerS91S0100000_3;
import androidx.lifecycle.ViewModel;
import io.reactivex.Observable;
import io.reactivex.Scheduler;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.schedulers.Schedulers;
import java.util.concurrent.TimeUnit;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS355S0000000_3;
import kotlin.jvm.internal.ALambdaS887S0100000_3;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public final class RoomCreateStatusHelper extends ViewModel {
    public volatile boolean b;
    public volatile RoomStatus a = RoomStatus.INIT;
    public final CompositeDisposable c = new CompositeDisposable();

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class RoomStatus {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ RoomStatus[] $VALUES;
        public static final RoomStatus CREATE_INTERACTION_FRAGMENT;
        public static final RoomStatus CREATE_SHELL_FRAGMENT;
        public static final RoomStatus DESTROY_INTERACTION_FRAGMENT;
        public static final RoomStatus DESTROY_SHELL_FRAGMENT;
        public static final RoomStatus INIT;

        public static EnumEntries<RoomStatus> getEntries() {
            return $ENTRIES;
        }

        public static RoomStatus[] values() {
            return (RoomStatus[]) $VALUES.clone();
        }

        static {
            RoomStatus roomStatus = new RoomStatus("INIT", 0);
            INIT = roomStatus;
            RoomStatus roomStatus2 = new RoomStatus("CREATE_SHELL_FRAGMENT", 1);
            CREATE_SHELL_FRAGMENT = roomStatus2;
            RoomStatus roomStatus3 = new RoomStatus("CREATE_INTERACTION_FRAGMENT", 2);
            CREATE_INTERACTION_FRAGMENT = roomStatus3;
            RoomStatus roomStatus4 = new RoomStatus("DESTROY_INTERACTION_FRAGMENT", 3);
            DESTROY_INTERACTION_FRAGMENT = roomStatus4;
            RoomStatus roomStatus5 = new RoomStatus("DESTROY_SHELL_FRAGMENT", 4);
            DESTROY_SHELL_FRAGMENT = roomStatus5;
            RoomStatus[] roomStatusArr = {roomStatus, roomStatus2, roomStatus3, roomStatus4, roomStatus5};
            $VALUES = roomStatusArr;
            $ENTRIES = EnumEntriesKt.enumEntries(roomStatusArr);
        }

        public static RoomStatus valueOf(String str) {
            return (RoomStatus) Enum.valueOf(RoomStatus.class, str);
        }

        public RoomStatus(String str, int i) {
        }
    }

    @Override // androidx.lifecycle.ViewModel
    public final void onCleared() {
        super.onCleared();
        this.c.clear();
    }

    public final boolean Yk1() {
        if (this.a.ordinal() <= RoomStatus.CREATE_SHELL_FRAGMENT.ordinal()) {
            return true;
        }
        return false;
    }

    public final void Zk1() {
        this.b = false;
        this.a = RoomStatus.CREATE_SHELL_FRAGMENT;
        this.c.clear();
        Observable<Long> observableTimer = Observable.timer(10L, TimeUnit.SECONDS);
        Scheduler schedulerIo = Schedulers.io();
        Intrinsics.checkNotNullExpressionValue(schedulerIo, "io()");
        this.c.add(observableTimer.subscribeOn(schedulerIo).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS91S0100000_3((Function1) new ALambdaS887S0100000_3(this, 199), 108), new AConsumerS91S0100000_3((Function1) AFLambdaS355S0000000_3.get$arr$(151), 108)));
    }
}
