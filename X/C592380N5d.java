package X;

import Y.AObjectS152S0100000_14;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.android.ec.sdk.helper.ECUserService;
import com.bytedance.android.shopping.api.mall.multitab.EzMallMultiTab;
import com.bytedance.android.shopping.api.mall.multitab.ability.IECMultiTabPerfAbility;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.commerce.sdk.mall.multitab.model.TabItemData;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QFragmentPresenter;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS845S0100000_14;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0N5d, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C592380N5d extends QFragmentPresenter implements IECMultiTabPerfAbility {
    public final View a;
    public C592500N5p b;
    public View c;
    public FrameLayout d;
    public boolean e;
    public final C591290N0y f;

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QFragmentPresenter
    public final void onBind(QModel qModel) {
        MutableLiveData<Boolean> first;
        this.b = (C592500N5p) getQContext().vmOfFragment(C592500N5p.class);
        EzMallMultiTab.INSTANCE.getClass();
        EzMallMultiTab.LIZ(IECMultiTabPerfAbility.class, this);
        this.d = (FrameLayout) getQuery().find(R.id.wco).viewNullable();
        this.e = ECUserService.INSTANCE.isLogin();
        C592500N5p c592500N5p = this.b;
        if (c592500N5p == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            c592500N5p = null;
        }
        Pair<? extends MutableLiveData<Boolean>, ? extends Object> pair = c592500N5p.d;
        if (pair != null && (first = pair.getFirst()) != null) {
            first.observe(getFragment(), new AObjectS152S0100000_14(this, 368));
        }
        if (!this.e) {
            if (this.c == null) {
                Context context = getFragment().getContext();
                if (context != null) {
                    View loginGuideView = C591760N2t.LIZIZ.getLoginGuideView(context, new ALambdaS845S0100000_14(this, 898));
                    this.c = loginGuideView;
                    if (loginGuideView == null) {
                        C592500N5p c592500N5p2 = this.b;
                        if (c592500N5p2 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                            c592500N5p2 = null;
                        }
                        C1419805aL c1419805aL = new C1419805aL(context, (String) ((LinkedHashMap) c592500N5p2.i).get("enter_from"), new ALambdaS845S0100000_14(this, 899));
                        this.c = c1419805aL;
                        c1419805aL.LIZ(C594480NDf.LIZLLL());
                    }
                }
                View view = this.c;
                if (view != null) {
                    ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-1, -1);
                    view.setVisibility(8);
                    FrameLayout frameLayout = this.d;
                    if (frameLayout != null) {
                        frameLayout.addView(view, layoutParams);
                    }
                }
            }
            View view2 = this.c;
            if (view2 != null) {
                view2.setVisibility(0);
            }
            C592500N5p c592500N5p3 = this.f.LIZ.b;
            if (c592500N5p3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                c592500N5p3 = null;
            }
            c592500N5p3.a.LIZ.LIZIZ(null, null, new Pair[0]);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C592380N5d(Fragment fragment, View rootView) {
        super(fragment);
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        this.a = rootView;
        this.f = new C591290N0y(this);
    }

    @Override // com.bytedance.android.shopping.api.mall.multitab.ability.IECMultiTabPerfAbility
    public final void trackerTabFirstScreenWithTabId(String str, Long l, Long l2, Long l3, Long l4) throws JSONException {
        Object next;
        String str2;
        long jLongValue;
        long jLongValue2;
        long jLongValue3;
        Fragment fragmentLJLLL;
        String tabTitle;
        try {
            C592500N5p c592500N5p = this.b;
            C592500N5p c592500N5p2 = null;
            if (c592500N5p == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                c592500N5p = null;
            }
            Iterator it = ((ArrayList) c592500N5p.k).iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    if (Intrinsics.areEqual(((TabItemData) next).getTabId(), str)) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            TabItemData tabItemData = (TabItemData) next;
            JSONObject jSONObject = new JSONObject();
            jSONObject.putOpt("EVENT_ORIGIN_FEATURE", "TEMAI");
            jSONObject.putOpt("type", "TAB_PERFORMANCE_LOG");
            String str3 = "";
            if (str == null) {
                str2 = "";
            } else {
                str2 = str;
            }
            jSONObject.putOpt("tab_id", str2);
            long jLongValue4 = 0;
            if (l != null) {
                jLongValue = l.longValue();
            } else {
                jLongValue = 0;
            }
            jSONObject.putOpt("t_open_time", Long.valueOf(jLongValue));
            if (l2 != null) {
                jLongValue2 = l2.longValue();
            } else if (l != null) {
                jLongValue2 = l.longValue();
            } else {
                jLongValue2 = 0;
            }
            jSONObject.putOpt("t_real_open_time", Long.valueOf(jLongValue2));
            if (l3 != null) {
                jLongValue3 = l3.longValue();
            } else {
                jLongValue3 = 0;
            }
            jSONObject.putOpt("t_first_screen_time", Long.valueOf(jLongValue3));
            if (l4 != null) {
                jLongValue4 = l4.longValue();
            }
            jSONObject.putOpt("t_real_first_screen_time", Long.valueOf(jLongValue4));
            C592500N5p c592500N5p3 = this.b;
            if (c592500N5p3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            } else {
                c592500N5p2 = c592500N5p3;
            }
            jSONObject.putOpt("tab_order", Integer.valueOf(CollectionsKt___CollectionsKt.indexOf((List<? extends TabItemData>) c592500N5p2.k, tabItemData) + 1));
            if (tabItemData != null && (tabTitle = tabItemData.getTabTitle()) != null) {
                str3 = tabTitle;
            }
            jSONObject.putOpt("tab_title", str3);
            EzMallMultiTab.INSTANCE.getClass();
            InterfaceC592420N5h interfaceC592420N5hLJ = EzMallMultiTab.LJ();
            if (interfaceC592420N5hLJ != null && (fragmentLJLLL = interfaceC592420N5hLJ.LJLLL(str)) != null) {
                BtmSDK btmSDK = BtmSDK.INSTANCE;
                PageFinder pageFinderVia = PageFinder.via(fragmentLJLLL);
                Intrinsics.checkNotNullExpressionValue(pageFinderVia, "via(...)");
                for (Map.Entry<String, Object> entry : btmSDK.createReportParams("c0.d0", pageFinderVia).entrySet()) {
                    jSONObject.putOpt(entry.getKey(), entry.getValue());
                }
            }
            C589050Mwm c589050Mwm = C589050Mwm.LIZ;
            C592460N5l.LIZ.getClass();
            C589050Mwm.LIZIZ(c589050Mwm, jSONObject, C592460N5l.LIZ().LJIILLIIL(), false, 12);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.ma.mul.pre.mul65", "tra7tabfirscrwtabid", "java/lang/Exception", ProfileManager.VERSION);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("trackerTabFirstScreenWithTabId: ");
            sb.append(e.getMessage());
            EnsureManager.ensureNotReachHere(e, StringBuilderCache.release(sb));
        }
    }
}
