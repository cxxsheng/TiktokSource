package X;

import android.content.Context;
import android.os.Bundle;
import com.bd.im.model.share.ShareFunctionKey;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.share.ShareActionImpl;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0eEc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1085110eEc extends AbstractC1089880eMJ {
    @Override // X.AbstractC1089880eMJ
    public final Integer LJFF() {
        return Integer.valueOf(R.drawable.__res_0x7f08309f);
    }

    @Override // X.AbstractC1089880eMJ
    public final String LJII() {
        return ShareFunctionKey.AD_DISLIKE.getFunctionKey();
    }

    @Override // X.AbstractC1089880eMJ
    public final Integer LJIIJ() {
        return Integer.valueOf(R.drawable.__res_0x7f082c4b);
    }

    @Override // X.AbstractC1089880eMJ
    public final String LJI() {
        String string = C1740710vI2.LIZJ().getString(R.string.__res_0x7f118083);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    @Override // X.AbstractC1089880eMJ
    public final boolean LIZ() {
        Object obj;
        Bundle extras;
        Aweme awemeLIZ = this.LIZ.LIZ();
        SharePackage sharePackage = this.LIZ.LIZ;
        AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(awemeLIZ);
        if (awemeRawAdLIZIZ == null || !Intrinsics.areEqual(awemeRawAdLIZIZ.getShowAdLabel(), Boolean.TRUE)) {
            return false;
        }
        if (sharePackage != null && (extras = sharePackage.getExtras()) != null) {
            obj = extras.get("enter_from");
        } else {
            obj = null;
        }
        if (!Intrinsics.areEqual(obj, "general_search")) {
            return false;
        }
        return true;
    }

    @Override // X.AbstractC1089880eMJ
    public final boolean LJIIJJI() {
        Serializable serializable;
        Object orDefault;
        String string;
        C1088100eJR c1088100eJR = this.LIZ;
        SharePackage sharePackage = c1088100eJR.LIZ;
        Context context = c1088100eJR.LIZIZ;
        if (sharePackage != null && context != null) {
            Bundle extras = sharePackage.getExtras();
            HashMap map = null;
            if (extras != null) {
                serializable = extras.getSerializable(MiPushMessage.KEY_EXTRA);
            } else {
                serializable = null;
            }
            if (serializable instanceof HashMap) {
                map = (HashMap) serializable;
            }
            String str = "draw_ad";
            if (map != null && (orDefault = map.getOrDefault("tag", "draw_ad")) != null && (string = orDefault.toString()) != null) {
                str = string;
            }
            ShareActionImpl.LJJJLIIL().LJIJJLI(this.LIZ.LIZ(), str).execute(context, sharePackage);
            return true;
        }
        C559630LqQ.LJFF("AdDislikeFunction context or sharePackage is null", false, false, false, 14);
        return false;
    }
}
