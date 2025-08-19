package X;

import android.graphics.Rect;
import android.graphics.drawable.NinePatchDrawable;
import android.util.LruCache;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.abtest.IMBubbleResourceManagerConfig;
import com.ss.android.ugc.aweme.im.business.chatbgandbubble.bubble.ChatBubbleHelper;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import java.util.List;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0vU3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1748160vU3 {
    public static final LruCache<String, NinePatchDrawable> LIZ = new LruCache<>(100);

    public static NinePatchDrawable LIZJ(String bubbleId, boolean z) {
        Intrinsics.checkNotNullParameter(bubbleId, "bubbleId");
        return LIZ.get(LIZIZ(bubbleId, z));
    }

    public static String LIZIZ(String str, boolean z) {
        if (z) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("self_");
            sb.append(str);
            return StringBuilderCache.release(sb);
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("peer_");
        sb2.append(str);
        return StringBuilderCache.release(sb2);
    }

    public static void LIZ(final String bubbleId, final boolean z, final String source, final InterfaceC1748220vU9 dataProvider) {
        final C1748200vU7 c1748200vU7;
        C425501eM c425501eMLIZ;
        boolean z2;
        C425401eL c425401eLLIZ;
        List<String> listLIZIZ;
        C425401eL c425401eLLIZ2;
        Intrinsics.checkNotNullParameter(bubbleId, "bubbleId");
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(dataProvider, "dataProvider");
        NinePatchDrawable ninePatchDrawableLIZJ = LIZJ(bubbleId, z);
        Rect rectLIZ = C1748120vTz.LIZ(bubbleId, z);
        String strLIZIZ = C1748120vTz.LIZIZ(z);
        Keva keva = C1748120vTz.LIZ;
        String string = keva.getString(C1748120vTz.LIZJ(bubbleId, strLIZIZ, "bg"), "");
        if (string == null) {
            string = "";
        }
        if (C1748120vTz.LIZLLL(bubbleId).length() != 0 && Math.abs(keva.getFloat(C1748120vTz.LIZJ(bubbleId, "", "ho"), Float.MAX_VALUE) - Float.MAX_VALUE) > 1.0f && Math.abs(keva.getFloat(C1748120vTz.LIZJ(bubbleId, "", "vo"), Float.MAX_VALUE) - Float.MAX_VALUE) > 1.0f) {
            c1748200vU7 = new C1748200vU7(C1748120vTz.LIZLLL(bubbleId), Float.valueOf(keva.getFloat(C1748120vTz.LIZJ(bubbleId, "", "ho"), Float.MAX_VALUE)), Float.valueOf(keva.getFloat(C1748120vTz.LIZJ(bubbleId, "", "vo"), Float.MAX_VALUE)));
        } else {
            c1748200vU7 = null;
        }
        C425601eN c425601eN = IMBubbleResourceManagerConfig.LIZ;
        Lazy lazy = IMBubbleResourceManagerConfig.LIZIZ;
        C425501eM c425501eMLIZ2 = ((C425601eN) lazy.getValue()).LIZ();
        if ((c425501eMLIZ2 != null && (c425401eLLIZ2 = c425501eMLIZ2.LIZ()) != null && c425401eLLIZ2.LIZ() == 1) || ((c425501eMLIZ = ((C425601eN) lazy.getValue()).LIZ()) != null && (c425401eLLIZ = c425501eMLIZ.LIZ()) != null && (listLIZIZ = c425401eLLIZ.LIZIZ()) != null && listLIZIZ.contains(bubbleId))) {
            z2 = false;
        } else {
            z2 = true;
        }
        if (c1748200vU7 != null && ninePatchDrawableLIZJ != null && rectLIZ != null) {
            IMLog2.LJIIJ(IMModuleTag.CHAT_BUBBLE, "getBubbleDetailInfo:from cache drawable", null);
            dataProvider.LIZIZ(ninePatchDrawableLIZJ, rectLIZ, c1748200vU7, "memory cache");
        } else if (z2 && c1748200vU7 != null && string.length() != 0 && rectLIZ != null) {
            ChatBubbleHelper.LJIIL(bubbleId, z, string, new InterfaceC1748260vUD() { // from class: X.0vU5
                @Override // X.InterfaceC1748260vUD
                public final void onFail(String error) {
                    Intrinsics.checkNotNullParameter(error, "error");
                    new C1748150vU2(dataProvider).LIZ(bubbleId, source, z);
                    IMModuleTag iMModuleTag = IMModuleTag.CHAT_BUBBLE;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("getBubbleDetailInfo:error:");
                    sb.append(error);
                    IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
                }

                @Override // X.InterfaceC1748260vUD
                public final void LIZ(NinePatchDrawable drawable, Rect padding) {
                    Intrinsics.checkNotNullParameter(drawable, "drawable");
                    Intrinsics.checkNotNullParameter(padding, "padding");
                    dataProvider.LIZIZ(drawable, padding, c1748200vU7, "disk cache");
                    IMLog2.LJIIJ(IMModuleTag.CHAT_BUBBLE, "getBubbleDetailInfo:success", null);
                }
            });
        } else {
            IMLog2.LJIIJ(IMModuleTag.CHAT_BUBBLE, "getBubbleDetailInfo:from net", null);
            new C1748150vU2(dataProvider).LIZ(bubbleId, source, z);
        }
    }
}
