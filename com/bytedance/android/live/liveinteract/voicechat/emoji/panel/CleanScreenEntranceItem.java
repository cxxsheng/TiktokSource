package com.bytedance.android.live.liveinteract.voicechat.emoji.panel;

import X.C0C1L;
import X.C1621630sBy;
import X.C309360Bxj;
import X.InterfaceC1162204Zt;
import X.InterfaceC310990C0w;
import android.view.View;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.broadcastgame.api.interactgame.IGameDataService;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.ImageUtil;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.livesdk.config.interact.BarrageGameCleanScreenConfig;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.ss.android.ugc.aweme.R;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS302S0000000_6;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes52.dex */
public final class CleanScreenEntranceItem extends C0C1L {
    public final boolean LJFF;
    public final Lazy LJI;

    @Override // X.C0C1L
    public final int LIZLLL() {
        return 0;
    }

    @Override // X.C0C1L
    public final String LJIIIZ() {
        if (Intrinsics.areEqual(C309360Bxj.LJIIJ().isAnchor(), Boolean.TRUE)) {
            if (this.LJFF) {
                String strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f11a76e);
                Intrinsics.checkNotNull(strLJJIII);
                return strLJJIII;
            }
            String strLJJIII2 = C1621630sBy.LJJIII(R.string.__res_0x7f11a76d);
            Intrinsics.checkNotNull(strLJJIII2);
            return strLJJIII2;
        }
        if (this.LJFF) {
            return ((BarrageGameCleanScreenConfig) this.LJI.getValue()).getCloseCleanScreen().getName();
        }
        return ((BarrageGameCleanScreenConfig) this.LJI.getValue()).getOpenCleanScreen().getName();
    }

    @Override // X.C0C1L
    public final void LJIIJ(View v) {
        InterfaceC1162204Zt<Boolean> clearScreen;
        Intrinsics.checkNotNullParameter(v, "v");
        IGameDataService iGameDataServiceLIZ = C309360Bxj.LIZ();
        if (iGameDataServiceLIZ != null && (clearScreen = iGameDataServiceLIZ.getClearScreen()) != null) {
            clearScreen.setValue(Boolean.valueOf(!this.LJFF));
        }
        ALogger.i("CleanScreenEntranceItem", "click");
        this.LIZ.dismissDialog();
    }

    @Override // X.C0C1L
    public final void LIZ(HSImageView icon) {
        String iconUrl;
        int i;
        Intrinsics.checkNotNullParameter(icon, "icon");
        if (Intrinsics.areEqual(C309360Bxj.LJIIJ().isAnchor(), Boolean.TRUE)) {
            if (this.LJFF) {
                i = R.drawable.__res_0x7f086a92;
            } else {
                i = R.drawable.__res_0x7f086a91;
            }
            icon.setActualImageResource(i);
            return;
        }
        if (this.LJFF) {
            iconUrl = ((BarrageGameCleanScreenConfig) this.LJI.getValue()).getCloseCleanScreen().getIconUrl();
        } else {
            iconUrl = ((BarrageGameCleanScreenConfig) this.LJI.getValue()).getOpenCleanScreen().getIconUrl();
        }
        ImageUtil.LJIIL(icon, IImageModel.CC.genBy(iconUrl));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CleanScreenEntranceItem(DataCenter dataCenter, InterfaceC310990C0w action) {
        InterfaceC1162204Zt<Boolean> clearScreen;
        super(action);
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        Intrinsics.checkNotNullParameter(action, "action");
        IGameDataService iGameDataServiceLIZ = C309360Bxj.LIZ();
        boolean z = false;
        if (iGameDataServiceLIZ != null && (clearScreen = iGameDataServiceLIZ.getClearScreen()) != null && clearScreen.getValue().booleanValue()) {
            z = true;
        }
        this.LJFF = z;
        this.LJI = LazyKt__LazyJVMKt.lazy(AFLambdaS302S0000000_6.get$arr$(156));
    }
}
