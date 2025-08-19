package X;

import Y.ACallableS408S0100000_21;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.view.ViewCompat;
import androidx.core.view.ViewKt;
import androidx.fragment.app.FragmentActivity;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.lighten.core.ImageInfo;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.loader.SmartCircleImageView;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.facebook.drawee.view.DraweeView;
import com.facebook.fresco.animation.drawable.AnimatedDrawable2;
import com.ss.android.ugc.aweme.DetailFeedManager;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.base.ui.TagLayout;
import com.ss.android.ugc.aweme.commercialize.feed.FeedRawAdLogServiceImpl;
import com.ss.android.ugc.aweme.commercialize.feed.IFeedRawAdLogService;
import com.ss.android.ugc.aweme.commercialize.model.AdEventData;
import com.ss.android.ugc.aweme.commercialize.service.ILocalTestService;
import com.ss.android.ugc.aweme.commercialize.utils.CommonAdDataBaseUtils;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.discover.metrics.video.SearchVideoPlayExperienceState;
import com.ss.android.ugc.aweme.discover.service.IHotSpotFeedService;
import com.ss.android.ugc.aweme.discover.viewholder.SearchRecommendCellBViewHolder_ViewBinding;
import com.ss.android.ugc.aweme.feed.long_press_panel.LongPressPanelLauncher;
import com.ss.android.ugc.aweme.feed.long_press_panel.base.LongPressPanelOccasion;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.feed.model.LongPressDialogConfig;
import com.ss.android.ugc.aweme.feed.model.LongPressDialogMobBean;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.feed.search_picture.ab.VisionSearchVideoLongPressForVideoExp;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.search.components.tool.ChannelLogDataWrapper;
import com.ss.android.ugc.aweme.search.ecommerce.api.EcommerceService;
import com.ss.android.ugc.aweme.search.mob.ItemMobParam;
import com.ss.android.ugc.aweme.search.model.SearchResultParam;
import com.ss.android.ugc.aweme.search.relatedword.RecomWordFetchStage;
import com.ss.android.ugc.aweme.search.relatedword.SearchRecomWordModel;
import com.ss.android.ugc.aweme.search.relatedword.ShowSearchVideoRecommendWordsCoverHelper;
import com.ss.android.ugc.aweme.search.utils.channellog.handler.AnchorEntranceEventLogHandler;
import com.ss.android.ugc.aweme.search.view.BlurOverlapSimpleDraweeView;
import com.ss.android.ugc.aweme.search.view.SearchRecommendWordsCover;
import com.ss.android.ugc.aweme.utils.PrivacyPolicyAgreementUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import com.xiaomi.mipush.sdk.MiPushMessage;
import defpackage.v2;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0YBY, reason: invalid class name */
/* loaded from: classes15.dex */
public final class C0YBY extends AbstractC874350YBq implements View.OnClickListener, InterfaceC874230YBe, InterfaceC869950Xxm, InterfaceC874310YBm {
    public static final /* synthetic */ int M = 0;
    public boolean A;
    public final InterfaceC1477705jg B;
    public final int C;
    public int D;
    public final boolean E;
    public final FrameLayout F;
    public final C19PN G;
    public final C874190YBa H;
    public final C865800Xr5 I;

    /* renamed from: J, reason: collision with root package name */
    public SearchResultParam f2557J;
    public ItemMobParam K;
    public InterfaceC874300YBl L;
    public TextView i;
    public FrameLayout j;
    public TextView k;
    public SmartCircleImageView l;

    /* renamed from: m, reason: collision with root package name */
    public TextView f2558m;
    public TagLayout n;
    public ImageView o;
    public LinearLayout p;
    public TextView q;
    public SearchRecommendWordsCover r;
    public final ShowSearchVideoRecommendWordsCoverHelper s;

    /* renamed from: t, reason: collision with root package name */
    public TextView f2559t;
    public TextView u;
    public final boolean v;
    public int w;
    public boolean x;
    public boolean y;
    public final String z;

    @Override // X.AbstractC874350YBq
    public final void u2() {
        this.A = true;
    }

    @Override // X.InterfaceC1332560kfj
    public final void K0() {
        p2();
    }

    @Override // X.InterfaceC869950Xxm
    public final ItemMobParam LJJJIL() {
        return this.K;
    }

