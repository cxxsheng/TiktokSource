package Y;

import X.C1393605Qt;
import X.C1987907jm;
import X.C337620D5h;
import android.os.SystemClock;
import android.view.View;
import android.widget.LinearLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.android.ui.ec.widget.photodraweeview.ExtensionsKt;
import com.bytedance.android.window.shop.search.viewmodel.WindowSearchViewModel;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.dux.toast.PopupToast;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.base.redpacket.panel.RedPacketDialogPanel;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.compliance.business.ComplianceBusinessServiceImpl;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.watchlater.quick.presenter.WatchLaterPageAnimationPresenter;
import com.ss.android.ugc.aweme.watchlater.vm.dataflow.WatchLaterRecommendVM;
import java.util.List;
import kotlin.Pair;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes23.dex */
public class AObjectS116S0300000_2 implements Observer {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        switch (this.$t) {
            case 0:
                onChanged$0(this, obj);
                break;
            case 1:
                onChanged$1(this, obj);
                break;
            case 2:
                onChanged$2(this, obj);
                break;
        }
    }

    public static final void onChanged$0(AObjectS116S0300000_2 aObjectS116S0300000_2, Object obj) {
        if (C337620D5h.LIZJ((String) obj)) {
            ExtensionsKt.gone((LinearLayout) aObjectS116S0300000_2.l0);
            return;
        }
        WindowSearchViewModel windowSearchViewModel = ((C1393605Qt) aObjectS116S0300000_2.l1).a;
        WindowSearchViewModel windowSearchViewModel2 = null;
        if (windowSearchViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            windowSearchViewModel = null;
        }
        windowSearchViewModel.getClass();
        WindowSearchViewModel windowSearchViewModel3 = ((C1393605Qt) aObjectS116S0300000_2.l1).a;
        if (windowSearchViewModel3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
        } else {
            windowSearchViewModel2 = windowSearchViewModel3;
        }
        SystemClock.elapsedRealtime();
        windowSearchViewModel2.getClass();
        ExtensionsKt.visible((LinearLayout) aObjectS116S0300000_2.l0);
        ExtensionsKt.gone((RecyclerView) aObjectS116S0300000_2.l2);
    }

    public static final void onChanged$1(AObjectS116S0300000_2 aObjectS116S0300000_2, Object obj) {
        Pair pair = (Pair) obj;
        ((PopupToast) aObjectS116S0300000_2.l0).hidePopupToast();
        FragmentActivity fragmentActivity = ((RedPacketDialogPanel) aObjectS116S0300000_2.l1).LIZ;
        String str = (String) pair.getSecond();
        if (str == null) {
            str = "网络不给力，请稍后再试";
        }
        DuxToast.showText(fragmentActivity, str);
        if (((Number) pair.getFirst()).intValue() == 230006 || ((Number) pair.getFirst()).intValue() == 19017) {
            Function1 function1 = (Function1) aObjectS116S0300000_2.l2;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("error code = ");
            sb.append(((Number) pair.getFirst()).intValue());
            function1.invoke(new Pair(1, StringBuilderCache.release(sb)));
            ((RedPacketDialogPanel) aObjectS116S0300000_2.l1).LIZJ.closePanel();
        }
    }

    public static final void onChanged$2(AObjectS116S0300000_2 aObjectS116S0300000_2, Object obj) {
        MutableLiveData<List<Aweme>> mutableLiveData;
        List list = (List) obj;
        if (list != null && (!list.isEmpty())) {
            View view = (View) aObjectS116S0300000_2.l0;
            if (view != null) {
                ViewExtensionsKt.makeGone(view);
            }
            DuxTextView duxTextView = (DuxTextView) aObjectS116S0300000_2.l1;
            if (duxTextView != null) {
                ViewExtensionsKt.LJIIIIZZ(duxTextView);
            }
            if (!ComplianceBusinessServiceImpl.LIZ().isPersonalRecommendOn() && !C1987907jm.LIZIZ) {
                DuxTextView duxTextView2 = (DuxTextView) aObjectS116S0300000_2.l1;
                if (duxTextView2 != null) {
                    duxTextView2.setText("推荐可以添加至稍后再看的视频");
                }
            } else {
                DuxTextView duxTextView3 = (DuxTextView) aObjectS116S0300000_2.l1;
                if (duxTextView3 != null) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(list.size());
                    sb.append("条未看完视频，可添加至稍后再看");
                    duxTextView3.setText(StringBuilderCache.release(sb));
                }
            }
            WatchLaterRecommendVM watchLaterRecommendVMX = ((WatchLaterPageAnimationPresenter) aObjectS116S0300000_2.l2).X();
            if (watchLaterRecommendVMX != null && (mutableLiveData = watchLaterRecommendVMX.d) != null) {
                mutableLiveData.removeObserver(aObjectS116S0300000_2);
            }
        }
    }

    public AObjectS116S0300000_2(Object obj, Object obj2, Object obj3, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
        this.l2 = obj3;
    }
}
