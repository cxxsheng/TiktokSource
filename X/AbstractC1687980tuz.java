package X;

import android.content.Context;
import android.content.res.ColorStateList;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import com.GlobalProxyLancet;
import com.bytedance.dux.image.DuxImageView;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.timon.scenecontext.util.SceneContextHookUtil;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.c2page.api.IC2CardService;
import com.ss.android.ugc.aweme.c2page.common.newarchitecture.card.base.C2Card;
import com.ss.android.ugc.aweme.c2page.common.newarchitecture.card.base.C2Section;
import com.ss.android.ugc.aweme.c2page.impl.service.C2CardServiceImpl;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.homepage.tab.util.ViewExtKt;
import com.ss.android.ugc.aweme.jingxuan.core.experiment.JXHomePageC2UIExp;
import com.ss.android.ugc.aweme.local_test.LocalTest;
import com.ss.android.ugc.aweme.ml.video.channel.abtest.MLChannelCardShowDanmaku;
import com.ss.android.ugc.aweme.ml.video.channel.abtest.MLChannelPlacerRevisitVideoExp;
import com.ss.android.ugc.aweme.ml.video.channel.abtest.MLViewLoadOpt;
import com.ss.android.ugc.aweme.ml.video.channel.experiment.CardSectionLocationExp;
import com.ss.android.ugc.aweme.ml.video.channel.newarch.card.common.ClickGuidePresenter;
import com.ss.android.ugc.aweme.ml.video.channel.newarch.card.common.QuestionnairePresenter;
import com.ss.android.ugc.aweme.ml.video.channel.newarch.card.common.digg.DiggClickPresenter;
import com.ss.android.ugc.aweme.ml.video.channel.newarch.card.common.digg.DiggCntPresenter;
import com.ss.android.ugc.aweme.ml.video.channel.newarch.card.common.dislike.DislikePresenter;
import com.ss.android.ugc.aweme.ml.video.channel.newarch.card.common.gesture.GesturePresenter;
import com.ss.android.ugc.aweme.ml.video.channel.newarch.card.common.route.RouteInnerPresenter;
import com.ss.android.ugc.aweme.profile.util.extensions.LayoutParamExtensionsKt;
import com.ss.android.ugc.aweme.profile.util.extensions.UtilityKotlinExtentionsKt;
import com.ss.android.ugc.aweme.utils.ViewExtentionKt;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.KotlinNothingValueException;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.math.MathKt__MathJVMKt;
import kotlin.reflect.KClass;

