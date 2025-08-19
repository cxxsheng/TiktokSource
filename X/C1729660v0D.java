package X;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.View;
import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.sdk.DefaultFlavorService;
import com.ss.android.ugc.aweme.im.sdk.utils.IMKevaConfig;
import com.ss.android.ugc.aweme.im.sdk.utils.UpsetSettingsExtHelper;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0v0D, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1729660v0D {
    public static final /* synthetic */ int LIZ = 0;

    public static List LIZ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        ArrayList arrayList = new ArrayList();
        IMKevaConfig.Companion.getClass();
        if (C1750190vXK.LIZ().isDebugSpecificMockContentItemShow()) {
            C1729680v0F c1729680v0F = new C1729680v0F();
            c1729680v0F.LIZ = R.id.k6d;
            c1729680v0F.LIZLLL = R.color.TextPrimary;
            c1729680v0F.LIZIZ = R.drawable.im_once_view_icon;
            String strLJFF = C817760Vvn.LJFF(R.string.__res_0x7f113e4b);
            Intrinsics.checkNotNullExpressionValue(strLJFF, "getString(...)");
            c1729680v0F.LIZJ = strLJFF;
            arrayList.add(new C1729670v0E(c1729680v0F));
            C1729680v0F c1729680v0F2 = new C1729680v0F();
            c1729680v0F2.LIZ = R.id.k6c;
            c1729680v0F2.LIZLLL = R.color.TextPrimary;
            c1729680v0F2.LIZIZ = R.drawable.im_once_view_icon;
            String strLJFF2 = C817760Vvn.LJFF(R.string.__res_0x7f113e4a);
            Intrinsics.checkNotNullExpressionValue(strLJFF2, "getString(...)");
            c1729680v0F2.LIZJ = strLJFF2;
            arrayList.add(new C1729670v0E(c1729680v0F2));
        }
        C1729680v0F c1729680v0F3 = new C1729680v0F();
        c1729680v0F3.LIZ = R.id.k_r_res_0x7f0a4cc8;
        c1729680v0F3.LIZLLL = R.color.TextPrimary;
        c1729680v0F3.LIZIZ = R.drawable.im_once_view_icon;
        String strLJFF3 = C817760Vvn.LJFF(R.string.__res_0x7f1145a9);
        Intrinsics.checkNotNullExpressionValue(strLJFF3, "getString(...)");
        c1729680v0F3.LIZJ = strLJFF3;
        arrayList.add(new C1729670v0E(c1729680v0F3));
        Drawable drawableLJJJJIZL = DefaultFlavorService.LIZIZ().LJJJJIZL(context);
        C1729680v0F c1729680v0F4 = new C1729680v0F();
        c1729680v0F4.LIZ = R.id.k_n_res_0x7f0a4cc4;
        c1729680v0F4.LIZLLL = R.color.TextPrimary;
        c1729680v0F4.LJ = drawableLJJJJIZL;
        String strLJFF4 = C817760Vvn.LJFF(R.string.__res_0x7f114952);
        Intrinsics.checkNotNullExpressionValue(strLJFF4, "getString(...)");
        c1729680v0F4.LIZJ = strLJFF4;
        arrayList.add(new C1729670v0E(c1729680v0F4));
        return arrayList;
    }

    public static boolean LIZIZ(View view, String conversationId, boolean z) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        int id = view.getId();
        if (id == R.id.k6d) {
            IMLog.i("OnceSeeMode choose mock message send");
            UpsetSettingsExtHelper.LIZJ(conversationId, CollectionsKt__CollectionsKt.mutableListOf(new C1858430yLu("a:send_button_choose_mock_message", "2")), null, 12);
            return false;
        }
        if (id == R.id.k6c) {
            IMLog.i("OnceSeeMode choose mock message receive");
            UpsetSettingsExtHelper.LIZJ(conversationId, CollectionsKt__CollectionsKt.mutableListOf(new C1858430yLu("a:send_button_choose_mock_message", "3")), null, 12);
            return false;
        }
        if (id == R.id.k_r_res_0x7f0a4cc8) {
            if (z) {
                IMLog.i("OnceSeeMode choose image once");
                UpsetSettingsExtHelper.LIZJ(conversationId, CollectionsKt__CollectionsKt.mutableListOf(new C1858430yLu("a:once_view_btn_image", ProfileManager.VERSION)), null, 12);
                return true;
            }
            IMLog.i("OnceSeeMode choose text once");
            UpsetSettingsExtHelper.LIZJ(conversationId, CollectionsKt__CollectionsKt.mutableListOf(new C1858430yLu("a:once_view_btn", ProfileManager.VERSION)), null, 12);
            return true;
        }
        if (id == R.id.k_n_res_0x7f0a4cc4) {
            if (z) {
                IMLog.i("OnceSeeMode choose image normal");
                UpsetSettingsExtHelper.LIZJ(conversationId, CollectionsKt__CollectionsKt.mutableListOf(new C1858430yLu("a:once_view_btn_image", "0")), null, 12);
                return false;
            }
            IMLog.i("OnceSeeMode choose text normal");
            UpsetSettingsExtHelper.LIZJ(conversationId, CollectionsKt__CollectionsKt.mutableListOf(new C1858430yLu("a:once_view_btn", "0")), null, 12);
        }
        return false;
    }
}
