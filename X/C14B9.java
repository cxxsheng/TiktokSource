package X;

import Y.AObjectS170S0100000_33;
import Y.AObjectS177S0100000_40;
import Y.ATListenerS635S0100000_29;
import android.graphics.SurfaceTexture;
import android.os.Handler;
import android.view.Surface;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import android.view.TextureView;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelProvider;
import com.GlobalProxyLancet;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent;
import com.ss.android.ugc.aweme.ad.base.lifecycle.player.AdFeedPlayerVM;
import com.ss.android.ugc.aweme.ad.base.log.AdALogHelper;
import com.ss.android.ugc.aweme.commercialize.feed.CommonFeedComponentEnum;
import com.ss.android.ugc.aweme.commercialize.feed.ad3dvideo.AdPerfect3dVideoSizeExp;
import com.ss.android.ugc.aweme.commercialize.utils.CommonAdDataBaseUtils;
import com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder;
import com.ss.android.ugc.aweme.feed.model.AdPerfect3DVideoResource;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.feed.model.CommerceConfigData;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.player.base.IFeedPlayerAbility;
import com.ss.android.ugc.aweme.share.viewmodel.FeedPanelStateViewModel;
import com.ss.android.ugc.aweme.video.IPlayerManager;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import com.xiaomi.mipush.sdk.Constants;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.List;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.14B9, reason: invalid class name */
/* loaded from: classes36.dex */
public final class C14B9 extends BaseAdFeedComponent {
    public final String A;
    public VideoItemParams B;
    public final List<Pair<Integer, Integer>> C;
    public final Handler D;
    public IPlayerManager E;
    public final ViewGroup F;
    public ViewGroup G;
    public View H;
    public Surface I;

    /* renamed from: J, reason: collision with root package name */
    public ViewGroup.LayoutParams f4145J;
    public boolean K;
    public boolean L;
    public FeedPanelStateViewModel M;
    public final int N;

    /* renamed from: O, reason: collision with root package name */
    public final int f4146O;
    public final int P;
    public int Q;
    public int R;
    public final AObjectS177S0100000_40 S;
    public final AObjectS177S0100000_40 T;
    public final AObjectS170S0100000_33 U;
    public final C14BF V;
    public final C20070213Yb W;

    @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent
    public final InterfaceC944310aZW LJJL() {
        return CommonFeedComponentEnum.PERFECT_3D_VIDEO;
    }

