package com.bytedance.android.livesdk.ktvimpl.ktvcomponent.audience;

import X.C0AYX;
import X.C0CCE;
import X.C0PR3;
import X.C0PWP;
import X.C12M5;
import X.C1637570sbg;
import X.C183P;
import X.C183Q;
import X.C268680AYd;
import X.C269730Aau;
import X.C269750Aaw;
import X.C271180AdF;
import X.C307640Bux;
import X.C309360Bxj;
import X.C309490Bxw;
import X.C650330PWa;
import X.C945080aal;
import X.InterfaceC1162704Zy;
import X.InterfaceC1616790s4A;
import X.InterfaceC1702406ep;
import X.InterfaceC269770Aay;
import Y.AConsumerS93S0100000_5;
import Y.AObjectS145S0100000_5;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelProvider;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.liveinteract.linkpanel.util.LinkPanelUtilKt;
import com.bytedance.android.live.network.LiveClient;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.ktvapi.AbsKtvControlWidget;
import com.bytedance.android.livesdk.ktvimpl.base.KtvContext;
import com.bytedance.android.livesdk.ktvimpl.base.KtvCoreController;
import com.bytedance.android.livesdk.ktvimpl.ktvcomponent.api.KtvComponentApi;
import com.bytedance.android.livesdk.ktvimpl.ktvcomponent.dialog.common.setting.KSongSettingViewModel;
import com.bytedance.android.livesdk.ktvimpl.ktvcomponent.model.KtvComponentSetting;
import com.bytedance.android.livesdk.ktvimpl.ktvcomponent.ui.KtvComponentUIWidget;
import com.bytedance.android.livesdk.ktvimpl.multichorus.MultiChorusWidget;
import com.bytedance.android.livesdk.link.model.ILinkerDetail;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.ugc.live.sdk.message.interfaces.IMessageManager;
import com.ss.ugc.live.sdk.message.interfaces.OnMessageListener;
import io.reactivex.Observable;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.subjects.BehaviorSubject;
import io.reactivex.subjects.PublishSubject;
import java.util.List;
import kotlin.Pair;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS357S0000000_5;
import kotlin.jvm.internal.ALambdaS34S0100100_5;
import kotlin.jvm.internal.ALambdaS889S0100000_5;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;

/* loaded from: classes51.dex */
public final class KtvComponentAudienceLogicWidget extends C0PR3 implements OnMessageListener {
    public final InterfaceC269770Aay d;
    public boolean e;
    public final IRoom f;
    public C650330PWa g;
    public KtvComponentUIWidget h;
    public boolean i;
    public MultiChorusWidget j;
    public final CompositeDisposable k;
    public long l;

    @Override // X.C0PR3, com.bytedance.android.livesdk.chatroom.widget.MiddlewareRoomWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class OpenSource {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ OpenSource[] $VALUES;
        public static final OpenSource AUTO;
        public static final OpenSource CHORUS;
        public static final OpenSource NORMAL;
        public static final OpenSource UNKNOW;
        public final int value;

        public static EnumEntries<OpenSource> getEntries() {
            return $ENTRIES;
        }

        public final int getValue() {
            return this.value;
        }

        public static OpenSource[] values() {
            return (OpenSource[]) $VALUES.clone();
        }

        static {
            OpenSource openSource = new OpenSource("UNKNOW", 0, 0);
            UNKNOW = openSource;
            OpenSource openSource2 = new OpenSource("NORMAL", 1, 1);
            NORMAL = openSource2;
            OpenSource openSource3 = new OpenSource("AUTO", 2, 2);
            AUTO = openSource3;
            OpenSource openSource4 = new OpenSource("CHORUS", 3, 3);
            CHORUS = openSource4;
            OpenSource[] openSourceArr = {openSource, openSource2, openSource3, openSource4};
            $VALUES = openSourceArr;
            $ENTRIES = EnumEntriesKt.enumEntries(openSourceArr);
        }

        public static OpenSource valueOf(String str) {
            return (OpenSource) Enum.valueOf(OpenSource.class, str);
        }

