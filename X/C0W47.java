package X;

import android.content.res.Resources;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.ies.abmock.SettingsManager;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.familiar.service.BrandService;
import com.ss.android.ugc.aweme.memories.cloudAlbum.CloudAlbumManager;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0W47, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0W47 extends RecyclerView.ViewHolder {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0W47(View itemView, int i) throws Resources.NotFoundException {
        String stringValue;
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.sem);
        if (i != 2) {
            if (i != 10) {
                if (i != 16) {
                    stringValue = "";
                } else {
                    stringValue = itemView.getContext().getString(R.string.__res_0x7f116dd9);
                }
            } else {
                CloudAlbumManager.LIZ.getClass();
                if (CloudAlbumManager.LIZJ()) {
                    stringValue = itemView.getContext().getResources().getString(R.string.__res_0x7f117021);
                } else {
                    stringValue = BrandService.INSTANCE.getString(SettingsManager.getInstance().getStringValue("profile_private_tab_notification", "只有你能看到设为私密的作品和过期的{social_brand}"));
                }
            }
        } else {
            stringValue = SettingsManager.getInstance().getStringValue("profile_favorite_tab_notification", "只有你能看到自己的喜欢列表");
            Intrinsics.checkNotNullExpressionValue(stringValue, "getStringValue(...)");
        }
        textView.setText(stringValue);
        ViewGroup.LayoutParams layoutParams = itemView.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type androidx.recyclerview.widget.GridLayoutManager.LayoutParams");
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        marginLayoutParams.leftMargin = UnitUtils.dp2px(8.0d);
        marginLayoutParams.rightMargin = UnitUtils.dp2px(8.0d);
        marginLayoutParams.topMargin = UnitUtils.dp2px(8.0d);
        marginLayoutParams.bottomMargin = UnitUtils.dp2px(4.0d);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(itemView, marginLayoutParams);
        itemView.setBackground(ContextCompat.getDrawable(itemView.getContext(), R.drawable.__res_0x7f084f69));
    }
}
