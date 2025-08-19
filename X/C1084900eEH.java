package X;

import android.content.Context;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.im.IMProxy;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.im.service.service.IExternalContactService;
import com.ss.android.ugc.aweme.im.service.service.IImContactService;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.share.api.abtest.IMShareContactListRefactorExp;
import com.ss.android.ugc.aweme.im.share.api.data.source.SharePanelScene;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Pair;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.ALambdaS908S0100000_24;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0eEH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1084900eEH implements ByteXGenericLifecycleObserver {
    public static final C1084900eEH a = new C1084900eEH();
    public static Map<Context, CopyOnWriteArrayList<C1084920eEJ>> b;
    public static Map<Context, CopyOnWriteArrayList<C1084920eEJ>> c;
    public static volatile C1084920eEJ d;
    public static Pair<String, ? extends List<IMContact>> e;
    public static Pair<String, ? extends List<? extends IMContact>> f;
    public static int g;
    public static int h;

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_DESTROY) {
            onDestroy();
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public final void onDestroy() {
        d = null;
        Map<Context, CopyOnWriteArrayList<C1084920eEJ>> map = c;
        if (map != null) {
            ((LinkedHashMap) map).clear();
        }
        Map<Context, CopyOnWriteArrayList<C1084920eEJ>> map2 = b;
        if (map2 != null) {
            ((LinkedHashMap) map2).clear();
        }
    }

    @JvmStatic
    public static final void LIZ(final Aweme aweme, String enterFrom, String str, List list) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        if (AccountProxyService.userService().isLogin() && aweme != null && aweme.getShareUniqueId() != null) {
            if (IMShareContactListRefactorExp.LIZIZ(str)) {
                C1846690y2y c1846690y2y = C1846690y2y.LIZIZ;
                if (list == null) {
                    list = CollectionsKt__CollectionsKt.emptyList();
                }
                c1846690y2y.addExternalDataSource(CollectionsKt__CollectionsJVMKt.listOf(new C391060FEv(list)));
                if (str == null) {
                    str = "";
                }
                c1846690y2y.LJIILJJIL(str, new ALambdaS908S0100000_24(aweme, 644));
                return;
            }
            IExternalContactService contactService = IMProxy.get().getContactService();
            C1082710eAk c1082710eAk = new C1082710eAk();
            c1082710eAk.LJIIIIZZ = aweme;
            c1082710eAk.LJIIIZ = enterFrom;
            c1082710eAk.LJIIJ = list;
            c1082710eAk.LIZ = IMProxy.get().getShareService().LLFFF(SharePanelScene.FEED_SHARE_PANEL.getScene());
            contactService.LJJJZ(c1082710eAk, new IImContactService.ILoadCallback() { // from class: X.0eEI
                @Override // com.ss.android.ugc.aweme.im.service.service.IImContactService.ILoadCallback
                public final void onLoadError(Throwable t2) {
                    Intrinsics.checkNotNullParameter(t2, "t");
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("preloadShareContacts t=");
                    sb.append(t2.getMessage());
                    IMLog.i(StringBuilderCache.release(sb));
                }

                @Override // com.ss.android.ugc.aweme.im.service.service.IImContactService.ILoadCallback
                public final void onLoadSuccess(List<IMContact> list2) {
                    Intrinsics.checkNotNullParameter(list2, "list");
                    String shareUniqueId = aweme.getShareUniqueId();
                    if (shareUniqueId != null) {
                        C1084900eEH.e = new Pair<>(shareUniqueId, list2);
                    }
                }
            });
        }
    }
}
