package X;

import com.bytedance.android.live.core.tetris.layer.initialization.LayerIndex;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.06Eo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public /* synthetic */ class C1616706Eo {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[LayerIndex.values().length];
        try {
            iArr[LayerIndex.INDEX_SERVICE.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.co.tet.componentx.ComponentManager$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[LayerIndex.INDEX_XML.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.a.l.co.tet.componentx.ComponentManager$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
