package X;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.view.ViewCompat;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.heytap.mcssdk.constant.MessageConstant;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.common.adapter.BaseAdapter;
import com.ss.android.ugc.aweme.poi.photopage.fragment.PoiAlbumFragment;
import com.ss.android.ugc.aweme.poi.photopage.model.PhotoData;
import com.ss.android.ugc.aweme.poi.photopage.view.PoiAlbumHighLightPicVH;
import com.ss.android.ugc.aweme.poi.photopage.view.PoiAlbumPhotoViewHolder;
import com.ss.android.ugc.aweme.poi.photopage.view.PoiAlbumVideoViewHolder;
import java.lang.ref.WeakReference;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0WZ9, reason: invalid class name */
/* loaded from: classes14.dex */
public final class C0WZ9 extends BaseAdapter<PhotoData> {
    public final String A;
    public final PoiAlbumFragment B;
    public final Map<Integer, WeakReference<C0WZH>> C;
    public int D;
    public int E;
    public final RecyclerView x;
    public final C16H1 y;
    public final int z;

    @Override // com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public final int getBasicItemViewType(int i) {
        boolean z;
        PhotoData photoData = (PhotoData) this.mItems.get(i);
        if (photoData.getMediaType() != 0 && !Intrinsics.areEqual(this.A, "highlight")) {
            z = false;
        } else {
            z = true;
        }
        if (photoData.getHighlight() != null && z) {
            return 12121;
        }
        if (photoData.getMediaType() == 1) {
            return MessageConstant.CommandId.COMMAND_GET_PUSH_STATUS;
        }
        return 10086;
    }

    @Override // com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public final void onBindBasicViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        if (viewHolder instanceof C0WZH) {
            ((C0WZH) viewHolder).bindData(i);
            this.C.put(Integer.valueOf(i), new WeakReference<>(viewHolder));
        }
    }

    @Override // com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public final RecyclerView.ViewHolder onCreateBasicViewHolder(ViewGroup viewGroup, int i) throws Throwable {
        Context context = null;
        if (i != 12121) {
            if (i != 12306) {
                if (viewGroup != null) {
                    context = viewGroup.getContext();
                }
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d2870, viewGroup, false);
                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
                return new PoiAlbumPhotoViewHolder(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, this.y, this.z, this.A);
            }
            if (viewGroup != null) {
                context = viewGroup.getContext();
            }
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d2873, viewGroup, false);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2, "inflate(...)");
            return new PoiAlbumVideoViewHolder(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2, this.y, this.z, this.A, this.B);
        }
        if (viewGroup != null) {
            context = viewGroup.getContext();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d2871, viewGroup, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate3, "inflate(...)");
        return new PoiAlbumHighLightPicVH(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate3, this.y, this.z, this.A);
    }

    public C0WZ9(RecyclerView recyclerView, C16H1 viewModel, int i, String tabId, PoiAlbumFragment poiAlbumFragment) {
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(tabId, "tabId");
        this.x = recyclerView;
        this.y = viewModel;
        this.z = i;
        this.A = tabId;
        this.B = poiAlbumFragment;
        this.C = new LinkedHashMap();
        setShowFooter(true);
        this.b = ViewCompat.MEASURED_STATE_MASK;
        this.c = ViewCompat.MEASURED_STATE_MASK;
        LLLLLJIL(R.string.__res_0x7f11226e);
        this.D = -1;
        this.E = -1;
    }
}
