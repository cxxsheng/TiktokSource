package X;

import Y.ACListenerS7S0301000_21;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.FrescoHelper;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.common.adapter.BaseAdapter;
import com.ss.android.ugc.aweme.discover.model.Car;
import com.ss.android.ugc.aweme.search.mob.ItemMobParam;
import com.ss.android.ugc.aweme.search.mob.SearchResultShowMobEvent;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0YA5, reason: invalid class name */
/* loaded from: classes15.dex */
public final class C0YA5 extends BaseAdapter<Car> {
    public final C0YA8 x;

    @Override // com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public final RecyclerView.ViewHolder onCreateBasicViewHolder(ViewGroup parent, int i) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d3035, parent, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return new C0YA4(this, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C0YA5(List<Car> cars, FragmentActivity fragmentActivity) {
        Intrinsics.checkNotNullParameter(cars, "cars");
        Intrinsics.checkNotNullParameter(fragmentActivity, "fragmentActivity");
        this.x = (C0YA8) ViewModelProviders.of(fragmentActivity).get(C0YA8.class);
        this.mItems = cars;
        setShowFooter(false);
    }

    @Override // com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public final void onBindBasicViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        C0YA4 c0ya4;
        if ((viewHolder instanceof C0YA4) && (c0ya4 = (C0YA4) viewHolder) != null) {
            Object obj = this.mItems.get(i);
            Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
            Car car = (Car) obj;
            Intrinsics.checkNotNullParameter(car, "car");
            UrlModel carIcon = car.getCarIcon();
            if (carIcon != null) {
                FrescoHelper.LJIIJJI(carIcon, (RemoteImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c0ya4.itemView, R.id.v_s_res_0x7f0a9216));
            }
            String title = car.getTitle();
            if (title != null) {
                ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c0ya4.itemView, R.id.gk7)).setText(title);
            }
            String price = car.getPrice();
            if (price != null) {
                ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c0ya4.itemView, R.id.gk8)).setText(price);
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(c0ya4.itemView, new ACListenerS7S0301000_21(car, c0ya4.a, c0ya4, i, 0));
            C0YA8 c0ya8 = c0ya4.a.x;
            String title2 = car.getTitle();
            View itemView = c0ya4.itemView;
            Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
            ItemMobParam itemMobParam = C1184410gom.LIZ(itemView);
            c0ya8.getClass();
            Intrinsics.checkNotNullParameter(itemMobParam, "itemMobParam");
            SearchResultShowMobEvent searchResultShowMobEventLIZJ = C862750XmA.LIZJ(itemMobParam);
            searchResultShowMobEventLIZJ.LJZ("vehicle_brand");
            searchResultShowMobEventLIZJ.LJLLJ(UGCMonitor.TYPE_PHOTO);
            searchResultShowMobEventLIZJ.LJLJLJ(title2);
            searchResultShowMobEventLIZJ.LJLLILLLL("");
            searchResultShowMobEventLIZJ.LJJLIIJ(c0ya8.b);
            searchResultShowMobEventLIZJ.LJLJL(Integer.valueOf(i));
            searchResultShowMobEventLIZJ.post();
        }
    }
}
