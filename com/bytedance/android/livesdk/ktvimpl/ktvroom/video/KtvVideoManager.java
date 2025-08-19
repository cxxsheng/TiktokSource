package com.bytedance.android.livesdk.ktvimpl.ktvroom.video;

import X.AbstractC315820CJl;
import X.AbstractC658860Pm5;
import X.AbstractC658900Pm9;
import X.C04O3;
import X.C0C07;
import X.C0CBI;
import X.C0CCM;
import X.C0CIM;
import X.C0CJY;
import X.C0CJZ;
import X.C0CK0;
import X.C0CK1;
import X.C0CK2;
import X.C0CK9;
import X.C0CKJ;
import X.C0CMH;
import X.C0PV9;
import X.C1295704vQ;
import X.C12M5;
import X.C1448910nhO;
import X.C1448920nhP;
import X.C1451820nm5;
import X.C15873063g;
import X.C1621630sBy;
import X.C1637570sbg;
import X.C1I68;
import X.C304610Bq4;
import X.C309430Bxq;
import X.C310650Bzo;
import X.C311320C2d;
import X.C311350C2g;
import X.C312210C5o;
import X.C314460CEf;
import X.C315060CGn;
import X.C315800CJj;
import X.C315810CJk;
import X.C315840CJn;
import X.C315860CJp;
import X.C315870CJq;
import X.C315880CJr;
import X.C315890CJs;
import X.C658920PmB;
import X.C8157030m;
import X.C945080aal;
import X.InterfaceC1162204Zt;
import X.InterfaceC1448940nhR;
import X.InterfaceC1616790s4A;
import X.InterfaceC314440CEd;
import X.InterfaceC315710CJa;
import X.InterfaceC315850CJo;
import X.InterfaceC639450Ovs;
import Y.AConsumerS94S0100000_6;
import android.content.Context;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.view.SurfaceView;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.exception.ApiServerException;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.core.utils.rxutils.ObservableCompat;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.liveinteract.api.data.sei.VideoStateSeiData;
import com.bytedance.android.live.liveinteract.api.fulllink.InteractLinkFullLinkMonitor;
import com.bytedance.android.live.liveinteract.api.fulllink.LinkMonitorData;
import com.bytedance.android.live.liveinteract.api.fulllink.TalkRoomBusinessFullLinkMonitor;
import com.bytedance.android.live.liveinteract.digitavatar.ktvavatar.KtvSingMode;
import com.bytedance.android.live.liveinteract.plantform.api.LinkCameraApi;
import com.bytedance.android.live.liveinteract.plantform.core.LinkUserInfoCenterV2;
import com.bytedance.android.live.liveinteract.plantform.linksecurity.LinkSecurityManager;
import com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge;
import com.bytedance.android.live.liveinteract.plantform.permission.model.BaseCheckException;
import com.bytedance.android.live.liveinteract.plantform.permission.model.LinkCheckResult;
import com.bytedance.android.live.liveinteract.plantform.permission.model.OperateType;
import com.bytedance.android.live.liveinteract.videotalk.dialog.AnchorInviteOpenCameraDialog;
import com.bytedance.android.live.network.LiveClient;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.BusinessDegradeStrategy;
import com.bytedance.android.livesdk.chatroom.model.interact.UpdateLinkTypeApplyResponse;
import com.bytedance.android.livesdk.chatroom.model.interact.UpdateLinkTypeReplyResponse;
import com.bytedance.android.livesdk.ktvapi.IKtvService;
import com.bytedance.android.livesdk.ktvapi.util.KtvCommonSettingHelper;
import com.bytedance.android.livesdk.ktvimpl.ktvroom.video.KtvVideoManager;
import com.bytedance.android.livesdk.link.model.ILinkerUpdateLinkTypeApplyContent;
import com.bytedance.android.livesdk.link.model.bridge.ILinkerMessageBridge;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdk.utils.IsNotNullOrEmptyKt;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.linker.ILinkerUpdateLinkTypeReplyContent;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.avframework.livestreamv2.ILiveStream;
import com.ss.avframework.livestreamv2.core.LiveCore;
import com.ss.avframework.livestreamv2.filter.VideoCatcher;
import com.ss.bytertc.engine.data.RemoteStreamKey;
import com.ss.bytertc.engine.data.StreamSycnInfoConfig;
import com.ss.bytertc.engine.data.VideoFrameInfo;
import com.ss.bytertc.engine.type.NetworkDetectionLinkType;
import com.ss.bytertc.engine.type.NetworkQualityStats;
import com.ss.ugc.live.sdk.message.data.IMessage;
import com.ss.ugc.live.sdk.message.interfaces.IMessageManager;
import com.ss.ugc.live.sdk.message.interfaces.OnMessageListener;
import com.tt.miniapp.audio.background.BgAudioManagerClient;
import io.reactivex.Single;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.subjects.PublishSubject;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS354S0000000_2;
import kotlin.jvm.internal.AFLambdaS357S0000000_5;
import kotlin.jvm.internal.ALambdaS479S0200000_6;
import kotlin.jvm.internal.ALambdaS4S1101100_6;
import kotlin.jvm.internal.ALambdaS890S0100000_6;
import kotlin.jvm.internal.ALambdaS8S0101100_6;
import kotlin.jvm.internal.ALambdaS943S0100000_6;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes52.dex */
public final class KtvVideoManager implements C0CCM, OnMessageListener {
    public boolean A;
    public final C315800CJj B;
    public final BusinessDegradeStrategy C;
    public final Context a;
    public final IRoom b;
    public final boolean c;
    public final DataCenter d;
    public final C0CBI e;
    public final LinkUserInfoCenterV2 f;
    public VideoStateSeiData g;
    public int h;
    public int i;
    public final KtvVideoStateMachine j;
    public InterfaceC315850CJo k;
    public final CompositeDisposable l;

    /* renamed from: m, reason: collision with root package name */
    public Disposable f6745m;
    public Disposable n;
    public AnchorInviteOpenCameraDialog o;
    public final C315810CJk p;
    public final C315810CJk q;
    public boolean r;
    public boolean s;

    /* renamed from: t, reason: collision with root package name */
    public int f6746t;
    public boolean u;
    public boolean v;
    public boolean w;
    public long x;
    public final String y;
    public long z;

    @Override // X.C0CCM
    public final boolean LIZJ() {
        return this.w;
    }

    public final InterfaceC639450Ovs LJIJ() {
        return this.e.LJIIIZ();
    }

    @Override // X.C0CCM
    public final boolean LJIIIIZZ() {
        AbstractC658900Pm9 abstractC658900Pm9LJIIZILJ = LJIIZILJ();
        abstractC658900Pm9LJIIZILJ.getClass();
        return abstractC658900Pm9LJIIZILJ instanceof C658920PmB;
    }

    public final AbstractC658900Pm9 LJIIZILJ() {
        return this.j.LIZJ.LIZIZ();
    }

    public final boolean LJIJJLI() {
        if (!this.c && !this.e.LJJ()) {
            return true;
        }
        return false;
    }

    public final String LJJIIJ() {
        return this.f.y(C309430Bxq.LJJJJZI());
    }

    @Override // X.C0CCM
    public final void LIZLLL() throws JSONException {
        if (!C309430Bxq.LJJJJI(this.b, this.c)) {
            return;
        }
        if (LJIJJLI()) {
            ALogger.e("ttlive_link_camera", "filter selfSingerChange since not online");
            return;
        }
        AnchorInviteOpenCameraDialog anchorInviteOpenCameraDialog = this.o;
        if (anchorInviteOpenCameraDialog != null) {
            anchorInviteOpenCameraDialog.dismiss();
        }
        LJJIIZ();
        this.j.LIZ(new C0CK0(LJJIIJ()));
    }

