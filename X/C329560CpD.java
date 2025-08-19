package X;

import Y.ACListenerS40S0100000_2;
import Y.ACListenerS44S0100000_7;
import android.app.Activity;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.fragment.app.DialogFragment;
import androidx.lifecycle.Lifecycle;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.model.BtmItemBuilder;
import com.bytedance.android.ec.adapter.api.FloatExtra;
import com.bytedance.android.ec.adapter.api.IAdapterService;
import com.bytedance.android.ec.adapter.api.IVideoFloatWindowAdapter;
import com.bytedance.android.ec.common.api.ILiveCommerceService;
import com.bytedance.android.ec.core.abtest.ECExperiments;
import com.bytedance.android.ec.core.utils.VideoUtil;
import com.bytedance.android.ec.host.api.player.PlayInfo;
import com.bytedance.android.ec.model.response.ECPDPBaseVideo;
import com.bytedance.android.ec.model.response.anchorv3.VideoModelStruct;
import com.bytedance.android.ec.sdk.ECSdk;
import com.bytedance.android.ec.sdk.helper.ECRouterService;
import com.bytedance.android.shopping.anchorv4.components.SmallVideoWindowMeta;
import com.bytedance.android.shopping.anchorv4.components.SmallVideoWindowVO;
import com.bytedance.android.shopping.anchorv4.components.WindowConfig;
import com.bytedance.android.shopping.anchorv4.dto.business.BottomRightControl;
import com.bytedance.android.shopping.anchorv4.dto.business.BottomRightWidgetParam;
import com.bytedance.android.shopping.anchorv4.dto.meta.CommonMeta;
import com.bytedance.android.shopping.anchorv4.params.AnchorV4Param;
import com.bytedance.android.shopping.anchorv4.params.V4NativeParams;
import com.bytedance.android.shopping.anchorv4.tracker.AnchorV4TrackerImpl;
import com.bytedance.android.shopping.anchorv4.vm.AnchorV4VM;
import com.google.gson.internal.LinkedTreeMap;
import com.ss.android.ugc.aweme.R;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import org.json.JSONObject;

