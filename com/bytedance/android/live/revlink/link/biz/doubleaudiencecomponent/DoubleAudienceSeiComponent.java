package com.bytedance.android.live.revlink.link.biz.doubleaudiencecomponent;

import X.C0Q6B;
import X.C20879016gL;
import X.C20881316gi;
import X.C20882816gx;
import X.C20882916gy;
import X.C20886616hZ;
import X.C20887116he;
import X.C20888016hn;
import X.C20899316jc;
import X.C20900316jm;
import X.C20953516sM;
import X.C20971516vG;
import X.C20977616wF;
import X.C21223317um;
import X.InterfaceC20883516h4;
import X.InterfaceC20900516jo;
import X.InterfaceC20901616jz;
import X.InterfaceC20901816k1;
import X.InterfaceC20945216r1;
import android.graphics.RectF;
import com.bytedance.android.live.core.monitor.LiveTracingMonitorKt;
import com.bytedance.android.live.revenue.common.player.vendor.link.RevSeiFrame;
import com.bytedance.android.live.revlink.impl.multianchor.model.WindowType;
import com.bytedance.memoryx.StringBuilderCache;
import io.reactivex.disposables.CompositeDisposable;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes39.dex */
public final class DoubleAudienceSeiComponent implements InterfaceC20883516h4 {
    public final InterfaceC20900516jo a;
    public final C20882916gy b;
    public final C20882816gx c;
    public final String d;
    public final CompositeDisposable e;
    public C20879016gL f;
    public C20886616hZ g;
    public C20887116he h;
    public boolean i;
    public final long j;
    public boolean k;

    @Override // X.InterfaceC20523115Cg
    public final String LLIZ() {
        return "RevenueLinkAudienceComponent";
    }

    @Override // X.InterfaceC20523115Cg
    public final String getComponentName() {
        return this.d;
    }

    @Override // X.InterfaceC20889516i2, X.InterfaceC20885716hQ
    public final InterfaceC20901616jz getContext() {
        return this.a;
    }

    @Override // X.InterfaceC20873516fS
    public final InterfaceC20901816k1 getLinkInstanceService() {
        return this.a;
    }

