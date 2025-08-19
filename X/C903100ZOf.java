package X;

import com.bytedance.android.live.platformplayer.layout.LivePlayerLayoutContext;
import com.bytedance.android.livesdk.player.game.MultiRenderSeiFrame;
import com.bytedance.android.livesdk.player.game.MultiRenderSeiFrame$Companion$frameFifoCache$2$1;
import com.bytedance.android.livesdkapi.depend.model.live.IBaseStreamUrl;
import com.bytedance.android.livesdkapi.depend.model.live.IExtension;
import com.bytedance.android.livesdkapi.model.PlayerMainApplyConfig;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__IndentKt;

/* renamed from: X.0ZOf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C903100ZOf {
    public final InterfaceC903090ZOe LIZ;
    public PlayerMainApplyConfig LIZIZ;
    public InterfaceC903120ZOh LIZJ;

    public C903100ZOf(InterfaceC903090ZOe layout) {
        Intrinsics.checkNotNullParameter(layout, "layout");
        this.LIZ = layout;
    }

    public static C903140ZOj LIZ(InterfaceC903090ZOe interfaceC903090ZOe, String str, LivePlayerLayoutContext livePlayerLayoutContext) {
        IExtension extension;
        String multiViewData;
        Lazy<MultiRenderSeiFrame$Companion$frameFifoCache$2$1> lazy = MultiRenderSeiFrame.LJII;
        MultiRenderSeiFrame multiRenderSeiFrameLIZ = C903200ZOp.LIZ(str, interfaceC903090ZOe.LIZIZ());
        IBaseStreamUrl iBaseStreamUrl = livePlayerLayoutContext.LJIILJJIL;
        if (iBaseStreamUrl != null && (extension = iBaseStreamUrl.getExtension()) != null && (multiViewData = extension.getMultiViewData()) != null && multiViewData.length() != 0) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("{\"multi_view_data\":");
            sb.append(multiViewData);
            sb.append('}');
            MultiRenderSeiFrame multiRenderSeiFrameLIZ2 = C903200ZOp.LIZ(StringsKt__IndentKt.trimIndent(StringBuilderCache.release(sb)), interfaceC903090ZOe.LIZIZ());
            if (multiRenderSeiFrameLIZ2 != null && ((Number) multiRenderSeiFrameLIZ2.LJ.getValue()).longValue() != 0 && ((Number) multiRenderSeiFrameLIZ2.LJ.getValue()).longValue() > ((Number) multiRenderSeiFrameLIZ.LJ.getValue()).longValue()) {
                multiRenderSeiFrameLIZ = multiRenderSeiFrameLIZ2;
            }
        }
        return interfaceC903090ZOe.LIZ(multiRenderSeiFrameLIZ, livePlayerLayoutContext);
    }
}
