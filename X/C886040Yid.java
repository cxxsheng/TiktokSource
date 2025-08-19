package X;

import Y.AUListenerS206S0100000_21;
import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.view.View;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.discover.absettings.SearchStaggerRecomCardAnimationOptExperiment;
import com.ss.android.ugc.aweme.discover.mixfeed.viewholder.RecomWordsViewHolder;
import com.ss.android.ugc.aweme.discover.mixfeed.viewholder.stagger.recommend.StaggerRecommendWordsBlock$inflateRecomWordsLayout$1$layoutManager$1;
import com.ss.android.ugc.aweme.discover.model.suggest.AwemeVideoType;
import com.ss.android.ugc.aweme.discover.model.suggest.RecomWordData;
import com.ss.android.ugc.aweme.discover.model.suggest.TrendingSource;
import com.ss.android.ugc.aweme.discover.model.suggest.TypeWords;
import com.ss.android.ugc.aweme.discover.model.suggest.TypeWordsParams;
import com.ss.android.ugc.aweme.discover.model.suggest.Word;
import com.ss.android.ugc.aweme.discover.model.suggest.WordsExtraInfo;
import com.ss.android.ugc.aweme.search.mob.ItemMobParam;
import com.ss.android.ugc.aweme.search.mob.TrendingWordsClickCloseMobEvent;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import java.util.List;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.0Yid, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public class C886040Yid extends RecomWordsViewHolder {
    public final View LJIILL;
    public final boolean LJIILLIIL;
    public final TextView LJIIZILJ;
    public TypeWords LJIJ;
    public final String LJIJI;

    @Override // com.ss.android.ugc.aweme.discover.mixfeed.viewholder.RecomWordsViewHolder
    public final String LIZIZ() {
        return this.LJIJI;
    }

    public final Pair<Integer, Integer> LJII() {
        int[] iArrFindFirstVisibleItemPositions = this.LIZLLL.findFirstVisibleItemPositions(null);
        int[] iArrFindLastVisibleItemPositions = this.LIZLLL.findLastVisibleItemPositions(null);
        int spanCount = this.LIZLLL.getSpanCount();
        int iMin = UserPublishActiveness.INVALID_VALUE;
        int iMax = -1;
        for (int i = 0; i < spanCount; i++) {
            iMin = Math.min(iArrFindFirstVisibleItemPositions[i], iMin);
            iMax = Math.max(iArrFindLastVisibleItemPositions[i], iMax);
        }
        return new Pair<>(Integer.valueOf(iMin), Integer.valueOf(iMax));
    }

    @Override // com.ss.android.ugc.aweme.discover.mixfeed.viewholder.RecomWordsViewHolder
    public final void LIZJ(boolean z) {
        AwemeVideoType awemeVideoTypeLJIIIZ;
        String value;
        AwemeVideoType awemeVideoTypeLJIIIZ2;
        String strLJ;
        String key;
        String strLIZLLL;
        String queryId;
        Integer docType;
        String alaSrc;
        C886340Yj7<TypeWords> c886340Yj7LJI;
        TypeWords typeWords;
        TypeWordsParams typeWordsParamsLIZ;
        TrendingSource trendingSourceLJIIIIZZ;
        super.LIZJ(z);
        if (z) {
            RecomWordData recomWordData = this.LJIIJ;
            String columnType = this.LJIJI;
            ItemMobParam itemMobParam = this.LIZJ.g;
            Intrinsics.checkNotNullParameter(columnType, "columnType");
            String strLIZLLL2 = C1176270gbe.LIZLLL();
            String strLIZIZ = C1972707hK.LIZ.LIZIZ(strLIZLLL2);
            Integer adStyleType = null;
            if (recomWordData != null) {
                awemeVideoTypeLJIIIZ = recomWordData.LJIIIZ();
            } else {
                awemeVideoTypeLJIIIZ = null;
            }
            if (awemeVideoTypeLJIIIZ == AwemeVideoType.AWEME_CUSTOM) {
                value = recomWordData.LJIIJ();
                if (value == null) {
                    value = "";
                }
            } else if (recomWordData != null && (awemeVideoTypeLJIIIZ2 = recomWordData.LJIIIZ()) != null) {
                value = awemeVideoTypeLJIIIZ2.getValue();
            } else {
                value = null;
            }
            TrendingWordsClickCloseMobEvent trendingWordsClickCloseMobEvent = new TrendingWordsClickCloseMobEvent();
            trendingWordsClickCloseMobEvent.LLIIL("click_recom");
            trendingWordsClickCloseMobEvent.LJJLL(strLIZLLL2);
            trendingWordsClickCloseMobEvent.LJJLIIIJL(strLIZIZ);
            trendingWordsClickCloseMobEvent.LJJLIIIJ(strLIZLLL2);
            if (recomWordData != null) {
                strLJ = recomWordData.LJ();
            } else {
                strLJ = null;
            }
            trendingWordsClickCloseMobEvent.LJZ(strLJ);
            trendingWordsClickCloseMobEvent.LJZI(C886050Yie.LIZ(recomWordData, itemMobParam));
            trendingWordsClickCloseMobEvent.LJJLIIJ(-1);
            trendingWordsClickCloseMobEvent.LJJIIZI(columnType);
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            if (recomWordData != null && (trendingSourceLJIIIIZZ = recomWordData.LJIIIIZZ()) != null) {
                key = trendingSourceLJIIIIZZ.getKey();
            } else {
                key = null;
            }
            eventMapBuilderNewBuilder.appendParam("trending_source", key);
            eventMapBuilderNewBuilder.appendParam("enter_group_type", value);
            if (recomWordData != null) {
                strLIZLLL = recomWordData.LIZLLL();
            } else {
                strLIZLLL = null;
            }
            eventMapBuilderNewBuilder.appendParam("enter_group_id", strLIZLLL);
            if (recomWordData != null && (c886340Yj7LJI = recomWordData.LJI()) != null && (typeWords = c886340Yj7LJI.LIZ) != null && (typeWordsParamsLIZ = typeWords.LIZ()) != null) {
                queryId = typeWordsParamsLIZ.getQueryId();
            } else {
                queryId = null;
            }
            eventMapBuilderNewBuilder.appendParam("query_id", queryId);
            if (recomWordData != null) {
                docType = recomWordData.getDocType();
            } else {
                docType = null;
            }
            eventMapBuilderNewBuilder.appendParam("doc_type", docType);
            if (recomWordData != null) {
                alaSrc = recomWordData.getAlaSrc();
            } else {
                alaSrc = null;
            }
            eventMapBuilderNewBuilder.appendParam("ala_src", alaSrc);
            if (recomWordData != null) {
                adStyleType = recomWordData.getAdStyleType();
            }
            eventMapBuilderNewBuilder.appendParam("ad_style_type", adStyleType);
            trendingWordsClickCloseMobEvent.appendExtraParams(eventMapBuilderNewBuilder.builder());
            TrendingWordsClickCloseMobEvent trendingWordsClickCloseMobEvent2 = trendingWordsClickCloseMobEvent;
            trendingWordsClickCloseMobEvent2.LJLJLJ();
            trendingWordsClickCloseMobEvent2.post();
        }
    }

    @Override // com.ss.android.ugc.aweme.discover.mixfeed.viewholder.RecomWordsViewHolder
    public final void LJI(View parentView, final List<Word> wordList, final RecomWordData recomWordData) {
        Intrinsics.checkNotNullParameter(parentView, "parentView");
        Intrinsics.checkNotNullParameter(wordList, "wordList");
        Intrinsics.checkNotNullParameter(recomWordData, "recomWordData");
        if (((Boolean) SearchStaggerRecomCardAnimationOptExperiment.LIZ.getValue()).booleanValue()) {
            this.LIZJ.f = false;
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            valueAnimatorOfFloat.setDuration(200L);
            valueAnimatorOfFloat.addUpdateListener(new AUListenerS206S0100000_21(this, 7));
            TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfFloat, new Animator.AnimatorListener() { // from class: X.0Yia
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationCancel(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationRepeat(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationStart(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    this.a.LIZ.setAlpha(0.0f);
                    this.a.LIZ.setVisibility(0);
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    this.a.LIZJ.f = true;
                    if (!recomWordData.getPerformDelete()) {
                        Pair<Integer, Integer> pairLJII = this.a.LJII();
                        int iIntValue = pairLJII.getFirst().intValue();
                        int iIntValue2 = pairLJII.getSecond().intValue();
                        C886040Yid c886040Yid = this.a;
                        C886050Yie.LIZLLL(wordList, recomWordData, iIntValue2 + 1, c886040Yid.LJFF, c886040Yid.LJIJI);
                        if (iIntValue2 < 0 || iIntValue < 0 || iIntValue2 < iIntValue || iIntValue > iIntValue2) {
                            return;
                        }
                        while (true) {
                            Word word = wordList.get(iIntValue);
                            RecomWordData recomWordData2 = recomWordData;
                            C886040Yid c886040Yid2 = this.a;
                            C886050Yie.LIZJ(word, iIntValue, recomWordData2, c886040Yid2.LJIJI, c886040Yid2.LJFF, false, null);
                            if (iIntValue != iIntValue2) {
                                iIntValue++;
                            } else {
                                return;
                            }
                        }
                    }
                }
            });
            AnimatorSet animatorSet = new AnimatorSet();
            animatorSet.play(valueAnimatorOfFloat);
            animatorSet.start();
            return;
        }
        super.LJI(parentView, wordList, recomWordData);
    }

    @Override // com.ss.android.ugc.aweme.discover.mixfeed.viewholder.RecomWordsViewHolder
    public final void LIZ(View parentView, TypeWords typeWords, RecomWordData recomWordData, int i) {
        boolean zAreEqual;
        String string;
        String hideWords;
        WordsExtraInfo wordsExtraInfo;
        String string2;
        Intrinsics.checkNotNullParameter(parentView, "parentView");
        Intrinsics.checkNotNullParameter(typeWords, "typeWords");
        Intrinsics.checkNotNullParameter(recomWordData, "recomWordData");
        this.LJIIL = false;
        List<Word> listLIZLLL = typeWords.LIZLLL();
        if (listLIZLLL == null) {
            return;
        }
        this.LJIIIZ = i;
        this.LIZJ.d = i;
        this.LJIIJ = recomWordData;
        this.LJIJ = typeWords;
        int size = listLIZLLL.size();
        String string3 = null;
        if (!this.LJIILLIIL && size < 3) {
            String strLIZ = recomWordData.LIZ();
            String str = this.LJIJI;
            Integer docType = recomWordData.getDocType();
            if (docType != null) {
                string2 = docType.toString();
            } else {
                string2 = null;
            }
            String strLIZLLL = recomWordData.LIZLLL();
            String strLJ = recomWordData.LJ();
            String strLJII = recomWordData.LJII();
            ItemMobParam itemMobParam = this.LJFF;
            TrendingSource trendingSourceLJIIIIZZ = recomWordData.LJIIIIZZ();
            if (trendingSourceLJIIIIZZ != null) {
                string3 = trendingSourceLJIIIIZZ.getKey();
            }
            C886190Yis.LIZ(strLIZ, str, string2, strLIZLLL, strLJ, strLJII, itemMobParam, ProfileManager.VERSION, string3, "words_length_less_three", C886190Yis.LIZJ(typeWords.LIZLLL()), String.valueOf(size), recomWordData.LJFF(), "a1128.b9768.c743664.d0");
            return;
        }
        this.LIZLLL.setSpanCount(this.LIZIZ);
        this.LJ.a = this.LIZIZ;
        ItemMobParam itemMobParam2 = this.LJFF;
        if (itemMobParam2 != null && itemMobParam2.LIZIZ == 3) {
            TypeWordsParams typeWordsParamsLIZ = typeWords.LIZ();
            if (typeWordsParamsLIZ != null && (wordsExtraInfo = typeWordsParamsLIZ.getWordsExtraInfo()) != null) {
                hideWords = wordsExtraInfo.getHideWords();
            } else {
                hideWords = null;
            }
            zAreEqual = Intrinsics.areEqual(hideWords, ProfileManager.VERSION);
        } else {
            zAreEqual = false;
        }
        this.LJIIL = zAreEqual;
        LJFF(listLIZLLL, recomWordData, zAreEqual, typeWords);
        this.LJIIJJI = 0;
        if (!zAreEqual) {
            LJI(parentView, listLIZLLL, recomWordData);
            String strLIZ2 = recomWordData.LIZ();
            String str2 = this.LJIJI;
            Integer docType2 = recomWordData.getDocType();
            if (docType2 != null) {
                string = docType2.toString();
            } else {
                string = null;
            }
            String strLIZLLL2 = recomWordData.LIZLLL();
            String strLJ2 = recomWordData.LJ();
            String strLJII2 = recomWordData.LJII();
            ItemMobParam itemMobParam3 = this.LJFF;
            TrendingSource trendingSourceLJIIIIZZ2 = recomWordData.LJIIIIZZ();
            if (trendingSourceLJIIIIZZ2 != null) {
                string3 = trendingSourceLJIIIIZZ2.getKey();
            }
            C886190Yis.LIZ(strLIZ2, str2, string, strLIZLLL2, strLJ2, strLJII2, itemMobParam3, ProfileManager.VERSION, string3, null, C886190Yis.LIZJ(typeWords.LIZLLL()), String.valueOf(size), recomWordData.LJFF(), "a1128.b9768.c743664.d0");
            return;
        }
        this.LIZ.setVisibility(8);
        if (3 < listLIZLLL.size()) {
            listLIZLLL = listLIZLLL.subList(0, 3);
        }
        LJ(listLIZLLL, recomWordData, true);
        C886050Yie.LIZIZ(listLIZLLL, recomWordData, typeWords, this.LJFF);
        String strLIZ3 = recomWordData.LIZ();
        String str3 = this.LJIJI;
        Integer docType3 = recomWordData.getDocType();
        if (docType3 != null) {
            string3 = docType3.toString();
        }
        C886190Yis.LIZ(strLIZ3, str3, string3, recomWordData.LIZLLL(), recomWordData.LJ(), recomWordData.LJII(), this.LJFF, ProfileManager.VERSION, recomWordData.LJIIIIZZ().getKey(), "mask_words", C886190Yis.LIZJ(typeWords.LIZLLL()), String.valueOf(size), recomWordData.LJFF(), "a1128.b9768.c743664.d0");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C886040Yid(View view, C885790YiE adapter, StaggerRecommendWordsBlock$inflateRecomWordsLayout$1$layoutManager$1 layoutManager, C885960YiV itemDecoration, boolean z, boolean z2) {
        super(view, 1, adapter, layoutManager, itemDecoration, z);
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(adapter, "adapter");
        Intrinsics.checkNotNullParameter(layoutManager, "layoutManager");
        Intrinsics.checkNotNullParameter(itemDecoration, "itemDecoration");
        this.LJIILL = view;
        this.LJIILLIIL = z2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.tv_title);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.LJIIZILJ = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        this.LJIJI = "dual";
    }
}
