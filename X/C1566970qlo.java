package X;

import com.ss.android.ugc.aweme.feed.model.CardStruct;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import kotlin.jvm.JvmStatic;

/* renamed from: X.0qlo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1566970qlo {
    public static final /* synthetic */ int LIZ = 0;

    @JvmStatic
    public static final String LIZIZ(QModel qModel) {
        CardStruct cardStruct;
        if (!(qModel instanceof C1566930qlk)) {
            return null;
        }
        C1566930qlk c1566930qlk = (C1566930qlk) qModel;
        if (!c1566930qlk.c || (cardStruct = c1566930qlk.i.get("5")) == null) {
            return null;
        }
        return cardStruct.getCardUrl();
    }

    @JvmStatic
    public static final boolean LIZ(QModel qModel) {
        CardStruct cardStruct;
        String cardUrl;
        if (!(qModel instanceof C1566930qlk)) {
            return false;
        }
        C1566930qlk c1566930qlk = (C1566930qlk) qModel;
        if (!c1566930qlk.c || (cardStruct = c1566930qlk.i.get("5")) == null || cardStruct.getCardType() != 15 || (cardUrl = cardStruct.getCardUrl()) == null || cardUrl.length() <= 0) {
            return false;
        }
        return true;
    }
}
