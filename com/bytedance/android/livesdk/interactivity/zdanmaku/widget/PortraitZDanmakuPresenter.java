package com.bytedance.android.livesdk.interactivity.zdanmaku.widget;

import X.AbstractC1579410r5s;
import X.AbstractC1598050rZw;
import X.AnonymousClass0638;
import X.C061G;
import X.C1442105dw;
import X.C1486650ogG;
import X.C1528105ro;
import X.C1577500r2n;
import X.C1577510r2o;
import X.C1577850r3M;
import X.C1577860r3N;
import X.C1586540rHN;
import X.C1586890rHw;
import X.C1589500rM9;
import X.C1591370rPA;
import X.C1593530rSe;
import X.C1594050rTU;
import X.C1594250rTo;
import X.C1597960rZn;
import X.C1598030rZu;
import X.C1598040rZv;
import X.C1598080rZz;
import X.C1598120ra3;
import X.C1598130ra4;
import X.C1598140ra5;
import X.C1598150ra6;
import X.C1598160ra7;
import X.C1598170ra8;
import X.C1598210raC;
import X.C1598250raG;
import X.C1598260raH;
import X.C1598270raI;
import X.C1598280raJ;
import X.C1600910reY;
import X.C1602680rhP;
import X.C1621630sBy;
import X.C1674706aM;
import X.C270180Abd;
import X.InterfaceC1579420r5t;
import X.InterfaceC1583400rCJ;
import X.InterfaceC1589520rMB;
import X.InterfaceC1594020rTR;
import X.InterfaceC1598010rZs;
import X.InterfaceC1599000rbT;
import X.InterfaceC1602690rhQ;
import X.InterfaceC1602710rhS;
import X.InterfaceC1602720rhT;
import X.InterfaceC1702406ep;
import X.InterfaceC20897416jJ;
import X.InterfaceC21047317Hw;
import Y.AConsumerS119S0100000_32;
import android.text.SpannableString;
import android.text.TextUtils;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.base.model.message.IBaseLiveMessage;
import com.bytedance.android.live.base.model.message.IDanmakuRichTextMessage;
import com.bytedance.android.live.base.model.message.IPrivilegeScreenChatMessage;
import com.bytedance.android.live.base.model.message.IRichTextMessage;
import com.bytedance.android.live.base.model.message.IScreenMessage;
import com.bytedance.android.live.base.model.message.ITextPieceImage;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.DataCenterMiddlewareExKt;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.livesdk.chatroom.event.LinkCrossRoomEvent;
import com.bytedance.android.livesdk.chatroom.presenter.WidgetPresenter;
import com.bytedance.android.livesdk.interactivity.api.monitor.DanmakuMonitor;
import com.bytedance.android.livesdk.interactivity.api.monitorV2.business.PSRoomStatValueNode;
import com.bytedance.android.livesdk.interactivity.service.textrender.data.RenderPiece;
import com.bytedance.android.livesdk.padutils.PadConfigUtils;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.IRoomAuthStatus;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.KVData;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.ugc.live.sdk.message.data.IMessage;
import com.ss.ugc.live.sdk.message.interfaces.IMessageManager;
import com.ss.ugc.live.sdk.message.interfaces.OnMessageListener;
import com.ss.ugc.live.sdk.msg.replay.IReplayMessageManager;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.collections.SetsKt__SetsJVMKt;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS916S0100000_32;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public final class PortraitZDanmakuPresenter extends WidgetPresenter<InterfaceC1598010rZs> implements OnMessageListener, Observer<KVData> {
    public boolean f;
    public C1598030rZu k;

    /* renamed from: m, reason: collision with root package name */
    public final C1598130ra4 f6672m;
    public final C1598120ra3 n;
    public final C1598140ra5 o;
    public final C1597960rZn p;
    public C1598150ra6 c = new C1598150ra6(true, true, true);
    public final C1598040rZv d = new InterfaceC1602710rhS<C1598150ra6>() { // from class: X.0rZv
        @Override // X.InterfaceC1602710rhS
        public final void LIZ(InterfaceC1591640rPb interfaceC1591640rPb) {
            C1598150ra6 newConfig = (C1598150ra6) interfaceC1591640rPb;
            Intrinsics.checkNotNullParameter(newConfig, "newConfig");
            this.LIZ.c = newConfig;
        }
    };
    public final Boolean e = C1594250rTo.LIZ.getValue();
    public int g = C1621630sBy.LIZJ(220.0f);
    public final CompositeDisposable h = new CompositeDisposable();
    public final int i = 5;
    public final LinkedHashSet<C1600910reY> j = new LinkedHashSet<>();
    public final C1598260raH l = new C1598260raH(new InterfaceC1599000rbT<InterfaceC1594020rTR>() { // from class: X.0rZo
        @Override // X.InterfaceC1599000rbT
        public final boolean LIZ() {
            InterfaceC1598010rZs interfaceC1598010rZs;
            if (this.LIZ.j.size() >= 2 || ((interfaceC1598010rZs = (InterfaceC1598010rZs) this.LIZ.getViewInterface()) != null && interfaceC1598010rZs.y2())) {
                return false;
            }
            return true;
        }

        @Override // X.InterfaceC1599000rbT
        public final void LIZIZ(InterfaceC1594020rTR danmaku) {
            Intrinsics.checkNotNullParameter(danmaku, "danmaku");
            InterfaceC1598010rZs interfaceC1598010rZs = (InterfaceC1598010rZs) this.LIZ.getViewInterface();
            if (interfaceC1598010rZs != null) {
                interfaceC1598010rZs.LJLI(danmaku, true);
            }
        }
    });

    /* JADX WARN: Type inference failed for: r0v1, types: [X.0rZv] */
    /* JADX WARN: Type inference failed for: r0v11, types: [X.0ra4] */
    /* JADX WARN: Type inference failed for: r0v12, types: [X.0ra3] */
    /* JADX WARN: Type inference failed for: r0v13, types: [X.0ra5] */
    /* JADX WARN: Type inference failed for: r0v14, types: [X.0rZn] */
    /* JADX WARN: Type inference failed for: r1v2, types: [X.0rZp] */
    /* JADX WARN: Type inference failed for: r1v3, types: [X.0rZr] */
    /* JADX WARN: Type inference failed for: r1v4, types: [X.0rZq] */
    /* JADX WARN: Type inference failed for: r1v5, types: [X.0rZt] */
    public PortraitZDanmakuPresenter() {
        final ?? r1 = new InterfaceC1599000rbT<C1598170ra8>() { // from class: X.0rZp
            @Override // X.InterfaceC1599000rbT
            public final boolean LIZ() {
                int iLLIIJI;
                InterfaceC1598010rZs interfaceC1598010rZs = (InterfaceC1598010rZs) this.LIZ.getViewInterface();
                if (interfaceC1598010rZs != null) {
                    iLLIIJI = interfaceC1598010rZs.LLIIJI();
                } else {
                    iLLIIJI = 0;
                }
                if (iLLIIJI >= this.LIZ.i) {
                    return false;
                }
                return true;
            }

            @Override // X.InterfaceC1599000rbT
            public final void LIZIZ(C1598170ra8 danmaku) {
                Intrinsics.checkNotNullParameter(danmaku, "danmaku");
                InterfaceC1598010rZs interfaceC1598010rZs = (InterfaceC1598010rZs) this.LIZ.getViewInterface();
                if (interfaceC1598010rZs != null) {
                    interfaceC1598010rZs.LJLI(danmaku, false);
                }
            }
        };
        this.f6672m = new C1598280raJ(r1) { // from class: X.0ra4
            @Override // X.AbstractC1599010rbU
            public final void LJIIIIZZ(C1598170ra8 danmaku) {
                Intrinsics.checkNotNullParameter(danmaku, "danmaku");
                C1598200raB.LIZ("drop admin danmaku");
            }

            @Override // X.AbstractC1599010rbU
            public final boolean LIZJ(C1598170ra8 c1598170ra8) {
                C1598170ra8 danmaku = c1598170ra8;
                Intrinsics.checkNotNullParameter(danmaku, "danmaku");
                if (!this.LIZLLL.e.booleanValue() || (danmaku.LIZ.isSelfAndMock() && this.LIZLLL.c.LIZ)) {
                    return false;
                }
                return !this.LIZLLL.c.LIZJ;
            }
        };
        final ?? r12 = new InterfaceC1599000rbT<C1598160ra7>() { // from class: X.0rZr
            @Override // X.InterfaceC1599000rbT
            public final boolean LIZ() {
                int iLLIIJI;
                InterfaceC1598010rZs interfaceC1598010rZs = (InterfaceC1598010rZs) this.LIZ.getViewInterface();
                if (interfaceC1598010rZs != null) {
                    iLLIIJI = interfaceC1598010rZs.LLIIJI();
                } else {
                    iLLIIJI = 0;
                }
                if (iLLIIJI >= this.LIZ.i) {
                    return false;
                }
                return true;
            }

            @Override // X.InterfaceC1599000rbT
            public final void LIZIZ(C1598160ra7 danmaku) {
                Intrinsics.checkNotNullParameter(danmaku, "danmaku");
                InterfaceC1598010rZs interfaceC1598010rZs = (InterfaceC1598010rZs) this.LIZ.getViewInterface();
                if (interfaceC1598010rZs != null) {
                    interfaceC1598010rZs.LJLI(danmaku, false);
                }
            }
        };
        this.n = new C1598250raG(r12) { // from class: X.0ra3
            @Override // X.AbstractC1599010rbU
            public final void LJIIIIZZ(C1598160ra7 c1598160ra7) {
                C1598160ra7 danmaku = c1598160ra7;
                Intrinsics.checkNotNullParameter(danmaku, "danmaku");
                C1598200raB.LIZ("drop privilege danmaku");
                DanmakuMonitor.LIZLLL(3, Long.valueOf(danmaku.LIZ.getMessageId()));
            }

            @Override // X.AbstractC1599010rbU
            public final boolean LIZJ(C1598160ra7 c1598160ra7) {
                C1598160ra7 danmaku = c1598160ra7;
                Intrinsics.checkNotNullParameter(danmaku, "danmaku");
                if (!this.LIZLLL.e.booleanValue() || (danmaku.LIZ.isSelfAndMock() && this.LIZLLL.c.LIZ)) {
                    return false;
                }
                return !this.LIZLLL.c.LIZIZ;
            }
        };
        final ?? r13 = new InterfaceC1599000rbT<C1598210raC>() { // from class: X.0rZq
            @Override // X.InterfaceC1599000rbT
            public final boolean LIZ() {
                int iLLIIJI;
                InterfaceC1598010rZs interfaceC1598010rZs = (InterfaceC1598010rZs) this.LIZ.getViewInterface();
                if (interfaceC1598010rZs != null) {
                    iLLIIJI = interfaceC1598010rZs.LLIIJI();
                } else {
                    iLLIIJI = 0;
                }
                if (iLLIIJI >= this.LIZ.i) {
                    return false;
                }
                return true;
            }

            @Override // X.InterfaceC1599000rbT
            public final void LIZIZ(C1598210raC c1598210raC) {
                C1598210raC danmaku = c1598210raC;
                Intrinsics.checkNotNullParameter(danmaku, "danmaku");
                InterfaceC1598010rZs interfaceC1598010rZs = (InterfaceC1598010rZs) this.LIZ.getViewInterface();
                if (interfaceC1598010rZs != null) {
                    interfaceC1598010rZs.LJLI(danmaku.LIZ, false);
                }
            }
        };
        this.o = new C1598270raI(r13) { // from class: X.0ra5
            @Override // X.AbstractC1599010rbU
            public final void LJIIIIZZ(C1598210raC danmaku) {
                Intrinsics.checkNotNullParameter(danmaku, "danmaku");
                C1598200raB.LIZ("drop normal danmaku");
            }

            @Override // X.AbstractC1599010rbU
            public final boolean LIZJ(C1598210raC danmaku) {
                Intrinsics.checkNotNullParameter(danmaku, "danmaku");
                if (!this.LIZLLL.e.booleanValue()) {
                    return false;
                }
                return !this.LIZLLL.c.LIZJ;
            }
        };
        final ?? r14 = new InterfaceC1579420r5t<AbstractC1598050rZw>() { // from class: X.0rZt
            @Override // X.InterfaceC1579420r5t
            public final void LIZ(Boolean bool, Object obj) {
                InterfaceC1598010rZs interfaceC1598010rZs = (InterfaceC1598010rZs) this.LIZ.getViewInterface();
                if (interfaceC1598010rZs != null) {
                    interfaceC1598010rZs.vk();
                }
            }

            @Override // X.InterfaceC1579420r5t
            public final void LIZIZ(Boolean bool, Object obj) {
                InterfaceC1598010rZs interfaceC1598010rZs = (InterfaceC1598010rZs) this.LIZ.getViewInterface();
                if (interfaceC1598010rZs != null) {
                    interfaceC1598010rZs.S51();
                }
            }
        };
        this.p = new AbstractC1579410r5s<AbstractC1598050rZw>(r14) { // from class: X.0rZn
            public final Set<AbstractC1598050rZw> LJFF = SetsKt__SetsKt.emptySet();
            public final Set<AbstractC1598050rZw> LJI = SetsKt__SetsKt.setOf((Object[]) new AbstractC1598050rZw[]{new AbstractC1598050rZw() { // from class: X.0rZy
                public static final String LIZJ = "Hiboard";

                @Override // X.AbstractC1579430r5u
                public final String LIZIZ() {
                    return LIZJ;
                }
            }, C1598080rZz.LIZIZ, new AbstractC1598050rZw() { // from class: X.0rZx
                public static final String LIZJ = "PublicScreenStretch";

                @Override // X.AbstractC1579430r5u
                public final String LIZIZ() {
                    return LIZJ;
                }
            }});

            @Override // X.AbstractC1579410r5s
            public final Set<AbstractC1598050rZw> LIZIZ() {
                return this.LJI;
            }

            @Override // X.AbstractC1579410r5s
            public final Set<AbstractC1598050rZw> LIZJ() {
                return this.LJFF;
            }
        };
    }

    @Override // com.bytedance.android.livesdk.chatroom.presenter.WidgetPresenter, X.C06GX
    public final void detachView() {
        LIZLLL();
        super.detachView();
        DataCenter dataCenter = this.mDataCenter;
        if (dataCenter != null) {
            dataCenter.removeObserver(this);
        }
        IMessageManager iMessageManager = this.mMessageManager;
        C1598030rZu c1598030rZu = this.k;
        if (iMessageManager != null && (iMessageManager instanceof IReplayMessageManager)) {
            ((IReplayMessageManager) iMessageManager).removeReplayMessageListener(c1598030rZu);
            ALogger.i("LiveMessageTracer", "removeReplayMessageListener");
        }
        this.l.LIZLLL();
        LIZLLL();
        LIZLLL();
        LIZLLL();
        this.j.clear();
        this.l.LIZLLL();
        getClass();
        getClass();
        getClass();
        DanmakuMonitor.LIZJ(true);
        this.h.clear();
    }

    public final void onNormalBarrageEvent(C1598210raC c1598210raC) {
        if (c1598210raC == null) {
            return;
        }
        LIZ(c1598210raC);
    }

    public final void LJJJJLI(final IDanmakuRichTextMessage iDanmakuRichTextMessage) {
        int iB70;
        int scalingRate;
        InterfaceC1598010rZs interfaceC1598010rZs = (InterfaceC1598010rZs) getViewInterface();
        if (interfaceC1598010rZs != null && (iB70 = interfaceC1598010rZs.B70(iDanmakuRichTextMessage)) != 0) {
            C1586890rHw c1586890rHwLIZ = C1586540rHN.LIZ(iDanmakuRichTextMessage, iB70);
            for (RenderPiece renderPiece : c1586890rHwLIZ.LIZ) {
                ITextPieceImage imageValue = renderPiece.getImageValue();
                if (imageValue != null && imageValue.getScalingRate() != 0.0f) {
                    float f = iB70;
                    if (((int) (imageValue.getScalingRate() * f)) > iB70) {
                        scalingRate = iB70;
                    } else {
                        scalingRate = (int) (f * imageValue.getScalingRate());
                    }
                    if (imageValue.getWidth() != 0 && imageValue.getHeight() != 0) {
                        imageValue.setWidth((int) ((imageValue.getWidth() / imageValue.getHeight()) * scalingRate));
                        imageValue.setHeight(scalingRate);
                    } else {
                        imageValue.setScaleType(ITextPieceImage.ScaleType.FIT_Y);
                        imageValue.setHeight(scalingRate);
                    }
                    if (iDanmakuRichTextMessage instanceof C1577510r2o) {
                        C1577510r2o c1577510r2o = (C1577510r2o) iDanmakuRichTextMessage;
                        if (c1577510r2o.getDefaultContent().length() > 0) {
                            imageValue.setEnableTextWhenFailed(true);
                            renderPiece.setText(c1577510r2o.getDefaultContent());
                        }
                    }
                }
            }
            C1589500rM9.LIZJ(c1586890rHwLIZ, new InterfaceC1589520rMB() { // from class: X.0rZm
                @Override // X.InterfaceC1589520rMB
                public final void LIZ(IImageModel model) {
                    Intrinsics.checkNotNullParameter(model, "model");
                }

                @Override // X.InterfaceC1589520rMB
                public final void LIZIZ(C1592980rRl rendResult) {
                    Intrinsics.checkNotNullParameter(rendResult, "rendResult");
                }

                @Override // X.InterfaceC1589520rMB
                public final void LIZLLL(C1592980rRl rendResult) {
                    Intrinsics.checkNotNullParameter(rendResult, "rendResult");
                    LJ(rendResult.LIZ);
                }

                public final void LJ(SpannableString spannableString) {
                    iDanmakuRichTextMessage.setRenderSpan(spannableString);
                    IDanmakuRichTextMessage iDanmakuRichTextMessage2 = iDanmakuRichTextMessage;
                    if (iDanmakuRichTextMessage2 instanceof IScreenMessage) {
                        LIZ(new C1598170ra8((IScreenMessage) iDanmakuRichTextMessage2));
                    } else {
                        if (!(iDanmakuRichTextMessage2 instanceof IPrivilegeScreenChatMessage)) {
                            return;
                        }
                        LIZ(new C1598160ra7((IPrivilegeScreenChatMessage) iDanmakuRichTextMessage2));
                        DanmakuMonitor.LIZLLL(1, Long.valueOf(((IMessage) iDanmakuRichTextMessage).getMessageId()));
                    }
                }

                @Override // X.InterfaceC1589520rMB
                public final void LIZJ(SpannableString spannable, C1596560rXX info) {
                    Intrinsics.checkNotNullParameter(spannable, "spannable");
                    Intrinsics.checkNotNullParameter(info, "info");
                    LJ(spannable);
                }
            }, null, true, 20);
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        Boolean bool;
        C1577850r3M c1577850r3MLIZIZ;
        LinkCrossRoomEvent linkCrossRoomEvent;
        C1528105ro c1528105ro;
        DataCenter dataCenter;
        KVData kVData = (KVData) obj;
        if (kVData != null) {
            String key = kVData.getKey();
            switch (key.hashCode()) {
                case -2034855137:
                    if (key.equals("cmd_normal_gift_layout_bottom_margin_update") && (c1528105ro = (C1528105ro) kVData.getData()) != null && (dataCenter = this.mDataCenter) != null) {
                        if (!PadConfigUtils.LIZJ()) {
                            try {
                                Object obj2 = dataCenter.get("data_is_anchor", (String) Boolean.FALSE);
                                Intrinsics.checkNotNullExpressionValue(obj2, "get(...)");
                                ((Boolean) obj2).booleanValue();
                            } catch (Exception e) {
                                CatcherTrace.reportThrowable(e, "c.b.a.li.int.zd.w.por6", "adjdanlay", "java/lang/Exception", ProfileManager.VERSION);
                            }
                            DataCenter dataCenter2 = this.mDataCenter;
                            if (dataCenter2 != null) {
                                Object obj3 = dataCenter2.get("data_link_state", (String) 0);
                                Intrinsics.checkNotNullExpressionValue(obj3, "get(...)");
                                if (C270180Abd.LIZ(((Number) obj3).intValue(), 4)) {
                                }
                            }
                        }
                        this.g = c1528105ro.LIZ;
                        InterfaceC1598010rZs interfaceC1598010rZs = (InterfaceC1598010rZs) getViewInterface();
                        if (interfaceC1598010rZs != null) {
                            interfaceC1598010rZs.AT(this.g, this.f);
                            break;
                        }
                    }
                    break;
                case -1540323875:
                    if (key.equals("cmd_pk_state_change") && (linkCrossRoomEvent = (LinkCrossRoomEvent) kVData.getData()) != null) {
                        int i = linkCrossRoomEvent.LIZ;
                        if (i != 0) {
                            if (i == 1) {
                                this.f = false;
                            }
                        } else {
                            this.f = true;
                        }
                        InterfaceC1598010rZs interfaceC1598010rZs2 = (InterfaceC1598010rZs) getViewInterface();
                        if (interfaceC1598010rZs2 != null) {
                            interfaceC1598010rZs2.AT(this.g, this.f);
                            break;
                        }
                    }
                    break;
                case -826138222:
                    if (key.equals("cmd_change_interactivity_component_visibility")) {
                        Object data = kVData.getData();
                        if (!(data instanceof C1577860r3N)) {
                            data = null;
                        }
                        C1577860r3N c1577860r3N = (C1577860r3N) data;
                        if (c1577860r3N != null && (c1577850r3MLIZIZ = c1577860r3N.LIZIZ(AbstractC1598050rZw.class)) != null) {
                            LJ(c1577850r3MLIZIZ.LIZ, c1577850r3MLIZIZ.LIZIZ);
                            break;
                        }
                    }
                    break;
                case 294674590:
                    if (key.equals("data_keyboard_status_douyin") && (bool = (Boolean) kVData.getData()) != null) {
                        LJ(C1598080rZz.LIZIZ, bool.booleanValue());
                        break;
                    }
                    break;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v13, types: [X.0638, X.0rZu] */
    @Override // com.bytedance.android.livesdk.chatroom.presenter.WidgetPresenter
    /* renamed from: LJJJJL, reason: merged with bridge method [inline-methods] */
    public final void attachView(InterfaceC1598010rZs interfaceC1598010rZs) {
        boolean z;
        InterfaceC1583400rCJ interfaceC1583400rCJLIZ;
        InterfaceC1702406ep<InterfaceC1602690rhQ> interfaceC1702406epJk1;
        InterfaceC1602690rhQ value;
        InterfaceC1602720rhT<C1598150ra6> interfaceC1602720rhTLJFF;
        super.attachView((PortraitZDanmakuPresenter) interfaceC1598010rZs);
        this.l.getClass();
        getClass();
        getClass();
        getClass();
        Disposable disposableSubscribe = RxBus.LIZJ().LIZIZ(C1598210raC.class).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS119S0100000_32(this, 415));
        if (disposableSubscribe != null) {
            this.h.add(disposableSubscribe);
        }
        IMessageManager iMessageManager = this.mMessageManager;
        DataCenter dataCenter = this.mDataCenter;
        if (dataCenter != null && DataCenterMiddlewareExKt.isMiddlewareMergeVSRoom(dataCenter)) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            final Set setEmptySet = SetsKt__SetsKt.emptySet();
            final Set of = SetsKt__SetsJVMKt.setOf("WebcastScreenChatMessage");
            ?? r1 = new AnonymousClass0638(setEmptySet, of) { // from class: X.0rZu
                @Override // com.ss.ugc.live.sdk.message.interfaces.OnMessageListener
                public final void onMessage(IMessage iMessage) {
                    this.d.onMessage(iMessage);
                }
            };
            this.k = r1;
            if (iMessageManager != null && (iMessageManager instanceof IReplayMessageManager)) {
                ((IReplayMessageManager) iMessageManager).LJI(r1);
                ALogger.i("LiveMessageTracer", "addReplayMessageListener");
            }
        } else if (iMessageManager != null) {
            iMessageManager.addMessageListener("WebcastScreenChatMessage", this);
        }
        DataCenter dataCenter2 = this.mDataCenter;
        if (dataCenter2 != null) {
            dataCenter2.observeForever("data_keyboard_status_douyin", this);
        }
        if (this.e.booleanValue() && (interfaceC1583400rCJLIZ = C1674706aM.LIZ(dataCenter2, null)) != null && (interfaceC1702406epJk1 = interfaceC1583400rCJLIZ.jk1()) != null && (value = interfaceC1702406epJk1.getValue()) != null && (interfaceC1602720rhTLJFF = value.LJFF()) != null) {
            RxUtilKt.LIZIZ(C1602680rhP.LIZ(interfaceC1602720rhTLJFF, this.d), this.h);
        }
        if (C1442105dw.LIZ.getValue().booleanValue()) {
            if (dataCenter2 != null) {
                dataCenter2.observe("cmd_pk_state_change", this);
                dataCenter2.observe("cmd_normal_gift_layout_bottom_margin_update", this, true);
                dataCenter2.observe("cmd_change_interactivity_component_visibility", this);
            }
            InterfaceC1598010rZs interfaceC1598010rZs2 = (InterfaceC1598010rZs) getViewInterface();
            if (interfaceC1598010rZs2 != null) {
                interfaceC1598010rZs2.AT(this.g, this.f);
            }
            if (iMessageManager != null) {
                iMessageManager.addMessageListener("WebcastPrivilegeScreenChatMessage", this);
            }
            this.f = ((InterfaceC21047317Hw) C1486650ogG.LIZJ(InterfaceC20897416jJ.class)).getRevLinkControlService().LJIJI();
            C1593530rSe.A.getClass();
            C1593530rSe c1593530rSeLIZ = C061G.LIZ();
            if (c1593530rSeLIZ != null) {
                this.h.add(c1593530rSeLIZ.Zk1().onValueChanged().subscribe(new AConsumerS119S0100000_32((Function1) new ALambdaS916S0100000_32(this, 931), 416)));
                this.h.add(c1593530rSeLIZ.fl1().onValueChanged().subscribe(new AConsumerS119S0100000_32((Function1) new ALambdaS916S0100000_32(this, 932), 416)));
                this.h.add(c1593530rSeLIZ.kl1().onValueChanged().subscribe(new AConsumerS119S0100000_32((Function1) new ALambdaS916S0100000_32(this, 933), 416)));
                this.h.add(c1593530rSeLIZ.cl1().onValueChanged().subscribe(new AConsumerS119S0100000_32((Function1) new ALambdaS916S0100000_32(this, 934), 416)));
                this.h.add(c1593530rSeLIZ.ml1().onValueChanged().subscribe(new AConsumerS119S0100000_32((Function1) new ALambdaS916S0100000_32(this, 935), 416)));
            }
        }
    }

    @Override // com.ss.ugc.live.sdk.message.interfaces.OnMessageListener
    public final void onMessage(IMessage iMessage) {
        InterfaceC1598010rZs interfaceC1598010rZs;
        IRoom room;
        IRoomAuthStatus roomAuthStatus;
        IBaseLiveMessage iBaseLiveMessage;
        if (iMessage != null && (interfaceC1598010rZs = (InterfaceC1598010rZs) getViewInterface()) != null && (room = interfaceC1598010rZs.getRoom()) != null && (roomAuthStatus = room.getRoomAuthStatus()) != null && roomAuthStatus.isEnableLandscapeChat()) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            PSRoomStatValueNode pSRoomStatValueNode = PSRoomStatValueNode.PortraitDanmakuReceiveCount;
            C1591370rPA.LIZJ(pSRoomStatValueNode);
            if (iMessage instanceof IDanmakuRichTextMessage) {
                if (((IRichTextMessage) iMessage).getSelfFakeRichContent() != null) {
                    LJJJJLI((IDanmakuRichTextMessage) iMessage);
                    return;
                }
                IDanmakuRichTextMessage iDanmakuRichTextMessage = (IDanmakuRichTextMessage) iMessage;
                if (iDanmakuRichTextMessage.getRichTextContent() != null) {
                    if (((InterfaceC1598010rZs) getViewInterface()).getRoom() == null) {
                        return;
                    }
                    LJJJJLI(iDanmakuRichTextMessage);
                    return;
                }
            }
            if ((iMessage instanceof IBaseLiveMessage) && (iBaseLiveMessage = (IBaseLiveMessage) iMessage) != null) {
                if (Intrinsics.areEqual(iBaseLiveMessage.getMessageMethod(), "WebcastPrivilegeScreenChatMessage")) {
                    IPrivilegeScreenChatMessage iPrivilegeScreenChatMessage = (IPrivilegeScreenChatMessage) iBaseLiveMessage;
                    if (!TextUtils.isEmpty(iPrivilegeScreenChatMessage.getContent())) {
                        iPrivilegeScreenChatMessage.setDanmakuReceiveTime(jCurrentTimeMillis);
                        LIZ(new C1598160ra7(iPrivilegeScreenChatMessage));
                        C1591370rPA.LIZJ(PSRoomStatValueNode.PaidDanmakuReceiveCount);
                    }
                    DanmakuMonitor.LIZLLL(1, Long.valueOf(iPrivilegeScreenChatMessage.getMessageId()));
                    return;
                }
                if (!Intrinsics.areEqual(iBaseLiveMessage.getMessageMethod(), "WebcastScreenChatMessage")) {
                    return;
                }
                IScreenMessage iScreenMessage = (IScreenMessage) iMessage;
                if (TextUtils.isEmpty(iScreenMessage.getChatContent())) {
                    return;
                }
                if (iScreenMessage.isOfficialDanmaku()) {
                    InterfaceC1594020rTR.LLLII.getClass();
                    InterfaceC1594020rTR interfaceC1594020rTRLIZ = C1577500r2n.LIZ(iScreenMessage);
                    if (interfaceC1594020rTRLIZ == null || TextUtils.isEmpty(interfaceC1594020rTRLIZ.getChatContent())) {
                        return;
                    }
                    if (((InterfaceC1598010rZs) getViewInterface()).y2() && !interfaceC1594020rTRLIZ.LIZIZ()) {
                        return;
                    }
                    PSRoomStatValueNode pSRoomStatValueNode2 = PSRoomStatValueNode.PortraitDanmakuShowCount;
                    C1591370rPA.LIZJ(pSRoomStatValueNode2);
                    boolean zLIZIZ = interfaceC1594020rTRLIZ.LIZIZ();
                    if (interfaceC1594020rTRLIZ.isSelfSendFake()) {
                        if (!zLIZIZ) {
                            return;
                        }
                        this.l.LIZ(new C1594050rTU(interfaceC1594020rTRLIZ));
                        C1591370rPA.LIZJ(pSRoomStatValueNode2);
                        return;
                    }
                    if (!zLIZIZ) {
                        return;
                    }
                    this.l.LIZ(new C1594050rTU(interfaceC1594020rTRLIZ));
                    C1591370rPA.LIZJ(pSRoomStatValueNode);
                    return;
                }
                iScreenMessage.setDanmakuReceiveTime(jCurrentTimeMillis);
                LIZ(new C1598170ra8(iScreenMessage));
            }
        }
    }
}
