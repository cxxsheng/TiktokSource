package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.services.external.ui.CanvasNewStyleConfig;
import com.ss.android.ugc.aweme.services.social.StoryPublishInfo;
import com.ss.android.ugc.aweme.utils.StringUtilsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0L93, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C0L93 {
    public static final /* synthetic */ int LIZ = 0;

    public static boolean LIZ(StoryPublishInfo publishInfo) {
        boolean z;
        String animPath;
        Intrinsics.checkNotNullParameter(publishInfo, "publishInfo");
        if (C0L94.LIZ.length == 0) {
            z = true;
        } else {
            z = false;
        }
        boolean z2 = !z;
        CanvasNewStyleConfig canvasNewStyleConfig = publishInfo.getCanvasNewStyleConfig();
        String animPath2 = null;
        if (canvasNewStyleConfig != null) {
            animPath = canvasNewStyleConfig.getAnimPath();
        } else {
            animPath = null;
        }
        boolean zIsNonNullOrEmpty = StringUtilsKt.isNonNullOrEmpty(animPath);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("newStyleValid stylesNotEmpty=");
        sb.append(z2);
        sb.append(", validEffectPath=");
        sb.append(zIsNonNullOrEmpty);
        sb.append(", path=");
        CanvasNewStyleConfig canvasNewStyleConfig2 = publishInfo.getCanvasNewStyleConfig();
        if (canvasNewStyleConfig2 != null) {
            animPath2 = canvasNewStyleConfig2.getAnimPath();
        }
        sb.append(animPath2);
        C0L9D.LIZ(StringBuilderCache.release(sb));
        if (!zIsNonNullOrEmpty || !z2) {
            return false;
        }
        return true;
    }
}
