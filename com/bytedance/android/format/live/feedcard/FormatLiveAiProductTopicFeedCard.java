package com.bytedance.android.format.live.feedcard;

import X.AbstractC2278081DzP;
import X.C049J;
import X.C05HC;
import X.C1637570sbg;
import X.C1681040tjn;
import X.C1E0C;
import X.C1E22;
import X.C1E23;
import X.C21287318Ce;
import X.C2202641B2l;
import X.C2202751B2w;
import X.C2271251DoO;
import X.C2277631Dyg;
import X.C2277901Dz7;
import X.C2278671E0w;
import X.C928390a9q;
import X.C945080aal;
import X.InterfaceC1322340kPF;
import X.InterfaceC20091213cZ;
import X.InterfaceC2202731B2u;
import X.InterfaceC2277611Dye;
import X.InterfaceC2278951E1y;
import Y.AConsumerS136S0100000_49;
import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.Surface;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.annie.api.card.HybridCard;
import com.bytedance.android.format.api.FormatApi;
import com.bytedance.android.format.live.feedcard.FormatLiveAiProductTopicFeedCard;
import com.bytedance.android.format.live.model.FormatLiveMonitorData;
import com.bytedance.android.format.live.rips.video.FormatLiveVideoLogic;
import com.bytedance.android.format.model.FormatLivePlayInfo;
import com.bytedance.android.format.model.FormatLiveRoom;
import com.bytedance.android.format.model.FormatLiveRoomType;
import com.bytedance.android.format.ui.FormatHeadLineTextView;
import com.bytedance.android.format.utils.FormatUtil;
import com.bytedance.android.formatapi.service.IFormatOuterService;
import com.bytedance.android.formatimpl.service.FormatOuterService;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.ImageUtil;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.common.utility.DeviceUtils;
import com.bytedance.dux.tools.DuxUnitExtensionKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import com.ss.android.ugc.aweme.feed.mapmode.utils.MapModeKtxKt;
import com.ss.android.ugc.aweme.utils.FormatExtensionKtKt;
import com.ss.android.ugc.aweme.utils.FragmentBundleDataDelegateKt;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.tt.miniapphost.AppbrandHostConstants;
import io.reactivex.Observable;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS347S0000000_49;
import kotlin.jvm.internal.ALambdaS223S1100000_49;
import kotlin.jvm.internal.ALambdaS933S0100000_49;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes46.dex */
public final class FormatLiveAiProductTopicFeedCard extends AbstractC2278081DzP implements InterfaceC20091213cZ {
    public View D;
    public FrameLayout E;
    public HybridCard F;
    public FrameLayout G;
    public FrameLayout H;
    public HSImageView I;

    /* renamed from: J, reason: collision with root package name */
    public FormatHeadLineTextView f5354J;
    public FrameLayout K;
    public FrameLayout L;
    public FrameLayout M;
    public int N;

    /* renamed from: O, reason: collision with root package name */
    public boolean f5355O;
    public InterfaceC2277611Dye P;
    public String Q;
    public boolean R;
    public final Lazy S;
    public final FormatLiveAiProductTopicFeedCard$playerViewStub$1 T;

    @Override // X.AbstractC2278081DzP
    public final int LJI() {
        return R.layout.__res_0x7f0d3b91;
    }

    @Override // X.InterfaceC20091213cZ
    public final /* synthetic */ Surface getSurface() {
        return null;
    }

    @Override // X.InterfaceC20091213cZ
    public final boolean isUseTextureViewDirectly() {
        return true;
    }

    @Override // X.InterfaceC20091213cZ
    public final /* synthetic */ boolean useForSharePlayer() {
        return false;
    }

    @Override // X.AbstractC2278081DzP
    public final int LJIIIIZZ() {
        return this.N;
    }

    @Override // X.AbstractC2278081DzP
    public final String LJIIIZ() {
        return String.valueOf(FormatLiveRoomType.SINGLE.getValue());
    }

    @Override // X.InterfaceC20091213cZ
    public final FrameLayout getPlayViewContainer() {
        FrameLayout frameLayout = this.K;
        if (frameLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("videoContainer");
            return null;
        }
        return frameLayout;
    }

