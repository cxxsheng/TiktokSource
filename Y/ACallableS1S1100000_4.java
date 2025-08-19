package Y;

import X.InterfaceC537170KvI;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.ss.android.ugc.aweme.account.business.phone.passwordlogin.ChooseResetPasswordFragment;
import com.ss.android.ugc.aweme.account.business.subaccount.ChooseSubAccountFragment;
import com.ss.android.ugc.aweme.c2recommend.service.C2FeedPreloadCacheService;
import com.ss.android.ugc.aweme.c2recommend.service.C2FeedPreloadCacheService$preload$1$1;
import java.util.concurrent.Callable;
import kotlin.Unit;
import kotlinx.coroutines.BuildersKt__BuildersKt;

/* loaded from: classes45.dex */
public class ACallableS1S1100000_4 implements Callable {
    public final int $t;
    public Object l1;
    public String s0;

    @Override // java.util.concurrent.Callable
    public final Object call() {
        switch (this.$t) {
            case 0:
                return call$0(this);
            case 1:
                return call$1(this);
            case 2:
                return call$2(this);
            case 3:
                return call$3(this);
            case 4:
                return call$4(this);
            default:
                return null;
        }
    }

    public static final Object call$3(ACallableS1S1100000_4 aCallableS1S1100000_4) {
        ((InterfaceC537170KvI) aCallableS1S1100000_4.l1).onFailed(0, aCallableS1S1100000_4.s0);
        return Unit.INSTANCE;
    }

    public static final Object call$0(ACallableS1S1100000_4 aCallableS1S1100000_4) {
        DmtToast.makeNegativeToast(((ChooseResetPasswordFragment) aCallableS1S1100000_4.l1).getContext(), aCallableS1S1100000_4.s0).show();
        return Unit.INSTANCE;
    }

    public static final Object call$1(ACallableS1S1100000_4 aCallableS1S1100000_4) {
        DmtToast.makeNegativeToast(((ChooseSubAccountFragment) aCallableS1S1100000_4.l1).getContext(), aCallableS1S1100000_4.s0).show();
        return Unit.INSTANCE;
    }

