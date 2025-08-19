package X;

import android.content.Context;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.utils.LayoutParamExtensionsKt;
import com.bytedance.android.ug.UGFileUtilsKt;
import com.bytedance.lighten.core.CircleOptions;
import com.bytedance.lighten.core.ImagePiplinePriority;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.c2page.common.C2Scene;
import com.ss.android.ugc.aweme.c2page.common.newarchitecture.card.base.C2Card;
import com.ss.android.ugc.aweme.c2page.common.newarchitecture.card.base.C2Section;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.jingxuan.core.experiment.JXHomePageC2UIExp;
import com.ss.android.ugc.aweme.local_test.LocalTest;
import com.ss.android.ugc.aweme.ml.video.channel.abtest.MLChannelPerfOpt1;
import com.ss.android.ugc.aweme.ml.video.channel.experiment.DanmakuShowThresholdSetting;
import com.ss.android.ugc.aweme.ml.video.channel.newarch.card.c1card.C1CardMonitorPresenter;
import com.ss.android.ugc.aweme.ml.video.channel.newarch.card.common.route.RouteInnerPresenter;
import com.ss.android.ugc.aweme.ml.video.channel.newarch.card.playablevideo.PlayerContainerSection;
import com.ss.android.ugc.aweme.ml.video.channel.newarch.card.playablevideo.StaticContainerSection;
import com.ss.android.ugc.aweme.ml.video.channel.newarch.card.playablevideo.top.history.HistoryPresenter;
import com.ss.android.ugc.aweme.ml.video.channel.newarch.card.playablevideo.top.normal.NormalContainerSection;
import com.ss.android.ugc.aweme.ml.video.channel.newarch.utils.CardType;
import com.ss.android.ugc.aweme.ml.video.channel.utils.CardUIUtilsKt;
import com.ss.android.ugc.aweme.o.focusplay.common.CardContextState;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.ugc.aweme.DanmakuControlStruct;
import java.util.List;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.math.MathKt__MathJVMKt;
import kotlin.reflect.KClass;

