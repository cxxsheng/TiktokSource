package com.bytedance.android.format.live.rips.interaction.edit.tools;

import X.AbstractC1443570nYm;
import X.C2277531DyW;
import X.C2277551DyY;
import X.C2277561DyZ;
import X.C2277581Dyb;
import X.C2277641Dyh;
import X.C2277931DzA;
import X.C969800bEd;
import X.InterfaceC1162704Zy;
import Y.AConsumerS136S0100000_49;
import com.bytedance.android.format.live.rips.api.IFormatLiveConvContentPlayerApi;
import com.bytedance.android.format.live.rips.api.IFormatLiveEditToolsApi;
import com.bytedance.android.format.live.rips.api.IFormatLiveMusicPanelApi;
import com.bytedance.android.format.live.rips.servicelogic.FormatLiveLogServiceLogic;
import com.bytedance.android.format.live.rips.servicelogic.FormatLiveServiceLogic;
import com.bytedance.android.format.model.FormatLivePlayInfo;
import com.bytedance.android.format.model.SingleSong;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.rips.BasicRipsLogic;
import com.ss.android.ugc.aweme.rips.InjectionAware;
import io.reactivex.Observable;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS408S0000000_49;
import kotlin.jvm.internal.ALambdaS521S0200000_49;
import kotlin.jvm.internal.ALambdaS933S0100000_49;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;

/* loaded from: classes46.dex */
public final class FormatLiveEditToolsLogic extends BasicRipsLogic<C969800bEd> implements IFormatLiveEditToolsApi {
    public static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    public static final C2277531DyW Companion;
    public final CompositeDisposable cd;
    public final ReadOnlyProperty liveServiceLogic$delegate;
    public final ReadOnlyProperty logServiceLogic$delegate;
    public C2277641Dyh mBackupBgImageVideoItem;
    public final List<C2277641Dyh> mCurrentBgImageVideoList;
    public final ReadOnlyProperty musicPanelService$delegate;
    public final ReadOnlyProperty playerService$delegate;

    @Override // com.bytedance.android.format.live.rips.api.IFormatLiveEditToolsApi
    public C2277641Dyh getBackupBgImageVideoItem() {
        return this.mBackupBgImageVideoItem;
    }

    @Override // com.bytedance.android.format.live.rips.api.IFormatLiveEditToolsApi
    public List<C2277641Dyh> getCurrentBgImageVideoList() {
        return this.mCurrentBgImageVideoList;
    }

    private final FormatLiveLogServiceLogic getLogServiceLogic() {
        return (FormatLiveLogServiceLogic) this.logServiceLogic$delegate.getValue(this, $$delegatedProperties[3]);
    }

    private final IFormatLiveConvContentPlayerApi getPlayerService() {
        return (IFormatLiveConvContentPlayerApi) this.playerService$delegate.getValue(this, $$delegatedProperties[1]);
    }

    public final FormatLiveServiceLogic getLiveServiceLogic() {
        return (FormatLiveServiceLogic) this.liveServiceLogic$delegate.getValue(this, $$delegatedProperties[2]);
    }

    public final IFormatLiveMusicPanelApi getMusicPanelService() {
        return (IFormatLiveMusicPanelApi) this.musicPanelService$delegate.getValue(this, $$delegatedProperties[0]);
    }

    @Override // com.ss.android.ugc.aweme.rips.BasicRipsLogic
    public void onDestroy() {
        super.onDestroy();
        this.cd.clear();
    }

    public final void openMusicPanel() {
        IFormatLiveMusicPanelApi musicPanelService = getMusicPanelService();
        if (musicPanelService != null) {
            musicPanelService.openMusicPanel();
        }
    }

    /* JADX WARN: Type inference failed for: r0v8, types: [X.1DyW] */
    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(FormatLiveEditToolsLogic.class, "musicPanelService", "getMusicPanelService()Lcom/bytedance/android/format/live/rips/api/IFormatLiveMusicPanelApi;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(FormatLiveEditToolsLogic.class, "playerService", "getPlayerService()Lcom/bytedance/android/format/live/rips/api/IFormatLiveConvContentPlayerApi;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(FormatLiveEditToolsLogic.class, "liveServiceLogic", "getLiveServiceLogic()Lcom/bytedance/android/format/live/rips/servicelogic/FormatLiveServiceLogic;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(FormatLiveEditToolsLogic.class, "logServiceLogic", "getLogServiceLogic()Lcom/bytedance/android/format/live/rips/servicelogic/FormatLiveLogServiceLogic;", 0);
        Reflection.property1(propertyReference1Impl4);
        $$delegatedProperties = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4};
        Companion = new Object() { // from class: X.1DyW
        };
    }

