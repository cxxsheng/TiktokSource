package X;

import Y.AObjectS46S0000000_43;
import android.graphics.RectF;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.android.live.revlink.link.biz.audiencecomponent.MultiAudienceLifeControlComponent;
import com.bytedance.android.live.revlink.link.biz.audiencecomponent.MultiAudienceOtherComponent;
import com.bytedance.android.live.revlink.link.biz.audiencecomponent.MultiAudienceSeiComponent;
import com.bytedance.android.live.revlink.link.biz.audiencecomponent.MultiAudienceWindowBizComponent;
import com.bytedance.android.live.revlink.link.biz.audiencecomponent.MultiRoomStateDispatchAudienceComponent;
import com.bytedance.android.live.revlink.link.biz.audiencecomponent.RoomStateDispatchAudienceComponent;
import com.bytedance.android.live.revlink.link.biz.audiencecomponent.SwitchSceneAudienceCompactComponent;
import com.bytedance.android.live.revlink.link.biz.component.BackgroundComponent;
import com.bytedance.android.live.revlink.link.biz.component.MultiLastResultComponent;
import com.bytedance.android.live.revlink.link.biz.component.MultiNativeComponent;
import com.bytedance.android.live.revlink.link.biz.doubleaudiencecomponent.DoubleAudienceJoinComponent;
import com.bytedance.android.live.revlink.link.biz.service.MultiPKComponent;
import com.bytedance.android.live.revlink.link.domain.service.RevLinkDomainAudienceService;
import com.bytedance.android.livesdk.link.model.bridge.IChorusMessageBridge;
import com.bytedance.ies.sdk.widgets.NextLiveData;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.revenue.platform.api.core.rx.DisposableKt;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16i6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C20889916i6 implements C07VH, InterfaceC20935316pQ, InterfaceC20932116ou {
    public final C20974816vn a;
    public final InterfaceC1487320ohL b;
    public final InterfaceC1641590siA c;
    public final InterfaceC1628390sMs d;
    public final C20893116ic e;
    public final C20898016jP f;
    public final MultiAudienceWindowBizComponent g;
    public final MultiAudienceLifeControlComponent h;
    public RectF i;
    public final CompositeDisposable j;
    public final List<InterfaceC20523115Cg> k;

    @Override // X.InterfaceC20932116ou
    public final void Ac(String uid, String openId) {
        Intrinsics.checkNotNullParameter(uid, "uid");
        Intrinsics.checkNotNullParameter(openId, "openId");
    }

    @Override // X.InterfaceC20932116ou
    public final void HS0() {
    }

    @Override // X.InterfaceC20932116ou
    public final void LJJLIIIJILLIZJL() {
    }

    @Override // X.InterfaceC20932116ou
    public final void LLL(String req) {
        Intrinsics.checkNotNullParameter(req, "req");
    }

    @Override // X.InterfaceC20932116ou
    public final void Wy(boolean z) {
    }

    @Override // X.InterfaceC20932116ou
    public final void mG() {
    }

    @Override // X.InterfaceC20932116ou
    public final void receiveChorusMessage(IChorusMessageBridge message) {
        Intrinsics.checkNotNullParameter(message, "message");
    }

    @Override // X.InterfaceC20935316pQ
    public final NextLiveData<Long> TW() {
        return this.f.b.LJI;
    }

    @Override // X.InterfaceC20932116ou
    public final LiveData<Boolean> Te0() {
        return new MutableLiveData();
    }

    @Override // X.C07VH
    public final void onStop() {
        Iterator it = CollectionsKt___CollectionsKt.reversed(this.k).iterator();
        while (it.hasNext()) {
            ((InterfaceC20523115Cg) it.next()).detach();
        }
        this.j.clear();
    }

    @Override // X.C07VH
    public final void onStart() {
        C20893116ic c20893116ic = this.e;
        c20893116ic.getClass();
        C20893216id c20893216id = c20893116ic.d;
        ((InterfaceC1702506eq) c20893216id.e.LIZ(c20893216id, C20893216id.z[1])).LIZLLL(this);
        if (C20864816e3.LIZ()) {
            Pair pairLIZ = C183P.LIZ(new AObjectS46S0000000_43(337));
            C297800Bf5 c297800Bf5 = (C297800Bf5) pairLIZ.getFirst();
            Disposable disposable = (Disposable) pairLIZ.getSecond();
            c297800Bf5.Zk1().LIZLLL(this);
            this.a.LLLLIIIILLL("IPkService", c297800Bf5);
            DisposableKt.bind(disposable, this.j);
        }
        Iterator<T> it = this.k.iterator();
        while (it.hasNext()) {
            ((InterfaceC20523115Cg) it.next()).LIZIZ();
        }
    }

    @Override // X.InterfaceC20932116ou
    public void onLynxMicInteractionEvent(int i) {
        this.g.onLynxMicInteractionEvent(i);
    }

    @Override // X.InterfaceC20932116ou
    public final void finishInteract(String str) {
        MultiAudienceLifeControlComponent multiAudienceLifeControlComponent = this.h;
        multiAudienceLifeControlComponent.getClass();
        String strLIZ = C20523015Cf.LIZ(multiAudienceLifeControlComponent);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("unload pkWidget source=");
        sb.append(str);
        C21223317um.LIZJ(4, strLIZ, StringBuilderCache.release(sb), null);
        multiAudienceLifeControlComponent.d.LIZIZ.LIZ();
        InterfaceC20887716hk interfaceC20887716hkLJJIFFI = C20900316jm.LJJIFFI(multiAudienceLifeControlComponent);
        if (interfaceC20887716hkLJJIFFI != null) {
            interfaceC20887716hkLJJIFFI.o4(4, false, false);
        }
    }

    @Override // X.InterfaceC20935316pQ
    public final void eA0(C20935616pT data) {
        Object next;
        Intrinsics.checkNotNullParameter(data, "data");
        MultiAudienceWindowBizComponent multiAudienceWindowBizComponent = this.g;
        multiAudienceWindowBizComponent.getClass();
        if (data instanceof C20934816pL) {
            Iterator<T> it = multiAudienceWindowBizComponent.e.iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    if (Intrinsics.areEqual(((C20889716i4) next).b, ((C20934816pL) data).LIZ())) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            C20889716i4 c20889716i4 = (C20889716i4) next;
            if (c20889716i4 != null) {
                c20889716i4.LIZ();
                return;
            }
            return;
        }
        if (!(data instanceof C20935416pR)) {
            return;
        }
        multiAudienceWindowBizComponent.a.getCommonService().LJI().LIZIZ();
    }

    @Override // X.InterfaceC20932116ou
    public final C1479660oUz rB(boolean z) {
        RectF rectF;
        List<C20971516vG> list;
        C20977616wF value = this.a.W1().getValue();
        if (value != null && (list = value.LIZ) != null && list.size() >= 2 && value.LIZIZ.height() > 0.0f) {
            this.i = value.LIZIZ;
        }
        if (z) {
            rectF = this.i;
        } else {
            C20977616wF value2 = this.a.W1().getValue();
            if (value2 != null) {
                rectF = new C20977716wG(value2.LIZLLL, value2.LIZIZ, "", value2.LJ.LIZIZ).LIZIZ;
            }
            return null;
        }
        if (rectF != null) {
            return new C1479660oUz((int) rectF.top, ((int) rectF.width()) / 2, (int) rectF.height());
        }
        return null;
    }

    /* JADX WARN: Type inference failed for: r2v2, types: [X.16gz] */
    public C20889916i6(C20974816vn context, InterfaceC1487320ohL roomService, InterfaceC1641590siA messageService, InterfaceC1628390sMs messageManagerService, C20883916h8 pkProfitReportService, C20885516hO multiPkScopeService, RevLinkDomainAudienceService domainService) {
        List<InterfaceC20523115Cg> listListOf;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(roomService, "roomService");
        Intrinsics.checkNotNullParameter(messageService, "messageService");
        Intrinsics.checkNotNullParameter(messageManagerService, "messageManagerService");
        Intrinsics.checkNotNullParameter(pkProfitReportService, "pkProfitReportService");
        Intrinsics.checkNotNullParameter(multiPkScopeService, "multiPkScopeService");
        Intrinsics.checkNotNullParameter(domainService, "domainService");
        this.a = context;
        this.b = roomService;
        this.c = messageService;
        this.d = messageManagerService;
        ?? r2 = new C20882916gy(context) { // from class: X.16gz
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(context);
                Intrinsics.checkNotNullParameter(context, "context");
            }
        };
        this.j = new CompositeDisposable();
        if (C20864816e3.LIZ()) {
            C20894116im c20894116im = new C20894116im(context, roomService, messageService, messageManagerService, null);
            C20890216i9 c20890216i9 = new C20890216i9(context, roomService, messageService, messageManagerService);
            BackgroundComponent backgroundComponent = new BackgroundComponent(context);
            C20893116ic c20893116ic = new C20893116ic(context, roomService);
            this.e = c20893116ic;
            MultiAudienceLifeControlComponent multiAudienceLifeControlComponent = new MultiAudienceLifeControlComponent(context, messageService, c20893116ic.d, r2);
            this.h = multiAudienceLifeControlComponent;
            C20898016jP c20898016jP = new C20898016jP(context);
            this.f = c20898016jP;
            MultiAudienceWindowBizComponent multiAudienceWindowBizComponent = new MultiAudienceWindowBizComponent(context, c20894116im);
            this.g = multiAudienceWindowBizComponent;
            listListOf = CollectionsKt__CollectionsKt.listOf((Object[]) new InterfaceC20523115Cg[]{c20894116im, c20890216i9, backgroundComponent, new SwitchSceneAudienceCompactComponent(context, roomService, backgroundComponent, c20894116im.h.i, r2, c20894116im, c20890216i9), new RoomStateDispatchAudienceComponent(context), c20893116ic, multiAudienceLifeControlComponent, new MultiAudienceOtherComponent(context, messageService, c20893116ic.d, context.y(), pkProfitReportService, multiPkScopeService, r2, c20894116im), c20898016jP, multiAudienceWindowBizComponent, new C20890616iD(context, c20894116im), new MultiLastResultComponent(context, c20894116im), new MultiAudienceSeiComponent(context, c20893116ic.d, r2), new DoubleAudienceJoinComponent(context, domainService, backgroundComponent)});
        } else {
            C20894116im c20894116im2 = new C20894116im(context, roomService, messageService, messageManagerService, null);
            C20893116ic c20893116ic2 = new C20893116ic(context, roomService);
            this.e = c20893116ic2;
            MultiAudienceLifeControlComponent multiAudienceLifeControlComponent2 = new MultiAudienceLifeControlComponent(context, messageService, c20893116ic2.d, r2);
            this.h = multiAudienceLifeControlComponent2;
            MultiNativeComponent multiNativeComponent = new MultiNativeComponent(context, c20894116im2.h.i, roomService);
            Intrinsics.checkNotNull(multiNativeComponent);
            C20898016jP c20898016jP2 = new C20898016jP(context);
            this.f = c20898016jP2;
            MultiAudienceWindowBizComponent multiAudienceWindowBizComponent2 = new MultiAudienceWindowBizComponent(context, c20894116im2);
            this.g = multiAudienceWindowBizComponent2;
            listListOf = CollectionsKt__CollectionsKt.listOf((Object[]) new InterfaceC20523115Cg[]{c20894116im2, new BackgroundComponent(context), new MultiRoomStateDispatchAudienceComponent(context), c20893116ic2, multiAudienceLifeControlComponent2, new MultiAudienceOtherComponent(context, messageService, c20893116ic2.d, context.y(), pkProfitReportService, multiPkScopeService, r2, c20894116im2), multiNativeComponent, new MultiPKComponent(context, roomService, multiNativeComponent), c20898016jP2, multiAudienceWindowBizComponent2, new C20890616iD(context, c20894116im2), new MultiLastResultComponent(context, c20894116im2), new MultiAudienceSeiComponent(context, c20893116ic2.d, r2)});
        }
        this.k = listListOf;
    }
}
