package X;

import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.account.model.AccountListenerParam;
import com.ss.android.ugc.aweme.account.service.IAccountService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.ugc.aweme.MetaInfoStruct;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.14vM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes37.dex */
public final class C20462514vM {
    public static String LIZ;
    public static final Set<String> LIZIZ;
    public static final Set<String> LIZJ;

    static {
        AccountProxyService.get().addLoginOrLogoutListener(new IAccountService.ILoginOrLogoutListener() { // from class: X.14vN
            @Override // com.ss.android.ugc.aweme.account.service.IAccountService.ILoginOrLogoutListener
            public final /* synthetic */ AccountListenerParam getListenerParam() {
                return IAccountService.ILoginOrLogoutListener.CC.$default$getListenerParam(this);
            }

            @Override // com.ss.android.ugc.aweme.account.service.IAccountService.ILoginOrLogoutListener
            public final String getListenerTag() {
                return "SocialGsonUtil";
            }

            @Override // com.ss.android.ugc.aweme.account.service.IAccountService.ILoginOrLogoutListener
            public final void onAccountResult(int i, boolean z, int i2, User user) {
                if (z) {
                    if (i == 1 || i == 3 || i == 2) {
                        String str = C20462514vM.LIZ;
                        String curSecUserId = AccountProxyService.userService().getCurSecUserId();
                        Intrinsics.checkNotNullExpressionValue(curSecUserId, "getCurSecUserId(...)");
                        C20462514vM.LIZ = curSecUserId;
                        C20462514vM.LIZIZ.clear();
                        C20462514vM.LIZJ.clear();
                    }
                }
            }
        });
        String curSecUserId = AccountProxyService.userService().getCurSecUserId();
        Intrinsics.checkNotNullExpressionValue(curSecUserId, "getCurSecUserId(...)");
        LIZ = curSecUserId;
        LIZIZ = new LinkedHashSet();
        LIZJ = new LinkedHashSet();
    }

    public static boolean LIZ(Aweme aweme, InterfaceC20462714vO interfaceC20462714vO) {
        String str;
        String str2;
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        MetaInfoStruct metaInfoStruct = aweme.metaInfo;
        if (metaInfoStruct != null && (str = metaInfoStruct.secUid) != null && str.length() != 0) {
            MetaInfoStruct metaInfoStruct2 = aweme.metaInfo;
            if (metaInfoStruct2 != null) {
                str2 = metaInfoStruct2.secUid;
            } else {
                str2 = null;
            }
            if (Intrinsics.areEqual(str2, LIZ)) {
                return true;
            }
            if (interfaceC20462714vO != null) {
                interfaceC20462714vO.LIZ();
            }
            return false;
        }
        if (interfaceC20462714vO != null) {
            interfaceC20462714vO.onEmpty();
        }
        return true;
    }
}
