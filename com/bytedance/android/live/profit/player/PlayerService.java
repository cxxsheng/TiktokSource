package com.bytedance.android.live.profit.player;

import X.AbstractC1443570nYm;
import X.AbstractC1597450rYy;
import X.AbstractC955140aqz;
import X.C07VH;
import X.C1579790r6U;
import X.C1597180rYX;
import X.C1597440rYx;
import X.C1604830rks;
import X.C1605750rmM;
import X.C1605770rmO;
import X.C1605780rmP;
import X.C1605880rmZ;
import X.C1608060rq5;
import X.C658270Pl8;
import X.InterfaceC1604640rkZ;
import X.InterfaceC1605670rmE;
import X.InterfaceC1605850rmW;
import X.InterfaceC1605870rmY;
import X.InterfaceC1628180sMX;
import X.InterfaceC1628390sMs;
import X.InterfaceC1642330sjM;
import com.bytedance.android.live.GsonHelper;
import com.bytedance.android.live.profit.player.profilepreview.ProfilePreviewEvent;
import com.bytedance.android.livesdk.gift.platform.business.effect.assets.IAssetsManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.Widget;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.disposables.EmptyDisposable;
import io.reactivex.subjects.BehaviorSubject;
import io.reactivex.subjects.PublishSubject;
import java.io.File;
import java.io.FileInputStream;
import java.io.InputStreamReader;
import java.io.Reader;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS863S0100000_32;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;

/* loaded from: classes27.dex */
public final class PlayerService implements InterfaceC1604640rkZ, C07VH {
    public final InterfaceC1605870rmY a;
    public final InterfaceC1642330sjM b;
    public final InterfaceC1628390sMs c;
    public final CompositeDisposable d;
    public final Lazy e;
    public final OpenAssetUtils f;
    public AbstractC955140aqz g;
    public final PublishSubject<ProfilePreviewEvent> h;
    public final BehaviorSubject<AbstractC1443570nYm<C1608060rq5>> i;

    @Override // X.InterfaceC1604640rkZ
    public final Class<? extends Widget> Ce1() {
        return LynxAlphaPlayerWidget.class;
    }

    @Override // X.InterfaceC1604640rkZ
    public final AbstractC955140aqz dU0() {
        return this.g;
    }

    @Override // X.InterfaceC1604640rkZ
    public final PublishSubject so0() {
        return this.h;
    }

    @Override // X.InterfaceC1604640rkZ
    public final OpenAssetUtils uk() {
        return this.f;
    }

    @Override // X.C07VH
    public final void onStop() {
        this.d.clear();
    }

    @Override // X.C07VH
    public final void onStart() {
        InterfaceC1605870rmY interfaceC1605870rmY = this.a;
        interfaceC1605870rmY.LIZJ(interfaceC1605870rmY.getScope(), InterfaceC1604640rkZ.class);
    }

    @Override // X.InterfaceC1604640rkZ
    public final InterfaceC1605670rmE x21() {
        return (InterfaceC1605670rmE) this.e.getValue();
    }

    @Override // X.InterfaceC1604640rkZ
    public final void Ri1(AbstractC955140aqz abstractC955140aqz) {
        this.g = abstractC955140aqz;
    }

