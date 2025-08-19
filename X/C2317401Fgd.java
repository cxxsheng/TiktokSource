package X;

import android.content.Context;
import android.os.AsyncTask;
import android.os.Build;
import com.bytedance.ies.cutsame.cut_android.TemplateFilesManager;
import com.bytedance.ies.cutsame.effectfetcher.EffectManagerSingleton;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.delegate.hook.AsyncTaskHook;
import com.ss.android.ugc.effectmanager.DownloadableModelConfig;
import com.ss.android.ugc.effectmanager.DownloadableModelSupport;
import com.ss.android.ugc.effectmanager.FetchModelType;
import com.ss.android.ugc.effectmanager.common.listener.IEffectNetWorker;
import com.ss.android.ugc.effectmanager.link.model.host.Host;
import com.ss.android.vesdk.VESDK;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Fgd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2317401Fgd {
    public static final C2317401Fgd LIZ = new C2317401Fgd();

    public static void LIZ(IEffectNetWorker iEffectNetWorker, Context context) {
        String string = context.getString(R.string.__res_0x7f112a66);
        Intrinsics.checkNotNullExpressionValue(string, "context.getString(R.string.effect_api_host)");
        if (!DownloadableModelSupport.isInitialized()) {
            DownloadableModelConfig.Builder builder = new DownloadableModelConfig.Builder();
            builder.setAssetManager(context.getAssets());
            builder.setJsonConverter(C1278830jH4.LIZ);
            builder.setAppId("1775");
            builder.setAccessKey("0051d530508b11e9b441ed975323ebf8");
            builder.setDeviceType(Build.MODEL);
            builder.setHosts(CollectionsKt__CollectionsKt.mutableListOf(new Host(string)));
            builder.setSdkVersion(VESDK.getEffectSDKVer());
            builder.setExclusionPattern("");
            builder.setWorkspace(TemplateFilesManager.LIZIZ(context, TemplateFilesManager.Directory.EFFECT_MANAGER_MODEL));
            builder.setEffectNetWorker(iEffectNetWorker);
            EffectManagerSingleton effectManagerSingleton = EffectManagerSingleton.LIZ;
            builder.setEffectConfiguration(effectManagerSingleton.LIZJ(context, "cn", null));
            builder.setEffectConfiguration(effectManagerSingleton.LIZJ(context, "cn", null));
            builder.setExecutor(AsyncTaskHook.delegateExecutor(AsyncTask.THREAD_POOL_EXECUTOR));
            builder.setModelFileEnv(DownloadableModelConfig.ModelFileEnv.ONLINE);
            builder.setModelType(FetchModelType.ORIGIN);
            DownloadableModelSupport.initialize(builder.build());
        }
    }
}
