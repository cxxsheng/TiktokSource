package com.bytedance.android.livesdk.gift.platform.business;

import O.O;
import X.AbstractC1642130sj2;
import X.AbstractC1642150sj4;
import X.C1148580fsz;
import X.C1148680ft9;
import X.C1640980shB;
import X.C1641240shb;
import X.C1641760siR;
import X.C1641780siT;
import X.C1641790siU;
import X.C1642210sjA;
import X.C1642230sjC;
import X.C20936016pX;
import X.C21223317um;
import X.C406200FpX;
import X.C658270Pl8;
import X.InterfaceC1639920sfT;
import X.InterfaceC20867216eR;
import android.content.Context;
import android.net.Uri;
import com.GlobalProxyLancet;
import com.bytedance.android.live.revenue.core.scope.RevenueGlobalScope;
import com.bytedance.android.livesdk.gift.model.IGift;
import com.bytedance.android.livesdk.gift.model.ISendGiftResult;
import com.bytedance.android.livesdk.gift.platform.business.AbsBannerGiftPlugin;
import com.bytedance.android.livesdk.gift.platform.business.dialog.ui.panel.AbsPanel;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.SelectedStatus;
import com.bytedance.android.livesdk.gift.platform.core.manager.GiftManagerKt;
import com.bytedance.android.livesdk.revenue.log.LogCommon;
import com.bytedance.android.livesdk.revenue.monitor.EventModule;
import com.bytedance.android.scope.ScopeManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.subjects.PublishSubject;
import java.util.ArrayList;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.ALambdaS969S0100000_32;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* loaded from: classes27.dex */
public abstract class AbsBannerGiftPlugin extends AbstractC1642130sj2 {
    public IGift e;
    public Long f;
    public final PublishSubject<Boolean> g;
    public C1641760siR h;

    public abstract boolean LJJ(IGift iGift);

    @Override // X.AbstractC1642130sj2, X.InterfaceC1642450sjY
    public C1642230sjC<Boolean> LJIIJJI() {
        return new C1642230sjC<>(this.g, new ALambdaS969S0100000_32(this, 17));
    }

    @Override // X.AbstractC1642130sj2, X.InterfaceC1648860stt
    public final void LJIILJJIL() {
        C1642210sjA.LIZ();
        this.h = null;
        super.LJIILJJIL();
    }

    public final AbstractC1642150sj4 LJJI() {
        return LJJIFFI(getContext(), this.c);
    }

    @Override // X.AbstractC1642130sj2, X.InterfaceC1642450sjY
    public final void onDestroy() {
        super.onDestroy();
        C1642210sjA.LIZ();
        this.h = null;
    }

    @Override // X.AbstractC1642130sj2, X.InterfaceC1648860stt
    public final void LJIIJ(ISendGiftResult result) {
        Intrinsics.checkNotNullParameter(result, "result");
        AbstractC1642150sj4 abstractC1642150sj4LJJI = LJJI();
        if (abstractC1642150sj4LJJI != null) {
            abstractC1642150sj4LJJI.LJFF(result);
        }
    }

    @Override // X.AbstractC1642130sj2, X.InterfaceC1648860stt
    public final void LIZIZ(IGift gift) {
        Intrinsics.checkNotNullParameter(gift, "gift");
        AbstractC1642150sj4 abstractC1642150sj4LJJI = LJJI();
        if (abstractC1642150sj4LJJI != null) {
            abstractC1642150sj4LJJI.LJ(gift.getId());
        }
    }

