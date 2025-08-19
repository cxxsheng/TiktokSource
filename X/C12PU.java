package X;

import android.app.UiModeManager;
import android.content.Context;
import android.os.Bundle;
import android.os.SystemClock;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.core.content.res.ResourcesCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.bullet.prefetchv2.PrefetchRequestKt;
import com.bytedance.ies.hunter.bullet.HunterBulletDelegateKt;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.scalpel.scenemanager.core.SceneInterface;
import com.facebook.drawee.view.SimpleDraweeView;
import com.ss.android.socialbase.downloader.model.DownloadInfo;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.apibean.LunaComplianceInfo;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.dsp.download.LunaDownloadUtils;
import com.ss.android.ugc.aweme.dsp.luna.LunaApkInfo;
import com.ss.android.ugc.aweme.dsp.luna.install.session.LunaSessionInstaller;
import java.text.DecimalFormat;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.12PU, reason: invalid class name */
/* loaded from: classes35.dex */
public abstract class C12PU extends Fragment implements SceneInterface {
    public static final DecimalFormat o = new DecimalFormat("0.0");
    public C684740Qmj c;
    public Bundle d;
    public long e;
    public long f;
    public SimpleDraweeView g;
    public ImageView h;
    public TextView j;
    public TextView k;
    public TextView l;

    /* renamed from: m, reason: collision with root package name */
    public TextView f4008m;
    public View n;

    public abstract int getLayoutId();

    public String getSceneFullName() {
        return "com/ss/android/ugc/aweme/dsp/luna/install/page/BaseLunaCustomInstallFragment";
    }

    public String getSceneSimpleName() {
        return "BaseLunaCustomInstallFragment";
    }

