package X;

import android.content.Context;
import com.bytedance.android.live.core.utils.DataCenterExtensionsKt;
import com.bytedance.android.live.uikit.base.LiveFlavorUtils;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ToolbarButton;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.dynamic.ErrorReason;
import com.bytedance.android.livesdk.config.SSettingKey;
import com.bytedance.android.livesdk.room.placeholder.behavior.AnchorGameCpWrapper;
import com.bytedance.android.livesdk.room.placeholder.behavior.AudienceGameCpWrapper;
import com.bytedance.android.livesdkapi.room.handler.toolbar.NewToolbarButtonConstants;
import com.bytedance.android.livesdkapi.room.handler.viewinterface.IExternalButton;
import com.bytedance.ies.sdk.widgets.DataCenter;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.07bv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1939207bv extends AbstractC1941107cE {
    public final DataCenter LJFF;

    @Override // X.AbstractC1941107cE
    public final boolean LJIIL() {
        return false;
    }

    @Override // X.AbstractC1941107cE
    public final NewToolbarButtonConstants LJIIJ() {
        return NewToolbarButtonConstants.GamePromote.LJ;
    }

    @Override // X.AbstractC1941107cE
    public final C1940907cC LJIIIZ() {
        ToolbarButton toolbarButton;
        ToolbarButton toolbarButton2 = ToolbarButton.GAME_PROMOTE_AUDIENCE;
        if (new SSettingKey<Boolean>() { // from class: X.07bx
            {
                Boolean bool = Boolean.FALSE;
            }
        }.getValue().booleanValue()) {
            toolbarButton = ToolbarButton.GAME_PROMOTE_AUDIENCE_MORE;
        } else {
            toolbarButton = null;
        }
        return new C1940907cC(toolbarButton2, toolbarButton, ToolbarButton.GAME_PROMOTE, ToolbarButton.GAME_PROMOTE_MORE);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1939207bv(Context context, DataCenter dataCenter) {
        super(null, null, 7);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        this.LJFF = dataCenter;
    }

    @Override // X.AbstractC1941107cE
    public final C078W LJI(C1888507Lc button, boolean z, boolean z2) {
        IExternalButton iExternalButton;
        Intrinsics.checkNotNullParameter(button, "button");
        if (z && !z2 && LiveFlavorUtils.isDouyin && DataCenterExtensionsKt.isPortrait(this.LJFF, true)) {
            return new C1460370nzs();
        }
        Object obj = button.LJIIJJI.LIZJ;
        if ((obj instanceof IExternalButton) && (iExternalButton = (IExternalButton) obj) != null) {
            if (!z2) {
                if (z || !LiveFlavorUtils.isDouyin) {
                    return null;
                }
                return new AudienceGameCpWrapper(iExternalButton, this.LJFF, button);
            }
            if (!LiveFlavorUtils.isDouyinOrHuoshan) {
                return null;
            }
            return new AnchorGameCpWrapper(iExternalButton, Boolean.valueOf(z), button.LIZLLL);
        }
        C1940607c9.LIZ(String.valueOf(button.LIZ), this.LJFF, button.LJIIJJI.LIZIZ, ErrorReason.GAMECP_EXTERNAL_BUTTON_IS_NULL.getValue(), null);
        return null;
    }
}
