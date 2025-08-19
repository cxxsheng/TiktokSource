package com.bytedance.android.livesdk.chatroom.replay.interactionmsg.danmaku.barrage;

import X.C07SO;
import X.C0UIS;
import X.C0W7U;
import X.C1610670ruI;
import X.C1610690ruK;
import X.C1610750ruQ;
import X.C1610760ruR;
import X.C1610790ruU;
import X.C1621630sBy;
import X.C1726206if;
import X.InterfaceC1610770ruS;
import X.InterfaceC1610780ruT;
import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.PopupWindow;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdk.chatroom.replay.interactionmsg.danmaku.utils.ReplayDanmakuUtilsKt;
import com.ss.android.ugc.aweme.R;
import io.reactivex.disposables.Disposable;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.ALambdaS887S0100000_3;
import kotlin.jvm.internal.ALambdaS916S0100000_32;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public final class ReplayMessageHandlePopup {
    public final InterfaceC1610780ruT LIZ;
    public final InterfaceC1610770ruS LIZIZ;
    public final C07SO LIZJ;
    public final String LIZLLL;
    public final C0W7U LJ;
    public final int LJFF;
    public final int LJI;
    public final View LJII;
    public final View LJIIIIZZ;
    public final View LJIIIZ;
    public final View LJIIJ;
    public Disposable LJIIJJI;
    public final float LJIIL;
    public final float LJIILIIL;
    public final float LJIILJJIL;
    public final float LJIILL;
    public final C1610790ruU LJIILLIIL;
    public final C1610690ruK LJIIZILJ;
    public final C1610690ruK LJIJ;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* loaded from: classes14.dex */
    public static final class TrianglePosition {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ TrianglePosition[] $VALUES;
        public static final TrianglePosition CENTER_BOTTOM;
        public static final TrianglePosition CENTER_TOP;
        public static final TrianglePosition LEFT_BOTTOM;
        public static final TrianglePosition LEFT_TOP;
        public static final TrianglePosition RIGHT_BOTTOM;
        public static final TrianglePosition RIGHT_TOP;

        public static EnumEntries<TrianglePosition> getEntries() {
            return $ENTRIES;
        }

        public static TrianglePosition[] values() {
            return (TrianglePosition[]) $VALUES.clone();
        }

        static {
            TrianglePosition trianglePosition = new TrianglePosition("CENTER_TOP", 0);
            CENTER_TOP = trianglePosition;
            TrianglePosition trianglePosition2 = new TrianglePosition("CENTER_BOTTOM", 1);
            CENTER_BOTTOM = trianglePosition2;
            TrianglePosition trianglePosition3 = new TrianglePosition("RIGHT_TOP", 2);
            RIGHT_TOP = trianglePosition3;
            TrianglePosition trianglePosition4 = new TrianglePosition("RIGHT_BOTTOM", 3);
            RIGHT_BOTTOM = trianglePosition4;
            TrianglePosition trianglePosition5 = new TrianglePosition("LEFT_TOP", 4);
            LEFT_TOP = trianglePosition5;
            TrianglePosition trianglePosition6 = new TrianglePosition("LEFT_BOTTOM", 5);
            LEFT_BOTTOM = trianglePosition6;
            TrianglePosition[] trianglePositionArr = {trianglePosition, trianglePosition2, trianglePosition3, trianglePosition4, trianglePosition5, trianglePosition6};
            $VALUES = trianglePositionArr;
            $ENTRIES = EnumEntriesKt.enumEntries(trianglePositionArr);
        }

        public static TrianglePosition valueOf(String str) {
            return (TrianglePosition) Enum.valueOf(TrianglePosition.class, str);
        }

        public TrianglePosition(String str, int i) {
        }
    }

    public final void LIZ() {
        Disposable disposable = this.LJIIJJI;
        if (disposable != null) {
            disposable.dispose();
        }
        this.LJIIJJI = null;
        if (this.LJIJ.LIZ.LIZIZ.isRunning()) {
            return;
        }
        this.LJIJ.LIZ();
    }

    public ReplayMessageHandlePopup(Context context, C1610760ruR c1610760ruR, C1610750ruQ c1610750ruQ, C07SO onMessageHandleCallback, ReplayMessagePopupScene popupScene) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(onMessageHandleCallback, "onMessageHandleCallback");
        Intrinsics.checkNotNullParameter(popupScene, "popupScene");
        this.LIZ = c1610760ruR;
        this.LIZIZ = c1610750ruQ;
        this.LIZJ = onMessageHandleCallback;
        this.LIZLLL = "VSMessageHandlePopup";
        C0W7U c0w7u = new C0W7U(this, context);
        this.LJ = c0w7u;
        this.LJIILJJIL = C1621630sBy.LIZIZ(8.0f);
        this.LJIILL = C1621630sBy.LIZIZ(4.0f);
        int[] iArr = C0UIS.LIZ;
        if (iArr[popupScene.ordinal()] == 1) {
            this.LJFF = (int) C1621630sBy.LIZIZ(75.0f);
            this.LJI = (int) C1621630sBy.LIZIZ(30.0f);
            this.LJIILIIL = C1621630sBy.LIZIZ(2.0f);
            this.LJIIL = C1621630sBy.LIZIZ(6.0f);
        } else {
            this.LJFF = (int) C1621630sBy.LIZIZ(100.0f);
            this.LJI = (int) C1621630sBy.LIZIZ(37.0f);
            this.LJIILIIL = C1621630sBy.LIZIZ(3.0f);
            this.LJIIL = C1621630sBy.LIZIZ(7.0f);
        }
        c0w7u.setContentView(LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d40ea, (ViewGroup) null));
        c0w7u.setWidth(this.LJFF);
        c0w7u.setHeight(this.LJI);
        c0w7u.setOutsideTouchable(true);
        c0w7u.setBackgroundDrawable(new ColorDrawable(0));
        c0w7u.setAnimationStyle(0);
        c0w7u.setOnDismissListener(new PopupWindow.OnDismissListener() { // from class: X.0ruP
            @Override // android.widget.PopupWindow.OnDismissListener
            public final void onDismiss() {
                InterfaceC1610770ruS interfaceC1610770ruS = this.a.LIZIZ;
                if (interfaceC1610770ruS != null) {
                    ReplayDanmakuUtilsKt.LJ(((C1610750ruQ) interfaceC1610770ruS).LIZIZ.dataCenter, false);
                }
            }
        });
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c0w7u.getContentView(), R.id.root_view);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.LJII = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c0w7u.getContentView(), R.id.content_container);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.LJIIIIZZ = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, R.id._1m1_res_0x7f0ab3cc);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.LJIIIZ = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, R.id._259_res_0x7f0abd1e);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        this.LJIIJ = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, R.id._1m5_res_0x7f0ab3d0);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, "findViewById(...)");
        TextView textView = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, R.id._1m4_res_0x7f0ab3cf);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6, "findViewById(...)");
        TextView textView2 = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6;
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "null cannot be cast to non-null type android.widget.TextView");
        TextView textView3 = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        if (iArr[popupScene.ordinal()] == 1) {
            textView.setTextSize(1, 12.0f);
            textView2.setTextSize(1, 12.0f);
            textView3.setTextSize(1, 9.0f);
        } else {
            textView.setTextSize(1, 16.0f);
            textView2.setTextSize(1, 16.0f);
            textView3.setTextSize(1, 12.0f);
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, C1726206if.LIZ(new ALambdaS887S0100000_3(this, 305)));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, C1726206if.LIZ(new ALambdaS887S0100000_3(this, 306)));
        this.LJIILLIIL = C1610790ruU.LIZ;
        ALambdaS916S0100000_32 aLambdaS916S0100000_32 = new ALambdaS916S0100000_32(this, 178);
        C1610670ruI c1610670ruI = new C1610670ruI();
        aLambdaS916S0100000_32.invoke(c1610670ruI);
        this.LJIIZILJ = new C1610690ruK(c1610670ruI);
        ALambdaS916S0100000_32 aLambdaS916S0100000_322 = new ALambdaS916S0100000_32(this, 176);
        C1610670ruI c1610670ruI2 = new C1610670ruI();
        aLambdaS916S0100000_322.invoke(c1610670ruI2);
        this.LJIJ = new C1610690ruK(c1610670ruI2);
    }
}
