package X;

import com.ss.android.ugc.playerkit.cache.ICacheManager;
import com.ss.android.ugc.playerkit.exp.PlayerSettingCenter;
import com.ss.android.ugc.playerkit.simapicommon.model.SimBitRate;
import com.ss.android.ugc.playerkit.simapicommon.model.SimVideoUrlModel;
import com.ss.android.ugc.playerkit.videoview.urlselector.Input;
import com.ss.android.ugc.playerkit.videoview.urlselector.Output;
import com.ss.android.ugc.playerkit.videoview.urlselector.VideoUrlHook;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.13Of, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C20044613Of implements VideoUrlHook {
    public static final C20044613Of a = new C20044613Of();

    @Override // com.ss.android.ugc.playerkit.videoview.urlselector.VideoUrlHook
    public final boolean LIZIZ() {
        return true;
    }

    @Override // com.ss.android.ugc.playerkit.videoview.urlselector.VideoUrlHook
    public final String getName() {
        return "SelectBitrateFromMemoryCacheUrlHook";
    }

    @Override // com.ss.android.ugc.playerkit.videoview.urlselector.VideoUrlHook
    public final /* synthetic */ boolean hookBeforeSelect() {
        return VideoUrlHook.CC.$default$hookBeforeSelect(this);
    }

    @Override // com.ss.android.ugc.playerkit.videoview.urlselector.VideoUrlHook
    public final boolean isValid() {
        Boolean enableSelectBitrateFromMemoryCache = PlayerSettingCenter.getEnableSelectBitrateFromMemoryCache();
        Intrinsics.checkNotNullExpressionValue(enableSelectBitrateFromMemoryCache, "<get-enableSelectBitrateFromMemoryCache>(...)");
        return enableSelectBitrateFromMemoryCache.booleanValue();
    }

    @Override // com.ss.android.ugc.playerkit.videoview.urlselector.VideoUrlHook
    public final Output process(VideoUrlHook.Chain chain) {
        SimVideoUrlModel urlModel;
        List<SimBitRate> bitRate;
        Object obj = null;
        if (chain == null) {
            return null;
        }
        Input input = chain.input();
        if (input != null && (urlModel = input.getUrlModel()) != null) {
            ICacheManager.LIZ.getClass();
            C13QJ c13qjLIZLLL = C13QU.LIZ().LIZLLL(urlModel, ICacheManager.CacheMode.FromMemory);
            if (c13qjLIZLLL.LIZIZ() > 0 && (bitRate = urlModel.getBitRate()) != null) {
                Iterator<T> it = bitRate.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    Object next = it.next();
                    if (Intrinsics.areEqual(((SimBitRate) next).getUrlKey(), c13qjLIZLLL.key())) {
                        obj = next;
                        break;
                    }
                }
                SimBitRate simBitRate = (SimBitRate) obj;
                if (simBitRate != null) {
                    return C20042413Nj.LIZ(this, simBitRate.urlList(), urlModel, simBitRate, input);
                }
            }
            return chain.proceed(input);
        }
        if (chain == null) {
            return null;
        }
        return chain.proceed(input);
    }
}
