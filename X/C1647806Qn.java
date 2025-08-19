package X;

import Y.ACListenerS41S0100000_3;
import Y.AConsumerS91S0100000_3;
import Y.AFunctionS230S0000000_3;
import android.animation.ObjectAnimator;
import android.app.Dialog;
import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.annie.api.AnnieHelper;
import com.bytedance.android.annie.api.container.HybridDialog;
import com.bytedance.android.live.browser.IBaseBrowserService;
import com.bytedance.android.live.browser.IBrowserService;
import com.bytedance.android.live.browser.webview.fragment.BaseWebDialogFragment;
import com.bytedance.android.live.browser.webview.fragment.IWebDialogBuilder;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget;
import com.bytedance.android.live.network.LiveClient;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.LiveDialogFragment;
import com.bytedance.android.livesdk.TTLiveSDKContext;
import com.bytedance.android.livesdk.config.SSettingKey;
import com.bytedance.android.livesdk.official.taskpacket.DouyinOfficialTaskService;
import com.bytedance.android.livesdk.user.UserCenter;
import com.bytedance.android.livesdk.utils.SettingKeyUtils;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.KVData;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.functions.Predicate;
import io.reactivex.schedulers.Schedulers;

/* renamed from: X.06Qn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1647806Qn extends LiveRecyclableWidget implements InterfaceC1941507cI, Observer<KVData> {
    public ImageView a;
    public TextView b;
    public ObjectAnimator c;
    public View d;
    public C1941307cG f;
    public Room h;
    public boolean i;
    public BaseWebDialogFragment j;
    public HybridDialog k;
    public long e = Long.MAX_VALUE;
    public String g = new SSettingKey<String>() { // from class: X.06Qp
    }.getValue();

    @Override // com.bytedance.ies.sdk.widgets.Widget
    public final int getLayoutId() {
        return R.layout.__res_0x7f0d3ae4;
    }

    @Override // com.bytedance.android.livesdk.chatroom.viewmodule.IWidget
    public final /* synthetic */ String getLogTag() {
        return getClass().getName();
    }

    @Override // com.bytedance.android.livesdk.chatroom.viewmodule.IWidget
    public final /* synthetic */ void logThrowable(Throwable th) {
        ALogger.stacktrace(6, getLogTag(), th.getStackTrace());
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onUnload() {
        ObjectAnimator objectAnimator = this.c;
        if (objectAnimator != null) {
            objectAnimator.cancel();
            this.c = null;
        }
        this.f.detachView();
        this.e = Long.MAX_VALUE;
        UIUtils.setViewVisibility(this.b, 8);
    }

    public final void Ig() {
        C1713006gX.LIZLLL().getClass();
        ((InterfaceC918970Zue) ((DouyinOfficialTaskService) LiveClient.get().getService(DouyinOfficialTaskService.class)).queryTaskStatus("https://webcast-i.amemv.com/webcast/dtask/info/", true, this.h.getOwnerUserIdString()).filter(new Predicate() { // from class: X.06Qq
            @Override // io.reactivex.functions.Predicate
            public final boolean test(Object obj) {
                C1430760nE7 c1430760nE7 = (C1430760nE7) obj;
                if (c1430760nE7 != null && c1430760nE7.data != 0) {
                    return true;
                }
                return false;
            }
        }).map(new AFunctionS230S0000000_3(5)).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).as(autoDispose())).LIZJ(new AConsumerS91S0100000_3(this, 663), new AConsumerS91S0100000_3(this, 664));
    }

    public final void Jg() {
        HybridDialog hybridDialog;
        Dialog dialog;
        BaseWebDialogFragment baseWebDialogFragment;
        if (!SettingKeyUtils.LIZLLL() && (baseWebDialogFragment = this.j) != null && baseWebDialogFragment.isShowing()) {
            return;
        }
        if ((!SettingKeyUtils.LIZLLL() || (hybridDialog = this.k) == null || (dialog = hybridDialog.getDialog()) == null || !dialog.isShowing()) && this.h != null) {
            int i = (int) (r2.widthPixels / getContext().getResources().getDisplayMetrics().density);
            int iMax = Math.max((int) (i * 1.44d), 540);
            if (!SettingKeyUtils.LIZLLL()) {
                IWebDialogBuilder height = ((IBrowserService) ServiceManager.getService(IBrowserService.class)).buildWebDialog(this.g).setWidth(i).setHeight(iMax);
                height.setRadius(8, 8, 0, 0);
                BaseWebDialogFragment baseWebDialogFragmentBuild = height.setMargin(0).setBackground(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(this.context.getResources(), R.color.transparent)).setGravity(80).build();
                this.j = baseWebDialogFragmentBuild;
                Context context = this.context;
                if (context instanceof FragmentActivity) {
                    LiveDialogFragment.show((FragmentActivity) context, baseWebDialogFragmentBuild);
                    return;
                }
                return;
            }
            this.k = ((IBaseBrowserService) ServiceManager.getService(IBrowserService.class)).showHybridDialog(this.context, AnnieHelper.createH5SchemeBuilderByUrl(this.g).appendQueryParameter("type", "popup").appendQueryParameter("width", String.valueOf(i)).appendQueryParameter("height", String.valueOf(iMax)).appendQueryParameter("gravity", "bottom").appendQueryParameter("radius_top_left", "8").appendQueryParameter("radius_top_right", "8").appendQueryParameter("radius_bottom_right", "0").appendQueryParameter("radius_bottom_left", "0").appendQueryParameter("margin", "0").build(), null);
        }
    }

    @Override // X.InterfaceC1941507cI
    public final void dx0(String str) {
        if (!TextUtils.isEmpty(str)) {
            this.g = str;
        }
    }

    @Override // X.InterfaceC1941507cI
    public final void RN(long j) {
        int i;
        if (this.e <= j) {
            return;
        }
        int i2 = 0;
        UIUtils.setViewVisibility(this.contentView, 0);
        this.e = j;
        ImageView imageView = this.a;
        if (j == 0) {
            i = R.drawable.__res_0x7f0866f7;
        } else {
            i = R.drawable.__res_0x7f0866f8;
        }
        imageView.setImageResource(i);
        TextView textView = this.b;
        if (j == 0) {
            i2 = 8;
        }
        UIUtils.setViewVisibility(textView, i2);
        if (j != 0) {
            UIUtils.setText(this.b, String.valueOf(j));
        }
    }

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        KVData kVData = (KVData) obj;
        if (isViewValid() && kVData != null && !TextUtils.isEmpty(kVData.getKey())) {
            String key = kVData.getKey();
            key.getClass();
            if (key.equals("data_official_task_count") && kVData.getData() != null) {
                RN(((Long) kVData.getData()).longValue());
            }
        }
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onInit(Object[] objArr) {
        this.a = (ImageView) findViewById(R.id._0_2_res_0x7f0ab14a);
        this.b = (TextView) findViewById(R.id.gcn);
        this.d = findViewById(R.id._0_1_res_0x7f0ab149);
        this.f = new C1941307cG();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.contentView, new ACListenerS41S0100000_3(this, 459));
    }

    @Override // X.InterfaceC1941507cI
    public final void oH(String str) {
        Dialog dialog;
        boolean zLIZLLL = SettingKeyUtils.LIZLLL();
        int i = LivePhotoEditExperiments.DEFAULT;
        int i2 = 274;
        if (!zLIZLLL) {
            BaseWebDialogFragment baseWebDialogFragment = this.j;
            if (baseWebDialogFragment != null && baseWebDialogFragment.isShowing()) {
                this.j.dismiss();
            }
            IWebDialogBuilder iWebDialogBuilderBuildWebDialog = ((IBrowserService) ServiceManager.getService(IBrowserService.class)).buildWebDialog(str);
            if (!this.i) {
                i2 = 178;
            }
            IWebDialogBuilder width = iWebDialogBuilderBuildWebDialog.setWidth(i2);
            if (!this.i) {
                i = 325;
            }
            BaseWebDialogFragment baseWebDialogFragmentBuild = width.setHeight(i).setRadius(0).setMargin(0).setLandScapeCustomGravity(true).setLandScapeCustomHeight(true).setBackground(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(this.context.getResources(), R.color.transparent)).setGravity(17).setCanceledOnTouchOutside(false).build();
            Context context = this.context;
            if (context instanceof FragmentActivity) {
                LiveDialogFragment.show((FragmentActivity) context, baseWebDialogFragmentBuild);
                return;
            }
            return;
        }
        HybridDialog hybridDialog = this.k;
        if (hybridDialog != null && (dialog = hybridDialog.getDialog()) != null && dialog.isShowing()) {
            this.k.dismiss();
        }
        IBaseBrowserService iBaseBrowserService = (IBaseBrowserService) ServiceManager.getService(IBrowserService.class);
        Context context2 = this.context;
        Uri.Builder builderAppendQueryParameter = AnnieHelper.createH5SchemeBuilderByUrl(str).appendQueryParameter("type", "popup");
        if (!this.i) {
            i2 = 178;
        }
        Uri.Builder builderAppendQueryParameter2 = builderAppendQueryParameter.appendQueryParameter("width", String.valueOf(i2));
        if (!this.i) {
            i = 325;
        }
        iBaseBrowserService.showHybridDialog(context2, builderAppendQueryParameter2.appendQueryParameter("height", String.valueOf(i)).appendQueryParameter("gravity", "bottom").appendQueryParameter("radius", "0").appendQueryParameter("margin", "0").appendQueryParameter("landscape_custom_gravity", ProfileManager.VERSION).appendQueryParameter("landscape_custom_height", ProfileManager.VERSION).appendQueryParameter("gravity", "center").appendQueryParameter("mask_click_disable", ProfileManager.VERSION).build(), null);
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onLoad(Object[] objArr) {
        Room room = (Room) this.dataCenter.get("data_room", (String) null);
        this.h = room;
        if (room == null) {
            return;
        }
        this.f.attachView(this);
        DataCenter dataCenter = this.dataCenter;
        int i = 8;
        if (dataCenter != null && dataCenter.get("data_task_entry_visible") != null && this.dataCenter.get("data_official_task_count") != null) {
            boolean zBooleanValue = ((Boolean) this.dataCenter.get("data_task_entry_visible", (String) Boolean.FALSE)).booleanValue();
            View view = this.contentView;
            if (zBooleanValue) {
                i = 0;
            }
            UIUtils.setViewVisibility(view, i);
            RN(((Long) this.dataCenter.get("data_official_task_count", (String) Long.MAX_VALUE)).longValue());
        } else {
            UIUtils.setViewVisibility(this.contentView, 8);
        }
        this.i = ((Boolean) this.dataCenter.get("data_is_portrait")).booleanValue();
        DataCenter dataCenter2 = this.dataCenter;
        if (dataCenter2 != null && dataCenter2.get("data_room", (String) null) != null) {
            Ig();
            ((InterfaceC1647906Qo) ((UserCenter) ((C1486070ofK) TTLiveSDKContext.getHostService()).LJIIIIZZ()).LJII.LIZ(C1634230sWI.LJFF(this))).LIZ(new AConsumerS91S0100000_3(this, 662));
            this.dataCenter.observe("data_official_task_count", this);
        }
    }
}