/* renamed from: X.0tuz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public abstract class AbstractC1687980tuz extends C2Card implements InterfaceC1687100ttZ, InterfaceC1688340tvZ, InterfaceC1686980ttN {
    public final /* synthetic */ C1687310ttu n = new C1687310ttu();
    public final IC2CardService o = C2CardServiceImpl.LJIILIIL();

    @Override // X.InterfaceC1686980ttN
    public final String LJIIIIZZ(Aweme aweme) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        return this.n.LJIIIIZZ(aweme);
    }

    @Override // X.InterfaceC1686980ttN
    public final boolean LJIIJJI() {
        return this.n.LJIIJJI();
    }

    @Override // com.ss.android.ugc.aweme.c2page.common.newarchitecture.card.base.C2Card
    public final float LJJIJIL() {
        return 0.49f;
    }

    @Override // com.ss.android.ugc.aweme.c2page.common.newarchitecture.card.base.C2Card
    public final float LJJIJLIJ() {
        return 0.51f;
    }

    @Override // X.InterfaceC1686980ttN
    public final int getTextColor() {
        return this.n.getTextColor();
    }

    @Override // X.InterfaceC1686980ttN
    public final float getTextSize() {
        return this.n.getTextSize();
    }

    @Override // com.ss.android.ugc.aweme.c2page.common.newarchitecture.card.base.C2Section
    public List<AbstractC2204171B8i> LJIILIIL() {
        List<AbstractC2204171B8i> listMutableListOf = CollectionsKt__CollectionsKt.mutableListOf(new GesturePresenter(), new RouteInnerPresenter(), new C1688260tvR(), new DislikePresenter(), new QuestionnairePresenter(), new C1688380tvd(this), new ClickGuidePresenter(), new AbstractC2204171B8i() { // from class: X.0tt0
            /* JADX WARN: Removed duplicated region for block: B:15:0x0093  */
            @Override // X.AbstractC2204171B8i
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void onBindData(com.ss.android.ugc.aweme.feed.model.Aweme r9) {
                /*
                    r8 = this;
                    java.lang.String r0 = "aweme"
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
                    super.onBindData(r9)
                    com.ss.ugc.aweme.DanmakuControlStruct r0 = r9.danmakuControl
                    r4 = 1
                    r7 = 0
                    if (r0 == 0) goto L93
                    long r5 = r0.danmakuCnt
                    int r0 = com.ss.android.ugc.aweme.ml.video.channel.experiment.DanmakuShowThresholdSetting.LIZ()
                    long r1 = (long) r0
                    int r0 = (r5 > r1 ? 1 : (r5 == r1 ? 0 : -1))
                    if (r0 < 0) goto L93
                    android.content.Context r2 = com.bytedance.android.ug.UGFileUtilsKt.getContext()
                    java.lang.Object[] r1 = new java.lang.Object[r4]
                    java.lang.String r0 = X.C1HGI.LIZIZ(r5)
                    r1[r7] = r0
                    r0 = 2131844541(0x7f115dbd, float:1.9322478E38)
                    java.lang.String r6 = r2.getString(r0, r1)
                L2c:
                    java.lang.StringBuilder r5 = com.bytedance.memoryx.StringBuilderCache.get()
                    java.lang.String r0 = com.ss.android.ugc.aweme.ml.video.channel.utils.CardUIUtilsKt.LJIIIZ(r9)
                    r5.append(r0)
                    r3 = 32
                    r5.append(r3)
                    android.content.Context r2 = com.bytedance.android.ug.UGFileUtilsKt.getContext()
                    java.lang.Object[] r1 = new java.lang.Object[r4]
                    java.lang.String r0 = com.ss.android.ugc.aweme.ml.video.channel.utils.CardUIUtilsKt.LIZIZ(r9)
                    r1[r7] = r0
                    r0 = 2131844522(0x7f115daa, float:1.932244E38)
                    java.lang.String r0 = r2.getString(r0, r1)
                    r5.append(r0)
                    r5.append(r3)
                    r5.append(r6)
                    r5.append(r3)
                    java.lang.Integer r0 = r9.duration
                    if (r0 == 0) goto L91
                    int r0 = r0.intValue()
                L63:
                    java.lang.String r0 = X.C0QY6.LIZ(r0)
                    r5.append(r0)
                    r5.append(r3)
                    java.lang.String r0 = com.ss.android.ugc.aweme.ml.video.channel.utils.CardUIUtilsKt.LJIIIIZZ(r9)
                    r5.append(r0)
                    java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r5)
                    android.view.View r3 = r8.getRootView()
                    if (r3 == 0) goto L90
                    android.content.Context r2 = com.bytedance.android.ug.UGFileUtilsKt.getContext()
                    java.lang.Object[] r1 = new java.lang.Object[r4]
                    r1[r7] = r0
                    r0 = 2131844512(0x7f115da0, float:1.9322419E38)
                    java.lang.String r0 = r2.getString(r0, r1)
                    r3.setContentDescription(r0)
                L90:
                    return
                L91:
                    r0 = 0
                    goto L63
                L93:
                    java.lang.String r6 = ""
                    goto L2c
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C1686750tt0.onBindData(com.ss.android.ugc.aweme.feed.model.Aweme):void");
            }
        }, new C0MZY(), new C2203191B4o());
        C1685680trH.LIZ(new C1686690tsu(), listMutableListOf, MLChannelPlacerRevisitVideoExp.LIZ());
        return listMutableListOf;
    }

    @Override // com.ss.android.ugc.aweme.c2page.common.newarchitecture.card.base.C2Section
    public final Map<KClass<? extends C2Section>, Integer> LJIILJJIL() {
        KClass orCreateKotlinClass;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (MLViewLoadOpt.LIZ().LIZIZ()) {
            orCreateKotlinClass = Reflection.getOrCreateKotlinClass(C1688440tvj.class);
        } else {
            orCreateKotlinClass = Reflection.getOrCreateKotlinClass(this.o.LIZJ().getClass());
        }
        linkedHashMap.putAll(MapsKt__MapsKt.mapOf(TuplesKt.to(Reflection.getOrCreateKotlinClass(C1687090ttY.class), Integer.valueOf(R.id.e5__res_0x7f0a257a)), TuplesKt.to(Reflection.getOrCreateKotlinClass(C1686500tsb.class), Integer.valueOf(R.id.fck)), TuplesKt.to(Reflection.getOrCreateKotlinClass(C1686970ttM.class), Integer.valueOf(R.id.gn_)), TuplesKt.to(Reflection.getOrCreateKotlinClass(C1688040tv5.class), Integer.valueOf(R.id.vx1)), TuplesKt.to(Reflection.getOrCreateKotlinClass(C1687930tuu.class), Integer.valueOf(R.id.vix)), TuplesKt.to(orCreateKotlinClass, Integer.valueOf(R.id.a8d)), TuplesKt.to(Reflection.getOrCreateKotlinClass(C1687910tus.class), Integer.valueOf(R.id.xm9))));
        return linkedHashMap;
    }

    @Override // com.ss.android.ugc.aweme.c2page.common.newarchitecture.card.base.C2Section
    public final List<C2Section> LJIILL() {
        C2Section c2SectionLIZJ;
        ArrayList arrayList = new ArrayList();
        if (MLViewLoadOpt.LIZ().LIZIZ()) {
            c2SectionLIZJ = new C2Section() { // from class: X.0tvj
                @Override // com.ss.android.ugc.aweme.c2page.common.newarchitecture.card.base.C2Section
                public final List<AbstractC2204171B8i> LJIILIIL() {
                    return CollectionsKt__CollectionsJVMKt.listOf(C2CardServiceImpl.LJIILIIL().LJIIJ());
                }

                @Override // com.ss.android.ugc.aweme.c2page.common.newarchitecture.card.base.C2Section
                public final InterfaceC1688400tvf LJIIZILJ(Context context, ViewGroup viewParent) {
                    Intrinsics.checkNotNullParameter(viewParent, "viewParent");
                    Intrinsics.checkNotNullParameter(context, "context");
                    CallScope callScope = new CallScope();
                    AwemePaasTargetUtilsKt.getCurrentAppTarget();
                    if (!callScope.getHasMatched()) {
                        callScope.getCallResult();
                        InterfaceC1688400tvf.LIZIZ.getClass();
                        return new C2204231B8o(R.layout.__res_0x7f0d25dc, "UserInfoNitaView");
                    }
                    callScope.getCallResult();
                    throw new KotlinNothingValueException();
                }
            };
        } else {
            c2SectionLIZJ = this.o.LIZJ();
        }
        arrayList.addAll(CollectionsKt__CollectionsKt.listOf((Object[]) new C2Section[]{new C1687090ttY(this), new C2Section() { // from class: X.0ttK
            @Override // com.ss.android.ugc.aweme.c2page.common.newarchitecture.card.base.C2Section
            public final List<C2Section> LJIILL() {
                C2335201GMh c2335201GMhLJII;
                ArrayList arrayList2 = new ArrayList();
                boolean z = false;
                C1686940ttJ c1686940ttJ = new C1686940ttJ(Integer.valueOf(R.color.__res_0x7f060283), R.color.ConstTextInverse, false, 10);
                C2335241GMl c2335241GMlLIZJ = JXHomePageC2UIExp.LIZJ();
                if (c2335241GMlLIZJ != null && (c2335201GMhLJII = c2335241GMlLIZJ.LJII()) != null) {
                    Integer numLIZ = c2335201GMhLJII.LIZ();
                    if (numLIZ != null) {
                        c1686940ttJ = C1686940ttJ.LIZ(c1686940ttJ, Integer.valueOf(numLIZ.intValue()), null, 29);
                    }
                    Integer numLIZIZ = c2335201GMhLJII.LIZIZ();
                    if (numLIZIZ != null) {
                        c1686940ttJ = C1686940ttJ.LIZ(c1686940ttJ, null, Integer.valueOf(numLIZIZ.intValue()), 23);
                    }
                }
                C1686930ttI c1686930ttI = new C1686930ttI(c1686940ttJ);
                if (CardSectionLocationExp.LIZ().LIZ() == 2 && !JXHomePageC2UIExp.LIZ()) {
                    z = true;
                }
                C1685680trH.LIZ(c1686930ttI, arrayList2, z);
                C1685680trH.LIZ(new C2Section(c1686940ttJ) { // from class: X.0ttH
                    public final C1686940ttJ i;

                    @Override // com.ss.android.ugc.aweme.c2page.common.newarchitecture.card.base.C2Section
                    public final List<AbstractC2204171B8i> LJIILIIL() {
                        List<AbstractC2204171B8i> listMutableListOf = CollectionsKt__CollectionsKt.mutableListOf(new DiggCntPresenter());
                        C1685680trH.LIZ(new DiggClickPresenter(), listMutableListOf, this.i.LJ);
                        return listMutableListOf;
                    }

                    {
                        Intrinsics.checkNotNullParameter(c1686940ttJ, "diggConfig");
                        this.i = c1686940ttJ;
                    }

                    @Override // com.ss.android.ugc.aweme.c2page.common.newarchitecture.card.base.C2Section
                    public final InterfaceC1688400tvf LJIIZILJ(Context context, ViewGroup viewParent) {
                        int iRoundToInt;
                        int iRoundToInt2;
                        float fIntValue;
                        Intrinsics.checkNotNullParameter(viewParent, "viewParent");
                        Intrinsics.checkNotNullParameter(context, "context");
                        C1688390tve c1688390tve = InterfaceC1688400tvf.LIZIZ;
                        LinearLayout linearLayout = new LinearLayout(context);
                        linearLayout.setOrientation(0);
                        DuxImageView duxImageView = new DuxImageView(context, null, 6, 0);
                        duxImageView.setId(R.id.iv_icon);
                        SceneContextHookUtil.setViewInvokePoint(duxImageView, "com.ss.android.ugc.aweme.ml.video.channel.newarch.card.common.digg.DiggCntSectionWithShadowLight.generateSectionView()");
                        duxImageView.setImageResource(R.drawable.__res_0x7f0848f0);
                        Integer num = this.i.LIZIZ;
                        if (num != null) {
                            iRoundToInt = UtilityKotlinExtentionsKt.getDpInt(num.intValue());
                        } else {
                            iRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 12, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                        }
                        Integer num2 = this.i.LIZIZ;
                        if (num2 != null) {
                            iRoundToInt2 = UtilityKotlinExtentionsKt.getDpInt(num2.intValue());
                        } else {
                            iRoundToInt2 = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 12, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                        }
                        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(iRoundToInt, iRoundToInt2);
                        layoutParams.setMarginStart(UtilityKotlinExtentionsKt.getDpInt(8));
                        layoutParams.setMarginEnd(UtilityKotlinExtentionsKt.getDpInt(2));
                        layoutParams.gravity = 17;
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(duxImageView, layoutParams);
                        linearLayout.addView(duxImageView);
                        DuxTextView duxTextView = new DuxTextView(context, null, 0);
                        duxTextView.setId(R.id.tv_text);
                        SceneContextHookUtil.setViewInvokePoint(duxTextView, "com.ss.android.ugc.aweme.ml.video.channel.newarch.card.common.digg.DiggCntSectionWithShadowLight.generateSectionView()");
                        duxTextView.setTextColor(ViewExtentionKt.getResToColor(this.i.LIZJ));
                        Integer num3 = this.i.LIZLLL;
                        if (num3 != null) {
                            fIntValue = num3.intValue();
                        } else {
                            fIntValue = 12.0f;
                        }
                        duxTextView.setTextSize(fIntValue);
                        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-2, -2);
                        layoutParams2.gravity = 17;
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(duxTextView, layoutParams2);
                        duxTextView.setShadowLayer(1.0f, 0.0f, 0.5f, ViewExtentionKt.getResToColor(R.color.__res_0x7f0613f4));
                        linearLayout.addView(duxTextView);
                        c1688390tve.getClass();
                        return C1688390tve.LIZ(linearLayout);
                    }
                }, arrayList2, JXHomePageC2UIExp.LIZ());
                C1685680trH.LIZ(new C2Section() { // from class: X.0tt6
                    @Override // com.ss.android.ugc.aweme.c2page.common.newarchitecture.card.base.C2Section
                    public final List<AbstractC2204171B8i> LJIILIIL() {
                        return CollectionsKt__CollectionsJVMKt.listOf(new C1686740tsz());
                    }

                    @Override // com.ss.android.ugc.aweme.c2page.common.newarchitecture.card.base.C2Section
                    public final InterfaceC1688400tvf LJIIZILJ(Context context, ViewGroup viewParent) {
                        Intrinsics.checkNotNullParameter(viewParent, "viewParent");
                        Intrinsics.checkNotNullParameter(context, "context");
                        C1688390tve c1688390tve = InterfaceC1688400tvf.LIZIZ;
                        LinearLayout linearLayout = new LinearLayout(context);
                        linearLayout.setOrientation(0);
                        DuxImageView duxImageView = new DuxImageView(context, null, 6, 0);
                        duxImageView.setId(R.id.iv_icon);
                        SceneContextHookUtil.setViewInvokePoint(duxImageView, "com.ss.android.ugc.aweme.ml.video.channel.newarch.card.common.danmaku.DanmakuCntSection.generateSectionView()");
                        duxImageView.setImageResource(R.drawable.__res_0x7f0848cf);
                        duxImageView.setImageTintList(ColorStateList.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.ConstTextInverse)));
                        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(UtilityKotlinExtentionsKt.getDpInt(16), UtilityKotlinExtentionsKt.getDpInt(16));
                        layoutParams.setMarginStart(UtilityKotlinExtentionsKt.getDpInt(8));
                        layoutParams.setMarginEnd(UtilityKotlinExtentionsKt.getDpInt(2));
                        layoutParams.gravity = 17;
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(duxImageView, layoutParams);
                        linearLayout.addView(duxImageView);
                        DuxTextView duxTextView = new DuxTextView(context, null, 0);
                        duxTextView.setId(R.id.tv_text);
                        SceneContextHookUtil.setViewInvokePoint(duxTextView, "com.ss.android.ugc.aweme.ml.video.channel.newarch.card.common.danmaku.DanmakuCntSection.generateSectionView()");
                        duxTextView.setTextColor(ViewExtentionKt.getResToColor(R.color.ConstTextInverse));
                        duxTextView.setTextSize(12.0f);
                        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-2, -2);
                        layoutParams2.gravity = 17;
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(duxTextView, layoutParams2);
                        linearLayout.addView(duxTextView);
                        c1688390tve.getClass();
                        return C1688390tve.LIZ(linearLayout);
                    }
                }, arrayList2, MLChannelCardShowDanmaku.LIZ());
                return arrayList2;
            }

            @Override // com.ss.android.ugc.aweme.c2page.common.newarchitecture.card.base.C2Section
            public final InterfaceC1688400tvf LJIIZILJ(Context context, ViewGroup viewParent) {
                Intrinsics.checkNotNullParameter(viewParent, "viewParent");
                Intrinsics.checkNotNullParameter(context, "context");
                InterfaceC1688400tvf.LIZIZ.getClass();
                return new C1687450tu8(R.id.l16);
            }
        }, new C1688040tv5(this), new C1687930tuu(), c2SectionLIZJ, new C1686960ttL(this), new C1687910tus(), new C2Section() { // from class: X.0tu5
            public final int i = R.id.a8d;

            @Override // com.ss.android.ugc.aweme.c2page.common.newarchitecture.card.base.C2Section
            public final List<AbstractC2204171B8i> LJIILIIL() {
                return CollectionsKt__CollectionsJVMKt.listOf(new AbstractC2204171B8i() { // from class: X.0tu4
                    @Override // X.AbstractC2204171B8i
                    public final void onBindData(Aweme aweme) {
                        Integer numLIZ;
                        ViewGroup.MarginLayoutParams marginLayoutParams;
                        Intrinsics.checkNotNullParameter(aweme, "aweme");
                        super.onBindData(aweme);
                        DuxTextView duxTextView = (DuxTextView) findViewById(R.id.user_name);
                        View viewFindViewById = findViewById(R.id.cv6);
                        DuxTextView duxTextView2 = (DuxTextView) findViewById(R.id.oa__res_0x7f0a5ff4);
                        if (duxTextView2 != null) {
                            duxTextView2.setTextSize(12.0f);
                        }
                        C2335241GMl c2335241GMlLIZJ = JXHomePageC2UIExp.LIZJ();
                        C2335201GMh c2335201GMhLIZIZ = null;
                        if (c2335241GMlLIZJ != null) {
                            c2335201GMhLIZIZ = c2335241GMlLIZJ.LIZIZ();
                        }
                        if (c2335201GMhLIZIZ != null) {
                            View rootView = getRootView();
                            if (rootView != null) {
                                ViewGroup.LayoutParams layoutParams = rootView.getLayoutParams();
                                if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
                                    marginLayoutParams.topMargin = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(rootView, marginLayoutParams);
                                }
                            }
                            Integer numLIZIZ = c2335201GMhLIZIZ.LIZIZ();
                            if (numLIZIZ != null) {
                                int iIntValue = numLIZIZ.intValue();
                                if (duxTextView != null) {
                                    duxTextView.setTextSize(iIntValue);
                                }
                            }
                            Integer numLIZ2 = c2335201GMhLIZIZ.LIZ();
                            if (numLIZ2 != null) {
                                int iIntValue2 = numLIZ2.intValue();
                                if (viewFindViewById != null) {
                                    float f = iIntValue2;
                                    LayoutParamExtensionsKt.setLayoutWidth(viewFindViewById, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                                    LayoutParamExtensionsKt.LIZLLL(viewFindViewById, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                                    ViewExtKt.LIZJ(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 6, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), viewFindViewById);
                                }
                            }
                        } else if (duxTextView != null) {
                            duxTextView.setTextSize(12.0f);
                        }
                        C2335241GMl c2335241GMlLIZJ2 = JXHomePageC2UIExp.LIZJ();
                        if (c2335241GMlLIZJ2 != null && (numLIZ = c2335241GMlLIZJ2.LIZ()) != null) {
                            int iIntValue3 = numLIZ.intValue();
                            View rootView2 = getRootView();
                            if (rootView2 != null) {
                                rootView2.setPadding(0, 0, 0, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, iIntValue3, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                            }
                        }
                        if (viewFindViewById != null) {
                            C1BG0.LIZIZ(viewFindViewById);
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
        }, new C1686500tsb()}));
        C1685680trH.LIZ(new C1688070tv8(), arrayList, LocalTest.get().isMLChannelDebugOpen());
        C1685680trH.LIZ(new C1686970ttM(this), arrayList, LJIIJJI());
        return arrayList;
    }
}
