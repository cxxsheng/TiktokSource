package com.bytedance.android.livesdk.gift.platform.core;

import X.AbstractC1639740sfB;
import X.C0ZNY;
import X.C1486800ogV;
import X.C1593260rSD;
import X.C15979067i;
import X.C1634930sXQ;
import X.C1638160scd;
import X.C1638910sdq;
import X.C1639090se8;
import X.C1640490sgO;
import X.C1640570sgW;
import X.C1640580sgX;
import X.C1640780sgr;
import X.C1640980shB;
import X.C1641780siT;
import X.C1641790siU;
import X.C1641980sin;
import X.C1643510slG;
import X.C1643770slg;
import X.C1644030sm6;
import X.C1644670sn8;
import X.C1645650soi;
import X.C1646440spz;
import X.C1646450sq0;
import X.C1647600srr;
import X.C1647850ssG;
import X.C1650630swk;
import X.C2354571GzU;
import X.C406200FpX;
import X.C658270Pl8;
import X.InterfaceC1530005s7;
import X.InterfaceC1593270rSE;
import X.InterfaceC15960066p;
import X.InterfaceC15980067j;
import X.InterfaceC1605870rmY;
import X.InterfaceC1639920sfT;
import X.InterfaceC1640520sgR;
import X.InterfaceC1640540sgT;
import X.InterfaceC1641350shm;
import X.InterfaceC1642330sjM;
import X.InterfaceC1644040sm7;
import Y.AConsumerS119S0100000_32;
import Y.ARunnableS368S0100000_32;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.gift.IGiftService;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.repo.GiftListCacheRepo;
import com.bytedance.android.livesdk.gift.platform.business.effect.CommonPlayerControllerManager;
import com.bytedance.android.livesdk.gift.platform.business.effect.giftview.VideoGiftView;
import com.bytedance.android.livesdk.gift.platform.business.effect.widget.BaseVideoGiftWidget;
import com.bytedance.android.livesdk.gift.platform.business.tray.GiftTrayWidget;
import com.bytedance.android.livesdk.gift.platform.core.manager.GiftEffectManager;
import com.bytedance.android.livesdk.gift.platform.core.manager.GiftManagerKt;
import com.bytedance.android.livesdk.gift.platform.core.scope.GiftScope;
import com.bytedance.android.livesdk.gift.platform.core.scope.service.AssetsService;
import com.bytedance.android.livesdk.gift.platform.core.scope.service.GiftDataStorageService;
import com.bytedance.android.livesdk.gift.platform.core.utils.GiftUtilsKt;
import com.bytedance.android.livesdk.revenue.monitor.EventModule;
import com.bytedance.android.livesdk.revenue.toolbar.RevToolbarButton;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.scope.ScopeManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.KVData;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS330S0000000_32;
import kotlin.jvm.internal.ALambdaS505S0200000_32;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.json.JSONException;
import t.TimonTransmit;

/* loaded from: classes27.dex */
public final class GiftWidgetKt extends AbstractC1639740sfB implements Observer<KVData>, InterfaceC15960066p, InterfaceC1593270rSE {
    public final GiftScope b;
    public final int c;
    public IRoom e;
    public C1640580sgX f;
    public BaseVideoGiftWidget g;
    public InterfaceC1640540sgT h;
    public GiftTrayWidget i;
    public C1634930sXQ j;
    public Disposable l;

    /* renamed from: m, reason: collision with root package name */
    public Disposable f6543m;
    public int n;
    public int o;
    public long p;
    public long q;
    public boolean r;
    public boolean s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f6544t;
    public Boolean d = Boolean.FALSE;
    public final CompositeDisposable k = new CompositeDisposable();
    public final Lazy u = LazyKt__LazyJVMKt.lazy(AFLambdaS330S0000000_32.get$arr$(161));

    @Override // X.InterfaceC1593270rSE
    public final /* synthetic */ String Bc() {
        return C1593260rSD.LIZIZ(this);
    }

    @Override // X.InterfaceC15960066p
    public final GiftWidgetKt LLZLI() {
        return this;
    }

    @Override // X.InterfaceC1593270rSE
    public final /* synthetic */ String Wb() {
        return C1593260rSD.LIZJ(this);
    }