    @Override // X.InterfaceC20889516i2, X.InterfaceC20885716hQ
    public final InterfaceC20900516jo getContext() {
        return this.a;
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x00e8 A[PHI: r0
      0x00e8: PHI (r0v34 int) = (r0v33 int), (r0v35 int) binds: [B:9:0x0085, B:11:0x0088] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // X.InterfaceC20523115Cg
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZIZ() {
        /*
            r7 = this;
            r4 = 1
            r7.k = r4
            X.16jo r0 = r7.a
            com.bytedance.ies.sdk.widgets.NextLiveData r1 = r0.KJ0()
            com.bytedance.android.live.revlink.link.biz.doubleaudiencecomponent.DoubleAudienceSeiComponent$attach$1 r0 = new com.bytedance.android.live.revlink.link.biz.doubleaudiencecomponent.DoubleAudienceSeiComponent$attach$1
            r0.<init>(r7)
            io.reactivex.disposables.Disposable r1 = X.C17AR.LJIIIIZZ(r1, r0)
            io.reactivex.disposables.CompositeDisposable r0 = r7.e
            com.bytedance.revenue.platform.api.core.rx.DisposableKt.bind(r1, r0)
            X.16jo r0 = r7.a
            com.bytedance.ies.sdk.widgets.NextLiveData r1 = r0.W1()
            com.bytedance.android.live.revlink.link.biz.doubleaudiencecomponent.DoubleAudienceSeiComponent$attach$2 r0 = new com.bytedance.android.live.revlink.link.biz.doubleaudiencecomponent.DoubleAudienceSeiComponent$attach$2
            r0.<init>(r7)
            io.reactivex.disposables.Disposable r1 = X.C17AR.LJIIIIZZ(r1, r0)
            io.reactivex.disposables.CompositeDisposable r0 = r7.e
            com.bytedance.revenue.platform.api.core.rx.DisposableKt.bind(r1, r0)
            X.16jo r0 = r7.a
            io.reactivex.subjects.PublishSubject r3 = r0.b30()
            Y.AObjectS332S0100000_43 r2 = new Y.AObjectS332S0100000_43
            r0 = 336(0x150, float:4.71E-43)
            r2.<init>(r7, r0)
            Y.AConsumerS130S0100000_43 r1 = new Y.AConsumerS130S0100000_43
            r0 = 633(0x279, float:8.87E-43)
            r1.<init>(r2, r0)
            io.reactivex.disposables.Disposable r1 = r3.subscribe(r1)
            io.reactivex.disposables.CompositeDisposable r0 = r7.e
            com.bytedance.revenue.platform.api.core.rx.DisposableKt.bind(r1, r0)
            X.16jo r0 = r7.a
            com.bytedance.ies.sdk.widgets.NextLiveData r1 = r0.Ta0()
            com.bytedance.android.live.revlink.link.biz.doubleaudiencecomponent.DoubleAudienceSeiComponent$attach$4 r0 = new com.bytedance.android.live.revlink.link.biz.doubleaudiencecomponent.DoubleAudienceSeiComponent$attach$4
            r0.<init>(r7)
            X.C17AR.LIZLLL(r1, r0)
            X.16gL r1 = new X.16gL
            X.16jo r0 = r7.a
            r1.<init>(r0, r4)
            r7.f = r1
            X.16he r1 = new X.16he
            X.16jo r0 = r7.a
            r1.<init>(r0)
            r7.h = r1
            X.16hZ r3 = new X.16hZ
            X.16jo r0 = r7.a
            r2 = 0
            r3.<init>(r0, r2)
            X.16iR r0 = X.C20900316jm.LJIIZILJ(r7)
            if (r0 == 0) goto L8a
            com.bytedance.android.live.revlink.impl.pk.service.IPkAudienceLoadService$LoadType r0 = r0.LIZJ
            if (r0 == 0) goto L8a
            int[] r1 = X.C20882516gu.LIZ
            int r0 = r0.ordinal()
            r1 = r1[r0]
            if (r1 == r4) goto Lea
            r0 = 2
            if (r1 == r0) goto Le8
            r0 = 3
            if (r1 == r0) goto Le8
        L8a:
            r3.LIZLLL(r2)
            r7.g = r3
            X.16jo r0 = r7.a
            X.16jA r0 = r0.y()
            com.bytedance.ies.sdk.widgets.NextLiveData r1 = r0.zN0()
            com.bytedance.android.live.revlink.link.biz.doubleaudiencecomponent.DoubleAudienceSeiComponent$attach$6 r0 = new com.bytedance.android.live.revlink.link.biz.doubleaudiencecomponent.DoubleAudienceSeiComponent$attach$6
            r0.<init>(r7)
            io.reactivex.disposables.Disposable r1 = X.C17AR.LJIIIIZZ(r1, r0)
            io.reactivex.disposables.CompositeDisposable r0 = r7.e
            com.bytedance.revenue.platform.api.core.rx.DisposableKt.bind(r1, r0)
            X.16jo r0 = r7.a
            X.16jA r0 = r0.y()
            com.bytedance.ies.sdk.widgets.NextLiveData r1 = r0.IF0()
            com.bytedance.android.live.revlink.link.biz.doubleaudiencecomponent.DoubleAudienceSeiComponent$attach$7 r0 = new com.bytedance.android.live.revlink.link.biz.doubleaudiencecomponent.DoubleAudienceSeiComponent$attach$7
            r0.<init>(r7)
            io.reactivex.disposables.Disposable r1 = X.C17AR.LJIIIIZZ(r1, r0)
            io.reactivex.disposables.CompositeDisposable r0 = r7.e
            com.bytedance.revenue.platform.api.core.rx.DisposableKt.bind(r1, r0)
            r1 = 0
            r3 = 0
            Y.AObjectS521S0100000_43 r5 = new Y.AObjectS521S0100000_43
            r0 = 163(0xa3, float:2.28E-43)
            r5.<init>(r7, r0)
            r6 = 3
            X.C21120817eF.LIZ(r1, r3, r4, r5, r6)
            X.16jo r0 = r7.a
            com.bytedance.ies.sdk.widgets.NextLiveData r0 = r0.KJ0()
            java.lang.Object r0 = r0.getValue()
            com.bytedance.android.live.revenue.common.player.vendor.link.RevSeiFrame r0 = (com.bytedance.android.live.revenue.common.player.vendor.link.RevSeiFrame) r0
            if (r0 == 0) goto Le7
            X.17Fv r0 = r0.LIZ()
            if (r0 == 0) goto Le7
            X.16hG r0 = X.C20900316jm.LJJLI(r7)
            r0.LJIJ = r4
        Le7:
            return
        Le8:
            r2 = r0
            goto L8a
        Lea:
            r2 = 1
            goto L8a
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.revlink.link.biz.doubleaudiencecomponent.DoubleAudienceSeiComponent.LIZIZ():void");
    }

    @Override // X.InterfaceC20523115Cg
    public final void detach() {
        String str;
        C20899316jc c20899316jcA0;
        InterfaceC20945216r1 interfaceC20945216r1LLFII;
        this.k = false;
        this.e.clear();
        C20886616hZ c20886616hZ = this.g;
        if (c20886616hZ != null) {
            c20886616hZ.LIZ();
        }
        if (!this.i) {
            C20888016hn c20888016hnB = this.a.B();
            RevSeiFrame value = this.a.KJ0().getValue();
            if (value != null) {
                str = value.LIZ;
            } else {
                str = null;
            }
            long jCurrentTimeMillis = System.currentTimeMillis() - this.j;
            c20888016hnB.getClass();
            JSONObject jSONObject = new JSONObject();
            C20881316gi.LIZJ(jSONObject, "link_watch_duration", jCurrentTimeMillis);
            if (((Boolean) C0Q6B.LIZIZ.getValue(null, C0Q6B.LIZ[0])).booleanValue()) {
                c20888016hnB.LJ(jSONObject);
                C20881316gi.LIZLLL(jSONObject, "current_sei", str);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("widget_loaded_but_not_shown");
                sb.append(": scene=");
                sb.append(1);
                sb.append(" code=");
                sb.append(0);
                sb.append(" msg=");
                sb.append("");
                sb.append(" extra=");
                sb.append(jSONObject);
                C21223317um.LJ("ttlive_revlink_audience", StringBuilderCache.release(sb), null);
                HashMap map = new HashMap();
                map.put("android_event_key", "widget_loaded_but_not_shown");
                InterfaceC20901816k1 interfaceC20901816k1 = c20888016hnB.d;
                if (interfaceC20901816k1 != null && (interfaceC20945216r1LLFII = interfaceC20901816k1.LLFII()) != null) {
                    interfaceC20945216r1LLFII.LJ("ttlive_pk_business_api_call", LiveTracingMonitorKt.EventModule.PK, 0, "", map, jSONObject);
                }
            }
            InterfaceC20901816k1 interfaceC20901816k12 = c20888016hnB.d;
            if (interfaceC20901816k12 != null && (c20899316jcA0 = interfaceC20901816k12.a0()) != null) {
                C20899316jc.LJFF(c20899316jcA0, "widget_loaded_but_not_shown", 0, null, jCurrentTimeMillis, 54);
            }
        }
    }

    public final void LIZ(C20977616wF c20977616wF) {
        Object obj;
        Object next;
        int i;
        int i2;
        boolean zBooleanValue;
        boolean zBooleanValue2;
        int i3;
        RectF rectF = c20977616wF.LIZIZ;
        List<C20971516vG> list = c20977616wF.LIZ;
        if (list != null) {
            Iterator<T> it = list.iterator();
            while (true) {
                obj = null;
                if (it.hasNext()) {
                    next = it.next();
                    if (Intrinsics.areEqual(((C20971516vG) next).LIZIZ, this.a.LLZLL())) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            C20971516vG c20971516vG = (C20971516vG) next;
            if (c20971516vG != null) {
                int i4 = c20971516vG.LJFF;
                Iterator<T> it2 = c20977616wF.LIZ.iterator();
                while (true) {
                    i = 0;
                    if (!it2.hasNext()) {
                        break;
                    }
                    Object next2 = it2.next();
                    if (((C20971516vG) next2).LJIIIIZZ == WindowType.Guest.ordinal()) {
                        obj = next2;
                        break;
                    }
                }
                C20971516vG c20971516vG2 = (C20971516vG) obj;
                if (c20971516vG2 != null) {
                    i2 = c20971516vG2.LJFF;
                } else {
                    i2 = 0;
                }
                Boolean value = this.a.y().zN0().getValue();
                if (value != null) {
                    zBooleanValue = value.booleanValue();
                } else {
                    zBooleanValue = false;
                }
                Boolean value2 = this.a.y().IF0().getValue();
                if (value2 != null) {
                    zBooleanValue2 = value2.booleanValue();
                } else {
                    zBooleanValue2 = false;
                }
                C20953516sM c20953516sMLJLI = C20900316jm.LJLI(this);
                int iWidth = (int) (rectF.width() / 2);
                if (zBooleanValue) {
                    i3 = i2;
                } else {
                    i3 = 0;
                }
                int i5 = i4 - i3;
                if (zBooleanValue2) {
                    i = i2;
                }
                c20953516sMLJLI.LIZIZ(iWidth, i5, i4 - i, (int) rectF.left, (int) rectF.top);
            }
        }
    }

    public DoubleAudienceSeiComponent(InterfaceC20900516jo context, C20882916gy bizDataContext, C20882816gx lifeControlOperationComponent) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(bizDataContext, "bizDataContext");
        Intrinsics.checkNotNullParameter(lifeControlOperationComponent, "lifeControlOperationComponent");
        this.a = context;
        this.b = bizDataContext;
        this.c = lifeControlOperationComponent;
        this.d = "DoubleAudienceSeiComponent";
        this.e = new CompositeDisposable();
        this.j = System.currentTimeMillis();
    }
}
