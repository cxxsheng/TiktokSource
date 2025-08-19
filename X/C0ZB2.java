package X;

import Y.AObjectS77S0200000_21;
import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.discover.absettings.SearchAmbientRefactorAB;
import com.ss.android.ugc.aweme.discover.model.QueryCorrectInfo;
import com.ss.android.ugc.aweme.discover.model.globaldoodle.SearchBackgroundConfig;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.BusinessConfig;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.experiment.CorrectViewAppbarFix;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.PageConfig;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.net.RequestType;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.net.ResponseType;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.net.SearchRequestTrigger;
import com.ss.android.ugc.aweme.framework.tab.TabFeedModel;
import com.ss.android.ugc.aweme.helper.ambient.ScrollHeadBgHelper;
import com.ss.android.ugc.aweme.helper.ambient.appbar.CorrectViewAmbientHelper;
import com.ss.android.ugc.aweme.search.model.SearchResultParam;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.ugc.android.cachalot.core.model.FeedModel;
import com.ss.ugc.android.cachalot.core.util.CachalotALog;
import defpackage.v2;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import kotlin.jvm.internal.ALambdaS905S0100000_21;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ZB2, reason: invalid class name */
/* loaded from: classes15.dex */
public final class C0ZB2 extends BaseModule implements InterfaceC901640ZIp {
    public C899610ZAu d;
    public C899600ZAt e;
    public CorrectViewAmbientHelper f;
    public int g = 1;

    @Override // X.InterfaceC901640ZIp
    public final int LLJJJJ() {
        return this.g;
    }