    public final void LJJII(IGift iGift) {
        this.e = iGift;
        if (iGift != null) {
            this.f = Long.valueOf(iGift.getId());
            AbstractC1642150sj4 abstractC1642150sj4LJJI = LJJI();
            if (abstractC1642150sj4LJJI != null) {
                abstractC1642150sj4LJJI.LJ = iGift;
            }
            AbstractC1642150sj4 abstractC1642150sj4LJJI2 = LJJI();
            if (abstractC1642150sj4LJJI2 != null) {
                abstractC1642150sj4LJJI2.LJI(iGift.getGiftBanner());
            }
            this.g.onNext(Boolean.TRUE);
            return;
        }
        this.f = 0L;
        this.g.onNext(Boolean.FALSE);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbsBannerGiftPlugin(Context context, DataCenter dataCenter) {
        super(context, dataCenter);
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        Intrinsics.checkNotNullParameter(context, "context");
        PublishSubject<Boolean> publishSubjectCreate = PublishSubject.create();
        Intrinsics.checkNotNullExpressionValue(publishSubjectCreate, "create(...)");
        this.g = publishSubjectCreate;
    }

    @Override // X.AbstractC1642130sj2, X.InterfaceC1648860stt
    public final void LIZJ(final long j, Integer num) {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "AbsBannerGiftPlugin_onClickBuffCard");
        transmitHandler.post(new Runnable() { // from class: X.0sj7
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                AbsBannerGiftPlugin absBannerGiftPlugin = this.a;
                IGift iGift = null;
                IGift iGiftLJIIIIZZ = GiftManagerKt.LJIIIIZZ(j, null);
                if (iGiftLJIIIIZZ != null && this.a.LJJ(iGiftLJIIIIZZ)) {
                    iGift = iGiftLJIIIIZZ;
                }
                absBannerGiftPlugin.LJJII(iGift);
            }
        });
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [X.0siR] */
    public AbstractC1642150sj4 LJJIFFI(final Context context, final DataCenter dataCenter) {
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        if (context != null && this.h == null) {
            this.h = new C1641240shb(context, dataCenter, this) { // from class: X.0siR
                public final AbsBannerGiftPlugin LJIIJ;

                @Override // X.C1641240shb, X.AbstractC1642150sj4
                public final void LIZLLL() {
                    String str;
                    String str2;
                    String queryParameter;
                    C0AYD c0ayd = this.LJFF;
                    String str3 = "";
                    if (c0ayd == null || (str = c0ayd.e) == null) {
                        str = "";
                    }
                    Uri uri = Uri.parse(str);
                    if (uri != null && (queryParameter = uri.getQueryParameter("hide_panel")) != null && Integer.parseInt(queryParameter) == 1) {
                        C1644670sn8.LJFF(new C1644680sn9(0L, 7));
                    }
                    AbsBannerGiftPlugin absBannerGiftPlugin = this.LJIIJ;
                    C0AYD c0ayd2 = this.LJFF;
                    if (c0ayd2 != null) {
                        str2 = c0ayd2.e;
                    } else {
                        str2 = null;
                    }
                    try {
                        Context context2 = absBannerGiftPlugin.getContext();
                        if (context2 != null) {
                            if (str2 != null) {
                                str3 = str2;
                            }
                            Uri uri2 = Uri.parse(str3);
                            Intrinsics.checkNotNullExpressionValue(uri2, "parse(...)");
                            C1486690ogK.LIZ(context2, uri2);
                            absBannerGiftPlugin.LJJIIJ(str2, ((InterfaceC1486810ogW) C1486800ogV.LIZ(InterfaceC1486810ogW.class)).getCurrentUser().getIdString());
                        }
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.a.li.gi.pla.bu.abs71", "clban", "java/lang/Throwable", ProfileManager.VERSION);
                        C21223317um.LIZIZ("ttlive_default_banner", O.C("failed to open uri ", str2), th);
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(context, dataCenter);
                    Intrinsics.checkNotNullParameter(context, "context");
                    Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
                    Intrinsics.checkNotNullParameter(this, "plugin");
                    this.LJIIJ = this;
                }
            };
        }
        return this.h;
    }

    public final void LJJIIJ(String str, String str2) throws JSONException {
        Map mapMapOf = MapsKt__MapsJVMKt.mapOf(TuplesKt.to("uri", String.valueOf(str)));
        boolean z = C1641790siU.LIZ;
        if (str == null) {
            str = "";
        }
        C1640980shB c1640980shB = new C1640980shB();
        C1641780siT c1641780siT = c1640980shB.LIZLLL;
        c1641780siT.LIZ(EventModule.LIVE_GIFT);
        c1641780siT.LIZJ(0);
        new C406200FpX(c1640980shB.LIZJ).LIZ("uri", str);
        InterfaceC1639920sfT interfaceC1639920sfT = (InterfaceC1639920sfT) C658270Pl8.LIZ(InterfaceC1639920sfT.class);
        C1641780siT c1641780siT2 = c1640980shB.LIZLLL;
        interfaceC1639920sfT.vi("ttlive_default_gift_banner_click", c1641780siT2.LIZLLL, c1640980shB.LIZ, c1640980shB.LIZIZ, c1640980shB.LIZJ, c1641780siT2.LIZJ);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ttlive_default_gift_banner_click");
        sb.append(' ');
        sb.append(mapMapOf);
        C21223317um.LIZ("ttlive_default_banner", StringBuilderCache.release(sb));
        Pair[] pairArr = new Pair[2];
        Object obj = this.f;
        if (obj == null) {
            obj = "";
        }
        pairArr[0] = TuplesKt.to("gift_id", obj.toString());
        if (str2 == null) {
            str2 = "";
        }
        pairArr[1] = TuplesKt.to("user_id", str2);
        Map<String, String> mapMapOf2 = MapsKt__MapsKt.mapOf(pairArr);
        C1148580fsz c1148580fsz = new C1148580fsz();
        new C1148680ft9(c1148580fsz.LIZ).LIZIZ(mapMapOf2);
        C20936016pX c20936016pX = new C20936016pX();
        c20936016pX.LIZIZ(LogCommon.ROOM);
        c20936016pX.LIZIZ(LogCommon.PAGE_SOURCE_LOG);
        ((ArrayList) c1148580fsz.LIZIZ).addAll(c20936016pX.LIZ);
        RevenueGlobalScope.Companion companion = RevenueGlobalScope.Companion;
        ScopeManager.LIZ.getClass();
        Object objLJFF = ScopeManager.LJFF(companion, InterfaceC20867216eR.class);
        if (objLJFF != null) {
            ((InterfaceC20867216eR) objLJFF).LLIZLLLIL("livesdk_gift_bubble_banner_click", c1148580fsz.LIZIZ, c1148580fsz.LIZ);
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type com.bytedance.android.live.revenue.platform.log.api.ITeaLogServiceInternal");
    }

    @Override // X.AbstractC1642130sj2, X.InterfaceC1648860stt
    public final boolean LJIIIIZZ(final AbsPanel<?> absPanel, SelectedStatus selectedStatus, Integer num) {
        Intrinsics.checkNotNullParameter(selectedStatus, "selectedStatus");
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "AbsBannerGiftPlugin_onGiftSelected");
        transmitHandler.post(new Runnable() { // from class: X.0sj6
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                Object obj;
                IGift iGift;
                AbsBannerGiftPlugin absBannerGiftPlugin = this.a;
                AbsPanel<?> absPanel2 = absPanel;
                absBannerGiftPlugin.getClass();
                IGift iGift2 = null;
                if (absPanel2 != null) {
                    obj = absPanel2.LJII;
                } else {
                    obj = null;
                }
                if ((obj instanceof IGift) && (iGift = (IGift) obj) != null && absBannerGiftPlugin.LJJ(iGift)) {
                    iGift2 = iGift;
                }
                absBannerGiftPlugin.LJJII(iGift2);
            }
        });
        return false;
    }
}