    @Override // com.ss.android.ugc.aweme.rips.BasicRipsLogic, X.InterfaceC1738350vEE
    public void onCreate() {
        C2277931DzA c2277931DzA;
        InterfaceC1162704Zy<C2277641Dyh> interfaceC1162704ZyFl1;
        Observable<AbstractC1443570nYm<C2277641Dyh>> observableOnValueChanged;
        Disposable disposableSubscribe;
        C2277931DzA c2277931DzA2;
        InterfaceC1162704Zy<C2277641Dyh> interfaceC1162704ZyFl12;
        C2277641Dyh value;
        super.onCreate();
        FormatLiveServiceLogic liveServiceLogic = getLiveServiceLogic();
        if (liveServiceLogic != null && (c2277931DzA2 = liveServiceLogic.c) != null && (interfaceC1162704ZyFl12 = c2277931DzA2.fl1()) != null && (value = interfaceC1162704ZyFl12.getValue()) != null) {
            changeSelectBgData(value);
        }
        FormatLiveServiceLogic liveServiceLogic2 = getLiveServiceLogic();
        if (liveServiceLogic2 != null && (c2277931DzA = liveServiceLogic2.c) != null && (interfaceC1162704ZyFl1 = c2277931DzA.fl1()) != null && (observableOnValueChanged = interfaceC1162704ZyFl1.onValueChanged()) != null && (disposableSubscribe = observableOnValueChanged.subscribe(new AConsumerS136S0100000_49((Function1) new ALambdaS933S0100000_49(this, 51), 23))) != null) {
            RxUtilKt.LIZIZ(disposableSubscribe, this.cd);
        }
    }

