package X;

import android.os.Bundle;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.reflect.TypeToken;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.sticker.channel.download.DownloadCallback;
import com.ss.android.ugc.aweme.sticker.channel.download.DownloadFileInfo;
import com.ss.android.ugc.aweme.sticker.channel.download.EffectFileDownloadResolver$mobDownloadEvent$1;
import com.ss.android.ugc.aweme.sticker.channel.download.FileUrlModel;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0Koq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C533170Koq extends AbstractC533090Koi {
    public DownloadFileInfo[] b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C533170Koq(InterfaceC690560Qw7 cameraApiComponent) {
        super(cameraApiComponent);
        Intrinsics.checkNotNullParameter(cameraApiComponent, "cameraApiComponent");
    }

    public final void LIZLLL(final Effect effect, FileUrlModel fileModel, int i, final int i2) {
        final long jCurrentTimeMillis = System.currentTimeMillis();
        C1G59.LIZLLL(C418520GMl.LIZIZ, "EffectFileDownloadResolver", "start download");
        C539780KzV c539780KzV = C533280Kp1.LIZ;
        Bundle bundle = new Bundle();
        bundle.putInt("index", i);
        bundle.putInt("parse_query", 1);
        DownloadCallback downloadCallback = new DownloadCallback() { // from class: X.0Kor
            @Override // com.ss.android.ugc.aweme.sticker.channel.download.DownloadCallback
            public final void onProgress(int i3) {
            }

            @Override // com.ss.android.ugc.aweme.sticker.channel.download.DownloadCallback
            public final void onFailed(Throwable throwable, Bundle bundle2) throws JSONException {
                int i3;
                String effectId;
                Intrinsics.checkNotNullParameter(throwable, "throwable");
                if (bundle2 != null) {
                    i3 = bundle2.getInt("index");
                } else {
                    i3 = 0;
                }
                this.LIZ.LJ(i3, i2, 0, null);
                C533170Koq c533170Koq = this.LIZ;
                Effect effect2 = effect;
                if (effect2 == null || (effectId = effect2.getEffectId()) == null) {
                    effectId = "";
                }
                long j = jCurrentTimeMillis;
                String message = throwable.getMessage();
                c533170Koq.getClass();
                CreativeMonitorExperiment.LJII("tools_real_camera_ai_download", new EffectFileDownloadResolver$mobDownloadEvent$1(effectId, false, j, GeckoXAdapter.INVALID_BUCKET_ID, message));
                C418520GMl c418520GMl = C418520GMl.LIZIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("download::onFailed, cause=");
                sb.append(throwable);
                C1G59.LIZLLL(c418520GMl, "EffectFileDownloadResolver", StringBuilderCache.release(sb));
            }

            @Override // com.ss.android.ugc.aweme.sticker.channel.download.DownloadCallback
            public final void onSuccess(String filePath, Bundle bundle2) throws JSONException {
                int i3;
                String effectId;
                Intrinsics.checkNotNullParameter(filePath, "filePath");
                if (bundle2 != null) {
                    i3 = bundle2.getInt("index");
                } else {
                    i3 = 0;
                }
                this.LIZ.LJ(i3, i2, 1, filePath);
                C533170Koq c533170Koq = this.LIZ;
                Effect effect2 = effect;
                if (effect2 == null || (effectId = effect2.getEffectId()) == null) {
                    effectId = "";
                }
                long j = jCurrentTimeMillis;
                c533170Koq.getClass();
                CreativeMonitorExperiment.LJII("tools_real_camera_ai_download", new EffectFileDownloadResolver$mobDownloadEvent$1(effectId, true, j, null, null));
                C418520GMl c418520GMl = C418520GMl.LIZIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("download::onSuccess, cost: ");
                sb.append(System.currentTimeMillis() - jCurrentTimeMillis);
                sb.append(" filePath：");
                sb.append(filePath);
                C1G59.LIZLLL(c418520GMl, "EffectFileDownloadResolver", StringBuilderCache.release(sb));
            }
        };
        Intrinsics.checkNotNullParameter(fileModel, "fileModel");
        C533280Kp1.LIZ.downloadAsync(fileModel, bundle, downloadCallback);
    }

    public final void LJ(int i, int i2, int i3, String str) throws JSONException {
        C418520GMl c418520GMl = C418520GMl.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("storeResult::success = ");
        sb.append(i3);
        C1G59.LIZLLL(c418520GMl, "EffectFileDownloadResolver", StringBuilderCache.release(sb));
        DownloadFileInfo[] downloadFileInfoArr = this.b;
        if (downloadFileInfoArr != null) {
            downloadFileInfoArr[i] = new DownloadFileInfo(str, i3);
        }
        DownloadFileInfo[] downloadFileInfoArr2 = this.b;
        boolean z = true;
        if (downloadFileInfoArr2 != null) {
            for (DownloadFileInfo downloadFileInfo : downloadFileInfoArr2) {
                if (downloadFileInfo == null) {
                    z = false;
                }
            }
            if (!z) {
                return;
            }
        }
        if (this.b != null) {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("interface", "download");
            jSONObject.put("file_paths", new JSONArray(GsonProtectorUtils.toJson(C2317371Fga.LIZIZ, this.b)));
            String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
            Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
            LIZJ(i2, strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
        }
    }

    @Override // X.InterfaceC8174031d
    public final void LIZ(String interfaceName, int i, JSONObject requestJsonObject, Effect effect) {
        Intrinsics.checkNotNullParameter(interfaceName, "interfaceName");
        Intrinsics.checkNotNullParameter(requestJsonObject, "requestJsonObject");
        if (TextUtils.equals("download", interfaceName)) {
            JSONArray jSONArrayOptJSONArray = requestJsonObject.optJSONArray("data");
            if (jSONArrayOptJSONArray == null) {
                C1G59.LIZLLL(C418520GMl.LIZIZ, "EffectFileDownloadResolver", "handleEffectMessage::urlListJsonArray is null");
                return;
            }
            try {
                List list = (List) C2317371Fga.LIZIZ.fromJson(jSONArrayOptJSONArray.toString(), new TypeToken<List<? extends FileUrlModel>>() { // from class: X.0Flt
                }.getType());
                if (list != null && !list.isEmpty()) {
                    this.b = new DownloadFileInfo[list.size()];
                    int size = list.size();
                    for (int i2 = 0; i2 < size; i2++) {
                        for (String str : ((FileUrlModel) list.get(i2)).getUrlList()) {
                            int iCheckUrlValid = IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).abilityService().effectService().checkUrlValid(str);
                            if (iCheckUrlValid == 1) {
                                LIZLLL(effect, (FileUrlModel) list.get(i2), i2, i);
                            } else {
                                C418520GMl c418520GMl = C418520GMl.LIZIZ;
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("download::onFailed, cause=2 url=");
                                sb.append(str);
                                C1G59.LIZLLL(c418520GMl, "EffectFileDownloadResolver", StringBuilderCache.release(sb));
                                LJ(i2, i, 2, null);
                            }
                            C533450KpI.LIZ(effect, str, ProfileManager.VERSION, iCheckUrlValid);
                        }
                    }
                    return;
                }
                C1G59.LIZLLL(C418520GMl.LIZIZ, "EffectFileDownloadResolver", "handleEffectMessage::fileUrlModelList isNullOrEmpty");
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.st.cha1.do.eff50", "hefme", "java/lang/Exception", ProfileManager.VERSION);
                C418520GMl c418520GMl2 = C418520GMl.LIZIZ;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("handleEffectMessage::Exception happened, cause:");
                sb2.append(e);
                C1G59.LIZLLL(c418520GMl2, "EffectFileDownloadResolver", StringBuilderCache.release(sb2));
            }
        }
    }
}
