package X;

import Y.ACListenerS3S0201000_4;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.text.SpannableString;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.dmt.ui.common.CenterImageSpan;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.core.listener.DummyImageLoadListener;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.discover.mixfeed.viewholder.SearchTextCopyViewHolder;
import com.ss.android.ugc.aweme.feed.model.search.SearchTextCopyItem;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.08Z2, reason: invalid class name */
/* loaded from: classes45.dex */
public final class C08Z2 extends RecyclerView.Adapter<RecyclerView.ViewHolder> {
    public final List<Integer> a;
    public List<SearchTextCopyItem> b;
    public String c;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemViewType(int i) {
        return i == 0 ? 1 : 2;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        List<SearchTextCopyItem> list = this.b;
        if (list == null) {
            return 1;
        }
        return 1 + list.size();
    }

    public C08Z2(List<Integer> selectedIndexList) {
        Intrinsics.checkNotNullParameter(selectedIndexList, "selectedIndexList");
        this.a = selectedIndexList;
        this.c = "video_type";
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) throws Throwable {
        TextView textView;
        int i2;
        Intrinsics.checkNotNullParameter(parent, "parent");
        if (i != 1) {
            if (i != 2) {
                int i3 = SearchTextCopyViewHolder.e;
                return C2162108Si.LIZ(this.a, parent);
            }
            int i4 = SearchTextCopyViewHolder.e;
            return C2162108Si.LIZ(this.a, parent);
        }
        int i5 = C08Z3.a;
        String cardType = this.c;
        Intrinsics.checkNotNullParameter(cardType, "cardType");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d3135, parent, false);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate != null && (textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.title)) != null) {
            Context context = textView.getContext();
            if (!Intrinsics.areEqual(cardType, "video_type") && Intrinsics.areEqual(cardType, "album_type")) {
                i2 = R.string.__res_0x7f1179bb;
            } else {
                i2 = R.string.__res_0x7f1179ba;
            }
            textView.setText(context.getString(i2));
        }
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        return new C08Z3(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder holder, int i) {
        SearchTextCopyItem searchTextCopyItem;
        float f;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        List<UrlModel> listLIZJ;
        UrlModel urlModel;
        Intrinsics.checkNotNullParameter(holder, "holder");
        if (holder instanceof SearchTextCopyViewHolder) {
            boolean z = true;
            int i2 = i - 1;
            final SearchTextCopyViewHolder searchTextCopyViewHolder = (SearchTextCopyViewHolder) holder;
            List<SearchTextCopyItem> list = this.b;
            String strLIZIZ = null;
            if (list != null) {
                searchTextCopyItem = list.get(i2);
            } else {
                searchTextCopyItem = null;
            }
            List<SearchTextCopyItem> list2 = this.b;
            boolean zBooleanValue = false;
            if (list2 == null || i2 != list2.size() - 1) {
                z = false;
            }
            searchTextCopyViewHolder.b = searchTextCopyItem;
            DmtTextView dmtTextViewH2 = searchTextCopyViewHolder.h2();
            SearchTextCopyItem searchTextCopyItem2 = searchTextCopyViewHolder.b;
            if (searchTextCopyItem2 != null) {
                strLIZIZ = searchTextCopyItem2.LIZIZ();
            }
            dmtTextViewH2.setText(strLIZIZ);
            SearchTextCopyItem searchTextCopyItem3 = searchTextCopyViewHolder.b;
            if (searchTextCopyItem3 != null && (listLIZJ = searchTextCopyItem3.LIZJ()) != null && (urlModel = listLIZJ.get(0)) != null) {
                final int iDip2Px = (int) UIUtils.dip2Px(searchTextCopyViewHolder.itemView.getContext(), 15.0f);
                String uri = urlModel.getUri();
                List<String> urlList = urlModel.getUrlList();
                if (urlList == null) {
                    urlList = CollectionsKt__CollectionsJVMKt.listOf(urlModel.getUri());
                }
                LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(new C2226908hE(uri, urlList));
                lightenImageRequestBuilderLoad.with(searchTextCopyViewHolder.itemView.getContext());
                lightenImageRequestBuilderLoad.resize(iDip2Px, iDip2Px);
                lightenImageRequestBuilderLoad.callerId("SearchTextCopyViewHolder");
                lightenImageRequestBuilderLoad.loadBitmap(new DummyImageLoadListener() { // from class: X.08Yy
                    @Override // com.bytedance.lighten.core.listener.ImageLoadListener
                    public final void onFailed(Throwable th) {
                    }

                    @Override // com.bytedance.lighten.core.listener.ImageLoadListener
                    public final void onCompleted(Bitmap bitmap) {
                        String strLIZIZ2;
                        StringBuilder sb = StringBuilderCache.get();
                        SearchTextCopyItem searchTextCopyItem4 = searchTextCopyViewHolder.b;
                        if (searchTextCopyItem4 != null) {
                            strLIZIZ2 = searchTextCopyItem4.LIZIZ();
                        } else {
                            strLIZIZ2 = null;
                        }
                        sb.append(strLIZIZ2);
                        sb.append(' ');
                        sb.append("tag");
                        SpannableString spannableString = new SpannableString(StringBuilderCache.release(sb));
                        BitmapDrawable bitmapDrawable = new BitmapDrawable(searchTextCopyViewHolder.itemView.getContext().getResources(), bitmap);
                        int i3 = iDip2Px;
                        bitmapDrawable.setBounds(0, 0, i3, i3);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, new CenterImageSpan(bitmapDrawable), spannableString.length() - 3, spannableString.length(), 17);
                        searchTextCopyViewHolder.h2().setText(spannableString);
                    }
                });
            }
            searchTextCopyViewHolder.i2();
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(searchTextCopyViewHolder.itemView, new ACListenerS3S0201000_4(i2, searchTextCopyItem, searchTextCopyViewHolder, 8));
            if (z) {
                f = 30.0f;
            } else {
                f = 0.0f;
            }
            ViewGroup.LayoutParams layoutParams = searchTextCopyViewHolder.itemView.getLayoutParams();
            if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
                marginLayoutParams.bottomMargin = (int) UIUtils.dip2Px(searchTextCopyViewHolder.itemView.getContext(), f);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(searchTextCopyViewHolder.itemView, marginLayoutParams);
            }
            Boolean bool = (Boolean) C2201991Azy.LJ().LJFF(Boolean.TYPE, "text_copy");
            if (bool != null) {
                zBooleanValue = bool.booleanValue();
            }
            if (i2 == 0 && !zBooleanValue) {
                searchTextCopyViewHolder.itemView.callOnClick();
                C2201991Azy.LJ().LJIIJ(Boolean.TRUE, "text_copy");
            }
        }
    }
}
