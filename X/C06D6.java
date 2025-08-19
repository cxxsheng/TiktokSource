package X;

import com.bytedance.android.live.core.tetris.layer.core.descriptor.ElementType;

/* renamed from: X.06D6, reason: invalid class name */
/* loaded from: classes34.dex */
public final class C06D6 {
    public static final ElementType LIZ;
    public static final ElementType LIZIZ;
    public static final ElementType LIZJ;
    public static final ElementType LIZLLL;

    static {
        new ElementType("赛事直播间横屏第一行标题", "matchLandscapeTitle");
        LIZ = new ElementType("节目直播间多Tab框架下礼物托盘", "multiTagGiftTray");
        LIZIZ = new ElementType("直播间多Tab架构", "liveTabsWidget");
        new ElementType("多Tab聊天频道的气泡提示", "chatChannelBubble");
        LIZJ = new ElementType("多Tab气泡提示", "multiTabBubble");
        new ElementType("多Tab聊天频道选择小窗", "chatChannelPopup");
        LIZLLL = new ElementType("多Tab直播间pad横屏用来给竖屏 chat tab 做占位", "multiTabPadLandscapePlaceHolder");
    }
}
