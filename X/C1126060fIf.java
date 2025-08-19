package X;

import android.app.Activity;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.dux.toast.PopupToast;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.FrescoHelper;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.goldbooster_api.large_font.IUgLargeFontService;
import com.ss.android.ugc.aweme.goldbooster_api.large_font.UgLargeFontServiceDefaultImpl;
import java.io.File;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0fIf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1126060fIf {
    public final void LJFF(C1126020fIb config) {
        int i;
        Intrinsics.checkNotNullParameter(config, "config");
        Activity currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
        if (currentActivity == null) {
            C779860Ubl.LIZLLL("NormalToastManager", "showToast failed, activity=null");
            return;
        }
        if (config.LIZIZ <= 0) {
            C779860Ubl.LIZLLL("NormalToastManager", "showToast failed, config.duration<=0");
            return;
        }
        IUgLargeFontService.LIZ.getClass();
        IUgLargeFontService iUgLargeFontServiceLIZ = UgLargeFontServiceDefaultImpl.LIZ();
        boolean z = false;
        if (iUgLargeFontServiceLIZ != null && iUgLargeFontServiceLIZ.largeFontEnable()) {
            i = R.layout.__res_0x7f0d14e5;
        } else {
            i = R.layout.__res_0x7f0d14e4;
        }
        View viewInflate = LayoutInflater.from(currentActivity).inflate(i, (ViewGroup) null);
        RemoteImageView remoteImageView = (RemoteImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.j44);
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.j47);
        TextView textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.j48);
        C1GPY c1gpy = C1GPY.LIZIZ;
        if (c1gpy.bigTextSizeOpen()) {
            textView.setMinWidth((int) (UnitUtils.dp2px(90) * c1gpy.feedScale()));
        }
        if (config.LIZ.length() == 0) {
            z = true;
        }
        if (z) {
            remoteImageView.setVisibility(8);
        } else {
            FrescoHelper.bindImage(remoteImageView, config.LIZ);
        }
        if (config.LIZJ <= 0) {
            textView.setVisibility(8);
        } else {
            StringBuilder sb = StringBuilderCache.get();
            sb.append('+');
            sb.append(config.LIZJ);
            textView.setText(StringBuilderCache.release(sb));
        }
        textView2.setText(config.LIZLLL);
        Intrinsics.checkNotNull(viewInflate);
        LJ(currentActivity, viewInflate, config.LIZIZ);
    }

    public final void LIZIZ(int i, String content) {
        int i2;
        Intrinsics.checkNotNullParameter(content, "content");
        StringBuilder sb = StringBuilderCache.get();
        sb.append('+');
        sb.append(i);
        String expNumText = StringBuilderCache.release(sb);
        Intrinsics.checkNotNullParameter(expNumText, "expNumText");
        Activity currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
        if (currentActivity == null) {
            C779860Ubl.LIZLLL("NormalToastManager", "showNewMediumAdToast failed, activity=null");
            return;
        }
        IUgLargeFontService.LIZ.getClass();
        IUgLargeFontService iUgLargeFontServiceLIZ = UgLargeFontServiceDefaultImpl.LIZ();
        if (iUgLargeFontServiceLIZ != null && iUgLargeFontServiceLIZ.largeFontEnable()) {
            i2 = R.layout.__res_0x7f0d14df;
        } else {
            i2 = R.layout.__res_0x7f0d14de;
        }
        View viewInflate = LayoutInflater.from(currentActivity).inflate(i2, (ViewGroup) null);
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.bgx);
        TextView textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.bgt);
        if (content.length() == 0) {
            UIUtils.setViewVisibility(textView2, 8);
        }
        textView.setText(expNumText);
        textView2.setText(content);
        Intrinsics.checkNotNull(viewInflate);
        LJ(currentActivity, viewInflate, 1);
    }

    public final void LIZJ(int i, String content) {
        int i2;
        Intrinsics.checkNotNullParameter(content, "content");
        StringBuilder sb = StringBuilderCache.get();
        sb.append('+');
        sb.append(i);
        String goldNumText = StringBuilderCache.release(sb);
        Intrinsics.checkNotNullParameter(goldNumText, "goldNumText");
        Activity currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
        if (currentActivity == null) {
            C779860Ubl.LIZLLL("NormalToastManager", "showNewMediumAdToast failed, activity=null");
            return;
        }
        IUgLargeFontService.LIZ.getClass();
        IUgLargeFontService iUgLargeFontServiceLIZ = UgLargeFontServiceDefaultImpl.LIZ();
        if (iUgLargeFontServiceLIZ != null && iUgLargeFontServiceLIZ.largeFontEnable()) {
            i2 = R.layout.__res_0x7f0d14e1;
        } else {
            i2 = R.layout.__res_0x7f0d14e0;
        }
        View viewInflate = LayoutInflater.from(currentActivity).inflate(i2, (ViewGroup) null);
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.bg0);
        TextView textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.bgy);
        if (content.length() == 0) {
            UIUtils.setViewVisibility(textView2, 8);
        }
        textView.setText(goldNumText);
        textView2.setText(content);
        Intrinsics.checkNotNull(viewInflate);
        LJ(currentActivity, viewInflate, 1);
    }

    public final void LIZLLL(int i, String rewardText) {
        String packageName;
        Intrinsics.checkNotNullParameter(rewardText, "rewardText");
        Activity currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("res://");
        if (currentActivity != null) {
            packageName = currentActivity.getPackageName();
        } else {
            packageName = null;
        }
        sb.append(packageName);
        sb.append(File.separator);
        sb.append(R.drawable.__res_0x7f0823a5);
        String url = StringBuilderCache.release(sb);
        C1126010fIa c1126010fIa = new C1126010fIa();
        Intrinsics.checkNotNullParameter(url, "url");
        c1126010fIa.LIZ = url;
        c1126010fIa.LIZJ = i;
        c1126010fIa.LIZLLL = rewardText;
        LJFF(new C1126020fIb(c1126010fIa));
    }

    public final void LJI(int i, String rewardText) {
        String packageName;
        Intrinsics.checkNotNullParameter(rewardText, "rewardText");
        Activity currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("res://");
        if (currentActivity != null) {
            packageName = currentActivity.getPackageName();
        } else {
            packageName = null;
        }
        sb.append(packageName);
        sb.append(File.separator);
        sb.append(R.drawable.__res_0x7f0823a5);
        String url = StringBuilderCache.release(sb);
        C1126010fIa c1126010fIa = new C1126010fIa();
        Intrinsics.checkNotNullParameter(url, "url");
        c1126010fIa.LIZ = url;
        c1126010fIa.LIZJ = i;
        c1126010fIa.LIZLLL = rewardText;
        c1126010fIa.LIZIZ = 3000;
        LJFF(new C1126020fIb(c1126010fIa));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void LJ(Activity activity, View view, int i) {
        ALog.i("NormalToastManager", "showToast, use PopupToast");
        final PopupToast popupToast = new PopupToast(activity, view);
        if (i < 0 || i == 0) {
            i = popupToast.getLENGTH_SHORT();
        } else if (i == 1) {
            i = popupToast.LIZJ;
        }
        popupToast.showToast(0, 0, 17, i);
        if (activity instanceof LifecycleOwner) {
            ((LifecycleOwner) activity).getLifecycle().addObserver(new ByteXGenericLifecycleObserver() { // from class: X.0LXx
                @Override // androidx.lifecycle.LifecycleEventObserver
                public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                    if (event == Lifecycle.Event.ON_DESTROY) {
                        onDestroy();
                    }
                }

                @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
                public final void onDestroy() {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("popupToast dismiss due to activity destroy, ");
                    sb.append(popupToast);
                    ALog.i("NormalToastManager", StringBuilderCache.release(sb));
                    popupToast.hidePopupToast();
                }
            });
        }
    }

    public final void LIZ(int i, int i2, String content) {
        int i3;
        Intrinsics.checkNotNullParameter(content, "content");
        Activity currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
        if (currentActivity == null) {
            C779860Ubl.LIZLLL("NormalToastManager", "showNewMediumAdToast failed, activity=null");
            return;
        }
        IUgLargeFontService.LIZ.getClass();
        IUgLargeFontService iUgLargeFontServiceLIZ = UgLargeFontServiceDefaultImpl.LIZ();
        if (iUgLargeFontServiceLIZ != null && iUgLargeFontServiceLIZ.largeFontEnable()) {
            i3 = R.layout.__res_0x7f0d14e3;
        } else {
            i3 = R.layout.__res_0x7f0d14e2;
        }
        View viewInflate = LayoutInflater.from(currentActivity).inflate(i3, (ViewGroup) null);
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.bgw);
        TextView textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.bgv);
        TextView textView3 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.bgt);
        StringBuilder sb = StringBuilderCache.get();
        sb.append('+');
        sb.append(i);
        textView.setText(StringBuilderCache.release(sb));
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append('+');
        sb2.append(i2);
        textView2.setText(StringBuilderCache.release(sb2));
        textView3.setText(content);
        Intrinsics.checkNotNull(viewInflate);
        LJ(currentActivity, viewInflate, 1);
    }
}
