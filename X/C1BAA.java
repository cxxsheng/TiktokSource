package X;

import android.app.Activity;
import android.content.Context;
import android.os.SystemClock;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import com.GlobalProxyLancet;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.ies.ugc.aweme.debug.InterestFeedBackRecallTextShowAB;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.loader.SmartImageView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.c2feed.exp.C2CardLargeFontExp;
import com.ss.android.ugc.aweme.c2page.api.C2NitaViewTag;
import com.ss.android.ugc.aweme.c2page.common.newarchitecture.card.base.C2Card;
import com.ss.android.ugc.aweme.c2page.common.newarchitecture.card.base.C2Section;
import com.ss.android.ugc.aweme.c2page.impl.newarchitecture.card.base.ability.MobClickPresenter;
import com.ss.android.ugc.aweme.c2page.impl.newarchitecture.card.base.ability.MobFMPPresenter;
import com.ss.android.ugc.aweme.c2page.impl.newarchitecture.card.base.ability.MobFeedClientShowV2Presenter;
import com.ss.android.ugc.aweme.c2page.impl.newarchitecture.card.base.ability.SightPresenter;
import com.ss.android.ugc.aweme.c2page.impl.newarchitecture.card.base.dislike.DislikePresenter;
import com.ss.android.ugc.aweme.c2page.impl.newarchitecture.card.base.search.SearchSugWordsPresenter;
import com.ss.android.ugc.aweme.c2recommend.helper.C2ViewHelper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.local_test.services.ugc.UGCDebugService;
import com.ss.android.ugc.aweme.ml.video.brand.JXBrandExposeService;
import com.ss.android.ugc.aweme.ml.video.channel.brand.JXBrandExposeServiceImpl;
import com.ss.android.ugc.aweme.o.focusplay.common.CardContextState;
import com.ss.android.ugc.aweme.utils.imm.RomUtils;
import com.ss.ugc.aweme.CommonReasonInfo;
import com.ss.ugc.aweme.DebugLabel;
import com.ss.ugc.aweme.FallReasonElement;
import com.ss.ugc.aweme.ReasonImageInfo;
import com.ss.ugc.aweme.ReasonTextInfo;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.math.MathKt__MathJVMKt;
import kotlin.reflect.KClass;

/* renamed from: X.1BAA, reason: invalid class name */
/* loaded from: classes42.dex */
public abstract class C1BAA extends C2Card {
    public final Map<C1BAG, Pair<KClass<? extends C2Section>, Integer>> n = MapsKt__MapsKt.mutableMapOf(TuplesKt.to(C2204551B9u.LIZ, new Pair(Reflection.getOrCreateKotlinClass(C1BA4.class), Integer.valueOf(R.id.fc0))), TuplesKt.to(C1BAL.LIZ, new Pair(Reflection.getOrCreateKotlinClass(C1BAM.class), Integer.valueOf(R.id.jxt))), TuplesKt.to(C1BAJ.LIZ, new Pair(Reflection.getOrCreateKotlinClass(C1BAC.class), Integer.valueOf(R.id.ane))), TuplesKt.to(C2204761BAp.LIZ, new Pair(Reflection.getOrCreateKotlinClass(C2204861BAz.class), Integer.valueOf(R.id.vhw))), TuplesKt.to(C2204781BAr.LIZ, new Pair(Reflection.getOrCreateKotlinClass(C1BAB.class), Integer.valueOf(R.id._0p__res_0x7f0aadf5))), TuplesKt.to(C1BA9.LIZ, new Pair(Reflection.getOrCreateKotlinClass(C1BA3.class), Integer.valueOf(R.id.l4r))), TuplesKt.to(new C1BAG() { // from class: X.1BAq
    }, new Pair(Reflection.getOrCreateKotlinClass(C1BAD.class), Integer.valueOf(R.id.zik))));

    @Override // com.ss.android.ugc.aweme.c2page.common.newarchitecture.card.base.C2Section
    public final Map<KClass<? extends C2Section>, Integer> LJIILJJIL() {
        return MapsKt__MapsKt.toMap(this.n.values());
    }

