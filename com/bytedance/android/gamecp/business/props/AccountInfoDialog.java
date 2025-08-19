package com.bytedance.android.gamecp.business.props;

import X.C0A9T;
import X.C826900WPd;
import android.content.Context;
import android.view.View;
import com.bytedance.android.gamecp.business.BaseGamePromoteDialogV2;
import com.bytedance.android.gamecp.common.track.GamecpTracker;
import com.ss.android.ugc.aweme.R;
import com.ss.ttm.player.MediaPlayer;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS337S0000000_39;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes35.dex */
public final class AccountInfoDialog extends BaseGamePromoteDialogV2 {
    public final C0A9T gameAccountInfo;
    public final Boolean hasBind;
    public Function0<Unit> mCallback;
    public final PropDetailPresenter mPresenter;

    @Override // com.bytedance.android.gamecp.business.BaseGamePromoteDialogV2
    public int getLayoutId() {
        return R.layout.__res_0x7f0d13ad;
    }

    @Override // com.bytedance.android.gamecp.business.BaseGamePromoteDialogV2
    public int verticalGravity() {
        return 17;
    }

    public final PropDetailPresenter getMPresenter() {
        return this.mPresenter;
    }

    @Override // com.bytedance.android.gamecp.business.BaseGamePromoteDialogV2
    public int[] initDialogSize() {
        return new int[]{-1, -1, C826900WPd.LIZIZ(393.0f), -2};
    }

    /* JADX WARN: Removed duplicated region for block: B:48:0x00f7  */
    @Override // com.bytedance.android.gamecp.business.BaseGamePromoteDialogV2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void initView() throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 250
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.gamecp.business.props.AccountInfoDialog.initView():void");
    }

    public final void setOnOkClickListener(Function0<Unit> callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.mCallback = callback;
    }

    @Override // com.bytedance.android.gamecp.business.BaseGamePromoteDialogV2
    public void initTrack(View pageView) {
        Intrinsics.checkNotNullParameter(pageView, "pageView");
        super.initTrack(pageView);
        GamecpTracker gamecpTracker = GamecpTracker.LIZ;
        GamecpTracker.LJIJJLI(this, pageView, "roleid_input_result", MapsKt__MapsKt.emptyMap(), MapsKt__MapsKt.emptyMap(), true, false);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AccountInfoDialog(Context context, boolean z, C0A9T gameAccountInfo, PropDetailPresenter mPresenter, Boolean bool) {
        super(context, null);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(gameAccountInfo, "gameAccountInfo");
        Intrinsics.checkNotNullParameter(mPresenter, "mPresenter");
        this.gameAccountInfo = gameAccountInfo;
        this.mPresenter = mPresenter;
        this.hasBind = bool;
        this.mCallback = AFLambdaS337S0000000_39.get$arr$(MediaPlayer.MEDIA_PLAYER_OPTION_ABR_STREAM_INFO);
    }
}
