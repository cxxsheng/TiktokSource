package X;

import com.bytedance.ies.nleeditor.NLE;
import com.bytedance.ies.nleimage.jni.Config;
import com.bytedance.ies.nleimage.jni.FileSystem;
import com.bytedance.ies.nleimage.jni.NLEImageSwigJNI;
import com.ss.android.ugc.aweme.editor.nle.utils.NLEImageFileSystem;
import kotlin.Lazy;
import kotlin.collections.CollectionsKt__CollectionsKt;

/* renamed from: X.1G2S, reason: invalid class name */
/* loaded from: classes47.dex */
public final class C1G2S {
    public static final C1G2S LIZ = new C1G2S();
    public static boolean LIZIZ;

    public final synchronized void LIZ() {
        if (LIZIZ) {
            return;
        }
        C2317371Fga.LJ();
        NLE nle = NLE.LIZ;
        NLE.LIZLLL.LIZ(CollectionsKt__CollectionsKt.arrayListOf("nleimagejni"));
        Lazy<NLEImageFileSystem> lazy = NLEImageFileSystem.LIZ;
        NLEImageFileSystem value = NLEImageFileSystem.LIZ.getValue();
        NLEImageSwigJNI.NLEImage_setFileSystem(FileSystem.getCPtr(value), value);
        Config config = new Config();
        NLEImageSwigJNI.Config_enable_hit_transparent_set(config.LIZ, config, false);
        NLEImageSwigJNI.NLEImage_setConfig(config.LIZ, config);
        LIZIZ = true;
    }
}
