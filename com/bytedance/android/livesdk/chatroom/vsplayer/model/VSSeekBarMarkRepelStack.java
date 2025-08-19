package com.bytedance.android.livesdk.chatroom.vsplayer.model;

import X.C1827406yz;
import Y.AConsumerS91S0100000_3;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.subjects.PublishSubject;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS476S0200000_3;
import kotlin.jvm.internal.ALambdaS52S1000000_1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* loaded from: classes34.dex */
public final class VSSeekBarMarkRepelStack {
    public String LIZ = "notify_change_type_init";
    public List<Pair<String, List<C1827406yz>>> LIZIZ = new ArrayList();
    public final PublishSubject<VSSeekBarMarkRepelStack> LIZJ;

    public VSSeekBarMarkRepelStack() {
        PublishSubject<VSSeekBarMarkRepelStack> publishSubjectCreate = PublishSubject.create();
        publishSubjectCreate.observeOn(AndroidSchedulers.mainThread());
        this.LIZJ = publishSubjectCreate;
    }

    public final Pair<String, List<C1827406yz>> LIZJ() {
        try {
            return this.LIZIZ.get(0);
        } catch (IndexOutOfBoundsException e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.ch.vsp.mo.vss3", "pee", "java/lang/IndexOutOfBoundsException", ProfileManager.VERSION);
            return null;
        }
    }

    public final void LIZ(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        CollectionsKt__MutableCollectionsKt.removeAll((List) this.LIZIZ, (Function1) new ALambdaS52S1000000_1(key, 0));
        this.LIZ = "notify_change_type_push_delete";
        this.LIZJ.onNext(this);
    }

    public final Disposable LIZIZ(Function2<? super VSSeekBarMarkRepelStack, ? super String, Unit> action) {
        Intrinsics.checkNotNullParameter(action, "action");
        action.invoke(this, "notify_change_type_init");
        Disposable disposableSubscribe = this.LIZJ.subscribe(new AConsumerS91S0100000_3((Function1) new ALambdaS476S0200000_3((Function2) action, (Function2<? super VSSeekBarMarkRepelStack, ? super String, Unit>) this, (VSSeekBarMarkRepelStack) 93), 449));
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
        return disposableSubscribe;
    }

    public final void LIZLLL(Pair<String, ? extends List<C1827406yz>> item) {
        Intrinsics.checkNotNullParameter(item, "item");
        Iterator<Pair<String, List<C1827406yz>>> it = this.LIZIZ.iterator();
        int i = 0;
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            if (Intrinsics.areEqual(it.next().getFirst(), item.getFirst())) {
                if (i != -1) {
                    List<Pair<String, List<C1827406yz>>> mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) CollectionsKt___CollectionsKt.drop(this.LIZIZ, RangesKt___RangesKt.coerceAtLeast(i, 0)));
                    this.LIZIZ = mutableList;
                    mutableList.set(0, item);
                }
            } else {
                i++;
            }
        }
        this.LIZIZ.add(0, item);
        this.LIZ = "notify_change_type_push_delete";
        this.LIZJ.onNext(this);
    }
}
