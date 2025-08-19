package X;

import Y.AObjectS46S0000000_43;
import android.graphics.RectF;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.revlink.link.biz.component.BackgroundComponent;
import com.bytedance.android.live.revlink.link.biz.doubleaudiencecomponent.DoubleAudienceBizLifeControlComponent;
import com.bytedance.android.live.revlink.link.biz.doubleaudiencecomponent.DoubleAudienceJoinComponent;
import com.bytedance.android.live.revlink.link.biz.doubleaudiencecomponent.DoubleAudienceMuteComponent;
import com.bytedance.android.live.revlink.link.biz.doubleaudiencecomponent.DoubleAudienceOtherComponent;
import com.bytedance.android.live.revlink.link.biz.doubleaudiencecomponent.DoubleAudiencePKComponent;
import com.bytedance.android.live.revlink.link.biz.doubleaudiencecomponent.DoubleAudienceRoomStateComponent;
import com.bytedance.android.live.revlink.link.biz.doubleaudiencecomponent.DoubleAudienceSeiComponent;
import com.bytedance.android.live.revlink.link.biz.doublecomponent.DoubleNativeComponent;
import com.bytedance.android.live.revlink.link.domain.service.RevLinkDomainAudienceService;
import com.bytedance.android.livesdk.link.model.bridge.IChorusMessageBridge;
import com.bytedance.revenue.platform.api.core.rx.DisposableKt;
import com.ss.android.ugc.aweme.R;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16i5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C20889816i5 implements C07VH, InterfaceC20932116ou {
    public final C20974816vn a;
    public final InterfaceC1487320ohL b;
    public final InterfaceC1641590siA c;
    public final InterfaceC1628390sMs d;
    public final CompositeDisposable e;
    public final C20882816gx f;
    public RectF g;
    public final DoubleAudienceMuteComponent h;
    public final List<InterfaceC20523115Cg> i;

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

    @Override // X.InterfaceC20932116ou
    public final LiveData<Boolean> Te0() {
        return new MutableLiveData();
    }

    @Override // X.C07VH
    public final void onStop() {
        C21223317um.LIZJ(4, "RevLinkBizAudiencePKService", "onStop", null);
        Iterator it = CollectionsKt___CollectionsKt.reversed(this.i).iterator();
        while (it.hasNext()) {
            ((InterfaceC20523115Cg) it.next()).detach();
        }
        this.a.getCommonService().LJI().LIZJ();
        this.e.clear();
    }

    @Override // X.C07VH
    public final void onStart() {
        C21223317um.LIZJ(4, "RevLinkBizAudiencePKService", "onStart", null);
        this.a.getCommonService().LJI().LIZ(1);
        Pair pairLIZ = C183P.LIZ(new AObjectS46S0000000_43(338));
        C297800Bf5 c297800Bf5 = (C297800Bf5) pairLIZ.getFirst();
        Disposable disposable = (Disposable) pairLIZ.getSecond();
        c297800Bf5.Zk1().LIZLLL(this);
        this.a.LLLLIIIILLL("IPkService", c297800Bf5);
        DisposableKt.bind(disposable, this.e);
        Iterator<T> it = this.i.iterator();
        while (it.hasNext()) {
            ((InterfaceC20523115Cg) it.next()).LIZIZ();
        }
    }

    @Override // X.InterfaceC20932116ou
    public final void finishInteract(String str) {
        this.f.LIZ(str);
    }

    @Override // X.InterfaceC20932116ou
    public final C1479660oUz rB(boolean z) {
        RectF rectF;
        List<C20971516vG> list;
        C20977616wF value = this.a.W1().getValue();
        if (value != null && (list = value.LIZ) != null && list.size() >= 2 && value.LIZIZ.height() > 0.0f) {
            this.g = value.LIZIZ;
        }
        if (z) {
            rectF = this.g;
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

    @Override // X.InterfaceC20932116ou
    public void onLynxMicInteractionEvent(int i) {
        IBaseUser iBaseUser;
        String strLIZIZ;
        MutableLiveData mutableLiveDataR3;
        if (i != 1) {
            if (i == 2) {
                this.a.getCommonService().LJI().LIZIZ();
                return;
            }
            return;
        }
        DoubleAudienceMuteComponent doubleAudienceMuteComponent = this.h;
        doubleAudienceMuteComponent.getClass();
        InterfaceC20905916kg interfaceC20905916kgLJII = C20900316jm.LJJLIIIJJI(doubleAudienceMuteComponent).LJII();
        if (interfaceC20905916kgLJII != null && (mutableLiveDataR3 = interfaceC20905916kgLJII.R3()) != null) {
            iBaseUser = (IBaseUser) mutableLiveDataR3.getValue();
        } else {
            iBaseUser = null;
        }
        if (iBaseUser != null) {
            strLIZIZ = iBaseUser.getRealNickName();
        } else {
            strLIZIZ = C1419670mwE.LIZIZ(R.string.__res_0x7f119b83, new Object[0]);
        }
        doubleAudienceMuteComponent.e.getClass();
        String strLIZ = C20888316hq.LIZ(strLIZIZ);
        InterfaceC20912116lg interfaceC20912116lgLJJL = C20900316jm.LJJL(doubleAudienceMuteComponent);
        if (interfaceC20912116lgLJJL != null && interfaceC20912116lgLJJL.OJ0(doubleAudienceMuteComponent.LIZ())) {
            C21198317qk.LIZIZ(C1419670mwE.LIZIZ(R.string.__res_0x7f11ac69, strLIZ), 0);
        } else if (doubleAudienceMuteComponent.c) {
            C21198317qk.LIZIZ(C1419670mwE.LIZIZ(R.string.__res_0x7f119aab, strLIZ), 0);
        } else {
            C21198317qk.LIZ(R.string.__res_0x7f119be9, 0);
        }
    }

    public C20889816i5(C20974816vn context, InterfaceC1487320ohL roomService, InterfaceC1641590siA messageService, InterfaceC1628390sMs messageManagerService, C20883916h8 pkProfitReportService, C20885516hO multiPkScopeService, RevLinkDomainAudienceService domainService) {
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
        this.e = new CompositeDisposable();
        C20882916gy c20882916gy = new C20882916gy(context);
        BackgroundComponent backgroundComponent = new BackgroundComponent(context);
        C20890216i9 c20890216i9 = new C20890216i9(context, roomService, messageService, messageManagerService);
        DoubleAudiencePKComponent doubleAudiencePKComponent = new DoubleAudiencePKComponent(context, roomService, c20882916gy);
        C20882816gx c20882816gx = new C20882816gx(context, c20882916gy, doubleAudiencePKComponent);
        this.f = c20882816gx;
        DoubleAudienceMuteComponent doubleAudienceMuteComponent = new DoubleAudienceMuteComponent(context);
        this.h = doubleAudienceMuteComponent;
        this.i = CollectionsKt__CollectionsKt.listOf((Object[]) new InterfaceC20523115Cg[]{backgroundComponent, c20890216i9, doubleAudiencePKComponent, c20882816gx, new DoubleAudienceOtherComponent(context, c20882916gy), new DoubleAudienceRoomStateComponent(context, roomService, c20882916gy, c20890216i9), new DoubleAudienceJoinComponent(context, domainService, backgroundComponent), new DoubleAudienceBizLifeControlComponent(context, messageService, c20882816gx), new DoubleNativeComponent(context, roomService, backgroundComponent, c20890216i9.g.i.l), doubleAudienceMuteComponent, new DoubleAudienceSeiComponent(context, c20882916gy, c20882816gx)});
    }
}