    public abstract String uV();

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        this.e = SystemClock.elapsedRealtime();
    }

    @Override // androidx.fragment.app.Fragment
    public void onPause() {
        super.onPause();
        if (this.e == 0) {
            return;
        }
        this.f += SystemClock.elapsedRealtime() - this.e;
        this.e = 0L;
    }

    @Override // androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        Map<String, String> stringMap;
        Map<String, String> stringMap2;
        Bundle bundle2;
        super.onCreate(bundle);
        Bundle arguments = getArguments();
        if (arguments != null && (bundle2 = arguments.getBundle("custom_install_log_extra")) != null) {
            this.d = bundle2;
        }
        this.c = (C684740Qmj) ViewModelProviders.of(requireActivity()).get(C684740Qmj.class);
        String strUV = uV();
        if (Intrinsics.areEqual(strUV, "install_success")) {
            Bundle bundle3 = this.d;
            EventMapBuilder eventMapBuilder = new EventMapBuilder();
            if (bundle3 != null && (stringMap2 = PrefetchRequestKt.toStringMap(HunterBulletDelegateKt.LIZ(bundle3))) != null) {
                eventMapBuilder.appendParam(stringMap2);
            }
            TrackerAttributionWrapper.mobClickHelperOnEventV3("install_success_page_show", eventMapBuilder.builder(), "com.ss.android.ugc.aweme.dsp.common.utils.MusicLoggerUtil", "com.ss.android.ugc.aweme.dsp.common.utils.MusicLoggerUtil", "logInstallSuccessShow", "(Landroid/os/Bundle;)V", "0");
            return;
        }
        if (!Intrinsics.areEqual(strUV, "install_fail")) {
            return;
        }
        Bundle bundle4 = this.d;
        EventMapBuilder eventMapBuilder2 = new EventMapBuilder();
        if (bundle4 != null && (stringMap = PrefetchRequestKt.toStringMap(HunterBulletDelegateKt.LIZ(bundle4))) != null) {
            eventMapBuilder2.appendParam(stringMap);
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3("install_unsuccess_page_show", eventMapBuilder2.builder(), "com.ss.android.ugc.aweme.dsp.common.utils.MusicLoggerUtil", "com.ss.android.ugc.aweme.dsp.common.utils.MusicLoggerUtil", "logInstallFailShow", "(Landroid/os/Bundle;)V", "0");
    }

    public void initView(View contentView) {
        String strRelease;
        Long lValueOf;
        LunaComplianceInfo lunaComplianceInfo;
        String string;
        Object systemService;
        UiModeManager uiModeManager;
        Intrinsics.checkNotNullParameter(contentView, "contentView");
        this.g = (SimpleDraweeView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(contentView, R.id.m7a);
        this.h = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(contentView, R.id.m7c);
        this.j = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(contentView, R.id._2ni_res_0x7f0aba2d);
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(contentView, R.id._3by_res_0x7f0abea6);
        this.k = textView;
        String string2 = null;
        if (textView != null) {
            FragmentActivity activity = getActivity();
            if (activity != null) {
                systemService = activity.getSystemService("uimode");
            } else {
                systemService = null;
            }
            if ((systemService instanceof UiModeManager) && (uiModeManager = (UiModeManager) systemService) != null && uiModeManager.getNightMode() == 2) {
                textView.setBackground(ResourcesCompat.getDrawable(getResources(), R.drawable.__res_0x7f080c24, null));
            }
        }
        this.l = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(contentView, R.id._3eq_res_0x7f0abf16);
        TextView textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(contentView, R.id._2hh_res_0x7f0ab936);
        if (textView2 != null) {
            Context context = getContext();
            if (context != null) {
                string = context.getString(R.string.__res_0x7f114ec4, AppContextManager.INSTANCE.getStringAppName());
            } else {
                string = null;
            }
            textView2.setText(string);
        }
        this.n = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(contentView, R.id._38s_res_0x7f0ac3d7);
        TextView textView3 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(contentView, R.id._2hm_res_0x7f0ab93b);
        this.f4008m = textView3;
        if (textView3 != null) {
            Context context2 = getContext();
            if (context2 != null) {
                Object[] objArr = new Object[1];
                LunaDownloadUtils lunaDownloadUtils = LunaDownloadUtils.LIZ;
                LunaApkInfo lunaApkInfo = LunaDownloadUtils.LJIIIZ;
                if (lunaApkInfo != null && (lunaComplianceInfo = lunaApkInfo.a) != null) {
                    string2 = lunaComplianceInfo.LJIILIIL();
                }
                objArr[0] = string2;
                string2 = context2.getString(R.string.__res_0x7f114ecb, objArr);
            }
            textView3.setText(string2);
        }
        TextView textView4 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(contentView, R.id._2hi_res_0x7f0ab937);
        if (textView4 != null) {
            DownloadInfo downloadInfo = LunaSessionInstaller.LIZ;
            if (downloadInfo != null && (lValueOf = Long.valueOf(downloadInfo.getTotalBytes())) != null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("大小：");
                sb.append(o.format(lValueOf.longValue() / 1048576));
                sb.append(" M");
                strRelease = StringBuilderCache.release(sb);
            } else {
                strRelease = "大小：- ";
            }
            textView4.setText(strRelease);
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(contentView, R.id.htu);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setPadding(0, UIUtils.getStatusBarHeight(getContext()), 0, 0);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) throws Throwable {
        SimpleDraweeView simpleDraweeView;
        String strLJFF;
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, getLayoutId(), viewGroup, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        initView(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        LunaDownloadUtils lunaDownloadUtils = LunaDownloadUtils.LIZ;
        LunaApkInfo lunaApkInfo = LunaDownloadUtils.LJIIIZ;
        if (lunaApkInfo != null && (simpleDraweeView = this.g) != null) {
            LunaComplianceInfo lunaComplianceInfo = lunaApkInfo.a;
            if (lunaComplianceInfo != null) {
                strLJFF = lunaComplianceInfo.LJFF();
            } else {
                strLJFF = null;
            }
            simpleDraweeView.setImageURI(strLJFF);
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}