        public OpenSource(String str, int i, int i2) {
            this.value = i2;
        }
    }

    public final String getSource() {
        Integer value;
        InterfaceC1162704Zy<Integer> interfaceC1162704ZyGl1;
        C650330PWa c650330PWa = this.g;
        if (c650330PWa != null && (interfaceC1162704ZyGl1 = c650330PWa.gl1()) != null) {
            value = interfaceC1162704ZyGl1.getValue();
        } else {
            value = null;
        }
        int value2 = OpenSource.AUTO.getValue();
        if (value != null && value.intValue() == value2) {
            return "auto";
        }
        int value3 = OpenSource.CHORUS.getValue();
        if (value == null || value.intValue() != value3) {
            return null;
        }
        return "pk_chorus";
    }

    @Override // X.C0PR3, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onDestroy() {
        InterfaceC1162704Zy<Integer> interfaceC1162704ZyGl1;
        InterfaceC1162704Zy<Integer> interfaceC1162704ZyDl1;
        Integer value;
        String functionType2BeforeReset = ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).getFunctionType2BeforeReset();
        C650330PWa c650330PWa = this.g;
        if (c650330PWa != null && (interfaceC1162704ZyDl1 = c650330PWa.dl1()) != null && (value = interfaceC1162704ZyDl1.getValue()) != null && value.intValue() == 1) {
            C271180AdF.LJII(16, (System.currentTimeMillis() - this.l) / 1000, functionType2BeforeReset, functionType2BeforeReset, getSource());
        }
        C650330PWa c650330PWa2 = this.g;
        if (c650330PWa2 != null && (interfaceC1162704ZyGl1 = c650330PWa2.gl1()) != null) {
            interfaceC1162704ZyGl1.setValue(null);
        }
        super.onDestroy();
        IMessageManager iMessageManager = (IMessageManager) this.dataCenter.get("data_message_manager", (String) null);
        if (iMessageManager != null) {
            iMessageManager.removeMessageListener(this);
        }
        this.k.dispose();
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onCreate() {
        boolean zContains;
        boolean zContains2;
        boolean zContains3;
        boolean zContains4;
        C0CCE value;
        BehaviorSubject behaviorSubjectLJJIIJ;
        Disposable disposableSubscribe;
        List<Long> playModes;
        List<Long> playModes2;
        List<Long> playModes3;
        List<Long> playModes4;
        ILinkerDetail linkerDetail;
        List<Long> playModes5;
        MutableLiveData mutableLiveDataLIZIZ;
        InterfaceC1616790s4A<C269750Aaw> interfaceC1616790s4AMl1;
        PublishSubject publishSubjectOnEvent;
        Disposable disposableSubscribe2;
        super.onCreate();
        Pair pairLIZ = C183P.LIZ(KtvComponentAudienceLogicWidget$initDataContext$pair$1.INSTANCE);
        C650330PWa c650330PWa = (C650330PWa) pairLIZ.getFirst();
        this.k.add((Disposable) pairLIZ.getSecond());
        C183Q.LIZ(C650330PWa.class, c650330PWa);
        this.g = c650330PWa;
        InterfaceC1162704Zy<C0AYX> interfaceC1162704ZyBl1 = c650330PWa.bl1();
        if (interfaceC1162704ZyBl1 != null) {
            interfaceC1162704ZyBl1.setValue(new ViewModelProvider(this).get(KSongSettingViewModel.class));
        }
        C650330PWa.n.getClass();
        MutableLiveData mutableLiveDataLIZIZ2 = C268680AYd.LIZIZ();
        if (mutableLiveDataLIZIZ2 != null) {
            C307640Bux.LIZ(mutableLiveDataLIZIZ2, this, new PropertyReference1Impl() { // from class: com.bytedance.android.livesdk.ktvimpl.ktvcomponent.audience.KtvComponentAudienceLogicWidget$initDataContext$1
                @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
                public Object get(Object obj) {
                    return Boolean.valueOf(((C269730Aau) obj).LIZ);
                }
            }, new Observer() { // from class: X.0AYS
                @Override // androidx.lifecycle.Observer
                public final void onChanged(Object obj) {
                    InterfaceC1162704Zy<Boolean> interfaceC1162704ZyJl1;
                    if (obj != null) {
                        C650330PWa.n.getClass();
                        C650330PWa c650330PWaLIZ = C268680AYd.LIZ();
                        if (c650330PWaLIZ != null && (interfaceC1162704ZyJl1 = c650330PWaLIZ.jl1()) != null) {
                            interfaceC1162704ZyJl1.setValue(obj);
                        }
                    }
                }
            });
        }
        MutableLiveData mutableLiveDataLIZIZ3 = C268680AYd.LIZIZ();
        if (mutableLiveDataLIZIZ3 != null) {
            C307640Bux.LIZ(mutableLiveDataLIZIZ3, this, new PropertyReference1Impl() { // from class: com.bytedance.android.livesdk.ktvimpl.ktvcomponent.audience.KtvComponentAudienceLogicWidget$initDataContext$3
                @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
                public Object get(Object obj) {
                    return Boolean.valueOf(((C269730Aau) obj).LIZLLL);
                }
            }, new AObjectS145S0100000_5(this, 16));
        }
        IMessageManager iMessageManager = (IMessageManager) this.dataCenter.get("data_message_manager", (String) null);
        if (iMessageManager != null) {
            iMessageManager.addMessageListener(MessageType.KTV_MESSAGE.getIntType(), this);
        }
        IMessageManager iMessageManager2 = (IMessageManager) this.dataCenter.get("data_message_manager", (String) null);
        if (iMessageManager2 != null) {
            iMessageManager2.addMessageListener(MessageType.CHORUS_MESSAGE.getIntType(), this);
        }
        KtvContext.L1.getClass();
        KtvContext ktvContextLJI = C0PWP.LJI();
        if (ktvContextLJI != null && (interfaceC1616790s4AMl1 = ktvContextLJI.ml1()) != null && (publishSubjectOnEvent = interfaceC1616790s4AMl1.onEvent()) != null && (disposableSubscribe2 = publishSubjectOnEvent.subscribe(new AConsumerS93S0100000_5((Function1) new ALambdaS889S0100000_5(this, 166), 36))) != null) {
            RxUtilKt.LIZIZ(disposableSubscribe2, this.k);
        }
        MultiChorusWidget multiChorusWidget = new MultiChorusWidget();
        this.j = multiChorusWidget;
        InterfaceC269770Aay interfaceC269770Aay = this.d;
        AbsKtvControlWidget.WidgetType widgetType = AbsKtvControlWidget.WidgetType.MULTI_CHORUS;
        Intrinsics.checkNotNull(multiChorusWidget);
        interfaceC269770Aay.LIZ(widgetType, multiChorusWidget);
        MultiChorusWidget multiChorusWidget2 = this.j;
        Intrinsics.checkNotNull(multiChorusWidget2);
        multiChorusWidget2.Lg(this, new AObjectS145S0100000_5(this, 17));
        ILinkerDetail linkerDetail2 = this.f.getLinkerDetail();
        boolean z = false;
        if (linkerDetail2 != null && linkerDetail2.getUiLayout() == 63 && (linkerDetail = this.f.getLinkerDetail()) != null && (playModes5 = linkerDetail.getPlayModes()) != null && playModes5.contains(36L) && (mutableLiveDataLIZIZ = C268680AYd.LIZIZ()) != null) {
            C307640Bux.LIZIZ(mutableLiveDataLIZIZ, AFLambdaS357S0000000_5.get$arr$(96));
        }
        ILinkerDetail linkerDetail3 = this.f.getLinkerDetail();
        if (linkerDetail3 != null && (playModes4 = linkerDetail3.getPlayModes()) != null) {
            zContains = playModes4.contains(21L);
        } else {
            zContains = false;
        }
        ILinkerDetail linkerDetail4 = this.f.getLinkerDetail();
        if (linkerDetail4 != null && (playModes3 = linkerDetail4.getPlayModes()) != null) {
            zContains2 = playModes3.contains(10L);
        } else {
            zContains2 = false;
        }
        ILinkerDetail linkerDetail5 = this.f.getLinkerDetail();
        if (linkerDetail5 != null && (playModes2 = linkerDetail5.getPlayModes()) != null) {
            zContains3 = playModes2.contains(8L);
        } else {
            zContains3 = false;
        }
        ILinkerDetail linkerDetail6 = this.f.getLinkerDetail();
        if (linkerDetail6 != null && (playModes = linkerDetail6.getPlayModes()) != null) {
            zContains4 = playModes.contains(9L);
        } else {
            zContains4 = false;
        }
        if ((zContains || zContains2 || zContains3 || zContains4) && LinkPanelUtilKt.LIZJ() != 9) {
            z = true;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("KtvComponentAudienceLogicWidget:getSettingIfNeed, isComponentOpen=");
        sb.append(z);
        ALogger.w("KtvComponent_MergeMode", StringBuilderCache.release(sb));
        if (z) {
            if (this.e) {
                ALogger.i("KtvComponentAudienceLogicWidget", "is fetching ktv component setting");
            } else {
                this.e = true;
                long jCurrentTimeMillis = System.currentTimeMillis();
                CompositeDisposable compositeDisposable = this.k;
                Observable<C12M5<KtvComponentSetting>> audienceSingEnableSetting = ((KtvComponentApi) LiveClient.get().getService(KtvComponentApi.class)).getAudienceSingEnableSetting(this.f.getRoomId());
                C1637570sbg c1637570sbg = RxUtil.LIZ;
                compositeDisposable.add(audienceSingEnableSetting.compose(new C945080aal()).subscribe(new AConsumerS93S0100000_5((Function1) new ALambdaS34S0100100_5(this, jCurrentTimeMillis, 77), 36), new AConsumerS93S0100000_5((Function1) new ALambdaS34S0100100_5(this, jCurrentTimeMillis, 78), 36)));
            }
        }
        InterfaceC1702406ep<C0CCE> interfaceC1702406epLLIIZ = C309360Bxj.LJFF().LLIIZ();
        if (interfaceC1702406epLLIIZ != null && (value = interfaceC1702406epLLIIZ.getValue()) != null && (behaviorSubjectLJJIIJ = value.LJJIIJ()) != null && (disposableSubscribe = behaviorSubjectLJJIIJ.subscribe(new AConsumerS93S0100000_5((Function1) AFLambdaS357S0000000_5.get$arr$(98), 36), new AConsumerS93S0100000_5((Function1) AFLambdaS357S0000000_5.get$arr$(99), 36))) != null) {
            RxUtilKt.LIZIZ(disposableSubscribe, this.k);
        }
        MutableLiveData mutableLiveDataLIZIZ4 = C268680AYd.LIZIZ();
        if (mutableLiveDataLIZIZ4 != null) {
            C307640Bux.LIZ(mutableLiveDataLIZIZ4, this, new PropertyReference1Impl() { // from class: com.bytedance.android.livesdk.ktvimpl.ktvcomponent.audience.KtvComponentAudienceLogicWidget.onCreate.3
                @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
                public Object get(Object obj) {
                    return Boolean.valueOf(((C269730Aau) obj).LJ);
                }
            }, new AObjectS145S0100000_5(this, 15));
        }
    }

    public KtvComponentAudienceLogicWidget(InterfaceC269770Aay loader) {
        Intrinsics.checkNotNullParameter(loader, "loader");
        this.d = loader;
        this.f = C309490Bxw.LIZJ();
        this.k = new CompositeDisposable();
    }

    public final void Kg(String str) {
        KtvCoreController value;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("unloadComponentUIWidget, source=");
        sb.append(str);
        ALogger.i("KtvComponentAudienceLogicWidget", StringBuilderCache.release(sb));
        boolean zAreEqual = Intrinsics.areEqual(str, "open_video_chorus");
        this.i = zAreEqual;
        if (zAreEqual) {
            KtvContext.L1.getClass();
            InterfaceC1162704Zy<KtvCoreController> interfaceC1162704ZyNl1 = C0PWP.LJI().nl1();
            if (interfaceC1162704ZyNl1 != null && (value = interfaceC1162704ZyNl1.getValue()) != null) {
                value.LJIJJ();
                value.LJIIJJI();
                value.LJIIIZ();
            }
            InterfaceC1162704Zy<KtvCoreController> interfaceC1162704ZyNl12 = C0PWP.LJI().nl1();
            if (interfaceC1162704ZyNl12 != null) {
                interfaceC1162704ZyNl12.setValue(null);
            }
        }
        KtvComponentUIWidget ktvComponentUIWidget = this.h;
        if (ktvComponentUIWidget != null) {
            this.d.LLILLIZIL(ktvComponentUIWidget);
        }
        this.h = null;
    }

    /* JADX WARN: Removed duplicated region for block: B:134:0x020e  */
    @Override // com.ss.ugc.live.sdk.message.interfaces.OnMessageListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onMessage(com.ss.ugc.live.sdk.message.data.IMessage r15) {
        /*
            Method dump skipped, instructions count: 614
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.ktvimpl.ktvcomponent.audience.KtvComponentAudienceLogicWidget.onMessage(com.ss.ugc.live.sdk.message.data.IMessage):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:37:0x009d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void Jg(com.bytedance.android.livesdk.ktvimpl.ktvcomponent.audience.KtvComponentAudienceLogicWidget r6, java.lang.Boolean r7) {
        /*
            r3 = 1
            java.lang.Integer r2 = java.lang.Integer.valueOf(r3)
            X.0PWa r0 = r6.g
            if (r0 == 0) goto L12
            X.04Zy r0 = r0.dl1()
            if (r0 == 0) goto L12
            r0.setValue(r2)
        L12:
            X.0PWP r1 = com.bytedance.android.livesdk.ktvimpl.base.KtvContext.L1
            r1.getClass()
            com.bytedance.android.livesdk.ktvimpl.base.KtvContext r0 = X.C0PWP.LJI()
            if (r0 == 0) goto L26
            X.04Zt r0 = r0.ll1()
            if (r0 == 0) goto L26
            r0.setValue(r2)
        L26:
            r1.getClass()
            X.C0PWP.LIZ(r3)
            X.0AYd r0 = X.C650330PWa.n
            r0.getClass()
            androidx.lifecycle.MutableLiveData r0 = X.C268680AYd.LIZIZ()
            if (r0 == 0) goto L4b
            java.lang.Object r0 = r0.getValue()
            X.0Aau r0 = (X.C269730Aau) r0
            if (r0 == 0) goto L4b
            boolean r0 = r0.LJ
            if (r0 != r3) goto L4b
            java.lang.String r1 = "KtvComponentAudienceLogicWidget"
            java.lang.String r0 = "openComponentSuccess, isOpenVideoChorus = true return"
            com.bytedance.android.live.core.log.ALogger.i(r1, r0)
            return
        L4b:
            com.bytedance.android.livesdk.ktvimpl.ktvcomponent.ui.KtvComponentUIWidget r0 = r6.h
            if (r0 != 0) goto L6e
            com.bytedance.android.livesdk.ktvimpl.ktvcomponent.ui.KtvComponentUIWidget r5 = new com.bytedance.android.livesdk.ktvimpl.ktvcomponent.ui.KtvComponentUIWidget
            java.lang.String r4 = r6.getSource()
            kotlin.jvm.internal.ALambdaS530S0200000_5 r2 = new kotlin.jvm.internal.ALambdaS530S0200000_5
            r0 = 4
            r2.<init>(r6, r7, r0)
            kotlin.jvm.internal.ALambdaS889S0100000_5 r1 = new kotlin.jvm.internal.ALambdaS889S0100000_5
            r0 = 167(0xa7, float:2.34E-43)
            r1.<init>(r6, r0)
            r5.<init>(r1, r4, r2)
            r6.h = r5
            X.0Aay r1 = r6.d
            com.bytedance.android.livesdk.ktvapi.AbsKtvControlWidget$WidgetType r0 = com.bytedance.android.livesdk.ktvapi.AbsKtvControlWidget.WidgetType.KTV_COMPONENT_V2_UI_WIDGET
            r1.LIZ(r0, r5)
        L6e:
            long r0 = java.lang.System.currentTimeMillis()
            r6.l = r0
            X.0PWa r0 = r6.g
            if (r0 == 0) goto L9d
            X.04Zy r0 = r0.gl1()
            if (r0 == 0) goto L9d
            java.lang.Object r2 = r0.getValue()
            java.lang.Integer r2 = (java.lang.Integer) r2
            com.bytedance.android.livesdk.ktvimpl.ktvcomponent.audience.KtvComponentAudienceLogicWidget$OpenSource r0 = com.bytedance.android.livesdk.ktvimpl.ktvcomponent.audience.KtvComponentAudienceLogicWidget.OpenSource.AUTO
            int r1 = r0.getValue()
            if (r2 == 0) goto L9d
            int r0 = r2.intValue()
            if (r0 != r1) goto L9d
        L92:
            r1 = 0
            if (r3 == 0) goto L9b
            java.lang.String r0 = "auto"
        L97:
            X.C271180AdF.LJI(r1, r1, r0)
            return
        L9b:
            r0 = r1
            goto L97
        L9d:
            r3 = 0
            goto L92
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.ktvimpl.ktvcomponent.audience.KtvComponentAudienceLogicWidget.Jg(com.bytedance.android.livesdk.ktvimpl.ktvcomponent.audience.KtvComponentAudienceLogicWidget, java.lang.Boolean):void");
    }
}
