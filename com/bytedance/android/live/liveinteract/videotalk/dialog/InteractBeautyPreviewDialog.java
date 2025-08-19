package com.bytedance.android.live.liveinteract.videotalk.dialog;

import X.C05F3;
import X.C0C2X;
import X.C0C3C;
import X.C0C5M;
import X.C0C5U;
import X.C0C76;
import X.C0C77;
import X.C0C78;
import X.C0C7H;
import X.C0CCE;
import X.C0CJY;
import X.C0Q6W;
import X.C1627510sLS;
import X.C1GK3;
import X.C1I65;
import X.C1I68;
import X.C20993716yq;
import X.C274780Aj3;
import X.C289910BHu;
import X.C309360Bxj;
import X.C309430Bxq;
import X.C310650Bzo;
import X.C311320C2d;
import X.C311510C2w;
import X.C312800C7v;
import X.C936650aNA;
import X.InterfaceC1698806eF;
import X.InterfaceC1702406ep;
import X.InterfaceC309940Byf;
import X.InterfaceC313390CAc;
import X.InterfaceC315710CJa;
import X.InterfaceC316240CLb;
import Y.AConsumerS94S0100000_6;
import android.app.Dialog;
import android.content.Context;
import android.graphics.Matrix;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.SurfaceView;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.Window;
import android.view.WindowManager;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.setting.LiveInfraPluginProperties;
import com.bytedance.android.live.link.IMultiLinkServiceExternal;
import com.bytedance.android.live.liveinteract.api.fulllink.InteractLinkFullLinkMonitor;
import com.bytedance.android.live.liveinteract.api.trace.MultiTraceData$TraceBusiness;
import com.bytedance.android.live.liveinteract.api.trace.MultiTraceData$TraceEvent;
import com.bytedance.android.live.liveinteract.digitavatar.videoavatar.VideoShowMode;
import com.bytedance.android.live.liveinteract.plantform.permission.model.LinkCheckResult;
import com.bytedance.android.live.liveinteract.plantform.permission.model.OperateType;
import com.bytedance.android.live.liveinteract.plantform.utils.TalkRoomLogUtils;
import com.bytedance.android.live.pk.audience.IMultiPkAudienceLinkOutService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livelinksdk.Client;
import com.bytedance.android.livesdk.LiveDialogFragment;
import com.bytedance.android.livesdk.config.VideoTalkRoomLinkTypeUtils;
import com.bytedance.android.livesdk.log.MiddlewareLiveLogger;
import com.bytedance.android.livesdk.sharedpref.PluginProperty;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.avframework.buffer.TextureBufferImpl;
import com.ss.avframework.buffer.VideoFrame;
import com.ss.avframework.livestreamv2.ILiveStream;
import com.ss.avframework.livestreamv2.RenderView;
import com.ss.avframework.livestreamv2.core.LiveCore;
import com.ss.avframework.opengl.RendererCommon;
import com.ss.avframework.utils.AVLog;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import javax.microedition.khronos.egl.EGLContext;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS890S0100000_6;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes52.dex */
public final class InteractBeautyPreviewDialog extends LiveDialogFragment {
    public static final C0C2X Companion = new C0C2X();
    public ByteBuffer blackFrameBuffer;
    public boolean cancelByClick;
    public boolean hasRecordCameraState;
    public boolean isDisableBackPressed;
    public boolean isSelfOnline;
    public C0C77 mCallback;
    public ILiveStream.ITextureFrameAvailableListener mFrameListener;
    public ViewGroup.LayoutParams mLinkViewLayoutParams;
    public ViewGroup mLinkViewParent;
    public LiveCore mLiveCore;
    public InterfaceC316240CLb mLiveVideoClient;
    public RenderView mRenderVideoSink;
    public int renderViewVisibility;
    public Disposable setVideoShowModeResultDispose;
    public boolean temp2AudioShowMode;
    public int videoCapture;
    public Map<Integer, View> _$_findViewCache = new LinkedHashMap();
    public String eventPage = "";
    public final CompositeDisposable compositeDisposable = new CompositeDisposable();
    public final InterfaceC1698806eF<Integer> mLinkStateObserver = new InterfaceC1698806eF() { // from class: X.0C75
        @Override // X.InterfaceC1698806eF
        public final void onChanged(Object obj) {
            if (this.a.isSelfOnline != C0C7H.LJIIJ().LJIIL()) {
                this.a.isSelfOnline = C0C7H.LJIIJ().LJIIL();
                this.a.dismiss();
            }
        }
    };
    public boolean isCameraOpen = true;
    public final C0C76 localFrameListener = new LiveCore.ILiveCoreVideoFrameAvailableListener() { // from class: X.0C76
        @Override // com.ss.avframework.livestreamv2.core.LiveCore.ILiveCoreVideoFrameAvailableListener
        public final void onI420FrameAvailable(ByteBuffer byteBuffer, int i, int i2, long j, Object... p4) {
            Intrinsics.checkNotNullParameter(p4, "p4");
        }

        @Override // com.ss.avframework.livestreamv2.ILiveStream.ITextureFrameAvailableListener
        public final void onTextureFrameAvailable(EGLContext eGLContext, int i, boolean z, int i2, int i3, long j, float[] fArr, Object... extraDatas) {
            Intrinsics.checkNotNullParameter(extraDatas, "extraDatas");
            Client rtcClient = this.a.getRtcClient();
            if (rtcClient != null) {
                rtcClient.LLJLLL(this.a.getBlackFrameBuffer(), j / 1000000, Arrays.copyOf(extraDatas, extraDatas.length));
            }
        }
    };

