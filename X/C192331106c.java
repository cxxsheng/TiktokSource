package X;

import android.content.Context;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.profile.model.CardEntry;
import com.ss.android.ugc.aweme.profile.model.EditPageInfoStruct;
import com.ss.android.ugc.aweme.setting.TiktokSkinHelper;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.106c, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C192331106c extends RecyclerView.Adapter<C192332106d> {
    public final List<CardEntry> a = new ArrayList();

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return ((ArrayList) this.a).size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        Context context = parent.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        return new C192332106d(new C1108704Fe(context, true, 0, 4));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        String str;
        String str2;
        List<String> urlList;
        C192332106d holder = (C192332106d) viewHolder;
        Intrinsics.checkNotNullParameter(holder, "holder");
        C1108704Fe c1108704Fe = holder.a;
        DmtTextView title = c1108704Fe.getTitle();
        EditPageInfoStruct editPageInfoStruct = ((CardEntry) ((ArrayList) this.a).get(i)).editPageInfo;
        UrlModel urlModel = null;
        if (editPageInfoStruct != null) {
            str = editPageInfoStruct.title;
        } else {
            str = null;
        }
        title.setText(str);
        DmtTextView subTitle = c1108704Fe.getSubTitle();
        EditPageInfoStruct editPageInfoStruct2 = ((CardEntry) ((ArrayList) this.a).get(i)).editPageInfo;
        if (editPageInfoStruct2 != null) {
            str2 = editPageInfoStruct2.subtitle;
        } else {
            str2 = null;
        }
        subTitle.setText(str2);
        if (TiktokSkinHelper.isNightMode()) {
            EditPageInfoStruct editPageInfoStruct3 = ((CardEntry) ((ArrayList) this.a).get(i)).editPageInfo;
            if (editPageInfoStruct3 != null) {
                urlModel = editPageInfoStruct3.iconUrlDark;
            }
        } else {
            EditPageInfoStruct editPageInfoStruct4 = ((CardEntry) ((ArrayList) this.a).get(i)).editPageInfo;
            if (editPageInfoStruct4 != null) {
                urlModel = editPageInfoStruct4.iconUrlLight;
            }
        }
        if (urlModel != null && (urlList = urlModel.getUrlList()) != null && !urlList.isEmpty()) {
            List<String> urlList2 = urlModel.getUrlList();
            if (urlList2 != null) {
                if (!(urlList2 instanceof Collection) || !urlList2.isEmpty()) {
                    for (String str3 : urlList2) {
                        if (str3 == null || str3.length() == 0) {
                        }
                    }
                }
            }
            LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(C2227308hI.LIZ(urlModel));
            int iconSize = c1108704Fe.getIconSize();
            int iconSize2 = c1108704Fe.getIconSize();
            lightenImageRequestBuilderLoad.LJIILIIL = iconSize;
            lightenImageRequestBuilderLoad.LJIILJJIL = iconSize2;
            lightenImageRequestBuilderLoad.LJIJI = R.drawable.__res_0x7f0826b6;
            lightenImageRequestBuilderLoad.into(c1108704Fe.getIcon());
            lightenImageRequestBuilderLoad.display();
            return;
        }
        LightenImageRequestBuilder lightenImageRequestBuilderLoad2 = Lighten.load(R.drawable.__res_0x7f0826b6);
        int iconSize3 = c1108704Fe.getIconSize();
        int iconSize4 = c1108704Fe.getIconSize();
        lightenImageRequestBuilderLoad2.LJIILIIL = iconSize3;
        lightenImageRequestBuilderLoad2.LJIILJJIL = iconSize4;
        lightenImageRequestBuilderLoad2.LJIJI = R.drawable.__res_0x7f0826b6;
        lightenImageRequestBuilderLoad2.into(c1108704Fe.getIcon());
        lightenImageRequestBuilderLoad2.display();
    }
}
