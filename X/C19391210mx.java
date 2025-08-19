package X;

import android.util.Log;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.privacy.service.IPrivacyService;
import com.ss.android.ugc.aweme.service.PrivacyServiceImpl;
import com.ss.ugc.aweme.RecommendReasonData;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.10mx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19391210mx implements InterfaceC19319810bR {
    public static final C19391210mx LIZ = new C19391210mx();

    @Override // X.InterfaceC19319810bR
    public final void LIZ() {
    }

    @Override // X.InterfaceC19319810bR
    public final boolean LIZIZ(String str) {
        return Intrinsics.areEqual(str, "可能是你朋友");
    }

    public static boolean LJ(RecommendReasonData recommendReasonData) {
        if (!C112O.LIZJ.getDisableContactCheck() && !C19343610fH.LIZIZ.LIZIZ().LIZ()) {
            if (recommendReasonData == null || recommendReasonData.addressBookPermission) {
                return true;
            }
            return false;
        }
        return false;
    }

    public static String LIZJ(String str, RecommendReasonData recommendReasonData) {
        if (LJ(recommendReasonData) && LIZLLL(2, str) && !StringsKt__StringsKt.contains$default((CharSequence) str, (CharSequence) "共同关注", false, 2, (Object) null) && !StringsKt__StringsKt.contains$default((CharSequence) str, (CharSequence) "共同粉丝", false, 2, (Object) null)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("无通讯录权限下发了联系人:defaultReason:");
            sb.append(str);
            CrashlyticsWrapper.log("privacyMap", StringBuilderCache.release(sb));
            IPrivacyService iPrivacyServiceLJJII = PrivacyServiceImpl.LJJII();
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("无通讯录权限下发了联系人:defaultReason:");
            sb2.append(str);
            sb2.append(' ');
            sb2.append(Log.getStackTraceString(new Throwable()));
            iPrivacyServiceLJJII.LJIL(2, 2, StringBuilderCache.release(sb2));
            return "可能是你朋友";
        }
        return str;
    }

    public static boolean LIZLLL(int i, String str) {
        String stringValue;
        if (str == null) {
            return false;
        }
        if (i != 2) {
            if (i != 12) {
                if (i != 13) {
                    return false;
                }
                stringValue = SettingsManager.getInstance().getStringValue("rec_reason_share_filter_regex", "^(打开过你的链接|分享过链接给你)$");
                Intrinsics.checkNotNullExpressionValue(stringValue, "getStringValue(...)");
            } else {
                stringValue = SettingsManager.getInstance().getStringValue("rec_reason_location_filter_regex", "^(附近的人|来自附近的大学)$");
                Intrinsics.checkNotNullExpressionValue(stringValue, "getStringValue(...)");
            }
        } else {
            stringValue = SettingsManager.getInstance().getStringValue("rec_reason_contacts_filter_regex", "^.*(通讯录|联系人).*$");
            Intrinsics.checkNotNullExpressionValue(stringValue, "getStringValue(...)");
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("matchKeywords: this=");
        sb.append(str);
        sb.append(", type=");
        sb.append(i);
        sb.append(", regex=");
        sb.append(stringValue);
        ALog.i("RecUserReasonCompatLog", StringBuilderCache.release(sb));
        if (StringsKt__StringsKt.isBlank(stringValue)) {
            return false;
        }
        return new Regex(stringValue).matches(str);
    }
}
