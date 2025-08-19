package com.bytedance.android.gamecp.business.download;

import X.C0WPS;
import X.C11TG;
import X.C11TO;
import X.C19540711Qk;
import X.C19542011Qx;
import X.C19545211Sd;
import X.C19604511gG;
import X.C19604711gI;
import X.C19605711gS;
import X.C19694311uk;
import X.C826900WPd;
import Y.ACListenerS17S0200000_3;
import Y.ACListenerS40S0100000_2;
import android.content.Context;
import android.os.Bundle;
import android.text.SpannableStringBuilder;
import android.text.style.ForegroundColorSpan;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.gamecp.business.BaseGamePromoteDialogV2;
import com.bytedance.android.gamecp.common.track.GPCommonFilterName;
import com.bytedance.android.gamecp.common.track.GamecpTracker;
import com.bytedance.android.gamecp.common.track.TrackRegisterStrategy;
import com.bytedance.android.gamecp.common.track.filter.GameInfoFilter;
import com.bytedance.android.gamecp.host_api.HostProxy;
import com.bytedance.android.gamecp.host_api.model.Room;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.io.IOUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.R;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONObject;

/* loaded from: classes35.dex */
public final class FileCacheCleanDialog extends BaseGamePromoteDialogV2 {
    public static final C19604511gG Companion = new Object() { // from class: X.11gG
    };
    public TextView apkDeleteBtn;
    public ConstraintLayout buttonContainer;
    public TextView cancel;
    public ImageView close;
    public TextView confirm;
    public TextView deleteApkSize;
    public final C19545211Sd downloadInfo;
    public final ArrayList<C19545211Sd> downloadedList;
    public ImageView icon;
    public ConstraintLayout installPkgContainer;
    public boolean isDeleteApk;
    public final Boolean isFromInstall;
    public TextView needSpace;
    public TextView openSetting;
    public ConstraintLayout openSettingContainer;
    public String pageName;
    public ProgressBar progress;
    public final long sumBytes;
    public final int type;

    @Override // com.bytedance.android.gamecp.business.BaseGamePromoteDialogV2
    public boolean enableSlide() {
        return true;
    }

    @Override // com.bytedance.android.gamecp.business.BaseGamePromoteDialogV2
    public int getLayoutId() {
        return R.layout.__res_0x7f0d13bd;
    }

    public final C19545211Sd getDownloadInfo() {
        return this.downloadInfo;
    }

    public final int getType() {
        return this.type;
    }

    @Override // com.bytedance.android.gamecp.business.BaseGamePromoteDialogV2
    public int[] initDialogSize() {
        return new int[]{-1, C826900WPd.LIZIZ(300.0f), C826900WPd.LIZIZ(393.0f), -1};
    }

    @Override // com.bytedance.android.gamecp.business.BaseGamePromoteDialogV2
    public boolean isBgDim() {
        boolean z;
        Room roomLIZJ = HostProxy.getHostService().getLiveService().LIZJ();
        if (roomLIZJ != null && roomLIZJ.getId() > 0) {
            z = true;
        } else {
            z = false;
        }
        return !z;
    }

