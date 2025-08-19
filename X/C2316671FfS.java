package X;

import bytekn.foundation.io.file.FileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.effectmanager.effect.model.ProviderEffect;
import com.ss.android.ugc.effectmanager.effect.model.ProviderEffectModel;
import com.ss.ugc.effectplatform.EffectConfig;
import com.ss.ugc.effectplatform.bridge.jsonconverter.IJsonConverter;
import com.ss.ugc.effectplatform.bridge.network.NetRequest;
import com.ss.ugc.effectplatform.listener.IEffectPlatformBaseListener;
import com.ss.ugc.effectplatform.model.ExceptionResult;
import com.ss.ugc.effectplatform.model.GifProviderEffectModel;
import com.ss.ugc.effectplatform.model.net.GifProviderEffectListResponse;
import com.ss.ugc.effectplatform.task.BaseNetworkTask;
import com.ss.ugc.effectplatform.task.DownloadProviderEffectTask;
import com.ss.ugc.effectplatform.util.EffectRequestUtil;
import com.xiaomi.camera.sdk.BuildConfig;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.ALambdaS575S0200000_50;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.1FfS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2316671FfS extends BaseNetworkTask<GifProviderEffectModel, GifProviderEffectListResponse> {
    public final EffectConfig LJIILLIIL;
    public final String LJIIZILJ;
    public final String LJIJ;
    public final String LJIJI;
    public final Map<String, String> LJIJJ;
    public final boolean LJIJJLI;

    @Override // com.ss.ugc.effectplatform.task.BaseNetworkTask
    public final NetRequest LJIIIZ() {
        EffectRequestUtil effectRequestUtil = EffectRequestUtil.INSTANCE;
        EffectConfig effectConfig = this.LJIILLIIL;
        effectRequestUtil.getClass();
        HashMap mapLIZ = EffectRequestUtil.LIZ(effectConfig, true, true);
        mapLIZ.put("gif_id", this.LJIJ);
        String str = this.LJIJI;
        if (str != null && !StringsKt__StringsKt.isBlank(str)) {
            mapLIZ.put("giphy_type", this.LJIJI);
        }
        Map<String, String> map = this.LJIJJ;
        if (map != null) {
            mapLIZ.putAll(map);
        }
        return new NetRequest(C423000GbX.LIZ(mapLIZ, ((Object) this.LJIILLIIL.LJJIIZI) + ((Object) this.LJIILLIIL.LIZ) + "/stickers/list"), null, null, null, null, null, null, 254);
    }

    @Override // com.ss.ugc.effectplatform.task.BaseNetworkTask
    public final AbstractC2317351FgY LJIL(IJsonConverter jsonConverter, String responseString) {
        Intrinsics.checkNotNullParameter(jsonConverter, "jsonConverter");
        Intrinsics.checkNotNullParameter(responseString, "responseString");
        return (AbstractC2317351FgY) jsonConverter.LIZ.convertJsonToObj(responseString, GifProviderEffectListResponse.class);
    }

    @Override // com.ss.ugc.effectplatform.task.BaseNetworkTask
    public final void LJIILL(String str, String str2, ExceptionResult exceptionResult) {
        Intrinsics.checkNotNullParameter(exceptionResult, "exceptionResult");
        exceptionResult.LIZ(null, null, null);
        super.LJIILL(str, str2, exceptionResult);
    }

    @Override // com.ss.ugc.effectplatform.task.BaseNetworkTask
    public final void LJIIZILJ(long j, long j2, long j3, AbstractC2317351FgY abstractC2317351FgY) {
        final List<ProviderEffect> sticker_list;
        ProviderEffectModel gifs;
        final GifProviderEffectListResponse result = (GifProviderEffectListResponse) abstractC2317351FgY;
        Intrinsics.checkNotNullParameter(result, "result");
        GifProviderEffectModel data = result.getData();
        if (data != null && (gifs = data.getGifs()) != null) {
            sticker_list = gifs.getSticker_list();
        } else {
            sticker_list = null;
        }
        if (sticker_list != null && !sticker_list.isEmpty()) {
            for (ProviderEffect providerEffect : sticker_list) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(this.LJIILLIIL.LJIIIZ);
                FileManager.LIZ.getClass();
                sb.append(FileManager.LJFF);
                sb.append(providerEffect.getId());
                sb.append(".gif");
                providerEffect.setPath(StringBuilderCache.release(sb));
            }
        }
        if (this.LJIJJLI && sticker_list != null && !sticker_list.isEmpty()) {
            IEffectPlatformBaseListener iEffectPlatformBaseListenerLIZ = this.LJIILLIIL.LJJJ.LIZ(this.LJIIZILJ);
            if (iEffectPlatformBaseListenerLIZ instanceof InterfaceC2316951Ffu) {
                LJIIIIZZ(new ALambdaS575S0200000_50(iEffectPlatformBaseListenerLIZ, (IEffectPlatformBaseListener<GifProviderEffectListResponse>) result, (GifProviderEffectListResponse) BuildConfig.VERSION_CODE));
            }
            C0G3E c0g3e = new C0G3E(sticker_list, this, result) { // from class: X.1FfZ
                public final List<ProviderEffect> LIZ = new ArrayList();
                public final List<ProviderEffect> LIZIZ = new ArrayList();
                public final int LIZJ;
                public final /* synthetic */ List<ProviderEffect> LIZLLL;
                public final /* synthetic */ C2316671FfS LJ;
                public final /* synthetic */ GifProviderEffectListResponse LJFF;

                @Override // X.C0G3E
                public final void onProgress(ProviderEffect providerEffect2, int i, long j4) {
                }

                public final void LIZJ() {
                    if (((ArrayList) this.LIZIZ).size() > 0) {
                        C2316671FfS c2316671FfS = this.LJ;
                        GifProviderEffectListResponse gifProviderEffectListResponse = this.LJFF;
                        ExceptionResult exceptionResult = new ExceptionResult(1);
                        IEffectPlatformBaseListener iEffectPlatformBaseListenerLIZ2 = c2316671FfS.LJIILLIIL.LJJJ.LIZ(c2316671FfS.LJIIZILJ);
                        if (iEffectPlatformBaseListenerLIZ2 instanceof InterfaceC2316951Ffu) {
                            ((InterfaceC2316951Ffu) iEffectPlatformBaseListenerLIZ2).LIZIZ();
                        } else if (iEffectPlatformBaseListenerLIZ2 != null) {
                            iEffectPlatformBaseListenerLIZ2.onFail(gifProviderEffectListResponse, exceptionResult);
                        }
                        c2316671FfS.LJIILLIIL.LJJJ.LIZJ(c2316671FfS.LJIIZILJ);
                        return;
                    }
                    C2316671FfS c2316671FfS2 = this.LJ;
                    GifProviderEffectListResponse gifProviderEffectListResponse2 = this.LJFF;
                    IEffectPlatformBaseListener iEffectPlatformBaseListenerLIZ3 = c2316671FfS2.LJIILLIIL.LJJJ.LIZ(c2316671FfS2.LJIIZILJ);
                    if (iEffectPlatformBaseListenerLIZ3 instanceof InterfaceC2316951Ffu) {
                        ((InterfaceC2316951Ffu) iEffectPlatformBaseListenerLIZ3).onDownloadSuccess();
                    } else if (iEffectPlatformBaseListenerLIZ3 != null) {
                        iEffectPlatformBaseListenerLIZ3.onSuccess(gifProviderEffectListResponse2);
                    }
                    c2316671FfS2.LJIILLIIL.LJJJ.LIZJ(c2316671FfS2.LJIIZILJ);
                }

                @Override // com.ss.ugc.effectplatform.listener.IEffectPlatformBaseListener
                public final void onSuccess(ProviderEffect response) {
                    Intrinsics.checkNotNullParameter(response, "response");
                    ((ArrayList) this.LIZ).add(response);
                    if (((ArrayList) this.LIZ).size() + ((ArrayList) this.LIZIZ).size() == this.LIZJ) {
                        LIZJ();
                    }
                }

                @Override // com.ss.ugc.effectplatform.listener.IEffectPlatformBaseListener
                public final void onFail(ProviderEffect providerEffect2, ExceptionResult exception) {
                    Intrinsics.checkNotNullParameter(exception, "exception");
                    ((ArrayList) this.LIZIZ).add(providerEffect2);
                    if (((ArrayList) this.LIZ).size() + ((ArrayList) this.LIZIZ).size() == this.LIZJ) {
                        LIZJ();
                    }
                }

                /* JADX WARN: Multi-variable type inference failed */
                {
                    this.LIZLLL = sticker_list;
                    this.LJ = this;
                    this.LJFF = result;
                    this.LIZJ = sticker_list.size();
                }
            };
            for (ProviderEffect providerEffect2 : sticker_list) {
                String strLIZ = C2316971Ffw.LIZ();
                this.LJIILLIIL.LJJJ.LIZIZ(strLIZ, c0g3e);
                EffectConfig effectConfig = this.LJIILLIIL;
                C2316561FfH c2316561FfH = effectConfig.LJJIIZ;
                if (c2316561FfH != null) {
                    c2316561FfH.LIZ(new DownloadProviderEffectTask(effectConfig, providerEffect2, strLIZ));
                }
            }
            return;
        }
        super.LJIIZILJ(j, j2, j3, result);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2316671FfS(EffectConfig effectConfig, String taskFlag, String giphyIds, String str, Map<String, String> map, boolean z) {
        super(effectConfig.LJIL.LIZ, effectConfig.LJIJJLI, effectConfig.LJJJ, taskFlag, effectConfig.LJJJIL);
        Intrinsics.checkNotNullParameter(effectConfig, "effectConfig");
        Intrinsics.checkNotNullParameter(taskFlag, "taskFlag");
        Intrinsics.checkNotNullParameter(giphyIds, "giphyIds");
        this.LJIILLIIL = effectConfig;
        this.LJIIZILJ = taskFlag;
        this.LJIJ = giphyIds;
        this.LJIJI = str;
        this.LJIJJ = map;
        this.LJIJJLI = z;
    }
}