    public final boolean LJJLIIIJL() {
        IFeedViewHolder iFeedViewHolder;
        Object objLIZIZ = this.a.LIZIZ();
        if ((objLIZIZ instanceof IFeedViewHolder) && (iFeedViewHolder = (IFeedViewHolder) objLIZIZ) != null && iFeedViewHolder.getVideoItemParams() != null && iFeedViewHolder.getVideoItemParams().mBaseFeedPlayerView != null) {
            return iFeedViewHolder.getVideoItemParams().mBaseFeedPlayerView.LJIIL();
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent, com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedLifecycleDispatcher
    public final void LJJJJL() {
        IFeedPlayerAbility feedPlayerAbility;
        MutableLiveData<Boolean> commentPanelShowing;
        C1673830tYA<String> c1673830tYA;
        C1673830tYA<C929260aBF> c1673830tYA2;
        super.LJJJJL();
        ((ArrayList) this.C).clear();
        C1673740tY1 c1673740tY1 = this.b;
        if (c1673740tY1 != null && (c1673830tYA2 = c1673740tY1.j) != null) {
            c1673830tYA2.removeObserver(this.S);
        }
        AdFeedPlayerVM adFeedPlayerVM = this.d;
        if (adFeedPlayerVM != null && (c1673830tYA = adFeedPlayerVM.d) != null) {
            c1673830tYA.removeObserver(this.T);
        }
        FeedPanelStateViewModel feedPanelStateViewModel = this.M;
        if (feedPanelStateViewModel != null && (commentPanelShowing = feedPanelStateViewModel.getCommentPanelShowing()) != null) {
            commentPanelShowing.removeObserver(this.U);
        }
        VideoItemParams videoItemParams = this.B;
        if (videoItemParams != null && (feedPlayerAbility = videoItemParams.getFeedPlayerAbility()) != null) {
            feedPlayerAbility.LJII(this.V);
        }
        this.I = null;
        ViewGroup viewGroup = this.G;
        if (viewGroup != null) {
            ViewExtensionsKt.LJIIIZ(viewGroup);
        }
    }

    @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent, com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedLifecycleDispatcher
    public final void LJJIJLIJ() {
        Aweme aweme;
        List<CommerceConfigData> commerceConfigDataList;
        FeedPanelStateViewModel feedPanelStateViewModel;
        TextureView textureView;
        ViewGroup viewGroup;
        ViewGroup viewGroup2;
        IFeedPlayerAbility feedPlayerAbility;
        C1673830tYA<String> c1673830tYA;
        C1673830tYA<C929260aBF> c1673830tYA2;
        MutableLiveData<Boolean> commentPanelShowing;
        List<String> interactionDisableTime;
        IFeedViewHolder iFeedViewHolder;
        super.LJJIJLIJ();
        this.E = C1690690tzM.LIZJ();
        ((ArrayList) this.C).clear();
        this.Q = 0;
        this.R = 0;
        Object objLIZIZ = this.a.LIZIZ();
        if ((objLIZIZ instanceof IFeedViewHolder) && (iFeedViewHolder = (IFeedViewHolder) objLIZIZ) != null) {
            this.B = iFeedViewHolder.getVideoItemParams();
        }
        Fragment fragment = this.a.getFragment();
        if (fragment != null && (aweme = this.a.getAweme()) != null && (commerceConfigDataList = aweme.getCommerceConfigDataList()) != null) {
            ViewModelProvider viewModelProviderLIZIZ = C951690alQ.LIZIZ(fragment.getActivity(), null, true);
            if (viewModelProviderLIZIZ != null) {
                feedPanelStateViewModel = (FeedPanelStateViewModel) viewModelProviderLIZIZ.get(FeedPanelStateViewModel.class);
            } else {
                feedPanelStateViewModel = null;
            }
            this.M = feedPanelStateViewModel;
            for (CommerceConfigData commerceConfigData : commerceConfigDataList) {
                if (commerceConfigData.getType() == 20) {
                    AdPerfect3DVideoResource adPerfect3DVideoResource = (AdPerfect3DVideoResource) commerceConfigData.getData(AdPerfect3DVideoResource.class);
                    if (adPerfect3DVideoResource != null && (interactionDisableTime = adPerfect3DVideoResource.getInteractionDisableTime()) != null) {
                        for (String str : interactionDisableTime) {
                            if (str != null && str.length() != 0) {
                                List listSplit$default = StringsKt__StringsKt.split$default((CharSequence) str, new String[]{Constants.ACCEPT_TIME_SEPARATOR_SP}, false, 0, 6, (Object) null);
                                if (listSplit$default.size() >= 2) {
                                    ((ArrayList) this.C).add(new Pair(Integer.valueOf(Integer.parseInt((String) listSplit$default.get(0))), Integer.valueOf(Integer.parseInt((String) listSplit$default.get(1)))));
                                }
                            }
                        }
                    } else {
                        return;
                    }
                }
            }
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
            FrameLayout frameLayout = new FrameLayout(this.a.getContext());
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(frameLayout, layoutParams);
            this.G = frameLayout;
            GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(frameLayout, new ATListenerS635S0100000_29(this, 0));
            if (LJJLIIIJL()) {
                SurfaceView surfaceView = new SurfaceView(this.a.getContext(), null);
                this.H = surfaceView;
                surfaceView.setZOrderMediaOverlay(true);
                surfaceView.getHolder().setFormat(-2);
                surfaceView.setZOrderOnTop(true);
                SurfaceHolder holder = surfaceView.getHolder();
                SurfaceHolder.Callback callback = new SurfaceHolder.Callback() { // from class: X.14BA
                    public AsyncContext _async_context;

                    @Override // android.view.SurfaceHolder.Callback
                    public final void surfaceDestroyed(SurfaceHolder holder2) {
                        Intrinsics.checkNotNullParameter(holder2, "holder");
                        this.a.L = false;
                    }

                    @Override // android.view.SurfaceHolder.Callback
                    public final void surfaceCreated(SurfaceHolder holder2) {
                        boolean zReplay = CallbackContextCarrier.replay(this._async_context);
                        try {
                            Intrinsics.checkNotNullParameter(holder2, "holder");
                            C14B9 c14b9 = this.a;
                            c14b9.L = true;
                            if (c14b9.f && !c14b9.K) {
                                c14b9.LJJLIIIJLJLI(true);
                            }
                        } finally {
                            CallbackContextCarrier.restore(zReplay);
                        }
                    }

                    @Override // android.view.SurfaceHolder.Callback
                    public final void surfaceChanged(SurfaceHolder holder2, int i, int i2, int i3) {
                        C14B9 c14b9;
                        int i4;
                        int i5;
                        Intrinsics.checkNotNullParameter(holder2, "holder");
                        if (CommonAdDataBaseUtils.LJJJJJL(this.a.a.getEventType()) && (i4 = (c14b9 = this.a).Q) > 0 && (i5 = c14b9.R) > 0) {
                            if (i4 != i2 || i5 != i3) {
                                c14b9.LJJLIIIJLLLLLLLZ(i4, i5, c14b9.P);
                            }
                        }
                    }
                };
                CallbackContextCarrier.captureAndSet(callback);
                holder.addCallback(callback);
            } else {
                TextureView textureView2 = new TextureView(this.a.getContext(), null);
                this.H = textureView2;
                textureView2.setOpaque(false);
                View view = this.H;
                if ((view instanceof TextureView) && (textureView = (TextureView) view) != null) {
                    textureView.setSurfaceTextureListener(new TextureView.SurfaceTextureListener() { // from class: X.14BC
                        @Override // android.view.TextureView.SurfaceTextureListener
                        public final boolean onSurfaceTextureDestroyed(SurfaceTexture surface) {
                            Intrinsics.checkNotNullParameter(surface, "surface");
                            return true;
                        }

                        @Override // android.view.TextureView.SurfaceTextureListener
                        public final void onSurfaceTextureSizeChanged(SurfaceTexture surface, int i, int i2) {
                            Intrinsics.checkNotNullParameter(surface, "surface");
                        }

                        @Override // android.view.TextureView.SurfaceTextureListener
                        public final void onSurfaceTextureUpdated(SurfaceTexture surface) {
                            Intrinsics.checkNotNullParameter(surface, "surface");
                        }

                        @Override // android.view.TextureView.SurfaceTextureListener
                        public final void onSurfaceTextureAvailable(SurfaceTexture surface, int i, int i2) {
                            Intrinsics.checkNotNullParameter(surface, "surface");
                            this.a.I = new Surface(surface);
                            C14B9 c14b9 = this.a;
                            if (c14b9.f && !c14b9.K) {
                                c14b9.LJJLIIIJLJLI(true);
                            }
                        }
                    });
                }
            }
            FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-1, -1, 17);
            View view2 = this.H;
            if ((view2 == null || view2.getParent() == null) && (viewGroup = this.G) != null) {
                viewGroup.addView(this.H, layoutParams2);
            }
            ViewGroup viewGroup3 = this.G;
            if ((viewGroup3 == null || viewGroup3.getParent() == null) && (viewGroup2 = this.F) != null) {
                viewGroup2.addView(this.G);
            }
            FeedPanelStateViewModel feedPanelStateViewModel2 = this.M;
            if (feedPanelStateViewModel2 != null && (commentPanelShowing = feedPanelStateViewModel2.getCommentPanelShowing()) != null) {
                commentPanelShowing.observe(fragment, this.U);
            }
            C1673740tY1 c1673740tY1 = this.b;
            if (c1673740tY1 != null && (c1673830tYA2 = c1673740tY1.j) != null) {
                c1673830tYA2.observe(fragment, this.S, false);
            }
            AdFeedPlayerVM adFeedPlayerVM = this.d;
            if (adFeedPlayerVM != null && (c1673830tYA = adFeedPlayerVM.d) != null) {
                c1673830tYA.observe(fragment, this.T, false);
            }
            VideoItemParams videoItemParams = this.B;
            if (videoItemParams != null && (feedPlayerAbility = videoItemParams.getFeedPlayerAbility()) != null) {
                feedPlayerAbility.LJ(this.V);
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v12, types: [X.14BF] */
    /* JADX WARN: Type inference failed for: r0v13, types: [X.14BE] */
    public C14B9(C146D provider) {
        super(provider);
        Intrinsics.checkNotNullParameter(provider, "provider");
        this.A = "Perfect3DVideoComponent";
        this.C = new ArrayList();
        this.D = provider.LJIIIIZZ(0, null);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(provider.getRootView(), R.id._4ql_res_0x7f0ac745);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.F = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        this.N = 2;
        this.f4146O = 3;
        this.P = 4;
        this.S = new AObjectS177S0100000_40(this, 1);
        this.T = new AObjectS177S0100000_40(this, 0);
        this.U = new AObjectS170S0100000_33(this, 0);
        this.V = new InterfaceC20176913qO() { // from class: X.14BF
            @Override // X.InterfaceC20176913qO
            public final void onSurfaceAvailable(int i, int i2) {
            }

            @Override // X.InterfaceC20176913qO
            public final void onSurfaceAvailable(InterfaceC20093313cu interfaceC20093313cu, Surface surface, int i, int i2) {
            }

            @Override // X.InterfaceC20176913qO
            public final void onSurfaceDestroyed() {
            }

            @Override // X.InterfaceC20176913qO
            public final void onSurfaceDestroyed(InterfaceC20093313cu interfaceC20093313cu, Surface surface) {
            }

            @Override // X.InterfaceC20176913qO
            public final void onSurfaceTextureUpdated(InterfaceC20093313cu interfaceC20093313cu, SurfaceTexture surfaceTexture) {
            }

            @Override // X.InterfaceC20176913qO
            public final /* synthetic */ void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
            }

            @Override // X.InterfaceC20176913qO
            public final void onSurfaceTextureSizeChanged(int i, int i2) {
                C14B9 c14b9 = this.a;
                c14b9.Q = i;
                c14b9.R = i2;
                c14b9.LJJLIIIJLLLLLLLZ(i, i2, c14b9.N);
            }

            @Override // X.InterfaceC20176913qO
            public final void onSurfaceTextureSizeChanged(InterfaceC20093313cu interfaceC20093313cu, Surface surface, int i, int i2) {
                onSurfaceTextureSizeChanged(i, i2);
            }
        };
        this.W = new C20070213Yb(new InterfaceC20071413Yn() { // from class: X.14BE
            @Override // X.InterfaceC20071413Yn
            public final void onFrame(final ByteBuffer byteBuffer, final int i, final int i2) {
                final C14B9 c14b9 = this.LIZ;
                c14b9.D.post(new Runnable() { // from class: X.14BB
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        View view;
                        c14b9.LJJLIIIJLJLI(true);
                        if (byteBuffer != null) {
                            C14B9 c14b92 = c14b9;
                            int i3 = i;
                            int i4 = i2;
                            View view2 = c14b92.H;
                            if (view2 != null && view2.getParent() != null) {
                                View view3 = c14b92.H;
                                if (view3 != null && i3 == view3.getWidth() && (view = c14b92.H) != null && i4 == view.getHeight()) {
                                    return;
                                }
                                FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(i3, i4, 17);
                                View view4 = c14b92.H;
                                if (view4 != null) {
                                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view4, layoutParams);
                                }
                                c14b92.LJJLIIIJJIZ(i3, i4, c14b92.f4146O);
                            }
                        }
                    }
                });
            }
        });
    }

    public final void LJJLIIIJLJLI(boolean z) {
        TextureView textureView;
        View view;
        ViewGroup viewGroup;
        SurfaceView surfaceView;
        String aid;
        Surface surface;
        int i;
        String aid2;
        View view2;
        ViewGroup viewGroup2;
        ViewParent parent = null;
        if (z && this.f4145J != null && (((view2 = this.H) == null || view2.getParent() == null) && (viewGroup2 = this.G) != null)) {
            viewGroup2.addView(this.H, this.f4145J);
        }
        View view3 = this.H;
        if (view3 instanceof TextureView) {
            textureView = (TextureView) view3;
        } else {
            textureView = null;
        }
        int i2 = 1;
        if (textureView != null && textureView.getSurfaceTexture() != null && (surface = this.I) != null) {
            if (this.K == z) {
                return;
            }
            if (z) {
                i = 1;
            } else {
                i = 2;
            }
            C20071313Ym c20071313Ym = new C20071313Ym(surface, i);
            IPlayerManager iPlayerManager = this.E;
            if (iPlayerManager != null) {
                iPlayerManager.execCommand(new C20070413Yd(c20071313Ym));
            }
            this.K = z;
            String str = this.A;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("setExtraSurface:");
            sb.append(z);
            sb.append(" awemeId = ");
            Aweme aweme = this.a.getAweme();
            if (aweme != null) {
                aid2 = aweme.getAid();
            } else {
                aid2 = null;
            }
            sb.append(aid2);
            sb.append(" surface:TextureView");
            AdALogHelper.LJIIIIZZ(str, StringBuilderCache.release(sb));
        }
        View view4 = this.H;
        if ((view4 instanceof SurfaceView) && (surfaceView = (SurfaceView) view4) != null && surfaceView.getHolder().getSurface() != null) {
            if (!surfaceView.getHolder().getSurface().isValid() || !this.L || this.K == z) {
                return;
            }
            Surface surface2 = surfaceView.getHolder().getSurface();
            if (!z) {
                i2 = 2;
            }
            C20071313Ym c20071313Ym2 = new C20071313Ym(surface2, i2);
            IPlayerManager iPlayerManager2 = this.E;
            if (iPlayerManager2 != null) {
                iPlayerManager2.execCommand(new C20070413Yd(c20071313Ym2));
            }
            this.K = z;
            String str2 = this.A;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("setExtraSurface:");
            sb2.append(z);
            sb2.append(" awemeId = ");
            Aweme aweme2 = this.a.getAweme();
            if (aweme2 != null) {
                aid = aweme2.getAid();
            } else {
                aid = null;
            }
            sb2.append(aid);
            sb2.append(" surface:SurfaceView");
            AdALogHelper.LJIIIIZZ(str2, StringBuilderCache.release(sb2));
        }
        if (!z && (view = this.H) != null) {
            this.f4145J = view.getLayoutParams();
            View view5 = this.H;
            if (view5 != null) {
                parent = view5.getParent();
            }
            if (Intrinsics.areEqual(parent, this.G) && (viewGroup = this.G) != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, this.H);
            }
        }
    }