    public void setCurrentBgImageVideoList(List<C2277641Dyh> value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.mCurrentBgImageVideoList.clear();
        this.mCurrentBgImageVideoList.addAll(value);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FormatLiveEditToolsLogic(InjectionAware injectionAware) {
        super(injectionAware);
        Intrinsics.checkNotNullParameter(injectionAware, "injectionAware");
        this.musicPanelService$delegate = getInjectionAware().LJI(this, IFormatLiveMusicPanelApi.class, null);
        this.playerService$delegate = getInjectionAware().LJI(this, IFormatLiveConvContentPlayerApi.class, null);
        this.liveServiceLogic$delegate = getInjectionAware().LJI(this, FormatLiveServiceLogic.class, null);
        this.logServiceLogic$delegate = getInjectionAware().LJI(this, FormatLiveLogServiceLogic.class, null);
        this.mCurrentBgImageVideoList = new ArrayList();
        this.cd = new CompositeDisposable();
    }

    public final void changeSelectBgData(C2277641Dyh c2277641Dyh) {
        String strLIZLLL;
        C2277931DzA c2277931DzA;
        InterfaceC1162704Zy<FormatLivePlayInfo> interfaceC1162704ZyOl1;
        FormatLivePlayInfo value;
        C2277581Dyb interactPlayData;
        C2277551DyY c2277551DyYLIZJ;
        C2277561DyZ c2277561DyZLIZJ;
        C2277641Dyh c2277641DyhLIZ;
        String strLIZLLL2 = null;
        if (c2277641Dyh != null) {
            strLIZLLL = c2277641Dyh.LIZLLL();
        } else {
            strLIZLLL = null;
        }
        FormatLiveServiceLogic liveServiceLogic = getLiveServiceLogic();
        if (liveServiceLogic != null && (c2277931DzA = liveServiceLogic.c) != null && (interfaceC1162704ZyOl1 = c2277931DzA.ol1()) != null && (value = interfaceC1162704ZyOl1.getValue()) != null && (interactPlayData = value.getInteractPlayData()) != null && (c2277551DyYLIZJ = interactPlayData.LIZJ()) != null && (c2277561DyZLIZJ = c2277551DyYLIZJ.LIZJ()) != null && (c2277641DyhLIZ = c2277561DyZLIZJ.LIZ()) != null) {
            strLIZLLL2 = c2277641DyhLIZ.LIZLLL();
        }
        if (!Intrinsics.areEqual(strLIZLLL, strLIZLLL2)) {
            postState(new ALambdaS933S0100000_49(c2277641Dyh, 50));
        } else {
            postState(AFLambdaS408S0000000_49.get$arr$(14));
        }
    }

    public final void checkCurBgm(Function1<? super SingleSong, Unit> callback) {
        FormatLivePlayInfo value;
        Integer numValueOf;
        Long lValueOf;
        C2277931DzA c2277931DzA;
        InterfaceC1162704Zy<C2277641Dyh> interfaceC1162704ZyGl1;
        Observable<AbstractC1443570nYm<C2277641Dyh>> observableOnValueChanged;
        Disposable disposableSubscribe;
        IFormatLiveMusicPanelApi musicPanelService;
        long jLIZJ;
        C2277551DyY c2277551DyYLIZJ;
        C2277641Dyh c2277641DyhLIZ;
        C2277551DyY c2277551DyYLIZJ2;
        C2277641Dyh c2277641DyhLIZ2;
        C2277581Dyb interactPlayData;
        C2277551DyY c2277551DyYLIZJ3;
        C2277641Dyh c2277641DyhLIZ3;
        C2277931DzA c2277931DzA2;
        InterfaceC1162704Zy<FormatLivePlayInfo> interfaceC1162704ZyOl1;
        Intrinsics.checkNotNullParameter(callback, "callback");
        IFormatLiveMusicPanelApi musicPanelService2 = getMusicPanelService();
        if (musicPanelService2 != null) {
            musicPanelService2.changeVolume(0.5f);
        }
        FormatLiveServiceLogic liveServiceLogic = getLiveServiceLogic();
        String strLIZIZ = null;
        if (liveServiceLogic != null && (c2277931DzA2 = liveServiceLogic.c) != null && (interfaceC1162704ZyOl1 = c2277931DzA2.ol1()) != null) {
            value = interfaceC1162704ZyOl1.getValue();
        } else {
            value = null;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("playInfo:");
        if (value != null) {
            numValueOf = Integer.valueOf(value.getTaskType());
        } else {
            numValueOf = null;
        }
        sb.append(numValueOf);
        sb.append(",songid:");
        if (value != null && (interactPlayData = value.getInteractPlayData()) != null && (c2277551DyYLIZJ3 = interactPlayData.LIZJ()) != null && (c2277641DyhLIZ3 = c2277551DyYLIZJ3.LIZ()) != null) {
            lValueOf = Long.valueOf(c2277641DyhLIZ3.LIZJ());
        } else {
            lValueOf = null;
        }
        sb.append(lValueOf);
        ALogger.d("FormatLiveMusicChooseDialog", StringBuilderCache.release(sb));
        if (value != null && value.getTaskType() == 5 && (musicPanelService = getMusicPanelService()) != null) {
            C2277581Dyb interactPlayData2 = value.getInteractPlayData();
            if (interactPlayData2 != null && (c2277551DyYLIZJ2 = interactPlayData2.LIZJ()) != null && (c2277641DyhLIZ2 = c2277551DyYLIZJ2.LIZ()) != null) {
                jLIZJ = c2277641DyhLIZ2.LIZJ();
            } else {
                jLIZJ = 0;
            }
            Long lValueOf2 = Long.valueOf(jLIZJ);
            C2277581Dyb interactPlayData3 = value.getInteractPlayData();
            if (interactPlayData3 != null && (c2277551DyYLIZJ = interactPlayData3.LIZJ()) != null && (c2277641DyhLIZ = c2277551DyYLIZJ.LIZ()) != null) {
                strLIZIZ = c2277641DyhLIZ.LIZIZ();
            }
            musicPanelService.selectMusic(new SingleSong(lValueOf2, null, null, null, null, strLIZIZ));
        }
        FormatLiveServiceLogic liveServiceLogic2 = getLiveServiceLogic();
        if (liveServiceLogic2 != null && (c2277931DzA = liveServiceLogic2.c) != null && (interfaceC1162704ZyGl1 = c2277931DzA.gl1()) != null && (observableOnValueChanged = interfaceC1162704ZyGl1.onValueChanged()) != null && (disposableSubscribe = observableOnValueChanged.subscribe(new AConsumerS136S0100000_49((Function1) new ALambdaS521S0200000_49(this, (FormatLiveEditToolsLogic) callback, (Function1<? super SingleSong, Unit>) 7), 23))) != null) {
            RxUtilKt.LIZIZ(disposableSubscribe, this.cd);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00ed  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00f6 A[PHI: r5
      0x00f6: PHI (r5v1 java.util.ArrayList) = (r5v11 java.util.ArrayList), (r5v12 java.util.ArrayList) binds: [B:26:0x005e, B:28:0x0064] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void openBackgroundPanel(androidx.fragment.app.FragmentManager r7) {
        /*
            r6 = this;
            java.util.List<X.1Dyh> r0 = r6.mCurrentBgImageVideoList
            boolean r0 = r0.isEmpty()
            if (r0 == 0) goto Lb9
            com.bytedance.android.format.live.rips.servicelogic.FormatLiveServiceLogic r0 = r6.getLiveServiceLogic()
            r3 = 0
            if (r0 == 0) goto L5c
            X.1DzA r0 = r0.c
            if (r0 == 0) goto L5c
            X.04Zy r0 = r0.ol1()
            if (r0 == 0) goto L5c
            java.lang.Object r0 = r0.getValue()
            com.bytedance.android.format.model.FormatLivePlayInfo r0 = (com.bytedance.android.format.model.FormatLivePlayInfo) r0
            if (r0 == 0) goto L5c
            X.1Dyb r0 = r0.getInteractPlayData()
            if (r0 == 0) goto L5c
            X.1DyY r2 = r0.LIZJ()
            if (r2 == 0) goto L5d
            X.1DyV r0 = r2.LIZLLL()
            if (r0 == 0) goto L5d
            java.util.List r1 = r0.LIZ()
            if (r1 == 0) goto L5d
            java.util.ArrayList r5 = new java.util.ArrayList
            r0 = 10
            int r0 = kotlin.collections.CollectionsKt.collectionSizeOrDefault(r1, r0)
            r5.<init>(r0)
            java.util.Iterator r1 = r1.iterator()
        L48:
            boolean r0 = r1.hasNext()
            if (r0 == 0) goto L60
            java.lang.Object r0 = r1.next()
            X.1DyZ r0 = (X.C2277561DyZ) r0
            X.1Dyh r0 = r0.LIZ()
            r5.add(r0)
            goto L48
        L5c:
            r2 = r3
        L5d:
            r5 = r3
            if (r2 == 0) goto Lf6
        L60:
            X.1DyZ r0 = r2.LIZJ()
            if (r0 == 0) goto Lf6
            X.1Dyh r4 = r0.LIZ()
        L6a:
            r6.mBackupBgImageVideoItem = r4
            r1 = 0
            r2 = 1
            if (r5 == 0) goto Led
            boolean r0 = r5.isEmpty()
            r0 = r0 ^ 1
            if (r0 != r2) goto Led
        L78:
            java.util.List<X.1Dyh> r0 = r6.mCurrentBgImageVideoList
            r0.addAll(r5)
            com.bytedance.android.format.live.rips.servicelogic.FormatLiveServiceLogic r0 = r6.getLiveServiceLogic()
            if (r0 == 0) goto Leb
            X.1DzA r0 = r0.c
            if (r0 == 0) goto Leb
            X.04Zy r0 = r0.fl1()
            if (r0 == 0) goto Leb
            java.lang.Object r0 = r0.getValue()
            X.1Dyh r0 = (X.C2277641Dyh) r0
            if (r0 == 0) goto Leb
            java.lang.String r1 = r0.LIZLLL()
        L99:
            java.util.List<X.1Dyh> r0 = r6.mCurrentBgImageVideoList
            java.lang.Object r0 = kotlin.collections.CollectionsKt.firstOrNull(r0)
            X.1Dyh r0 = (X.C2277641Dyh) r0
            if (r0 == 0) goto La7
            java.lang.String r3 = r0.LIZLLL()
        La7:
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r3)
            if (r0 == 0) goto Lb9
            java.util.List<X.1Dyh> r0 = r6.mCurrentBgImageVideoList
            java.lang.Object r0 = kotlin.collections.CollectionsKt.firstOrNull(r0)
            X.1Dyh r0 = (X.C2277641Dyh) r0
            if (r0 == 0) goto Lb9
            r0.LJIIIIZZ = r2
        Lb9:
            if (r7 == 0) goto Lea
            X.1DyX r1 = com.bytedance.android.format.live.preview.background.FormatLivePreviewBgEditDialog.Companion
            android.os.Bundle r0 = new android.os.Bundle
            r0.<init>()
            r1.getClass()
            com.bytedance.android.format.live.preview.background.FormatLivePreviewBgEditDialog r1 = new com.bytedance.android.format.live.preview.background.FormatLivePreviewBgEditDialog
            r1.<init>()
            r1.setArguments(r0)
            com.bytedance.android.format.live.rips.servicelogic.FormatLiveServiceLogic r0 = r6.getLiveServiceLogic()
            r1.setFormatLiveServiceLogic(r0)
            com.bytedance.android.format.live.rips.servicelogic.FormatLiveLogServiceLogic r0 = r6.getLogServiceLogic()
            r1.setLoggerServiceLogic(r0)
            com.bytedance.android.format.live.rips.api.IFormatLiveConvContentPlayerApi r0 = r6.getPlayerService()
            r1.setPlayerService(r0)
            r1.setEditToolsApi(r6)
            java.lang.String r0 = "FormatLivePreviewBgEditDialog"
            r1.show(r7, r0)
        Lea:
            return
        Leb:
            r1 = r3
            goto L99
        Led:
            X.1Dyh[] r0 = new X.C2277641Dyh[r2]
            r0[r1] = r4
            java.util.List r5 = kotlin.collections.CollectionsKt.mutableListOf(r0)
            goto L78
        Lf6:
            r4 = r3
            goto L6a
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.format.live.rips.interaction.edit.tools.FormatLiveEditToolsLogic.openBackgroundPanel(androidx.fragment.app.FragmentManager):void");
    }
}
