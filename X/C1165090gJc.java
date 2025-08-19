package X;

import Y.ACListenerS8S1201000_26;
import Y.ACallableS0S4202000_26;
import Y.AObjectS317S0100000_26;
import Y.ARunnableS40S0201000_26;
import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.SpannedString;
import android.util.Pair;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.RecyclerView;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.services.apm.api.EnsureManager;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.discover.adapter.sug.SearchSugMeasuredSizeOpt;
import com.ss.android.ugc.aweme.discover.commodity.absettings.SearchHintIconControlSettings;
import com.ss.android.ugc.aweme.discover.commodity.helper.VideoInfoExtraHelper;
import com.ss.android.ugc.aweme.discover.model.SearchSugEntity;
import com.ss.android.ugc.aweme.discover.model.suggest.GoodsType;
import com.ss.android.ugc.aweme.discover.model.suggest.SugExtraInfo;
import com.ss.android.ugc.aweme.discover.model.suggest.SuggestViewModel;
import com.ss.android.ugc.aweme.discover.model.suggest.Word;
import com.ss.android.ugc.aweme.discover.presenter.prefetch.SearchFeedPrefetcher;
import com.ss.android.ugc.aweme.discover.widget.SugCompletionView;
import com.ss.android.ugc.aweme.search.ecommerce.api.ECSearchHybridService;
import com.ss.android.ugc.aweme.search.ecommerce.api.EcommerceService;
import com.ss.android.ugc.aweme.search.mob.TrendingWordsClickMobEvent;
import com.ss.android.ugc.aweme.search.mob.TrendingWordsMobEvent;
import com.ss.android.ugc.aweme.search.mob.TrendingWordsShowMobEvent;
import com.ss.android.ugc.aweme.search.model.SearchEnterParam;
import com.ss.android.ugc.aweme.search.model.SearchResultParam;
import com.ss.android.ugc.aweme.search.performance.SearchPerformanceHelper;
import com.ss.android.ugc.aweme.search.preload.AbstractPreloadForecastContext;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.0gJc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public class C1165090gJc extends RecyclerView.ViewHolder implements InterfaceC1165160gJj {
    public static final int s = UnitUtils.dp2px(48.0d);
    public long a;
    public final TextView b;
    public final SugCompletionView c;
    public final View d;
    public View e;
    public final InterfaceC1164900gJJ f;
    public SearchSugEntity g;
    public int h;
    public C1165070gJa i;
    public final Context j;
    public final SearchEnterParam k;
    public final C1165230gJq l;

    /* renamed from: m, reason: collision with root package name */
    public final SuggestViewModel f2967m;
    public Integer n;
    public final Boolean o;
    public final FragmentActivity p;
    public String q;
    public ViewOnLayoutChangeListenerC1165120gJf r;

    public boolean q2() {
        return !C0Z8X.LIZ(this.itemView.getContext());
    }

    public int l2() {
        int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2;
        int i;
        Integer num = this.n;
        if (num != null) {
            return num.intValue();
        }
        if (q2()) {
            iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.j, R.color.__res_0x7f061af1);
        } else {
            iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.j, R.color.__res_0x7f061af0);
        }
        if (q2()) {
            i = -119723;
        } else {
            i = -340459;
        }
        if (iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 != i) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("highlight color: ");
            sb.append(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2);
            sb.append(", expect: ");
            sb.append(i);
            sb.append(", isLightMode: ");
            sb.append(q2());
            C1181120gjT.LIZLLL("SearchSugViewHolder", StringBuilderCache.release(sb));
        }
        this.n = Integer.valueOf(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2);
        return iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2;
    }

    public static void k2(SearchResultParam searchResultParam) {
        String transEventExtra = searchResultParam.getTransEventExtra();
        String strLIZ = C1168140gOX.LIZ();
        if (transEventExtra != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(transEventExtra);
            sb.append(strLIZ);
            strLIZ = StringBuilderCache.release(sb);
        }
        searchResultParam.setTransEventExtra(strLIZ);
    }

    public C1165230gJq m2(View view, InterfaceC1164900gJJ interfaceC1164900gJJ) {
        return new C1165230gJq(view, this.f);
    }

    public void o2(int i, SearchSugEntity searchSugEntity) {
        int iIntValue;
        Integer value;
        String str = C1176270gbe.LJIJ;
        SuggestViewModel suggestViewModel = this.f2967m;
        if (suggestViewModel != null && (value = suggestViewModel.bl1().getValue()) != null) {
            iIntValue = value.intValue();
        } else {
            iIntValue = 3;
        }
        Task.callInBackground(new ACallableS0S4202000_26(this, searchSugEntity, C1168140gOX.LIZ(), i, iIntValue, str, C1IUN.LIZJ.getSearchSessionId(), C1166270gLW.LIZ(), 1));
    }

    public void p2(int i, SearchSugEntity searchSugEntity) {
        String id;
        String specialType;
        String experQueryTag;
        String tagText;
        int iIntValue;
        FragmentActivity fragmentActivity;
        Integer value;
        if (!searchSugEntity.LJIIIIZZ()) {
            searchSugEntity.LJIIL(true);
            Word wordLJI = searchSugEntity.LJI();
            if (wordLJI != null) {
                id = wordLJI.getId();
            } else {
                id = "";
            }
            SugExtraInfo sugExtraInfoLJ = searchSugEntity.LJ();
            String previousPage = null;
            if (sugExtraInfoLJ != null) {
                specialType = sugExtraInfoLJ.getSpecialType();
            } else {
                specialType = null;
            }
            C835720Wjf.LIZ.getClass();
            String str = "marketing_tag";
            if (C835720Wjf.LIZJ(specialType)) {
                specialType = "marketing_tag";
            }
            SugExtraInfo sugExtraInfoLJ2 = searchSugEntity.LJ();
            if (sugExtraInfoLJ2 != null) {
                experQueryTag = sugExtraInfoLJ2.getExperQueryTag();
            } else {
                experQueryTag = null;
            }
            if (!"sub_icon_exp".equals(experQueryTag) && !"sub_text_exp".equals(experQueryTag) && !"sub_goods_exp".equals(experQueryTag)) {
                str = null;
            }
            SugExtraInfo sugExtraInfoLJ3 = searchSugEntity.LJ();
            if (sugExtraInfoLJ3 != null) {
                tagText = sugExtraInfoLJ3.getTagText();
            } else {
                tagText = null;
            }
            String str2 = C1176270gbe.LJIJ;
            SuggestViewModel suggestViewModel = this.f2967m;
            if (suggestViewModel != null && (value = suggestViewModel.bl1().getValue()) != null) {
                iIntValue = value.intValue();
            } else {
                iIntValue = 3;
            }
            TrendingWordsShowMobEvent trendingWordsShowMobEvent = new TrendingWordsShowMobEvent();
            trendingWordsShowMobEvent.LJJIJIL(id);
            trendingWordsShowMobEvent.LLIIIILZ(C1168140gOX.LIZ());
            trendingWordsShowMobEvent.LLIIL("sug");
            trendingWordsShowMobEvent.LLIIIZ(searchSugEntity.LIZ());
            trendingWordsShowMobEvent.LLIIJLIL(Integer.valueOf(i));
            trendingWordsShowMobEvent.LLF(GoodsType.LIZIZ(searchSugEntity));
            trendingWordsShowMobEvent.LJJL(searchSugEntity.LIZJ());
            trendingWordsShowMobEvent.LLFZ(specialType);
            trendingWordsShowMobEvent.LLI(str);
            trendingWordsShowMobEvent.LLIIIL(tagText);
            trendingWordsShowMobEvent.LJLLLLLL(id);
            trendingWordsShowMobEvent.LJJLIIIJLLLLLLLZ(this.k.getPoiId());
            trendingWordsShowMobEvent.LJJLJLI(C1165260gJt.LIZ(searchSugEntity));
            trendingWordsShowMobEvent.LJJLIL(C1165260gJt.LIZIZ(searchSugEntity));
            trendingWordsShowMobEvent.LJJLJ(C1165260gJt.LIZJ(searchSugEntity));
            trendingWordsShowMobEvent.LJLJL(VideoInfoExtraHelper.LIZ(this.k));
            trendingWordsShowMobEvent.LLD(Integer.valueOf(iIntValue));
            trendingWordsShowMobEvent.LJLLL(str2);
            Context context = this.itemView.getContext();
            if (context instanceof FragmentActivity) {
                fragmentActivity = (FragmentActivity) context;
            } else {
                fragmentActivity = null;
            }
            trendingWordsShowMobEvent.LJLLJ(C1164640gIt.LIZ(fragmentActivity));
            SearchEnterParam searchEnterParam = this.k;
            if (searchEnterParam != null) {
                previousPage = searchEnterParam.getPreviousPage();
            }
            trendingWordsShowMobEvent.LJJJ(previousPage);
            trendingWordsShowMobEvent.LLIFFJFJJ(C1165260gJt.LJ(searchSugEntity, this.k));
            trendingWordsShowMobEvent.LJLZ(C1165260gJt.LIZLLL(searchSugEntity));
            trendingWordsShowMobEvent.LLII(C1165260gJt.LJFF(searchSugEntity));
            trendingWordsShowMobEvent.LLIIIJ(this.q);
            C1IUN c1iun = C1IUN.LIZJ;
            trendingWordsShowMobEvent.LJLLI(c1iun.LLLLZI().getGoldTypeMobParam("search"));
            trendingWordsShowMobEvent.LLIIII(c1iun.LLLLZI().getGoldTaskTypeParam());
            trendingWordsShowMobEvent.appendExtraParams(searchSugEntity.LIZIZ());
            TrendingWordsShowMobEvent trendingWordsShowMobEvent2 = trendingWordsShowMobEvent;
            trendingWordsShowMobEvent2.LJLJLJ();
            trendingWordsShowMobEvent2.LIZLLL("session_id", C1166270gLW.LIZ());
            C1165070gJa c1165070gJa = this.i;
            if (c1165070gJa != null) {
                c1165070gJa.Yk1(trendingWordsShowMobEvent, this.g);
            }
            SugExtraInfo sugExtraInfoLJ4 = searchSugEntity.LJ();
            if (sugExtraInfoLJ4 != null && sugExtraInfoLJ4.getTrackerExtra() != null) {
                trendingWordsShowMobEvent.appendExtraParams(sugExtraInfoLJ4.getTrackerExtra());
            }
            Map<String, C0ZDI> map = C1163810gHY.LIZ;
            C1162890gG4.LIZ(this.j, trendingWordsShowMobEvent);
            trendingWordsShowMobEvent.post();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x01db  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public C1165090gJc(android.view.View r24, X.InterfaceC1164900gJJ r25, X.C1163790gHW r26) {
        /*
            Method dump skipped, instructions count: 487
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1165090gJc.<init>(android.view.View, X.0gJJ, X.0gHW):void");
    }

    public static C1165090gJc h2(ViewGroup viewGroup, final InterfaceC1164900gJJ interfaceC1164900gJJ, final C1163790gHW c1163790gHW, boolean z) {
        int i;
        EcommerceService orNull;
        if (!C1168140gOX.LJIIJ(viewGroup.getContext()) && !C1168140gOX.LJIILIIL(viewGroup.getContext())) {
            i = R.layout.__res_0x7f0d3094;
        } else {
            i = R.layout.__res_0x7f0d309a;
        }
        ECSearchHybridService.LIZ.getClass();
        ECSearchHybridService eCSearchHybridServiceLIZ = C0YDX.LIZ();
        Context context = viewGroup.getContext();
        if (context != null && (orNull = EcommerceService.CC.getOrNull()) != null && orNull.LJJIIZ(context) && eCSearchHybridServiceLIZ != null) {
            return eCSearchHybridServiceLIZ.LJIJI(SearchPerformanceHelper.LIZJ(R.layout.__res_0x7f0d3095, viewGroup), interfaceC1164900gJJ, c1163790gHW);
        }
        if (z) {
            final View viewLIZJ = SearchPerformanceHelper.LIZJ(i, viewGroup);
            return new C1165090gJc(viewLIZJ, interfaceC1164900gJJ, c1163790gHW) { // from class: X.0gJp
                @Override // X.C1165090gJc
                public final void o2(int i2, SearchSugEntity searchSugEntity) {
                    if (searchSugEntity == null) {
                        return;
                    }
                    r2(i2, searchSugEntity, new TrendingWordsClickMobEvent());
                }

                @Override // X.C1165090gJc
                public final void p2(int i2, SearchSugEntity searchSugEntity) {
                    if (searchSugEntity != null && !searchSugEntity.LJIIIIZZ()) {
                        searchSugEntity.LJIIL(true);
                        r2(i2, searchSugEntity, new TrendingWordsShowMobEvent());
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(viewLIZJ, interfaceC1164900gJJ, c1163790gHW);
                    Intrinsics.checkNotNullParameter(viewLIZJ, "itemView");
                }

                public static void r2(int i2, SearchSugEntity searchSugEntity, TrendingWordsMobEvent trendingWordsMobEvent) {
                    String strLIZ = searchSugEntity.LIZ();
                    trendingWordsMobEvent.LLIIL("sug");
                    trendingWordsMobEvent.LLIIIZ(strLIZ);
                    trendingWordsMobEvent.LLIIJLIL(Integer.valueOf(i2));
                    trendingWordsMobEvent.LJZ(strLIZ);
                    trendingWordsMobEvent.LJJI("is_from_phone_num", String.valueOf(AnonymousClass1164.LIZIZ.LJIIJJI().LJIIIIZZ().checkPhoneNumber(strLIZ) ? 1 : 0));
                    Intrinsics.checkNotNull(trendingWordsMobEvent, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.search.mob.TrendingWordsMobEvent");
                    trendingWordsMobEvent.LLF("normal_sug");
                    trendingWordsMobEvent.LJLJLLL();
                    trendingWordsMobEvent.post();
                }

                @Override // X.C1165090gJc, X.InterfaceC1165160gJj
                public final void LLFZ(int i2, SearchSugEntity searchSugEntity, String str, String str2) {
                    CharSequence text;
                    TextView textView;
                    CharSequence text2;
                    CharSequence text3;
                    super.LLFZ(i2, searchSugEntity, str, str2);
                    String strSearchPhoneNumberSugHint = AnonymousClass1164.LIZIZ.LJIIJJI().LJIIIIZZ().searchPhoneNumberSugHint();
                    TextView textView2 = this.b;
                    String string = null;
                    if (textView2 != null) {
                        text = textView2.getText();
                    } else {
                        text = null;
                    }
                    if (text instanceof SpannedString) {
                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                        spannableStringBuilder.append((CharSequence) strSearchPhoneNumberSugHint);
                        spannableStringBuilder.append(text);
                        TextView textView3 = this.b;
                        if (textView3 != null) {
                            textView3.setText(spannableStringBuilder);
                        }
                    } else {
                        TextView textView4 = this.b;
                        if (textView4 != null) {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append(strSearchPhoneNumberSugHint);
                            sb.append((Object) text);
                            textView4.setText(StringBuilderCache.release(sb));
                        }
                    }
                    if (this.itemView.getContext() != null && (textView = this.b) != null && (text2 = textView.getText()) != null && text2.length() != 0) {
                        TextView textView5 = this.b;
                        String string2 = this.itemView.getContext().getString(R.string.__res_0x7f1177d4);
                        TextView textView6 = this.b;
                        if (textView6 != null && (text3 = textView6.getText()) != null) {
                            string = text3.toString();
                        }
                        C1199890hDk.LIZJ(textView5, string2, string);
                    }
                }
            };
        }
        return new C1165090gJc(SearchPerformanceHelper.LIZJ(i, viewGroup), interfaceC1164900gJJ, c1163790gHW);
    }

    public void LLFZ(final int i, final SearchSugEntity searchSugEntity, final String str, String str2) {
        boolean z;
        String specialType;
        CharSequence charSequenceLJ;
        View view;
        String tagType;
        if (searchSugEntity == null) {
            return;
        }
        if ((searchSugEntity instanceof C1165150gJi) && ((C1165150gJi) searchSugEntity).LIZ == 1000000) {
            z = true;
        } else {
            z = false;
        }
        this.g = searchSugEntity;
        this.h = i;
        int iL2 = l2();
        String strRelease = "";
        if (SearchHintIconControlSettings.LIZ()) {
            SugExtraInfo sugExtraInfoLJ = searchSugEntity.LJ();
            if (sugExtraInfoLJ == null || (tagType = sugExtraInfoLJ.getTagType()) == null) {
                tagType = "";
            }
            if (Intrinsics.areEqual(tagType, "text")) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(" ");
                sb.append(C1165260gJt.LIZJ(searchSugEntity));
                strRelease = StringBuilderCache.release(sb);
            }
        }
        String strLIZ = searchSugEntity.LIZ();
        C835720Wjf c835720Wjf = C835720Wjf.LIZ;
        SugExtraInfo sugExtraInfoLJ2 = searchSugEntity.LJ();
        if (sugExtraInfoLJ2 != null) {
            specialType = sugExtraInfoLJ2.getSpecialType();
        } else {
            specialType = null;
        }
        c835720Wjf.getClass();
        if (C835720Wjf.LIZJ(specialType)) {
            strLIZ = C835720Wjf.LIZIZ(26, strLIZ);
        }
        if (!SearchSugMeasuredSizeOpt.LIZ() || !z) {
            if (C1165940gKz.LIZIZ && this.o.booleanValue() && C1165940gKz.LIZ.LIZJ() == 1) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(strLIZ);
                sb2.append(strRelease);
                charSequenceLJ = C296170BcS.LIZJ(0, iL2, StringBuilderCache.release(sb2), searchSugEntity.LIZLLL());
            } else {
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append(strLIZ);
                sb3.append(strRelease);
                charSequenceLJ = C1345890l1E.LJ(0, iL2, StringBuilderCache.release(sb3), searchSugEntity.LIZLLL());
            }
            this.b.setText(charSequenceLJ);
        }
        Context context = this.j;
        if (context != null) {
            C1199890hDk.LIZJ(this.b, context.getString(R.string.__res_0x7f1177d4), searchSugEntity.LIZ());
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.itemView, new ACListenerS8S1201000_26(i, this, searchSugEntity, str, 2));
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(this.itemView, new AbstractC2128308Fi() { // from class: X.0gJM
            public String b;

            @Override // X.AbstractViewOnTouchListenerC2128208Fh
            public final void LIZIZ(MotionEvent motionEvent, View view2) {
                String str3 = this.b;
                if (str3 != null) {
                    SearchFeedPrefetcher searchFeedPrefetcher = SearchFeedPrefetcher.LIZ;
                    SearchFeedPrefetcher.LIZJ(str3, "slide");
                    ConcurrentHashMap<String, AbstractPreloadForecastContext> concurrentHashMap = C1165970gL2.LIZ;
                    C1165970gL2.LIZ(this.b);
                    this.b = null;
                }
            }

            @Override // X.AbstractViewOnTouchListenerC2128208Fh
            public final void LIZJ(MotionEvent motionEvent, View view2) {
                if (this.f != null) {
                    String strLIZJ = C21579419Qn.LIZJ();
                    this.b = strLIZJ;
                    C1165090gJc c1165090gJc = this;
                    c1165090gJc.f.xy(searchSugEntity, str, i, strLIZJ, new AObjectS317S0100000_26(c1165090gJc, 1));
                    this.f.pv(searchSugEntity, this.b);
                }
            }

            @Override // X.AbstractViewOnTouchListenerC2128208Fh
            public final void LIZ(boolean z2, View view2, MotionEvent motionEvent) {
                if (!z2) {
                    String str3 = this.b;
                    if (str3 != null) {
                        SearchFeedPrefetcher searchFeedPrefetcher = SearchFeedPrefetcher.LIZ;
                        SearchFeedPrefetcher.LIZJ(str3, "slide");
                        ConcurrentHashMap<String, AbstractPreloadForecastContext> concurrentHashMap = C1165970gL2.LIZ;
                        C1165970gL2.LIZ(this.b);
                        this.b = null;
                    }
                } else {
                    this.i2(i, searchSugEntity, str, Long.valueOf(this.a), this.itemView);
                }
                this.a = 0L;
            }
        });
        if (this.c.getVisibility() != 0) {
            this.c.setVisibility(0);
        }
        this.l.LIZLLL(i, searchSugEntity, str, str2);
        if (!z) {
            TimonTransmit.android_view_View_post(this.itemView, new ARunnableS40S0201000_26(i, this, searchSugEntity, 0));
            this.itemView.setVisibility(0);
        } else {
            this.itemView.setVisibility(4);
        }
        if (SearchSugMeasuredSizeOpt.LIZ()) {
            if (this.e == null) {
                this.e = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.zh2);
            }
            SuggestViewModel suggestViewModel = this.f2967m;
            if (suggestViewModel != null && this.e != null && !z) {
                if (i == 0 && !suggestViewModel.al1().LIZJ) {
                    this.e.addOnLayoutChangeListener(new View.OnLayoutChangeListener() { // from class: X.0gJe
                        @Override // android.view.View.OnLayoutChangeListener
                        public final void onLayoutChange(View view2, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9) {
                            this.a.e.removeOnLayoutChangeListener(this);
                            int width = view2.getWidth();
                            int height = view2.getHeight();
                            C1166450gLo c1166450gLoAl1 = this.a.f2967m.al1();
                            Context context2 = this.a.j;
                            c1166450gLoAl1.getClass();
                            Intrinsics.checkNotNullParameter(context2, "context");
                            if (width > 0 && height > 0) {
                                c1166450gLoAl1.LIZJ = true;
                                c1166450gLoAl1.LIZ = new Pair<>(Integer.valueOf(width), Integer.valueOf(height));
                                c1166450gLoAl1.LIZIZ = C1166450gLo.LIZIZ(context2);
                            } else {
                                StringBuilder sb4 = StringBuilderCache.get();
                                sb4.append("width");
                                sb4.append(width);
                                sb4.append("height");
                                sb4.append(height);
                                EnsureManager.ensureNotReachHere(StringBuilderCache.release(sb4));
                            }
                        }
                    });
                }
                if (this.f2967m.al1().LIZJ && (view = this.e) != null) {
                    view.getLayoutParams().width = ((Integer) this.f2967m.al1().LIZ.first).intValue();
                    this.e.getLayoutParams().height = ((Integer) this.f2967m.al1().LIZ.second).intValue();
                }
            }
        }
    }

    public final void i2(int i, SearchSugEntity searchSugEntity, String str, Long l, View view) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis - this.a < 500) {
            return;
        }
        this.a = jCurrentTimeMillis;
        o2(i, searchSugEntity);
        j2(this.j, i, searchSugEntity, str, l, view);
    }

    public void j2(Context context, int i, SearchSugEntity searchSugEntity, String str, Long l, View view) {
        InterfaceC1164900gJJ interfaceC1164900gJJ = this.f;
        if (interfaceC1164900gJJ != null) {
            interfaceC1164900gJJ.Tp(searchSugEntity, str, i, new AObjectS317S0100000_26(this, 0), l.longValue(), view);
        }
    }
}
