package Y;

import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.search.PoiWord;
import com.ss.android.ugc.aweme.feed.model.search.PoiWords;
import com.ss.android.ugc.aweme.search.mob.ItemMobParam;
import com.ss.android.ugc.aweme.search.mob.TrendingShowMobEvent;
import com.ss.android.ugc.aweme.search.mob.TrendingWordsShowMobEvent;
import java.util.List;
import java.util.concurrent.Callable;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;

/* loaded from: classes15.dex */
public class ACallableS19S0301000_21 implements Callable {
    public final int $t;
    public int i3;
    public Object l0;
    public Object l1;
    public Object l2;

    @Override // java.util.concurrent.Callable
    public final Object call() {
        switch (this.$t) {
            case 0:
                return call$0(this);
            case 1:
                return call$1(this);
            default:
                return null;
        }
    }

    public static final Object call$0(ACallableS19S0301000_21 aCallableS19S0301000_21) {
        String wordId;
        String str;
        String str2;
        String str3;
        String word;
        String str4;
        String aid;
        List<PoiWord> words = ((PoiWords) aCallableS19S0301000_21.l0).getWords();
        if (words == null) {
            return null;
        }
        ItemMobParam itemMobParam = (ItemMobParam) aCallableS19S0301000_21.l1;
        int i = aCallableS19S0301000_21.i3;
        Aweme aweme = (Aweme) aCallableS19S0301000_21.l2;
        int i2 = 0;
        for (Object obj : words) {
            int i3 = i2 + 1;
            if (i2 < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            PoiWord poiWord = (PoiWord) obj;
            TrendingWordsShowMobEvent trendingWordsShowMobEvent = new TrendingWordsShowMobEvent();
            trendingWordsShowMobEvent.LLIIL("zhongcao_word");
            trendingWordsShowMobEvent.LJZI("general");
            if (poiWord != null) {
                wordId = poiWord.getWordId();
            } else {
                wordId = null;
            }
            trendingWordsShowMobEvent.LJJIJIL(wordId);
            if (itemMobParam != null) {
                str = itemMobParam.LJIILJJIL;
            } else {
                str = null;
            }
            trendingWordsShowMobEvent.LJJLIIIJ(str);
            trendingWordsShowMobEvent.LJJLIIJ(Integer.valueOf(i));
            if (itemMobParam != null) {
                str2 = itemMobParam.LJFF;
            } else {
                str2 = null;
            }
            trendingWordsShowMobEvent.LJZ(str2);
            if (itemMobParam != null) {
                str3 = itemMobParam.LJIIL;
            } else {
                str3 = null;
            }
            trendingWordsShowMobEvent.LJJLL(str3);
            if (poiWord != null) {
                word = poiWord.getWord();
            } else {
                word = null;
            }
            trendingWordsShowMobEvent.LLIIIZ(word);
            trendingWordsShowMobEvent.LLIIJLIL(Integer.valueOf(i2));
            trendingWordsShowMobEvent.LJLJLJ();
            if (itemMobParam != null) {
                str4 = itemMobParam.LJIILLIIL;
            } else {
                str4 = null;
            }
            trendingWordsShowMobEvent.LJJLIIIJL(str4);
            if (aweme != null) {
                aid = aweme.getAid();
            } else {
                aid = null;
            }
            trendingWordsShowMobEvent.LJJIJIIJIL(aid);
            trendingWordsShowMobEvent.post();
            i2 = i3;
        }
        return Unit.INSTANCE;
    }

    public static final Object call$1(ACallableS19S0301000_21 aCallableS19S0301000_21) {
        Integer numValueOf;
        String str;
        String str2;
        String str3;
        String str4;
        List<PoiWord> words;
        TrendingShowMobEvent trendingShowMobEvent = new TrendingShowMobEvent();
        PoiWords poiWords = (PoiWords) aCallableS19S0301000_21.l0;
        String aid = null;
        if (poiWords != null && (words = poiWords.getWords()) != null) {
            numValueOf = Integer.valueOf(words.size());
        } else {
            numValueOf = null;
        }
        trendingShowMobEvent.LLIIJI(numValueOf);
        trendingShowMobEvent.LLIIL("zhongcao_word");
        trendingShowMobEvent.LJZI("general");
        trendingShowMobEvent.LJLJLJ();
        ItemMobParam itemMobParam = (ItemMobParam) aCallableS19S0301000_21.l1;
        if (itemMobParam != null) {
            str = itemMobParam.LJIILLIIL;
        } else {
            str = null;
        }
        trendingShowMobEvent.LJJLIIIJL(str);
        ItemMobParam itemMobParam2 = (ItemMobParam) aCallableS19S0301000_21.l1;
        if (itemMobParam2 != null) {
            str2 = itemMobParam2.LJIIL;
        } else {
            str2 = null;
        }
        trendingShowMobEvent.LJJLL(str2);
        ItemMobParam itemMobParam3 = (ItemMobParam) aCallableS19S0301000_21.l1;
        if (itemMobParam3 != null) {
            str3 = itemMobParam3.LJIILJJIL;
        } else {
            str3 = null;
        }
        trendingShowMobEvent.LJJLIIIJ(str3);
        ItemMobParam itemMobParam4 = (ItemMobParam) aCallableS19S0301000_21.l1;
        if (itemMobParam4 != null) {
            str4 = itemMobParam4.LJFF;
        } else {
            str4 = null;
        }
        trendingShowMobEvent.LJZ(str4);
        trendingShowMobEvent.LJJLIIJ(Integer.valueOf(aCallableS19S0301000_21.i3));
        Aweme aweme = (Aweme) aCallableS19S0301000_21.l2;
        if (aweme != null) {
            aid = aweme.getAid();
        }
        trendingShowMobEvent.LJJIJIIJIL(aid);
        trendingShowMobEvent.appendExtraParams(EventMapBuilder.newBuilder().builder());
        trendingShowMobEvent.post();
        return Unit.INSTANCE;
    }

    public ACallableS19S0301000_21(int i, Aweme aweme, PoiWords poiWords, ItemMobParam itemMobParam, int i2) {
        this.$t = i2;
        this.l0 = poiWords;
        this.l1 = itemMobParam;
        this.i3 = i;
        this.l2 = aweme;
    }
}