    @Override // X.InterfaceC874230YBe
    public final View LLLLIIL() {
        return this.b;
    }

    @Override // X.InterfaceC874230YBe
    public final int V1() {
        return this.D;
    }

    @Override // X.AbstractC874350YBq
    public final boolean t2() {
        return this.A;
    }

    @Override // X.AbstractC874350YBq
    public final void w2() {
        G2();
    }

    @Override // X.AbstractC874350YBq, X.AbstractC874340YBp
    public final int[] j2() {
        return C10K4.LIZ(201);
    }

    @Override // X.AbstractC874340YBp
    public final boolean k2() {
        if (!this.E) {
            return false;
        }
        return true;
    }

    public final int LJIIZILJ() {
        InterfaceC874300YBl interfaceC874300YBl = this.L;
        if (interfaceC874300YBl != null) {
            return interfaceC874300YBl.LJIIZILJ();
        }
        return getLayoutPosition();
    }

    @Override // X.InterfaceC874230YBe
    public final void pause() {
        setUserVisibleHint(false);
        LJJLJ();
        C874190YBa c874190YBa = this.H;
        c874190YBa.c = false;
        c874190YBa.l = false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.AbstractC874350YBq
    public final String r2() {
        T t2 = this.a;
        if (t2 != 0) {
            return ((Aweme) t2).getAid();
        }
        return "";
    }

    public final void LJJIL() {
        if (this.v) {
            Task.callInBackground(new ACallableS408S0100000_21(this, 19));
        }
        if (this.w == 28) {
            Task.callInBackground(new ACallableS408S0100000_21(this, 18));
        }
    }

    @Override // X.InterfaceC874230YBe
    public final boolean isPlaying() {
        Animatable animatable;
        SmartImageView smartImageView = this.b;
        if (smartImageView == null || smartImageView.getController() == null || (animatable = this.b.getController().getAnimatable()) == null || !animatable.isRunning()) {
            return false;
        }
        return true;
    }

    @Override // X.InterfaceC874230YBe
    public final void play() {
        if (this.c) {
            setUserVisibleHint(true);
            if (this.b.isAnimatedReady()) {
                LJLLI();
                this.H.LJJIIZ();
            } else {
                this.H.l = true;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void G2() {
        T t2;
        if (C433901fi.LIZ() == 0 && (t2 = this.a) != 0 && ((Aweme) t2).getStatistics() != null) {
            this.k.setText(C865630Xqo.LIZ(((Aweme) this.a).getStatistics().getDiggCount()));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void onViewDetachedFromWindow() {
        this.x = false;
        this.y = false;
        this.b.setAttached(false);
        if (C1975207hj.LIZ((Aweme) this.a)) {
            ((ILocalTestService) ServiceManager.get().getService(ILocalTestService.class)).stopAutoSnapShotMonitor(this.itemView);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void onViewAttachedToWindow() {
        String str;
        if (C1975207hj.LIZ((Aweme) this.a) && !this.x) {
            AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ((Aweme) this.a);
            IFeedRawAdLogService iFeedRawAdLogServiceLJLLI = FeedRawAdLogServiceImpl.LJLLI();
            Context context = this.h;
            String creativeIdStr = awemeRawAdLIZIZ.getCreativeIdStr();
            if (CommonAdDataBaseUtils.LJJJJL((Aweme) this.a)) {
                str = UGCMonitor.TYPE_VIDEO;
            } else {
                str = "";
            }
            iFeedRawAdLogServiceLJLLI.LJJLIIIJLLLLLLLZ(context, creativeIdStr, str, awemeRawAdLIZIZ.getLogExtra());
            FeedRawAdLogServiceImpl.LJLLI().LJIILL("show", awemeRawAdLIZIZ.getTrackUrlList(), awemeRawAdLIZIZ.getCreativeId(), awemeRawAdLIZIZ.getLogExtra());
            ((ILocalTestService) ServiceManager.get().getService(ILocalTestService.class)).startAutoSnapShotMonitor(this.itemView, awemeRawAdLIZIZ.getAdId().toString(), awemeRawAdLIZIZ.getLogExtra(), "result_ad", "", "");
        }
        this.x = true;
        this.b.setAttached(true);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0151  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x01e8  */
    @Override // X.AbstractC874350YBq
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void q2() {
        /*
            Method dump skipped, instructions count: 959
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0YBY.q2():void");
    }

    @Override // X.InterfaceC869950Xxm
    public final void LJJII(ItemMobParam itemMobParam) {
        this.K = itemMobParam;
        ShowSearchVideoRecommendWordsCoverHelper showSearchVideoRecommendWordsCoverHelper = this.s;
        if (showSearchVideoRecommendWordsCoverHelper != null) {
            showSearchVideoRecommendWordsCoverHelper.LJ = itemMobParam;
        }
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws JSONException {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            z2(this, view);
        } else {
            OperateMonitor.onClick(view, C0YBY.class.getName());
            z2(this, view);
        }
    }

    public final String C2(Aweme aweme) {
        if (aweme != null) {
            if (C1975207hj.LIZ(aweme) && C861680XkR.LIZ()) {
                return EcommerceService.CC.getOrCrash().LJJLIIJ(aweme);
            }
            if (aweme.getAid() != null) {
                return aweme.getAid();
            }
            return "";
        }
        return "";
    }

    @Override // X.AbstractC874350YBq
    public final void v2(float f) {
        if (this.i.getAlpha() == f || this.v) {
            return;
        }
        this.i.setAlpha(f);
        this.f2558m.setAlpha(f);
        if (C433901fi.LIZ() == 0) {
            this.k.setAlpha(f);
        }
        this.l.setAlpha(f);
        this.n.setAlpha(f);
    }

    public static View A2(ViewGroup viewGroup) {
        int intValue = ABManager.getInstance().getIntValue(true, "video_search_show_style", 31744, 0);
        if (intValue == 1) {
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(viewGroup.getContext()), R.layout.__res_0x7f0d3071, viewGroup, false);
        }
        if (intValue == 2) {
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(viewGroup.getContext()), R.layout.__res_0x7f0d3072, viewGroup, false);
        }
        if (intValue == 4) {
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(viewGroup.getContext()), R.layout.__res_0x7f0d3073, viewGroup, false);
        }
        if (intValue == 5) {
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(viewGroup.getContext()), R.layout.__res_0x7f0d3074, viewGroup, false);
        }
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(viewGroup.getContext()), R.layout.__res_0x7f0d306f, viewGroup, false);
    }

    public final void F2(long j) {
        Integer numValueOf;
        ShowSearchVideoRecommendWordsCoverHelper showSearchVideoRecommendWordsCoverHelper = this.s;
        if (showSearchVideoRecommendWordsCoverHelper != null) {
            showSearchVideoRecommendWordsCoverHelper.LIZLLL.getValue();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("[tryShowRecommendWords] searchRecomWordModel:");
            sb.append(showSearchVideoRecommendWordsCoverHelper.LIZ.hashCode());
            sb.append(" videoViewHolder:");
            sb.append(showSearchVideoRecommendWordsCoverHelper.LIZIZ.hashCode());
            sb.append(" recomWordsViewHolder:");
            SearchRecommendWordsCover searchRecommendWordsCover = showSearchVideoRecommendWordsCoverHelper.LIZJ;
            if (searchRecommendWordsCover != null) {
                numValueOf = Integer.valueOf(searchRecommendWordsCover.hashCode());
            } else {
                numValueOf = null;
            }
            sb.append(numValueOf);
            sb.append(" playTime:");
            sb.append(j);
            StringBuilderCache.release(sb);
            if (j >= 0) {
                showSearchVideoRecommendWordsCoverHelper.LIZIZ();
            }
        }
    }

    public final int D2(String str, int i) {
        int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.h, R.color.Primary2);
        try {
            if (!TextUtils.isEmpty(str)) {
                iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(str);
                return iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2;
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.vie.sea133", "pacol", "java/lang/Exception", ProfileManager.VERSION);
            C1181120gjT.LIZJ("this color is invalid", "", e);
        }
        return iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2;
    }

    @Override // X.AbstractC874340YBp
    public final boolean o2(String str, Video video) {
        if (h2()) {
            int i = C1893800zGx.LIZ;
            SmartImageView coverView = this.b;
            boolean zK2 = k2();
            C874250YBg c874250YBg = this.f;
            Intrinsics.checkNotNullParameter(coverView, "coverView");
            Intrinsics.checkNotNullParameter(video, "video");
            if (C1893800zGx.LIZIZ(coverView, video, "AbsCellViewHolder", zK2, c874250YBg, null, true, null)) {
                return true;
            }
            return false;
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.AbstractC874340YBp
    public final void l2(UrlModel urlModel, String str) {
        LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(C2227308hI.LIZ(urlModel));
        int[] iArrJ2 = j2();
        if (iArrJ2 != null) {
            lightenImageRequestBuilderLoad.LIZLLL(iArrJ2);
        }
        lightenImageRequestBuilderLoad.into(this.b);
        lightenImageRequestBuilderLoad.callerId("AbsCellViewHolder");
        lightenImageRequestBuilderLoad.display();
        T t2 = this.a;
        if (t2 != 0 && ((Aweme) t2).getVideo() != null) {
            ((Aweme) this.a).getVideo().setCachedOuterCoverUrl(urlModel);
            ((Aweme) this.a).getVideo().setCachedOuterCoverSize(iArrJ2);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void z2(C0YBY c0yby, View view) throws JSONException {
        String str;
        String strValueOf;
        String simpleName;
        if (((Aweme) c0yby.a).getStatus() != null && ((Aweme) c0yby.a).getStatus().isDelete()) {
            DmtToast.makeNeutralToast(c0yby.itemView.getContext(), R.string.__res_0x7f11b6e3).show();
        } else {
            if (c0yby.B != null) {
                DetailFeedManager.LIZ.getClass();
                DetailFeedManager.LIZ().trackDetailPageLaunch("search");
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("search_id", c0yby.K.LJIIL);
                    jSONObject.put("search_result_id", c0yby.C2((Aweme) c0yby.a));
                } catch (JSONException e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.vie.sea133", "com_ss_android_ugc_aweme_discover_viewholder_SearchRecommendCellBViewHolder__onClick$___twin___", "org/json/JSONException", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                }
                c0yby.K.LJIJJ(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
                C878160YQh.LIZ.LIZ(c0yby.K);
                c0yby.B.onClick(c0yby.itemView, (Aweme) c0yby.a, c0yby.z);
                HashMap map = new HashMap();
                String str2 = UGCMonitor.TYPE_VIDEO;
                map.put("tab_type", UGCMonitor.TYPE_VIDEO);
                map.put(Scene.SCENE_SERVICE, "click_transition_cost");
                map.put("click_play_continuously", "0");
                map.put("card_name", "video_card");
                if (C21629519e6.LJJJIL((Aweme) c0yby.a)) {
                    str2 = "album";
                }
                map.put("card_business_type", str2);
                map.put("is_lynx_card", "0");
                InterfaceC874300YBl interfaceC874300YBl = c0yby.L;
                if (interfaceC874300YBl != null) {
                    strValueOf = String.valueOf(interfaceC874300YBl.LJIIZILJ());
                } else {
                    strValueOf = String.valueOf(c0yby.D);
                }
                map.put("rank", strValueOf);
                C431801fN.LIZ(2, ((Aweme) c0yby.a).getAid());
                C431801fN.LIZJ(((Aweme) c0yby.a).getAid(), SearchVideoPlayExperienceState.CLICK_TO_INNER, map);
                ShowSearchVideoRecommendWordsCoverHelper showSearchVideoRecommendWordsCoverHelper = c0yby.s;
                if (showSearchVideoRecommendWordsCoverHelper != null) {
                    showSearchVideoRecommendWordsCoverHelper.LIZ.Yk1().setValue(new C874320YBn(((C0YBY) showSearchVideoRecommendWordsCoverHelper.LIZIZ).LJIIZILJ(), RecomWordFetchStage.ENTER_DETAIL));
                }
                ItemMobParam itemMobParam = c0yby.K;
                if (itemMobParam != null) {
                    C0Y06 c0y06 = C0Y06.LIZ;
                    C0Y06.LJ(new AnchorEntranceEventLogHandler(new ChannelLogDataWrapper(itemMobParam.LJJJJI)));
                }
            }
            if (C1975207hj.LIZ((Aweme) c0yby.a)) {
                AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ((Aweme) c0yby.a);
                if (awemeRawAdLIZIZ != null) {
                    AdEventData adEventData = awemeRawAdLIZIZ.getAdEventData();
                    if (adEventData == null) {
                        adEventData = new AdEventData();
                        awemeRawAdLIZIZ.setAdEventData(adEventData);
                    }
                    adEventData.setCarrierSource("search_result");
                    adEventData.setSourceMethod("video_text_ad");
                    adEventData.setPreviousPage("search_result");
                    awemeRawAdLIZIZ.setEnterFromMerge("others_homepage");
                }
                int id = view.getId();
                if (id != R.id.desc && id != R.id.ix5) {
                    if (id == R.id.a8z) {
                        str = UGCMonitor.TYPE_PHOTO;
                    } else if (id == R.id._w_res_0x7f0a0691) {
                        str = "name";
                    } else if (id == R.id.oa__res_0x7f0a5ff4) {
                        str = "like";
                    } else {
                        str = "image";
                    }
                } else {
                    str = MiPushMessage.KEY_TITLE;
                }
                FeedRawAdLogServiceImpl.LJLLI().LJIIZILJ(c0yby.h, awemeRawAdLIZIZ, str);
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(c0yby.toString());
                sb.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.d.vie.sea133", "com_ss_android_ugc_aweme_discover_viewholder_SearchRecommendCellBViewHolder_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:25:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0091  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00b9  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00d4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void x2(com.ss.android.ugc.aweme.search.model.SearchResultParam r8, com.ss.android.ugc.aweme.feed.model.Aweme r9, int r10, boolean r11) {
        /*
            r7 = this;
            r0 = 1
            r7.y = r0
            r7.f2557J = r8
            r7.bind(r9, r10)
            if (r9 == 0) goto L89
            r7.a = r9
            r7.A = r11
            r7.D = r10
            X.0YBa r0 = r7.H
            r3 = 0
            r0.c = r3
            r0.l = r3
            java.lang.String r0 = r9.getDesc()
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            r2 = 5
            r1 = 4
            if (r0 == 0) goto Ld4
            boolean r0 = X.C1699130uCy.LIZJ()
            if (r0 == 0) goto L33
            T r0 = r7.a
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = (com.ss.android.ugc.aweme.feed.model.Aweme) r0
            boolean r0 = r0.isMixAweme()
            if (r0 != 0) goto Ld4
        L33:
            int r0 = r7.C
            if (r0 == r1) goto Lcf
            if (r0 != r2) goto Ld4
            r6 = 1059145646(0x3f2147ae, float:0.63)
        L3c:
            boolean r0 = r7.v
            r5 = 0
            r4 = 1056964608(0x3f000000, float:0.5)
            if (r0 == 0) goto Lad
            int r0 = r7.C
            if (r0 == r1) goto L49
            if (r0 != r2) goto Lad
        L49:
            com.bytedance.lighten.loader.SmartImageView r2 = r7.b
            android.view.ViewParent r1 = r2.getParent()
            android.view.ViewGroup r1 = (android.view.ViewGroup) r1
            boolean r0 = r1 instanceof com.ss.android.ugc.aweme.base.widget.FixedRatioFrameLayout
            if (r0 == 0) goto L5a
            com.ss.android.ugc.aweme.base.widget.FixedRatioFrameLayout r1 = (com.ss.android.ugc.aweme.base.widget.FixedRatioFrameLayout) r1
            r1.setWhRatio(r6)
        L5a:
            android.graphics.PointF r1 = new android.graphics.PointF
            r1.<init>(r4, r5)
            com.facebook.drawee.interfaces.DraweeHierarchy r0 = r2.getHierarchy()
            com.facebook.drawee.generic.GenericDraweeHierarchy r0 = (com.facebook.drawee.generic.GenericDraweeHierarchy) r0
            r0.setActualImageFocusPoint(r1)
        L68:
            boolean r0 = r7.A
            if (r0 == 0) goto L6f
            r7.q2()
        L6f:
            X.0keC r0 = com.ss.android.ugc.aweme.discover.service.IHotSpotFeedService.Companion
            r0.getClass()
            X.0Z5h r1 = X.C1331610keC.LIZJ
            T r0 = r7.a
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = (com.ss.android.ugc.aweme.feed.model.Aweme) r0
            boolean r0 = r1.LIZ(r0)
            if (r0 == 0) goto L91
            X.0Xr5 r0 = r7.I
            android.view.ViewGroup r1 = r0.LJFF
            r0 = 8
            com.ss.android.ugc.aweme.base.utils.ViewUtils.LJIILIIL(r1, r0)
        L89:
            com.ss.android.ugc.aweme.search.relatedword.ShowSearchVideoRecommendWordsCoverHelper r0 = r7.s
            if (r0 == 0) goto L90
            r0.LIZ()
        L90:
            return
        L91:
            com.ss.android.ugc.aweme.feed.model.Video r0 = r9.getVideo()
            if (r0 == 0) goto L89
            X.0Xr5 r0 = r7.I
            android.view.ViewGroup r0 = r0.LJFF
            com.ss.android.ugc.aweme.base.utils.ViewUtils.LJIILIIL(r0, r3)
            X.0Xr5 r2 = r7.I
            com.ss.android.ugc.aweme.feed.model.Video r0 = r9.getVideo()
            java.util.List r1 = r0.getVideoTags()
            r0 = 0
            r2.LIZIZ(r1, r0)
            goto L89
        Lad:
            com.bytedance.lighten.loader.SmartImageView r2 = r7.b
            android.view.ViewParent r1 = r2.getParent()
            android.view.ViewGroup r1 = (android.view.ViewGroup) r1
            boolean r0 = r1 instanceof com.ss.android.ugc.aweme.base.widget.FixedRatioFrameLayout
            if (r0 == 0) goto Lc0
            com.ss.android.ugc.aweme.base.widget.FixedRatioFrameLayout r1 = (com.ss.android.ugc.aweme.base.widget.FixedRatioFrameLayout) r1
            r0 = 1059061760(0x3f200000, float:0.625)
            r1.setWhRatio(r0)
        Lc0:
            android.graphics.PointF r1 = new android.graphics.PointF
            r1.<init>(r4, r5)
            com.facebook.drawee.interfaces.DraweeHierarchy r0 = r2.getHierarchy()
            com.facebook.drawee.generic.GenericDraweeHierarchy r0 = (com.facebook.drawee.generic.GenericDraweeHierarchy) r0
            r0.setActualImageFocusPoint(r1)
            goto L68
        Lcf:
            r6 = 1058474557(0x3f170a3d, float:0.59)
            goto L3c
        Ld4:
            r6 = 1061158912(0x3f400000, float:0.75)
            goto L3c
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0YBY.x2(com.ss.android.ugc.aweme.search.model.SearchResultParam, com.ss.android.ugc.aweme.feed.model.Aweme, int, boolean):void");
    }

    public C0YBY(View view, String str, InterfaceC1477705jg interfaceC1477705jg, boolean z, SearchRecomWordModel searchRecomWordModel) throws Resources.NotFoundException {
        boolean zIsGuestMode;
        FrameLayout frameLayout;
        super(view);
        int intValue = ABManager.getInstance().getIntValue(true, "video_search_show_style", 31744, 0);
        this.C = intValue;
        this.D = -1;
        this.E = true;
        this.H = new C874190YBa(this);
        this.v = z;
        new SearchRecommendCellBViewHolder_ViewBinding(this, view);
        this.b = (SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.cover);
        this.c = true;
        this.z = str;
        this.B = interfaceC1477705jg;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, this);
        if (this.w != 28) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnLongClickListener(view, new View.OnLongClickListener() { // from class: X.0YBZ
                /* JADX WARN: Multi-variable type inference failed */
                @Override // android.view.View.OnLongClickListener
                public final boolean onLongClick(View view2) {
                    SearchRecommendWordsCover searchRecommendWordsCover;
                    C0YBY c0yby = this.a;
                    c0yby.getClass();
                    if (PrivacyPolicyAgreementUtils.isUserAgreePrivacyPolicy()) {
                        if (ComplianceServiceProvider.businessService().isGuestMode()) {
                            ComplianceServiceProvider.businessService().showExitGuestModeDialog(c0yby.h);
                        } else {
                            ShowSearchVideoRecommendWordsCoverHelper showSearchVideoRecommendWordsCoverHelper = c0yby.s;
                            if (showSearchVideoRecommendWordsCoverHelper != null && (searchRecommendWordsCover = showSearchVideoRecommendWordsCoverHelper.LIZJ) != null && searchRecommendWordsCover.getVisibility() == 0) {
                                return false;
                            }
                            Aweme aweme = (Aweme) c0yby.a;
                            if (aweme != null && aweme.isAwemeFromXiGua()) {
                                return false;
                            }
                            LongPressDialogMobBean longPressDialogMobBean = new LongPressDialogMobBean();
                            ItemMobParam itemMobParam = c0yby.K;
                            if (itemMobParam != null) {
                                longPressDialogMobBean.LJII(itemMobParam.LJIIL);
                            }
                            LongPressDialogConfig.Builder builder = new LongPressDialogConfig.Builder();
                            builder.LIZJ((Aweme) c0yby.a);
                            builder.LJII("search_result");
                            builder.LJIIIIZZ("long_press");
                            builder.LJJLIIIJL("search_result");
                            builder.LJJJLIIL(longPressDialogMobBean);
                            builder.LIZ("search_result_video_cover");
                            if (VisionSearchVideoLongPressForVideoExp.INSTANCE.getEnable()) {
                                if (ViewCompat.isLaidOut(c0yby.b)) {
                                    C869670XxK.LIZ = ViewKt.drawToBitmap(c0yby.b, Bitmap.Config.RGB_565);
                                } else if (c0yby.b.getWidth() > 0 && c0yby.b.getHeight() > 0) {
                                    Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(c0yby.b.getWidth(), c0yby.b.getHeight(), Bitmap.Config.RGB_565);
                                    c0yby.b.draw(new Canvas(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap));
                                    if (bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap.getByteCount() > 0) {
                                        C869670XxK.LIZ = bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap;
                                    }
                                }
                                Bundle bundle = new Bundle();
                                bundle.putString("search_tab_name", c0yby.f2557J.tabName);
                                builder.setExtras(bundle);
                            }
                            LongPressPanelLauncher.LIZIZ(c0yby.h, new LongPressDialogConfig(builder), LongPressPanelOccasion.EXTRA_PREVIEW_CARD);
                            return false;
                        }
                    }
                    return false;
                }
            });
        }
        Intrinsics.checkNotNullParameter(view, "<this>");
        if (view.getContext() instanceof FragmentActivity) {
            Context context = view.getContext();
            Intrinsics.checkNotNull(context, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
            zIsGuestMode = C1168140gOX.LJIJI((FragmentActivity) context).b;
        } else {
            zIsGuestMode = ComplianceServiceProvider.businessService().isGuestMode();
        }
        if (zIsGuestMode) {
            frameLayout = null;
        } else {
            frameLayout = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._4oo_res_0x7f0ac6f7);
        }
        this.F = frameLayout;
        if (frameLayout != null) {
            IHotSpotFeedService.Companion.getClass();
            this.G = C1331610keC.LIZIZ.createHotSpotTopWidget(frameLayout);
        }
        this.b.setAnimationListener(this.g);
        this.f = new C874250YBg() { // from class: X.0YBb
            @Override // X.InterfaceC1893820zGz
            public final void LIZ(SmartImageView smartImageView, ImageInfo imageInfo) {
                C874190YBa c874190YBa = this.LIZ.H;
                if (c874190YBa.LJIILJJIL() instanceof SmartImageView) {
                    DraweeView draweeView = (DraweeView) c874190YBa.LJIILJJIL();
                    if (draweeView.getController() != null) {
                        Animatable animatable = draweeView.getController().getAnimatable();
                        if (animatable instanceof AnimatedDrawable2) {
                            ((AnimatedDrawable2) animatable).setAnimationListener(c874190YBa.k);
                        }
                    }
                }
                if (c874190YBa.l) {
                    c874190YBa.LJJII();
                }
            }
        };
        if (C433901fi.LIZ() == 0) {
            Context context2 = this.h;
            if (context2 != null && (!z || intValue != 5)) {
                Drawable drawable = context2.getResources().getDrawable(R.drawable.__res_0x7f084223);
                drawable.setBounds(0, (int) UIUtils.dip2Px(this.h, 0.5f), (int) UIUtils.dip2Px(this.h, 15.0f), (int) UIUtils.dip2Px(this.h, 15.5f));
                this.k.setCompoundDrawables(drawable, null, null, null);
            }
        } else {
            this.k.setVisibility(8);
        }
        this.I = new C865800Xr5((ViewGroup) view, null, null, null);
        SearchRecommendWordsCover searchRecommendWordsCover = this.r;
        searchRecommendWordsCover.b = (BlurOverlapSimpleDraweeView) this.b;
        if (searchRecomWordModel != null) {
            this.s = new ShowSearchVideoRecommendWordsCoverHelper(searchRecomWordModel, this, searchRecommendWordsCover);
        }
    }
}
