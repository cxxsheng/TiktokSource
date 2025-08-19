package X;

import android.animation.ObjectAnimator;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.core.kit.bridge.IEvent;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.discover.ui.SearchResultFragment;
import com.ss.android.ugc.aweme.discover.ui.intermediate.ContainerIntermediateFragment;
import com.ss.android.ugc.aweme.search.helper.ISearchGuessTouchPrefetchHelper;
import com.ss.android.ugc.aweme.search.mob.ISearchCommonMobParamProvider;
import com.ss.android.ugc.aweme.search.mob.SearchCommonMobParam;
import com.ss.android.ugc.aweme.search.model.SearchEnterParam;
import com.ss.android.ugc.aweme.search.prefetch.SearchIntermediatePrefetcher;
import com.ss.ugc.android.cachalot.core.CachalotContext;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0gLx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1166540gLx {
    public static final C1166540gLx LIZ = new C1166540gLx();
    public static long LIZIZ;

    public static boolean LIZIZ(int i, SearchEnterParam searchEnterParam) {
        String str;
        if (i != 1) {
            if (i != 2) {
                str = null;
            } else {
                str = "result_clear_button";
            }
        } else {
            str = "result_back_button";
        }
        if (searchEnterParam != null) {
            SearchIntermediatePrefetcher.LIZIZ.LIZ(searchEnterParam, str);
            if (C1167320gND.LIZ.guessSearchFetch(searchEnterParam, "result")) {
                return true;
            }
            return false;
        }
        return false;
    }

    public static void LIZ(float f, View v, boolean z) {
        float f2;
        Intrinsics.checkNotNullParameter(v, "v");
        float[] fArr = new float[2];
        if (z) {
            f2 = 1.0f;
        } else {
            f2 = f;
        }
        fArr[0] = f2;
        if (!z) {
            f = 1.0f;
        }
        fArr[1] = f;
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(v, "alpha", fArr);
        Intrinsics.checkNotNullExpressionValue(objectAnimatorOfFloat, "ofFloat(...)");
        objectAnimatorOfFloat.setDuration(100L);
        objectAnimatorOfFloat.start();
    }

    public static void LJFF(final SearchResultFragment searchResultFragment, final SearchEnterParam searchEnterParam, final String type) {
        final String str;
        CachalotContext cachalotContext;
        SearchCommonMobParam searchCommonMobParamLIZ;
        Intrinsics.checkNotNullParameter(searchResultFragment, "searchResultFragment");
        Intrinsics.checkNotNullParameter(type, "type");
        final long j = LIZIZ;
        searchResultFragment.getClass();
        try {
            ISearchCommonMobParamProvider iSearchCommonMobParamProviderLIZ = C1178580gfN.LIZ.LIZ();
            Unit unit = null;
            if (iSearchCommonMobParamProviderLIZ != null && (searchCommonMobParamLIZ = iSearchCommonMobParamProviderLIZ.LIZ()) != null) {
                str = searchCommonMobParamLIZ.LIZIZ;
            } else {
                str = null;
            }
            ContainerIntermediateFragment containerIntermediateFragmentNW = searchResultFragment.NW();
            if (containerIntermediateFragmentNW != null && (cachalotContext = containerIntermediateFragmentNW.j) != null) {
                cachalotContext.LJI(new C894550YwM(new IEvent(type, searchEnterParam, searchResultFragment, j, str) { // from class: X.0gLy
                    public final JSONObject LIZ;

                    @Override // com.bytedance.ies.bullet.core.kit.bridge.IEvent
                    public final String getName() {
                        return "returnTransferBtnPress";
                    }

                    @Override // com.bytedance.ies.bullet.core.kit.bridge.IEvent
                    public final Object getParams() {
                        return this.LIZ;
                    }

                    {
                        String enterSearchFrom;
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("type", type);
                        if (searchEnterParam != null) {
                            enterSearchFrom = searchEnterParam.getEnterSearchFrom();
                        } else {
                            enterSearchFrom = null;
                        }
                        jSONObject.put("enterFrom", enterSearchFrom);
                        jSONObject.put("fromTab", searchResultFragment.getCurrentTabName());
                        jSONObject.put("updateType", "return");
                        jSONObject.put("clickBtnTime", j);
                        jSONObject.put("sendUpdateGSEventTime", System.currentTimeMillis());
                        if (C1104540ejx.LIZ()) {
                            jSONObject.put("search_query", str);
                        }
                        this.LIZ = jSONObject;
                    }
                }));
                unit = Unit.INSTANCE;
            }
            Result.m1866constructorimpl(unit);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.d.ui.sea22", "poret1tra3btpre9", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }

    public final void LIZJ(int i, View view, SearchResultFragment searchResultFragment, SearchEnterParam searchEnterParam) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(searchResultFragment, "searchResultFragment");
        if (C013Q.LIZ) {
            LJ(0.5f, i, view, searchResultFragment, searchEnterParam);
            return;
        }
        if (i != 1) {
            if (i != 2) {
                return;
            }
            searchResultFragment.qX(i, searchEnterParam);
        } else {
            C1362860lSb.LIZJ(view);
            searchResultFragment.qX(i, searchEnterParam);
        }
    }

    public static void LIZLLL(SearchResultFragment searchResultFragment, SearchEnterParam searchEnterParam, View v, float f) {
        String enterSearchFrom;
        String enterSearchFrom2;
        Intrinsics.checkNotNullParameter(searchResultFragment, "searchResultFragment");
        Intrinsics.checkNotNullParameter(v, "v");
        LIZ(f, v, false);
        if (searchEnterParam == null || (enterSearchFrom = searchEnterParam.getEnterSearchFrom()) == null) {
            enterSearchFrom = "";
        }
        ISearchGuessTouchPrefetchHelper.Companion.sendGsTouchPrefetchMob("cancel", enterSearchFrom, null, "result");
        if (searchResultFragment.NW() == null) {
            if (searchEnterParam != null && (enterSearchFrom2 = searchEnterParam.getEnterSearchFrom()) != null) {
                C1167320gND.LIZ.guessSearchFetchCancel(enterSearchFrom2, "result");
                SearchIntermediatePrefetcher.LIZIZ.cancel();
                return;
            }
            return;
        }
        LJFF(searchResultFragment, searchEnterParam, "cancel");
    }

    public final void LJ(final float f, final int i, View view, final SearchResultFragment searchResultFragment, final SearchEnterParam searchEnterParam) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(searchResultFragment, "searchResultFragment");
        searchResultFragment.qX(i, searchEnterParam);
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(view, new View.OnTouchListener() { // from class: X.0gGn
            public boolean a;

            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view2, MotionEvent motionEvent) {
                String enterSearchFrom;
                String enterSearchFrom2;
                boolean zLIZIZ = false;
                if (view2 == null || motionEvent == null) {
                    return false;
                }
                int action = motionEvent.getAction();
                boolean z = true;
                if (action != 0) {
                    if (action != 1) {
                        if (action == 3) {
                            C1166540gLx.LIZLLL(searchResultFragment, searchEnterParam, view2, f);
                            this.a = false;
                        }
                        return false;
                    }
                    float scaledTouchSlop = ViewConfiguration.get(view2.getContext()).getScaledTouchSlop();
                    int i2 = i;
                    SearchResultFragment searchResultFragment2 = searchResultFragment;
                    SearchEnterParam searchEnterParam2 = searchEnterParam;
                    float f2 = f;
                    boolean z2 = this.a;
                    Intrinsics.checkNotNullParameter(searchResultFragment2, "searchResultFragment");
                    if (z2) {
                        searchResultFragment2.y1 = true;
                    }
                    float x = motionEvent.getX();
                    float y = motionEvent.getY();
                    float f3 = -scaledTouchSlop;
                    if (x >= f3 && y >= f3 && x < (view2.getRight() - view2.getLeft()) + scaledTouchSlop && y < (view2.getBottom() - view2.getTop()) + scaledTouchSlop) {
                        searchResultFragment2.getClass();
                        if (i2 != 1) {
                            if (i2 == 2) {
                                if (searchEnterParam2 != null) {
                                    enterSearchFrom2 = searchEnterParam2.getEnterSearchFrom();
                                } else {
                                    enterSearchFrom2 = null;
                                }
                                searchResultFragment2.iX(z2, enterSearchFrom2, searchEnterParam2);
                            }
                        } else {
                            TrackerAttributionWrapper.mobClickHelperOnEventV3("search_session_finish", new EventMapBuilder().builder(), "com.ss.android.ugc.aweme.discover.ui.SearchResultFragment", "com.ss.android.ugc.aweme.discover.ui.SearchResultFragment", "handleViewClickInner", "(IZLcom/ss/android/ugc/aweme/search/model/SearchEnterParam;)V", "0");
                            searchResultFragment2.WV(z2);
                        }
                        C1166540gLx.LIZ(f2, view2, false);
                    } else {
                        C1166540gLx.LIZLLL(searchResultFragment2, searchEnterParam2, view2, f2);
                        z = false;
                    }
                    this.a = false;
                    return z;
                }
                int i3 = i;
                SearchResultFragment searchResultFragment3 = searchResultFragment;
                SearchEnterParam searchEnterParam3 = searchEnterParam;
                float f4 = f;
                Intrinsics.checkNotNullParameter(searchResultFragment3, "searchResultFragment");
                C1166540gLx.LIZ(f4, view2, true);
                C1166540gLx.LIZIZ = System.currentTimeMillis();
                ISearchGuessTouchPrefetchHelper.Companion companion = ISearchGuessTouchPrefetchHelper.Companion;
                if (searchEnterParam3 == null || (enterSearchFrom = searchEnterParam3.getEnterSearchFrom()) == null) {
                    enterSearchFrom = "";
                }
                companion.sendGsTouchPrefetchMob("touch", enterSearchFrom, null, "result");
                if (searchResultFragment3.NW() == null) {
                    if (i3 != 1 || searchResultFragment3.an()) {
                        zLIZIZ = C1166540gLx.LIZIZ(i3, searchEnterParam3);
                    }
                } else if (i3 != 1 || searchResultFragment3.an()) {
                    C1166540gLx.LJFF(searchResultFragment3, searchEnterParam3, "prefetch");
                    zLIZIZ = true;
                }
                this.a = zLIZIZ;
                return true;
            }
        });
    }
}
