package X;

import Y.AObjectS159S0100000_21;
import androidx.fragment.app.Fragment;
import com.bytedance.timon.scenecontext.SceneContextTracker;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.discover.model.globaldoodle.GlobalDoodleConfig;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.BusinessConfig;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.net.SearchRequestTrigger;
import com.ss.android.ugc.aweme.search.model.SearchResultParam;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.HashMap;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0YZ7, reason: invalid class name */
/* loaded from: classes15.dex */
public final class C0YZ7 extends BaseModule {
    public AbstractC887860YlZ<Object> d;
    public C0Z4H<C898510Z6o> e;
    public C0Z12 f;
    public boolean g;

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule, X.C0ZHJ
    public final void onResume() {
        Fragment fragment;
        boolean zPush = SceneContextTracker.push(this, "onResume", "business");
        super.onResume();
        SceneContextTracker.pop(zPush);
        C0ZHL c0zhlB0 = B0();
        if (c0zhlB0 != null && (fragment = c0zhlB0.LIZIZ) != null && fragment.getUserVisibleHint()) {
            J0(false);
        }
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule, X.C0ZHJ
    public final void setUserVisibleHint(boolean z) {
        boolean zPush = SceneContextTracker.push(this, "setUserVisibleHint", "business");
        super.setUserVisibleHint(z);
        SceneContextTracker.pop(zPush);
        if (z) {
            J0(true);
        }
    }

    public static boolean I0(C898510Z6o c898510Z6o) {
        JsonObject asJsonObject;
        JsonElement jsonElement;
        if (c898510Z6o != null) {
            BusinessConfig businessConfig = c898510Z6o.c;
            if (businessConfig != null) {
                GlobalDoodleConfig globalDoodleConfig = businessConfig.getGlobalDoodleConfig();
                if (globalDoodleConfig != null) {
                    return globalDoodleConfig.needRefreshWhenLoginStateChanged;
                }
                if (c898510Z6o == null) {
                    return false;
                }
            }
            JsonObject businessConfigJson = c898510Z6o.getBusinessConfigJson();
            if (businessConfigJson != null && (asJsonObject = businessConfigJson.getAsJsonObject(MiPushMessage.KEY_EXTRA)) != null && (jsonElement = asJsonObject.get("login_need_refresh")) != null) {
                return jsonElement.getAsBoolean();
            }
            return false;
        }
        return false;
    }

    public final void J0(boolean z) {
        Fragment fragment;
        SearchResultParam searchResultParamCopy;
        SearchResultParam searchResultParam;
        if (AccountProxyService.userService().isLogin() && this.g) {
            C0ZHL c0zhlB0 = B0();
            Fragment fragment2 = null;
            if (c0zhlB0 != null) {
                fragment = c0zhlB0.LIZIZ;
            } else {
                fragment = null;
            }
            C0Z14 c0z14LIZ = C0YSH.LIZ(fragment);
            if (c0z14LIZ != null && (searchResultParam = c0z14LIZ.a) != null) {
                searchResultParamCopy = searchResultParam.copy();
            } else {
                searchResultParamCopy = null;
            }
            if (!z) {
                if (searchResultParamCopy != null) {
                    searchResultParamCopy.setSearchFrom("login_update");
                }
            } else if (searchResultParamCopy != null) {
                searchResultParamCopy.setSearchFrom("switch_tab");
            }
            C0ZHL c0zhlB02 = B0();
            if (c0zhlB02 != null) {
                fragment2 = c0zhlB02.LIZIZ;
            }
            C0Z14 c0z14LIZ2 = C0YSH.LIZ(fragment2);
            if (c0z14LIZ2 != null) {
                c0z14LIZ2.a = searchResultParamCopy;
            }
            C0Z4H<C898510Z6o> c0z4h = this.e;
            if (c0z4h != null) {
                c0z4h.LJJLIIIJL(new C1172030gUo(SearchRequestTrigger.LOGIN_STATUS_CHANGE).LIZIZ(), new HashMap());
            }
            this.g = false;
        }
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule, com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule
    public final void LLLLLLLZIL(C0ZHL moduleContext) {
        Object obj;
        Object next;
        Object next2;
        Object next3;
        Object next4;
        Intrinsics.checkNotNullParameter(moduleContext, "moduleContext");
        super.LLLLLLLZIL(moduleContext);
        Iterator<T> it = moduleContext.LIZLLL.LIZIZ().iterator();
        while (true) {
            obj = null;
            if (it.hasNext()) {
                next = it.next();
                if (next == null || (next instanceof AbstractC887860YlZ)) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        if (!(next instanceof AbstractC887860YlZ)) {
            next = null;
        }
        this.d = (AbstractC887860YlZ) next;
        Iterator<T> it2 = moduleContext.LIZLLL.LIZIZ().iterator();
        while (true) {
            if (it2.hasNext()) {
                next2 = it2.next();
                if (next2 instanceof C0Z12) {
                    break;
                }
            } else {
                next2 = null;
                break;
            }
        }
        if (!(next2 instanceof C0Z12)) {
            next2 = null;
        }
        this.f = (C0Z12) next2;
        Iterator<T> it3 = moduleContext.LIZLLL.LIZIZ().iterator();
        while (true) {
            if (it3.hasNext()) {
                next3 = it3.next();
                if (next3 == null || (next3 instanceof C0Z4H)) {
                    break;
                }
            } else {
                next3 = null;
                break;
            }
        }
        if (!(next3 instanceof C0Z4H)) {
            next3 = null;
        }
        this.e = (C0Z4H) next3;
        Iterator<T> it4 = moduleContext.LIZLLL.LIZIZ().iterator();
        while (true) {
            if (it4.hasNext()) {
                next4 = it4.next();
                if (next4 instanceof InterfaceC891850Ys0) {
                    break;
                }
            } else {
                next4 = null;
                break;
            }
        }
        if (next4 instanceof InterfaceC891850Ys0) {
            obj = next4;
        }
        Intrinsics.checkNotNull((InterfaceC891850Ys0) obj, "null cannot be cast to non-null type com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.CachalotFeedViewModule");
        C0Z4H<C898510Z6o> c0z4h = this.e;
        if (c0z4h != null) {
            c0z4h.LJJIIZI(moduleContext.LIZIZ, new AObjectS159S0100000_21(this, 367));
        }
    }
}