    public static final Object call$2(ACallableS1S1100000_4 aCallableS1S1100000_4) {
        ((C2FeedPreloadCacheService) aCallableS1S1100000_4.l1).getClass();
        return BuildersKt__BuildersKt.runBlocking$default(null, new C2FeedPreloadCacheService$preload$1$1(aCallableS1S1100000_4.s0, false, (C2FeedPreloadCacheService) aCallableS1S1100000_4.l1, null), 1, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00c3  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object call$4(Y.ACallableS1S1100000_4 r12) {
        /*
            X.0FF8 r2 = new X.0FF8
            r2.<init>()
            com.ss.android.ugc.aweme.im.sdk.core.UserRequestParam$Scene r0 = com.ss.android.ugc.aweme.im.sdk.core.UserRequestParam.Scene.NET
            r2.LIZIZ(r0)
            java.lang.String r0 = "group-sessionInfo"
            com.ss.android.ugc.aweme.im.sdk.core.UserRequestParam r1 = r2.LIZ
            r1.LJ = r0
            java.lang.String r0 = r12.s0
            r1.LIZ = r0
            java.lang.Object r0 = r12.l1
            com.ss.android.ugc.aweme.im.sdk.chat.GroupSessionInfo r0 = (com.ss.android.ugc.aweme.im.sdk.chat.GroupSessionInfo) r0
            java.lang.String r1 = r0.getGroupOwnerSecId()
            com.ss.android.ugc.aweme.im.sdk.core.UserRequestParam r0 = r2.LIZ
            r0.LIZIZ = r1
            com.ss.android.ugc.aweme.im.service.model.IMUser r2 = com.ss.android.ugc.aweme.im.sdk.core.IMUserRepository.LJJ(r0)
            com.ss.android.ugc.aweme.im.service.model.IMUser$Companion r1 = com.ss.android.ugc.aweme.im.service.model.IMUser.Companion
            r8 = 0
            if (r2 == 0) goto Lc8
            java.lang.String r0 = r2.getUid()
        L2d:
            r1.getClass()
            boolean r0 = com.ss.android.ugc.aweme.im.service.model.IMUser.Companion.LIZIZ(r0)
            r5 = 0
            if (r0 != 0) goto L9b
            if (r2 == 0) goto Lc5
            java.util.List r0 = r2.getRoleIds()
        L3d:
            r4 = 1
            if (r0 == 0) goto Lc3
            boolean r0 = r0.isEmpty()
            if (r0 != 0) goto Lc3
            if (r2 == 0) goto Lc1
            java.util.List r0 = r2.getRoleIds()
            if (r0 == 0) goto Lc1
            java.util.List r1 = kotlin.collections.CollectionsKt.sorted(r0)
        L52:
            java.lang.Object r0 = r12.l1
            com.ss.android.ugc.aweme.im.sdk.chat.GroupSessionInfo r0 = (com.ss.android.ugc.aweme.im.sdk.chat.GroupSessionInfo) r0
            androidx.lifecycle.MutableLiveData r0 = r0.getGroupOwner()
            java.lang.Object r0 = r0.getValue()
            com.ss.android.ugc.aweme.im.service.model.IMUser r0 = (com.ss.android.ugc.aweme.im.service.model.IMUser) r0
            if (r0 == 0) goto Lbf
            java.util.List r0 = r0.getRoleIds()
            if (r0 == 0) goto Lbf
            java.util.List r0 = kotlin.collections.CollectionsKt.sorted(r0)
        L6c:
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 != 0) goto Lc3
            r6 = 1
        L73:
            java.lang.String r3 = r12.s0
            java.lang.Object r1 = r12.l1
            com.ss.android.ugc.aweme.im.sdk.chat.GroupSessionInfo r1 = (com.ss.android.ugc.aweme.im.sdk.chat.GroupSessionInfo) r1
            com.ss.android.ugc.aweme.im.sdk.imcontacts.IMContactAdaptDataLayer r0 = com.ss.android.ugc.aweme.im.sdk.imcontacts.IMContactAdaptDataLayer.LIZ
            r0.getClass()
            boolean r0 = com.ss.android.ugc.aweme.im.sdk.imcontacts.IMContactAdaptDataLayer.LJIIJ()
            if (r0 != 0) goto La5
            if (r2 == 0) goto L9a
            com.ss.android.ugc.aweme.im.service.model.IMUser[] r0 = new com.ss.android.ugc.aweme.im.service.model.IMUser[r4]
            r0[r5] = r2
            java.util.List r5 = kotlin.collections.CollectionsKt.mutableListOf(r0)
            java.lang.String r4 = "group-sessionInfo"
            java.lang.String r3 = X.C0FQE.LIZ()
            java.lang.String r1 = "profile_scene"
            r0 = 0
            com.ss.android.ugc.aweme.im.sdk.core.IMUserRepository.LJJJJIZL(r4, r3, r1, r0, r5)
        L9a:
            r5 = r6
        L9b:
            kotlin.Pair r1 = new kotlin.Pair
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r5)
            r1.<init>(r2, r0)
            return r1
        La5:
            boolean r0 = com.ss.android.ugc.aweme.im.sdk.imcontacts.IMContactAdaptDataLayer.LJIIIIZZ()
            if (r0 == 0) goto L9a
            kotlinx.coroutines.CoroutineDispatcher r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO()
            kotlinx.coroutines.CoroutineScope r7 = kotlinx.coroutines.CoroutineScopeKt.CoroutineScope(r0)
            com.ss.android.ugc.aweme.im.sdk.chat.GroupSessionInfo$updateGroupOwnerOther$1$sub$1$1$1 r10 = new com.ss.android.ugc.aweme.im.sdk.chat.GroupSessionInfo$updateGroupOwnerOther$1$sub$1$1$1
            r10.<init>(r3, r1, r8)
            r11 = 3
            r9 = r8
            r12 = r8
            kotlinx.coroutines.BuildersKt.launch$default(r7, r8, r9, r10, r11, r12)
            goto L9a
        Lbf:
            r0 = r8
            goto L6c
        Lc1:
            r1 = r8
            goto L52
        Lc3:
            r6 = 0
            goto L73
        Lc5:
            r0 = r8
            goto L3d
        Lc8:
            r0 = r8
            goto L2d
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.ACallableS1S1100000_4.call$4(Y.ACallableS1S1100000_4):java.lang.Object");
    }

    public ACallableS1S1100000_4(Object obj, String str, int i) {
        this.$t = i;
        this.l1 = obj;
        this.s0 = str;
    }
}