    @Override // com.ss.android.ugc.aweme.c2page.common.newarchitecture.card.base.C2Section
    public List<C2Section> LJIILL() {
        return CollectionsKt__CollectionsKt.listOf((Object[]) new C2Section[]{new C1BA4(), new C2Section() { // from class: X.1BAC
            @Override // com.ss.android.ugc.aweme.c2page.common.newarchitecture.card.base.C2Section
            public final List<AbstractC2204171B8i> LJIILIIL() {
                return C2204521B9r.LIZ(this, C1BAJ.LIZ, CollectionsKt__CollectionsJVMKt.listOf(new AbstractC2204171B8i() { // from class: X.0i3N
                    @Override // X.AbstractC2204171B8i
                    public final void onBindData(Aweme aweme) {
                        ReasonImageInfo reasonImageInfo;
                        String str;
                        Intrinsics.checkNotNullParameter(aweme, "aweme");
                        super.onBindData(aweme);
                        View viewFindViewById = findViewById(R.id.cx7);
                        FallReasonElement fallReasonElementLIZ = C1231890i3M.LIZ(aweme);
                        View viewFindViewById2 = findViewById(R.id.cx__res_0x7f0a1761);
                        if ((viewFindViewById2 != null && viewFindViewById2.getVisibility() == 0) || fallReasonElementLIZ == null) {
                            if (viewFindViewById != null) {
                                viewFindViewById.setVisibility(8);
                                return;
                            }
                            return;
                        }
                        if (viewFindViewById != null) {
                            viewFindViewById.setVisibility(0);
                        }
                        TextView textView = (TextView) findViewById(R.id.cx9);
                        if (textView != null) {
                            ReasonTextInfo reasonTextInfo = fallReasonElementLIZ.text;
                            if (reasonTextInfo != null) {
                                str = reasonTextInfo.content;
                            } else {
                                str = null;
                            }
                            textView.setText(str);
                        }
                        SmartImageView smartImageView = (SmartImageView) findViewById(R.id.cx8);
                        if (smartImageView == null || (reasonImageInfo = fallReasonElementLIZ.image) == null) {
                            return;
                        }
                        LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(new C2226908hE(reasonImageInfo.uri, reasonImageInfo.urlList));
                        lightenImageRequestBuilderLoad.callerId("double_column_feed_hot_icon");
                        lightenImageRequestBuilderLoad.into(smartImageView);
                        lightenImageRequestBuilderLoad.display();
                    }
                }));
            }

            @Override // com.ss.android.ugc.aweme.c2page.common.newarchitecture.card.base.C2Section
            public final InterfaceC1688400tvf LJIIZILJ(Context context, ViewGroup viewParent) {
                Intrinsics.checkNotNullParameter(viewParent, "viewParent");
                Intrinsics.checkNotNullParameter(context, "context");
                C1688390tve c1688390tve = InterfaceC1688400tvf.LIZIZ;
                String tag = C2NitaViewTag.ANCHOR_NITA_VIEW.getTag();
                c1688390tve.getClass();
                return new C2204231B8o(R.layout.__res_0x7f0d1112, tag);
            }
        }, new C2Section() { // from class: X.1BAz
            @Override // com.ss.android.ugc.aweme.c2page.common.newarchitecture.card.base.C2Section
            public final List<AbstractC2204171B8i> LJIILIIL() {
                C1BBD c1bbd;
                AbstractC2204171B8i[] abstractC2204171B8iArr = new AbstractC2204171B8i[1];
                if (UGCDebugService.INSTANCE.enableDebugLabelShow()) {
                    c1bbd = new C1BBD() { // from class: X.1BB0
                        @Override // X.C1BBD
                        public final boolean LIZIZ() {
                            Boolean bool;
                            if (super.LIZIZ()) {
                                Map<String, Boolean> map = InterestFeedBackRecallTextShowAB.LIZ;
                                String enterFrom = getPageContext().getScene().getValue();
                                Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
                                Map map2 = (Map) InterestFeedBackRecallTextShowAB.LIZIZ.getValue();
                                if (map2 == null || (bool = (Boolean) map2.get(enterFrom)) == null || bool.booleanValue()) {
                                    return true;
                                }
                                return false;
                            }
                            return false;
                        }

                        @Override // X.C1BBD
                        public final void LIZ(Aweme aweme) {
                            TextView textView;
                            String str;
                            Intrinsics.checkNotNullParameter(aweme, "aweme");
                            View viewFindViewById = findViewById(R.id.cx__res_0x7f0a1761);
                            if (viewFindViewById == null || (textView = (TextView) findViewById(R.id.cx__res_0x7f0a1762)) == null) {
                                return;
                            }
                            DebugLabel debugLabel = aweme.debugLabel;
                            if (debugLabel != null && (str = debugLabel.debugText) != null && str.length() != 0) {
                                textView.setText(str);
                                viewFindViewById.setVisibility(0);
                            } else {
                                viewFindViewById.setVisibility(8);
                            }
                        }
                    };
                } else {
                    c1bbd = new C1BBD();
                }
                abstractC2204171B8iArr[0] = c1bbd;
                List listMutableListOf = CollectionsKt__CollectionsKt.mutableListOf(abstractC2204171B8iArr);
                if (JXBrandExposeServiceImpl.LJ().isEnable()) {
                    listMutableListOf.add(new AbstractC2204171B8i() { // from class: X.1BBE
                        public boolean b;
                        public boolean d;
                        public long a = -1;
                        public String c = "";

                        @Override // X.AbstractC2204171B8i
                        public final void onViewRecycled() {
                            super.onViewRecycled();
                            this.a = -1L;
                            this.b = false;
                            this.c = "";
                            this.d = false;
                        }

                        @Override // X.AbstractC2204171B8i
                        public final void onBindData(Aweme aweme) {
                            CommonReasonInfo commonReasonInfo;
                            Intrinsics.checkNotNullParameter(aweme, "aweme");
                            super.onBindData(aweme);
                            List<CommonReasonInfo> listLJIIIIZZ = C1BCM.LJIIIIZZ(aweme);
                            if (listLJIIIIZZ != null && (commonReasonInfo = (CommonReasonInfo) CollectionsKt___CollectionsKt.first((List) listLJIIIIZZ)) != null) {
                                String id = commonReasonInfo.getId();
                                if (Intrinsics.areEqual(id, "select_daily_recommend")) {
                                    this.b = true;
                                    this.c = "daily_select";
                                } else {
                                    if (!Intrinsics.areEqual(id, "select_weekly_recommend")) {
                                        return;
                                    }
                                    this.b = true;
                                    this.c = "weekly_select";
                                }
                            }
                        }

                        @Override // X.AbstractC2204171B8i
                        public final void onCardDisplay(CardContextState contextState) {
                            String aid;
                            Intrinsics.checkNotNullParameter(contextState, "contextState");
                            super.onCardDisplay(contextState);
                            if (this.b) {
                                if (!this.d) {
                                    this.d = true;
                                    JXBrandExposeService jXBrandExposeServiceLJ = JXBrandExposeServiceImpl.LJ();
                                    String str = this.c;
                                    String strLIZ = C569080MDn.LIZ(getPageContext());
                                    Aweme aweme = getAweme();
                                    if (aweme != null) {
                                        aid = aweme.getAid();
                                    } else {
                                        aid = null;
                                    }
                                    jXBrandExposeServiceLJ.LIZLLL(str, "card_label", "title_panel", strLIZ, aid, C1080250e6m.LIZIZ(getAweme(), C569080MDn.LIZ(getPageContext())));
                                }
                                if (this.a <= 0) {
                                    this.a = SystemClock.elapsedRealtime();
                                }
                            }
                        }

                        @Override // X.AbstractC2204171B8i
                        public final void onCardGone(CardContextState contextState) {
                            String aid;
                            Intrinsics.checkNotNullParameter(contextState, "contextState");
                            super.onCardGone(contextState);
                            if (this.b) {
                                if (this.a > 0) {
                                    long jElapsedRealtime = SystemClock.elapsedRealtime() - this.a;
                                    JXBrandExposeService jXBrandExposeServiceLJ = JXBrandExposeServiceImpl.LJ();
                                    String str = this.c;
                                    String strLIZ = C569080MDn.LIZ(getPageContext());
                                    Aweme aweme = getAweme();
                                    if (aweme != null) {
                                        aid = aweme.getAid();
                                    } else {
                                        aid = null;
                                    }
                                    jXBrandExposeServiceLJ.LIZIZ(jElapsedRealtime, str, "card_label", "title_panel", strLIZ, aid, C1080250e6m.LIZIZ(getAweme(), C569080MDn.LIZ(getPageContext())));
                                }
                                this.a = -1L;
                            }
                        }
                    });
                }
                return C2204521B9r.LIZ(this, C2204761BAp.LIZ, listMutableListOf);
            }

            @Override // com.ss.android.ugc.aweme.c2page.common.newarchitecture.card.base.C2Section
            public final InterfaceC1688400tvf LJIIZILJ(Context context, ViewGroup viewParent) {
                Intrinsics.checkNotNullParameter(viewParent, "viewParent");
                Intrinsics.checkNotNullParameter(context, "context");
                C1688390tve c1688390tve = InterfaceC1688400tvf.LIZIZ;
                String tag = C2NitaViewTag.REASON_NITA_VIEW.getTag();
                c1688390tve.getClass();
                return new C2204231B8o(R.layout.__res_0x7f0d1122, tag);
            }
        }, new C1BAB(), new C2Section() { // from class: X.1BA3
            @Override // com.ss.android.ugc.aweme.c2page.common.newarchitecture.card.base.C2Section
            public final List<AbstractC2204171B8i> LJIILIIL() {
                return C2204521B9r.LIZ(this, C1BA9.LIZ, CollectionsKt__CollectionsKt.emptyList());
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r3v1, types: [java.util.List] */
            /* JADX WARN: Type inference failed for: r3v2, types: [java.lang.Iterable, java.util.List] */
            /* JADX WARN: Type inference failed for: r3v4, types: [java.util.ArrayList] */
            @Override // com.ss.android.ugc.aweme.c2page.common.newarchitecture.card.base.C2Section
            public final List<C2Section> LJIILL() {
                ?? EmptyList;
                C1BA9 section = C1BA9.LIZ;
                List<C2Section> sections = CollectionsKt__CollectionsKt.listOf((Object[]) new C2Section[]{new C1BA7(), new C1BA6()});
                Map<Object, KClass<? extends C2Section>> map = C2204521B9r.LIZ;
                Intrinsics.checkNotNullParameter(this, "<this>");
                Intrinsics.checkNotNullParameter(section, "section");
                Intrinsics.checkNotNullParameter(sections, "sections");
                List<AbstractC2204541B9t> list = LJIJ().LJ().LJIIJJI.get(section);
                if (list != null) {
                    EmptyList = new ArrayList();
                    for (Object obj : list) {
                        if (obj instanceof C2204571B9w) {
                            EmptyList.add(obj);
                        }
                    }
                } else {
                    EmptyList = CollectionsKt__CollectionsKt.emptyList();
                }
                if (!EmptyList.isEmpty()) {
                    sections = CollectionsKt___CollectionsKt.toMutableList((Collection) sections);
                    for (C2204571B9w c2204571B9w : EmptyList) {
                        if (!c2204571B9w.LIZ.isEmpty()) {
                            Set<String> set = c2204571B9w.LIZ;
                            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(set, 10));
                            Iterator it = set.iterator();
                            while (it.hasNext()) {
                                arrayList.add(it.next());
                            }
                            if (arrayList.contains(LJIJ().j)) {
                            }
                        }
                        Iterator it2 = sections.iterator();
                        while (true) {
                            if (it2.hasNext()) {
                                Object next = it2.next();
                                if (Intrinsics.areEqual(Reflection.getOrCreateKotlinClass(next.getClass()), C2204521B9r.LIZ.get(c2204571B9w.LIZIZ))) {
                                    sections.remove(next);
                                    break;
                                }
                            }
                        }
                    }
                }
                return sections;
            }

            @Override // com.ss.android.ugc.aweme.c2page.common.newarchitecture.card.base.C2Section
            public final InterfaceC1688400tvf LJIIZILJ(Context context, ViewGroup viewParent) {
                Intrinsics.checkNotNullParameter(viewParent, "viewParent");
                Intrinsics.checkNotNullParameter(context, "context");
                C1688390tve c1688390tve = InterfaceC1688400tvf.LIZIZ;
                String tag = C2NitaViewTag.INTERACTIVE_NITA_VIEW.getTag();
                c1688390tve.getClass();
                return new C2204231B8o(R.layout.__res_0x7f0d1114, tag);
            }
        }, new C2Section() { // from class: X.1BAE
            @Override // com.ss.android.ugc.aweme.c2page.common.newarchitecture.card.base.C2Section
            public final List<AbstractC2204171B8i> LJIILIIL() {
                if (LJIJ().LJ().LJII.LIZIZ) {
                    return C2204521B9r.LIZ(this, C1BAK.LIZ, CollectionsKt__CollectionsJVMKt.listOf(new DislikePresenter()));
                }
                return CollectionsKt__CollectionsKt.emptyList();
            }

            @Override // com.ss.android.ugc.aweme.c2page.common.newarchitecture.card.base.C2Section
            public final InterfaceC1688400tvf LJIIZILJ(Context context, ViewGroup viewParent) {
                Intrinsics.checkNotNullParameter(viewParent, "viewParent");
                Intrinsics.checkNotNullParameter(context, "context");
                InterfaceC1688400tvf.LIZIZ.getClass();
                return new C1687450tu8(R.id.cv9);
            }
        }, new C2Section() { // from class: X.1BAD
            @Override // com.ss.android.ugc.aweme.c2page.common.newarchitecture.card.base.C2Section
            public final List<AbstractC2204171B8i> LJIILIIL() {
                return C2204521B9r.LIZ(this, C2204761BAp.LIZ, CollectionsKt__CollectionsJVMKt.listOf(new SearchSugWordsPresenter()));
            }

            @Override // com.ss.android.ugc.aweme.c2page.common.newarchitecture.card.base.C2Section
            public final InterfaceC1688400tvf LJIIZILJ(Context context, ViewGroup viewParent) {
                Intrinsics.checkNotNullParameter(viewParent, "viewParent");
                Intrinsics.checkNotNullParameter(context, "context");
                InterfaceC1688400tvf.LIZIZ.getClass();
                return new C1687450tu8(R.id.zik);
            }
        }});
    }