    @Override // X.InterfaceC928400a9r
    public final void onResume() {
        if (this.f5355O) {
            return;
        }
        this.f5355O = true;
        LJIJI();
    }

    @Override // X.InterfaceC928400a9r
    public final void onPause() {
        if (!this.f5355O) {
            return;
        }
        this.f5355O = false;
        InterfaceC2277611Dye interfaceC2277611Dye = this.P;
        if (interfaceC2277611Dye != null) {
            interfaceC2277611Dye.pause();
        }
        LJIILJJIL("avatar_live_preview_duration", new HashMap<>());
    }

    @Override // X.InterfaceC928400a9r
    public final void onViewHolderUnSelected() {
        if (!this.f5355O) {
            return;
        }
        this.f5355O = false;
        InterfaceC2277611Dye interfaceC2277611Dye = this.P;
        if (interfaceC2277611Dye != null) {
            interfaceC2277611Dye.pause();
        }
        LJIILJJIL("avatar_live_preview_duration", new HashMap<>());
    }

    /* JADX WARN: Type inference failed for: r0v7, types: [com.bytedance.android.format.live.feedcard.FormatLiveAiProductTopicFeedCard$playerViewStub$1] */
    public FormatLiveAiProductTopicFeedCard() {
        C21287318Ce.LIZ.getValue();
        this.N = FormatLiveRoom.PlayType.Unknown.getType();
        this.S = LazyKt__LazyJVMKt.lazy(AFLambdaS347S0000000_49.get$arr$(20));
        this.T = new InterfaceC2278951E1y() { // from class: com.bytedance.android.format.live.feedcard.FormatLiveAiProductTopicFeedCard$playerViewStub$1
            @Override // X.InterfaceC2278951E1y
            public final void LIZIZ() {
            }

            @Override // X.InterfaceC2278951E1y
            public final InterfaceC20091213cZ LIZ() {
                return this.LIZ;
            }

            @Override // X.InterfaceC2278951E1y
            public final C1E22 getCover() {
                final FormatLiveAiProductTopicFeedCard formatLiveAiProductTopicFeedCard = this.LIZ;
                return new C1E22() { // from class: X.1E0u
                    @Override // X.C1E22
                    public final boolean isVisible() {
                        return formatLiveAiProductTopicFeedCard.R;
                    }

                    @Override // X.C1E22
                    public final void LIZ(Map<String, ? extends Object> map) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("setup banner content ");
                        sb.append(map);
                        ALogger.d("FormatLiveAiProductTopicFeedCard", StringBuilderCache.release(sb));
                        if (map != null) {
                            FormatLiveAiProductTopicFeedCard formatLiveAiProductTopicFeedCard2 = formatLiveAiProductTopicFeedCard;
                            FrameLayout frameLayout = formatLiveAiProductTopicFeedCard2.E;
                            if (frameLayout != null) {
                                frameLayout.setVisibility(0);
                            }
                            HybridCard hybridCard = formatLiveAiProductTopicFeedCard2.F;
                            if (hybridCard != null && hybridCard.isLoaded()) {
                                return;
                            }
                            HybridCard hybridCard2 = formatLiveAiProductTopicFeedCard2.F;
                            if (hybridCard2 != null) {
                                hybridCard2.updateGlobalProps(MapsKt__MapsKt.mapOf(TuplesKt.to("format_live_banner_data", FormatExtensionKtKt.toJSONString(map)), TuplesKt.to("format_live_show", Boolean.valueOf(formatLiveAiProductTopicFeedCard2.R)), TuplesKt.to("format_live_animation_type", LiveAudienceAvatarConfig.DEFAULT)));
                            }
                            HybridCard hybridCard3 = formatLiveAiProductTopicFeedCard2.F;
                            if (hybridCard3 == null) {
                                return;
                            }
                            hybridCard3.load(null, null);
                        }
                    }

                    @Override // X.C1E22
                    public final void setVisible(boolean z, boolean z2) {
                        String str;
                        String strContainerId;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("set banner visible ");
                        sb.append(z);
                        ALogger.d("FormatLiveAiProductTopicFeedCard", StringBuilderCache.release(sb));
                        FormatLiveAiProductTopicFeedCard formatLiveAiProductTopicFeedCard2 = formatLiveAiProductTopicFeedCard;
                        formatLiveAiProductTopicFeedCard2.R = z;
                        HybridCard hybridCard = formatLiveAiProductTopicFeedCard2.F;
                        if (hybridCard != null) {
                            Pair[] pairArr = new Pair[3];
                            pairArr[0] = TuplesKt.to("show", Boolean.valueOf(z));
                            if (z2) {
                                str = "fade";
                            } else {
                                str = LiveAudienceAvatarConfig.DEFAULT;
                            }
                            pairArr[1] = TuplesKt.to("animation_type", str);
                            HybridCard hybridCard2 = formatLiveAiProductTopicFeedCard.F;
                            if (hybridCard2 != null) {
                                strContainerId = hybridCard2.containerId();
                            } else {
                                strContainerId = null;
                            }
                            pairArr[2] = TuplesKt.to("container_id", strContainerId);
                            hybridCard.sendJsEvent("format_live_banner_show", MapsKt__MapsKt.mapOf(pairArr));
                        }
                        FrameLayout frameLayout = formatLiveAiProductTopicFeedCard.E;
                        if (frameLayout != null) {
                            frameLayout.setVisibility(0);
                        }
                    }
                };
            }

            @Override // X.InterfaceC2278951E1y
            public final C1E23 getOpeningChatView() {
                View view = this.LIZ.D;
                if (view != null) {
                    return new C2278671E0w(view, false, AFLambdaS347S0000000_49.get$arr$(21));
                }
                return null;
            }

            @Override // X.InterfaceC2278951E1y
            public final void LIZJ(String content) {
                Intrinsics.checkNotNullParameter(content, "content");
                MapModeKtxKt.runOnUiThread(this, 0L, new ALambdaS223S1100000_49(this.LIZ, content, 0));
            }

            @Override // X.InterfaceC2278951E1y
            public final void updateBackground(final String str, final int i) {
                final FormatLiveAiProductTopicFeedCard formatLiveAiProductTopicFeedCard = this.LIZ;
                MapModeKtxKt.runOnUiThread(this, 0L, new Function0<Unit>() { // from class: com.bytedance.android.format.live.feedcard.FormatLiveAiProductTopicFeedCard$playerViewStub$1$updateBackground$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public /* bridge */ /* synthetic */ Unit invoke() {
                        boolean z;
                        String str2 = str;
                        if (str2 != null && str2.length() != 0) {
                            z = false;
                        } else {
                            z = true;
                        }
                        if (z) {
                            formatLiveAiProductTopicFeedCard.Q = null;
                        } else if (!Intrinsics.areEqual(formatLiveAiProductTopicFeedCard.Q, str)) {
                            formatLiveAiProductTopicFeedCard.LJIILL();
                            HSImageView hSImageView = formatLiveAiProductTopicFeedCard.I;
                            String str3 = str;
                            ImageUtil.LJ(hSImageView, new ImageModel(str3, CollectionsKt__CollectionsJVMKt.listOf(str3)), 0);
                            formatLiveAiProductTopicFeedCard.Q = str;
                        }
                        if (i == 3) {
                            HSImageView hSImageView2 = formatLiveAiProductTopicFeedCard.I;
                            if (hSImageView2 != null) {
                                hSImageView2.setVisibility(0);
                            }
                        } else {
                            HSImageView hSImageView3 = formatLiveAiProductTopicFeedCard.I;
                            if (hSImageView3 != null) {
                                hSImageView3.setVisibility(8);
                            }
                        }
                        if (i == 2) {
                            FrameLayout frameLayout = formatLiveAiProductTopicFeedCard.K;
                            if (frameLayout != null) {
                                frameLayout.setVisibility(0);
                            } else {
                                Intrinsics.throwUninitializedPropertyAccessException("videoContainer");
                            }
                        } else {
                            FrameLayout frameLayout2 = formatLiveAiProductTopicFeedCard.K;
                            if (frameLayout2 != null) {
                                frameLayout2.setVisibility(8);
                            } else {
                                Intrinsics.throwUninitializedPropertyAccessException("videoContainer");
                            }
                        }
                        return Unit.INSTANCE;
                    }
                });
            }
        };
    }

    @Override // X.AbstractC2278081DzP
    public final void LJIIJJI() {
        super.LJIIJJI();
        FrameLayout frameLayout = this.G;
        if (frameLayout != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(frameLayout);
        }
        InterfaceC2277611Dye interfaceC2277611Dye = this.P;
        if (interfaceC2277611Dye != null) {
            C2277631Dyg.LIZIZ(interfaceC2277611Dye);
        }
        this.P = null;
        if (this.f4760m == FormatLivePlayInfo.TaskType.ScriptInteract.getType()) {
            TransmitHandler transmitHandler = FormatUtil.LIZ;
            FormatUtil.LIZ(this.d);
        }
    }

    public final void LJIJI() {
        FormatHeadLineTextView formatHeadLineTextView;
        InterfaceC2277611Dye interfaceC2277611Dye = this.P;
        if (interfaceC2277611Dye != null) {
            interfaceC2277611Dye.LJI(this.T);
        }
        InterfaceC2277611Dye interfaceC2277611Dye2 = this.P;
        if (interfaceC2277611Dye2 != null) {
            interfaceC2277611Dye2.resume();
        }
        LJIILLIIL();
        IFormatOuterService iFormatOuterService = (IFormatOuterService) this.S.getValue();
        if (iFormatOuterService != null) {
            String strLJFF = iFormatOuterService.LJFF();
            if (C049J.LIZ(strLJFF) && (formatHeadLineTextView = this.f5354J) != null) {
                C049J.LIZIZ(formatHeadLineTextView, strLJFF);
            }
        }
    }

    @Override // X.InterfaceC928400a9r
    public final void LIZ(long j) {
        this.f4761t = j;
        if (this.f5355O) {
            return;
        }
        this.f5355O = true;
        LJIJI();
    }

    @Override // X.AbstractC2278081DzP
    public final void LIZLLL(final Function2<? super Boolean, ? super String, Unit> resultCallback) {
        Intrinsics.checkNotNullParameter(resultCallback, "resultCallback");
        IFormatOuterService iFormatOuterServiceLJIIIIZZ = FormatOuterService.LJIIIIZZ();
        Context context = this.c;
        if (context != null) {
            FrameLayout frameLayout = this.K;
            if (frameLayout == null) {
                Intrinsics.throwUninitializedPropertyAccessException("videoContainer");
                frameLayout = null;
            }
            this.M = frameLayout;
            C1681040tjn c1681040tjn = FormatLiveVideoLogic.Companion;
            Context context2 = this.c;
            FrameLayout frameLayout2 = this.G;
            int i = this.w;
            int i2 = this.x;
            int iLJIIJ = AbstractC2278081DzP.LJIIJ();
            c1681040tjn.getClass();
            FrameLayout frameLayoutLIZ = C1681040tjn.LIZ(context2, frameLayout2, i, i2, iLJIIJ);
            Intrinsics.checkNotNullParameter(frameLayoutLIZ, "<set-?>");
            this.K = frameLayoutLIZ;
            if (iFormatOuterServiceLJIIIIZZ != null) {
                iFormatOuterServiceLJIIIIZZ.LJI();
                C2202641B2l c2202641B2l = C2202641B2l.LIZ;
                C2202751B2w c2202751B2w = new C2202751B2w(context, this.d, "", 0);
                Bundle bundle = new Bundle();
                LIZJ(bundle);
                FragmentBundleDataDelegateKt.put(bundle, "source", "feed");
                c2202751B2w.LJ = bundle;
                Bundle bundle2 = new Bundle();
                FragmentBundleDataDelegateKt.put(bundle2, "enter_from", "homepage_hot");
                FragmentBundleDataDelegateKt.put(bundle2, "enter_method", "live_cell");
                FragmentBundleDataDelegateKt.put(bundle2, "item_id", this.f);
                c2202751B2w.LJFF = bundle2;
                c2202641B2l.LIZIZ(c2202751B2w, new InterfaceC2202731B2u() { // from class: X.1Dyx
                    @Override // X.InterfaceC2202731B2u
                    public final void LIZ(String reason, boolean z) {
                        InterfaceC2277611Dye interfaceC2277611Dye;
                        Intrinsics.checkNotNullParameter(reason, "reason");
                        resultCallback.invoke(Boolean.valueOf(z), reason);
                        if (z && (interfaceC2277611Dye = this.P) != null) {
                            interfaceC2277611Dye.LJIIIZ(1);
                        }
                    }
                });
            }
        }
    }

    @Override // X.AbstractC2278081DzP, X.InterfaceC928400a9r
    public final void LIZIZ(FrameLayout view, TextView onlineNumTv, HashMap params, C928390a9q callback, Integer num) throws Resources.NotFoundException {
        FrameLayout frameLayout;
        FrameLayout frameLayout2;
        HSImageView hSImageView;
        FormatHeadLineTextView formatHeadLineTextView;
        ViewGroup.LayoutParams layoutParams;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        FrameLayout frameLayout3;
        View view2;
        View viewFindViewWithTag;
        ViewGroup.MarginLayoutParams marginLayoutParams2;
        float dimension;
        Resources resources;
        int iIntValue;
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(onlineNumTv, "onlineNumTv");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        super.LIZIZ(view, onlineNumTv, params, callback, num);
        View view3 = this.b;
        Object parent = null;
        if (view3 != null) {
            frameLayout = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view3, R.id.i86);
        } else {
            frameLayout = null;
        }
        this.G = frameLayout;
        View view4 = this.b;
        if (view4 != null) {
            frameLayout2 = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view4, R.id.iu_);
        } else {
            frameLayout2 = null;
        }
        this.H = frameLayout2;
        View view5 = this.b;
        if (view5 != null) {
            hSImageView = (HSImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view5, R.id.blo);
        } else {
            hSImageView = null;
        }
        this.I = hSImageView;
        View view6 = this.b;
        if (view6 != null) {
            formatHeadLineTextView = (FormatHeadLineTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view6, R.id.kmt);
        } else {
            formatHeadLineTextView = null;
        }
        this.f5354J = formatHeadLineTextView;
        if (formatHeadLineTextView != null) {
            layoutParams = formatHeadLineTextView.getLayoutParams();
        } else {
            layoutParams = null;
        }
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        } else {
            marginLayoutParams = null;
        }
        int navigationBarHeight = 0;
        if (marginLayoutParams != null) {
            if (num != null) {
                iIntValue = num.intValue();
            } else {
                iIntValue = 0;
            }
            marginLayoutParams.bottomMargin = DuxUnitExtensionKt.dp2px(369 - iIntValue);
            FormatHeadLineTextView formatHeadLineTextView2 = this.f5354J;
            if (formatHeadLineTextView2 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(formatHeadLineTextView2, marginLayoutParams);
            }
        }
        IFormatOuterService iFormatOuterService = (IFormatOuterService) this.S.getValue();
        if (iFormatOuterService != null) {
            String strLJFF = iFormatOuterService.LJFF();
            if (C049J.LIZ(strLJFF)) {
                FormatHeadLineTextView formatHeadLineTextView3 = this.f5354J;
                if (formatHeadLineTextView3 != null) {
                    C049J.LIZIZ(formatHeadLineTextView3, strLJFF);
                }
            } else {
                iFormatOuterService.LIZJ("setContentView");
            }
        }
        View view7 = this.b;
        if (view7 != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view7, R.id.sln);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
        }
        this.D = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View view8 = this.b;
        if (view8 != null) {
            frameLayout3 = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view8, R.id.fa3);
        } else {
            frameLayout3 = null;
        }
        this.E = frameLayout3;
        if (frameLayout3 != null) {
            String strLJII = C1E0C.LIZ().LJII();
            if (strLJII != null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(strLJII);
                sb.append("&animation_type=fade");
                this.F = C05HC.LIZ(frameLayout3, StringBuilderCache.release(sb));
            }
            ViewGroup.LayoutParams layoutParams2 = frameLayout3.getLayoutParams();
            if ((layoutParams2 instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams2) != null) {
                Context context = this.c;
                if (context != null && (resources = context.getResources()) != null) {
                    dimension = resources.getDimension(R.dimen.__res_0x7f07032d);
                } else {
                    dimension = 0.0f;
                }
                float fLJIIJ = dimension + AbstractC2278081DzP.LJIIJ();
                TransmitHandler transmitHandler = FormatUtil.LIZ;
                Context context2 = this.c;
                if ((context2 instanceof Activity) && context2 != null) {
                    navigationBarHeight = DeviceUtils.getNavigationBarHeight(context2);
                }
                marginLayoutParams2.topMargin = (int) (fLJIIJ - navigationBarHeight);
            }
        }
        View view9 = this.D;
        String str = "";
        if (view9 != null) {
            view9.setVisibility(4);
            ImageView imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view9, R.id.a8z);
            String str2 = this.j;
            ImageUtil.LJIIL(imageView, new ImageModel(str2, CollectionsKt__CollectionsJVMKt.listOf(str2)));
            ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view9, R.id._w_res_0x7f0a0691)).setText(this.i);
            TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view9, R.id.dfb);
            textView.setText("");
            textView.setVisibility(4);
        }
        C1681040tjn c1681040tjn = FormatLiveVideoLogic.Companion;
        Context context3 = this.c;
        FrameLayout frameLayout4 = this.G;
        int i = this.w;
        int i2 = this.x;
        int iLJIIJ = AbstractC2278081DzP.LJIIJ();
        c1681040tjn.getClass();
        FrameLayout frameLayoutLIZ = C1681040tjn.LIZ(context3, frameLayout4, i, i2, iLJIIJ);
        Intrinsics.checkNotNullParameter(frameLayoutLIZ, "<set-?>");
        this.K = frameLayoutLIZ;
        FrameLayout frameLayoutLIZ2 = C1681040tjn.LIZ(this.c, this.H, this.w, this.x, AbstractC2278081DzP.LJIIJ());
        Intrinsics.checkNotNullParameter(frameLayoutLIZ2, "<set-?>");
        this.L = frameLayoutLIZ2;
        this.I = new HSImageView(this.c);
        FrameLayout frameLayout5 = this.L;
        if (frameLayout5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bgContainer");
            frameLayout5 = null;
        }
        frameLayout5.addView(this.I);
        View view10 = this.b;
        if (view10 != null) {
            parent = view10.getParent();
        }
        if ((parent instanceof View) && (view2 = (View) parent) != null && (viewFindViewWithTag = view2.findViewWithTag("product_content_area")) != null) {
            viewFindViewWithTag.setVisibility(8);
        }
        InterfaceC2277611Dye interfaceC2277611DyeLIZ = C2277631Dyg.LIZ(this.d);
        this.P = interfaceC2277611DyeLIZ;
        interfaceC2277611DyeLIZ.LIZ(new InterfaceC1322340kPF() { // from class: X.1DzY
            @Override // X.InterfaceC1322340kPF
            public final void LIZ() {
                this.LIZ.LJIILL();
            }
        });
        InterfaceC2277611Dye interfaceC2277611Dye = this.P;
        if (interfaceC2277611Dye != null) {
            interfaceC2277611Dye.LJI(this.T);
        }
        FormatLiveMonitorData formatLiveMonitorData = FormatLiveMonitorData.API_REQUEST;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH, "/webcast/format/avatar_live/get_play_detail");
        LJ(formatLiveMonitorData, linkedHashMap, this.e, "0", 0, "");
        FormatApi formatApi = C2277901Dz7.LIZ;
        String str3 = this.d;
        if (str3 == null) {
            str3 = "";
        }
        String str4 = this.f;
        if (str4 != null) {
            str = str4;
        }
        Observable observableLIZJ = C2277901Dz7.LIZJ(new C2271251DoO(str3, "homepage_hot", "live_cell", str, ""));
        C1637570sbg c1637570sbg = RxUtil.LIZ;
        RxUtilKt.LIZIZ(observableLIZJ.compose(new C945080aal()).subscribe(new AConsumerS136S0100000_49((Function1) new ALambdaS933S0100000_49(this, 8), 7), new AConsumerS136S0100000_49((Function1) new ALambdaS933S0100000_49(this, 9), 7)), this.y);
    }
}