    @JvmStatic
    public static final InteractBeautyPreviewDialog newInstance(C0C77 c0c77, String str) {
        Companion.getClass();
        return C0C2X.LIZ(c0c77, str);
    }

    public final ByteBuffer getBlackFrameBuffer() {
        return this.blackFrameBuffer;
    }

    public final boolean isDisableBackPressed() {
        return this.isDisableBackPressed;
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment
    public boolean onBackPressed() {
        return this.isDisableBackPressed;
    }

    private final void releaseBlackFrame() {
        ByteBuffer byteBuffer = this.blackFrameBuffer;
        if (byteBuffer != null) {
            byteBuffer.clear();
        }
    }

    public void _$_clearFindViewByIdCache() {
        this._$_findViewCache.clear();
    }

    public final void restoreBeautyConfig() {
        InterfaceC313390CAc interfaceC313390CAc;
        InterfaceC316240CLb interfaceC316240CLb = this.mLiveVideoClient;
        if ((interfaceC316240CLb instanceof InterfaceC313390CAc) && (interfaceC313390CAc = (InterfaceC313390CAc) interfaceC316240CLb) != null) {
            interfaceC313390CAc.U();
        }
    }

    private final void stopLinkPreviewBlackFrame() {
        Client rtcClient = getRtcClient();
        if (rtcClient != null) {
            rtcClient.LLJI(false);
            rtcClient.LLILZIL(this.localFrameListener);
        }
        releaseBlackFrame();
    }

    public final Client getRtcClient() {
        InterfaceC309940Byf.o2.getClass();
        InterfaceC309940Byf interfaceC309940ByfLIZ = C312800C7v.LIZ();
        if (interfaceC309940ByfLIZ != null) {
            return interfaceC309940ByfLIZ.LJLLLLLL();
        }
        return null;
    }

    public final boolean isPkMode() {
        if (((IMultiLinkServiceExternal) ServiceManager.LJIIJ(IMultiLinkServiceExternal.class)).getPkServiceExternal().LJFF() == 1) {
            return true;
        }
        return false;
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onDetach() {
        InterfaceC316240CLb interfaceC316240CLb;
        super.onDetach();
        C0C77 c0c77 = this.mCallback;
        if ((c0c77 != null && !c0c77.LIZIZ()) || (interfaceC316240CLb = this.mLiveVideoClient) == null) {
            return;
        }
        interfaceC316240CLb.release();
    }

    public final void restoreBeautyConfig4Origin() {
        InterfaceC313390CAc interfaceC313390CAc;
        IMultiPkAudienceLinkOutService iMultiPkAudienceLinkOutService = (IMultiPkAudienceLinkOutService) ServiceManager.getService(IMultiPkAudienceLinkOutService.class);
        Object guestLinkViewNew = null;
        if (iMultiPkAudienceLinkOutService != null) {
            guestLinkViewNew = iMultiPkAudienceLinkOutService.getGuestLinkViewNew();
        }
        if ((guestLinkViewNew instanceof InterfaceC313390CAc) && (interfaceC313390CAc = (InterfaceC313390CAc) guestLinkViewNew) != null) {
            interfaceC313390CAc.U();
        }
    }

    private final void initSwitchCameraBtn() {
        View view_$_findCachedViewById = _$_findCachedViewById(R.id.zn5);
        if (view_$_findCachedViewById != null) {
            view_$_findCachedViewById.setVisibility(0);
        }
        View view_$_findCachedViewById2 = _$_findCachedViewById(R.id.zn5);
        if (view_$_findCachedViewById2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view_$_findCachedViewById2, C05F3.LIZ(500L, new ALambdaS890S0100000_6(this, 391)));
        }
    }

    private final void putLinkViewToParent() {
        View view;
        Object obj = this.mLiveVideoClient;
        if ((obj instanceof SurfaceView) && (view = (View) obj) != null) {
            ViewGroup viewGroup = (ViewGroup) _$_findCachedViewById(R.id.uho);
            if (viewGroup != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, view);
            }
            ViewGroup viewGroup2 = this.mLinkViewParent;
            if (viewGroup2 != null && view.getParent() == null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, this.mLinkViewLayoutParams);
                viewGroup2.addView(view);
            }
            this.mLinkViewParent = null;
        }
    }

    private final void removeLinkViewFromParent() {
        View view;
        ViewParent parent;
        Object obj = this.mLiveVideoClient;
        if ((obj instanceof SurfaceView) && (view = (View) obj) != null && (parent = view.getParent()) != null && (parent instanceof ViewGroup)) {
            ViewGroup viewGroup = (ViewGroup) parent;
            this.mLinkViewParent = viewGroup;
            this.mLinkViewLayoutParams = view.getLayoutParams();
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, view);
        }
    }

    private final void saveBeautyConfigs() {
        C0C78 c0c78;
        InterfaceC313390CAc interfaceC313390CAc;
        InterfaceC313390CAc interfaceC313390CAc2;
        InterfaceC316240CLb interfaceC316240CLb = this.mLiveVideoClient;
        Object guestLinkViewNew = null;
        if ((interfaceC316240CLb instanceof InterfaceC313390CAc) && (interfaceC313390CAc2 = (InterfaceC313390CAc) interfaceC316240CLb) != null) {
            interfaceC313390CAc2.LLIFFJFJJ();
        }
        IMultiPkAudienceLinkOutService iMultiPkAudienceLinkOutService = (IMultiPkAudienceLinkOutService) ServiceManager.getService(IMultiPkAudienceLinkOutService.class);
        if (iMultiPkAudienceLinkOutService != null) {
            guestLinkViewNew = iMultiPkAudienceLinkOutService.getGuestLinkViewNew();
        }
        if ((guestLinkViewNew instanceof InterfaceC313390CAc) && (interfaceC313390CAc = (InterfaceC313390CAc) guestLinkViewNew) != null) {
            interfaceC313390CAc.LLIFFJFJJ();
        }
        InterfaceC316240CLb interfaceC316240CLb2 = this.mLiveVideoClient;
        if ((interfaceC316240CLb2 instanceof C0C78) && (c0c78 = (C0C78) interfaceC316240CLb2) != null) {
            c0c78.LLIFFJFJJ();
        }
    }

    @Override // com.bytedance.android.livesdk.widget.LiveBottomSheetDialogFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onStart() {
        super.onStart();
        InterfaceC309940Byf.o2.getClass();
        InterfaceC309940Byf interfaceC309940ByfLIZ = C312800C7v.LIZ();
        if (interfaceC309940ByfLIZ != null && !interfaceC309940ByfLIZ.isEngineOn()) {
            InterfaceC316240CLb interfaceC316240CLb = this.mLiveVideoClient;
            if (interfaceC316240CLb instanceof InterfaceC313390CAc) {
                Intrinsics.checkNotNull(interfaceC316240CLb, "null cannot be cast to non-null type com.bytedance.android.live.broadcast.api.widget.IVideoTalkLinkView");
                ((InterfaceC313390CAc) interfaceC316240CLb).openCamera(0);
            }
        }
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onStop() {
        super.onStop();
        InterfaceC309940Byf.o2.getClass();
        InterfaceC309940Byf interfaceC309940ByfLIZ = C312800C7v.LIZ();
        if (interfaceC309940ByfLIZ != null && !interfaceC309940ByfLIZ.isEngineOn()) {
            InterfaceC316240CLb interfaceC316240CLb = this.mLiveVideoClient;
            if (interfaceC316240CLb instanceof InterfaceC313390CAc) {
                Intrinsics.checkNotNull(interfaceC316240CLb, "null cannot be cast to non-null type com.bytedance.android.live.broadcast.api.widget.IVideoTalkLinkView");
                ((InterfaceC313390CAc) interfaceC316240CLb).closeCamera();
            }
        }
    }

    public final void closeCameraIfNeed() {
        InterfaceC316240CLb interfaceC316240CLb = this.mLiveVideoClient;
        if (interfaceC316240CLb instanceof InterfaceC313390CAc) {
            Intrinsics.checkNotNull(interfaceC316240CLb, "null cannot be cast to non-null type com.bytedance.android.live.broadcast.api.widget.IVideoTalkLinkView");
            InterfaceC313390CAc interfaceC313390CAc = (InterfaceC313390CAc) interfaceC316240CLb;
            C0C77 c0c77 = this.mCallback;
            if (c0c77 != null && c0c77.LIZ() && this.hasRecordCameraState) {
                this.hasRecordCameraState = false;
                interfaceC313390CAc.getSurfaceView().setVisibility(this.renderViewVisibility);
                if (!this.isCameraOpen) {
                    interfaceC313390CAc.closeCamera();
                }
            }
        }
        InterfaceC316240CLb interfaceC316240CLb2 = this.mLiveVideoClient;
        if (interfaceC316240CLb2 instanceof C0C78) {
            Intrinsics.checkNotNull(interfaceC316240CLb2, "null cannot be cast to non-null type com.bytedance.android.live.broadcast.api.widget.IInteractVideoView");
            C0C78 c0c78 = (C0C78) interfaceC316240CLb2;
            C0C77 c0c772 = this.mCallback;
            if (c0c772 != null && c0c772.LIZ() && this.hasRecordCameraState) {
                this.hasRecordCameraState = false;
                c0c78.getSurfaceView().setVisibility(this.renderViewVisibility);
                if (!this.isCameraOpen) {
                    c0c78.closeCamera();
                }
            }
        }
    }

    public final void handleLinkWhenPreview() {
        InterfaceC313390CAc interfaceC313390CAc;
        if (getView() != null && ((Boolean) C0Q6W.y0.getValue(null, C0Q6W.LIZ[308])).booleanValue() && this.isSelfOnline) {
            C311320C2d.q.getClass();
            C311320C2d c311320C2dLIZ = C310650Bzo.LIZ();
            if (c311320C2dLIZ != null) {
                if (c311320C2dLIZ.bl1() == VideoShowMode.VIDEO || c311320C2dLIZ.bl1() == VideoShowMode.DIGIT_AVATAR) {
                    Disposable disposable = this.setVideoShowModeResultDispose;
                    if (disposable != null) {
                        disposable.dispose();
                    }
                    this.setVideoShowModeResultDispose = c311320C2dLIZ.gl1().onEvent().subscribe(new AConsumerS94S0100000_6((Function1) new ALambdaS890S0100000_6(this, 390), 185));
                    saveBeautyConfigs();
                    InterfaceC316240CLb interfaceC316240CLb = this.mLiveVideoClient;
                    if ((interfaceC316240CLb instanceof InterfaceC313390CAc) && (interfaceC313390CAc = (InterfaceC313390CAc) interfaceC316240CLb) != null) {
                        this.videoCapture = interfaceC313390CAc.getVideoCapture();
                    }
                    this.temp2AudioShowMode = true;
                    c311320C2dLIZ.o = true;
                    c311320C2dLIZ.p = "apply_from_avatar";
                    c311320C2dLIZ.ll1(VideoShowMode.AUDIO);
                }
            }
        }
    }

    public final void startLinkPreviewBlackFrameAsNeed() {
        Client rtcClient = getRtcClient();
        if (rtcClient != null) {
            VideoShowMode videoShowModeBl1 = null;
            if (((Boolean) C0Q6W.P3.getValue(null, C0Q6W.LIZ[480])).booleanValue() && this.isSelfOnline && !rtcClient.LJZI()) {
                C311320C2d.q.getClass();
                C311320C2d c311320C2dLIZ = C310650Bzo.LIZ();
                if (c311320C2dLIZ != null) {
                    videoShowModeBl1 = c311320C2dLIZ.bl1();
                }
                if (videoShowModeBl1 == VideoShowMode.AUDIO) {
                    Set<Long> set = InteractLinkFullLinkMonitor.LIZ;
                    C936650aNA.LIZIZ(MultiTraceData$TraceBusiness.MultiLink, MultiTraceData$TraceEvent.LinkMedia, "startLinkPreviewBlackFrame", 0, null, null, 112);
                    this.blackFrameBuffer = createBlackFrame(16, 16);
                    rtcClient.LLIZLLLIL(this.localFrameListener);
                    rtcClient.LLJI(true);
                }
            }
        }
    }

    public final void tryOpenCamera() {
        if (getView() == null) {
            return;
        }
        InterfaceC316240CLb interfaceC316240CLb = this.mLiveVideoClient;
        if (interfaceC316240CLb instanceof InterfaceC313390CAc) {
            Intrinsics.checkNotNull(interfaceC316240CLb, "null cannot be cast to non-null type com.bytedance.android.live.broadcast.api.widget.IVideoTalkLinkView");
            InterfaceC313390CAc interfaceC313390CAc = (InterfaceC313390CAc) interfaceC316240CLb;
            C0C77 c0c77 = this.mCallback;
            if (c0c77 != null && c0c77.LIZ()) {
                this.isCameraOpen = interfaceC313390CAc.LJJJLL();
                this.renderViewVisibility = interfaceC313390CAc.getSurfaceView().getVisibility();
                interfaceC313390CAc.openCamera(0);
                interfaceC313390CAc.getSurfaceView().setVisibility(0);
                this.hasRecordCameraState = true;
            }
        }
        InterfaceC316240CLb interfaceC316240CLb2 = this.mLiveVideoClient;
        if (interfaceC316240CLb2 instanceof C0C78) {
            Intrinsics.checkNotNull(interfaceC316240CLb2, "null cannot be cast to non-null type com.bytedance.android.live.broadcast.api.widget.IInteractVideoView");
            C0C78 c0c78 = (C0C78) interfaceC316240CLb2;
            C0C77 c0c772 = this.mCallback;
            if (c0c772 != null && c0c772.LIZ()) {
                this.isCameraOpen = c0c78.LJJJLL();
                this.renderViewVisibility = c0c78.getSurfaceView().getVisibility();
                c0c78.openCamera(1);
                c0c78.getSurfaceView().setVisibility(0);
                this.hasRecordCameraState = true;
            }
        }
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, com.bytedance.android.livesdk.widget.LiveBottomSheetDialogFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        InterfaceC313390CAc interfaceC313390CAc;
        C0C5U pkServiceExternal;
        C0C77 c0c77;
        C0C77 c0c772;
        super.onDestroyView();
        InterfaceC316240CLb interfaceC316240CLb = this.mLiveVideoClient;
        VideoShowMode videoShowModeBl1 = null;
        if (interfaceC316240CLb instanceof InterfaceC313390CAc) {
            interfaceC313390CAc = (InterfaceC313390CAc) interfaceC316240CLb;
        } else {
            interfaceC313390CAc = null;
        }
        if (interfaceC313390CAc != null) {
            interfaceC313390CAc.setBeautyPreviewStatus(false);
        }
        stopLinkPreviewBlackFrame();
        C0C7H.LJIIJ().LJIIIZ(this.mLinkStateObserver);
        closeCameraIfNeed();
        if (!((Boolean) C0Q6W.z0.getValue(null, C0Q6W.LIZ[309])).booleanValue() && !C309430Bxq.LJJJJIZL()) {
            putLinkViewToParent();
        } else {
            LiveCore liveCore = this.mLiveCore;
            if (liveCore != null) {
                liveCore.removeTextureFrameAvailableListener(this.mFrameListener);
            }
            RenderView renderView = this.mRenderVideoSink;
            if (renderView != null) {
                renderView.release();
            }
        }
        Disposable disposable = this.setVideoShowModeResultDispose;
        if (disposable != null) {
            disposable.dispose();
        }
        if (this.temp2AudioShowMode) {
            C311320C2d.q.getClass();
            C311320C2d c311320C2dLIZ = C310650Bzo.LIZ();
            if (c311320C2dLIZ != null) {
                videoShowModeBl1 = c311320C2dLIZ.bl1();
            }
            if (videoShowModeBl1 == VideoShowMode.AUDIO && (c0c772 = this.mCallback) != null) {
                c0c772.onCancel();
            }
        }
        IMultiLinkServiceExternal iMultiLinkServiceExternal = (IMultiLinkServiceExternal) ServiceManager.getService(IMultiLinkServiceExternal.class);
        if (iMultiLinkServiceExternal != null && (pkServiceExternal = iMultiLinkServiceExternal.getPkServiceExternal()) != null && pkServiceExternal.LJFF() == 1 && !this.cancelByClick && (c0c77 = this.mCallback) != null) {
            c0c77.onCancel();
        }
        this.compositeDisposable.clear();
        _$_clearFindViewByIdCache();
    }

    public final void initSurfaceView() {
        Object obj;
        InterfaceC316240CLb interfaceC316240CLb;
        InterfaceC313390CAc interfaceC313390CAc;
        C20993716yq surfaceView;
        if (getView() == null) {
            return;
        }
        C0C77 c0c77 = this.mCallback;
        LiveCore liveCore = null;
        if (c0c77 != null && (surfaceView = c0c77.getSurfaceView()) != null) {
            obj = surfaceView.LIZIZ;
        } else {
            obj = null;
        }
        if (obj instanceof InterfaceC316240CLb) {
            interfaceC316240CLb = (InterfaceC316240CLb) obj;
        } else {
            interfaceC316240CLb = null;
        }
        this.mLiveVideoClient = interfaceC316240CLb;
        if (interfaceC316240CLb instanceof InterfaceC313390CAc) {
            interfaceC313390CAc = (InterfaceC313390CAc) interfaceC316240CLb;
        } else {
            interfaceC313390CAc = null;
        }
        if (interfaceC313390CAc != null) {
            interfaceC313390CAc.setBeautyPreviewStatus(true);
        }
        if (!((Boolean) C0Q6W.z0.getValue(null, C0Q6W.LIZ[309])).booleanValue() && !C309430Bxq.LJJJJIZL()) {
            if (this.mLiveVideoClient instanceof SurfaceView) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("parent when viewcreated: ");
                Object obj2 = this.mLiveVideoClient;
                Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type android.view.SurfaceView");
                sb.append(((View) obj2).getParent());
                ALogger.e("InteractBeautyPreviewDialog", StringBuilderCache.release(sb));
                if (getView() == null) {
                    return;
                }
                View view_$_findCachedViewById = _$_findCachedViewById(R.id.uho);
                if (view_$_findCachedViewById != null) {
                    view_$_findCachedViewById.setVisibility(0);
                }
                removeLinkViewFromParent();
                if (!VideoTalkRoomLinkTypeUtils.checkScene(C309430Bxq.LJ()) || !VideoTalkRoomLinkTypeUtils.checkSetting()) {
                    Object obj3 = this.mLiveVideoClient;
                    Intrinsics.checkNotNull(obj3, "null cannot be cast to non-null type android.view.SurfaceView");
                    ((SurfaceView) obj3).setZOrderOnTop(true);
                }
                ViewGroup viewGroup = (ViewGroup) _$_findCachedViewById(R.id.uho);
                if (viewGroup != null) {
                    Object obj4 = this.mLiveVideoClient;
                    Intrinsics.checkNotNull(obj4, "null cannot be cast to non-null type android.view.SurfaceView");
                    viewGroup.addView((View) obj4);
                }
            }
        } else {
            SurfaceView surfaceView2 = new SurfaceView(getContext());
            ViewGroup viewGroup2 = (ViewGroup) _$_findCachedViewById(R.id.uho);
            if (viewGroup2 != null) {
                viewGroup2.addView(surfaceView2);
            }
            if (!VideoTalkRoomLinkTypeUtils.checkScene(C309430Bxq.LJ()) || !VideoTalkRoomLinkTypeUtils.checkSetting()) {
                surfaceView2.setZOrderOnTop(true);
            }
            this.mRenderVideoSink = new RenderView(surfaceView2);
            InterfaceC316240CLb interfaceC316240CLb2 = this.mLiveVideoClient;
            if (interfaceC316240CLb2 != null) {
                liveCore = interfaceC316240CLb2.getLiveCore();
            }
            this.mLiveCore = liveCore;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("use single view mode live core ");
            sb2.append(this.mLiveCore);
            ALogger.d("InteractBeautyPreviewDialog", StringBuilderCache.release(sb2));
            ILiveStream.ITextureFrameAvailableListener iTextureFrameAvailableListener = new ILiveStream.ITextureFrameAvailableListener() { // from class: X.0Ocm
                @Override // com.ss.avframework.livestreamv2.ILiveStream.ITextureFrameAvailableListener
                public final void onTextureFrameAvailable(EGLContext eGLContext, int i, boolean z, int i2, int i3, long j, float[] fArr, Object[] objArr) {
                    VideoFrame.TextureBuffer.Type type;
                    Matrix matrixConvertMatrixToAndroidGraphicsMatrix = RendererCommon.convertMatrixToAndroidGraphicsMatrix(fArr);
                    Intrinsics.checkNotNullExpressionValue(matrixConvertMatrixToAndroidGraphicsMatrix, "convertMatrixToAndroidGraphicsMatrix(...)");
                    if (z) {
                        type = VideoFrame.TextureBuffer.Type.OES;
                    } else {
                        type = VideoFrame.TextureBuffer.Type.RGB;
                    }
                    VideoFrame videoFrame = new VideoFrame(new TextureBufferImpl(i2, i3, type, i, matrixConvertMatrixToAndroidGraphicsMatrix, new TextureBufferImpl.ToI420Interface() { // from class: X.0Oco
                        @Override // com.ss.avframework.buffer.TextureBufferImpl.ToI420Interface
                        public final VideoFrame.I420Buffer toI420(VideoFrame.TextureBuffer textureBuffer) {
                            return null;
                        }
                    }, new Runnable() { // from class: X.0Ocn
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            AVLog.ioi("InteractBeautyPreviewDialog", "buffer release");
                        }
                    }), 0, 0L);
                    RenderView renderView = this.a.mRenderVideoSink;
                    if (renderView != null) {
                        renderView.onFrame(videoFrame);
                    }
                    videoFrame.release();
                }
            };
            this.mFrameListener = iTextureFrameAvailableListener;
            LiveCore liveCore2 = this.mLiveCore;
            if (liveCore2 != null) {
                liveCore2.addTextureFrameAvailableListener(iTextureFrameAvailableListener);
            }
        }
        if (C309430Bxq.LJJIJL() && C0C3C.LIZ.getValue().booleanValue()) {
            initSwitchCameraBtn();
        }
        startLinkPreviewBlackFrameAsNeed();
    }

    public final void setBlackFrameBuffer(ByteBuffer byteBuffer) {
        this.blackFrameBuffer = byteBuffer;
    }

    public final void setDisableBackPressed(boolean z) {
        this.isDisableBackPressed = z;
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setStyle(1, R.style.__res_0x7f120c0d);
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, com.bytedance.android.livesdk.widget.LiveBottomSheetDialogFragment, androidx.fragment.app.DialogFragment
    public Dialog onCreateDialog(Bundle bundle) {
        Dialog dialogOnCreateDialog = super.onCreateDialog(bundle);
        if (dialogOnCreateDialog != null) {
            dialogOnCreateDialog.setCanceledOnTouchOutside(true);
        }
        return dialogOnCreateDialog;
    }

    public View _$_findCachedViewById(int i) {
        if (this._$_findViewCache == null) {
            this._$_findViewCache = new LinkedHashMap();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = this._$_findViewCache.get(Integer.valueOf(i));
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            View view = getView();
            if (view != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, i)) != null) {
                this._$_findViewCache.put(Integer.valueOf(i), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            } else {
                return null;
            }
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    public final void checkPermission(InterfaceC315710CJa<LinkCheckResult> interfaceC315710CJa) {
        Context context = getContext();
        if (context != null) {
            OperateType operateType = OperateType.APPLY;
            ArrayList arrayList = new ArrayList();
            arrayList.add(new C1I68(context, operateType, 1, false));
            arrayList.add(new C1GK3(context, operateType, 1));
            arrayList.add(new C1I65(context, operateType, 1));
            C0CJY.LIZ(arrayList).LIZIZ(interfaceC315710CJa);
        }
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle bundle) {
        Window window;
        super.onActivityCreated(bundle);
        Dialog dialog = getDialog();
        if (dialog != null && (window = dialog.getWindow()) != null) {
            WindowManager.LayoutParams attributes = window.getAttributes();
            attributes.width = -1;
            attributes.height = -1;
            window.setAttributes(attributes);
            window.setBackgroundDrawable(new ColorDrawable(0));
            window.setGravity(80);
        }
    }

    public final void handleConfirmAction(C1627510sLS c1627510sLS) {
        String str;
        C0CCE value;
        C0C5M c0c5mLJJIII;
        List<Integer> list;
        C0CCE value2;
        C0C5M c0c5mLJJIII2;
        this.cancelByClick = true;
        closeCameraIfNeed();
        dismiss();
        C0C77 c0c77 = this.mCallback;
        if (c0c77 != null) {
            c0c77.onConfirm();
        }
        PluginProperty<Boolean> pluginProperty = LiveInfraPluginProperties.LIVE_INTERACT_BEAUTY_PREVIEW_HAS_SHOWN;
        Boolean bool = Boolean.TRUE;
        pluginProperty.getClass();
        C289910BHu.LJ(pluginProperty, bool);
        HashMap map = new HashMap();
        map.put("live_type", "video_live");
        InterfaceC1702406ep<C0CCE> interfaceC1702406epLLIIZ = C309360Bxj.LJII(c1627510sLS).LLIIZ();
        if (interfaceC1702406epLLIIZ != null && (value2 = interfaceC1702406epLLIIZ.getValue()) != null && (c0c5mLJJIII2 = value2.LJJIII()) != null) {
            TalkRoomLogUtils.LJLIIL(Integer.valueOf(c0c5mLJJIII2.LIZ), null, map);
        }
        InterfaceC1702406ep<C0CCE> interfaceC1702406epLLIIZ2 = C309360Bxj.LJII(c1627510sLS).LLIIZ();
        if (interfaceC1702406epLLIIZ2 != null && (value = interfaceC1702406epLLIIZ2.getValue()) != null && (c0c5mLJJIII = value.LJJIII()) != null && (list = c0c5mLJJIII.LIZIZ) != null && list.contains(1)) {
            map.put("play_type", "video_friend");
        }
        if (C0C7H.LJIIJ().LJIIL()) {
            str = "linking";
        } else {
            str = "before_link";
        }
        map.put("show_scene", str);
        map.put("button_name", ((TextView) _$_findCachedViewById(R.id.tv_confirm)).getText().toString());
        C311510C2w.LIZ(map);
        MiddlewareLiveLogger.inst().sendLog("livesdk_guest_connection_user_camera_start", map, IRoom.class, C274780Aj3.class);
    }

    private final ByteBuffer createBlackFrame(int i, int i2) {
        int i3 = i * i2;
        int i4 = i3 / 4;
        ByteBuffer byteBufferAllocateDirect = ByteBuffer.allocateDirect((i4 * 2) + i3);
        for (int i5 = 0; i5 < i3; i5++) {
            byteBufferAllocateDirect.put((byte) 0);
        }
        for (int i6 = 0; i6 < i4; i6++) {
            byteBufferAllocateDirect.put(Byte.MIN_VALUE);
        }
        for (int i7 = 0; i7 < i4; i7++) {
            byteBufferAllocateDirect.put(Byte.MIN_VALUE);
        }
        byteBufferAllocateDirect.rewind();
        Intrinsics.checkNotNull(byteBufferAllocateDirect);
        return byteBufferAllocateDirect;
    }

    /* JADX WARN: Removed duplicated region for block: B:111:0x0244  */
    @Override // com.bytedance.android.livesdk.LiveDialogFragment, com.bytedance.android.livesdk.widget.LiveBottomSheetDialogFragment, androidx.fragment.app.Fragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void onViewCreated(android.view.View r11, android.os.Bundle r12) {
        /*
            Method dump skipped, instructions count: 583
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.liveinteract.videotalk.dialog.InteractBeautyPreviewDialog.onViewCreated(android.view.View, android.os.Bundle):void");
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d39b2, viewGroup, false);
    }
}