    @Override // com.ss.android.ugc.aweme.c2page.common.newarchitecture.card.base.C2Section
    public List<AbstractC2204171B8i> LJIILIIL() {
        return C2204521B9r.LIZ(this, C2204141B8f.LIZ, CollectionsKt__CollectionsKt.listOf((Object[]) new AbstractC2204171B8i[]{new C1B9L(), new AbstractC2204171B8i() { // from class: X.1BAI
            @Override // X.AbstractC2204171B8i
            public final void onBindData(Aweme aweme) {
                Intrinsics.checkNotNullParameter(aweme, "aweme");
                super.onBindData(aweme);
            }
        }, new AbstractC2204171B8i() { // from class: X.1BBf
            @Override // X.AbstractC2204171B8i
            public final void onBindData(Aweme aweme) {
                Intrinsics.checkNotNullParameter(aweme, "aweme");
                super.onBindData(aweme);
                if (C2CardLargeFontExp.LIZ()) {
                    DuxTextView duxTextView = (DuxTextView) findViewById(R.id.user_name);
                    if (duxTextView != null) {
                        C2CardLargeFontExp.LIZJ(duxTextView, 11.0f, 12.0f, 13.0f);
                    }
                    DuxTextView duxTextView2 = (DuxTextView) findViewById(R.id.oa__res_0x7f0a5ff4);
                    if (duxTextView2 != null) {
                        C2CardLargeFontExp.LIZJ(duxTextView2, 12.0f, 13.0f, 14.0f);
                    }
                    DuxTextView duxTextView3 = (DuxTextView) findViewById(R.id.cxk);
                    if (duxTextView3 != null) {
                        C2CardLargeFontExp.LIZJ(duxTextView3, 14.0f, 15.0f, 16.0f);
                        if (RomUtils.isHuaweiRom() || RomUtils.isVivoRom()) {
                            duxTextView3.setLineHeight(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, C2CardLargeFontExp.LIZIZ(20.0f, 22.0f, 23.0f), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                        }
                        if (RomUtils.isOppoRom() || RomUtils.isHonorRom()) {
                            duxTextView3.setLineHeight(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, C2CardLargeFontExp.LIZIZ(20.0f, 21.0f, 22.0f), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                        }
                    }
                    DuxTextView duxTextView4 = (DuxTextView) findViewById(R.id.cx__res_0x7f0a1762);
                    if (duxTextView4 != null) {
                        C2CardLargeFontExp.LIZJ(duxTextView4, 11.0f, 12.0f, 13.0f);
                        return;
                    }
                    return;
                }
                ArrayList arrayListArrayListOf = CollectionsKt__CollectionsKt.arrayListOf(findViewById(R.id.cv6), findViewById(R.id.ory), findViewById(R.id.cx__res_0x7f0a1761), findViewById(R.id.cx7), findViewById(R.id.cyy), findViewById(R.id.cyq), findViewById(R.id.cyo), findViewById(R.id.cys));
                if (getPageContext().getArguments().LIZ.LIZIZ.LIZIZ.LIZJ) {
                    AppCompatTextView appCompatTextView = (AppCompatTextView) findViewById(R.id.cxk);
                    if (appCompatTextView != null) {
                        appCompatTextView.setTextSize(0, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(2, 14, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                    }
                    AppCompatTextView appCompatTextView2 = (AppCompatTextView) findViewById(R.id.user_name);
                    if (appCompatTextView2 != null) {
                        appCompatTextView2.setTextSize(0, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(2, 11, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                    }
                    AppCompatTextView appCompatTextView3 = (AppCompatTextView) findViewById(R.id.oa__res_0x7f0a5ff4);
                    if (appCompatTextView3 != null) {
                        appCompatTextView3.setTextSize(0, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(2, 12.0f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                    }
                } else {
                    AppCompatTextView appCompatTextView4 = (AppCompatTextView) findViewById(R.id.cxk);
                    if (appCompatTextView4 != null) {
                        appCompatTextView4.setTextSize(2, 14.0f);
                    }
                    AppCompatTextView appCompatTextView5 = (AppCompatTextView) findViewById(R.id.user_name);
                    if (appCompatTextView5 != null) {
                        appCompatTextView5.setTextSize(2, 11.0f);
                    }
                    AppCompatTextView appCompatTextView6 = (AppCompatTextView) findViewById(R.id.oa__res_0x7f0a5ff4);
                    if (appCompatTextView6 != null) {
                        appCompatTextView6.setTextSize(2, 12.0f);
                    }
                }
                Iterator it = arrayListArrayListOf.iterator();
                while (it.hasNext()) {
                    View view = (View) it.next();
                    C2ViewHelper.LIZ.getClass();
                    C2ViewHelper.LJI(view, 2);
                }
                C2ViewHelper.LIZ.getClass();
                float fLIZIZ = C2ViewHelper.LIZIZ(2);
                AppCompatTextView appCompatTextView7 = (AppCompatTextView) findViewById(R.id.cxk);
                if (appCompatTextView7 == null) {
                    return;
                }
                if (RomUtils.isHuaweiRom() || RomUtils.isVivoRom()) {
                    appCompatTextView7.setLineHeight(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, Math.round(14 * fLIZIZ * 1.15d) + 4, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                }
                if (!RomUtils.isOppoRom()) {
                    return;
                }
                appCompatTextView7.setLineHeight(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, Math.round(14 * fLIZIZ * 1.3d) + 2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
            }
        }, new MobClickPresenter(), new MobFeedClientShowV2Presenter(), new MobFMPPresenter(), new SightPresenter(), new AbstractC2204171B8i() { // from class: X.1BAF
            @Override // X.AbstractC2204171B8i
            public final void onCardClick() {
                Activity activity;
                super.onCardClick();
                View rootView = getRootView();
                Context context = null;
                if (rootView != null) {
                    context = rootView.getContext();
                }
                if ((context instanceof Activity) && (activity = (Activity) context) != null) {
                    C1BJX.LIZIZ(activity, getPageContext().getScene().getValue());
                }
            }
        }}));
    }

    @Override // com.ss.android.ugc.aweme.c2page.common.newarchitecture.card.base.C2Section
    public final InterfaceC1688400tvf LJIIZILJ(Context context, ViewGroup viewParent) {
        Intrinsics.checkNotNullParameter(viewParent, "viewParent");
        Intrinsics.checkNotNullParameter(context, "context");
        C1688470tvm c1688470tvm = InterfaceC1688460tvl.LIZ;
        String tag = C2NitaViewTag.CARD_ITEM_NITA_VIEW.getTag();
        c1688470tvm.getClass();
        return new C2204271B8s(R.layout.__res_0x7f0d1119, tag);
    }
}
