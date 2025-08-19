package X;

import com.bytedance.ug.sdk.luckydog.api.LuckyDogSDK;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import java.util.concurrent.CopyOnWriteArrayList;

/* renamed from: X.154V, reason: invalid class name */
/* loaded from: classes37.dex */
public final class C154V {
    public static final CopyOnWriteArrayList<InterfaceC2248871CtO> LIZ;

    static {
        LuckyDogSDK.setUserId(AccountProxyService.userService().getCurUserId(), AccountProxyService.userService().getCurSecUserId());
        LIZ = new CopyOnWriteArrayList<>();
    }
}
