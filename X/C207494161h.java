package X;

import Y.ACListenerS79S0100000_42;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.text.TextUtils;
import android.util.ArrayMap;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.amap.api.location.CoordinateConverter;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.bpea.entry.api.appjump.AppJumpEntry;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedane.aweme.map.api.data.RoutePlan;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.ss.android.common.util.ToolUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.poi.coordinate.PoiCoordinate;
import com.ss.android.ugc.aweme.poi.settings.PoiSetting;
import com.ss.android.ugc.aweme.poi.utils.ThirdMapNaviHelper;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;

/* renamed from: X.161h, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C207494161h {
    public static String LIZ(long j) {
        String str;
        long jCurrentTimeMillis = System.currentTimeMillis();
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy", Locale.getDefault());
        if (TextUtils.equals(simpleDateFormat.format(Long.valueOf(j)), simpleDateFormat.format(Long.valueOf(jCurrentTimeMillis)))) {
            str = "MM.dd";
        } else {
            str = "yyyy.MM.dd";
        }
        return new SimpleDateFormat(str, Locale.getDefault()).format(Long.valueOf(j));
    }

    public static boolean LIZIZ(double d, double d2) {
        if (Math.abs(d) <= 90.0d && Math.abs(d2) <= 180.0d && d != 0.0d && d2 != 0.0d) {
            return true;
        }
        return false;
    }

    public static void LIZJ(final Context context, double d, double d2, final RoutePlan routePlan, final String str) {
        String string;
        ArrayMap<String, ThirdMapNaviHelper.MapType> arrayMap = ThirdMapNaviHelper.LIZ;
        final ArrayList arrayList = new ArrayList();
        PoiSetting poiSettingLIZ = C16KL.LIZ();
        boolean z = false;
        if (poiSettingLIZ != null && poiSettingLIZ.LJJIFFI() != null) {
            List<String> listLJJIFFI = poiSettingLIZ.LJJIFFI();
            ArrayList arrayList2 = new ArrayList();
            for (ThirdMapNaviHelper.MapType mapType : ThirdMapNaviHelper.MapType.values()) {
                if (ToolUtils.isInstalledApp(context, mapType.name)) {
                    arrayList2.add(mapType);
                }
            }
            for (String str2 : listLJJIFFI) {
                Iterator it = arrayList2.iterator();
                while (it.hasNext()) {
                    ThirdMapNaviHelper.MapType mapType2 = (ThirdMapNaviHelper.MapType) it.next();
                    if (mapType2.equals(ThirdMapNaviHelper.LIZ.get(str2))) {
                        arrayList.add(mapType2);
                    }
                }
            }
        } else {
            for (ThirdMapNaviHelper.MapType mapType3 : ThirdMapNaviHelper.MapType.values()) {
                if (ToolUtils.isInstalledApp(context, mapType3.name)) {
                    arrayList.add(mapType3);
                }
            }
        }
        if (arrayList.size() == 0) {
            DmtToast.makeNegativeToast(context, R.string.__res_0x7f116a36).show();
            return;
        }
        final double[] dArr = {d, d2};
        ArrayMap<String, ThirdMapNaviHelper.MapType> arrayMap2 = ThirdMapNaviHelper.LIZ;
        int size = arrayList.size();
        String[] strArr = new String[size];
        Iterator it2 = arrayList.iterator();
        int i = 0;
        while (it2.hasNext()) {
            int i2 = C207496161j.LIZ[((ThirdMapNaviHelper.MapType) it2.next()).ordinal()];
            if (i2 != 1) {
                if (i2 != 2) {
                    if (i2 != 3) {
                        if (i2 != 4) {
                            string = "";
                        } else {
                            string = context.getString(R.string.__res_0x7f11568f);
                        }
                    } else {
                        string = context.getString(R.string.__res_0x7f115690);
                    }
                } else {
                    string = context.getString(R.string.__res_0x7f11568d);
                }
            } else {
                string = context.getString(R.string.__res_0x7f11568e);
            }
            strArr[i] = string;
            i++;
        }
        final BottomSheetDialog bottomSheetDialog = new BottomSheetDialog(context);
        bottomSheetDialog.setContentView(R.layout.__res_0x7f0d28bf);
        ViewGroup viewGroup = (ViewGroup) bottomSheetDialog.findViewById(R.id.t6n);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(viewGroup);
        final int i3 = 0;
        while (i3 < size) {
            TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d2934, viewGroup, z);
            textView.setText(strArr[i3]);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView, new View.OnClickListener() { // from class: X.161i
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    String str3;
                    String str4;
                    String str5;
                    Context context2 = context;
                    List list = arrayList;
                    int i4 = i3;
                    double[] dArr2 = dArr;
                    RoutePlan routePlan2 = routePlan;
                    String str6 = str;
                    BottomSheetDialog bottomSheetDialog2 = bottomSheetDialog;
                    ThirdMapNaviHelper.MapType mapType4 = (ThirdMapNaviHelper.MapType) list.get(i4);
                    double d3 = dArr2[0];
                    double d4 = dArr2[1];
                    ArrayMap<String, ThirdMapNaviHelper.MapType> arrayMap3 = ThirdMapNaviHelper.LIZ;
                    int i5 = C207496161j.LIZ[mapType4.ordinal()];
                    if (i5 != 1) {
                        if (i5 != 2) {
                            if (i5 != 3) {
                                if (i5 == 4) {
                                    PoiCoordinate poiCoordinateLIZ = ThirdMapNaviHelper.LIZ(d3, d4);
                                    if (CoordinateConverter.isAMapDataAvailable(poiCoordinateLIZ.LIZ, poiCoordinateLIZ.LIZIZ)) {
                                        ThirdMapNaviHelper.LIZIZ(context2, str6, poiCoordinateLIZ.LIZ, poiCoordinateLIZ.LIZIZ);
                                    } else {
                                        ThirdMapNaviHelper.LIZIZ(context2, str6, d3, d4);
                                    }
                                }
                            } else {
                                PoiCoordinate poiCoordinateLIZ2 = ThirdMapNaviHelper.LIZ(d3, d4);
                                double d5 = poiCoordinateLIZ2.LIZ;
                                double d6 = poiCoordinateLIZ2.LIZIZ;
                                int i6 = C207496161j.LIZIZ[routePlan2.ordinal()];
                                if (i6 != 1) {
                                    if (i6 != 2) {
                                        if (i6 != 3) {
                                            str5 = "drive";
                                        } else {
                                            str5 = "bike";
                                        }
                                    } else {
                                        str5 = "bus";
                                    }
                                } else {
                                    str5 = "walk";
                                }
                                AppJumpEntry.startActivity(context2, new Intent("android.intent.action.VIEW", Uri.parse(String.format(context2.getResources().getString(R.string.__res_0x7f116ad8), str5, str6, String.valueOf(d5), String.valueOf(d6)))), TokenCert.with("bpea-poi_jump_to_tencent_map"));
                            }
                        } else {
                            int i7 = C207496161j.LIZIZ[routePlan2.ordinal()];
                            if (i7 != 1) {
                                if (i7 != 2) {
                                    if (i7 != 3) {
                                        str4 = "driving";
                                    } else {
                                        str4 = "riding";
                                    }
                                } else {
                                    str4 = "transit";
                                }
                            } else {
                                str4 = "walking";
                            }
                            AppJumpEntry.startActivity(context2, new Intent("android.intent.action.VIEW", Uri.parse(String.format(context2.getResources().getString(R.string.__res_0x7f11688a), str4, str6, String.valueOf(d3), String.valueOf(d4)))), TokenCert.with("bpea-poi_jump_to_baidu_map"));
                        }
                    } else {
                        PoiCoordinate poiCoordinateLIZ3 = ThirdMapNaviHelper.LIZ(d3, d4);
                        double d7 = poiCoordinateLIZ3.LIZ;
                        double d8 = poiCoordinateLIZ3.LIZIZ;
                        int i8 = C207496161j.LIZIZ[routePlan2.ordinal()];
                        if (i8 != 1) {
                            if (i8 != 2) {
                                if (i8 != 3) {
                                    str3 = "0";
                                } else {
                                    str3 = "3";
                                }
                            } else {
                                str3 = ProfileManager.VERSION;
                            }
                        } else {
                            str3 = "2";
                        }
                        AppJumpEntry.startActivity(context2, new Intent("android.intent.action.VIEW", Uri.parse(String.format(context2.getResources().getString(R.string.__res_0x7f116967), String.valueOf(d7), String.valueOf(d8), str6, str3))), TokenCert.with("bpea-poi_jump_to_gaode_map"));
                    }
                    bottomSheetDialog2.cancel();
                }
            });
            viewGroup.addView(textView);
            View view = new View(context);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, new LinearLayout.LayoutParams(-1, (int) UIUtils.dip2Px(context, 0.5f)));
            view.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(context.getResources(), R.color.LineReverse2));
            viewGroup.addView(view);
            i3++;
            arrayList = arrayList;
            z = false;
        }
        View view2 = new View(context);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view2, new LinearLayout.LayoutParams(-1, (int) UIUtils.dip2Px(context, 8.0f)));
        view2.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(context.getResources(), R.color.LineReverse2));
        viewGroup.addView(view2);
        TextView textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d2934, viewGroup, z);
        textView2.setText(context.getResources().getString(R.string.__res_0x7f1169f5));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView2, new ACListenerS79S0100000_42(bottomSheetDialog, 56));
        viewGroup.addView(textView2);
        GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(bottomSheetDialog);
    }
}
