package X;

import android.content.Intent;
import android.net.Uri;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.StringUtils;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.sdk.chat.location.LocationDetailActivity;
import com.ss.android.ugc.aweme.im.sdk.chat.location.NavigationItemDialog;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import kotlin.TuplesKt;
import kotlin.jvm.internal.ALambdaS553S0200000_28;
import kotlin.jvm.internal.ALambdaS859S0100000_28;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0kC9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1314220kC9 {
    public static final C1314220kC9 LIZ = new C1314220kC9();

    public static void LIZ(LocationDetailActivity context, double d, double d2, String locationName, String addressStr) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(locationName, "locationName");
        Intrinsics.checkNotNullParameter(addressStr, "addressStr");
        ArrayList arrayList = new ArrayList();
        if (C0H7K.LIZIZ("com.autonavi.minimap")) {
            String strLIZ = C0H7K.LIZ("com.autonavi.minimap");
            if (StringUtils.isEmpty(strLIZ)) {
                strLIZ = AppContextManager.INSTANCE.getApplicationContext().getString(R.string.__res_0x7f114406);
                Intrinsics.checkNotNullExpressionValue(strLIZ, "getString(...)");
            }
            StringBuffer stringBuffer = new StringBuffer("amapuri://route/plan/?sourceApplicationcom.rocket.ensurePermission&dlat=");
            stringBuffer.append(String.valueOf(d));
            stringBuffer.append("&dlon=");
            stringBuffer.append(String.valueOf(d2));
            stringBuffer.append("&dev=0");
            if (!StringUtils.isEmpty(locationName)) {
                stringBuffer.append("&dname=");
                stringBuffer.append(locationName);
            }
            Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(stringBuffer.toString()));
            intent.addCategory("android.intent.category.DEFAULT");
            arrayList.add(new C1299400joF(strLIZ, intent));
        }
        if (C0H7K.LIZIZ("com.baidu.BaiduMap")) {
            String strLIZ2 = C0H7K.LIZ("com.baidu.BaiduMap");
            if (StringUtils.isEmpty(strLIZ2)) {
                strLIZ2 = AppContextManager.INSTANCE.getApplicationContext().getString(R.string.__res_0x7f1143fb);
                Intrinsics.checkNotNullExpressionValue(strLIZ2, "getString(...)");
            }
            Intent intent2 = new Intent();
            StringBuffer stringBuffer2 = new StringBuffer("baidumap://map/direction?src=com.rocket.ensurePermission&destination=name:");
            stringBuffer2.append(locationName);
            stringBuffer2.append("|latlng:");
            String str = String.format("%f,%f", Arrays.copyOf(new Object[]{Double.valueOf(d), Double.valueOf(d2)}, 2));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            stringBuffer2.append(str);
            stringBuffer2.append("|addr:");
            stringBuffer2.append(addressStr);
            stringBuffer2.append("&coord_type=gcj02");
            intent2.setData(Uri.parse(stringBuffer2.toString()));
            arrayList.add(new C1299400joF(strLIZ2, intent2));
        }
        if (C0H7K.LIZIZ("com.tencent.map")) {
            String strLIZ3 = C0H7K.LIZ("com.tencent.map");
            if (StringUtils.isEmpty(strLIZ3)) {
                strLIZ3 = AppContextManager.INSTANCE.getApplicationContext().getString(R.string.__res_0x7f114413);
                Intrinsics.checkNotNullExpressionValue(strLIZ3, "getString(...)");
            }
            Intent intent3 = new Intent();
            StringBuffer stringBuffer3 = new StringBuffer("qqmap://map/routeplan?to=");
            stringBuffer3.append(addressStr);
            stringBuffer3.append("&type=bus&referer=com.rocket.ensurePermission&tocoord=");
            String str2 = String.format("%.6f,%.6f", Arrays.copyOf(new Object[]{Double.valueOf(d), Double.valueOf(d2)}, 2));
            Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
            stringBuffer3.append(str2);
            intent3.setData(Uri.parse(stringBuffer3.toString()));
            arrayList.add(new C1299400joF(strLIZ3, intent3));
        }
        if (C0H7K.LIZIZ("com.google.android.apps.maps")) {
            String strLIZ4 = C0H7K.LIZ("com.google.android.apps.maps");
            if (StringUtils.isEmpty(strLIZ4)) {
                strLIZ4 = AppContextManager.INSTANCE.getApplicationContext().getString(R.string.__res_0x7f114407);
                Intrinsics.checkNotNullExpressionValue(strLIZ4, "getString(...)");
            }
            String str3 = String.format("http://maps.google.com/maps?daddr=%f,%f", Arrays.copyOf(new Object[]{Double.valueOf(d), Double.valueOf(d2)}, 2));
            Intrinsics.checkNotNullExpressionValue(str3, "format(...)");
            Intent intent4 = new Intent("android.intent.action.VIEW", Uri.parse(str3));
            intent4.setPackage("com.google.android.apps.maps");
            arrayList.add(new C1299400joF(strLIZ4, intent4));
        }
        if (arrayList.isEmpty()) {
            DmtToast.makeNeutralToast(context, R.string.__res_0x7f11440b).show();
            return;
        }
        if (!(context instanceof FragmentActivity)) {
            return;
        }
        NavigationItemDialog navigationItemDialog = new NavigationItemDialog(context);
        navigationItemDialog.setCancelOption(TuplesKt.to(context.getString(R.string.__res_0x7f113bee), new ALambdaS859S0100000_28(navigationItemDialog, 354)));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            C1299400joF c1299400joF = (C1299400joF) it.next();
            navigationItemDialog.getOptionList().add(TuplesKt.to(c1299400joF.LIZ, new ALambdaS553S0200000_28(context, c1299400joF, 51)));
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(navigationItemDialog);
    }
}