    @Override // com.bytedance.ies.sdk.widgets.Widget
    public final int getLayoutId() {
        return R.layout.__res_0x7f0d438b;
    }

    @Override // X.InterfaceC1593270rSE
    public final String na() {
        return "GiftWidgetKt";
    }

    @Override // X.InterfaceC1593270rSE
    public final /* synthetic */ boolean o7() {
        return C1593260rSD.LIZ();
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onInit(Object[] objArr) {
    }

    @Override // X.AbstractC1639740sfB, com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget
    public final int supportClearScene() {
        return 341;
    }

    @Override // X.InterfaceC1593270rSE
    public final Boolean f5() {
        return this.d;
    }

    @Override // X.InterfaceC1593270rSE
    public final View getContentView() {
        return findViewById(R.id._4e__res_0x7f0ac57d);
    }

    @Override // X.InterfaceC15960066p
    public final GiftTrayWidget z2() {
        if (C1641980sin.LJIIIZ(this.dataCenter)) {
            if (this.i == null) {
                this.i = new GiftTrayWidget();
            }
            return this.i;
        }
        return null;
    }

    public final void Kg() {
        InterfaceC1642330sjM interfaceC1642330sjM;
        String string;
        InterfaceC1642330sjM interfaceC1642330sjM2;
        boolean zIsAnchor = false;
        if (C1646440spz.LJ()) {
            AssetsService assetsService = (AssetsService) C1486800ogV.LIZ(AssetsService.class);
            InterfaceC1605870rmY interfaceC1605870rmYLIZ = C1640490sgO.LIZ();
            if (interfaceC1605870rmYLIZ != null && (interfaceC1642330sjM2 = (InterfaceC1642330sjM) C1486800ogV.LIZLLL(interfaceC1605870rmYLIZ, InterfaceC1642330sjM.class)) != null) {
                zIsAnchor = interfaceC1642330sjM2.isAnchor();
            }
            IRoom iRoom = this.e;
            if (iRoom != null) {
                string = Long.valueOf(iRoom.getRoomId()).toString();
            } else {
                string = null;
            }
            assetsService.LJJIIJZLJL(2, string, "GiftWidgetKt1", zIsAnchor);
            return;
        }
        AssetsService assetsService2 = (AssetsService) C1486800ogV.LIZ(AssetsService.class);
        InterfaceC1605870rmY interfaceC1605870rmYLIZ2 = C1640490sgO.LIZ();
        if (interfaceC1605870rmYLIZ2 != null && (interfaceC1642330sjM = (InterfaceC1642330sjM) C1486800ogV.LIZLLL(interfaceC1605870rmYLIZ2, InterfaceC1642330sjM.class)) != null) {
            zIsAnchor = interfaceC1642330sjM.isAnchor();
        }
        assetsService2.LJJIIZI(2, "GiftWidgetKt2", zIsAnchor);
    }

    public final void Lg() {
        int i;
        String secUid;
        IRoom iRoom = this.e;
        if (iRoom != null) {
            if (((C1640570sgW) C1646450sq0.LJJJLZIJ.getValue(null, C1646450sq0.LIZ[54])).LIZ() && !GiftUtilsKt.LJIJJLI()) {
                i = 13;
            } else {
                i = 2;
            }
            IGiftService iGiftService = (IGiftService) C1486800ogV.LIZ(IGiftService.class);
            long roomId = iRoom.getRoomId();
            boolean zLJII = C1641980sin.LJII();
            IBaseUser owner = iRoom.getOwner();
            if (owner == null || (secUid = owner.getSecUid()) == null) {
                secUid = "";
            }
            iGiftService.syncGiftList(null, roomId, i, zLJII, secUid);
        }
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onUnload() throws JSONException {
        long jCurrentTimeMillis;
        C1640580sgX c1640580sgX = this.f;
        int roomLayout = 0;
        if (c1640580sgX != null) {
            c1640580sgX.F = false;
        }
        InterfaceC1530005s7 interfaceC1530005s7 = this.a;
        if (interfaceC1530005s7 != null) {
            ScopeManager.LIZ.getClass();
            C1647600srr c1647600srr = (C1647600srr) ScopeManager.LJFF(interfaceC1530005s7, C1647600srr.class);
            if (c1647600srr != null) {
                c1647600srr.onStop();
            }
        }
        this.a = null;
        InterfaceC1644040sm7 interfaceC1644040sm7Zt0 = ((InterfaceC1640520sgR) C658270Pl8.LIZ(InterfaceC1640520sgR.class)).zt0();
        this.d = Boolean.FALSE;
        if (GiftUtilsKt.LJJ()) {
            C1644030sm6.LIZJ();
        }
        C1634930sXQ c1634930sXQ = this.j;
        if (c1634930sXQ != null) {
            interfaceC1644040sm7Zt0.LIZLLL(RevToolbarButton.GiftAnimation, c1634930sXQ);
        }
        InterfaceC1641350shm interfaceC1641350shmLIZJ = C1644670sn8.LIZJ(false);
        if (interfaceC1641350shmLIZJ != null) {
            interfaceC1641350shmLIZJ.LIZIZ();
        }
        BaseVideoGiftWidget baseVideoGiftWidget = this.g;
        if (baseVideoGiftWidget != null) {
            baseVideoGiftWidget.Kg();
        }
        if (!this.k.isDisposed()) {
            this.k.dispose();
        }
        DataCenter dataCenter = this.dataCenter;
        if (dataCenter != null) {
            dataCenter.removeObserver(this);
        }
        C1645650soi.LJJ("GiftWidget unLoad", null, null);
        boolean z = GiftEffectManager.LIZ;
        DataCenter dataCenter2 = this.dataCenter;
        Intrinsics.checkNotNullExpressionValue(dataCenter2, "dataCenter");
        WeakReference<DataCenter> weakReference = GiftEffectManager.LIZIZ;
        if (weakReference != null) {
            weakReference.get();
        }
        if (!GiftUtilsKt.LJIIZILJ()) {
            dataCenter2.removeObserver("cmd_gift_effect_is_open", (androidx.lifecycle.Observer) GiftEffectManager.LJI.getValue());
        }
        GiftEffectManager.LJFF.clear();
        GiftEffectManager.LIZIZ = null;
        ((HashMap) GiftManagerKt.LJIIZILJ).clear();
        C1639090se8.LJ.LIZ.LJ();
        CommonPlayerControllerManager value = CommonPlayerControllerManager.LIZIZ.getValue();
        C2354571GzU c2354571GzU = value.LIZ;
        if (c2354571GzU != null) {
            c2354571GzU.release();
        }
        C2354571GzU c2354571GzU2 = value.LIZ;
        if (c2354571GzU2 != null) {
            c2354571GzU2.h = null;
            c2354571GzU2.LIZIZ(null);
        }
        value.LIZ = null;
        boolean z2 = C1641790siU.LIZ;
        IRoom iRoom = this.e;
        if (iRoom != null) {
            roomLayout = iRoom.getRoomLayout();
        }
        long j = this.p;
        long j2 = this.q;
        InterfaceC1642330sjM interfaceC1642330sjMLIZIZ = C1641790siU.LIZIZ();
        if (interfaceC1642330sjMLIZIZ != null) {
            jCurrentTimeMillis = interfaceC1642330sjMLIZIZ.G2();
        } else {
            jCurrentTimeMillis = System.currentTimeMillis();
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("room_type", Integer.valueOf(roomLayout));
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        linkedHashMap2.put("widget_load", Long.valueOf(j));
        linkedHashMap2.put("first_chat", Long.valueOf(j2));
        linkedHashMap2.put("room_duration", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
        String strLIZ = C1640780sgr.LIZ("ttlive_room_load_time_status");
        C1640980shB c1640980shB = new C1640980shB();
        c1640980shB.LIZLLL.LIZ(EventModule.LIVE_GIFT);
        new C406200FpX(c1640980shB.LIZ).LIZIZ(linkedHashMap);
        new C406200FpX(c1640980shB.LIZIZ).LIZIZ(linkedHashMap2);
        InterfaceC1639920sfT interfaceC1639920sfT = (InterfaceC1639920sfT) C658270Pl8.LIZ(InterfaceC1639920sfT.class);
        C1641780siT c1641780siT = c1640980shB.LIZLLL;
        interfaceC1639920sfT.vi(strLIZ, c1641780siT.LIZLLL, c1640980shB.LIZ, c1640980shB.LIZIZ, c1640980shB.LIZJ, c1641780siT.LIZJ);
    }

    @Override // X.InterfaceC1593270rSE
    public final void Xf(Boolean bool) {
        this.d = bool;
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget
    public final void onEnterClear(int i) {
        C1640580sgX c1640580sgX;
        if (i != 1 && i != 4 && i != 16 && i != 64) {
            if (i == 128) {
                C1640580sgX c1640580sgX2 = this.f;
                if (c1640580sgX2 != null) {
                    c1640580sgX2.F = true;
                    return;
                }
                return;
            }
            if (i != 256 || (c1640580sgX = this.f) == null) {
                return;
            }
            c1640580sgX.F = true;
            return;
        }
        View viewFindViewById = findViewById(R.id._4e__res_0x7f0ac57d);
        if (viewFindViewById != null) {
            C1638160scd.LIZLLL(viewFindViewById);
        }
        InterfaceC1530005s7 interfaceC1530005s7 = this.a;
        if (interfaceC1530005s7 == null) {
            return;
        }
        ScopeManager.LIZ.getClass();
        C0ZNY c0zny = (C0ZNY) ScopeManager.LJFF(interfaceC1530005s7, C0ZNY.class);
        if (c0zny == null) {
            return;
        }
        c0zny.a.setValue(Boolean.TRUE);
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget
    public final void onExitClear(int i) {
        C1640580sgX c1640580sgX;
        if (i != 1 && i != 4 && i != 16 && i != 64) {
            if (i == 128) {
                C1640580sgX c1640580sgX2 = this.f;
                if (c1640580sgX2 != null) {
                    c1640580sgX2.F = false;
                    return;
                }
                return;
            }
            if (i != 256 || (c1640580sgX = this.f) == null) {
                return;
            }
            c1640580sgX.F = false;
            return;
        }
        View viewFindViewById = findViewById(R.id._4e__res_0x7f0ac57d);
        if (viewFindViewById != null) {
            C1638160scd.LJ(viewFindViewById);
        }
        InterfaceC1530005s7 interfaceC1530005s7 = this.a;
        if (interfaceC1530005s7 == null) {
            return;
        }
        ScopeManager.LIZ.getClass();
        C0ZNY c0zny = (C0ZNY) ScopeManager.LJFF(interfaceC1530005s7, C0ZNY.class);
        if (c0zny == null) {
            return;
        }
        c0zny.a.setValue(Boolean.FALSE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void Ig(long j) {
        GiftDataStorageService giftDataStorageService;
        Long lValueOf;
        T tLJFF = 0;
        if (!C1643510slG.LIZIZ().LJI()) {
            Long lValueOf2 = Long.valueOf(((C1643770slg) C1486800ogV.LIZ(C1643770slg.class)).b);
            IRoom iRoom = this.e;
            if (iRoom != null) {
                lValueOf = Long.valueOf(iRoom.getRoomId());
            } else {
                lValueOf = null;
            }
            if (Intrinsics.areEqual(lValueOf2, lValueOf)) {
                return;
            }
        }
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        GiftScope giftScopeLIZIZ = C1650630swk.LIZIZ();
        if (giftScopeLIZIZ != null) {
            ScopeManager.LIZ.getClass();
            tLJFF = ScopeManager.LJFF(giftScopeLIZIZ, GiftDataStorageService.class);
        }
        objectRef.element = tLJFF;
        if (this.f6544t && (giftDataStorageService = (GiftDataStorageService) tLJFF) != null && giftDataStorageService.q > 0) {
            return;
        }
        this.o = 1;
        Disposable disposableSubscribe = Observable.timer(j, TimeUnit.MILLISECONDS).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS119S0100000_32((Function1) new ALambdaS505S0200000_32(this, (GiftWidgetKt) objectRef, (Ref.ObjectRef<GiftDataStorageService>) 122), 222));
        this.f6543m = disposableSubscribe;
        CompositeDisposable compositeDisposable = this.k;
        Intrinsics.checkNotNull(disposableSubscribe);
        compositeDisposable.add(disposableSubscribe);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        Pair pair;
        BaseVideoGiftWidget baseVideoGiftWidget;
        C1647850ssG c1647850ssG;
        Disposable disposable;
        Disposable disposable2;
        Boolean bool;
        BaseVideoGiftWidget baseVideoGiftWidget2;
        BaseVideoGiftWidget baseVideoGiftWidget3;
        VideoGiftView videoGiftView;
        ViewGroup viewGroup;
        KVData kvData = (KVData) obj;
        Intrinsics.checkNotNullParameter(kvData, "kvData");
        if (!TextUtils.isEmpty(kvData.getKey())) {
            String key = kvData.getKey();
            long jLJJIJ = 0;
            switch (key.hashCode()) {
                case -1836833765:
                    if (key.equals("cmd_widget_loaded")) {
                        InterfaceC15980067j.LJJLIL.getClass();
                        InterfaceC1642330sjM interfaceC1642330sjM = (InterfaceC1642330sjM) C1486800ogV.LJ(C15979067i.LIZ(), InterfaceC1642330sjM.class);
                        if (interfaceC1642330sjM != null) {
                            jLJJIJ = interfaceC1642330sjM.LJJIJ();
                        }
                        if (C1646440spz.LJIIIIZZ().LIZJ() == 2) {
                            ((GiftListCacheRepo) C1486800ogV.LIZ(GiftListCacheRepo.class)).LJIIIZ();
                        }
                        this.p = System.currentTimeMillis() - jLJJIJ;
                        break;
                    }
                    break;
                case -1357019912:
                    if (key.equals("data_pre_show_keyboard") && (viewGroup = this.containerView) != null) {
                        viewGroup.requestFocus();
                        break;
                    }
                    break;
                case -1326907447:
                    if (key.equals("cmd_reset_video_gift") && (baseVideoGiftWidget3 = this.g) != null && (videoGiftView = baseVideoGiftWidget3.e) != null) {
                        Intrinsics.checkNotNull(videoGiftView);
                        TimonTransmit.android_view_View_post(videoGiftView.a, new ARunnableS368S0100000_32(videoGiftView, 4));
                        break;
                    }
                    break;
                case -763908145:
                    if (key.equals("cmd_clear_gift_message") && (baseVideoGiftWidget2 = this.g) != null) {
                        baseVideoGiftWidget2.Kg();
                        break;
                    }
                    break;
                case 279172201:
                    if (key.equals("cmd_show_screen") && (bool = (Boolean) kvData.getData(Boolean.TRUE)) != null) {
                        boolean zBooleanValue = bool.booleanValue();
                        BaseVideoGiftWidget baseVideoGiftWidget4 = this.g;
                        if (baseVideoGiftWidget4 != null && baseVideoGiftWidget4.e != null) {
                            String str = baseVideoGiftWidget4.b;
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("showGiftView ");
                            sb.append(zBooleanValue);
                            sb.append(" reason:");
                            sb.append("CMD_SHOW_SCREEN");
                            C1638910sdq.LIZJ(str, StringBuilderCache.release(sb));
                            baseVideoGiftWidget4.Sh("CMD_SHOW_SCREEN", zBooleanValue);
                            break;
                        }
                    }
                    break;
                case 333436001:
                    if (key.equals("cmd_gift_dialog_switch") && this.f6544t && (c1647850ssG = (C1647850ssG) kvData.getData()) != null && c1647850ssG.LIZIZ) {
                        if (this.n == 1 && (disposable2 = this.l) != null) {
                            disposable2.dispose();
                        }
                        if (this.o == 1 && (disposable = this.f6543m) != null) {
                            disposable.dispose();
                            break;
                        }
                    }
                    break;
                case 373304631:
                    if (key.equals("cmd_specific_view_loaded") && "cmd_first_chat_view_loaded".equals(this.dataCenter.get("cmd_specific_view_loaded", ""))) {
                        InterfaceC15980067j.LJJLIL.getClass();
                        InterfaceC1642330sjM interfaceC1642330sjM2 = (InterfaceC1642330sjM) C1486800ogV.LJ(C15979067i.LIZ(), InterfaceC1642330sjM.class);
                        if (interfaceC1642330sjM2 != null) {
                            jLJJIJ = interfaceC1642330sjM2.LJJIJ();
                        }
                        this.q = System.currentTimeMillis() - jLJJIJ;
                        break;
                    }
                    break;
                case 948744782:
                    key.equals("cmd_stop_special_gift");
                    break;
                case 2110232702:
                    if (key.equals("data_scale_video_gift") && (pair = (Pair) kvData.getData()) != null && (baseVideoGiftWidget = this.g) != null) {
                        final float fFloatValue = ((Number) pair.getFirst()).floatValue();
                        final int iIntValue = ((Number) pair.getSecond()).intValue();
                        final VideoGiftView videoGiftView2 = baseVideoGiftWidget.e;
                        if (videoGiftView2 != null) {
                            Intrinsics.checkNotNull(videoGiftView2);
                            if (fFloatValue > 0.0f && fFloatValue < 1.0f) {
                                TimonTransmit.android_view_View_post(videoGiftView2.a, new Runnable() { // from class: X.0se2
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        VideoGiftView videoGiftView3 = videoGiftView2;
                                        float f = fFloatValue;
                                        int i = iIntValue;
                                        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) videoGiftView3.a.getLayoutParams();
                                        int height = videoGiftView3.a.getHeight();
                                        int width = videoGiftView3.a.getWidth();
                                        if (videoGiftView3.u == 0) {
                                            videoGiftView3.u = height;
                                        }
                                        if (videoGiftView3.f6510t == 0) {
                                            videoGiftView3.f6510t = width;
                                        }
                                        layoutParams.width = (int) (width * f);
                                        layoutParams.height = (int) (height * f);
                                        layoutParams.gravity = i;
                                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(videoGiftView3.a, layoutParams);
                                    }
                                });
                                break;
                            }
                        }
                    }
                    break;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:292:0x06ef  */
    /* JADX WARN: Removed duplicated region for block: B:295:0x06fb  */
    /* JADX WARN: Removed duplicated region for block: B:298:0x0707  */
    /* JADX WARN: Removed duplicated region for block: B:301:0x0712  */
    /* JADX WARN: Removed duplicated region for block: B:302:0x0717  */
    /* JADX WARN: Removed duplicated region for block: B:304:0x071b  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x024d  */
    /* JADX WARN: Type inference failed for: r4v4, types: [X.0sXQ] */
    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onLoad(java.lang.Object[] r19) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 1821
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.gift.platform.core.GiftWidgetKt.onLoad(java.lang.Object[]):void");
    }

    public GiftWidgetKt(GiftScope giftScope, int i) {
        this.b = giftScope;
        this.c = i;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void Jg(long j, boolean z) {
        GiftDataStorageService giftDataStorageService;
        Long lValueOf;
        T tLJFF = 0;
        if (!C1643510slG.LIZIZ().LJII()) {
            Long lValueOf2 = Long.valueOf(((C1643770slg) C1486800ogV.LIZ(C1643770slg.class)).b);
            IRoom iRoom = this.e;
            if (iRoom != null) {
                lValueOf = Long.valueOf(iRoom.getRoomId());
            } else {
                lValueOf = null;
            }
            if (Intrinsics.areEqual(lValueOf2, lValueOf)) {
                return;
            }
        }
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        GiftScope giftScopeLIZIZ = C1650630swk.LIZIZ();
        if (giftScopeLIZIZ != null) {
            ScopeManager.LIZ.getClass();
            tLJFF = ScopeManager.LJFF(giftScopeLIZIZ, GiftDataStorageService.class);
        }
        objectRef.element = tLJFF;
        if (this.f6544t && (giftDataStorageService = (GiftDataStorageService) tLJFF) != null && giftDataStorageService.q > 0) {
            return;
        }
        if (z) {
            Lg();
            return;
        }
        this.n = 1;
        Disposable disposableSubscribe = Observable.timer(j, TimeUnit.MILLISECONDS).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS119S0100000_32((Function1) new ALambdaS505S0200000_32(this, (GiftWidgetKt) objectRef, (Ref.ObjectRef<GiftDataStorageService>) 123), 222));
        this.l = disposableSubscribe;
        CompositeDisposable compositeDisposable = this.k;
        Intrinsics.checkNotNull(disposableSubscribe);
        compositeDisposable.add(disposableSubscribe);
    }
}