/* renamed from: X.0tv1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public class C1688000tv1 extends C2Card implements C0MES, InterfaceC2204151B8g {
    public final C1688130tvE n = new C1688130tvE();
    public final C1687740tub o = new C1687740tub();
    public final C1687300ttt p = new C1687300ttt(null, false, 15);

    @Override // X.InterfaceC2204151B8g
    public final View LJIJJLI() {
        return null;
    }

    @Override // X.InterfaceC2204151B8g
    public final boolean LJJIII() {
        return true;
    }

    @Override // com.ss.android.ugc.aweme.c2page.common.newarchitecture.card.base.C2Card
    public final float LJJIJIL() {
        return 0.49f;
    }

    @Override // com.ss.android.ugc.aweme.c2page.common.newarchitecture.card.base.C2Card
    public final float LJJIJLIJ() {
        return 0.51f;
    }

    public C1687300ttt LJJJI() {
        return this.p;
    }

    public InterfaceC1688340tvZ LJJJIL() {
        return this.n;
    }

    @Override // com.ss.android.ugc.aweme.c2page.common.newarchitecture.card.base.C2Card
    public final String LJJIJIIJIL() {
        return CardType.PLAYABLE_NORMAL_VIDEO.getType();
    }

    public void LJJJJ() {
        LJIJ().LJIIJ(LJJJIL(), "mainTitle");
    }

    @Override // com.ss.android.ugc.aweme.c2page.common.newarchitecture.card.base.C2Section
    public List<AbstractC2204171B8i> LJIILIIL() {
        return CollectionsKt__CollectionsKt.listOf((Object[]) new AbstractC2204171B8i[]{new RouteInnerPresenter(), new AbstractC2204171B8i() { // from class: X.0tse
            @Override // X.AbstractC2204171B8i
            public final void onCardViewCreated(View itemView) {
                Intrinsics.checkNotNullParameter(itemView, "itemView");
                super.onCardViewCreated(itemView);
            }

            @Override // X.AbstractC2204171B8i
            public final void onBindData(Aweme aweme) {
                String string;
                Intrinsics.checkNotNullParameter(aweme, "aweme");
                super.onBindData(aweme);
                String string2 = UGFileUtilsKt.getContext().getString(R.string.__res_0x7f115daa, CardUIUtilsKt.LIZIZ(aweme));
                Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                DanmakuControlStruct danmakuControlStruct = aweme.danmakuControl;
                if (danmakuControlStruct != null && danmakuControlStruct.enableDanmaku && danmakuControlStruct.danmakuCnt >= DanmakuShowThresholdSetting.LIZ()) {
                    string = UGFileUtilsKt.getContext().getString(R.string.__res_0x7f115dbd, C1HGI.LIZIZ(danmakuControlStruct.danmakuCnt));
                } else {
                    string = "";
                }
                View rootView = getRootView();
                if (rootView != null) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(CardUIUtilsKt.LIZ(aweme));
                    sb.append(' ');
                    sb.append(string2);
                    sb.append(' ');
                    sb.append(string);
                    sb.append(' ');
                    sb.append(CardUIUtilsKt.LJIIIIZZ(aweme));
                    rootView.setContentDescription(StringBuilderCache.release(sb));
                }
            }
        }, new C1688380tvd(LJJJIL()), new HistoryPresenter(), new C1CardMonitorPresenter()});
    }

    @Override // com.ss.android.ugc.aweme.c2page.common.newarchitecture.card.base.C2Section
    public final Map<KClass<? extends C2Section>, Integer> LJIILJJIL() {
        KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(PlayerContainerSection.class);
        Integer numValueOf = Integer.valueOf(R.id.v4__res_0x7f0a90bb);
        KClass orCreateKotlinClass2 = Reflection.getOrCreateKotlinClass(C1686820tt7.class);
        Integer numValueOf2 = Integer.valueOf(R.id.l3__res_0x7f0a5191);
        return MapsKt__MapsKt.mapOf(TuplesKt.to(orCreateKotlinClass, numValueOf), TuplesKt.to(Reflection.getOrCreateKotlinClass(StaticContainerSection.class), numValueOf), TuplesKt.to(Reflection.getOrCreateKotlinClass(NormalContainerSection.class), numValueOf), TuplesKt.to(orCreateKotlinClass2, numValueOf2), TuplesKt.to(Reflection.getOrCreateKotlinClass(C1687340ttx.class), numValueOf2), TuplesKt.to(Reflection.getOrCreateKotlinClass(C1686970ttM.class), numValueOf2), TuplesKt.to(Reflection.getOrCreateKotlinClass(C1687930tuu.class), Integer.valueOf(R.id.vhs)));
    }

    @Override // com.ss.android.ugc.aweme.c2page.common.newarchitecture.card.base.C2Section
    public final List<C2Section> LJIILL() {
        List<C2Section> listMutableListOf = CollectionsKt__CollectionsKt.mutableListOf(new PlayerContainerSection(), new StaticContainerSection(), new NormalContainerSection(), new C2Section() { // from class: X.0tuX
            public final int i = R.id.mlg;

            @Override // com.ss.android.ugc.aweme.c2page.common.newarchitecture.card.base.C2Section
            public final List<AbstractC2204171B8i> LJIILIIL() {
                return CollectionsKt__CollectionsJVMKt.listOf(new AbstractC2204171B8i() { // from class: X.0tuW
                    @Override // X.AbstractC2204171B8i
                    public final void onCardViewCreated(View itemView) {
                        C2335241GMl c2335241GMlLIZIZ;
                        C2335201GMh c2335201GMhLIZIZ;
                        Integer numLIZ;
                        Intrinsics.checkNotNullParameter(itemView, "itemView");
                        View rootView = getRootView();
                        if (rootView != null && (c2335241GMlLIZIZ = JXHomePageC2UIExp.LIZIZ()) != null && (c2335201GMhLIZIZ = c2335241GMlLIZIZ.LIZIZ()) != null && (numLIZ = c2335201GMhLIZIZ.LIZ()) != null) {
                            float fIntValue = numLIZ.intValue();
                            LayoutParamExtensionsKt.LJIILL(rootView, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, fIntValue, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                            LayoutParamExtensionsKt.LJIIJ(rootView, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, fIntValue, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                        }
                    }

                    @Override // X.AbstractC2204171B8i
                    public final void onBindData(Aweme aweme) {
                        SmartImageView smartImageView;
                        ImagePiplinePriority imagePiplinePriority;
                        Intrinsics.checkNotNullParameter(aweme, "aweme");
                        super.onBindData(aweme);
                        View rootView = getRootView();
                        UrlModel avatarThumb = null;
                        if ((rootView instanceof SmartImageView) && (smartImageView = (SmartImageView) rootView) != null) {
                            User author = aweme.getAuthor();
                            if (author != null) {
                                avatarThumb = author.getAvatarThumb();
                            }
                            LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(C2227308hI.LIZ(avatarThumb));
                            if (MLChannelPerfOpt1.LIZ().LIZIZ() == 1) {
                                imagePiplinePriority = ImagePiplinePriority.HIGH;
                            } else {
                                imagePiplinePriority = ImagePiplinePriority.MEDIUM;
                            }
                            lightenImageRequestBuilderLoad.LJJIIJZLJL = imagePiplinePriority;
                            lightenImageRequestBuilderLoad.callerId(C2Scene.HOMEPAGE_MEDIUM_VIDEO.getValue());
                            float f = 20;
                            int iRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                            int iRoundToInt2 = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                            lightenImageRequestBuilderLoad.LJIILIIL = iRoundToInt;
                            lightenImageRequestBuilderLoad.LJIILJJIL = iRoundToInt2;
                            CircleOptions.Builder builderNewBuilder = CircleOptions.newBuilder();
                            builderNewBuilder.roundAsCircle(true);
                            int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(smartImageView.getContext(), R.color.__res_0x7f0600f2);
                            float fApplyDimension = TypedValue.applyDimension(1, 0.5f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics());
                            builderNewBuilder.LIZJ = iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2;
                            builderNewBuilder.LIZIZ = fApplyDimension;
                            lightenImageRequestBuilderLoad.circle(builderNewBuilder.build());
                            lightenImageRequestBuilderLoad.placeholder(R.drawable.ic_img_signin_defaultavatar);
                            lightenImageRequestBuilderLoad.into(smartImageView);
                            lightenImageRequestBuilderLoad.display();
                        }
                        View rootView2 = getRootView();
                        if (rootView2 != null) {
                            C1BG0.LIZIZ(rootView2);
                        }
                    }
                });
            }

            @Override // com.ss.android.ugc.aweme.c2page.common.newarchitecture.card.base.C2Section
            public final InterfaceC1688400tvf LJIIZILJ(Context context, ViewGroup viewParent) {
                Intrinsics.checkNotNullParameter(viewParent, "viewParent");
                Intrinsics.checkNotNullParameter(context, "context");
                C1688390tve c1688390tve = InterfaceC1688400tvf.LIZIZ;
                int i = this.i;
                c1688390tve.getClass();
                return new C1687450tu8(i);
            }
        }, new C1687750tuc(this.o), new C1687930tuu());
        if (LJJJIL().LJFF()) {
            listMutableListOf.add(new C1688100tvB(R.id.tv_title, LJJJIL()));
        } else {
            listMutableListOf.add(new C1688100tvB(R.id.tk5, LJJJIL()));
        }
        if (LJJJI().LIZLLL) {
            if (LJJJI().LIZ) {
                listMutableListOf.add(new C1686820tt7());
            }
            if (LJJJI().LIZIZ.LIZ) {
                listMutableListOf.add(new C1687340ttx(LJJJI().LIZIZ));
            }
            if (LJJJI().LIZJ) {
                listMutableListOf.add(new C1686970ttM(new C1687310ttu()));
            }
        } else {
            final C1687300ttt c1687300tttLJJJI = LJJJI();
            listMutableListOf.add(new C2Section(c1687300tttLJJJI) { // from class: X.0tu7
                public final C1687300ttt i;

                /* JADX WARN: Multi-variable type inference failed */
                @Override // com.ss.android.ugc.aweme.c2page.common.newarchitecture.card.base.C2Section
                public final List<AbstractC2204171B8i> LJIILIIL() {
                    return CollectionsKt__CollectionsKt.mutableListOf(new AbstractC2204171B8i(this.i) { // from class: X.0tu6
                        public final C1687300ttt a;

                        {
                            Intrinsics.checkNotNullParameter(descConfig, "descConfig");
                            this.a = descConfig;
                        }

                        @Override // X.AbstractC2204171B8i
                        public final void onCardViewCreated(View itemView) {
                            Intrinsics.checkNotNullParameter(itemView, "itemView");
                            super.onCardViewCreated(itemView);
                            if (!this.a.LIZLLL) {
                                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.fv_);
                                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(8);
                                    return;
                                }
                                return;
                            }
                            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.fv_);
                            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 == null) {
                                return;
                            }
                            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setVisibility(0);
                        }
                    });
                }

                {
                    Intrinsics.checkNotNullParameter(c1687300tttLJJJI, "descConfig");
                    this.i = c1687300tttLJJJI;
                }

                @Override // com.ss.android.ugc.aweme.c2page.common.newarchitecture.card.base.C2Section
                public final InterfaceC1688400tvf LJIIZILJ(Context context, ViewGroup viewParent) {
                    Intrinsics.checkNotNullParameter(viewParent, "viewParent");
                    Intrinsics.checkNotNullParameter(context, "context");
                    InterfaceC1688400tvf.LIZIZ.getClass();
                    return new C1687450tu8(R.id.fv_);
                }
            });
        }
        if (LocalTest.get().isMLChannelDebugOpen()) {
            listMutableListOf.add(new C1688070tv8());
        }
        return listMutableListOf;
    }

    @Override // X.InterfaceC2204151B8g
    public final void LJJZZI(CardContextState contextState) {
        Intrinsics.checkNotNullParameter(contextState, "contextState");
    }

    @Override // X.InterfaceC2204151B8g
    public final void LJJZZIII(CardContextState contextState) {
        Intrinsics.checkNotNullParameter(contextState, "contextState");
    }

    @Override // com.ss.android.ugc.aweme.c2page.common.newarchitecture.card.base.C2Card
    public boolean LJJIZ(Aweme aweme) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        return C1688430tvi.LIZIZ(aweme);
    }

    @Override // com.ss.android.ugc.aweme.c2page.common.newarchitecture.card.base.C2Section
    /* renamed from: LJJJ, reason: merged with bridge method [inline-methods] */
    public InterfaceC1688460tvl LJIIZILJ(Context context, ViewGroup viewParent) {
        Intrinsics.checkNotNullParameter(viewParent, "viewParent");
        Intrinsics.checkNotNullParameter(context, "context");
        LJJJJ();
        return C1688470tvm.LIZ(InterfaceC1688460tvl.LIZ, R.layout.__res_0x7f0d2601);
    }
}
