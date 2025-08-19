package X;

import Y.AConsumerS109S0100000_22;
import Y.AObjectS116S0000000_22;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.bytedance.android.live.core.utils.screen.FoldScreenUtils;
import com.bytedance.android.live.link.player.DeviceType;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.IRoomBase;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.android.livesdkapi.roomplayer.AbsLivePlayerView;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17B6, reason: invalid class name */
/* loaded from: classes39.dex */
public final class C17B6 {
    public final boolean LIZ;
    public final Boolean LIZIZ;
    public final C17BN LIZJ = new C17BN();
    public final C21029817Bd LIZLLL = new C21029817Bd();
    public C17B7 LJ;
    public Disposable LJFF;
    public final boolean LJI;
    public final DeviceType LJII;

    public final void LIZ(C17BE transferParam) {
        AbsLivePlayerView absLivePlayerView;
        int i;
        int i2;
        IRoomBase iRoomBaseSF0;
        C17G4 roomContext;
        Intrinsics.checkNotNullParameter(transferParam, "transferParam");
        View view = transferParam.LIZLLL;
        LiveMode streamType = null;
        if ((view instanceof AbsLivePlayerView) && (absLivePlayerView = (AbsLivePlayerView) view) != null && (i = transferParam.LIZ) != 0 && (i2 = transferParam.LIZIZ) != 0) {
            C17BD c17bd = new C17BD(i, i2, transferParam.LIZJ, absLivePlayerView, transferParam.LJ, transferParam.LJFF, transferParam.LJI, transferParam.LJII, transferParam.LJIIIIZZ, transferParam.LJIIIZ, transferParam.LJIIJ, transferParam.LJIIJJI);
            C17DS c17dsLIZ = this.LIZJ.LIZ(c17bd.LJFF, c17bd.LJ);
            if (c17dsLIZ != null) {
                boolean z = true;
                if (c17bd.LJIIJJI && !c17bd.LJ && !c17dsLIZ.LIZIZ() && !this.LIZ) {
                    C21029817Bd c21029817Bd = this.LIZLLL;
                    C17B8 c17b8 = new C17B8(c17bd.LIZ, c17bd.LIZIZ, c17bd.LIZJ, c17bd.LJI, c17bd.LJII, null, c17bd.LJIIIZ, c17bd.LJIIJ);
                    c21029817Bd.getClass();
                    C17B7 c17b7LIZ = C21029817Bd.LIZ(c17b8);
                    if (c17b7LIZ != null) {
                        LIZLLL(c17b7LIZ, c17bd);
                    }
                    Disposable disposable = this.LJFF;
                    if (disposable != null && !disposable.isDisposed()) {
                        return;
                    }
                    C21198317qk.LIZ(R.string.__res_0x7f119b79, 0);
                    this.LJFF = Observable.just(1).delay(2L, TimeUnit.SECONDS).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS109S0100000_22((Object) new AObjectS116S0000000_22(4), 264));
                    return;
                }
                InterfaceC15980067j.LJJLIL.getClass();
                InterfaceC1487320ohL interfaceC1487320ohL = (InterfaceC1487320ohL) C1486680ogJ.LIZJ(C15979067i.LIZ(), InterfaceC1487320ohL.class);
                if (interfaceC1487320ohL != null && (roomContext = interfaceC1487320ohL.getRoomContext()) != null) {
                    iRoomBaseSF0 = roomContext.sF0();
                } else {
                    iRoomBaseSF0 = null;
                }
                IRoom iRoom = (IRoom) iRoomBaseSF0;
                if (iRoom != null) {
                    streamType = iRoom.getStreamType();
                }
                if (streamType != LiveMode.SCREEN_RECORD) {
                    z = false;
                }
                C17B7 c17b7LIZ2 = c17dsLIZ.LIZ(new C17B8(c17bd.LIZ, c17bd.LIZIZ, c17bd.LIZJ, c17bd.LJI, c17bd.LJII, c17bd.LJIIIIZZ, c17bd.LJIIIZ, c17bd.LJIIJ), this.LIZ, this.LIZIZ, z);
                if (c17b7LIZ2 == null) {
                    return;
                }
                LIZLLL(c17b7LIZ2, c17bd);
            }
        }
    }

    public C17B6(boolean z, Boolean bool) {
        boolean z2;
        this.LIZ = z;
        this.LIZIZ = bool;
        C21037317Ea c21037317Ea = new C21037317Ea();
        if (C1615780s2X.LIZLLL.getMultiSeiOpt() && !FoldScreenUtils.LJFF()) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.LJI = z2;
        this.LJII = c21037317Ea.getDeviceType();
    }

    public final boolean LIZIZ(C17NH liveMode, boolean z) {
        Intrinsics.checkNotNullParameter(liveMode, "liveMode");
        if (this.LJI) {
            return C21032417Cd.LIZ(C21032517Ce.LIZ(liveMode), this.LJII);
        }
        return C21032417Cd.LIZ(C21032517Ce.LIZ(liveMode), C17CL.LIZ());
    }

    public static void LIZJ(AbsLivePlayerView absLivePlayerView, C21030217Bh c21030217Bh) {
        FrameLayout.LayoutParams layoutParams;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("do updateLayout ");
        sb.append(c21030217Bh);
        C21223317um.LIZJ(4, "ttlive_anchor_link_player", StringBuilderCache.release(sb), null);
        ViewGroup.LayoutParams layoutParams2 = absLivePlayerView.getRenderView().getLayoutParams();
        if ((layoutParams2 instanceof FrameLayout.LayoutParams) && (layoutParams = (FrameLayout.LayoutParams) layoutParams2) != null) {
            absLivePlayerView.getRenderView().setScaleType(4);
            absLivePlayerView.getRenderView().setStrictMeasureData(new C0ZR4(c21030217Bh.LIZ, c21030217Bh.LIZIZ));
            layoutParams.width = c21030217Bh.LIZ;
            layoutParams.height = c21030217Bh.LIZIZ;
            layoutParams.gravity = C17B5.LIZ(c21030217Bh.LJ);
            layoutParams.topMargin = c21030217Bh.LIZJ;
            layoutParams.leftMargin = c21030217Bh.LIZLLL;
            absLivePlayerView.getRenderView().setLayoutParams(layoutParams);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00b7  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00be  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00c9  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0118  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x013d  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0153  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZLLL(X.C17B7 r23, X.C17BD r24) {
        /*
            Method dump skipped, instructions count: 509
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C17B6.LIZLLL(X.17B7, X.17BD):void");
    }
}
