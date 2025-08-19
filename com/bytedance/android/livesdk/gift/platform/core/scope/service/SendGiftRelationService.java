package com.bytedance.android.livesdk.gift.platform.core.scope.service;

import X.C07VH;
import X.C0PPT;
import X.C0Q60;
import X.C1649460sur;
import X.C960680azv;
import X.InterfaceC1610706Cg;
import android.text.TextUtils;
import com.bytedance.android.livesdk.gift.platform.core.model.SendGiftSource;
import com.bytedance.android.livesdk.user.LiveEmptyObserver;
import com.bytedance.tools.kcp.ultrasettings.runtime.UltraSettingsManager;
import io.reactivex.Single;
import io.reactivex.schedulers.Schedulers;
import java.util.Iterator;
import kotlin.collections.ArrayDeque;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS863S0100000_32;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import kotlin.reflect.TypesJVMKt;

/* loaded from: classes27.dex */
public final class SendGiftRelationService implements InterfaceC1610706Cg, C07VH {
    public static final C1649460sur c = new C1649460sur();
    public static final ReadOnlyProperty<Object, Integer> d;
    public static final ReadOnlyProperty<Object, Integer> e;
    public final ArrayDeque<C960680azv> a = new ArrayDeque<>();
    public volatile boolean b;

    @Override // X.C07VH
    public final void onStart() {
    }

    @Override // X.C07VH
    public final void onStop() {
    }

    static {
        Class cls = Integer.TYPE;
        C0Q60 c0q60 = new C0Q60("send_gift_relation_cache_count", 10, TypesJVMKt.getJavaType(Reflection.typeOf(cls)), false);
        KProperty<?>[] kPropertyArr = C1649460sur.LIZ;
        d = UltraSettingsManager.LIZ().LIZ(c0q60.LIZ, c0q60.LIZIZ, c0q60.LIZJ, c0q60.LIZLLL, kPropertyArr[0]);
        C0Q60 c0q602 = new C0Q60("send_gift_relation_expire_time", 7, TypesJVMKt.getJavaType(Reflection.typeOf(cls)), false);
        e = UltraSettingsManager.LIZ().LIZ(c0q602.LIZ, c0q602.LIZIZ, c0q602.LIZJ, c0q602.LIZLLL, kPropertyArr[1]);
    }

    public final boolean LIZLLL(String str) {
        if (str != null && str.length() != 0 && LIZ(str) != 0) {
            return true;
        }
        return false;
    }

    public final int LIZ(String userId) {
        String strLIZLLL;
        Intrinsics.checkNotNullParameter(userId, "userId");
        if (!TextUtils.isEmpty(userId) && !this.a.isEmpty()) {
            for (C960680azv c960680azv : CollectionsKt___CollectionsKt.toList(this.a)) {
                if (c960680azv != null) {
                    strLIZLLL = c960680azv.LIZLLL();
                } else {
                    strLIZLLL = null;
                }
                if (!TextUtils.isEmpty(strLIZLLL) && Intrinsics.areEqual(userId, c960680azv.LIZLLL())) {
                    return c960680azv.LIZJ();
                }
            }
        }
        return 0;
    }

    public final void LJIIIZ(String toUserId, SendGiftSource sendSource) throws Throwable {
        int i;
        Intrinsics.checkNotNullParameter(toUserId, "toUserId");
        Intrinsics.checkNotNullParameter(sendSource, "sendSource");
        if (sendSource == SendGiftSource.GiftDialog) {
            i = 2;
        } else {
            i = 1;
        }
        if (TextUtils.isEmpty(toUserId)) {
            return;
        }
        Iterator<C960680azv> it = this.a.iterator();
        int i2 = 0;
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            C960680azv next = it.next();
            if (!TextUtils.isEmpty(next.LIZLLL()) && Intrinsics.areEqual(next.LIZLLL(), toUserId)) {
                if (i2 != -1) {
                    C960680azv c960680azvRemove = this.a.remove(i2);
                    c960680azvRemove.LJ(System.currentTimeMillis());
                    if (c960680azvRemove.LIZJ() != 2 && i == 2) {
                        c960680azvRemove.LJFF(i);
                    }
                    this.a.addLast(c960680azvRemove);
                }
            } else {
                i2++;
            }
        }
        C960680azv c960680azv = new C960680azv(toUserId, System.currentTimeMillis(), i);
        while (true) {
            int size = this.a.size();
            C1649460sur c1649460sur = c;
            c1649460sur.getClass();
            if (size < d.getValue(c1649460sur, C1649460sur.LIZ[0]).intValue()) {
                break;
            } else {
                this.a.removeFirst();
            }
        }
        this.a.addLast(c960680azv);
        Single.create(new C0PPT(new ALambdaS863S0100000_32(this, 180))).subscribeOn(Schedulers.io()).subscribe(new LiveEmptyObserver());
    }
}
