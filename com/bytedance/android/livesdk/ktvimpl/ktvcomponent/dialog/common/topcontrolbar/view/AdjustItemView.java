package com.bytedance.android.livesdk.ktvimpl.ktvcomponent.dialog.common.topcontrolbar.view;

import X.C0PAE;
import X.C0PRG;
import X.C0PSA;
import X.C0PWP;
import X.C0PWW;
import X.C0XNL;
import X.C268680AYd;
import X.C269530Aaa;
import X.C269730Aau;
import X.C269950AbG;
import X.C270760AcZ;
import X.C271160AdD;
import X.C298690BgW;
import X.C304530Bpw;
import X.C307620Buv;
import X.C648300POf;
import X.C648350POk;
import X.C649170PRo;
import X.C650330PWa;
import X.InterfaceC1162304Zu;
import X.InterfaceC1162704Zy;
import X.InterfaceC1702506eq;
import X.InterfaceC649050PRc;
import Y.AConsumerS102S0100000_15;
import android.content.Context;
import android.view.MotionEvent;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.livesdk.ktvimpl.base.KtvContext;
import com.bytedance.android.livesdk.ktvimpl.base.logger.KtvLoggerHelper;
import com.bytedance.android.livesdk.ktvimpl.ktvcomponent.dialog.common.topcontrolbar.model.MusicOperateType;
import com.bytedance.android.livesdk.message.model.MusicPanel;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import io.reactivex.disposables.CompositeDisposable;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS899S0100000_15;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes8.dex */
public final class AdjustItemView extends C0PSA {
    public final CompositeDisposable f;

    @Override // X.C0PSA, androidx.lifecycle.LifecycleOwner
    public Lifecycle getLifecycle() {
        return getLifecycleCompat();
    }

    @Override // X.C0PSA, X.C0PSB
    public final void onRelease() {
        this.f.clear();
    }

    public final InterfaceC649050PRc LJIIJJI() {
        KtvContext.L1.getClass();
        return C0PWP.LJI().tl1().getValue();
    }