    @Override // X.InterfaceC1604640rkZ
    public final void WN0(C1608060rq5 playData) {
        Intrinsics.checkNotNullParameter(playData, "playData");
        this.i.onNext(C1579790r6U.LIZ(playData));
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0030, code lost:
    
        if (r0 != null) goto L9;
     */
    @Override // X.InterfaceC1604640rkZ
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final X.InterfaceC955150ar0 UO0(android.content.Context r4) {
        /*
            r3 = this;
            java.lang.String r0 = "context"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
            X.0aqz r2 = r3.g
            r1 = 0
            if (r2 == 0) goto L39
            com.bytedance.android.live.profit.dress.config.IDressProfilePreviewConfig r0 = r2.LIZ
            boolean r0 = r0.getEnablePreview()
            if (r0 == 0) goto L39
            boolean r0 = r2 instanceof X.C1604850rku
            if (r0 == 0) goto L20
            com.bytedance.android.live.profit.player.EnterEffectProfilePreviewView r0 = new com.bytedance.android.live.profit.player.EnterEffectProfilePreviewView
            X.0rku r2 = (X.C1604850rku) r2
            r0.<init>(r4, r2)
        L1d:
            r3.g = r1
            return r0
        L20:
            boolean r0 = r2 instanceof X.C955970asK
            if (r0 == 0) goto L33
            java.lang.Class<com.bytedance.android.live.gift.IGiftService> r0 = com.bytedance.android.live.gift.IGiftService.class
            X.06Cg r0 = X.C1486800ogV.LIZ(r0)
            com.bytedance.android.live.gift.IGiftService r0 = (com.bytedance.android.live.gift.IGiftService) r0
            X.0ar0 r0 = r0.getGiftTrayPreviewView(r4, r2)
            if (r0 == 0) goto L39
            goto L1d
        L33:
            kotlin.NoWhenBranchMatchedException r0 = new kotlin.NoWhenBranchMatchedException
            r0.<init>()
            throw r0
        L39:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.profit.player.PlayerService.UO0(android.content.Context):X.0ar0");
    }

    @Override // X.InterfaceC1604640rkZ
    public final AbstractC1597450rYy<C1605750rmM> qb(String path) {
        Object objCreateFailure;
        Intrinsics.checkNotNullParameter(path, "path");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(path);
        sb.append(File.separator);
        sb.append("config.json");
        Object obj = null;
        try {
            InputStreamReader inputStreamReader = new InputStreamReader(new FileInputStream(new File(StringBuilderCache.release(sb))), Charsets.UTF_8);
            try {
                objCreateFailure = (C1605770rmO) GsonHelper.get().fromJson((Reader) inputStreamReader, C1605770rmO.class);
                CloseableKt.closeFinally(inputStreamReader, null);
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                th = th;
                try {
                    CatcherTrace.reportThrowable(th, "c.b.a.l.pro9.pl.pla35", "pro20mp4", "java/lang/Throwable", ProfileManager.VERSION);
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        th = th2;
                        CloseableKt.closeFinally(inputStreamReader, th);
                        throw th;
                    }
                } catch (Throwable th3) {
                    th = th3;
                    th = null;
                }
            }
        } catch (Throwable th4) {
            CatcherTrace.reportThrowable(th4, "c.b.a.l.pro9.pl.pla35", "pro20mp4", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th4);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (!Result.m1872isFailureimpl(objCreateFailure)) {
            obj = objCreateFailure;
        }
        C1605770rmO c1605770rmO = (C1605770rmO) obj;
        if (c1605770rmO == null) {
            Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
            if (thM1869exceptionOrNullimpl == null) {
                thM1869exceptionOrNullimpl = new Throwable("config.json parse failed");
            }
            return C1597180rYX.LIZ(thM1869exceptionOrNullimpl);
        }
        C1605780rmP c1605780rmPLIZ = c1605770rmO.LIZ();
        if (c1605780rmPLIZ == null) {
            return C1597180rYX.LIZ(new Throwable("no portrait config"));
        }
        return new C1597440rYx(new C1605750rmM(c1605780rmPLIZ.LIZ()));
    }

    @Override // X.InterfaceC1604640rkZ
    public final Disposable b11(long j, C1605880rmZ config) {
        Intrinsics.checkNotNullParameter(config, "config");
        InterfaceC1628180sMX interfaceC1628180sMXLJIIL = this.c.LJIIL();
        if (interfaceC1628180sMXLJIIL == null) {
            EmptyDisposable emptyDisposable = EmptyDisposable.INSTANCE;
            Intrinsics.checkNotNullExpressionValue(emptyDisposable, "disposed(...)");
            return emptyDisposable;
        }
        return ((InterfaceC1605850rmW) C658270Pl8.LIZ(InterfaceC1605850rmW.class)).a30(j, config, interfaceC1628180sMXLJIIL);
    }

    public PlayerService(InterfaceC1605870rmY inst, InterfaceC1642330sjM roomDataService, InterfaceC1628390sMs messageManagerService) {
        Intrinsics.checkNotNullParameter(inst, "inst");
        Intrinsics.checkNotNullParameter(roomDataService, "roomDataService");
        Intrinsics.checkNotNullParameter(messageManagerService, "messageManagerService");
        this.a = inst;
        this.b = roomDataService;
        this.c = messageManagerService;
        CompositeDisposable compositeDisposable = new CompositeDisposable();
        this.d = compositeDisposable;
        this.e = LazyKt__LazyJVMKt.lazy(new ALambdaS863S0100000_32(this, 28));
        this.f = new OpenAssetUtils(compositeDisposable);
        PublishSubject<ProfilePreviewEvent> publishSubjectCreate = PublishSubject.create();
        Intrinsics.checkNotNullExpressionValue(publishSubjectCreate, "create(...)");
        this.h = publishSubjectCreate;
        BehaviorSubject<AbstractC1443570nYm<C1608060rq5>> behaviorSubjectCreate = BehaviorSubject.create();
        Intrinsics.checkNotNullExpressionValue(behaviorSubjectCreate, "create(...)");
        this.i = behaviorSubjectCreate;
    }

    @Override // X.InterfaceC1604640rkZ
    public final void go0(IAssetsManager assetManager, long j, int i, Function2 callback) {
        Intrinsics.checkNotNullParameter(assetManager, "assetManager");
        Intrinsics.checkNotNullParameter(callback, "callback");
        C1604830rks.LIZIZ(assetManager, j, 4, i, callback);
    }
}
