package X;

import androidx.appcompat.widget.FitWindowsLinearLayout;
import com.minigame.merge.option.net.TmaRequest;
import com.minigame.merge.option.net.TmaResponse;
import com.tt.miniapphost.process.callback.IpcCallbackManagerProxy;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import org.json.JSONObject;

/* renamed from: X.0J1s, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C489570J1s {
    public static final List<Class<?>> LIZ = Arrays.asList(IpcCallbackManagerProxy.class, C0H3S.class, C491160J7v.class, C496510JSk.class, FitWindowsLinearLayout.class, TmaRequest.class, TmaResponse.class);
    public static final ArrayList<String> LIZIZ = new ArrayList<>(Arrays.asList("kotlin.sequences.SequencesKt", "kotlin.text.StringsKt", "kotlin.sequences.SequencesKt___SequencesKt", "kotlin.sequences.SequencesKt___SequencesJvmKt", "com.bytedance.lynx.webview.glue.IWebViewExtension", "com.bytedance.minigame.merge.app.minigame.business.social.share.record.GameRecordManager", "android.net.http.HttpResponseCache", "okio.AsyncTimeout", "androidx.appcompat.app.AppCompatDelegateImpl", "androidx.appcompat.app.AppCompatViewInflater", "androidx.lifecycle.LiveData", "com.bytedance.bdp.service.plug.image.fresco.BdpImageServiceImpl", "com.bytedance.bdp.service.plug.image.fresco.ImageLoadHelper", "com.bytedance.bdp.service.plug.image.fresco.FrescoLoader", "kotlin.collections.ArraysKt___ArraysKt", "androidx.fragment.app.FragmentActivity", "androidx.fragment.app.FragmentController", "androidx.core.view.ViewCompat"));
    public static final List<String> LIZJ;

    static {
        List<String> listEmptyList;
        JSONObject jSONObjectLIZ = C472780IZd.LIZ("mgl_init_async_ab");
        if (jSONObjectLIZ != null && jSONObjectLIZ.optBoolean("preload_class", false)) {
            listEmptyList = Arrays.asList("com.bytedance.minigame.stark.common.gamemanager.StarkGameManager", "okhttp3.internal.http2.Http2", "okhttp3.internal.http2.Huffman", "com.facebook.imagepipeline.memory.NativeMemoryChunk", "com.bytedance.tma.base.account.AccountInfoProvider", "okhttp3.internal.http2.Hpack", "com.bytedance.bdp.cpapi.apt.api.miniGameBasic.info.MiniGameBasicApiInfoHolder", "kotlin.jvm.internal.ClassReference", "com.tt.miniapp.settings.keys.Settings", "com.tt.miniapp.jsbridge.JsRuntime");
        } else {
            listEmptyList = Collections.emptyList();
        }
        LIZJ = listEmptyList;
    }
}
