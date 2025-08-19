package Y;

import X.C1165090gJc;
import X.C1165780gKj;
import X.C1175810gau;
import X.C1175870gb0;
import X.C1176270gbe;
import X.C1181050gjM;
import android.content.Context;
import android.content.res.Resources;
import android.text.TextUtils;
import com.ss.android.ugc.aweme.discover.absettings.SearchJumpUpdateKeywordConfig;
import com.ss.android.ugc.aweme.discover.absettings.SearchJumpUpdateKeywordFix;
import com.ss.android.ugc.aweme.discover.model.suggest.Word;
import com.ss.android.ugc.aweme.discover.ui.BaseDiscoveryAndSearchFragment;
import com.ss.android.ugc.aweme.search.model.SearchResultParam;
import com.ss.aweme.paas.CallScope;
import java.util.Arrays;
import java.util.Map;
import kotlin.jvm.functions.Function1;

/* loaded from: classes20.dex */
public class AObjectS317S0100000_26 implements Function1 {
    public final int $t;
    public Object l0;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            case 2:
                return invoke$2(this, obj);
            case 3:
                return invoke$3(this, obj);
            case 4:
                return invoke$4(this, obj);
            case 5:
                return invoke$5(this, obj);
            case 6:
                return invoke$6(this, obj);
            default:
                return null;
        }
    }

    public AObjectS317S0100000_26(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }

    public static final Object invoke$0(AObjectS317S0100000_26 aObjectS317S0100000_26, Object obj) {
        ((C1165090gJc) aObjectS317S0100000_26.l0).getClass();
        C1165090gJc.k2((SearchResultParam) obj);
        return null;
    }

    public static final Object invoke$1(AObjectS317S0100000_26 aObjectS317S0100000_26, Object obj) {
        ((C1165090gJc) aObjectS317S0100000_26.l0).getClass();
        C1165090gJc.k2((SearchResultParam) obj);
        return null;
    }

    public static final Object invoke$2(AObjectS317S0100000_26 aObjectS317S0100000_26, Object obj) {
        Context context = (Context) aObjectS317S0100000_26.l0;
        CallScope callScope = (CallScope) obj;
        callScope.on(6, new AObjectS34S0000000_26(1));
        return callScope.onDefault(new AObjectS505S0100000_26(context, 2));
    }

    public static final Object invoke$3(AObjectS317S0100000_26 aObjectS317S0100000_26, Object obj) {
        int i = C1175810gau.P0;
        return Boolean.valueOf(((C1175810gau) aObjectS317S0100000_26.l0).gW((String) obj));
    }

    public static final Object invoke$6(AObjectS317S0100000_26 aObjectS317S0100000_26, Object obj) {
        C1181050gjM c1181050gjM = (C1181050gjM) aObjectS317S0100000_26.l0;
        CallScope callScope = (CallScope) obj;
        c1181050gjM.getClass();
        callScope.on(4, new ARunnableS362S0100000_26(c1181050gjM, 8));
        return callScope.onDefault(new Runnable() { // from class: X.0gjR
            @Override // java.lang.Runnable
            public final void run() {
                int i = C1181050gjM.l;
            }
        });
    }

    public static final Object invoke$5(AObjectS317S0100000_26 aObjectS317S0100000_26, Object obj) {
        String id;
        BaseDiscoveryAndSearchFragment baseDiscoveryAndSearchFragment = (BaseDiscoveryAndSearchFragment) aObjectS317S0100000_26.l0;
        Map map = (Map) obj;
        Word word = baseDiscoveryAndSearchFragment.E.d;
        String imprId = "";
        if (word == null) {
            id = "";
        } else {
            id = word.getId();
        }
        map.put("recommend_word_id", id);
        Word word2 = baseDiscoveryAndSearchFragment.E.d;
        if (word2 != null) {
            imprId = word2.getImprId();
        }
        map.put("recommend_word_session_id", imprId);
        return null;
    }

    public static final Object invoke$4(AObjectS317S0100000_26 aObjectS317S0100000_26, Object obj) throws Resources.NotFoundException {
        C1175810gau c1175810gau = (C1175810gau) aObjectS317S0100000_26.l0;
        C1175870gb0 c1175870gb0 = (C1175870gb0) obj;
        int i = C1175810gau.P0;
        c1175810gau.getClass();
        int iLIZIZ = C1165780gKj.LIZIZ(c1175870gb0.LIZ);
        if (iLIZIZ < 0) {
            iLIZIZ = 0;
        }
        if (c1175810gau.f.getCurrentItem() != iLIZIZ) {
            C1176270gbe.LIZIZ = true;
        }
        if (c1175810gau.W != null && c1175810gau.IV(iLIZIZ)) {
            c1175810gau.W.Zk1(c1175870gb0.LIZIZ, C1165780gKj.LJ(iLIZIZ), "update_search_from");
        }
        String str = c1175870gb0.LIZIZ;
        c1175810gau.d.setSearchFrom(str);
        if (((Number) SearchJumpUpdateKeywordFix.LIZ.getValue()).intValue() == 1 && Arrays.asList((Object[]) SearchJumpUpdateKeywordConfig.LIZIZ.getValue()).contains(str)) {
            c1175810gau.d.setEnterMethod(str);
            c1175810gau.d.resetContentFilterResultParam();
        }
        if (c1175870gb0.LIZJ) {
            iLIZIZ = c1175810gau.SV(iLIZIZ);
        }
        String str2 = c1175870gb0.LIZLLL;
        if (!TextUtils.isEmpty(str2)) {
            c1175810gau.tW(iLIZIZ, str2);
        }
        c1175810gau.aW(iLIZIZ, false);
        return null;
    }
}
