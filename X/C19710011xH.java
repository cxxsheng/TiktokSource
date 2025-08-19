package X;

import Y.ACListenerS43S0100000_6;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.gamecp.common.track.GamecpTracker;
import com.bytedance.android.gamecp.common.track.TrackRegisterStrategy;
import com.bytedance.android.gamecp.gamecpstrategy_impl.strategy.data.FeedContentType;
import com.bytedance.android.gamecp.host_api.HostProxy;
import com.bytedance.android.gamecp.host_api.strategy.IFeedPlayerController;
import com.bytedance.android.gamecp.host_api.strategy.card.LiveAction$ActionType;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.ALambdaS615S0200000_39;
import kotlin.jvm.internal.ALambdaS923S0100000_39;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.11xH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19710011xH extends RecyclerView.ViewHolder {
    public final String a;
    public final String b;
    public final boolean c;
    public final FrameLayout d;
    public final FrameLayout e;
    public final InterfaceC19710611xN f;
    public final TextView g;
    public C19713211xn h;
    public final ImageView i;
    public IFeedPlayerController j;

    public final void i2() {
        IFeedPlayerController iFeedPlayerController = this.j;
        if (iFeedPlayerController != null) {
            if (iFeedPlayerController.isMute()) {
                this.i.setImageResource(R.drawable.__res_0x7f08224a);
            } else {
                this.i.setImageResource(R.drawable.__res_0x7f08224c);
            }
        }
    }

    public final void h2(InterfaceC19711611xX room, IFeedPlayerController iFeedPlayerController, String tabName) {
        IFeedPlayerController iFeedPlayerController2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        String strRelease;
        Intrinsics.checkNotNullParameter(room, "room");
        Intrinsics.checkNotNullParameter(tabName, "tabName");
        this.j = iFeedPlayerController;
        InterfaceC19710611xN interfaceC19710611xN = this.f;
        if (interfaceC19710611xN != null && iFeedPlayerController != null) {
            interfaceC19710611xN.LJFF(room, iFeedPlayerController);
        }
        C19713211xn c19713211xn = this.h;
        if (c19713211xn != null) {
            c19713211xn.LIZIZ();
        }
        this.h = new C19713211xn();
        this.g.setText(room.LIZ());
        int userCount = room.getUserCount();
        if (!this.c) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id._3bo_res_0x7f0abe9c);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
            TextView textView = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
            if (userCount <= 100) {
                textView.setVisibility(8);
            } else {
                textView.setVisibility(0);
                if (userCount < 10000) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(userCount);
                    sb.append("人观看");
                    strRelease = StringBuilderCache.release(sb);
                } else {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append(userCount / 10000);
                    sb2.append('.');
                    sb2.append((userCount / 1000) & 1);
                    sb2.append("w人观看");
                    strRelease = StringBuilderCache.release(sb2);
                }
                textView.setText(strRelease);
            }
        }
        i2();
        if (this.c && Intrinsics.areEqual(this.a, "promote_detail") && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id._0xy_res_0x7f0aaf3c)) != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(0);
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.i, new ACListenerS43S0100000_6(this, 26));
        GamecpTracker gamecpTracker = GamecpTracker.LIZ;
        GamecpTracker.LJIIZILJ(this.i, "video_voice", MapsKt__MapsKt.emptyMap(), new TrackRegisterStrategy() { // from class: X.11xI
            @Override // com.bytedance.android.gamecp.common.track.TrackRegisterStrategy
            public final int getAutoReportStrategy() {
                return 4;
            }

            @Override // com.bytedance.android.gamecp.common.track.TrackRegisterStrategy
            public final Map<String, String> getClickTempExtraAttrs() {
                String str;
                IFeedPlayerController iFeedPlayerController3 = this.LIZ.j;
                if (iFeedPlayerController3 != null && !iFeedPlayerController3.isMute()) {
                    str = "on";
                } else {
                    str = "off";
                }
                return MapsKt__MapsJVMKt.mapOf(TuplesKt.to("click_type", str));
            }
        }, false, 48);
        C19713211xn c19713211xn2 = this.h;
        if (c19713211xn2 != null) {
            c19713211xn2.LIZ(this.e, new ALambdaS615S0200000_39(room, this, 6));
        }
        InterfaceC19710611xN interfaceC19710611xN2 = this.f;
        if (interfaceC19710611xN2 != null && (iFeedPlayerController2 = this.j) != null) {
            iFeedPlayerController2.LJFF(interfaceC19710611xN2);
        }
        InterfaceC19710611xN interfaceC19710611xN3 = this.f;
        if (interfaceC19710611xN3 != null) {
            interfaceC19710611xN3.LJI(LiveAction$ActionType.ACTION_MUTE, new ALambdaS923S0100000_39(this, 296));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C19710011xH(View itemView, String enterFrom, String enterMethod, boolean z) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        this.a = enterFrom;
        this.b = enterMethod;
        this.c = z;
        if (z && Intrinsics.areEqual(enterFrom, "promote_detail_walkthrough")) {
            itemView.setBackground(C826900WPd.LJFF(R.drawable.__res_0x7f082279));
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.avatar_container);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        FrameLayout frameLayout = (FrameLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        this.d = frameLayout;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.tkn);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        FrameLayout frameLayout2 = (FrameLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        this.e = frameLayout2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._3bn_res_0x7f0abe9b);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.g = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.m85);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        this.i = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        FeedContentType.LIVE_STREAM.getType();
        InterfaceC19710611xN interfaceC19710611xNLIZIZ = HostProxy.getHostService().getStrategyService().LIZIZ();
        this.f = interfaceC19710611xNLIZIZ;
        if (interfaceC19710611xNLIZIZ != null) {
            interfaceC19710611xNLIZIZ.LJIIL(frameLayout2, z);
            interfaceC19710611xNLIZIZ.LIZ(frameLayout, z);
        }
    }
}
