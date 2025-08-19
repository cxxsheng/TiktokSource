package Y;

import X.C1007210cCy;
import X.C1013020cML;
import X.C1IUN;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.discover.model.suggest.Word;
import com.ss.android.ugc.aweme.search.entrance.poi.search.searchbar.Action;
import com.ss.android.ugc.aweme.search.entrance.poi.search.searchbar.PoiSearchBar;
import com.ss.android.ugc.aweme.search.helper.ISearchGuessTouchPrefetchHelper;
import com.ss.android.ugc.aweme.search.model.SearchEnterParam;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* loaded from: classes17.dex */
public class ATListenerS66S0110000_23 implements View.OnTouchListener {
    public final int $t;
    public Object l0;
    public boolean z1;

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        switch (this.$t) {
            case 0:
                return onTouch$0(this, view, motionEvent);
            case 1:
                return onTouch$1(this, view, motionEvent);
            default:
                return false;
        }
    }

    public ATListenerS66S0110000_23(PoiSearchBar poiSearchBar, int i) {
        this.$t = i;
        this.l0 = poiSearchBar;
    }

    public ATListenerS66S0110000_23(View view, boolean z, int i) {
        this.$t = i;
        this.l0 = view;
        this.z1 = z;
    }

    public static final boolean onTouch$0(ATListenerS66S0110000_23 aTListenerS66S0110000_23, View view, MotionEvent motionEvent) {
        if (C1007210cCy.LIZ((View) aTListenerS66S0110000_23.l0) && aTListenerS66S0110000_23.z1) {
            return false;
        }
        return true;
    }

    public static final boolean onTouch$1(ATListenerS66S0110000_23 aTListenerS66S0110000_23, View view, MotionEvent motionEvent) throws JSONException {
        String word;
        boolean z;
        if (view == null || motionEvent == null) {
            return false;
        }
        String str = ((PoiSearchBar) aTListenerS66S0110000_23.l0).getConfig().LIZ;
        int action = motionEvent.getAction();
        if (action != 0) {
            if (action != 1) {
                if (action == 3) {
                    ISearchGuessTouchPrefetchHelper iSearchGuessTouchPrefetchHelperLJZI = C1IUN.LIZJ.LJZI();
                    if (iSearchGuessTouchPrefetchHelperLJZI != null) {
                        iSearchGuessTouchPrefetchHelperLJZI.guessSearchFetchCancel(str, "group_by");
                    }
                    aTListenerS66S0110000_23.z1 = false;
                }
                return false;
            }
            ((PoiSearchBar) aTListenerS66S0110000_23.l0).y2 = System.currentTimeMillis();
            float scaledTouchSlop = ViewConfiguration.get(view.getContext()).getScaledTouchSlop();
            PoiSearchBar poiSearchBar = (PoiSearchBar) aTListenerS66S0110000_23.l0;
            float x = motionEvent.getX();
            float y = motionEvent.getY();
            poiSearchBar.getClass();
            if (PoiSearchBar.LJIJ(view, x, y, scaledTouchSlop)) {
                String value = Action.INTER.getValue();
                PoiSearchBar poiSearchBar2 = (PoiSearchBar) aTListenerS66S0110000_23.l0;
                int i = poiSearchBar2.j;
                String str2 = poiSearchBar2.getConfig().LIZ;
                Word word2 = ((PoiSearchBar) aTListenerS66S0110000_23.l0).f12110m;
                if (word2 == null || (word = word2.getWord()) == null) {
                    word = "";
                }
                Word word3 = ((PoiSearchBar) aTListenerS66S0110000_23.l0).f12110m;
                if (word3 != null && word3.isCachedWord()) {
                    z = true;
                } else {
                    z = false;
                }
                C1013020cML.LIZ(value, i, str2, word, z, Boolean.valueOf(Intrinsics.areEqual(((DmtTextView) ((PoiSearchBar) aTListenerS66S0110000_23.l0).LIZ(R.id.et_search_kw)).getText(), ((PoiSearchBar) aTListenerS66S0110000_23.l0).getContext().getString(R.string.__res_0x7f1161e8))), null, 64);
                ((PoiSearchBar) aTListenerS66S0110000_23.l0).LJIILIIL(null, aTListenerS66S0110000_23.z1);
                aTListenerS66S0110000_23.z1 = false;
                ((PoiSearchBar) aTListenerS66S0110000_23.l0).LJJI(0, "");
                return true;
            }
            ISearchGuessTouchPrefetchHelper iSearchGuessTouchPrefetchHelperLJZI2 = C1IUN.LIZJ.LJZI();
            if (iSearchGuessTouchPrefetchHelperLJZI2 != null) {
                iSearchGuessTouchPrefetchHelperLJZI2.guessSearchFetchCancel(str, "group_by");
            }
            aTListenerS66S0110000_23.z1 = false;
            return false;
        }
        ((PoiSearchBar) aTListenerS66S0110000_23.l0).x2 = System.currentTimeMillis();
        if (!((PoiSearchBar) aTListenerS66S0110000_23.l0).LJII()) {
            PoiSearchBar poiSearchBar3 = (PoiSearchBar) aTListenerS66S0110000_23.l0;
            if (poiSearchBar3.g2 == 0) {
                SearchEnterParam searchEnterParam = poiSearchBar3.getSearchEnterParam();
                ((PoiSearchBar) aTListenerS66S0110000_23.l0).getClass();
                aTListenerS66S0110000_23.z1 = PoiSearchBar.LJJIII(searchEnterParam, str);
                return true;
            }
            return true;
        }
        return true;
    }
}