    public final void deleteApk() {
        ArrayList<C19545211Sd> arrayList = this.downloadedList;
        if (arrayList != null) {
            Iterator<C19545211Sd> it = arrayList.iterator();
            Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
            while (it.hasNext()) {
                C19540711Qk.LIZ.LIZIZ(getContext(), it.next());
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v109 */
    /* JADX WARN: Type inference failed for: r0v44 */
    /* JADX WARN: Type inference failed for: r0v45, types: [T, java.lang.Double] */
    @Override // com.bytedance.android.gamecp.business.BaseGamePromoteDialogV2
    public void initView() {
        double dLIZIZ;
        ?? ValueOf;
        T tValueOf;
        C19542011Qx c19542011Qx;
        long jDoubleValue;
        String str;
        Object layoutParams;
        C19542011Qx c19542011Qx2;
        View viewFindViewById;
        if (C0WPS.LIZ() && (viewFindViewById = findViewById(R.id.doj)) != null) {
            viewFindViewById.setBackground(C826900WPd.LJFF(R.drawable.__res_0x7f08227f));
        }
        this.icon = (ImageView) findViewById(R.id.mzu);
        this.installPkgContainer = (ConstraintLayout) findViewById(R.id.do7);
        this.cancel = (TextView) findViewById(R.id._1_r_res_0x7f0ab7d7);
        this.confirm = (TextView) findViewById(R.id._1_s_res_0x7f0ab7d8);
        this.close = (ImageView) findViewById(R.id.mzt);
        TextView textView = this.confirm;
        if (textView != null) {
            textView.setVisibility(0);
        }
        this.openSettingContainer = (ConstraintLayout) findViewById(R.id.do8);
        this.apkDeleteBtn = (TextView) findViewById(R.id._1_t_res_0x7f0ab7d9);
        this.progress = (ProgressBar) findViewById(R.id._1_u_res_0x7f0ab7da);
        this.openSetting = (TextView) findViewById(R.id._1_y_res_0x7f0ab7de);
        this.deleteApkSize = (TextView) findViewById(R.id._1_w_res_0x7f0ab7dc);
        this.needSpace = (TextView) findViewById(R.id._1_p_res_0x7f0ab7d5);
        this.buttonContainer = (ConstraintLayout) findViewById(R.id.do5);
        TextView textView2 = this.deleteApkSize;
        if (textView2 != null) {
            C11TO c11to = C11TO.LIZ;
            long j = this.sumBytes;
            c11to.getClass();
            textView2.setText(C11TO.LIZJ(j));
        }
        if (Intrinsics.areEqual(this.isFromInstall, Boolean.TRUE)) {
            dLIZIZ = C11TG.LIZ.getValue().LIZIZ() - 1;
        } else {
            dLIZIZ = C11TG.LIZ.getValue().LIZIZ();
        }
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        C19545211Sd c19545211Sd = this.downloadInfo;
        ViewGroup.MarginLayoutParams marginLayoutParams = null;
        if (c19545211Sd != null && (c19542011Qx2 = c19545211Sd.LJLJJLL) != null) {
            ValueOf = Double.valueOf((c19542011Qx2.LIZIZ * dLIZIZ) - IOUtils.getAvailableBytes(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalStorageDirectory().getPath()));
        } else {
            ValueOf = 0;
        }
        objectRef.element = ValueOf;
        if (ValueOf == 0 || ValueOf.doubleValue() < 0.0d) {
            C19545211Sd c19545211Sd2 = this.downloadInfo;
            if (c19545211Sd2 != null && (c19542011Qx = c19545211Sd2.LJLJJLL) != null) {
                tValueOf = Double.valueOf(c19542011Qx.LIZIZ * C11TG.LIZ.getValue().LIZIZ());
            } else {
                tValueOf = 0;
            }
            objectRef.element = tValueOf;
        }
        Double d = (Double) objectRef.element;
        if (d != null) {
            jDoubleValue = (long) d.doubleValue();
        } else {
            jDoubleValue = 0;
        }
        calculateSpace(jDoubleValue);
        TextView textView3 = this.cancel;
        if (textView3 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView3, new ACListenerS40S0100000_2(this, 74));
        }
        ImageView imageView = this.close;
        if (imageView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView, new ACListenerS40S0100000_2(this, 75));
        }
        TextView textView4 = this.openSetting;
        if (textView4 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView4, new ACListenerS40S0100000_2(this, 76));
        }
        TextView textView5 = this.apkDeleteBtn;
        if (textView5 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView5, new ACListenerS17S0200000_3(this, objectRef, 5));
        }
        TextView textView6 = this.confirm;
        if (textView6 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView6, new ACListenerS40S0100000_2(this, 77));
        }
        int i = this.type;
        if (i != 1) {
            if (i != 2) {
                if (i == 3) {
                    this.pageName = "no_cache_clean_page";
                    ImageView imageView2 = this.icon;
                    if (imageView2 != null) {
                        imageView2.setVisibility(0);
                    }
                    ConstraintLayout constraintLayout = this.installPkgContainer;
                    if (constraintLayout != null) {
                        constraintLayout.setVisibility(8);
                    }
                    TextView textView7 = this.cancel;
                    if (textView7 != null) {
                        textView7.setVisibility(0);
                    }
                    ConstraintLayout constraintLayout2 = this.openSettingContainer;
                    if (constraintLayout2 != null) {
                        constraintLayout2.setVisibility(8);
                    }
                    ConstraintLayout constraintLayout3 = this.buttonContainer;
                    if (constraintLayout3 != null) {
                        layoutParams = constraintLayout3.getLayoutParams();
                    } else {
                        layoutParams = null;
                    }
                    if ((layoutParams instanceof ConstraintLayout.LayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
                        marginLayoutParams.topMargin = C826900WPd.LIZIZ(21.0f);
                    }
                    ConstraintLayout constraintLayout4 = this.buttonContainer;
                    if (constraintLayout4 != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(constraintLayout4, marginLayoutParams);
                    }
                }
            } else {
                this.pageName = "cache_insufficient_clean_page";
                ImageView imageView3 = this.icon;
                if (imageView3 != null) {
                    imageView3.setVisibility(8);
                }
                ConstraintLayout constraintLayout5 = this.installPkgContainer;
                if (constraintLayout5 != null) {
                    constraintLayout5.setVisibility(0);
                }
                TextView textView8 = this.cancel;
                if (textView8 != null) {
                    textView8.setVisibility(8);
                }
                ConstraintLayout constraintLayout6 = this.openSettingContainer;
                if (constraintLayout6 != null) {
                    constraintLayout6.setVisibility(8);
                }
                TextView textView9 = this.apkDeleteBtn;
                if (textView9 != null) {
                    textView9.setVisibility(0);
                }
            }
            str = "enter_system_clean";
        } else {
            this.pageName = "cache_enough_clean_page";
            ImageView imageView4 = this.icon;
            if (imageView4 != null) {
                imageView4.setVisibility(8);
            }
            ConstraintLayout constraintLayout7 = this.installPkgContainer;
            if (constraintLayout7 != null) {
                constraintLayout7.setVisibility(0);
            }
            TextView textView10 = this.cancel;
            if (textView10 != null) {
                textView10.setVisibility(8);
            }
            ConstraintLayout constraintLayout8 = this.openSettingContainer;
            if (constraintLayout8 != null) {
                constraintLayout8.setVisibility(0);
            }
            TextView textView11 = this.apkDeleteBtn;
            if (textView11 != null) {
                textView11.setVisibility(8);
            }
            TextView textView12 = this.confirm;
            if (textView12 != null) {
                textView12.setText(C826900WPd.LJIIJ(R.string.__res_0x7f11354d));
            }
            TextView textView13 = this.confirm;
            if (textView13 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView13, new ACListenerS40S0100000_2(this, 78));
            }
            str = "release_space";
        }
        TextView textView14 = this.confirm;
        if (textView14 != null) {
            GamecpTracker gamecpTracker = GamecpTracker.LIZ;
            GamecpTracker.LJIIZILJ(textView14, str, MapsKt__MapsKt.emptyMap(), new TrackRegisterStrategy() { // from class: X.11gD
                @Override // com.bytedance.android.gamecp.common.track.TrackRegisterStrategy
                public final int getAutoReportStrategy() {
                    return 4;
                }
            }, false, 48);
        }
        TextView textView15 = this.openSetting;
        if (textView15 != null) {
            GamecpTracker gamecpTracker2 = GamecpTracker.LIZ;
            GamecpTracker.LJIIZILJ(textView15, "enter_system_clean", MapsKt__MapsKt.emptyMap(), new TrackRegisterStrategy() { // from class: X.11gE
                @Override // com.bytedance.android.gamecp.common.track.TrackRegisterStrategy
                public final int getAutoReportStrategy() {
                    return 4;
                }
            }, false, 48);
        }
        TextView textView16 = this.apkDeleteBtn;
        if (textView16 != null) {
            GamecpTracker gamecpTracker3 = GamecpTracker.LIZ;
            GamecpTracker.LJIIZILJ(textView16, "clean", MapsKt__MapsKt.emptyMap(), new TrackRegisterStrategy() { // from class: X.11gF
                @Override // com.bytedance.android.gamecp.common.track.TrackRegisterStrategy
                public final int getAutoReportStrategy() {
                    return 4;
                }
            }, false, 48);
        }
    }

    @Override // com.bytedance.android.gamecp.business.BaseGamePromoteDialogV2, com.google.android.material.bottomsheet.BottomSheetDialog, androidx.appcompat.app.AppCompatDialog, android.app.Dialog
    public void onCreate(Bundle bundle) throws Throwable {
        ViewGroup.LayoutParams layoutParams;
        super.onCreate(bundle);
        if (C0WPS.LIZ()) {
            View viewFindViewById = findViewById(R.id.doj);
            FrameLayout.LayoutParams layoutParams2 = null;
            if (viewFindViewById != null) {
                layoutParams = viewFindViewById.getLayoutParams();
            } else {
                layoutParams = null;
            }
            if ((layoutParams instanceof FrameLayout.LayoutParams) && (layoutParams2 = (FrameLayout.LayoutParams) layoutParams) != null) {
                layoutParams2.bottomMargin = C826900WPd.LIZIZ(14.0f);
                layoutParams2.rightMargin = C826900WPd.LIZIZ(14.0f);
            }
            if (viewFindViewById != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewFindViewById, layoutParams2);
            }
        }
    }

    public final void calculateSpace(long j) {
        String strLJIIJ = C826900WPd.LJIIJ(R.string.__res_0x7f113550);
        Intrinsics.checkNotNullExpressionValue(strLJIIJ, "getString(...)");
        C11TO.LIZ.getClass();
        String str = String.format(strLJIIJ, Arrays.copyOf(new Object[]{C11TO.LIZJ(j)}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
        spannableStringBuilder.setSpan(new ForegroundColorSpan(C826900WPd.LIZJ(R.color.__res_0x7f060ce7)), StringsKt__StringsKt.indexOf$default((CharSequence) spannableStringBuilder, " ", 0, false, 4, (Object) null), StringsKt__StringsKt.lastIndexOf$default((CharSequence) spannableStringBuilder, " ", spannableStringBuilder.length(), false, 4, (Object) null), 17);
        TextView textView = this.needSpace;
        if (textView != null) {
            textView.setText(spannableStringBuilder);
        }
    }

    @Override // com.bytedance.android.gamecp.business.BaseGamePromoteDialogV2
    public void initTrack(View pageView) {
        boolean z;
        String str;
        String strOptString;
        String strOptString2;
        Integer numValueOf;
        Intrinsics.checkNotNullParameter(pageView, "pageView");
        super.initTrack(pageView);
        HashMap map = new HashMap();
        C19604711gI c19604711gI = new C19604711gI();
        GameInfoFilter gameInfoFilter = new GameInfoFilter();
        HashMap map2 = new HashMap();
        HashMap map3 = new HashMap();
        HashMap map4 = new HashMap();
        GamecpTracker gamecpTracker = GamecpTracker.LIZ;
        GamecpTracker.LIZLLL(map4);
        if (map4.size() > 0) {
            z = true;
        } else {
            z = false;
        }
        C19694311uk c19694311uk = null;
        if (!z) {
            try {
                C19545211Sd c19545211Sd = this.downloadInfo;
                if (c19545211Sd == null || (str = c19545211Sd.LJJLIIIJLJLI) == null) {
                    str = "";
                }
                JSONObject jSONObject = new JSONObject(str);
                JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("dygame_info");
                String strOptString3 = jSONObject.optString("game_id");
                if (strOptString3 != null && strOptString3.length() != 0) {
                    strOptString = jSONObject.optString("game_id");
                } else {
                    C19545211Sd c19545211Sd2 = this.downloadInfo;
                    if (c19545211Sd2 != null) {
                        strOptString = c19545211Sd2.LJIIJ;
                    } else {
                        strOptString = null;
                    }
                }
                String strOptString4 = jSONObject.optString("game_name");
                if (strOptString4 != null && strOptString4.length() != 0) {
                    strOptString2 = jSONObject.optString("game_name");
                } else {
                    C19545211Sd c19545211Sd3 = this.downloadInfo;
                    if (c19545211Sd3 != null) {
                        strOptString2 = c19545211Sd3.LJJJJZI;
                    } else {
                        strOptString2 = null;
                    }
                }
                map3.put("game_id", strOptString);
                map3.put("game_name", strOptString2);
                if (jSONObjectOptJSONObject != null) {
                    map2.put("promote_scene", jSONObjectOptJSONObject.optString("promote_scene"));
                } else {
                    String str2 = "live";
                    C19545211Sd c19545211Sd4 = this.downloadInfo;
                    if (c19545211Sd4 != null && (numValueOf = Integer.valueOf(c19545211Sd4.LJIIL)) != null) {
                        if (numValueOf.intValue() == 1) {
                            str2 = UGCMonitor.TYPE_VIDEO;
                        } else if (numValueOf.intValue() == 2) {
                            str2 = "official";
                        }
                    }
                    map2.put("promote_scene", str2);
                }
                Result.m1866constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.g.bu.do.fil51", "intra", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
            }
            c19604711gI.LIZ.putAll(map2);
            gameInfoFilter.LIZ.putAll(map3);
            map.put(GPCommonFilterName.BIZ_INFO, c19604711gI);
            map.put(GPCommonFilterName.GAME_INFO, gameInfoFilter);
        }
        C19605711gS c19605711gS = new C19605711gS(false);
        GamecpTracker gamecpTracker2 = GamecpTracker.LIZ;
        String str3 = this.pageName;
        Map mapEmptyMap = MapsKt__MapsKt.emptyMap();
        Map mapEmptyMap2 = MapsKt__MapsKt.emptyMap();
        if (!z) {
            c19694311uk = new C19694311uk(map, c19605711gS, true);
        }
        GamecpTracker.LJIJ(this, pageView, str3, mapEmptyMap, mapEmptyMap2, c19694311uk, false);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FileCacheCleanDialog(Context context, int i, C19545211Sd c19545211Sd, long j, ArrayList<C19545211Sd> arrayList, Boolean bool) {
        super(context, null);
        Intrinsics.checkNotNullParameter(context, "context");
        this.type = i;
        this.downloadInfo = c19545211Sd;
        this.sumBytes = j;
        this.downloadedList = arrayList;
        this.isFromInstall = bool;
        this.pageName = "cache_insufficient_clean_page";
    }
}
