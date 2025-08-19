package X;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import java.util.ArrayList;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Ptp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C663660Ptp extends C663830Pu6<AbstractC664820Pvh> {
    public final DataCenter d;
    public final C663830Pu6<C664550PvG> e;
    public final C663830Pu6<C663070Pss> f;
    public final C663830Pu6<C663620Ptl> g;
    public final C663830Pu6<C663570Ptg> h;
    public Context i;

    @Override // X.C663830Pu6, X.InterfaceC663840Pu7
    public final void LIZ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        super.LIZ(context);
        this.i = context;
    }

    @Override // X.C663830Pu6, X.InterfaceC663840Pu7
    public final /* bridge */ /* synthetic */ void LIZIZ(Object obj, int i) {
        LIZIZ(i, (AbstractC664820Pvh) obj);
    }

    @Override // X.C663830Pu6
    /* renamed from: LJIJJLI */
    public final void LIZIZ(final int i, AbstractC664820Pvh itemData) throws Throwable {
        InterfaceC663840Pu7 interfaceC663840Pu7;
        Intrinsics.checkNotNullParameter(itemData, "itemData");
        ViewGroup viewGroup = this.c;
        if (viewGroup != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(viewGroup);
        }
        onDetach();
        ((ArrayList) this.b).clear();
        if (itemData instanceof C664550PvG) {
            interfaceC663840Pu7 = this.e;
        } else if (itemData instanceof C663070Pss) {
            interfaceC663840Pu7 = this.f;
        } else if (itemData instanceof C663620Ptl) {
            interfaceC663840Pu7 = this.g;
        } else if (itemData instanceof C663570Ptg) {
            interfaceC663840Pu7 = this.h;
        } else {
            return;
        }
        if (interfaceC663840Pu7 != null) {
            Context context = this.i;
            Intrinsics.checkNotNull(context);
            interfaceC663840Pu7.LIZ(context);
            LJ(interfaceC663840Pu7);
            View viewLJJJJJL = interfaceC663840Pu7.LJJJJJL();
            ViewGroup viewGroup2 = this.c;
            if (viewGroup2 != null) {
                viewGroup2.addView(viewLJJJJJL);
            }
            Context context2 = this.i;
            Intrinsics.checkNotNull(context2);
            interfaceC663840Pu7.LIZJ(context2);
            AndroidSchedulers.mainThread().scheduleDirect(new Runnable() { // from class: X.0Ptq
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    DataCenter dataCenter = this.a.d;
                    if (dataCenter != null) {
                        dataCenter.lambda$put$1("data_dynamic_island_layout_seat_update", Integer.valueOf(i));
                    }
                }
            });
            super.LIZIZ(i, itemData);
        }
    }

    @Override // X.C663830Pu6, X.InterfaceC663840Pu7
    public final /* bridge */ /* synthetic */ void LJIIIZ(Object obj, int i, Bundle bundle) {
        LJIIIZ((AbstractC664820Pvh) obj, i, bundle);
    }

    @Override // X.C663830Pu6
    /* renamed from: LJIL */
    public final void LJIIIZ(AbstractC664820Pvh itemData, int i, Bundle payload) {
        Object obj;
        Intrinsics.checkNotNullParameter(itemData, "itemData");
        Intrinsics.checkNotNullParameter(payload, "payload");
        if (itemData instanceof C664550PvG) {
            obj = this.e;
        } else if (itemData instanceof C663070Pss) {
            obj = this.f;
        } else if (itemData instanceof C663620Ptl) {
            obj = this.g;
        } else if (itemData instanceof C663570Ptg) {
            obj = this.h;
        } else {
            obj = null;
        }
        if (!Intrinsics.areEqual(CollectionsKt___CollectionsKt.getOrNull(this.b, 0), obj)) {
            LIZIZ(i, itemData);
        } else {
            super.LJIIIZ(itemData, i, payload);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C663660Ptp(ViewGroup parent, DataCenter dataCenter, C663830Pu6<C664550PvG> guestLayer, C663830Pu6<C663070Pss> emptyLayer, C663830Pu6<C663620Ptl> specialItemLayer, C663830Pu6<C663570Ptg> preOnlineLayer) {
        super(parent);
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(guestLayer, "guestLayer");
        Intrinsics.checkNotNullParameter(emptyLayer, "emptyLayer");
        Intrinsics.checkNotNullParameter(specialItemLayer, "specialItemLayer");
        Intrinsics.checkNotNullParameter(preOnlineLayer, "preOnlineLayer");
        this.d = dataCenter;
        this.e = guestLayer;
        this.f = emptyLayer;
        this.g = specialItemLayer;
        this.h = preOnlineLayer;
    }
}
