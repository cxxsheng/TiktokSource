package com.bytedance.android.live.broadcastgame.opengame.view;

import Y.ACListenerS40S0100000_2;
import android.content.Context;
import android.os.Bundle;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.livesdk.chatroom.utils.OfflineImageUtils;
import com.bytedance.android.livesdk.widget.CommonBottomDialog;
import com.ss.android.ugc.aweme.R;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* loaded from: classes23.dex */
public final class SingleCastIntroDialog extends CommonBottomDialog {
    public final String buttonText;
    public final Function0<Unit> onConfirm;

    @Override // com.bytedance.android.livesdk.widget.CommonBottomDialog
    public int getLayoutId() {
        return R.layout.__res_0x7f0d3a4e;
    }

    /* renamed from: com.bytedance.android.live.broadcastgame.opengame.view.SingleCastIntroDialog$1, reason: invalid class name */
    /* loaded from: classes50.dex */
    public static final class AnonymousClass1 extends Lambda implements Function0<Unit> {
        public static final AnonymousClass1 INSTANCE = new AnonymousClass1();

        public AnonymousClass1() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            return Unit.INSTANCE;
        }
    }

    @Override // com.bytedance.android.livesdk.widget.CommonBottomDialog, com.bytedance.android.livesdk.widget.LiveBottomSheetDialog, androidx.appcompat.app.AppCompatDialog, android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        OfflineImageUtils offlineImageUtils = OfflineImageUtils.INSTANCE;
        offlineImageUtils.loadImage((HSImageView) findViewById(R.id.gjp), "/broadcastgame/ttlive_single_game_cast_intro1.png");
        offlineImageUtils.loadImage((HSImageView) findViewById(R.id.gjq), "/broadcastgame/ttlive_single_game_cast_intro2.png");
        ((TextView) findViewById(R.id.tv_confirm)).setText(this.buttonText);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(findViewById(R.id.tv_confirm), new ACListenerS40S0100000_2(this, 288));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SingleCastIntroDialog(Context context, String buttonText, Function0<Unit> onConfirm) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(buttonText, "buttonText");
        Intrinsics.checkNotNullParameter(onConfirm, "onConfirm");
        this.buttonText = buttonText;
        this.onConfirm = onConfirm;
    }
}