    public final void LJJLIIIJLLLLLLLZ(int i, int i2, int i3) {
        View view;
        View view2;
        if (!((Boolean) AdPerfect3dVideoSizeExp.LIZ.getValue()).booleanValue() && (view = this.H) != null && view.getParent() != null) {
            View view3 = this.H;
            if (view3 != null && i == view3.getWidth() && (view2 = this.H) != null && i2 == view2.getHeight()) {
                return;
            }
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(i, i2, 17);
            View view4 = this.H;
            if (view4 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view4, layoutParams);
            }
            LJJLIIIJJIZ(i, i2, i3);
        }
    }

    public final void LJJLIIIJJIZ(int i, int i2, int i3) {
        String aid;
        Integer numValueOf;
        int iIntValue;
        long jLongValue;
        AwemeRawAd awemeRawAdLIZIZ;
        Long creativeId;
        IFeedPlayerAbility feedPlayerAbility;
        View videoView;
        String str = this.A;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("changeSurfaceSize: ");
        sb.append(i);
        sb.append(" x ");
        sb.append(i2);
        sb.append(" awemeId = ");
        Aweme aweme = this.a.getAweme();
        Integer numValueOf2 = null;
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        sb.append(aid);
        sb.append(" enterFrom: ");
        sb.append(i3);
        AdALogHelper.LIZIZ(str, StringBuilderCache.release(sb));
        VideoItemParams videoItemParams = this.B;
        if (videoItemParams != null && (feedPlayerAbility = videoItemParams.getFeedPlayerAbility()) != null && (videoView = feedPlayerAbility.getVideoView()) != null) {
            numValueOf = Integer.valueOf(videoView.getWidth());
            numValueOf2 = Integer.valueOf(videoView.getHeight());
        } else {
            numValueOf = null;
        }
        int iIntValue2 = 0;
        if (numValueOf != null) {
            iIntValue = numValueOf.intValue();
        } else {
            iIntValue = 0;
        }
        if (numValueOf2 != null) {
            iIntValue2 = numValueOf2.intValue();
        }
        Aweme aweme2 = this.a.getAweme();
        if (aweme2 != null && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme2)) != null && (creativeId = awemeRawAdLIZIZ.getCreativeId()) != null) {
            jLongValue = creativeId.longValue();
        } else {
            jLongValue = 0;
        }
        C1570200qr1 c1570200qr1LIZ = C1572940qvR.LIZ(new C1572920qvP("nake_3d", "ad_perfect_3d_video", String.valueOf(jLongValue), null, null, null, null, 32));
        c1570200qr1LIZ.LJIILIIL.LIZJ(Integer.valueOf(i3), "set_size_state");
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("realSize:");
        sb2.append(i);
        sb2.append('x');
        sb2.append(i2);
        sb2.append(" videoSize:");
        sb2.append(iIntValue);
        sb2.append('x');
        sb2.append(iIntValue2);
        c1570200qr1LIZ.LJIILIIL.LIZJ(StringBuilderCache.release(sb2), "3d_video_size_msg");
        c1570200qr1LIZ.LJIILIIL.LIZJ(Integer.valueOf(i), "3d_real_width");
        c1570200qr1LIZ.LJIILIIL.LIZJ(Integer.valueOf(i2), "3d_real_height");
        c1570200qr1LIZ.LJIILIIL.LIZJ(Integer.valueOf(iIntValue), "3d_video_view_width");
        c1570200qr1LIZ.LJIILIIL.LIZJ(Integer.valueOf(iIntValue2), "3d_video_view_height");
        c1570200qr1LIZ.LJIILIIL.LIZJ(Boolean.valueOf(CommonAdDataBaseUtils.LJJJ(this.a.getAweme())), "3d_video_is_splash");
        c1570200qr1LIZ.LIZIZ();
    }
}
