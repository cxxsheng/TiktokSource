package com.bytedance.android.live.broadcast.preview.toolbar;

import X.AbstractC1905307Ro;
import X.C1441490nVQ;
import X.C1441520nVT;
import X.C1443920nZL;
import X.C1443960nZP;
import X.C1444010nZU;
import X.C633240Olr;
import X.InterfaceC1443940nZN;
import android.view.animation.Animation;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.live.broadcast.api.IBroadcastService;
import com.bytedance.android.live.broadcast.api.model.RoomCreateInfo;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdkapi.util.InfraKotlinExtsKt;
import com.ss.ttm.player.MediaPlayer;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS328S0000000_30;
import kotlin.jvm.internal.ALambdaS861S0100000_30;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes25.dex */
public class BasePreviewToolbarItem extends AbstractC1905307Ro {
    public static final /* synthetic */ int K = 0;
    public boolean A;
    public boolean B;
    public String C;
    public long D;
    public boolean E;
    public String F;
    public Function0<Unit> G;
    public Function0<Unit> H;
    public Function0<Unit> I;

    /* renamed from: J, reason: collision with root package name */
    public Function0<Unit> f5624J;
    public final RoomCreateInfo.ConfigItem h;
    public final Lazy i;
    public final int j;
    public int k;
    public boolean l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f5625m;
    public final C1444010nZU n;
    public final ImageModel o;
    public String p;
    public String q;
    public String r;
    public String s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f5626t;
    public int u;
    public Function0<Boolean> v;
    public boolean w;
    public boolean x;
    public String y;
    public Animation z;

    public void LIZLLL() {
    }

    public String LJFF() {
        return null;
    }

    public String LJI() {
        return this.h.c;
    }

    public final void LJIIIZ() {
        this.r = this.h.j;
    }

    public void LJIIIIZZ() {
        ((CompositeDisposable) this.i.getValue()).dispose();
    }

    public final void LJIIZILJ() {
        if (this.k == 1) {
            this.G.invoke();
        }
        if (this.k == 3) {
            this.f5624J.invoke();
        }
    }

    public boolean LJII() {
        boolean zBooleanValue;
        boolean zLIZIZ;
        if (C633240Olr.LIZ()) {
            if (this.h.LIZ() != 0) {
                RoomCreateInfo.ConfigItem configItem = this.h;
                zLIZIZ = C1443920nZL.LIZIZ(configItem.a, configItem.LIZ(), this.h.u);
            } else {
                InterfaceC1443940nZN dotManager = ((IBroadcastService) ServiceManager.LJIIJ(IBroadcastService.class)).getDotManager();
                String str = this.h.a;
                if (str == null) {
                    str = "";
                }
                zLIZIZ = dotManager.LIZIZ(new C1443960nZP(0, 0, str, 14), new ALambdaS861S0100000_30(this, 171));
            }
            this.w = zLIZIZ;
            return zLIZIZ;
        }
        if (this.h.LIZ() != 0) {
            RoomCreateInfo.ConfigItem configItem2 = this.h;
            zBooleanValue = C1443920nZL.LIZ(configItem2.a, configItem2.LIZ(), this.h.u);
        } else {
            Function0<Boolean> function0 = this.v;
            if (function0 != null) {
                zBooleanValue = function0.invoke().booleanValue();
            } else {
                zBooleanValue = this.w;
            }
        }
        this.w = zBooleanValue;
        return zBooleanValue;
    }

    public final void LJIJ(boolean z) {
        if (z) {
            this.l = true;
        } else {
            LJIIZILJ();
        }
    }

    public final boolean LIZJ(Disposable disposable) {
        Intrinsics.checkNotNullParameter(disposable, "<this>");
        return ((CompositeDisposable) this.i.getValue()).add(disposable);
    }

    public final void LJIILIIL(boolean z) {
        this.f5626t = z;
        if (z) {
            RoomCreateInfo.ConfigItem configItem = this.h;
            ImageModel imageModel = configItem.f;
            if (imageModel == null) {
                imageModel = configItem.d;
            }
            LJIIL(imageModel, 0, null, false);
            return;
        }
        LJIIL(this.h.d, 0, null, false);
    }

    public BasePreviewToolbarItem(RoomCreateInfo.ConfigItem config) {
        Intrinsics.checkNotNullParameter(config, "config");
        this.h = config;
        this.i = InfraKotlinExtsKt.mainThreadLazy(AFLambdaS328S0000000_30.get$arr$(MediaPlayer.MEDIA_PLAYER_OPTION_ABR_STREAM_INFO));
        this.j = config.i;
        this.n = new C1444010nZU(config.d);
        this.o = config.e;
        this.p = config.c;
        this.q = config.k;
        this.r = config.j;
        this.s = "";
        this.x = true;
        this.C = "";
        this.F = "";
        this.G = AFLambdaS328S0000000_30.get$arr$(150);
        this.H = AFLambdaS328S0000000_30.get$arr$(149);
        this.I = AFLambdaS328S0000000_30.get$arr$(148);
        this.f5624J = AFLambdaS328S0000000_30.get$arr$(151);
    }

    public static void LJIILLIIL(C1441490nVQ c1441490nVQ, String str) {
        c1441490nVQ.p = str;
        c1441490nVQ.LJIJ(false);
    }

    public final void LJIIJ(String str, boolean z) {
        this.r = str;
        LJIJ(z);
    }

    public static void LJ(BasePreviewToolbarItem basePreviewToolbarItem, boolean z) {
        if (basePreviewToolbarItem.x != z) {
            basePreviewToolbarItem.x = z;
            basePreviewToolbarItem.LJIJ(false);
        }
    }

    public static void LJIIJJI(C1441490nVQ c1441490nVQ, String content) {
        Intrinsics.checkNotNullParameter(content, "content");
        c1441490nVQ.s = content;
        c1441490nVQ.LJIJ(false);
    }

    public final void LJIILL(boolean z, boolean z2) {
        if (this.w == z && C1441520nVT.LJIIIZ(false, false) && !z2) {
            return;
        }
        this.w = z;
        LJIJ(z2);
    }

    public final void LJIIL(ImageModel imageModel, int i, String str, boolean z) {
        C1444010nZU c1444010nZU = this.n;
        c1444010nZU.LIZ = imageModel;
        c1444010nZU.LIZIZ = i;
        c1444010nZU.LIZJ = str;
        LJIJ(z);
    }

    public final void LJIILJJIL(long j, String content, boolean z, boolean z2) {
        Intrinsics.checkNotNullParameter(content, "content");
        this.B = z;
        this.C = content;
        this.D = j;
        if (!z2 && C1441520nVT.LJIIIZ(false, false)) {
            this.H.invoke();
        } else {
            LJIJ(z2);
        }
    }
}
