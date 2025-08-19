package X;

import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.btm.api.model.BtmItemBuilder;
import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.android.ec.core.utils.ECUIExtensionsKt;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.shopping.store.search.router.ECShopSearchParam;
import com.bytedance.android.shopping.store.search.viewmodel.ShopSearchViewModel;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.drawee.view.SimpleDraweeView;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.kiwi.presenter.QContext;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Nx9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class ViewOnClickListenerC614760Nx9 extends RecyclerView.ViewHolder implements View.OnClickListener {
    public static final /* synthetic */ int i = 0;
    public final View a;
    public final ShopSearchViewModel b;
    public final QContext c;
    public C614790NxC d;
    public TextView e;
    public SimpleDraweeView f;
    public ImageView g;
    public View h;

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            h2(this, view);
        } else {
            OperateMonitor.onClick(view, ViewOnClickListenerC614760Nx9.class.getName());
            h2(this, view);
        }
    }

    public final void i2(String str) {
        String str2;
        Integer numValueOf;
        ShopSearchViewModel shopSearchViewModel = this.b;
        Pair<String, String>[] pairArr = new Pair[11];
        pairArr[0] = TuplesKt.to("words_source", "sug");
        C614790NxC c614790NxC = this.d;
        if (c614790NxC == null) {
            Intrinsics.throwUninitializedPropertyAccessException("sugItem");
            c614790NxC = null;
        }
        pairArr[1] = TuplesKt.to("words_position", String.valueOf(c614790NxC.LJ));
        C614790NxC c614790NxC2 = this.d;
        if (c614790NxC2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("sugItem");
            c614790NxC2 = null;
        }
        pairArr[2] = TuplesKt.to("words_content", c614790NxC2.LJFF);
        pairArr[3] = TuplesKt.to("enter_from", "search_store");
        pairArr[4] = TuplesKt.to("raw_query", this.b.e.getValue());
        pairArr[5] = TuplesKt.to("search_position", "search_store");
        C614790NxC c614790NxC3 = this.d;
        if (c614790NxC3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("sugItem");
            c614790NxC3 = null;
        }
        pairArr[6] = TuplesKt.to("query_id", c614790NxC3.LIZLLL);
        C614790NxC c614790NxC4 = this.d;
        if (c614790NxC4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("sugItem");
            c614790NxC4 = null;
        }
        pairArr[7] = TuplesKt.to("group_id", c614790NxC4.LIZLLL);
        pairArr[8] = TuplesKt.to("sug_type", "normal_sug");
        C614810NxE value = this.b.f7276m.getValue();
        if (value != null) {
            str2 = value.LIZIZ;
        } else {
            str2 = null;
        }
        pairArr[9] = TuplesKt.to("impr_id", str2);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("a1.b8121.c72059.d57789_i");
        C614790NxC c614790NxC5 = this.d;
        if (c614790NxC5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("sugItem");
            c614790NxC5 = null;
        }
        Integer num = c614790NxC5.LJ;
        if (num != null) {
            numValueOf = Integer.valueOf(num.intValue() + 1);
        } else {
            numValueOf = null;
        }
        sb.append(numValueOf);
        BtmItemBuilder btmItemBuilder = new BtmItemBuilder(StringBuilderCache.release(sb), null);
        btmItemBuilder.withPageFinder(PageFinder.via(this.itemView));
        pairArr[10] = TuplesKt.to("btm_id", btmItemBuilder.obtainEventBtmParams());
        shopSearchViewModel.doEventAction(str, pairArr);
    }

    public static void h2(ViewOnClickListenerC614760Nx9 viewOnClickListenerC614760Nx9, View view) {
        String str;
        Integer numValueOf;
        String simpleName = null;
        if (Intrinsics.areEqual(view, viewOnClickListenerC614760Nx9.g)) {
            QLiveData<String> qLiveData = viewOnClickListenerC614760Nx9.b.e;
            C614790NxC c614790NxC = viewOnClickListenerC614760Nx9.d;
            if (c614790NxC == null) {
                Intrinsics.throwUninitializedPropertyAccessException("sugItem");
                c614790NxC = null;
            }
            qLiveData.setValue(c614790NxC.LIZIZ);
        } else {
            viewOnClickListenerC614760Nx9.i2("trending_words_click");
            C614790NxC c614790NxC2 = viewOnClickListenerC614760Nx9.d;
            if (c614790NxC2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("sugItem");
                c614790NxC2 = null;
            }
            String str2 = c614790NxC2.LIZIZ;
            if (!TextUtils.isEmpty(str2)) {
                viewOnClickListenerC614760Nx9.b.e.setValue(str2);
                ECShopSearchParam eCShopSearchParam = viewOnClickListenerC614760Nx9.b.c;
                if (str2 == null) {
                    str = "";
                } else {
                    str = str2;
                }
                eCShopSearchParam.setSearchKeyword(str);
                viewOnClickListenerC614760Nx9.b.c.setFromSug(true);
                ECShopSearchParam eCShopSearchParam2 = viewOnClickListenerC614760Nx9.b.c;
                C614790NxC c614790NxC3 = viewOnClickListenerC614760Nx9.d;
                if (c614790NxC3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("sugItem");
                    c614790NxC3 = null;
                }
                eCShopSearchParam2.setGroupId(c614790NxC3.LIZLLL);
                viewOnClickListenerC614760Nx9.b.c.setSearchSource("search_sug");
                QContext qContext = viewOnClickListenerC614760Nx9.c;
                FragmentActivity fragmentActivityFindFragmentActivity = ECUIExtensionsKt.findFragmentActivity(qContext.context());
                if (!(fragmentActivityFindFragmentActivity instanceof FragmentActivity) || fragmentActivityFindFragmentActivity == null) {
                    fragmentActivityFindFragmentActivity = qContext.activity();
                }
                ECShopSearchParam eCShopSearchParam3 = viewOnClickListenerC614760Nx9.b.c;
                BtmSDK btmSDK = BtmSDK.INSTANCE;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("a1.b8121.c72059.d57789_i");
                C614790NxC c614790NxC4 = viewOnClickListenerC614760Nx9.d;
                if (c614790NxC4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("sugItem");
                    c614790NxC4 = null;
                }
                Integer num = c614790NxC4.LJ;
                if (num != null) {
                    numValueOf = Integer.valueOf(num.intValue() + 1);
                } else {
                    numValueOf = null;
                }
                sb.append(numValueOf);
                String strRelease = StringBuilderCache.release(sb);
                PageFinder pageFinderVia = PageFinder.via(viewOnClickListenerC614760Nx9.itemView);
                Intrinsics.checkNotNullExpressionValue(pageFinderVia, "via(...)");
                C610000NpT.LIZ(fragmentActivityFindFragmentActivity, eCShopSearchParam3, btmSDK.createJumpSourceBtmToken(strRelease, pageFinderVia, null));
                viewOnClickListenerC614760Nx9.b.g.setValue(str2);
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb2 = new StringBuilder();
                sb2.append(System.currentTimeMillis());
                sb2.append(",2,");
                sb2.append(viewOnClickListenerC614760Nx9.toString());
                sb2.append(',');
                if (view != null) {
                    simpleName = view.getClass().getSimpleName();
                }
                sb2.append(simpleName);
                sb2.append(',');
                sb2.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb2.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.e.sto.sea.rec8.searchsug.hol.SearchSugHolder", "com_bytedance_android_ec_store_search_recyclerview_searchsug_holder_SearchSugHolder_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ViewOnClickListenerC614760Nx9(View holderView, ShopSearchViewModel viewModel, QContext qContext) {
        super(holderView);
        Intrinsics.checkNotNullParameter(holderView, "holderView");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(qContext, "qContext");
        this.a = holderView;
        this.b = viewModel;
        this.c = qContext;
    }
}
