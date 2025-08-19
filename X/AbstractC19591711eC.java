package X;

import android.content.Context;
import android.os.Bundle;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.android.gamecp.base.log.GameCPLogger;
import com.bytedance.android.gamecp.business.download.custommade.CustomInstallActivity;
import com.bytedance.android.gamecp.business.download.custommade.NewCustomInstallActivity;
import com.bytedance.android.gamecp.business.download.custommade.bean.CustomInstallInfo;
import com.bytedance.android.gamecp.common.ui.HSImageView;
import com.bytedance.android.gamecp.common.utils.UtilsKt;
import com.bytedance.android.gamecp.host_api.HostProxy;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scalpel.scenemanager.core.SceneInterface;
import com.ss.android.socialbase.appdownloader.AhUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import java.io.Serializable;
import java.text.DecimalFormat;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.11eC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public abstract class AbstractC19591711eC extends Fragment implements SceneInterface {
    public static final DecimalFormat l = new DecimalFormat("0.0");
    public CustomInstallInfo c;
    public long d;
    public long e;
    public HSImageView f;
    public TextView g;
    public TextView h;
    public TextView j;
    public TextView k;

    public abstract int getLayoutId();

    public String getSceneFullName() {
        return "com/bytedance/android/gamecp/business/download/custommade/fragment/BaseCustomInstallFragment";
    }

    public String getSceneSimpleName() {
        return "BaseCustomInstallFragment";
    }

    public String wV() {
        return "";
    }

    public int xV() {
        return UserPublishActiveness.INVALID_VALUE;
    }

    public abstract String zV();

    public final void AV() {
        TextView textView = this.j;
        TextView textView2 = null;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("gameVersionTextView");
            textView = null;
        }
        textView.setVisibility(8);
        TextView textView3 = this.k;
        if (textView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("apkSizeTextView");
        } else {
            textView2 = textView3;
        }
        textView2.setVisibility(8);
    }

    public final Map<String, String> vV() {
        FragmentActivity activity = getActivity();
        if (!(activity instanceof CustomInstallActivity) && !(activity instanceof NewCustomInstallActivity)) {
            return null;
        }
        if (activity instanceof CustomInstallActivity) {
            return ((CustomInstallActivity) activity).j;
        }
        if (!(activity instanceof NewCustomInstallActivity)) {
            return null;
        }
        return ((NewCustomInstallActivity) activity).q;
    }

    public final int uV() {
        Context context = getContext();
        if (context == null) {
            return 0;
        }
        boolean zIsUnknownSourceEnabled = AhUtils.isUnknownSourceEnabled(context);
        String strZV = zV();
        if (Intrinsics.areEqual(strZV, "install_before")) {
            if (!zIsUnknownSourceEnabled) {
                return 0;
            }
        } else if (Intrinsics.areEqual(strZV, "installing")) {
            if (!zIsUnknownSourceEnabled) {
                return -1;
            }
        } else if (!zIsUnknownSourceEnabled) {
            return 2;
        }
        return 1;
    }

    @Override // androidx.fragment.app.Fragment
    public void onPause() {
        super.onPause();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onPause pageName:");
        sb.append(zV());
        GameCPLogger.LIZ("game-promote", StringBuilderCache.release(sb));
        if (this.d == 0) {
            return;
        }
        long j = this.e;
        long jElapsedRealtime = SystemClock.elapsedRealtime() - this.d;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("onPause pageName:");
        sb2.append(zV());
        sb2.append(" showTime");
        sb2.append(jElapsedRealtime);
        GameCPLogger.LIZ("game-promote", StringBuilderCache.release(sb2));
        this.e = j + jElapsedRealtime;
        this.d = 0L;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = null;
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("status", zV());
            jSONObject.put("authorize_status", uV());
            int iXV = xV();
            if (iXV != Integer.MAX_VALUE) {
                jSONObject.put("fail_status", iXV);
            }
            String strWV = wV();
            if (!UtilsKt.LIZIZ(strWV)) {
                strWV = null;
            }
            jSONObject.put("fail_msg", strWV);
            strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.a.g.bu.do.cus.fra.bas96", "rpagsmil", "org/json/JSONException", ProfileManager.VERSION);
            GameCPLogger.e("BaseCustomInstallFragment", "json error ", e);
        }
        Map<String, String> mapVV = vV();
        if (mapVV != null) {
            if (strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString == null) {
                strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = "";
            }
            mapVV.put("attr", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
            GameCPLogger.LIZ("game-promote", "showTotalMills " + this.e);
            long j = this.e;
            mapVV.put("page_name", "install_package_page");
            mapVV.put("show_mills", String.valueOf(j));
            HostProxy.getHostService().getLogService().logV3("game_install_custom_page_show_mills", mapVV);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onDestroyView pageName:");
        sb.append(zV());
        GameCPLogger.LIZ("game-promote", StringBuilderCache.release(sb));
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        int iIntValue;
        Integer numIsFromOrder;
        super.onResume();
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = null;
        try {
            JSONObject jSONObject = new JSONObject();
            CustomInstallInfo customInstallInfo = this.c;
            if (customInstallInfo != null && (numIsFromOrder = customInstallInfo.isFromOrder()) != null) {
                iIntValue = numIsFromOrder.intValue();
            } else {
                iIntValue = 0;
            }
            jSONObject.put("is_auto_download", iIntValue);
            jSONObject.put("status", zV());
            jSONObject.put("authorize_status", uV());
            int iXV = xV();
            if (iXV != Integer.MAX_VALUE) {
                jSONObject.put("fail_status", iXV);
            }
            String strWV = wV();
            if (!UtilsKt.LIZIZ(strWV)) {
                strWV = null;
            }
            jSONObject.put("fail_msg", strWV);
            strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.a.g.bu.do.cus.fra.bas96", "rpagse", "org/json/JSONException", ProfileManager.VERSION);
            GameCPLogger.e("BaseCustomInstallFragment", "json error ", e);
        }
        Map<String, String> mapVV = vV();
        if (mapVV != null) {
            if (strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString == null) {
                strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = "";
            }
            mapVV.put("attr", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
            C19549711Tw.LIZ.onPageShowEvent(mapVV);
        }
        this.d = SystemClock.elapsedRealtime();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onResume pageName:");
        sb.append(zV());
        sb.append(" : startShowPageTimeMills: ");
        sb.append(this.d);
        GameCPLogger.LIZ("game-promote", StringBuilderCache.release(sb));
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        Serializable serializable;
        super.onCreate(bundle);
        Bundle arguments = getArguments();
        if (arguments != null) {
            serializable = arguments.getSerializable("gamecp_custom_install_info");
        } else {
            serializable = null;
        }
        this.c = (CustomInstallInfo) serializable;
        Bundle arguments2 = getArguments();
        if (arguments2 != null) {
            arguments2.getString("gamecp_custom_install_filepath");
        }
    }

    public void initView(View contentView) {
        Intrinsics.checkNotNullParameter(contentView, "contentView");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(contentView, R.id.jt__res_0x7f0a42fb);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.f = (HSImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(contentView, R.id.jt_);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.g = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(contentView, R.id.jt9);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.h = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(contentView, R.id.jt__res_0x7f0a42fd);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        this.j = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(contentView, R.id.jt8);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, "findViewById(...)");
        this.k = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(contentView, R.id.htu).setPadding(0, C0WTU.LIZLLL(), 0, 0);
    }

    public final void BV(String moduleName, String msg) {
        Intrinsics.checkNotNullParameter(moduleName, "moduleName");
        Intrinsics.checkNotNullParameter(msg, "msg");
        Map<String, String> mapVV = vV();
        if (mapVV != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(zV());
            sb.append("_page");
            mapVV.put("current_page_name", StringBuilderCache.release(sb));
            mapVV.put("authorize_status", String.valueOf(uV()));
            mapVV.put("module_name", moduleName);
            mapVV.put("sub_msg", msg);
            C19549711Tw.LIZ.onClickEvent(mapVV);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) throws Throwable {
        String appName;
        String strRelease;
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, getLayoutId(), viewGroup, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        initView(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        CustomInstallInfo customInstallInfo = this.c;
        TextView textView = null;
        if (customInstallInfo != null) {
            appName = customInstallInfo.getAppName();
        } else {
            appName = null;
        }
        if (!(!TextUtils.isEmpty(appName)) || appName == null) {
            appName = HostProxy.getHostService().getHostContext().getAppName();
        }
        TextView textView2 = this.h;
        if (textView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("installSourceTextView");
            textView2 = null;
        }
        textView2.setText(C826900WPd.LJIIJJI(R.string.__res_0x7f113522, appName));
        CustomInstallInfo customInstallInfo2 = this.c;
        if (customInstallInfo2 != null) {
            TextView textView3 = this.g;
            if (textView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("gameNameTextView");
                textView3 = null;
            }
            textView3.setText(customInstallInfo2.getGameName());
            HSImageView hSImageView = this.f;
            if (hSImageView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("gameIconImageView");
                hSImageView = null;
            }
            hSImageView.setImageURI(customInstallInfo2.getGameIcon());
            if (TextUtils.isEmpty(customInstallInfo2.getVersionName())) {
                TextView textView4 = this.j;
                if (textView4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("gameVersionTextView");
                    textView4 = null;
                }
                textView4.setVisibility(8);
            } else {
                TextView textView5 = this.j;
                if (textView5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("gameVersionTextView");
                    textView5 = null;
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("版本：");
                sb.append(customInstallInfo2.getVersionName());
                textView5.setText(StringBuilderCache.release(sb));
            }
            if (customInstallInfo2.getPkgSize() != null && customInstallInfo2.getPkgSize().doubleValue() > 0.0d) {
                TextView textView6 = this.k;
                if (textView6 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("apkSizeTextView");
                } else {
                    textView = textView6;
                }
                Double pkgSize = customInstallInfo2.getPkgSize();
                if (pkgSize == null) {
                    strRelease = "大小：-";
                } else if (pkgSize.doubleValue() < 1024.0d) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("大小：");
                    sb2.append(l.format(pkgSize.doubleValue()));
                    sb2.append(" M");
                    strRelease = StringBuilderCache.release(sb2);
                } else {
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("大小：");
                    sb3.append(l.format(pkgSize.doubleValue() / 1024.0f));
                    sb3.append(" G");
                    strRelease = StringBuilderCache.release(sb3);
                }
                textView.setText(strRelease);
            } else {
                TextView textView7 = this.k;
                if (textView7 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("apkSizeTextView");
                } else {
                    textView = textView7;
                }
                textView.setVisibility(8);
                return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
            }
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}
