package com.bytedance.android.live.profit.lottery;

import X.C07VH;
import X.C21070117Qq;
import X.InterfaceC1525905rS;
import X.InterfaceC21069517Qk;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes39.dex */
public final class LotteryPluginStore implements C07VH, InterfaceC1525905rS {
    public final C21070117Qq a;
    public final LotteryRepository b;
    public boolean c;
    public final Map<Object, InterfaceC21069517Qk> d;

    @Override // X.C07VH
    public final void onStart() {
        this.b.q = new AnonymousClass1(this);
    }

    @Override // X.C07VH
    public final void onStop() {
        this.c = true;
        Iterator it = ((LinkedHashMap) this.d).values().iterator();
        while (it.hasNext()) {
            ((InterfaceC21069517Qk) it.next()).onUnload();
        }
        ((LinkedHashMap) this.d).clear();
    }

    /* renamed from: com.bytedance.android.live.profit.lottery.LotteryPluginStore$onStart$1, reason: invalid class name */
    public /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function1<Lottery, Boolean> {
        public AnonymousClass1(Object obj) {
            super(1, obj, LotteryPluginStore.class, "interceptNewLottery", "interceptNewLottery(Lcom/bytedance/android/live/profit/lottery/Lottery;)Z", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Boolean invoke(Lottery p0) {
            boolean z;
            Intrinsics.checkNotNullParameter(p0, "p0");
            Collection collectionValues = ((LinkedHashMap) ((LotteryPluginStore) this.receiver).d).values();
            if ((collectionValues instanceof Collection) && collectionValues.isEmpty()) {
                z = false;
            } else {
                Iterator it = collectionValues.iterator();
                while (it.hasNext()) {
                    if (((InterfaceC21069517Qk) it.next()).LIZJ(p0)) {
                        z = true;
                        break;
                    }
                }
                z = false;
            }
            return Boolean.valueOf(z);
        }
    }

    @Override // X.InterfaceC1525905rS
    public final void LIZ(InterfaceC21069517Qk plugin) {
        Intrinsics.checkNotNullParameter(plugin, "plugin");
        Class<?> uniqueId = plugin.getClass();
        Intrinsics.checkNotNullParameter(uniqueId, "uniqueId");
        if (!this.c && !this.d.containsKey(uniqueId)) {
            this.d.put(uniqueId, plugin);
            plugin.LIZ(this.a);
        }
    }

    public LotteryPluginStore(C21070117Qq context, LotteryRepository lotteryRepository) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(lotteryRepository, "lotteryRepository");
        this.a = context;
        this.b = lotteryRepository;
        this.d = new LinkedHashMap();
    }
}
