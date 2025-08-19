package X;

import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.simkit.SimKitService;
import com.ss.android.ugc.aweme.video.preload.IVideoPreloadManager;
import com.ss.android.ugc.playerkit.exp.PlayerSettingCenter;
import com.ss.android.ugc.playerkit.simapicommon.model.SimVideoUrlModel;
import com.ss.android.ugc.playerkit.videoview.urlselector.Input;
import com.ss.android.ugc.playerkit.videoview.urlselector.Output;
import com.ss.android.ugc.playerkit.videoview.urlselector.VideoUrlHook;

/* renamed from: X.13Ne, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C20041913Ne implements VideoUrlHook {
    public static final IVideoPreloadManager a = C13J7.LIZ();
    public static final InterfaceC20042113Ng b = C01VX.LIZ().getConfig().getCommonConfig().getVideoUrlHookHook();

    @Override // com.ss.android.ugc.playerkit.videoview.urlselector.VideoUrlHook
    public final boolean LIZIZ() {
        return true;
    }

    @Override // com.ss.android.ugc.playerkit.videoview.urlselector.VideoUrlHook
    public final String getName() {
        return "EngineCacheUrlHook";
    }

    @Override // com.ss.android.ugc.playerkit.videoview.urlselector.VideoUrlHook
    public final boolean hookBeforeSelect() {
        return false;
    }

    @Override // com.ss.android.ugc.playerkit.videoview.urlselector.VideoUrlHook
    public final /* synthetic */ boolean isValid() {
        return VideoUrlHook.CC.$default$isValid(this);
    }

    @Override // com.ss.android.ugc.playerkit.videoview.urlselector.VideoUrlHook
    public final Output process(VideoUrlHook.Chain chain) {
        String bitRatedRatioUri;
        String strLJIIJ;
        String str;
        String[] strArr;
        Input input = chain.input();
        SimVideoUrlModel urlModel = input.getUrlModel();
        if (urlModel == null) {
            return new Output("", this, input);
        }
        int iLJJLIIJ = 0;
        if (!urlModel.isUseMdlAndVideoCache() && (strArr = input.LIZJ) != null && strArr.length > 0) {
            return new Output(strArr[0], this, input);
        }
        InterfaceC20042113Ng interfaceC20042113Ng = b;
        if (interfaceC20042113Ng == null || (strLJIIJ = interfaceC20042113Ng.LIZ(urlModel)) == null || TextUtils.isEmpty(strLJIIJ)) {
            if (PlayerSettingCenter.getFixMDLProxyKey().booleanValue()) {
                bitRatedRatioUri = input.LIZIZ;
            } else {
                bitRatedRatioUri = urlModel.getBitRatedRatioUri();
            }
            strLJIIJ = a.LJIIJ(urlModel, bitRatedRatioUri, input.LIZJ);
        }
        if (SimKitService.INSTANCE().getConfig().getAppConfig().isDebug()) {
            IVideoPreloadManager iVideoPreloadManagerLIZ = C13U1.LIZ();
            if (iVideoPreloadManagerLIZ != null) {
                iLJJLIIJ = iVideoPreloadManagerLIZ.LJJLIIJ(urlModel);
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("EngineCacheUrlHook: hitCacheSize:");
            sb.append(iLJJLIIJ);
            sb.append(" ,proxyUrl:");
            sb.append(strLJIIJ);
            StringBuilderCache.release(sb);
        }
        Output output = new Output(strLJIIJ, this, input);
        C20042013Nf c20042013NfLIZ = output.LIZ();
        if (a.isInited()) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        c20042013NfLIZ.LIZ("mdl_init_status", str);
        return output;
    }
}
