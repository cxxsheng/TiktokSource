package X;

import Y.AObjectS152S0100000_14;
import android.view.View;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.LiveData;
import androidx.paging.PagedList;
import com.bytedance.android.ec.core.utils.ECQuickUtilKt;
import com.bytedance.android.ec.core.widget.LoadMoreStatusView;
import com.bytedance.android.ec.store.setting.SettingKeys;
import com.bytedance.android.ec.store.shopping.paging.LoadStatus;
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

/* renamed from: X.0NNM, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0NNM extends QFragmentPresenter implements View.OnClickListener {
    public C598380NSf a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0NNM(Fragment fragment) {
        super(fragment);
        Intrinsics.checkNotNullParameter(fragment, "fragment");
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LLJJL(this, view);
        } else {
            OperateMonitor.onClick(view, C0NNM.class.getName());
            LLJJL(this, view);
        }
    }

    public final void LLJL(LoadStatus loadStatus) {
        int i;
        Integer numValueOf;
        if (loadStatus == null) {
            i = -1;
        } else {
            i = C0NME.LIZ[loadStatus.ordinal()];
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
        C598380NSf c598380NSf = this.a;
        C598380NSf c598380NSf2 = null;
        if (c598380NSf == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            c598380NSf = null;
        }
        LiveData<PagedList<AbstractC10715040w>> liveData = c598380NSf.q;
        if (liveData == null) {
            Intrinsics.throwUninitializedPropertyAccessException("products");
            liveData = null;
        }
        PagedList<AbstractC10715040w> value = liveData.getValue();
        if (value != null) {
            numValueOf = Integer.valueOf(value.size());
        } else {
            numValueOf = null;
        }
        Intrinsics.checkNotNull(numValueOf);
        if (numValueOf.intValue() < 5) {
            C598380NSf c598380NSf3 = this.a;
            if (c598380NSf3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                c598380NSf3 = null;
            }
            if (!c598380NSf3.n) {
                C598380NSf c598380NSf4 = this.a;
                if (c598380NSf4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                    c598380NSf4 = null;
                }
                Pair<String, String>[] pairArr = new Pair[4];
                pairArr[0] = TuplesKt.to("entrance_location", "store_page_bottom");
                pairArr[1] = TuplesKt.to("enter_from", "store_page_bottom");
                C598380NSf c598380NSf5 = this.a;
                if (c598380NSf5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                    c598380NSf5 = null;
                }
                pairArr[2] = TuplesKt.to("author_id", c598380NSf5.Zk1().getAuthorId());
                pairArr[3] = TuplesKt.to("store_type", "window");
                c598380NSf4.doEventAction("show_store_entrance", pairArr);
                C598380NSf c598380NSf6 = this.a;
                if (c598380NSf6 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                } else {
                    c598380NSf2 = c598380NSf6;
                }
                c598380NSf2.n = true;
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
        this.a = (C598380NSf) getQContext().vmOfFragment(C598380NSf.class);
        TextView textView = (TextView) getQuery().find(R.id._20l_res_0x7f0abc3c).view();
        C598380NSf c598380NSf = this.a;
        C598380NSf c598380NSf2 = null;
        if (c598380NSf == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            c598380NSf = null;
        }
        c598380NSf.getClass();
        textView.setText(StringsKt__StringsJVMKt.replace$default(StringsKt__StringsJVMKt.replace$default(StringsKt__StringsJVMKt.replace$default(SettingKeys.getSTORE_V2_PUBLICITY_TEXT(), "newline_placeholder", "\n", false, 4, (Object) null), "\\n", "\n", false, 4, (Object) null), "name_placeholder", "", false, 4, (Object) null));
        C598380NSf c598380NSf3 = this.a;
        if (c598380NSf3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            c598380NSf3 = null;
        }
        LLJL(c598380NSf3.c.getValue());
        C598380NSf c598380NSf4 = this.a;
        if (c598380NSf4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            c598380NSf4 = null;
        }
        if (c598380NSf4.c.getValue() == LoadStatus.LoadMoreEnd) {
            C598380NSf c598380NSf5 = this.a;
            if (c598380NSf5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                c598380NSf5 = null;
            }
            if (c598380NSf5.f1844m) {
                C598380NSf c598380NSf6 = this.a;
                if (c598380NSf6 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                    c598380NSf6 = null;
                }
                if (!c598380NSf6.n) {
                    C598380NSf c598380NSf7 = this.a;
                    if (c598380NSf7 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                        c598380NSf7 = null;
                    }
                    Pair<String, String>[] pairArr = new Pair[4];
                    pairArr[0] = TuplesKt.to("entrance_location", "store_page_bottom");
                    pairArr[1] = TuplesKt.to("enter_from", "store_page_bottom");
                    C598380NSf c598380NSf8 = this.a;
                    if (c598380NSf8 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                        c598380NSf8 = null;
                    }
                    pairArr[2] = TuplesKt.to("author_id", c598380NSf8.Zk1().getAuthorId());
                    pairArr[3] = TuplesKt.to("store_type", "window");
                    c598380NSf7.doEventAction("show_store_entrance", pairArr);
                    C598380NSf c598380NSf9 = this.a;
                    if (c598380NSf9 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                        c598380NSf9 = null;
                    }
                    c598380NSf9.n = true;
                    C598380NSf c598380NSf10 = this.a;
                    if (c598380NSf10 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                        c598380NSf10 = null;
                    }
                    c598380NSf10.f1844m = false;
                }
            }
        }
        C598380NSf c598380NSf11 = this.a;
        if (c598380NSf11 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
        } else {
            c598380NSf2 = c598380NSf11;
        }
        c598380NSf2.c.observe(ECQuickUtilKt.lifecycleOwnerSafe(getQContext()), new AObjectS152S0100000_14(this, 256));
    }

    public static void LLJJL(C0NNM c0nnm, View view) {
        Integer numValueOf;
        c0nnm.getClass();
        String simpleName = null;
        if (view != null && (numValueOf = Integer.valueOf(view.getId())) != null && numValueOf.intValue() == R.id.y8j) {
            C598380NSf c598380NSf = c0nnm.a;
            if (c598380NSf == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                c598380NSf = null;
            }
            Pair<String, String>[] pairArr = new Pair[4];
            pairArr[0] = TuplesKt.to("entrance_location", "store_page_bottom");
            pairArr[1] = TuplesKt.to("enter_from", "store_page_bottom");
            C598380NSf c598380NSf2 = c0nnm.a;
            if (c598380NSf2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                c598380NSf2 = null;
            }
            pairArr[2] = TuplesKt.to("author_id", c598380NSf2.Zk1().getAuthorId());
            pairArr[3] = TuplesKt.to("store_type", "window");
            c598380NSf.doEventAction("click_store_entrance", pairArr);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(c0nnm.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.sh.sto.sea.pre.ShopSearchProductFooterItemPresenter", "com_bytedance_android_shopping_store_search_presenter_ShopSearchProductFooterItemPresenter_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }
}