    public final void LJIJJ() {
        this.d.lambda$put$1("cmd_interact_state_change", new C304610Bq4(13));
        InterfaceC315850CJo interfaceC315850CJo = this.k;
        if (interfaceC315850CJo != null && interfaceC315850CJo.LJ()) {
            InterfaceC315850CJo interfaceC315850CJo2 = this.k;
            if (interfaceC315850CJo2 != null) {
                interfaceC315850CJo2.LJFF(LJIIZILJ());
                return;
            }
            return;
        }
        InterfaceC315850CJo interfaceC315850CJo3 = this.k;
        if (interfaceC315850CJo3 == null) {
            return;
        }
        interfaceC315850CJo3.LIZJ();
    }

    public final boolean LJIL() {
        LiveCore liveCore;
        LiveCore.Builder builder;
        Integer numValueOf;
        InterfaceC639450Ovs interfaceC639450OvsLJIJ = LJIJ();
        if (interfaceC639450OvsLJIJ != null && (liveCore = interfaceC639450OvsLJIJ.getLiveCore()) != null && (builder = liveCore.getBuilder()) != null && (numValueOf = Integer.valueOf(builder.getVideoCaptureDevice())) != null) {
            if (numValueOf.intValue() == 1 || numValueOf.intValue() == 2) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void LJJI() {
        if (!LJIJJLI()) {
            if (C309430Bxq.LJJJJI(this.b, this.c) && C309430Bxq.LJIJI() && this.s) {
                ALogger.i("ttlive_link_camera", "open camera onResume");
                int i = this.f6746t;
                boolean z = true;
                if (i != 2 && i != 1) {
                    z = false;
                }
                LJJIIZI(i, "on_resume", z);
                this.s = false;
            }
        }
    }

    public final void LJJIIZ() throws JSONException {
        Disposable disposable = this.f6745m;
        if (disposable != null) {
            disposable.dispose();
        }
        JSONObject jSONObjectLIZ = VideoStateSeiData.LIZ(0, 0, 0, System.currentTimeMillis(), LJIIZILJ().LIZIZ);
        InterfaceC639450Ovs interfaceC639450OvsLJIJ = LJIJ();
        if (interfaceC639450OvsLJIJ != null) {
            interfaceC639450OvsLJIJ.addSeiField(this.y, jSONObjectLIZ, 1, false, false);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("stopControlSei ");
        sb.append(jSONObjectLIZ);
        ALogger.e("ttlive_link_camera", StringBuilderCache.release(sb));
    }

    public final void LJIILLIIL() {
        InterfaceC315850CJo interfaceC315850CJo;
        VideoStateSeiData videoStateSeiData = this.g;
        if (videoStateSeiData == null) {
            videoStateSeiData = new VideoStateSeiData();
        }
        RxBus.LIZJ().LIZ(new C315840CJn(videoStateSeiData, "KtvVideoManager"));
        this.g = null;
        if (LJIIZILJ().LIZ() && this.c && (interfaceC315850CJo = this.k) != null) {
            interfaceC315850CJo.LIZIZ();
        }
        this.h = 0;
        this.i = 0;
        this.k = null;
        IMessageManager iMessageManager = (IMessageManager) this.d.get("data_message_manager", (String) null);
        if (iMessageManager != null) {
            iMessageManager.removeMessageListener(this);
        }
        this.l.dispose();
        this.e.LJJLJ(this.B);
        Disposable disposable = this.f6745m;
        if (disposable != null) {
            disposable.dispose();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x005b  */
    @Override // X.C0CCM
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void switchCamera() {
        /*
            r9 = this;
            X.0Ovs r0 = r9.LJIJ()
            r2 = 0
            if (r0 == 0) goto L5b
            com.ss.avframework.livestreamv2.core.LiveCore r0 = r0.getLiveCore()
            if (r0 == 0) goto L5b
            com.ss.avframework.livestreamv2.core.LiveCore$Builder r0 = r0.getBuilder()
            if (r0 == 0) goto L5b
            int r1 = r0.getVideoCaptureDevice()
            r0 = 1
            if (r1 != r0) goto L5b
        L1a:
            r9.r = r0
            X.0Ovs r5 = r9.LJIJ()
            if (r5 == 0) goto L5a
            r1 = 9200011(0x8c618b, float:1.2891961E-38)
            boolean r0 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r1, r5)
            if (r0 != 0) goto L5d
            java.lang.Object[] r6 = new java.lang.Object[r2]
            boolean r0 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r1, r5, r6)
            if (r0 != 0) goto L5d
            com.bytedance.helios.statichook.api.HeliosApiHook r1 = new com.bytedance.helios.statichook.api.HeliosApiHook
            r1.<init>()
            com.bytedance.helios.statichook.api.ExtraInfo r8 = new com.bytedance.helios.statichook.api.ExtraInfo
            java.lang.String r0 = "()V"
            r8.<init>(r2, r0)
            r0 = -1261464419(0xffffffffb4cf949d, float:-3.8664885E-7)
            r8.setHashTokenValue(r0)
            r8.psm = r2
            r2 = 9200011(0x8c618b, float:1.2891961E-38)
            java.lang.String r3 = "com/bytedance/android/live/pushstream/ILiveStream"
            java.lang.String r4 = "switchVideoCapture"
            java.lang.String r7 = "void"
            com.bytedance.helios.statichook.api.Result r0 = r1.preInvoke(r2, r3, r4, r5, r6, r7, r8)
            boolean r0 = r0.isIntercept()
            if (r0 == 0) goto L5d
        L5a:
            return
        L5b:
            r0 = 0
            goto L1a
        L5d:
            r5.M()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.ktvimpl.ktvroom.video.KtvVideoManager.switchCamera():void");
    }

    @Override // X.C0CCM
    public final void LJIIJJI() {
        InterfaceC1162204Zt<KtvSingMode> interfaceC1162204ZtHl1;
        if (!C309430Bxq.LJJJJI(this.b, this.c)) {
            return;
        }
        if (LJIJJLI()) {
            ALogger.e("ttlive_link_camera", "filter selfSingerChange since not online");
            return;
        }
        if (!this.e.isResumed()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("become singer but background, won't auto open camera, singMode=");
            sb.append(C311350C2g.LIZ());
            ALogger.e("ttlive_link_camera", StringBuilderCache.release(sb));
            if (C311350C2g.LIZLLL()) {
                C311320C2d.q.getClass();
                C311320C2d c311320C2dLIZ = C310650Bzo.LIZ();
                if (c311320C2dLIZ != null && (interfaceC1162204ZtHl1 = c311320C2dLIZ.hl1()) != null) {
                    interfaceC1162204ZtHl1.setValue(KtvSingMode.AUDIO);
                }
            }
        } else {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("become singer, try auto open camera, canOpen=");
            sb2.append(LJIILIIL(1));
            sb2.append(' ');
            sb2.append(this.w);
            sb2.append(" mode=");
            sb2.append(1);
            ALogger.i("ttlive_link_camera", StringBuilderCache.release(sb2));
            if (!LJIILIIL(1) || this.w) {
                return;
            } else {
                LJJIIZI(1, "song_start", true);
            }
        }
        this.j.LIZ(new C0CK1(LJJIIJ()));
        LJJIII("becomeSinger");
    }

    public final void LJJ() {
        InterfaceC639450Ovs interfaceC639450OvsLJIJ;
        C15873063g status;
        InterfaceC639450Ovs interfaceC639450OvsLJIJ2;
        if (!LJIJJLI() && C309430Bxq.LJJJJI(this.b, this.c) && C309430Bxq.LJIJI()) {
            if (LJIIZILJ().LIZ == 1) {
                this.j.LIZ(new C315870CJq(LJJIIJ(), 1));
                return;
            }
            if (LJIIZILJ().LIZ() && C0C07.LJJJJLL.LIZ().booleanValue()) {
                this.j.LIZ(new C315870CJq(LJJIIJ(), 2));
                return;
            }
            if (!LJIIZILJ().LIZ() || (interfaceC639450OvsLJIJ = LJIJ()) == null || (status = interfaceC639450OvsLJIJ.getStatus()) == null || status.LIZ == 3 || (interfaceC639450OvsLJIJ2 = LJIJ()) == null) {
                return;
            }
            if (!HeliosOptimize.shouldSkip(9200011, interfaceC639450OvsLJIJ2)) {
                Object[] objArr = {5};
                if (!HeliosOptimize.shouldSkip(9200011, interfaceC639450OvsLJIJ2, objArr)) {
                    HeliosApiHook heliosApiHook = new HeliosApiHook();
                    ExtraInfo extraInfo = new ExtraInfo(false, "(I)V");
                    extraInfo.setHashTokenValue(926179451);
                    extraInfo.psm = 0;
                    if (heliosApiHook.preInvoke(9200011, "com/bytedance/android/live/pushstream/ILiveStream", "switchVideoCapture", interfaceC639450OvsLJIJ2, objArr, "void", extraInfo).isIntercept()) {
                        return;
                    }
                }
            }
            interfaceC639450OvsLJIJ2.switchVideoCapture(5);
        }
    }

    @Override // X.C0CCM
    public final void LJIIJ(KtvVideoRegionController controller) {
        Intrinsics.checkNotNullParameter(controller, "controller");
        this.k = controller;
    }

    @Override // X.C0CCM
    public final void LIZ(String fromType) {
        Intrinsics.checkNotNullParameter(fromType, "fromType");
        LJJIIZI(1, fromType, true);
    }

    @Override // X.C0CCM
    public final boolean LJII(String linkId) {
        Intrinsics.checkNotNullParameter(linkId, "linkId");
        if (!Intrinsics.areEqual(LJIIZILJ().LIZIZ, linkId) || LJIIZILJ().LIZ != 1) {
            return false;
        }
        return true;
    }

    public final boolean LJIILIIL(int i) {
        if (C309430Bxq.LJIJI()) {
            if (C309430Bxq.LJJJLL(i, this.b, this.c) && C309430Bxq.LJJII()) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void LJIJI(int i) {
        InterfaceC315850CJo interfaceC315850CJo;
        InterfaceC315850CJo interfaceC315850CJo2 = this.k;
        if (interfaceC315850CJo2 != null && interfaceC315850CJo2.LJ() && (interfaceC315850CJo = this.k) != null) {
            interfaceC315850CJo.LIZ(LJIIZILJ(), false);
        }
    }

    @Override // X.C0CCM
    public final void LIZIZ(String uid) throws JSONException {
        Intrinsics.checkNotNullParameter(uid, "uid");
        if (!this.q.LIZ()) {
            ToastUtil.centerToast(R.string.__res_0x7f119b0e);
        } else {
            uid.toString();
            LJIIL(1, uid, AFLambdaS357S0000000_5.get$arr$(109), AFLambdaS354S0000000_2.get$arr$(79));
        }
    }

    @Override // X.C0CCM
    public final void LJ(String uid) throws JSONException {
        Intrinsics.checkNotNullParameter(uid, "uid");
        if (!this.q.LIZ()) {
            ToastUtil.centerToast(R.string.__res_0x7f119b0e);
        } else {
            uid.toString();
            LJIIL(2, uid, AFLambdaS357S0000000_5.get$arr$(108), AFLambdaS354S0000000_2.get$arr$(78));
        }
    }

    @Override // X.C0CCM
    public final void LJFF(AbstractC315820CJl closeType) {
        Intrinsics.checkNotNullParameter(closeType, "closeType");
        if ((closeType instanceof C315060CGn) && !this.p.LIZ()) {
            ToastUtil.centerToast(R.string.__res_0x7f119b0e);
        } else {
            this.j.LIZ(new C315860CJp(LJJIIJ(), closeType));
        }
    }

    @Override // X.C0CCM
    public final boolean LJIIIZ(String uidString) {
        Intrinsics.checkNotNullParameter(uidString, "uidString");
        if (C309430Bxq.LJIJI() && IsNotNullOrEmptyKt.isNotNullOrEmpty(uidString) && Intrinsics.areEqual(C309430Bxq.LJFF(), uidString) && LJIIZILJ().LIZ != 2) {
            boolean z = this.c;
            if (C309430Bxq.LJJJLL(LJIIZILJ().LIZ, this.b, z)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void LJIILJJIL(final Function1<? super Bitmap, Unit> function1) {
        Bundle bundle = new Bundle();
        bundle.putInt("mode", 1);
        bundle.putBoolean("outputPixelBufferOrigin", false);
        bundle.putBoolean("outputPixelBufferWithEffect", true);
        bundle.putInt("frameCount", 1);
        bundle.putBoolean("keepVideoCatcherAlive", true);
        InterfaceC639450Ovs interfaceC639450OvsLJIJ = LJIJ();
        if (interfaceC639450OvsLJIJ != null) {
            interfaceC639450OvsLJIJ.G(bundle, new ILiveStream.CatchPicCallback() { // from class: com.bytedance.android.livesdk.ktvimpl.ktvroom.video.KtvVideoManager$captureSelfVideoFrame$1
                @Override // com.ss.avframework.livestreamv2.ILiveStream.CatchMediaDataCallback
                public final void onComplete() {
                    ALogger.e("ttlive_link_camera", "captureSelfVideoFrame onComplete");
                }

                @Override // com.ss.avframework.livestreamv2.ILiveStream.CatchPicCallback
                public final void onCatchedPic(boolean z, VideoCatcher videoCatcher) {
                    ByteBuffer pixelBuffer;
                    if (z && videoCatcher != null && (pixelBuffer = videoCatcher.getPixelBuffer()) != null) {
                        pixelBuffer.rewind();
                        final Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(videoCatcher.getWidth(), videoCatcher.getHeight(), Bitmap.Config.ARGB_8888);
                        Intrinsics.checkNotNullExpressionValue(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, "createBitmap(...)");
                        bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap.copyPixelsFromBuffer(pixelBuffer);
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("onCatchPic ");
                        sb.append(videoCatcher.getWidth());
                        sb.append(' ');
                        sb.append(videoCatcher.getHeight());
                        ALogger.e("ttlive_link_camera", StringBuilderCache.release(sb));
                        Single singleObserveOn = Single.just(1).observeOn(AndroidSchedulers.mainThread());
                        final Function1<Bitmap, Unit> function12 = function1;
                        Disposable disposableSubscribe = singleObserveOn.subscribe(new AConsumerS94S0100000_6((Function1) new Function1<Integer, Unit>() { // from class: com.bytedance.android.livesdk.ktvimpl.ktvroom.video.KtvVideoManager$captureSelfVideoFrame$1$onCatchedPic$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            /* JADX WARN: Multi-variable type inference failed */
                            {
                                super(1);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
                                function12.invoke(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap);
                                return Unit.INSTANCE;
                            }
                        }, 352));
                        if (disposableSubscribe != null) {
                            this.l.add(disposableSubscribe);
                        }
                    }
                }

                @Override // com.ss.avframework.livestreamv2.ILiveStream.CatchMediaDataCallback
                public final void onError(int i, String str) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("catch video error code:");
                    sb.append(i);
                    sb.append(" msg ");
                    sb.append(str);
                    ALogger.e("ttlive_link_camera", StringBuilderCache.release(sb));
                    Single singleObserveOn = Single.just(1).observeOn(AndroidSchedulers.mainThread());
                    final Function1<Bitmap, Unit> function12 = function1;
                    Disposable disposableSubscribe = singleObserveOn.subscribe(new AConsumerS94S0100000_6((Function1) new Function1<Integer, Unit>() { // from class: com.bytedance.android.livesdk.ktvimpl.ktvroom.video.KtvVideoManager$captureSelfVideoFrame$1$onError$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        /* JADX WARN: Multi-variable type inference failed */
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
                            function12.invoke(null);
                            return Unit.INSTANCE;
                        }
                    }, 352));
                    if (disposableSubscribe != null) {
                        this.l.add(disposableSubscribe);
                    }
                }

                @Override // com.ss.avframework.livestreamv2.ILiveStream.CatchMediaDataCallback
                public final void onCompleteOnce(String str, long j, long j2, int i, int i2, int i3) {
                    ILiveStream.CatchMediaDataCallback.CC.$default$onCompleteOnce(this, str, j, j2, i, i2, i3);
                }
            });
        } else {
            function1.invoke(null);
        }
    }

    public final void LJJIFFI(int i) {
        Disposable disposable;
        if (!C309430Bxq.LJJJJI(this.b, this.c)) {
            return;
        }
        Disposable disposable2 = this.f6745m;
        if (disposable2 != null && !disposable2.isDisposed() && (disposable = this.f6745m) != null) {
            disposable.dispose();
        }
        Disposable disposable3 = this.n;
        if (disposable3 != null) {
            disposable3.dispose();
        }
    }

    public final void LJJIIJZLJL(boolean z) {
        SurfaceView surfaceView;
        LiveCore liveCore;
        InterfaceC639450Ovs interfaceC639450OvsLJIJ = LJIJ();
        View currentDisplay = null;
        if (interfaceC639450OvsLJIJ != null && (liveCore = interfaceC639450OvsLJIJ.getLiveCore()) != null) {
            currentDisplay = liveCore.getCurrentDisplay();
        }
        if ((currentDisplay instanceof SurfaceView) && (surfaceView = (SurfaceView) currentDisplay) != null) {
            if (!z) {
                LJIILJJIL(new ALambdaS479S0200000_6(this, surfaceView, 68));
                return;
            }
            InterfaceC315850CJo interfaceC315850CJo = this.k;
            if (interfaceC315850CJo != null) {
                interfaceC315850CJo.LJI(surfaceView, LJIIZILJ(), true);
            }
            LJJIII("openCamera");
            return;
        }
        ALogger.e("ttlive_link_camera", "capture first frame but surfaceView null");
    }

    public final void LJJII(boolean z) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("***onSelfCaptureFirstFrame currentState=");
        sb.append(LJIIZILJ());
        ALogger.i("ttlive_link_camera", StringBuilderCache.release(sb));
        Disposable disposable = this.n;
        if (disposable != null) {
            disposable.dispose();
        }
        if (this.v && LJIL() && C309430Bxq.LJIJI()) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("onSelfCaptureFirstFrame currentState=");
            sb2.append(LJIIZILJ());
            ALogger.i("ttlive_link_camera", StringBuilderCache.release(sb2));
            this.v = false;
            LJJIIJZLJL(z);
        }
    }

    public final void LJJIII(String str) {
        if (!C309430Bxq.LJJII()) {
            Disposable disposable = this.f6745m;
            if (disposable != null) {
                disposable.dispose();
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("won't send sei since not singer from=");
            sb.append(str);
            ALogger.e("ttlive_link_camera", StringBuilderCache.release(sb));
            return;
        }
        String str2 = LJIIZILJ().LIZIZ;
        int i = LJIIZILJ().LIZ;
        int i2 = 1;
        if (LJIIZILJ().LIZ != 1) {
            i2 = 0;
        }
        JSONObject jSONObjectLIZ = VideoStateSeiData.LIZ(i, i2, 1, System.currentTimeMillis(), str2);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("refreshControlSei from=");
        sb2.append(str);
        sb2.append(" data=");
        sb2.append(jSONObjectLIZ);
        ALogger.i("ttlive_link_camera", StringBuilderCache.release(sb2));
        Disposable disposable2 = this.f6745m;
        if (disposable2 != null) {
            disposable2.dispose();
        }
        ObservableCompat observableCompat = ObservableCompat.LIZ;
        TimeUnit timeUnit = TimeUnit.SECONDS;
        observableCompat.getClass();
        this.f6745m = ObservableCompat.LIZ(0L, 2L, timeUnit).subscribe(new AConsumerS94S0100000_6((Function1) new ALambdaS479S0200000_6(jSONObjectLIZ, this, 67), 352));
    }

    @Override // X.C0CCM
    public final void LJI(VideoStateSeiData seiData) {
        int linkType;
        String strLJFF;
        Intrinsics.checkNotNullParameter(seiData, "seiData");
        if (!this.c && !this.e.LJJ() && !this.e.LJJJJJL()) {
            if (seiData.LIZIZ() > 0) {
                if (!C309430Bxq.LJJJLL(seiData.LIZIZ(), this.b, this.c)) {
                    return;
                }
            }
            this.g = seiData;
            if (Intrinsics.areEqual(C309430Bxq.LJFF(), C309430Bxq.LJJJJZI())) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("player-sei intercept self offline but is singer ");
                sb.append(seiData);
                ALogger.e("ttlive_link_camera", StringBuilderCache.release(sb));
                return;
            }
            AbstractC658900Pm9 abstractC658900Pm9LJIIZILJ = LJIIZILJ();
            abstractC658900Pm9LJIIZILJ.getClass();
            if ((abstractC658900Pm9LJIIZILJ instanceof AbstractC658860Pm5) && !seiData.LIZLLL()) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("player-sei video off but current is on, transit to off sei=");
                sb2.append(seiData);
                ALogger.e("ttlive_link_camera", StringBuilderCache.release(sb2));
                this.j.LIZ(new C315880CJr(seiData));
                return;
            }
            String strY = this.f.y(C309430Bxq.LJFF());
            ILinkPlayerInfoBridge iLinkPlayerInfoBridgeZ = this.f.z("", strY);
            if (iLinkPlayerInfoBridgeZ != null) {
                linkType = iLinkPlayerInfoBridgeZ.getLinkType();
            } else {
                linkType = 1;
            }
            if (seiData.LIZLLL() && linkType == 2) {
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("player-sei isVideoOn == ");
                sb3.append(seiData.LIZLLL());
                sb3.append(" not match singerLinkType = ");
                sb3.append(linkType);
                ALogger.e("ttlive_link_camera", StringBuilderCache.release(sb3));
                this.j.LIZ(new C315880CJr(seiData));
                return;
            }
            if (!Intrinsics.areEqual(seiData.LIZ, strY) && strY.length() > 0) {
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("player-sei linkId ");
                sb4.append(seiData.LIZ);
                sb4.append(" doesn't match singer linkId ");
                sb4.append(strY);
                ALogger.e("ttlive_link_camera", StringBuilderCache.release(sb4));
                return;
            }
            C0PV9.LIZ.getClass();
            if (!C0PV9.LIZ() && (strY.length() == 0 || (strLJFF = C309430Bxq.LJFF()) == null || strLJFF.length() == 0)) {
                StringBuilder sb5 = StringBuilderCache.get();
                sb5.append("player-sei singerLinkId is empty, transit to off sei=");
                sb5.append(seiData);
                ALogger.e("ttlive_link_camera", StringBuilderCache.release(sb5));
                Object obj = this.d.get("audio_ktv_video_state_sei_data", (String) null);
                if ((obj instanceof VideoStateSeiData) && obj != null) {
                    ALogger.i("alog_ktv_smooth_enter_room", "feed enter room not transition state");
                    return;
                }
                Lazy lazy = KtvCommonSettingHelper.LIZ;
                if (this.f.e.isEmpty() && IsNotNullOrEmptyKt.isNotNullOrEmpty(C309430Bxq.LJFF()) && strY.length() == 0) {
                    ALogger.i("onlineUserList", "no close player view");
                    return;
                } else {
                    this.j.LIZ(new C315880CJr(seiData));
                    return;
                }
            }
            StringBuilder sb6 = StringBuilderCache.get();
            sb6.append("player-sei ");
            sb6.append(seiData);
            ALogger.i("ttlive_link_camera", StringBuilderCache.release(sb6));
            this.i = seiData.LIZIZ();
            StringBuilder sb7 = StringBuilderCache.get();
            sb7.append("currentSingMode == ");
            sb7.append(this.i);
            sb7.append("  oldSingMode == ");
            sb7.append(this.h);
            ALogger.i("ttlive_link_camera", StringBuilderCache.release(sb7));
            if (seiData.LIZLLL() && this.i == this.h) {
                this.j.LIZ(new C315890CJs(seiData));
            } else {
                this.j.LIZ(new C315880CJr(seiData));
            }
            this.h = this.i;
        }
    }

    @Override // com.ss.ugc.live.sdk.message.interfaces.OnMessageListener
    public final void onMessage(IMessage iMessage) throws JSONException {
        FragmentManager supportFragmentManager;
        AnchorInviteOpenCameraDialog anchorInviteOpenCameraDialog;
        InterfaceC1162204Zt<KtvSingMode> interfaceC1162204ZtHl1;
        if (iMessage instanceof ILinkerMessageBridge) {
            ILinkerMessageBridge iLinkerMessageBridge = (ILinkerMessageBridge) iMessage;
            int mType = iLinkerMessageBridge.getMType();
            if (mType != 18) {
                if (mType == 19) {
                    TalkRoomBusinessFullLinkMonitor.LIZ.getClass();
                    TalkRoomBusinessFullLinkMonitor.LJLILLLLZI(iLinkerMessageBridge);
                    ILinkerUpdateLinkTypeReplyContent updateLinkTypeReplyContent = iLinkerMessageBridge.getUpdateLinkTypeReplyContent();
                    if (updateLinkTypeReplyContent == null) {
                        return;
                    }
                    if ((this.c || C309430Bxq.LJJJJLI()) && C309430Bxq.LJIJI()) {
                        ToastUtil.centerToast(updateLinkTypeReplyContent.getPrompts());
                        return;
                    }
                    return;
                }
                return;
            }
            TalkRoomBusinessFullLinkMonitor.LIZ.getClass();
            TalkRoomBusinessFullLinkMonitor.LJLIL(iLinkerMessageBridge);
            ILinkerUpdateLinkTypeApplyContent updateLinkTypeApplyContent = iLinkerMessageBridge.getUpdateLinkTypeApplyContent();
            if (updateLinkTypeApplyContent == null) {
                return;
            }
            LinkSecurityManager.LIZIZ(updateLinkTypeApplyContent.getToUserIdString(), updateLinkTypeApplyContent.getAckMessage(), LinkSecurityManager.AckFromSource.KTV_CAMERA_MESSAGE);
            if (Intrinsics.areEqual(updateLinkTypeApplyContent.getToUserIdString(), C309430Bxq.LJJJJZI()) && !LJIIZILJ().LIZ() && LJIILIIL(1)) {
                AbstractC658900Pm9 abstractC658900Pm9LJIIZILJ = LJIIZILJ();
                abstractC658900Pm9LJIIZILJ.getClass();
                if ((abstractC658900Pm9LJIIZILJ instanceof C658920PmB) && updateLinkTypeApplyContent.getLinkType() == 2) {
                    ToastUtil.centerToast(C1621630sBy.LJJIII(R.string.__res_0x7f119b0c));
                    if (updateLinkTypeApplyContent.getSource() != 2) {
                        this.w = true;
                    }
                    C0CK9 c0ck9 = C0CK9.LJFF;
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    InterfaceC1448940nhR.LIZ.getClass();
                    C1448910nhO callback = C1448920nhP.LIZIZ;
                    C1451820nm5 config = C1451820nm5.LIZLLL;
                    c0ck9.getClass();
                    Intrinsics.checkNotNullParameter(callback, "callback");
                    Intrinsics.checkNotNullParameter(config, "config");
                    c0ck9.LJ("close_camera_by_other", linkedHashMap, callback, config);
                    LJFF(C0CK2.LJ);
                    C311320C2d.q.getClass();
                    C311320C2d c311320C2dLIZ = C310650Bzo.LIZ();
                    if (c311320C2dLIZ != null && (interfaceC1162204ZtHl1 = c311320C2dLIZ.hl1()) != null) {
                        interfaceC1162204ZtHl1.setValue(KtvSingMode.AUDIO);
                        return;
                    }
                    return;
                }
                AbstractC658900Pm9 abstractC658900Pm9LJIIZILJ2 = LJIIZILJ();
                abstractC658900Pm9LJIIZILJ2.getClass();
                if (!(abstractC658900Pm9LJIIZILJ2 instanceof C658920PmB) && updateLinkTypeApplyContent.getLinkType() == 1) {
                    this.w = false;
                    AnchorInviteOpenCameraDialog anchorInviteOpenCameraDialog2 = this.o;
                    if (anchorInviteOpenCameraDialog2 != null && anchorInviteOpenCameraDialog2.isShowing()) {
                        return;
                    }
                    C314460CEf c314460CEf = AnchorInviteOpenCameraDialog.Companion;
                    IRoom iRoom = this.b;
                    String fromUserIdString = updateLinkTypeApplyContent.getFromUserIdString();
                    c314460CEf.getClass();
                    AnchorInviteOpenCameraDialog anchorInviteOpenCameraDialog3 = new AnchorInviteOpenCameraDialog();
                    anchorInviteOpenCameraDialog3.setMRoom(iRoom);
                    anchorInviteOpenCameraDialog3.setMFromUid(fromUserIdString);
                    this.o = anchorInviteOpenCameraDialog3;
                    anchorInviteOpenCameraDialog3.setMOnSelectListener(new InterfaceC314440CEd() { // from class: X.0CGu
                        @Override // X.InterfaceC314440CEd
                        public final void LIZ() {
                            C299990Bic c299990Bic = C299980Bib.d;
                            c299990Bic.getClass();
                            if (C299990Bic.LIZ() != null) {
                                c299990Bic.getClass();
                                C299410Bhg c299410BhgLIZIZ = C299990Bic.LIZIZ();
                                if (c299410BhgLIZIZ != null && c299410BhgLIZIZ.LIZJ) {
                                    ToastUtil.centerToast(R.string.__res_0x7f1199ed);
                                    return;
                                }
                            }
                            this.LIZ.LIZ("self_reply");
                            InterfaceC314030CCo.LJIIIZ.getClass();
                            InterfaceC314030CCo interfaceC314030CCoLIZ = C313870CBy.LIZ();
                            if (interfaceC314030CCoLIZ != null) {
                                interfaceC314030CCoLIZ.logKtvCameraOperation("invite_panel", true);
                            }
                        }

                        @Override // X.InterfaceC314440CEd
                        public final void LIZIZ() {
                            KtvVideoManager ktvVideoManager = this.LIZ;
                            ktvVideoManager.getClass();
                            long jCurrentTimeMillis = System.currentTimeMillis();
                            Single<C12M5<UpdateLinkTypeReplyResponse>> singleUpdateLinkTypeReply = ((LinkCameraApi) LiveClient.get().getService(LinkCameraApi.class)).updateLinkTypeReply(ktvVideoManager.b.getId(), ktvVideoManager.b.getOwnerUserIdString(), ktvVideoManager.b.getOwnerUserIdString(), 2);
                            C1637570sbg c1637570sbg = RxUtil.LIZ;
                            ktvVideoManager.l.add(singleUpdateLinkTypeReply.compose(new C945080aal()).subscribe(new AConsumerS94S0100000_6((Function1) new ALambdaS8S0101100_6(ktvVideoManager, 2, jCurrentTimeMillis, 20), 352), new AConsumerS94S0100000_6((Function1) new ALambdaS8S0101100_6(ktvVideoManager, 2, jCurrentTimeMillis, 21), 352)));
                        }
                    });
                    FragmentActivity fragmentActivityLIZIZ = C1295704vQ.LIZIZ(this.a);
                    if (fragmentActivityLIZIZ != null && (supportFragmentManager = fragmentActivityLIZIZ.getSupportFragmentManager()) != null && (anchorInviteOpenCameraDialog = this.o) != null) {
                        anchorInviteOpenCameraDialog.show(supportFragmentManager, "AnchorInviteOpenCameraDialog");
                    }
                }
            }
        }
    }

    public final void LJJIJ(String str, String str2) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("updateLinkParamsAfterClose ");
        sb.append(str2);
        sb.append("  ");
        sb.append(str);
        ALogger.i("ttlive_link_camera", StringBuilderCache.release(sb));
        if (this.c) {
            ALogger.e("ttlive_link_camera", "intercept update closeCamera liveCoreInfo");
        } else {
            this.e.LJJLIIIIJ(str2);
        }
        this.e.LJIIIIZZ(str);
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x00bd  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIILL(int r12, X.AbstractC315820CJl r13, android.graphics.Bitmap r14) {
        /*
            r11 = this;
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "close self camera type="
            r1.append(r0)
            r1.append(r13)
            java.lang.String r0 = " state="
            r1.append(r0)
            X.0Pm9 r0 = r11.LJIIZILJ()
            r1.append(r0)
            r0 = 32
            r1.append(r0)
            r1.append(r12)
            java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            java.lang.String r0 = "ttlive_link_camera"
            com.bytedance.android.live.core.log.ALogger.i(r0, r1)
            boolean r0 = r13.LIZLLL
            r4 = 1
            r2 = 0
            if (r0 == 0) goto Lc1
            X.0CJo r0 = r11.k
            if (r0 == 0) goto L40
            boolean r0 = r0.LJ()
            if (r0 != r4) goto L40
            X.0CJo r0 = r11.k
            if (r0 == 0) goto L40
            r0.LIZIZ()
        L40:
            boolean r0 = r13.LIZ
            if (r0 == 0) goto L96
            kotlin.Lazy r0 = com.bytedance.android.livesdk.ktvapi.util.KtvCommonSettingHelper.LIZ
            r0 = 0
            boolean r0 = com.bytedance.android.livesdk.ktvapi.util.KtvCommonSettingHelper.LIZ(r0)
            if (r0 == 0) goto L51
            boolean r0 = r11.c
            if (r0 != 0) goto L96
        L51:
            X.0Ovs r7 = r11.LJIJ()
            if (r7 == 0) goto L96
            r3 = 9200011(0x8c618b, float:1.2891961E-38)
            boolean r0 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r3, r7)
            r1 = 5
            if (r0 != 0) goto Lbd
            java.lang.Object[] r8 = new java.lang.Object[r4]
            java.lang.Integer r0 = java.lang.Integer.valueOf(r1)
            r8[r2] = r0
            boolean r0 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r3, r7, r8)
            if (r0 != 0) goto Lbd
            com.bytedance.helios.statichook.api.HeliosApiHook r3 = new com.bytedance.helios.statichook.api.HeliosApiHook
            r3.<init>()
            com.bytedance.helios.statichook.api.ExtraInfo r10 = new com.bytedance.helios.statichook.api.ExtraInfo
            java.lang.String r0 = "(I)V"
            r10.<init>(r2, r0)
            r0 = 210452441(0xc8b3fd9, float:2.1454768E-31)
            r10.setHashTokenValue(r0)
            r10.psm = r2
            r4 = 9200011(0x8c618b, float:1.2891961E-38)
            java.lang.String r5 = "com/bytedance/android/live/pushstream/ILiveStream"
            java.lang.String r6 = "switchVideoCapture"
            java.lang.String r9 = "void"
            com.bytedance.helios.statichook.api.Result r0 = r3.preInvoke(r4, r5, r6, r7, r8, r9, r10)
            boolean r0 = r0.isIntercept()
            if (r0 == 0) goto Lbd
        L96:
            java.lang.String r0 = "closeCamera"
            r11.LJJIII(r0)
            java.lang.String r1 = r13.toString()
            java.lang.String r0 = "closeType"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r0)
            java.util.LinkedHashMap r2 = new java.util.LinkedHashMap
            r2.<init>()
            java.lang.String r0 = "close_type"
            r2.put(r0, r1)
            java.lang.Integer r1 = java.lang.Integer.valueOf(r12)
            java.lang.String r0 = "sing_mode"
            r2.put(r0, r1)
            java.lang.String r0 = "ktv_close_camera"
            X.C0CB7.LJLJJL(r0, r2)
            return
        Lbd:
            r7.switchVideoCapture(r1)
            goto L96
        Lc1:
            X.0CJo r0 = r11.k
            if (r0 == 0) goto L40
            boolean r0 = r0.LJ()
            if (r0 != r4) goto L40
            X.0CJo r1 = r11.k
            if (r1 == 0) goto L40
            X.0Pm9 r0 = r11.LJIIZILJ()
            r1.LIZ(r0, r4)
            goto L40
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.ktvimpl.ktvroom.video.KtvVideoManager.LJIILL(int, X.0CJl, android.graphics.Bitmap):void");
    }

    public final void LJJIIZI(final int i, final String fromType, final boolean z) {
        boolean z2;
        int i2;
        InterfaceC1162204Zt<KtvSingMode> interfaceC1162204ZtHl1;
        Intrinsics.checkNotNullParameter(fromType, "fromType");
        if (LJIJJLI()) {
            return;
        }
        if (!LJIILIIL(i) && i == 1 && !this.w && SetsKt__SetsKt.setOf((Object[]) new String[]{"self_apply", "self_reply"}).contains(fromType)) {
            ToastUtil.centerToast(R.string.__res_0x7f119b74);
        }
        if (LJIL() && z && (LJIIZILJ() instanceof C658920PmB)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("try open but self camera already on; from=");
            sb.append(fromType);
            sb.append(" mode=");
            sb.append(i);
            ALogger.e("ttlive_link_camera", StringBuilderCache.release(sb));
            return;
        }
        if (Intrinsics.areEqual("self_reply", fromType)) {
            C315810CJk c315810CJk = this.p;
            c315810CJk.LIZIZ = 0L;
            ((ArrayList) c315810CJk.LIZ).clear();
        }
        if (i == 1 && SetsKt__SetsKt.setOf((Object[]) new String[]{"self_apply", "self_reply"}).contains(fromType) && !this.p.LIZ()) {
            ToastUtil.centerToast(R.string.__res_0x7f119b0e);
            C311320C2d.q.getClass();
            C311320C2d c311320C2dLIZ = C310650Bzo.LIZ();
            if (c311320C2dLIZ != null && (interfaceC1162204ZtHl1 = c311320C2dLIZ.hl1()) != null) {
                interfaceC1162204ZtHl1.setValue(KtvSingMode.AUDIO);
                return;
            }
            return;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("tryOpenSelfCamera from=");
        sb2.append(fromType);
        sb2.append(" mode=");
        sb2.append(i);
        ALogger.i("ttlive_link_camera", StringBuilderCache.release(sb2));
        if (i == 2) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.A = z2;
        if (i == 2) {
            i2 = 3;
        } else {
            i2 = 1;
        }
        ArrayList arrayList = new ArrayList();
        Context contextLJI = this.a;
        if (contextLJI == null) {
            contextLJI = C1621630sBy.LJI();
        }
        Intrinsics.checkNotNull(contextLJI);
        OperateType operateType = OperateType.APPLY;
        arrayList.add(new C1I68(contextLJI, operateType, i2, true));
        Context contextLJI2 = this.a;
        if (contextLJI2 == null) {
            contextLJI2 = C1621630sBy.LJI();
        }
        Intrinsics.checkNotNull(contextLJI2);
        arrayList.add(new C0CJZ(contextLJI2, operateType, i2, this.b, C309430Bxq.LJJJJZI(), Intrinsics.areEqual(fromType, "self_reply")));
        C0CJY.LIZ(arrayList).LIZIZ(new InterfaceC315710CJa<LinkCheckResult>() { // from class: X.0CJi
            @Override // X.InterfaceC315710CJa
            public final void LIZ(BaseCheckException exception) throws JSONException {
                String prompt;
                InterfaceC1162204Zt<KtvSingMode> interfaceC1162204ZtHl12;
                Intrinsics.checkNotNullParameter(exception, "exception");
                Throwable cause = exception.getCause();
                if (cause instanceof ApiServerException) {
                    ApiServerException apiServerException = (ApiServerException) cause;
                    prompt = apiServerException.getPrompt();
                    ToastUtil.centerToast(apiServerException.getPrompt());
                } else {
                    prompt = null;
                }
                int i3 = i;
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                linkedHashMap.put("mode", String.valueOf(i3));
                linkedHashMap.put(BgAudioManagerClient.API_CALLBACK_EXCEPTION, exception.toString());
                if (prompt != null) {
                    linkedHashMap.put("extra_msg", prompt);
                }
                C0CB7.LJLJJL("digit_avatar_call_open_camera_fail", linkedHashMap);
                TalkRoomBusinessFullLinkMonitor talkRoomBusinessFullLinkMonitor = TalkRoomBusinessFullLinkMonitor.LIZ;
                int i4 = i;
                talkRoomBusinessFullLinkMonitor.getClass();
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("mode", String.valueOf(i4));
                jSONObject.put(BgAudioManagerClient.API_CALLBACK_EXCEPTION, exception.toString());
                if (prompt != null) {
                    jSONObject.put("extra_msg", prompt);
                }
                C0CKT.LJIJJ(LinkMonitorData.AvatarCallOpenCameraFailMonitorData, jSONObject, 0, null, false, 28);
                C311320C2d.q.getClass();
                C311320C2d c311320C2dLIZ2 = C310650Bzo.LIZ();
                if (c311320C2dLIZ2 != null && (interfaceC1162204ZtHl12 = c311320C2dLIZ2.hl1()) != null) {
                    interfaceC1162204ZtHl12.setValue(KtvSingMode.AUDIO);
                }
            }

            /* JADX WARN: Removed duplicated region for block: B:33:0x0107 A[PHI: r7
              0x0107: PHI (r7v6 java.lang.String) = (r7v0 java.lang.String), (r7v7 java.lang.String) binds: [B:32:0x0105, B:30:0x0102] A[DONT_GENERATE, DONT_INLINE]] */
            /* JADX WARN: Removed duplicated region for block: B:72:0x0215  */
            @Override // X.InterfaceC315710CJa
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void onResult(com.bytedance.android.live.liveinteract.plantform.permission.model.LinkCheckResult r16) {
                /*
                    Method dump skipped, instructions count: 549
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C315790CJi.onResult(java.lang.Object):void");
            }
        });
    }

    public final void LJIIL(int i, String str, Function1 function1, Function1 function12) throws JSONException {
        long jCurrentTimeMillis = System.currentTimeMillis();
        InteractLinkFullLinkMonitor.LJJLIIIJLLLLLLLZ(i, str);
        Single<C12M5<UpdateLinkTypeApplyResponse>> singleUpdateLinkTypeApply = ((LinkCameraApi) LiveClient.get().getService(LinkCameraApi.class)).updateLinkTypeApply(this.b.getId(), str, str, i, false);
        C1637570sbg c1637570sbg = RxUtil.LIZ;
        this.l.add(singleUpdateLinkTypeApply.compose(new C945080aal()).subscribe(new AConsumerS94S0100000_6((Function1) new ALambdaS4S1101100_6(i, (int) str, (String) jCurrentTimeMillis, (long) function1, (Function1<? super UpdateLinkTypeApplyResponse, Unit>) 6), 352), new AConsumerS94S0100000_6((Function1) new ALambdaS4S1101100_6(i, (int) str, (String) jCurrentTimeMillis, (long) function12, (Function1<? super UpdateLinkTypeApplyResponse, Unit>) 7), 352)));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v0, types: [X.0CJj, X.0CL2] */
    public KtvVideoManager(Context context, IRoom room, boolean z, DataCenter dataCenter, C0CBI rtcManager, LinkUserInfoCenterV2 userInfoCenter) {
        String str;
        PublishSubject publishSubjectOnEvent;
        Disposable disposableSubscribe;
        PublishSubject publishSubjectOnEvent2;
        Disposable disposableSubscribe2;
        PublishSubject publishSubjectOnEvent3;
        Disposable disposableSubscribe3;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(room, "room");
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        Intrinsics.checkNotNullParameter(rtcManager, "rtcManager");
        Intrinsics.checkNotNullParameter(userInfoCenter, "userInfoCenter");
        this.a = context;
        this.b = room;
        this.c = z;
        this.d = dataCenter;
        this.e = rtcManager;
        this.f = userInfoCenter;
        this.j = new KtvVideoStateMachine(z, new KtvVideoManager$stateMachine$1(this));
        CompositeDisposable compositeDisposable = new CompositeDisposable();
        this.l = compositeDisposable;
        this.p = new C315810CJk();
        this.q = new C315810CJk();
        Lazy lazy = KtvCommonSettingHelper.LIZ;
        if (KtvCommonSettingHelper.LIZ(null)) {
            str = "interact_full_video_sei";
        } else {
            str = "interact_video_sei";
        }
        this.y = str;
        ?? r8 = new C0CIM() { // from class: X.0CJj
            @Override // X.C0CIM, X.C0CL2
            public /* bridge */ /* synthetic */ void C7() {
            }

            @Override // X.C0CIM, X.C0CL2
            public /* bridge */ /* synthetic */ void E7(int i) {
            }

            @Override // X.C0CIM, X.C0CL2
            public /* bridge */ /* synthetic */ void Ed(int i, int i2) {
            }

            @Override // X.C0CIM, X.C0CL2, X.C0CL8
            public /* bridge */ /* synthetic */ void LJJJI(String str2, ByteBuffer byteBuffer, int i) {
            }

            @Override // X.C0CIM, X.C0CL2
            public /* bridge */ /* synthetic */ void LLIZLLLIL(String str2, String str3) {
                C0PAR.LIZIZ(str2, str3);
            }

            @Override // X.C0CIM, X.C0CL2, X.C0CL8
            public /* bridge */ /* synthetic */ void LLJLL(String str2) {
            }

            @Override // X.C0CIM, X.C0CL2
            public /* bridge */ /* synthetic */ void LLLI(String str2, String str3) {
                C0PAR.LIZ(str2, str3);
            }

            @Override // X.C0CIM, X.C0CL2, X.C0CL8
            public /* bridge */ /* synthetic */ void LLLJL(String str2, int i) {
            }

            @Override // X.C0CIM, X.C0CL2, X.C0CL8
            public /* bridge */ /* synthetic */ void LLLLLLZ(String str2, VideoFrameInfo videoFrameInfo) {
            }

            @Override // X.C0CIM, X.C0CL2
            public /* bridge */ /* synthetic */ void LLLLLZ(String str2, String str3) {
                C0PAR.LIZJ(str2, str3);
            }

            @Override // X.C0CIM, X.C0CL2
            public void Nb(int i, String deviceId, int i2) {
                Intrinsics.checkNotNullParameter(deviceId, "deviceId");
            }

            @Override // X.C0CIM, X.C0CL2
            public /* bridge */ /* synthetic */ void U5(RemoteStreamKey remoteStreamKey, StreamSycnInfoConfig.SyncInfoStreamType syncInfoStreamType, ByteBuffer byteBuffer) {
                C0PAR.LJ(remoteStreamKey, syncInfoStreamType, byteBuffer);
            }

            @Override // X.C0CIM, X.C0CL2
            public void Yd(int i, int i2, String taskId) {
                Intrinsics.checkNotNullParameter(taskId, "taskId");
            }

            @Override // X.C0CIM, X.C0CL2
            public void eg(NetworkDetectionLinkType type, int i, int i2, double d, int i3, int i4) {
                Intrinsics.checkNotNullParameter(type, "type");
            }

            @Override // X.C0CIM, X.C0CL2
            public /* bridge */ /* synthetic */ void i4() {
                C0C8Z.LJIJI(this);
            }

            @Override // X.C0CIM, X.C0CL2
            /* renamed from: if */
            public /* bridge */ /* synthetic */ void mo7if(NetworkQualityStats networkQualityStats, NetworkQualityStats[] networkQualityStatsArr) {
                C0PAR.LIZLLL(networkQualityStats, networkQualityStatsArr);
            }

            @Override // X.C0CIM, X.C0CL2
            public void n6(String interactId, int i) {
                Intrinsics.checkNotNullParameter(interactId, "interactId");
            }

            @Override // X.C0CIM, X.C0CL2, X.C0CL8
            public void LJJJJ() {
                KtvVideoManager ktvVideoManager = this.a;
                ktvVideoManager.r = false;
                ktvVideoManager.s = false;
                AnchorInviteOpenCameraDialog anchorInviteOpenCameraDialog = ktvVideoManager.o;
                if (anchorInviteOpenCameraDialog != null) {
                    anchorInviteOpenCameraDialog.dismiss();
                }
                Disposable disposable = this.a.f6745m;
                if (disposable != null) {
                    disposable.dispose();
                }
            }

            @Override // X.C0CIM, X.C0CL2
            public void R1() {
                KtvVideoManager ktvVideoManager = this.a;
                ktvVideoManager.z = 0L;
                ktvVideoManager.x = 0L;
                ktvVideoManager.A = false;
                ktvVideoManager.j.LIZ(new C315940CJx(ktvVideoManager.LJIIZILJ().LIZIZ));
            }

            @Override // X.C0CIM, X.C0CL2
            public void i8() {
                KtvVideoManager ktvVideoManager = this.a;
                if (ktvVideoManager.x > 0) {
                    AbstractC658900Pm9 abstractC658900Pm9LJIIZILJ = ktvVideoManager.LJIIZILJ();
                    abstractC658900Pm9LJIIZILJ.getClass();
                    if (abstractC658900Pm9LJIIZILJ instanceof C658920PmB) {
                        KtvVideoManager ktvVideoManager2 = this.a;
                        long j = ktvVideoManager2.z / 1000;
                        long jCurrentTimeMillis = System.currentTimeMillis();
                        KtvVideoManager ktvVideoManager3 = this.a;
                        ktvVideoManager2.z = j + (jCurrentTimeMillis - ktvVideoManager3.x);
                        ktvVideoManager3.x = 0L;
                    }
                }
                KtvVideoManager ktvVideoManager4 = this.a;
                ktvVideoManager4.j.LIZ(new C315950CJy(ktvVideoManager4.LJIIZILJ().LIZIZ));
            }
        };
        this.B = r8;
        BusinessDegradeStrategy degradeStrategy = BusinessDegradeStrategy.Companion.getDegradeStrategy("ktv_video_preview");
        if (degradeStrategy != null) {
            degradeStrategy.addDegradeCb(new ALambdaS943S0100000_6(this, 16));
        } else {
            degradeStrategy = null;
        }
        this.C = degradeStrategy;
        boolean zLJJJJI = C309430Bxq.LJJJJI(room, z);
        if (zLJJJJI) {
            Disposable disposableSubscribe4 = RxBus.LIZJ().LIZIZ(C04O3.class).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS94S0100000_6((Function1) new ALambdaS890S0100000_6(this, 600), 352));
            if (disposableSubscribe4 != null) {
                compositeDisposable.add(disposableSubscribe4);
            }
            Disposable disposableSubscribe5 = RxBus.LIZJ().LIZIZ(C0CMH.class).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS94S0100000_6((Function1) new ALambdaS890S0100000_6(this, 601), 352));
            if (disposableSubscribe5 != null) {
                compositeDisposable.add(disposableSubscribe5);
            }
            Disposable disposableSubscribe6 = RxBus.LIZJ().LIZIZ(C312210C5o.class).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS94S0100000_6((Function1) new ALambdaS890S0100000_6(this, 602), 352));
            if (disposableSubscribe6 != null) {
                compositeDisposable.add(disposableSubscribe6);
            }
            Disposable disposableSubscribe7 = RxBus.LIZJ().LIZIZ(C0CKJ.class).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS94S0100000_6((Function1) new ALambdaS890S0100000_6(this, 603), 352));
            if (disposableSubscribe7 != null) {
                compositeDisposable.add(disposableSubscribe7);
            }
            InterfaceC1616790s4A<?> interfaceC1616790s4AStageChangeToIdleEvent = ((IKtvService) ServiceManager.LJIIJ(IKtvService.class)).stageChangeToIdleEvent();
            if (interfaceC1616790s4AStageChangeToIdleEvent != null && (publishSubjectOnEvent3 = interfaceC1616790s4AStageChangeToIdleEvent.onEvent()) != null && (disposableSubscribe3 = publishSubjectOnEvent3.subscribe(new AConsumerS94S0100000_6((Function1) new ALambdaS890S0100000_6(this, 604), 352))) != null) {
                compositeDisposable.add(disposableSubscribe3);
            }
            InterfaceC1616790s4A<?> interfaceC1616790s4AStageChangeToPreparedEvent = ((IKtvService) ServiceManager.LJIIJ(IKtvService.class)).stageChangeToPreparedEvent();
            if (interfaceC1616790s4AStageChangeToPreparedEvent != null && (publishSubjectOnEvent2 = interfaceC1616790s4AStageChangeToPreparedEvent.onEvent()) != null && (disposableSubscribe2 = publishSubjectOnEvent2.subscribe(new AConsumerS94S0100000_6((Function1) new ALambdaS890S0100000_6(this, 598), 352))) != null) {
                compositeDisposable.add(disposableSubscribe2);
            }
            rtcManager.LJIILJJIL(r8);
            IMessageManager iMessageManager = (IMessageManager) dataCenter.get("data_message_manager", (String) null);
            if (iMessageManager != null) {
                iMessageManager.addMessageListener(MessageType.LINKER.getIntType(), this);
            }
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ktv video roomAbMap ");
        sb.append(room.getAnchorABMap());
        sb.append(' ');
        sb.append(zLJJJJI);
        ALogger.i("ttlive_link_camera", StringBuilderCache.release(sb));
        ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).addBusinessDegradeStrategy(degradeStrategy);
        InterfaceC1616790s4A<?> interfaceC1616790s4AKtvStageReadyEvent = ((IKtvService) ServiceManager.LJIIJ(IKtvService.class)).ktvStageReadyEvent();
        if (interfaceC1616790s4AKtvStageReadyEvent != null && (publishSubjectOnEvent = interfaceC1616790s4AKtvStageReadyEvent.onEvent()) != null && (disposableSubscribe = publishSubjectOnEvent.subscribe(new AConsumerS94S0100000_6((Function1) new ALambdaS890S0100000_6(this, 599), 352))) != null) {
            compositeDisposable.add(disposableSubscribe);
        }
        RxBus.LIZJ().LIZ(new C8157030m(0));
    }
}
