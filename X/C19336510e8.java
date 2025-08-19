package X;

import androidx.lifecycle.Lifecycle;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.account.model.AccountListenerParam;
import com.ss.android.ugc.aweme.account.service.IAccountService;
import com.ss.android.ugc.aweme.bigcard.RecUserBigCardData;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.RelationLog;
import com.xiaomi.push.BuildConfig;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.10e8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19336510e8 {
    public static final C19336510e8 LIZ = new C19336510e8();
    public static final ConcurrentHashMap<String, RecUserBigCardData> LIZIZ;

    static {
        AccountProxyService.get().addLoginOrLogoutListener(new IAccountService.ILoginOrLogoutListener() { // from class: X.10e9
            @Override // com.ss.android.ugc.aweme.account.service.IAccountService.ILoginOrLogoutListener
            public final /* synthetic */ AccountListenerParam getListenerParam() {
                return IAccountService.ILoginOrLogoutListener.CC.$default$getListenerParam(this);
            }

            @Override // com.ss.android.ugc.aweme.account.service.IAccountService.ILoginOrLogoutListener
            public final String getListenerTag() {
                return "RecUserBigCardServerDistributeManager";
            }

            @Override // com.ss.android.ugc.aweme.account.service.IAccountService.ILoginOrLogoutListener
            public final void onAccountResult(int i, boolean z, int i2, User user) {
                if (i != 2 && i != 3) {
                    return;
                }
                C19336510e8.LIZ.LIZIZ();
            }
        });
        LIZIZ = new ConcurrentHashMap<>();
    }

    public final void LIZIZ() {
        RelationLog.i("RecUserBigCardServerDistributeManager", "releaseAll");
        Set<String> setKeySet = LIZIZ.keySet();
        Intrinsics.checkNotNullExpressionValue(setKeySet, "<get-keys>(...)");
        Iterator<T> it = setKeySet.iterator();
        while (it.hasNext()) {
            LIZ.LIZ((String) it.next());
        }
    }

    public final void LIZ(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("release: awemeUniqueKey=");
        sb.append(str);
        RelationLog.i("RecUserBigCardServerDistributeManager", StringBuilderCache.release(sb));
        if (str == null) {
            return;
        }
        ConcurrentHashMap<String, RecUserBigCardData> concurrentHashMap = LIZIZ;
        RecUserBigCardData recUserBigCardData = concurrentHashMap.get(str);
        if (recUserBigCardData != null) {
            recUserBigCardData.LJ(BuildConfig.BUILD_TYPE);
            recUserBigCardData.h.dispose();
            recUserBigCardData.i.handleLifecycleEvent(Lifecycle.Event.ON_DESTROY);
            EventBusWrapper.unregister(recUserBigCardData);
        }
        concurrentHashMap.remove(str);
    }
}