/* renamed from: X.0CpD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C329560CpD extends AbstractC333690Cvs implements InterfaceC328310CnC, InterfaceC317730CQu, InterfaceC325790Cj8 {
    public static final C332680CuF p = new C332680CuF();
    public FrameLayout c;
    public FrameLayout d;
    public final AnchorV4VM e;
    public final AnchorV4Param f;
    public final Lifecycle g;
    public final InterfaceC329600CpH h;
    public C329570CpE i;
    public C329680CpP j;
    public SmallVideoWindowVO k;
    public boolean l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f1468m;
    public boolean n;
    public boolean o;

    @Override // X.InterfaceC328310CnC
    public final void LJIIJ(boolean z) {
    }

    @Override // X.InterfaceC328310CnC
    public final void LJJIJL(int i) {
    }

    @Override // X.InterfaceC317730CQu
    public final void LJJJJJL(int i) {
    }

    @Override // X.InterfaceC328310CnC
    public final void LLLLILI(boolean z) {
    }

    @Override // X.InterfaceC328310CnC
    public final void onOffset(float f) {
    }

    @Override // X.InterfaceC325790Cj8
    public final boolean LJIILJJIL() {
        if (this.i != null) {
            return !r0.q;
        }
        return false;
    }

    @Override // X.InterfaceC325790Cj8
    public final boolean LJJJJIZL() {
        if (this.k == null && !this.e.fl1()) {
            return false;
        }
        return true;
    }

    public final void LJJL() {
        V4NativeParams nativeParams;
        WindowConfig windowConfig;
        Integer previousLiveWindowMargin;
        IVideoFloatWindowAdapter liveWindowService;
        AnchorV4Param anchorV4Param = this.f;
        if (anchorV4Param != null && (nativeParams = anchorV4Param.getNativeParams()) != null && (windowConfig = nativeParams.getWindowConfig()) != null && (previousLiveWindowMargin = windowConfig.getPreviousLiveWindowMargin()) != null) {
            int iIntValue = previousLiveWindowMargin.intValue();
            IAdapterService iAdapterService = (IAdapterService) ECSdk.INSTANCE.getService(IAdapterService.class);
            if (iAdapterService != null && (liveWindowService = iAdapterService.getLiveWindowService()) != null) {
                liveWindowService.setFloatWindowBottomMargin(iIntValue);
            }
        }
    }

    public final void LJJLI() {
        ILiveCommerceService iLiveCommerceService;
        if (this.n) {
            this.l = C340310DFq.LIZIZ.isPlaying();
            this.n = false;
        }
        if (this.o && (iLiveCommerceService = (ILiveCommerceService) ECSdk.INSTANCE.getService(ILiveCommerceService.class)) != null) {
            iLiveCommerceService.pauseReplayVideo();
        }
    }

    @Override // X.InterfaceC317730CQu
    public final void LJJJJJ() {
        BottomRightControl bottomRightControl;
        Integer bottomMargin;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        CommonMeta commonMetaBl1 = this.e.bl1();
        Integer bottomMargin2 = null;
        if (commonMetaBl1 != null) {
            bottomRightControl = commonMetaBl1.getBottomRightControl();
        } else {
            bottomRightControl = null;
        }
        View viewLIZ = this.h.LIZ();
        if (bottomRightControl != null) {
            BottomRightWidgetParam shopEntry = bottomRightControl.getShopEntry();
            if (shopEntry != null) {
                bottomMargin = shopEntry.getBottomMargin();
            } else {
                bottomMargin = null;
                if (bottomRightControl != null) {
                }
                if (bottomMargin == null && bottomMargin2 != null) {
                    bottomMargin2.intValue();
                    int iIntValue = bottomMargin.intValue();
                    if (viewLIZ != null) {
                        ViewGroup.LayoutParams layoutParams = viewLIZ.getLayoutParams();
                        if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
                            marginLayoutParams.bottomMargin = C357840Dtj.LIZIZ(Integer.valueOf(iIntValue));
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewLIZ, marginLayoutParams);
                            return;
                        }
                        return;
                    }
                    return;
                }
            }
            BottomRightWidgetParam smallWindow = bottomRightControl.getSmallWindow();
            if (smallWindow != null) {
                bottomMargin2 = smallWindow.getBottomMargin();
            }
            if (bottomMargin == null) {
            }
        }
    }

    @Override // X.InterfaceC325790Cj8
    public final void LJII(SmallVideoWindowVO smallVideoWindowVO) {
        if (smallVideoWindowVO == null) {
            return;
        }
        this.k = smallVideoWindowVO;
        this.e.vm1(this);
    }

    public static PlayInfo LJJJZ(SmallVideoWindowVO smallVideoWindowVO) {
        String mainUrl;
        String backupUrl;
        String vid;
        Long lValueOf;
        Long lValueOf2;
        Long lValueOf3;
        VideoModelStruct videoModel = smallVideoWindowVO.getVideoModel();
        Long lValueOf4 = null;
        if (videoModel != null) {
            mainUrl = videoModel.getMainUrl();
        } else {
            mainUrl = null;
        }
        VideoModelStruct videoModel2 = smallVideoWindowVO.getVideoModel();
        if (videoModel2 != null) {
            backupUrl = videoModel2.getBackupUrl();
        } else {
            backupUrl = null;
        }
        VideoModelStruct videoModel3 = smallVideoWindowVO.getVideoModel();
        if (videoModel3 != null) {
            vid = videoModel3.getVid();
        } else {
            vid = null;
        }
        VideoModelStruct videoModel4 = smallVideoWindowVO.getVideoModel();
        if (videoModel4 != null) {
            lValueOf = Long.valueOf(videoModel4.getWidth());
        } else {
            lValueOf = null;
        }
        long jLJII = C337620D5h.LJII(lValueOf);
        VideoModelStruct videoModel5 = smallVideoWindowVO.getVideoModel();
        if (videoModel5 != null) {
            lValueOf2 = Long.valueOf(videoModel5.getHeight());
        } else {
            lValueOf2 = null;
        }
        long jLJII2 = C337620D5h.LJII(lValueOf2);
        VideoModelStruct videoModel6 = smallVideoWindowVO.getVideoModel();
        if (videoModel6 != null) {
            lValueOf3 = Long.valueOf(videoModel6.getDuration());
        } else {
            lValueOf3 = null;
        }
        long jLJII3 = C337620D5h.LJII(lValueOf3);
        VideoModelStruct videoModel7 = smallVideoWindowVO.getVideoModel();
        if (videoModel7 != null) {
            lValueOf4 = Long.valueOf(videoModel7.getInitialStartTimeMs());
        }
        return new PlayInfo(mainUrl, backupUrl, vid, jLJII, jLJII2, jLJII3, null, true, true, true, true, false, null, false, C337620D5h.LJII(lValueOf4), null, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v67, types: [X.0Cov, X.0CpF] */
    /* JADX WARN: Type inference failed for: r3v1, types: [X.0CkG] */
    @Override // X.InterfaceC328310CnC
    public final void g1(boolean z) {
        boolean z2;
        String videoLinkUrl;
        BottomRightControl bottomRightControl;
        boolean zLIZJ;
        int i;
        BottomRightWidgetParam smallWindow;
        Integer bottomMargin;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        int i2;
        InterfaceC329490Cp6 interfaceC329490Cp6;
        V4NativeParams nativeParams;
        WindowConfig windowConfig;
        ECPDPBaseVideo videoV2;
        V4NativeParams nativeParams2;
        WindowConfig windowConfig2;
        final SmallVideoWindowVO smallVideoWindowVO = this.k;
        if (smallVideoWindowVO == null) {
            return;
        }
        int i3 = C322530Cds.LIZ;
        if (i3 != 1 && i3 != 6) {
            z2 = false;
        } else {
            z2 = true;
        }
        final Boolean boolValueOf = null;
        if (z2) {
            if (z) {
                if (this.j == null) {
                    C329650CpM c329650CpM = this.e.x2;
                    PlayInfo playInfoLJJJZ = LJJJZ(smallVideoWindowVO);
                    VideoModelStruct videoModel = smallVideoWindowVO.getVideoModel();
                    if (videoModel != null) {
                        videoV2 = videoModel.getVideoV2();
                    } else {
                        videoV2 = null;
                    }
                    AnchorV4Param anchorV4Param = this.f;
                    if (anchorV4Param != null && (nativeParams2 = anchorV4Param.getNativeParams()) != null && (windowConfig2 = nativeParams2.getWindowConfig()) != null) {
                        boolValueOf = Boolean.valueOf(windowConfig2.getForceMute());
                    }
                    this.j = c329650CpM.LIZIZ(C329650CpM.LIZ(c329650CpM, playInfoLJJJZ, videoV2, boolValueOf, null, false, new InterfaceC329750CpW() { // from class: X.0CkF
                        @Override // X.InterfaceC329750CpW
                        public final void onShow() {
                            LIZLLL("video_mini_window_show");
                            LIZLLL("video_mini_window_play");
                            LIZLLL("pdp_module_show");
                        }

                        @Override // X.InterfaceC329750CpW
                        public final void LIZ() {
                            String videoLinkUrl2;
                            C329560CpD c329560CpD;
                            C329680CpP c329680CpP;
                            C329710CpS c329710CpS;
                            Activity activity;
                            C326900Ckv c326900Ckv = C329570CpE.f1469t;
                            SmallVideoWindowMeta smallVideoWindowMeta = smallVideoWindowVO.getSmallVideoWindowMeta();
                            LinkedHashMap linkedHashMap = null;
                            if (smallVideoWindowMeta != null) {
                                videoLinkUrl2 = smallVideoWindowMeta.getVideoLinkUrl();
                            } else {
                                videoLinkUrl2 = null;
                            }
                            LinkedTreeMap<String, Object> linkedTreeMapIm1 = this.e.im1();
                            if (linkedTreeMapIm1 != null) {
                                linkedHashMap = new LinkedHashMap(MapsKt__MapsJVMKt.mapCapacity(linkedTreeMapIm1.size()));
                                Iterator<T> it = linkedTreeMapIm1.entrySet().iterator();
                                while (it.hasNext()) {
                                    Map.Entry entry = (Map.Entry) it.next();
                                    linkedHashMap.put(entry.getKey(), String.valueOf(entry.getValue()));
                                }
                            }
                            c326900Ckv.getClass();
                            String strLIZ = C326900Ckv.LIZ(videoLinkUrl2, linkedHashMap);
                            if (strLIZ != null && (c329680CpP = (c329560CpD = this).j) != null && (c329710CpS = c329680CpP.LIZIZ) != null) {
                                Context context = c329710CpS.LIZIZ;
                                if ((context instanceof Activity) && (activity = (Activity) context) != null) {
                                    ECRouterService.INSTANCE.openAllSchema(C0D0O.LIZJ(strLIZ, c329560CpD.d, "a1.b8094.c49952.d9703", new Pair[0]), activity);
                                }
                            }
                            LIZLLL("video_mini_window_click");
                            LIZLLL("pdp_module_click");
                        }

                        @Override // X.InterfaceC329750CpW
                        public final void LIZIZ(C329710CpS other) {
                            Intrinsics.checkNotNullParameter(other, "other");
                        }

                        @Override // X.InterfaceC329750CpW
                        public final void LIZJ(C329880Cpj floatVideo) {
                            Intrinsics.checkNotNullParameter(floatVideo, "floatVideo");
                        }

                        @Override // X.InterfaceC329750CpW
                        public final void onClose(boolean z3) {
                            LIZLLL("video_mini_window_exit");
                            this.j = null;
                        }

                        public final void LIZLLL(String str) {
                            LinkedHashMap linkedHashMap = new LinkedHashMap();
                            Map<String, Object> videoTrackMeta = smallVideoWindowVO.getVideoTrackMeta();
                            if (videoTrackMeta != null) {
                                linkedHashMap.putAll(videoTrackMeta);
                            }
                            linkedHashMap.put("btm", "a1.b8094.c49952.d9703");
                            C326810Ckm c326810Ckm = C326810Ckm.LIZ;
                            AnchorV4VM anchorV4VM = this.e;
                            c326810Ckm.getClass();
                            AnchorV4TrackerImpl anchorV4TrackerImplLIZIZ = C326810Ckm.LIZIZ(anchorV4VM);
                            if (anchorV4TrackerImplLIZIZ != null) {
                                anchorV4TrackerImplLIZIZ.LIZLLL = linkedHashMap;
                                anchorV4TrackerImplLIZIZ.LIZ(str, true, "", false, null);
                            }
                        }
                    }, smallVideoWindowVO.getVideoTrackMeta(), null, null, 904));
                    return;
                }
                return;
            }
            C329680CpP c329680CpP = this.j;
            if (c329680CpP == null) {
                return;
            }
            c329680CpP.LIZIZ(false);
            return;
        }
        final FrameLayout frameLayout = this.d;
        if (frameLayout == null) {
            return;
        }
        if (z) {
            PlayInfo playInfo = LJJJZ(smallVideoWindowVO);
            if (this.i != null) {
                return;
            }
            C326900Ckv c326900Ckv = C329570CpE.f1469t;
            Lifecycle lifecycle = this.g;
            if (lifecycle != null) {
                SmallVideoWindowMeta smallVideoWindowMeta = smallVideoWindowVO.getSmallVideoWindowMeta();
                if (smallVideoWindowMeta != null) {
                    videoLinkUrl = smallVideoWindowMeta.getVideoLinkUrl();
                } else {
                    videoLinkUrl = null;
                }
                C329450Cp2 c329450Cp2 = (C329450Cp2) this.e.Z.getValue();
                ?? r3 = new InterfaceC323380CfF() { // from class: X.0CkG
                    @Override // X.InterfaceC323380CfF
                    public final void LIZJ() {
                        C326810Ckm c326810Ckm = C326810Ckm.LIZ;
                        AnchorV4VM anchorV4VM = this.LIZ.e;
                        c326810Ckm.getClass();
                        AnchorV4TrackerImpl anchorV4TrackerImplLIZIZ = C326810Ckm.LIZIZ(anchorV4VM);
                        if (anchorV4TrackerImplLIZIZ != null) {
                            anchorV4TrackerImplLIZIZ.LIZ("video_mini_window_exit", true, "", false, null);
                        }
                    }

                    @Override // X.InterfaceC323380CfF
                    public final void LJ() {
                        C326810Ckm c326810Ckm = C326810Ckm.LIZ;
                        AnchorV4VM anchorV4VM = this.LIZ.e;
                        c326810Ckm.getClass();
                        AnchorV4TrackerImpl anchorV4TrackerImplLIZIZ = C326810Ckm.LIZIZ(anchorV4VM);
                        if (anchorV4TrackerImplLIZIZ != null) {
                            anchorV4TrackerImplLIZIZ.LIZ("video_mini_window_play", true, "", false, null);
                        }
                    }

                    @Override // X.InterfaceC323380CfF
                    public final void LIZLLL() {
                        C326810Ckm c326810Ckm = C326810Ckm.LIZ;
                        AnchorV4VM anchorV4VM = this.LIZ.e;
                        c326810Ckm.getClass();
                        AnchorV4TrackerImpl anchorV4TrackerImplLIZIZ = C326810Ckm.LIZIZ(anchorV4VM);
                        if (anchorV4TrackerImplLIZIZ != null) {
                            anchorV4TrackerImplLIZIZ.LIZLLL = MapsKt__MapsJVMKt.mapOf(TuplesKt.to("btm", "a1.b8094.c49952.d9703"));
                            AnchorV4TrackerImpl.LJ(anchorV4TrackerImplLIZIZ, "pdp_module_show");
                            anchorV4TrackerImplLIZIZ.LIZ("video_mini_window_show", true, "", false, null);
                        }
                    }

                    @Override // X.InterfaceC323380CfF
                    public final Map<String, String> getBaseParams() {
                        LinkedTreeMap<String, Object> linkedTreeMapIm1 = this.LIZ.e.im1();
                        if (linkedTreeMapIm1 != null) {
                            LinkedHashMap linkedHashMap = new LinkedHashMap(MapsKt__MapsJVMKt.mapCapacity(linkedTreeMapIm1.size()));
                            Iterator<T> it = linkedTreeMapIm1.entrySet().iterator();
                            while (it.hasNext()) {
                                Map.Entry entry = (Map.Entry) it.next();
                                linkedHashMap.put(entry.getKey(), String.valueOf(entry.getValue()));
                            }
                            return linkedHashMap;
                        }
                        return null;
                    }

                    @Override // X.InterfaceC323380CfF
                    public final void LIZ() {
                        BtmItemBuilder btmItemBuilder = new BtmItemBuilder("a1.b8094.c49952.d9703", Boolean.FALSE);
                        btmItemBuilder.withView(frameLayout);
                        String strCreateBtmId = btmItemBuilder.createBtmId();
                        C326810Ckm c326810Ckm = C326810Ckm.LIZ;
                        AnchorV4VM anchorV4VM = this.LIZ.e;
                        c326810Ckm.getClass();
                        AnchorV4TrackerImpl anchorV4TrackerImplLIZIZ = C326810Ckm.LIZIZ(anchorV4VM);
                        if (anchorV4TrackerImplLIZIZ != null) {
                            anchorV4TrackerImplLIZIZ.LIZLLL = MapsKt__MapsKt.mapOf(TuplesKt.to("btm_id", strCreateBtmId), TuplesKt.to("btm", "a1.b8094.c49952.d9703"));
                            AnchorV4TrackerImpl.LJ(anchorV4TrackerImplLIZIZ, "pdp_module_click");
                            anchorV4TrackerImplLIZIZ.LIZ("video_mini_window_click", true, "", false, null);
                        }
                    }

                    @Override // X.InterfaceC323380CfF
                    public final void LIZIZ(String str, String actionType) {
                        Intrinsics.checkNotNullParameter(actionType, "actionType");
                        C326810Ckm c326810Ckm = C326810Ckm.LIZ;
                        AnchorV4VM anchorV4VM = this.LIZ.e;
                        c326810Ckm.getClass();
                        AnchorV4TrackerImpl anchorV4TrackerImplLIZIZ = C326810Ckm.LIZIZ(anchorV4VM);
                        if (anchorV4TrackerImplLIZIZ != null) {
                            anchorV4TrackerImplLIZIZ.LIZLLL = MapsKt__MapsKt.mapOf(TuplesKt.to("video_id", str), TuplesKt.to("action_type", actionType));
                            anchorV4TrackerImplLIZIZ.LIZ("video_mini_window_sound", true, "", false, null);
                        }
                    }
                };
                CommonMeta commonMetaBl1 = this.e.bl1();
                if (commonMetaBl1 != null) {
                    bottomRightControl = commonMetaBl1.getBottomRightControl();
                } else {
                    bottomRightControl = null;
                }
                c326900Ckv.getClass();
                Intrinsics.checkNotNullParameter(playInfo, "playInfo");
                final C329570CpE c329570CpE = new C329570CpE(frameLayout, lifecycle, playInfo, c329450Cp2, r3, bottomRightControl, videoLinkUrl);
                AnchorV4Param anchorV4Param2 = this.f;
                if (anchorV4Param2 != null && (nativeParams = anchorV4Param2.getNativeParams()) != null && (windowConfig = nativeParams.getWindowConfig()) != null) {
                    boolValueOf = Boolean.valueOf(windowConfig.getForceMute());
                }
                final C329320Cop playerStateManager = this.e.tl1();
                Intrinsics.checkNotNullParameter(playerStateManager, "playerStateManager");
                if (c329570CpE.r == null) {
                    ?? r1 = new AbstractC329380Cov(playerStateManager, boolValueOf) { // from class: X.0CpF
                        @Override // X.InterfaceC329310Coo
                        public final boolean LIZIZ() {
                            return c329570CpE.p;
                        }

                        @Override // X.InterfaceC329310Coo
                        public final boolean isPlaying() {
                            return c329570CpE.isPlaying();
                        }

                        @Override // X.InterfaceC329310Coo
                        public final Object getPlayer() {
                            return c329570CpE.LJFF().LJ();
                        }

                        @Override // X.AbstractC329380Cov, X.InterfaceC329310Coo
                        public final boolean LJ() {
                            if (!isPlaying()) {
                                c329570CpE.LJFF().play();
                                return true;
                            }
                            return true;
                        }

                        @Override // X.AbstractC329380Cov, X.InterfaceC329310Coo
                        public final boolean LJIIIZ() {
                            if (isPlaying()) {
                                c329570CpE.LJFF().pause();
                                return true;
                            }
                            return true;
                        }

                        @Override // X.AbstractC329380Cov, X.InterfaceC329310Coo
                        public final boolean LJFF(boolean z3) {
                            C329570CpE c329570CpE2 = c329570CpE;
                            if (c329570CpE2.p != z3) {
                                c329570CpE2.LIZLLL(false);
                                return true;
                            }
                            return true;
                        }
                    };
                    playerStateManager.LIZIZ(r1);
                    c329570CpE.r = r1;
                }
                C329580CpF c329580CpF = c329570CpE.r;
                if (c329580CpF != null && (interfaceC329490Cp6 = c329580CpF.LIZIZ) != null) {
                    zLIZJ = interfaceC329490Cp6.LIZJ(c329580CpF);
                } else {
                    zLIZJ = c329570CpE.p;
                }
                c329570CpE.p = zLIZJ;
                ImageView imageView = (ImageView) c329570CpE.n.getValue();
                if (c329570CpE.p) {
                    i = R.drawable.__res_0x7f080420;
                } else {
                    i = R.drawable.__res_0x7f080421;
                }
                imageView.setImageResource(i);
                View view = (View) c329570CpE.l.getValue();
                if (view != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new ACListenerS40S0100000_2(c329570CpE, 851));
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener((View) c329570CpE.f1470m.getValue(), new ACListenerS44S0100000_7(c329570CpE, 16));
                ((TextView) c329570CpE.o.getValue()).setText(VideoUtil.INSTANCE.formatTimeSpan(c329570CpE.b.getDuration()));
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener((View) c329570CpE.n.getValue(), new ACListenerS40S0100000_2(c329570CpE, 852));
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(c329570CpE.LJI(), new ACListenerS44S0100000_7(c329570CpE, 17));
                C329450Cp2 c329450Cp22 = c329570CpE.e;
                if (c329450Cp22 != null && c329450Cp22.LIZ == null) {
                    c329450Cp22.LIZIZ.add(c329570CpE);
                }
                if (c329570CpE.b.getAutoPlay()) {
                    c329570CpE.LJFF().attachParentAndPlay();
                }
                if (c329570CpE.b.getInitialStartTimeMs() > 0 && c329570CpE.b.getDuration() > 0) {
                    c329570CpE.s = Float.valueOf(c329570CpE.b.getInitialStartTimeMs() / c329570CpE.b.getDuration());
                }
                PlayInfo playInfo2 = c329570CpE.b;
                BottomRightControl bottomRightControl2 = c329570CpE.f;
                ViewGroup.LayoutParams layoutParams = c329570CpE.LJI().getLayoutParams();
                if (layoutParams != null) {
                    if (playInfo2.horizontalOrientation()) {
                        i2 = 210;
                    } else {
                        i2 = 110;
                    }
                    layoutParams.width = C357840Dtj.LIZIZ(Integer.valueOf(i2));
                    layoutParams.height = C357840Dtj.LIZIZ(Long.valueOf((i2 * playInfo2.getHeight()) / playInfo2.getWidth()));
                }
                if (bottomRightControl2 != null && (smallWindow = bottomRightControl2.getSmallWindow()) != null && (bottomMargin = smallWindow.getBottomMargin()) != null) {
                    int iIntValue = bottomMargin.intValue();
                    RelativeLayout relativeLayoutLJI = c329570CpE.LJI();
                    Intrinsics.checkNotNullExpressionValue(relativeLayoutLJI, "<get-wrapBox>(...)");
                    ViewGroup.LayoutParams layoutParams2 = relativeLayoutLJI.getLayoutParams();
                    if ((layoutParams2 instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams2) != null) {
                        marginLayoutParams.bottomMargin = C357840Dtj.LIZIZ(Integer.valueOf(RangesKt___RangesKt.coerceAtLeast(0, iIntValue - 70)));
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(relativeLayoutLJI, marginLayoutParams);
                    }
                }
                c329570CpE.LJFF().addListener(c329570CpE);
                c329570CpE.c.addObserver(c329570CpE);
                InterfaceC323380CfF interfaceC323380CfF = c329570CpE.g;
                if (interfaceC323380CfF != null) {
                    interfaceC323380CfF.LIZLLL();
                }
                InterfaceC323380CfF interfaceC323380CfF2 = c329570CpE.g;
                if (interfaceC323380CfF2 != null) {
                    interfaceC323380CfF2.LJ();
                }
                if (c329570CpE.p) {
                    c329570CpE.LJFF().toggleAudio(true);
                }
                this.i = c329570CpE;
                return;
            }
            "Required value was null.".toString();
            throw new IllegalStateException("Required value was null.");
        }
        C329570CpE c329570CpE2 = this.i;
        if (c329570CpE2 == null) {
            return;
        }
        c329570CpE2.LJ();
        this.i = null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x003f, code lost:
    
        if (r3 != false) goto L8;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJLIIIIJ(boolean r3, boolean r4) {
        /*
            r2 = this;
            r2.o = r3
            boolean r0 = r2.l
            if (r0 == 0) goto L3f
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "anchor v3 fragment expanded: "
            r1.append(r0)
            r1.append(r3)
            java.lang.String r0 = " isResumed: "
            r1.append(r0)
            r1.append(r4)
            java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            r0 = 0
            java.lang.Object[] r0 = new java.lang.Object[r0]
            com.orhanobut.logger.Logger.d(r1, r0)
            if (r4 == 0) goto L3f
            if (r3 == 0) goto L42
            X.0DFq r1 = X.C340310DFq.LIZIZ
            android.widget.FrameLayout r0 = r2.c
            r1.pauseVideoPlaying(r0)
        L2f:
            com.bytedance.android.ec.sdk.ECSdk r1 = com.bytedance.android.ec.sdk.ECSdk.INSTANCE
            java.lang.Class<com.bytedance.android.ec.common.api.ILiveCommerceService> r0 = com.bytedance.android.ec.common.api.ILiveCommerceService.class
            java.lang.Object r0 = r1.getService(r0)
            com.bytedance.android.ec.common.api.ILiveCommerceService r0 = (com.bytedance.android.ec.common.api.ILiveCommerceService) r0
            if (r0 == 0) goto L3e
            r0.pauseReplayVideo()
        L3e:
            return
        L3f:
            if (r3 == 0) goto L4a
            goto L2f
        L42:
            X.0DFq r0 = X.C340310DFq.LIZIZ
            r0.recoverAudio()
            r0.recoverVideo()
        L4a:
            com.bytedance.android.ec.sdk.ECSdk r1 = com.bytedance.android.ec.sdk.ECSdk.INSTANCE
            java.lang.Class<com.bytedance.android.ec.common.api.ILiveCommerceService> r0 = com.bytedance.android.ec.common.api.ILiveCommerceService.class
            java.lang.Object r0 = r1.getService(r0)
            com.bytedance.android.ec.common.api.ILiveCommerceService r0 = (com.bytedance.android.ec.common.api.ILiveCommerceService) r0
            if (r0 == 0) goto L3e
            r0.resumeReplayVideo()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C329560CpD.LJJLIIIIJ(boolean, boolean):void");
    }

    @Override // X.InterfaceC325790Cj8
    public final void LJJIJ(DialogFragment fragment, boolean z) {
        IAdapterService iAdapterService;
        IVideoFloatWindowAdapter liveWindowService;
        IVideoFloatWindowAdapter liveWindowService2;
        int iIntValue;
        BottomRightControl bottomRightControl;
        BottomRightWidgetParam smallWindow;
        Integer bottomMargin;
        V4NativeParams nativeParams;
        String v3EventsAdditions;
        JSONObject jSONObjectLJIJI;
        V4NativeParams nativeParams2;
        String liveRoomId;
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        FrameLayout frameLayout = this.c;
        if (frameLayout == null) {
            return;
        }
        RelativeLayout.LayoutParams layoutParams = null;
        if (!(fragment instanceof DialogFragment) || !C328460CnR.LIZ(this.f)) {
            return;
        }
        if (z) {
            IAdapterService iAdapterService2 = (IAdapterService) ECSdk.INSTANCE.getService(IAdapterService.class);
            if (iAdapterService2 != null && (liveWindowService2 = iAdapterService2.getLiveWindowService()) != null) {
                FloatExtra floatExtra = new FloatExtra();
                floatExtra.setRequestPage("ecom_product_detail");
                AnchorV4Param anchorV4Param = this.f;
                if (anchorV4Param != null && (nativeParams2 = anchorV4Param.getNativeParams()) != null && (liveRoomId = nativeParams2.getLiveRoomId()) != null && C337620D5h.LIZJ(liveRoomId)) {
                    floatExtra.setEnterRoomId(StringsKt__StringNumberConversionsKt.toLongOrNull(liveRoomId));
                }
                AnchorV4Param anchorV4Param2 = this.f;
                if (anchorV4Param2 != null && (nativeParams = anchorV4Param2.getNativeParams()) != null && (v3EventsAdditions = nativeParams.getV3EventsAdditions()) != null && (jSONObjectLJIJI = C337620D5h.LJIJI(v3EventsAdditions)) != null) {
                    HashMap<String, String> map = new HashMap<>();
                    Iterator<String> itKeys = jSONObjectLJIJI.keys();
                    Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
                    while (itKeys.hasNext()) {
                        String next = itKeys.next();
                        map.put(next, jSONObjectLJIJI.optString(next));
                    }
                    floatExtra.setMobParams(map);
                }
                AnchorV4VM anchorV4VM = this.e;
                CommonMeta commonMetaBl1 = anchorV4VM.bl1();
                if (commonMetaBl1 == null || commonMetaBl1.isBottomTipExist()) {
                    layoutParams = new RelativeLayout.LayoutParams(1, 1);
                    layoutParams.addRule(12);
                    layoutParams.addRule(11);
                    CommonMeta commonMetaBl12 = anchorV4VM.bl1();
                    if (commonMetaBl12 != null && (bottomRightControl = commonMetaBl12.getBottomRightControl()) != null && (smallWindow = bottomRightControl.getSmallWindow()) != null && (bottomMargin = smallWindow.getBottomMargin()) != null) {
                        iIntValue = Integer.valueOf(C357840Dtj.LIZIZ(Integer.valueOf(bottomMargin.intValue() - 13))).intValue();
                    } else {
                        iIntValue = Integer.valueOf(C357840Dtj.LIZIZ(103)).intValue();
                    }
                    layoutParams.bottomMargin = iIntValue;
                }
                floatExtra.setParams(layoutParams);
                if (ECExperiments.LJIIZILJ()) {
                    this.e.tl1().getClass();
                    Boolean boolLJIIIZ = C329320Cop.LJIIIZ();
                    if (boolLJIIIZ != null) {
                        floatExtra.setMute(boolLJIIIZ.booleanValue());
                    }
                }
                liveWindowService2.startShowFloat(fragment, frameLayout, floatExtra);
                return;
            }
            return;
        }
        ECSdk eCSdk = ECSdk.INSTANCE;
        IAdapterService iAdapterService3 = (IAdapterService) eCSdk.getService(IAdapterService.class);
        if (iAdapterService3 != null && (liveWindowService = iAdapterService3.getLiveWindowService()) != null) {
            liveWindowService.stopShowFloat();
        }
        if (ECExperiments.LJIIZILJ() && Intrinsics.areEqual(this.e.tl1().LJIIJ(), Boolean.FALSE) && (iAdapterService = (IAdapterService) eCSdk.getService(IAdapterService.class)) != null) {
            iAdapterService.muteLiveRoom();
        }
    }

    public /* synthetic */ C329560CpD(FrameLayout frameLayout, AnchorV4VM anchorV4VM, AnchorV4Param anchorV4Param, Lifecycle lifecycle, InterfaceC329600CpH interfaceC329600CpH, int i) {
        this((FrameLayout) null, (i & 2) != 0 ? null : frameLayout, anchorV4VM, (i & 8) != 0 ? null : anchorV4Param, (i & 16) != 0 ? null : lifecycle, interfaceC329600CpH);
    }

    public C329560CpD(FrameLayout frameLayout, FrameLayout frameLayout2, AnchorV4VM anchorV4VM, AnchorV4Param anchorV4Param, Lifecycle lifecycle, InterfaceC329600CpH bottomRightWidgetProvider) {
        boolean z;
        Boolean boolValueOf;
        IVideoFloatWindowAdapter liveWindowService;
        IVideoFloatWindowAdapter liveWindowService2;
        Object obj;
        V4NativeParams nativeParams;
        V4NativeParams nativeParams2;
        WindowConfig windowConfig;
        WindowConfig windowConfig2;
        V4NativeParams nativeParams3;
        WindowConfig windowConfig3;
        V4NativeParams nativeParams4;
        String itemId;
        Intrinsics.checkNotNullParameter(anchorV4VM, "anchorV4VM");
        Intrinsics.checkNotNullParameter(bottomRightWidgetProvider, "bottomRightWidgetProvider");
        this.c = frameLayout;
        this.d = frameLayout2;
        this.e = anchorV4VM;
        this.f = anchorV4Param;
        this.g = lifecycle;
        this.h = bottomRightWidgetProvider;
        anchorV4VM.um1(this);
        if (anchorV4Param != null && (nativeParams4 = anchorV4Param.getNativeParams()) != null && (itemId = nativeParams4.getItemId()) != null && itemId.length() > 0 && !Intrinsics.areEqual(itemId, "0")) {
            z = true;
        } else {
            z = false;
        }
        if (anchorV4Param != null && (nativeParams3 = anchorV4Param.getNativeParams()) != null && (windowConfig3 = nativeParams3.getWindowConfig()) != null) {
            boolValueOf = Boolean.valueOf(windowConfig3.getVideoPriority());
        } else {
            boolValueOf = null;
        }
        Boolean boolHasLivePlayingMute = C2399551Ipq.LIZIZ.hasLivePlayingMute();
        if (anchorV4Param != null && (((nativeParams = anchorV4Param.getNativeParams()) == null || (windowConfig2 = nativeParams.getWindowConfig()) == null || (!windowConfig2.getForceMute() && anchorV4Param != null)) && (nativeParams2 = anchorV4Param.getNativeParams()) != null && (windowConfig = nativeParams2.getWindowConfig()) != null)) {
            windowConfig.setForceMute(boolHasLivePlayingMute != null ? boolHasLivePlayingMute.booleanValue() : false);
        }
        if (!Intrinsics.areEqual(boolValueOf, Boolean.FALSE) && z) {
            C329590CpG.LIZ.getClass();
            ECSdk eCSdk = ECSdk.INSTANCE;
            IAdapterService iAdapterService = (IAdapterService) eCSdk.getService(IAdapterService.class);
            if (iAdapterService != null && (liveWindowService2 = iAdapterService.getLiveWindowService()) != null && (obj = C329590CpG.LIZIZ) != null) {
                liveWindowService2.removeVideoFloatManagerListener(obj);
                C329590CpG.LIZIZ = null;
            }
            IAdapterService iAdapterService2 = (IAdapterService) eCSdk.getService(IAdapterService.class);
            if (iAdapterService2 != null && (liveWindowService = iAdapterService2.getLiveWindowService()) != null) {
                liveWindowService.stopShowFloat();
            }
        }
        this.n = true;
    }
}
