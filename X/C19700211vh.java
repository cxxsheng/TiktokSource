package X;

import com.bytedance.android.gamecp.host_api.model.introducecard.IntroduceCardDisplayInfo;
import com.bytedance.android.gamecp.live_impl.RoomContext;
import com.bytedance.android.livesdkapi.room.controller.ILiveRoomControllerProvider;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.11vh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19700211vh {
    public static final void LIZ(IntroduceCardDisplayInfo display, String str, ILiveRoomControllerProvider.ProviderSource source) {
        InterfaceC1162204Zt<IntroduceCardDisplayInfo> interfaceC1162204ZtEl1;
        Intrinsics.checkNotNullParameter(display, "display");
        Intrinsics.checkNotNullParameter(source, "source");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("定时讲解配置请求结果: 启用定时卡=");
        sb.append(display.timerCardSwitchOpen);
        sb.append("，讲解时长=");
        sb.append(display.displayDuration);
        sb.append("，隐藏时长=");
        sb.append(display.timerSpan);
        sb.append("，循环次数=");
        sb.append(display.timerLoopCnt);
        sb.append(", 无服务卡，是否开启智能讲解预测=");
        sb.append(display.a);
        C1EWE.LIZIZ(4, "IntroduceCardDataUtils", StringBuilderCache.release(sb));
        C19650511ng c19650511ng = RoomContext.g1;
        if (str == null) {
            str = "";
        }
        String strName = source.name();
        c19650511ng.getClass();
        RoomContext roomContextLIZIZ = C19650511ng.LIZIZ("", str, strName);
        if (roomContextLIZIZ != null && (interfaceC1162204ZtEl1 = roomContextLIZIZ.el1()) != null) {
            interfaceC1162204ZtEl1.setValue(display);
        }
    }
}
