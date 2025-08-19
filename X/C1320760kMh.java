package X;

import android.text.TextUtils;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.comment.CommentServiceImpl;
import com.ss.android.ugc.aweme.comment.services.CommentService;
import com.ss.android.ugc.aweme.constants.BottomBarName;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.bottombar.utils.LeftBottomBarHelper;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.util.AsyncQuery;
import com.ss.android.ugc.aweme.profile.model.HotListStruct;
import com.ss.ugc.aweme.large_font_mode_impl.service.LargeFontModeService;
import kotlin.jvm.internal.AFLambdaS386S0000000_28;
import kotlin.jvm.internal.ALambdaS153S1100000_28;
import kotlin.jvm.internal.ALambdaS888S0100000_4;
import kotlin.jvm.internal.ALambdaS912S0100000_28;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0kMh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1320760kMh extends AbstractC1320670kMY {
    public final float n = LargeFontModeService.LIZ().getCurrentFontScale();
    public final String o = BottomBarName.TRENDING_PAGE.getNameValue();
    public int p;

    @Override // X.AbstractC1320670kMY
    public final void LJJIJIL(QModel qModel) {
        int i;
        String header;
        boolean z;
        String aid;
        HotListStruct hotListStruct;
        HotListStruct hotListStruct2;
        HotListStruct hotListStruct3;
        String footer;
        HotListStruct hotListStruct4;
        FragmentActivity fragmentActivityActivity = getQContext().activity();
        CommentService.LIZ.getClass();
        CommentService commentServiceLLLL = CommentServiceImpl.LLLL();
        if (commentServiceLLLL.LJJII(fragmentActivityActivity)) {
            i = 0;
        } else if (commentServiceLLLL.LJJIJIL(fragmentActivityActivity)) {
            i = 1;
        } else {
            i = 2;
        }
        this.p = i;
        getQuery().LJIIJ(R.id.dl_).LJJIJLIJ(8);
        getQuery().LJIL(R.id.kj8, new ALambdaS888S0100000_4(this, 258));
        getQuery().LJIL(R.id.z0k, new ALambdaS888S0100000_4(this, 259));
        Aweme aweme = this.g;
        int rank = -1;
        String str = "";
        if (aweme != null && aweme.getHotListStruct() != null) {
            Aweme aweme2 = this.g;
            if (aweme2 == null || (hotListStruct4 = aweme2.getHotListStruct()) == null || (footer = hotListStruct4.getFooter()) == null) {
                footer = "";
            }
            StringBuilder sb = new StringBuilder();
            for (int i2 = 0; i2 < footer.length(); i2++) {
                char cCharAt = footer.charAt(i2);
                if (StringsKt__StringsKt.indexOf$default((CharSequence) "|人在看", cCharAt, 0, false, 6, (Object) null) <= -1) {
                    sb.append(cCharAt);
                }
            }
            String string = sb.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            if (!TextUtils.isEmpty(string)) {
                getQuery().LJIL(R.id.z0q, new ALambdaS153S1100000_28(string, this, 5));
            }
        }
        Aweme aweme3 = this.g;
        if (aweme3 != null && (hotListStruct3 = aweme3.getHotListStruct()) != null) {
            rank = hotListStruct3.getRank();
        }
        AsyncQuery asyncQueryLJIIJ = getQuery().LJIIJ(R.id.kk0);
        Aweme aweme4 = this.g;
        Long l = null;
        if (aweme4 != null && (hotListStruct2 = aweme4.getHotListStruct()) != null) {
            header = hotListStruct2.getHeader();
        } else {
            header = null;
        }
        Aweme aweme5 = this.g;
        if (aweme5 != null && (hotListStruct = aweme5.getHotListStruct()) != null && hotListStruct.getType() == 3) {
            asyncQueryLJIIJ.LJJIJLIJ(8);
        } else {
            if (1 <= rank && rank < 21) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                if (header != null) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append(header);
                    sb2.append("TOP");
                    sb2.append(rank);
                    sb2.append((char) 65306);
                    asyncQueryLJIIJ.LJJIII(StringBuilderCache.release(sb2));
                }
            } else if (header != null) {
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append(header);
                sb3.append((char) 65306);
                asyncQueryLJIIJ.LJJIII(StringBuilderCache.release(sb3));
            }
            int i3 = this.p;
            if (i3 != 0) {
                if (i3 != 1) {
                    asyncQueryLJIIJ.LJJIIJ(C554240Lhj.LIZ("#161823", null));
                } else {
                    asyncQueryLJIIJ.LJJIIJ(C554240Lhj.LIZ("#E6FFFFFF", null));
                }
            } else {
                asyncQueryLJIIJ.LJJIIJ(R.color.TextPrimary);
            }
        }
        getQuery().LJIL(R.id.v02, new ALambdaS912S0100000_28(this, 172));
        if (!TextUtils.isEmpty(this.o)) {
            String strLIZLLL = LeftBottomBarHelper.LIZLLL((TextView) getQuery().LJIIJ(R.id.v02).LJJIJIL());
            String strLJJIIZ = C16EO.LJJIIZ(0, this.g);
            if (strLJJIIZ != null) {
                str = strLJJIIZ;
            }
            String str2 = this.h;
            if (str2 == null) {
                str2 = "homepage_hot";
            }
            String str3 = this.o;
            Aweme aweme6 = this.g;
            if (aweme6 == null || (aid = aweme6.getAid()) == null) {
                aid = GeckoXAdapter.INVALID_BUCKET_ID;
            }
            Aweme aweme7 = this.g;
            if (aweme7 != null) {
                l = aweme7.authorUserId;
            }
            C1320800kMl.LJ(str2, str3, aid, String.valueOf(l), strLIZLLL, str, null, AFLambdaS386S0000000_28.get$arr$(70));
        }
    }
}
