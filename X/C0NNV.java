package X;

import Y.AObjectS152S0100000_14;
import android.view.View;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.LiveData;
import androidx.paging.PagedList;
import com.bytedance.android.ec.core.utils.ECQuickUtilKt;
import com.bytedance.android.ec.core.widget.LoadMoreStatusView;
import com.bytedance.android.ec.window.base.setting.WindowSettingKeys;
import com.bytedance.android.ec.window.base.shopping.paging.WindowLoadStatus;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.ui.ec.widget.toast.ECToast;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QFragmentPresenter;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* renamed from: X.0NNV, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0NNV extends QFragmentPresenter implements View.OnClickListener {
    public C0NT8 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0NNV(Fragment fragment) {
        super(fragment);
        Intrinsics.checkNotNullParameter(fragment, "fragment");
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LLJJL(this, view);
        } else {
            OperateMonitor.onClick(view, C0NNV.class.getName());
            LLJJL(this, view);
        }
    }

    public final void LLJL(WindowLoadStatus windowLoadStatus) {
        int i;
        Integer numValueOf;
        if (windowLoadStatus == null) {
            i = -1;
        } else {
            i = C0NNW.LIZ[windowLoadStatus.ordinal()];
        }
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    ((LoadMoreStatusView) getQuery().find(R.id.zk5).view()).resetEC();
                    getQuery().find(R.id.wc3).view().setVisibility(8);
                    return;
                } else {
                    ((LoadMoreStatusView) getQuery().find(R.id.zk5).view()).resetEC();
                    getQuery().find(R.id.wc3).view().setVisibility(8);
                    ECToast.showToast$default(ECToast.INSTANCE, getQContext().context(), R.string.__res_0x7f11827d, null, 4, null);
                    return;
                }
            }
            ((LoadMoreStatusView) getQuery().find(R.id.zk5).view()).showECLoading();
            getQuery().find(R.id.wc3).view().setVisibility(8);
            getQuery().find(R.id.wc3).view().setVisibility(8);
            return;
        }
        C0NT8 c0nt8 = this.a;
        C0NT8 c0nt82 = null;
        if (c0nt8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            c0nt8 = null;
        }
        LiveData<PagedList<C04FM>> liveData = c0nt8.q;
        if (liveData == null) {
            Intrinsics.throwUninitializedPropertyAccessException("products");
            liveData = null;
        }
        PagedList<C04FM> value = liveData.getValue();
        if (value != null) {
            numValueOf = Integer.valueOf(value.size());
        } else {
            numValueOf = null;
        }
        Intrinsics.checkNotNull(numValueOf);
        if (numValueOf.intValue() < 5) {
            C0NT8 c0nt83 = this.a;
            if (c0nt83 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                c0nt83 = null;
            }
            if (!c0nt83.n) {
                C0NT8 c0nt84 = this.a;
                if (c0nt84 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                    c0nt84 = null;
                }
                Pair<String, String>[] pairArr = new Pair[4];
                pairArr[0] = TuplesKt.to("entrance_location", "store_page_bottom");
                pairArr[1] = TuplesKt.to("enter_from", "store_page_bottom");
                C0NT8 c0nt85 = this.a;
                if (c0nt85 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                    c0nt85 = null;
                }
                String authorId = c0nt85.Yk1().getAuthorId();
                if (authorId == null) {
                    authorId = "";
                }
                pairArr[2] = TuplesKt.to("author_id", authorId);
                pairArr[3] = TuplesKt.to("store_type", "window");
                c0nt84.doEventAction("show_store_entrance", pairArr);
                C0NT8 c0nt86 = this.a;
                if (c0nt86 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                } else {
                    c0nt82 = c0nt86;
                }
                c0nt82.n = true;
            }
        }
        getQuery().find(R.id.zk5).view().setVisibility(8);
        getQuery().find(R.id._08p_res_0x7f0ab0ed).view().setVisibility(8);
        getQuery().find(R.id.wc3).view().setVisibility(0);
        ((TextView) getQuery().find(R.id.uul).view()).setText(R.string.__res_0x7f11828a);
        getQuery().find(R.id._20l_res_0x7f0abc3c).view().setVisibility(8);
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QFragmentPresenter
    public final void onBind(QModel qModel) {
        this.a = (C0NT8) getQContext().vmOfFragment(C0NT8.class);
        TextView textView = (TextView) getQuery().find(R.id._20l_res_0x7f0abc3c).view();
        C0NT8 c0nt8 = this.a;
        C0NT8 c0nt82 = null;
        if (c0nt8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            c0nt8 = null;
        }
        c0nt8.getClass();
        textView.setText(StringsKt__StringsJVMKt.replace$default(StringsKt__StringsJVMKt.replace$default(StringsKt__StringsJVMKt.replace$default(WindowSettingKeys.getSTORE_V2_PUBLICITY_TEXT(), "newline_placeholder", "\n", false, 4, (Object) null), "\\n", "\n", false, 4, (Object) null), "name_placeholder", "", false, 4, (Object) null));
        C0NT8 c0nt83 = this.a;
        if (c0nt83 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            c0nt83 = null;
        }
        LLJL(c0nt83.c.getValue());
        C0NT8 c0nt84 = this.a;
        if (c0nt84 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            c0nt84 = null;
        }
        if (c0nt84.c.getValue() == WindowLoadStatus.LoadMoreEnd) {
            C0NT8 c0nt85 = this.a;
            if (c0nt85 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                c0nt85 = null;
            }
            if (c0nt85.f1847m) {
                C0NT8 c0nt86 = this.a;
                if (c0nt86 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                    c0nt86 = null;
                }
                if (!c0nt86.n) {
                    C0NT8 c0nt87 = this.a;
                    if (c0nt87 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                        c0nt87 = null;
                    }
                    Pair<String, String>[] pairArr = new Pair[4];
                    pairArr[0] = TuplesKt.to("entrance_location", "store_page_bottom");
                    pairArr[1] = TuplesKt.to("enter_from", "store_page_bottom");
                    C0NT8 c0nt88 = this.a;
                    if (c0nt88 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                        c0nt88 = null;
                    }
                    String authorId = c0nt88.Yk1().getAuthorId();
                    if (authorId == null) {
                        authorId = "";
                    }
                    pairArr[2] = TuplesKt.to("author_id", authorId);
                    pairArr[3] = TuplesKt.to("store_type", "window");
                    c0nt87.doEventAction("show_store_entrance", pairArr);
                    C0NT8 c0nt89 = this.a;
                    if (c0nt89 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                        c0nt89 = null;
                    }
                    c0nt89.n = true;
                    C0NT8 c0nt810 = this.a;
                    if (c0nt810 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                        c0nt810 = null;
                    }
                    c0nt810.f1847m = false;
                }
            }
        }
        C0NT8 c0nt811 = this.a;
        if (c0nt811 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
        } else {
            c0nt82 = c0nt811;
        }
        c0nt82.c.observe(ECQuickUtilKt.lifecycleOwnerSafe(getQContext()), new AObjectS152S0100000_14(this, 352));
    }

    public static void LLJJL(C0NNV c0nnv, View view) {
        Integer numValueOf;
        c0nnv.getClass();
        String simpleName = null;
        if (view != null && (numValueOf = Integer.valueOf(view.getId())) != null && numValueOf.intValue() == R.id.y8j) {
            C0NT8 c0nt8 = c0nnv.a;
            if (c0nt8 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                c0nt8 = null;
            }
            Pair<String, String>[] pairArr = new Pair[4];
            pairArr[0] = TuplesKt.to("entrance_location", "store_page_bottom");
            pairArr[1] = TuplesKt.to("enter_from", "store_page_bottom");
            C0NT8 c0nt82 = c0nnv.a;
            if (c0nt82 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                c0nt82 = null;
            }
            String authorId = c0nt82.Yk1().getAuthorId();
            if (authorId == null) {
                authorId = "";
            }
            pairArr[2] = TuplesKt.to("author_id", authorId);
            pairArr[3] = TuplesKt.to("store_type", "window");
            c0nt8.doEventAction("click_store_entrance", pairArr);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(c0nnv.toString());
                sb.append(',');
                if (view != null) {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.wi.sho1.sea.pre.WindowSearchProductFooterItemPresenter", "com_bytedance_android_window_shop_search_presenter_WindowSearchProductFooterItemPresenter_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }
}
