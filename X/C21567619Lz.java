package X;

import Y.ACListenerS18S0200000_4;
import android.text.TextUtils;
import android.view.View;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.commercialize.model.AdHintData;
import com.ss.android.ugc.aweme.feed.experiment.FeedDetailAdSetting;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.util.AsyncQuery;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.19Lz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21567619Lz extends FeedKtAsyncPresenter {
    @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter
    public final void LJJJIL(View view, QModel qModel) {
        AwemeRawAd awemeRawAdLIZIZ;
        AdHintData adHintData;
        Intrinsics.checkNotNullParameter(view, "view");
        if (LJJIJLIJ() == null) {
            return;
        }
        AsyncQuery asyncQueryLJIIJ = getQuery().LJIIJ(R.id.ic1);
        String hintText = null;
        getQuery().LJIIJ(R.id.y__res_0x7f0a0441).LJFF(null);
        Aweme awemeLJJIJLIJ = LJJIJLIJ();
        if (awemeLJJIJLIJ != null && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(awemeLJJIJLIJ)) != null && (adHintData = awemeRawAdLIZIZ.getAdHintData()) != null) {
            hintText = adHintData.getHintText();
        }
        C19MK c19mkLIZ = FeedDetailAdSetting.LIZ();
        String str = "";
        if (!TextUtils.isEmpty(c19mkLIZ.LIZIZ())) {
            C0LNA c0lna = C0LN9.LIZ;
            String str2 = this.h;
            c0lna.getClass();
            if (C0LNA.LIZ(str2)) {
                AsyncQuery asyncQueryLJIIJ2 = getQuery().LJIIJ(R.id.ic0);
                String strLIZIZ = c19mkLIZ.LIZIZ();
                if (strLIZIZ != null) {
                    str = strLIZIZ;
                }
                asyncQueryLJIIJ2.LJJIII(str);
                getQuery().LJIIJ(R.id.y__res_0x7f0a0441).LJ(R.color.transparent);
                if (c19mkLIZ.LJ() == 0) {
                    asyncQueryLJIIJ.LJIILIIL(R.drawable.__res_0x7f0813dc);
                    getQuery().LJIIJ(R.id.y__res_0x7f0a0441).LJFF(new ACListenerS18S0200000_4(this, view, 157));
                    return;
                } else {
                    asyncQueryLJIIJ.LJIILIIL(R.drawable.__res_0x7f081437);
                    return;
                }
            }
        }
        AsyncQuery asyncQueryLJIIJ3 = getQuery().LJIIJ(R.id.ic0);
        if (hintText == null) {
            hintText = "";
        }
        asyncQueryLJIIJ3.LJJIII(hintText);
        getQuery().LJIIJ(R.id.ic1).LJIILIIL(R.drawable.__res_0x7f0813dd);
        getQuery().LJIIJ(R.id.y__res_0x7f0a0441).LJ(R.color.__res_0x7f060261);
    }
}