    @Override // X.InterfaceC901640ZIp
    public final CorrectViewAmbientHelper LLZZ() {
        return this.f;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v0, types: [X.0ZAu, X.0ZB3, android.view.View] */
    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule, com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule
    public final void LLLLLLLZIL(C0ZHL moduleContext) {
        Object obj;
        Object next;
        Object next2;
        Intrinsics.checkNotNullParameter(moduleContext, "moduleContext");
        super.LLLLLLLZIL(moduleContext);
        final Context context = moduleContext.LIZ;
        ?? r4 = new C0ZB3(context) { // from class: X.0ZAu
            @Override // X.C0ZB3, android.view.View
            public final boolean onTouchEvent(MotionEvent motionEvent) {
                Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
                if (boolValueOf != null) {
                    boolean zBooleanValue = boolValueOf.booleanValue();
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            v2.LIZJ(zBooleanValue, motionEvent, this);
                            return zBooleanValue;
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.ui.fee1.mod1.pag.mod.appbar.CorrectViewModule$onAllModulesAttached$view$1", "com_ss_android_ugc_aweme_discover_ui_feedcontainer_modules_page_module_appbar_CorrectViewModule$onAllModulesAttached$view$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
                    }
                    return zBooleanValue;
                }
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
            }

            @Override // X.C0ZB3
            public final void LJI(QueryCorrectInfo info, String keyword) {
                C874120YAt c874120YAt;
                Object obj2;
                Object next3;
                SearchResultParam searchResultParamLJIIIZ;
                Intrinsics.checkNotNullParameter(info, "info");
                Intrinsics.checkNotNullParameter(keyword, "keyword");
                C0ZB2 c0zb2 = this.e;
                c0zb2.getClass();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("click correct word, keyword: ");
                sb.append(keyword);
                CachalotALog.LJ("CorrectViewModule", StringBuilderCache.release(sb));
                C0ZHL c0zhlB0 = c0zb2.B0();
                if (c0zhlB0 != null && (c874120YAt = c0zhlB0.LIZLLL) != null) {
                    Iterator<T> it = c874120YAt.LIZIZ().iterator();
                    while (true) {
                        obj2 = null;
                        if (it.hasNext()) {
                            next3 = it.next();
                            if (next3 instanceof C0Z4H) {
                                break;
                            }
                        } else {
                            next3 = null;
                            break;
                        }
                    }
                    if (next3 instanceof C0Z4H) {
                        obj2 = next3;
                    }
                    C0Z4H c0z4h = (C0Z4H) obj2;
                    if (c0z4h != null) {
                        c0zb2.g = 0;
                        C0ZHL c0zhlB02 = c0zb2.B0();
                        if (c0zhlB02 != null && (searchResultParamLJIIIZ = C897930Z4i.LJIIIZ(c0zhlB02)) != null) {
                            searchResultParamLJIIIZ.setEnterMethod("correct_word");
                            searchResultParamLJIIIZ.setSearchFrom("correct_word");
                        }
                        HashMap map = new HashMap();
                        map.put("search_source", "correct_word");
                        map.put("keyword", keyword);
                        SearchRequestTrigger tigger = SearchRequestTrigger.CLICK_CORRECT_WORD;
                        Intrinsics.checkNotNullParameter(tigger, "tigger");
                        C1172030gUo c1172030gUo = new C1172030gUo(tigger);
                        c1172030gUo.LIZLLL(keyword);
                        c1172030gUo.LJ("correct_word");
                        c0z4h.LJJLIIIJL(c1172030gUo.LIZIZ(), map);
                        EventBusWrapper.post(new C899620ZAv(info, keyword));
                    }
                }
            }
        };
        this.d = r4;
        FragmentActivity fragmentActivity = moduleContext.LIZJ;
        this.f = new CorrectViewAmbientHelper(fragmentActivity, r4);
        ScrollHeadBgHelper scrollHeadBgHelper = C0ZIJ.LIZIZ(fragmentActivity).e;
        if (scrollHeadBgHelper != null) {
            scrollHeadBgHelper.l = this.f;
        }
        View view = r4;
        if (((Boolean) CorrectViewAppbarFix.LIZ.getValue()).booleanValue()) {
            FrameLayout frameLayout = new FrameLayout(moduleContext.LIZ);
            frameLayout.addView(r4);
            view = frameLayout;
        }
        Iterator<T> it = moduleContext.LIZLLL.LIZIZ().iterator();
        while (true) {
            obj = null;
            if (it.hasNext()) {
                next = it.next();
                if (next instanceof InterfaceC899590ZAs) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        if (!(next instanceof InterfaceC899590ZAs)) {
            next = null;
        }
        InterfaceC899590ZAs interfaceC899590ZAs = (InterfaceC899590ZAs) next;
        if (interfaceC899590ZAs != null) {
            interfaceC899590ZAs.c0(view, 13);
        }
        C899610ZAu c899610ZAu = this.d;
        if (c899610ZAu != null) {
            c899610ZAu.setVisibility(8);
        }
        C0ZHL c0zhlB0 = B0();
        if (c0zhlB0 != null) {
            Iterator<T> it2 = c0zhlB0.LIZLLL.LIZIZ().iterator();
            while (true) {
                if (it2.hasNext()) {
                    next2 = it2.next();
                    if (next2 instanceof C0Z4H) {
                        break;
                    }
                } else {
                    next2 = null;
                    break;
                }
            }
            if (next2 instanceof C0Z4H) {
                obj = next2;
            }
            C0Z4H c0z4h = (C0Z4H) obj;
            if (c0z4h != null) {
                c0z4h.LJJJJJ(c0zhlB0.LIZIZ, new AObjectS77S0200000_21(c0zhlB0, this, 12));
                c0z4h.LJJIIZI(c0zhlB0.LIZIZ, new AObjectS77S0200000_21(c0zhlB0, this, 13));
                c0z4h.LJLJJL(new C0Z4L() { // from class: X.0ZAw
                    @Override // X.C0Z4L
                    public final void LLLLLZL(RequestType requestType, ResponseType responseType, Map<String, Object> params) {
                        Intrinsics.checkNotNullParameter(requestType, "requestType");
                        Intrinsics.checkNotNullParameter(responseType, "responseType");
                        Intrinsics.checkNotNullParameter(params, "params");
                        Object obj2 = params.get("search_source");
                        if (obj2 == null) {
                            CachalotALog.LJII("CorrectViewModule", "search_source is null while intercepting params!", null);
                            return;
                        }
                        if (!Intrinsics.areEqual(obj2, "tab_search") && !Intrinsics.areEqual(obj2, "correct_word") && !Intrinsics.areEqual(obj2, "pull_fresh")) {
                            this.a.g = 1;
                        }
                        params.put("query_correct_type", Integer.valueOf(this.a.g));
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("interceptParams, correctingType: ");
                        sb.append(this.a.g);
                        sb.append(", source: ");
                        sb.append(obj2);
                        CachalotALog.LJ("CorrectViewModule", StringBuilderCache.release(sb));
                    }
                });
                if (SearchAmbientRefactorAB.LIZ()) {
                    ((C1176080gbL) ViewModelProviders.of(c0zhlB0.LIZJ).get(C1176080gbL.class)).d.observe(c0zhlB0.LIZJ, new C03FY(new ALambdaS905S0100000_21(this, 87)));
                }
            }
        }
    }

    public final void I0(C1184720gpH<?> c1184720gpH, C0ZHL moduleContext) {
        Object obj;
        SearchBackgroundConfig searchBackgroundConfigLIZ;
        FragmentActivity fragmentActivity;
        PageConfig pageConfig;
        String str;
        String editText;
        Object obj2;
        C898510Z6o c898510Z6o;
        BusinessConfig businessConfig;
        QueryCorrectInfo queryCorrectInfo;
        C899600ZAt c899600ZAt;
        Object obj3;
        String str2;
        C898510Z6o c898510Z6o2;
        boolean z;
        C0Z2H c0z2h;
        TabFeedModel tabFeedModel;
        FeedModel feedModel;
        Intrinsics.checkNotNullParameter(moduleContext, "moduleContext");
        if (c1184720gpH != null) {
            obj = c1184720gpH.LIZIZ;
        } else {
            obj = null;
        }
        if ((obj instanceof C898510Z6o) && (feedModel = (FeedModel) obj) != null) {
            searchBackgroundConfigLIZ = C898070Z4w.LIZ(feedModel);
        } else {
            searchBackgroundConfigLIZ = null;
        }
        C0ZHL c0zhlB0 = B0();
        if (c0zhlB0 != null) {
            fragmentActivity = c0zhlB0.LIZJ;
        } else {
            fragmentActivity = null;
        }
        C0ZHL c0zhlB02 = B0();
        if (c0zhlB02 != null) {
            pageConfig = c0zhlB02.LJ;
        } else {
            pageConfig = null;
        }
        if ((pageConfig instanceof C0Z2H) && (c0z2h = (C0Z2H) pageConfig) != null && (tabFeedModel = c0z2h.LJ) != null) {
            str = tabFeedModel.tabType;
        } else {
            str = null;
        }
        SearchBackgroundConfig searchBackgroundConfigLIZ2 = C0ZIJ.LIZ(fragmentActivity, searchBackgroundConfigLIZ, str);
        C899610ZAu c899610ZAu = this.d;
        if (c899610ZAu != null) {
            if (searchBackgroundConfigLIZ2 == null) {
                z = true;
            } else {
                z = false;
            }
            c899610ZAu.LJII(z);
        }
        if (this.e == null) {
            this.e = new C899600ZAt(moduleContext.LIZJ);
        }
        C899600ZAt c899600ZAt2 = this.e;
        if (c899600ZAt2 != null && (editText = c899600ZAt2.getEditText()) != null) {
            if (c1184720gpH != null) {
                obj2 = c1184720gpH.LIZIZ;
            } else {
                obj2 = null;
            }
            if ((obj2 instanceof C898510Z6o) && (c898510Z6o = (C898510Z6o) obj2) != null && (businessConfig = c898510Z6o.c) != null && (queryCorrectInfo = businessConfig.getQueryCorrectInfo()) != null && queryCorrectInfo.getCorrectedKeyword() != null) {
                CorrectViewAmbientHelper correctViewAmbientHelper = this.f;
                if (correctViewAmbientHelper != null) {
                    correctViewAmbientHelper.LIZJ();
                }
                if (queryCorrectInfo.getSearchId() == null) {
                    queryCorrectInfo.setSearchId(C897930Z4i.LJIIIIZZ(moduleContext));
                }
                if (queryCorrectInfo.getRequestId() == null) {
                    if (c1184720gpH != null) {
                        obj3 = c1184720gpH.LIZIZ;
                    } else {
                        obj3 = null;
                    }
                    if ((obj3 instanceof C898510Z6o) && (c898510Z6o2 = (C898510Z6o) obj3) != null) {
                        str2 = c898510Z6o2.a;
                    } else {
                        str2 = null;
                    }
                    queryCorrectInfo.setRequestId(str2);
                }
                if (C0ZDO.LIZ(moduleContext.LIZJ)) {
                    CorrectViewAmbientHelper correctViewAmbientHelper2 = this.f;
                    if (correctViewAmbientHelper2 != null) {
                        correctViewAmbientHelper2.LIZ(queryCorrectInfo, editText);
                    }
                } else {
                    CorrectViewAmbientHelper correctViewAmbientHelper3 = this.f;
                    if (correctViewAmbientHelper3 != null) {
                        correctViewAmbientHelper3.LJIILIIL = queryCorrectInfo;
                        correctViewAmbientHelper3.LJIILJJIL = editText;
                    }
                    C899610ZAu c899610ZAu2 = this.d;
                    if (c899610ZAu2 != null) {
                        c899610ZAu2.LIZ(queryCorrectInfo, editText, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(c899610ZAu2.getContext(), R.color.TextPrimary), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(c899610ZAu2.getContext(), R.color.__res_0x7f0601f2), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(c899610ZAu2.getContext(), R.color.__res_0x7f0601f2));
                    }
                }
                if (queryCorrectInfo.getCorrectedLevel() == 2 && (c899600ZAt = this.e) != null) {
                    String correctedKeyword = queryCorrectInfo.getCorrectedKeyword();
                    if (correctedKeyword == null) {
                        correctedKeyword = "";
                    }
                    c899600ZAt.LIZ(new C899580ZAr(editText, correctedKeyword, null, 4));
                    return;
                }
                return;
            }
            CorrectViewAmbientHelper correctViewAmbientHelper4 = this.f;
            if (correctViewAmbientHelper4 != null) {
                correctViewAmbientHelper4.LIZJ();
            }
            C899610ZAu c899610ZAu3 = this.d;
            if (c899610ZAu3 != null) {
                c899610ZAu3.setVisibility(8);
            }
        }
    }
}