    @Override // X.C0PSA, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.li.ktv.ktv5.di.com.topcontrolbar.v.AdjustItemView", "com_bytedance_android_livesdk_ktvimpl_ktvcomponent_dialog_common_topcontrolbar_view_AdjustItemView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.C0PSA
    public final void LJII(MusicOperateType musicOperateType) {
        C269730Aau c269730Aau;
        Intrinsics.checkNotNullParameter(musicOperateType, "musicOperateType");
        UtilityKotlinExtentionsKt.LJI(this);
        HSImageView musicOperateIv = getMusicOperateIv();
        if (musicOperateIv != null) {
            musicOperateIv.setBackgroundResource(R.drawable.__res_0x7f086dcb);
        }
        C650330PWa.n.getClass();
        MutableLiveData mutableLiveDataLIZIZ = C268680AYd.LIZIZ();
        if (mutableLiveDataLIZIZ != null && (c269730Aau = (C269730Aau) mutableLiveDataLIZIZ.getValue()) != null && c269730Aau.LJ) {
            return;
        }
        KtvContext.L1.getClass();
        RxUtilKt.LIZIZ(C0PWP.LJI().gl1().onValueChanged().subscribe(new AConsumerS102S0100000_15((Function1) new ALambdaS899S0100000_15(this, 526), 227)), this.f);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0039  */
    @Override // X.C0PSA, X.C0PSB
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZIZ(boolean r5) {
        /*
            r4 = this;
            X.0Aaa r0 = X.C307620Buv.f
            r0.getClass()
            X.0Buv r0 = X.C269530Aaa.LIZIZ()
            r2 = 0
            if (r0 == 0) goto L74
            X.04Zy r0 = r0.al1()
            if (r0 == 0) goto L74
            java.lang.Object r0 = r0.getValue()
            java.util.List r0 = (java.util.List) r0
            if (r0 == 0) goto L74
            int r3 = r0.size()
        L1e:
            if (r5 == 0) goto L39
            X.0PWP r0 = com.bytedance.android.livesdk.ktvimpl.base.KtvContext.L1
            r0.getClass()
            com.bytedance.android.livesdk.ktvimpl.base.KtvContext r0 = X.C0PWP.LJI()
            X.04Zt r0 = r0.gl1()
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 != 0) goto L59
        L39:
            boolean r0 = X.C269530Aaa.LIZLLL()
            r1 = 2
            if (r0 == 0) goto L48
            int r0 = X.C269530Aaa.LIZ()
            if (r0 != r1) goto L48
            if (r3 != 0) goto L59
        L48:
            X.0AdD r0 = X.C298690BgW.f
            r0.getClass()
            boolean r0 = X.C271160AdD.LIZLLL()
            if (r0 == 0) goto L76
            int r0 = X.C271160AdD.LIZIZ()
            if (r0 != r1) goto L76
        L59:
            com.bytedance.android.live.core.widget.HSImageView r1 = r4.getMusicOperateIv()
            if (r1 == 0) goto L64
            r0 = 1065353216(0x3f800000, float:1.0)
            r1.setAlpha(r0)
        L64:
            com.bytedance.android.live.core.widget.HSImageView r1 = r4.getMusicOperateIv()
            if (r1 == 0) goto L6f
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            r1.setTag(r0)
        L6f:
            r0 = 1
            r4.setClickable(r0)
            return
        L74:
            r3 = 0
            goto L1e
        L76:
            com.bytedance.android.live.core.widget.HSImageView r1 = r4.getMusicOperateIv()
            if (r1 == 0) goto L81
            r0 = 1056964608(0x3f000000, float:0.5)
            r1.setAlpha(r0)
        L81:
            com.bytedance.android.live.core.widget.HSImageView r1 = r4.getMusicOperateIv()
            if (r1 == 0) goto L8c
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
            r1.setTag(r0)
        L8c:
            r4.setClickable(r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.ktvimpl.ktvcomponent.dialog.common.topcontrolbar.view.AdjustItemView.LIZIZ(boolean):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.C0PSB
    public final void LIZLLL(MusicOperateType musicOperateType) {
        boolean z;
        MusicPanel musicPanelLIZ;
        String enterFrom;
        String strLIZIZ;
        InterfaceC1162704Zy<C0PWW> interfaceC1162704ZyEl1;
        C0PWW value;
        InterfaceC1162304Zu interfaceC1162304Zu;
        InterfaceC1702506eq interfaceC1702506eq;
        C0PAE c0pae;
        C269730Aau c269730Aau;
        Intrinsics.checkNotNullParameter(musicOperateType, "musicOperateType");
        C268680AYd c268680AYd = C650330PWa.n;
        c268680AYd.getClass();
        MutableLiveData mutableLiveDataLIZIZ = C268680AYd.LIZIZ();
        boolean z2 = true;
        if (mutableLiveDataLIZIZ != null && (c269730Aau = (C269730Aau) mutableLiveDataLIZIZ.getValue()) != null && c269730Aau.LJ) {
            z = true;
        } else {
            z = false;
        }
        String strLIZ = null;
        if (z) {
            C648350POk.f.getClass();
            C648350POk c648350POkLIZ = C648300POf.LIZ();
            if (c648350POkLIZ != null && (interfaceC1702506eq = (InterfaceC1702506eq) c648350POkLIZ.e.LIZ(c648350POkLIZ, C648350POk.g[3])) != null && (c0pae = (C0PAE) interfaceC1702506eq.getValue()) != null) {
                c0pae.LIZJ(getContext(), 1, false, "top_control tuning entrance click");
            }
            C304530Bpw.LIZ("tune");
            return;
        }
        KtvContext.L1.getClass();
        if (!C0PWP.LJI().Fl1()) {
            C307620Buv.f.getClass();
            if (!C269530Aaa.LIZLLL()) {
                C298690BgW.f.getClass();
                if (!C271160AdD.LIZLLL() || C271160AdD.LIZIZ() != 2) {
                    z2 = false;
                }
            }
        }
        if (z2) {
            C307620Buv.f.getClass();
            if (C269530Aaa.LIZLLL()) {
                C307620Buv c307620BuvLIZIZ = C269530Aaa.LIZIZ();
                if (c307620BuvLIZIZ != null) {
                    musicPanelLIZ = (MusicPanel) CollectionsKt___CollectionsKt.firstOrNull((List) c307620BuvLIZIZ.Zk1());
                }
                ToastUtil.centerToast(R.string.__res_0x7f119dbf);
                return;
            }
            musicPanelLIZ = C269950AbG.LIZ(C0PWP.LJI());
            if (musicPanelLIZ != null) {
                KtvLoggerHelper ktvLoggerHelper = KtvLoggerHelper.LIZ;
                String strLIZLLL = C270760AcZ.LIZLLL();
                String strLIZLLL2 = C270760AcZ.LIZLLL();
                String requestPage = getRequestPage();
                String fromRequestType = musicPanelLIZ.getFromRequestType();
                String strLJIJJ = musicPanelLIZ.getMusic().LJIJJ();
                String str = "";
                if (strLJIJJ == null) {
                    strLJIJJ = "";
                }
                long jLJIILIIL = musicPanelLIZ.getMusic().LJIILIIL();
                String strLJI = C270760AcZ.LJI();
                String artistIdsString = musicPanelLIZ.getArtistIdsString();
                String strLJIIJ = musicPanelLIZ.getMusic().LJIIJ();
                if (strLJIIJ != null) {
                    str = strLJIIJ;
                }
                InterfaceC649050PRc interfaceC649050PRcLJIIJJI = LJIIJJI();
                if (interfaceC649050PRcLJIIJJI != null) {
                    enterFrom = interfaceC649050PRcLJIIJJI.getEnterFrom();
                } else {
                    enterFrom = null;
                }
                InterfaceC649050PRc interfaceC649050PRcLJIIJJI2 = LJIIJJI();
                if (interfaceC649050PRcLJIIJJI2 != null) {
                    strLIZIZ = interfaceC649050PRcLJIIJJI2.LIZIZ();
                } else {
                    strLIZIZ = null;
                }
                InterfaceC649050PRc interfaceC649050PRcLJIIJJI3 = LJIIJJI();
                if (interfaceC649050PRcLJIIJJI3 != null) {
                    strLIZ = interfaceC649050PRcLJIIJJI3.LIZ();
                }
                ktvLoggerHelper.LJIJ("tune", strLIZLLL, strLIZLLL2, "", requestPage, strLJIJJ, jLJIILIIL, strLJI, fromRequestType, artistIdsString, str, null, enterFrom, strLIZIZ, strLIZ, null, musicPanelLIZ.isFromPlayAll(), musicPanelLIZ);
                c268680AYd.getClass();
                C650330PWa c650330PWaLIZ = C268680AYd.LIZ();
                if (c650330PWaLIZ != null && (interfaceC1162704ZyEl1 = c650330PWaLIZ.el1()) != null && (value = interfaceC1162704ZyEl1.getValue()) != null && (interfaceC1162304Zu = (InterfaceC1162304Zu) value.q.LIZ(value, C0PWW.f1950t[0])) != null) {
                    interfaceC1162304Zu.setValue(new C649170PRo());
                }
                C0PRG.LIZIZ.getClass();
                C0PRG.LJJIIJZLJL("component_dialog");
                return;
            }
            ToastUtil.centerToast(R.string.__res_0x7f119dbf);
            return;
        }
        ToastUtil.centerToast(R.string.__res_0x7f119dbf);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AdjustItemView(MusicOperateType musicOperateType, Context context) {
        super(musicOperateType, context);
        Intrinsics.checkNotNullParameter(musicOperateType, "musicOperateType");
        Intrinsics.checkNotNullParameter(context, "context");
        this.f = new CompositeDisposable();
    }
}
