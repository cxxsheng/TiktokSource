package X;

import Y.ACListenerS16S0200000_2;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.common.adapter.BaseAdapter;
import com.ss.android.ugc.aweme.im.group.impl.business.create.publc.ActiveGroupItemModel;
import com.ss.android.ugc.aweme.im.group.impl.business.create.publc.PublicGroupItemViewHolder;
import com.ss.android.ugc.aweme.im.sdk.common.FrescoLoadParams;
import com.ss.android.ugc.aweme.im.sdk.common.ImFrescoHelper;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0LmC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C557010LmC extends BaseAdapter<ActiveGroupItemModel> {
    public Function1<? super ActiveGroupItemModel, Unit> x;

    @Override // com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public final RecyclerView.ViewHolder onCreateBasicViewHolder(ViewGroup parent, int i) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        return new PublicGroupItemViewHolder(parent);
    }

    @Override // com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public final void onBindBasicViewHolder(RecyclerView.ViewHolder viewHolder, int i) throws Resources.NotFoundException {
        PublicGroupItemViewHolder publicGroupItemViewHolder;
        int iIntValue;
        List<T> list = this.mItems;
        Intrinsics.checkNotNullExpressionValue(list, "getData(...)");
        ActiveGroupItemModel activeGroupItemModel = (ActiveGroupItemModel) CollectionsKt___CollectionsKt.getOrNull(list, i);
        if (activeGroupItemModel != null && (viewHolder instanceof PublicGroupItemViewHolder) && (publicGroupItemViewHolder = (PublicGroupItemViewHolder) viewHolder) != null) {
            Function1<? super ActiveGroupItemModel, Unit> function1 = this.x;
            Object value = publicGroupItemViewHolder.e.getValue();
            Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener((View) value, new ACListenerS16S0200000_2(function1, activeGroupItemModel, 679));
            Object value2 = publicGroupItemViewHolder.d.getValue();
            Intrinsics.checkNotNullExpressionValue(value2, "getValue(...)");
            ((View) value2).setVisibility(8);
            Object value3 = publicGroupItemViewHolder.b.getValue();
            Intrinsics.checkNotNullExpressionValue(value3, "getValue(...)");
            TextView textView = (TextView) value3;
            StringBuilder sb = StringBuilderCache.get();
            sb.append(activeGroupItemModel.getGroupName());
            sb.append('(');
            Integer groupCount = activeGroupItemModel.getGroupCount();
            if (groupCount != null) {
                iIntValue = groupCount.intValue();
            } else {
                iIntValue = 0;
            }
            sb.append(iIntValue);
            sb.append(')');
            textView.setText(StringBuilderCache.release(sb));
            Object value4 = publicGroupItemViewHolder.c.getValue();
            Intrinsics.checkNotNullExpressionValue(value4, "getValue(...)");
            TextView textView2 = (TextView) value4;
            String subTitle = activeGroupItemModel.getSubTitle();
            if (subTitle == null) {
                subTitle = "";
            }
            textView2.setText(subTitle);
            Object value5 = publicGroupItemViewHolder.c.getValue();
            Intrinsics.checkNotNullExpressionValue(value5, "getValue(...)");
            ((View) value5).setVisibility(0);
            Object value6 = publicGroupItemViewHolder.a.getValue();
            Intrinsics.checkNotNullExpressionValue(value6, "getValue(...)");
            C555440Ljf c555440Ljf = new C555440Ljf((ImageView) value6);
            c555440Ljf.LIZ("cause_PublicGroupItemViewHolder");
            c555440Ljf.LIZ.LIZLLL = activeGroupItemModel.getGroupIcon();
            Object value7 = publicGroupItemViewHolder.a.getValue();
            Intrinsics.checkNotNullExpressionValue(value7, "getValue(...)");
            Drawable drawable = ((View) value7).getContext().getResources().getDrawable(R.drawable.im_ic_img_signin_defaultavatar);
            FrescoLoadParams frescoLoadParams = c555440Ljf.LIZ;
            frescoLoadParams.LJJIIZ = drawable;
            ImFrescoHelper.loadFresco(frescoLoadParams);
        }
    }
}
