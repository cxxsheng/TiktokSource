package Y;

import X.AnonymousClass0910;
import X.C0XK7;
import X.C0XKB;
import X.C0XKC;
import X.C850170XGq;
import X.C850960XJr;
import X.InterfaceC850150XGo;
import X.InterfaceC850180XGr;
import android.content.Context;
import androidx.lifecycle.LifecycleRegistry;
import androidx.lifecycle.ViewModelKt;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.ezlist.ext.ui.loading.EzLoadingFooterViewHolder;
import com.bytedance.ies.ezlist.paging.EzPagingFetcher;
import com.bytedance.ies.ezviewmodel.list.EzListViewModel;
import com.bytedance.ies.ezviewmodel.list.EzListViewModel$paging$2$1;
import com.ss.android.ugc.aweme.base.utils.ScreenUtils;
import com.ss.android.ugc.aweme.basicmodule.selectcity.SelectNearbyActivity;
import com.ss.android.ugc.aweme.shortvideo.sticker.infoSticker.interact.consume.dialog.ViewPagerBottomSheetDialog;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;

/* loaded from: classes14.dex */
public class AObjectS500S0100000_20 implements Function0 {
    public final int $t;
    public Object l0;

    public static final Object invoke$6(AObjectS500S0100000_20 aObjectS500S0100000_20) {
        return ((ViewPagerBottomSheetDialog) aObjectS500S0100000_20.l0).lambda$show$0();
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$t) {
            case 0:
                return invoke$0(this);
            case 1:
                return invoke$1(this);
            case 2:
                return invoke$2(this);
            case 3:
                return invoke$3(this);
            case 4:
                return invoke$4(this);
            case 5:
                return invoke$5(this);
            case 6:
                return invoke$6(this);
            case 7:
                return invoke$7(this);
            case 8:
                return invoke$8(this);
            case 9:
                return invoke$9(this);
            default:
                return null;
        }
    }

    public static final Object invoke$1(AObjectS500S0100000_20 aObjectS500S0100000_20) {
        return Integer.valueOf(((C0XK7) aObjectS500S0100000_20.l0).LIZIZ.size());
    }

    public static final Object invoke$2(AObjectS500S0100000_20 aObjectS500S0100000_20) {
        return new AnonymousClass0910(((C0XKB) aObjectS500S0100000_20.l0).LIZ);
    }

    public static final Object invoke$4(AObjectS500S0100000_20 aObjectS500S0100000_20) {
        return Integer.valueOf(ScreenUtils.getScreenWidth((Context) aObjectS500S0100000_20.l0));
    }

    public static final Object invoke$5(AObjectS500S0100000_20 aObjectS500S0100000_20) {
        return Integer.valueOf(UIUtils.getScreenWidth((Context) aObjectS500S0100000_20.l0));
    }

    public static final Object invoke$7(AObjectS500S0100000_20 aObjectS500S0100000_20) {
        ((SelectNearbyActivity) aObjectS500S0100000_20.l0).j.notifyItemChanged(0);
        return null;
    }

    public static final Object invoke$8(AObjectS500S0100000_20 aObjectS500S0100000_20) {
        return new LifecycleRegistry((C850960XJr) aObjectS500S0100000_20.l0);
    }

    public static final Object invoke$9(AObjectS500S0100000_20 aObjectS500S0100000_20) {
        ((EzLoadingFooterViewHolder) aObjectS500S0100000_20.l0).getAdapter().LLLLLJLJLL();
        return Unit.INSTANCE;
    }

    public static final Object invoke$0(AObjectS500S0100000_20 aObjectS500S0100000_20) {
        C0XK7 c0xk7 = (C0XK7) aObjectS500S0100000_20.l0;
        List list = CollectionsKt___CollectionsKt.toList(c0xk7.LIZIZ);
        ((ArrayList) c0xk7.LIZIZ).clear();
        InterfaceC850180XGr<T> interfaceC850180XGr = c0xk7.LIZ;
        if (interfaceC850180XGr != 0) {
            interfaceC850180XGr.onEvent(new C0XKC(list));
            return Unit.INSTANCE;
        }
        return null;
    }

    public static final Object invoke$3(AObjectS500S0100000_20 aObjectS500S0100000_20) {
        C850170XGq c850170XGq;
        EzListViewModel ezListViewModel = (EzListViewModel) aObjectS500S0100000_20.l0;
        InterfaceC850150XGo interfaceC850150XGoProvideEzPaging = ezListViewModel.provideEzPaging();
        if ((interfaceC850150XGoProvideEzPaging instanceof C850170XGq) && (c850170XGq = (C850170XGq) interfaceC850150XGoProvideEzPaging) != null) {
            String sceneName = ezListViewModel.b;
            Intrinsics.checkNotNullParameter(sceneName, "sceneName");
            c850170XGq.LJ = sceneName;
            EzPagingFetcher<Key, Value> ezPagingFetcher = c850170XGq.LIZJ;
            ezPagingFetcher.getClass();
            ezPagingFetcher.h = sceneName;
        }
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(ezListViewModel), null, null, new EzListViewModel$paging$2$1(interfaceC850150XGoProvideEzPaging, ezListViewModel, null), 3, null);
        return interfaceC850150XGoProvideEzPaging;
    }

    public AObjectS500S0100000_20(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }
}
