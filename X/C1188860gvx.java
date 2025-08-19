package X;

import Y.AContinuationS189S0300000_26;
import Y.AObjectS164S0100000_26;
import android.util.TypedValue;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.xbridge.model.idl.CompletionBlock;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock;
import com.bytedance.timon.scenecontext.SceneContextTracker;
import com.google.gson.JsonParseException;
import com.ss.android.ugc.aweme.base.api.exceptions.local.JSONParseException;
import com.ss.android.ugc.aweme.base.api.exceptions.server.ApiServerException;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.PageConfig;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.net.SearchRequestTrigger;
import com.ss.android.ugc.aweme.location.SimpleLocationHelper;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.ugc.android.cachalot.api.ICachalotCard;
import com.ss.ugc.android.cachalot.core.model.FeedModel;
import com.ss.ugc.android.cachalot.core.model.FeedStructModel;
import com.ss.ugc.android.cachalot.core.model.FlatFeedModelToListHelper$makeNodeEditTransaction$1;
import com.ss.ugc.android.cachalot.core.model.TreeEditApi;
import com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import org.greenrobot.eventbus.Subscribe;

/* renamed from: X.0gvx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1188860gvx extends BaseModule {
    public final C1188870gvy d = new C1188870gvy();
    public C0Z12 e;
    public InterfaceC891850Ys0<FeedModel> f;
    public C0Z4H<C898510Z6o> g;
    public int h;

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule, X.C0ZHJ
    public final void onPause() {
        boolean zPush = SceneContextTracker.push(this, "onPause", "business");
        super.onPause();
        SceneContextTracker.pop(zPush);
        EventBusWrapper.unregister(this);
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule, X.C0ZHJ
    public final void onResume() {
        boolean zPush = SceneContextTracker.push(this, "onResume", "business");
        super.onResume();
        SceneContextTracker.pop(zPush);
        EventBusWrapper.register(this);
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule, com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule
    public final void LLLLLLLZIL(C0ZHL moduleContext) {
        C0Z4H<C898510Z6o> c0z4h;
        Object next;
        Object next2;
        int iIntValue;
        Integer paddingBottom;
        Intrinsics.checkNotNullParameter(moduleContext, "moduleContext");
        Iterator<T> it = moduleContext.LIZLLL.LIZIZ().iterator();
        while (true) {
            c0z4h = null;
            if (it.hasNext()) {
                next = it.next();
                if (next instanceof C0Z12) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        if (!(next instanceof C0Z12)) {
            next = null;
        }
        this.e = (C0Z12) next;
        Iterator<T> it2 = moduleContext.LIZLLL.LIZIZ().iterator();
        while (true) {
            if (it2.hasNext()) {
                next2 = it2.next();
                if (next2 instanceof InterfaceC891850Ys0) {
                    break;
                }
            } else {
                next2 = null;
                break;
            }
        }
        if (!(next2 instanceof InterfaceC891850Ys0)) {
            next2 = null;
        }
        this.f = (InterfaceC891850Ys0) next2;
        IModule iModuleLIZ = moduleContext.LIZLLL.LIZ("network");
        if (iModuleLIZ instanceof C0Z4H) {
            c0z4h = (C0Z4H) iModuleLIZ;
        }
        this.g = c0z4h;
        InterfaceC891850Ys0<FeedModel> interfaceC891850Ys0 = this.f;
        if (interfaceC891850Ys0 != null && (paddingBottom = interfaceC891850Ys0.getPaddingBottom()) != null) {
            iIntValue = paddingBottom.intValue();
        } else {
            iIntValue = 0;
        }
        this.h = iIntValue;
        C0Z4H<C898510Z6o> c0z4h2 = this.g;
        if (c0z4h2 != null) {
            c0z4h2.LJJIIZI(moduleContext.LIZIZ, new AObjectS164S0100000_26(this, 223));
        }
    }

    @Subscribe
    public final void onJsbEvent(C1188880gvz event) throws Exception {
        int i;
        C0Z2H c0z2h;
        Intrinsics.checkNotNullParameter(event, "event");
        C1188870gvy c1188870gvy = this.d;
        C0ZHL c0zhlB0 = B0();
        c1188870gvy.getClass();
        if (c0zhlB0 != null) {
            String str = event.LIZ;
            PageConfig pageConfig = c0zhlB0.LJ;
            String str2 = null;
            if ((pageConfig instanceof C0Z2H) && (c0z2h = (C0Z2H) pageConfig) != null) {
                str2 = c0z2h.LIZLLL;
            }
            if (!C1020003s3.LIZ(str, str2)) {
                CompletionBlock.DefaultImpls.onFailure$default(event.LJFF, -1, null, null, 6, null);
                return;
            }
            String path = event.LIZIZ;
            Map<String, String> linkedHashMap = event.LJ;
            if (linkedHashMap == null) {
                linkedHashMap = new LinkedHashMap<>();
            }
            if (SimpleLocationHelper.Companion.isLocationEnabled()) {
                i = 1;
            } else {
                i = 2;
            }
            linkedHashMap.put("location_access", String.valueOf(i));
            Intrinsics.checkNotNullParameter(path, "path");
            try {
                Task<C898510Z6o> taskBuildTask = c1188870gvy.LIZ.buildTask(path, linkedHashMap);
                if (taskBuildTask == null) {
                    return;
                }
                taskBuildTask.continueWith(new AContinuationS189S0300000_26(event, c1188870gvy, c0zhlB0, 7), Task.UI_THREAD_EXECUTOR);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.ui.fee1.mod1.str14.ope87", "buta", "java/lang/Exception", ProfileManager.VERSION);
                Throwable cause = e.getCause();
                if (!(cause instanceof ApiServerException)) {
                    if (cause instanceof JsonParseException) {
                        throw new JSONParseException(cause);
                    }
                    throw e;
                }
                throw cause;
            }
        }
    }

    @Subscribe
    public final void removeAllCardBehindTargetAnchor(C1188890gw0 event) {
        String str;
        Object next;
        int bottom;
        FeedStructModel feedStructModelM1036getParent;
        CopyOnWriteArrayList<FeedStructModel> children;
        int iIndexOf;
        Object next2;
        InterfaceC896970Z0q interfaceC896970Z0qA0;
        TreeEditApi treeEditApiLLZZ;
        FlatFeedModelToListHelper$makeNodeEditTransaction$1 flatFeedModelToListHelper$makeNodeEditTransaction$1LIZ;
        ICachalotCard iCachalotCardLLZLLIL;
        C0Z2H c0z2h;
        Intrinsics.checkNotNullParameter(event, "event");
        C1188870gvy c1188870gvy = this.d;
        C0ZHL c0zhlB0 = B0();
        c1188870gvy.getClass();
        if (c0zhlB0 != null) {
            String str2 = event.LIZ;
            PageConfig pageConfig = c0zhlB0.LJ;
            Object obj = null;
            if ((pageConfig instanceof C0Z2H) && (c0z2h = (C0Z2H) pageConfig) != null) {
                str = c0z2h.LIZLLL;
            } else {
                str = null;
            }
            if (!C1020003s3.LIZ(str2, str)) {
                CompletionBlock.DefaultImpls.onFailure$default(event.LJ, -1, null, null, 6, null);
            } else {
                String str3 = event.LIZIZ;
                if (str3 != null) {
                    FeedStructModel feedStructModelLIZIZ = C1188870gvy.LIZIZ(c0zhlB0, str3);
                    Iterator<T> it = c0zhlB0.LIZLLL.LIZIZ().iterator();
                    while (true) {
                        if (it.hasNext()) {
                            next = it.next();
                            if (next instanceof InterfaceC891850Ys0) {
                                break;
                            }
                        } else {
                            next = null;
                            break;
                        }
                    }
                    if (!(next instanceof InterfaceC891850Ys0)) {
                        next = null;
                    }
                    InterfaceC891850Ys0 interfaceC891850Ys0 = (InterfaceC891850Ys0) next;
                    if (feedStructModelLIZIZ != null) {
                        if (interfaceC891850Ys0 != null) {
                            iCachalotCardLLZLLIL = interfaceC891850Ys0.LLZLLIL(feedStructModelLIZIZ);
                        } else {
                            iCachalotCardLLZLLIL = null;
                        }
                        Intrinsics.checkNotNull(iCachalotCardLLZLLIL, "null cannot be cast to non-null type com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard<*>");
                        bottom = (interfaceC891850Ys0.LJJIJL().getBottom() - ((CachalotCard) iCachalotCardLLZLLIL).getView().getBottom()) - MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 5, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                    } else {
                        bottom = 0;
                    }
                    c1188870gvy.LIZIZ = true;
                    if (feedStructModelLIZIZ != null && (feedStructModelM1036getParent = feedStructModelLIZIZ.m1036getParent()) != null && (children = feedStructModelM1036getParent.getChildren()) != null && (iIndexOf = children.indexOf(feedStructModelLIZIZ)) >= 0 && iIndexOf < children.size()) {
                        List<FeedStructModel> listSubList = children.subList(iIndexOf, children.size());
                        Intrinsics.checkNotNullExpressionValue(listSubList, "subList(...)");
                        C874120YAt c874120YAt = c0zhlB0.LIZLLL;
                        if (c874120YAt != null) {
                            Iterator<T> it2 = c874120YAt.LIZIZ().iterator();
                            while (true) {
                                if (it2.hasNext()) {
                                    next2 = it2.next();
                                    if (next2 instanceof InterfaceC891850Ys0) {
                                        break;
                                    }
                                } else {
                                    next2 = null;
                                    break;
                                }
                            }
                            if (next2 instanceof InterfaceC891850Ys0) {
                                obj = next2;
                            }
                            InterfaceC891850Ys0 interfaceC891850Ys02 = (InterfaceC891850Ys0) obj;
                            if (interfaceC891850Ys02 != null && (interfaceC896970Z0qA0 = interfaceC891850Ys02.a0()) != null && (treeEditApiLLZZ = interfaceC896970Z0qA0.LLZZ()) != null && (flatFeedModelToListHelper$makeNodeEditTransaction$1LIZ = treeEditApiLLZZ.LIZ(feedStructModelLIZIZ)) != null) {
                                flatFeedModelToListHelper$makeNodeEditTransaction$1LIZ.LJII(listSubList);
                            }
                        }
                    }
                    if (interfaceC891850Ys0 != null) {
                        interfaceC891850Ys0.LLZL(bottom);
                    }
                }
            }
        }
        HashMap<String, Object> map = event.LIZJ;
        if (map == null) {
            map = new HashMap<>();
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry<String, Object> entry : map.entrySet()) {
            Object value = entry.getValue();
            if (value instanceof String) {
                String key = entry.getKey();
                Object value2 = entry.getValue();
                Intrinsics.checkNotNull(value2, "null cannot be cast to non-null type kotlin.String");
                linkedHashMap.put(key, value2);
            } else if (value instanceof Integer) {
                linkedHashMap.put(entry.getKey(), entry.getValue().toString());
            } else if (value instanceof Boolean) {
                linkedHashMap.put(entry.getKey(), entry.getValue().toString());
            }
        }
        map.put("is_expand_loadmore", Boolean.TRUE);
        if (event.LIZLLL != 0) {
            C0Z12 c0z12 = this.e;
            if (c0z12 != null) {
                C1172030gUo c1172030gUo = new C1172030gUo(SearchRequestTrigger.EXPAND_LOAD_MORE);
                c1172030gUo.LJJIFFI = linkedHashMap;
                c0z12.LJLJLLL(map, c1172030gUo.LIZIZ());
                return;
            }
            return;
        }
        InterfaceC891850Ys0<FeedModel> interfaceC891850Ys03 = this.f;
        if (interfaceC891850Ys03 == null) {
            return;
        }
        interfaceC891850Ys03.LJJJJL();
    }
}
