package X;

import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.im.abtest.ImTextMergeEmojiExperiment;
import com.ss.android.ugc.aweme.im.abtest.ImTextMergeEmojiSettings;
import com.ss.android.ugc.aweme.im.business.chat.feature.emojihorizontal.autoemoji.AutoEmojiCacheManager;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import java.io.File;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;

/* renamed from: X.0v9z, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1735720v9z {
    public static final Map<String, UrlModel> LIZ;
    public static final Map<String, C0IQS> LIZIZ;
    public static final Map<String, NextLiveData<Integer>> LIZJ;
    public static final C1735850vAC<String, String> LIZLLL;
    public static boolean LJ;

    static {
        C1735720v9z c1735720v9z = new C1735720v9z();
        LIZ = new LinkedHashMap();
        LIZIZ = new LinkedHashMap();
        LIZJ = new LinkedHashMap();
        ImTextMergeEmojiSettings.LIZIZ.getValue();
        C1735850vAC<String, String> c1735850vAC = new C1735850vAC<>(30);
        c1735850vAC.LIZ = new InterfaceC1735860vAD<String, String>() { // from class: X.0vA0
            @Override // X.InterfaceC1735860vAD
            public final void LIZ(String key, String str, String str2) {
                String str3 = str;
                Intrinsics.checkNotNullParameter(key, "key");
                if (str3 != null) {
                    Map<String, UrlModel> map = C1735720v9z.LIZ;
                    File file = new File(str3);
                    if (file.exists()) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file);
                    }
                }
            }
        };
        LIZLLL = c1735850vAC;
        if (ImTextMergeEmojiExperiment.LIZ()) {
            EventBusWrapper.register(c1735720v9z);
        }
    }

    public static String LIZIZ() {
        StringBuilder sb = StringBuilderCache.get();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(C1737230vCQ.LIZIZ());
        sb2.append("generate_emoji");
        sb.append(StringBuilderCache.release(sb2));
        sb.append("/font");
        return StringBuilderCache.release(sb);
    }

    @Subscribe
    public final void onCloneXSuccess(C1851200yAF event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (((Boolean) ImTextMergeEmojiExperiment.LIZIZ.getValue()).booleanValue()) {
            boolean z = AutoEmojiCacheManager.LIZIZ;
            C1735640v9r.LIZ().evictAll();
        } else {
            ((LinkedHashMap) LIZ).clear();
            C1754050vdY.LJ().LJLIL(MapsKt__MapsKt.emptyMap());
        }
    }

    public static void LIZ(UrlModel urlModel, String str) {
        List<String> urlList;
        if (ImTextMergeEmojiExperiment.LIZ() && urlModel != null && urlModel.getUrlList() != null && str != null && (urlList = urlModel.getUrlList()) != null && (!urlList.isEmpty())) {
            Map<String, UrlModel> map = LIZ;
            if (!map.containsKey(str)) {
                map.put(str, urlModel);
                C1754050vdY.LJ().LJLIL(map);
            }
        }
    }
}
