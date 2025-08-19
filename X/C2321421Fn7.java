package X;

import android.app.Activity;
import android.content.Context;
import com.bytedance.android.live.uikit.base.LiveFlavorUtils;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.ugc.aweme.plugin.v2.PluginLoadTask;
import com.bytedance.ies.ugc.aweme.plugin.v2.abs.PluginLoadFailCallback;
import com.bytedance.ies.ugc.aweme.plugin.v2.abs.PluginLoadSuccessCallback;
import com.bytedance.ies.ugc.aweme.plugin.v2.ext.Hive;
import com.ss.android.ugc.aweme.services.AsyncAVService;
import com.ss.android.ugc.aweme.services.SimpleServiceLoadCallback;
import com.ss.android.ugc.aweme.services.external.ui.IRecordService;
import com.ss.android.ugc.aweme.services.external.ui.RecordConfig;

/* renamed from: X.1Fn7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2321421Fn7 extends SimpleServiceLoadCallback {
    public final /* synthetic */ Activity LIZ;
    public final /* synthetic */ RecordConfig.Builder LIZIZ;
    public final /* synthetic */ Context LIZJ;

    @Override // com.ss.android.ugc.aweme.services.IExternalService.ServiceLoadCallback
    public final void onLoad(final AsyncAVService asyncAVService, long j) {
        if (!LiveFlavorUtils.LIZIZ && !LiveFlavorUtils.LIZJ) {
            asyncAVService.uiService().recordService().startRecord(this.LIZ, this.LIZIZ.build());
            return;
        }
        PluginLoadTask pluginLoadTaskAddOnFail = Hive.INSTANCE.getPlugin("com.ss.android.live.broadcast").addOnSuccess(new PluginLoadSuccessCallback() { // from class: X.1Fn8
            @Override // com.bytedance.ies.ugc.aweme.plugin.v2.abs.PluginLoadSuccessCallback
            public final void onSuccess(String str) {
                IRecordService iRecordServiceRecordService = asyncAVService.uiService().recordService();
                C2321421Fn7 c2321421Fn7 = this.LIZIZ;
                iRecordServiceRecordService.startRecord(c2321421Fn7.LIZ, c2321421Fn7.LIZIZ.build());
            }
        }).addOnFail(new PluginLoadFailCallback() { // from class: X.1Fn4
            @Override // com.bytedance.ies.ugc.aweme.plugin.v2.abs.PluginLoadFailCallback
            public final /* synthetic */ void onInternalFail(String str, Integer num, Throwable th) {
                PluginLoadFailCallback.CC.$default$onInternalFail(this, str, num, th);
            }

            @Override // com.bytedance.ies.ugc.aweme.plugin.v2.abs.PluginLoadFailCallback
            public final void onFail(String str, int i) {
                DmtToast.makeNeutralToast(this.LIZ.LIZJ, "开播插件加载失败").show();
            }
        });
        pluginLoadTaskAddOnFail.LIZIZ(true);
        pluginLoadTaskAddOnFail.LIZ();
        pluginLoadTaskAddOnFail.requireByUser("LiveHostAction.jumpToLive2");
    }

    public C2321421Fn7(Activity activity, RecordConfig.Builder builder, Context context) {
        this.LIZ = activity;
        this.LIZIZ = builder;
        this.LIZJ = context;
    }
}
