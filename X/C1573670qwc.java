package X;

import android.content.Context;
import com.ss.android.ugc.aweme.commercialize.depend.AdCardDependManager;
import com.ss.android.ugc.aweme.commercialize.log.AdLogService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0qwc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1573670qwc {
    public static void LIZ(Context context, Aweme aweme, C1573630qwY params) {
        String string;
        String logExtra;
        Long groupId;
        String string2;
        Long creativeId;
        Intrinsics.checkNotNullParameter(params, "params");
        if (context == null || aweme == null) {
            return;
        }
        int i = params.LIZ;
        String str = "compliance";
        if (i != 1) {
            if (i == 2) {
                AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme);
                String str2 = "";
                if (awemeRawAdLIZIZ == null || (creativeId = awemeRawAdLIZIZ.getCreativeId()) == null || (string = creativeId.toString()) == null) {
                    string = "";
                }
                AwemeRawAd awemeRawAdLIZIZ2 = AwemeRawAdExtensions.LIZIZ(aweme);
                if (awemeRawAdLIZIZ2 == null || (logExtra = awemeRawAdLIZIZ2.getLogExtra()) == null) {
                    logExtra = "";
                }
                AwemeRawAd awemeRawAdLIZIZ3 = AwemeRawAdExtensions.LIZIZ(aweme);
                if (awemeRawAdLIZIZ3 != null && (groupId = awemeRawAdLIZIZ3.getGroupId()) != null && (string2 = groupId.toString()) != null) {
                    str2 = string2;
                }
                C19818112Zc c19818112ZcLIZ = AdLogService.LJI().LIZ("draw_ad", "otherclick", string, logExtra, str2, null);
                c19818112ZcLIZ.LIZLLL("compliance", "refer");
                c19818112ZcLIZ.LJIIIZ();
                return;
            }
            return;
        }
        int i2 = params.LIZIZ;
        if (i2 == 2) {
            int i3 = params.LIZJ;
            if (i3 != 1) {
                if (i3 == 2) {
                    str = "button";
                } else {
                    return;
                }
            }
            AnonymousClass1939 anonymousClass1939LIZ = AdCardDependManager.LIZIZ.LIZ();
            if (anonymousClass1939LIZ != null) {
                anonymousClass1939LIZ.LJIIZILJ(context, aweme, str);
            }
        } else if (i2 == 79) {
            int i4 = params.LIZJ;
            if (i4 != 1) {
                if (i4 == 2) {
                    str = "button";
                } else {
                    return;
                }
            }
            AnonymousClass1939 anonymousClass1939LIZ2 = AdCardDependManager.LIZIZ.LIZ();
            if (anonymousClass1939LIZ2 != null) {
                anonymousClass1939LIZ2.LJIJJ(context, aweme, str);
            }
        }
        AnonymousClass1939 anonymousClass1939LIZ3 = AdCardDependManager.LIZIZ.LIZ();
        if (anonymousClass1939LIZ3 == null) {
            return;
        }
        anonymousClass1939LIZ3.LJIIL(context, aweme, params.LIZIZ);
    }
}
