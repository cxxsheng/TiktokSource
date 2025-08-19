package X;

import android.content.Context;
import com.bytedance.android.live.core.utils.DataCenterExtensionsKt;
import com.bytedance.android.live.uikit.base.LiveFlavorUtils;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ToolbarButton;
import com.bytedance.android.livesdk.room.compatibility.commerce.ToolbarCommerceAnchorInMoreBehavior;
import com.bytedance.android.livesdkapi.room.handler.toolbar.NewToolbarButtonConstants;
import com.bytedance.android.livesdkapi.room.handler.viewinterface.IExternalButton;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.07HO, reason: invalid class name */
/* loaded from: classes34.dex */
public final class C07HO extends AbstractC1941107cE {
    public final Context LJFF;
    public final DataCenter LJI;

    @Override // X.AbstractC1941107cE
    public final boolean LJIIL() {
        return false;
    }

    @Override // X.AbstractC1941107cE
    public final NewToolbarButtonConstants LJIIJ() {
        return NewToolbarButtonConstants.CommerceCart.INSTANCE;
    }

    @Override // X.AbstractC1941107cE
    public final C1940907cC LJIIIZ() {
        ToolbarButton toolbarButton = ToolbarButton.COMMERCE;
        return new C1940907cC(toolbarButton, null, toolbarButton, ToolbarButton.COMMERCE_MORE);
    }

    @Override // X.AbstractC1941107cE
    public final void LIZ(ToolbarButton toolbarButton) {
        if (toolbarButton == ToolbarButton.COMMERCE) {
            if (DataCenterExtensionsKt.isAnchor(this.LJI, false)) {
                this.LJI.lambda$put$1("DATA_COMMERCE_COMPAT_ANCHOR_BTN_ATTACH", Boolean.TRUE);
                return;
            }
            DataCenter dataCenter = this.LJI;
            Boolean bool = Boolean.TRUE;
            dataCenter.lambda$put$1("DATA_COMMERCE_COMPAT_AUDIENCE_BTN_ATTACH", bool);
            this.LJI.lambda$put$1("DATA_COMMERCE_COMPAT_AUDIENCE_HAS_ATTACHED", bool);
        }
    }

    @Override // X.AbstractC1941107cE
    public final void LIZIZ(ToolbarButton toolbarButton) {
        if (toolbarButton == ToolbarButton.COMMERCE) {
            if (DataCenterExtensionsKt.isAnchor(this.LJI, false)) {
                this.LJI.lambda$put$1("DATA_COMMERCE_COMPAT_ANCHOR_BTN_ATTACH", Boolean.FALSE);
            } else {
                this.LJI.lambda$put$1("DATA_COMMERCE_COMPAT_AUDIENCE_BTN_ATTACH", Boolean.FALSE);
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C07HO(Context context, DataCenter dataCenter) {
        super(null, null, 7);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        this.LJFF = context;
        this.LJI = dataCenter;
    }

    @Override // X.AbstractC1941107cE
    public final String LJIIIIZZ(boolean z, boolean z2) {
        String str;
        String str2;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(NewToolbarButtonConstants.CommerceCart.INSTANCE.LIZJ);
        if (z) {
            str = "_More";
        } else {
            str = "_Toolbar";
        }
        sb.append(str);
        if (z2) {
            str2 = "_Anchor";
        } else {
            str2 = "_Audience";
        }
        sb.append(str2);
        return StringBuilderCache.release(sb);
    }

    @Override // X.AbstractC1941107cE
    public final C078W LJI(C1888507Lc button, boolean z, boolean z2) {
        IExternalButton iExternalButton;
        Intrinsics.checkNotNullParameter(button, "button");
        if (z) {
            if (!z2 || LiveFlavorUtils.isDylite) {
                return null;
            }
            return new ToolbarCommerceAnchorInMoreBehavior(this.LJFF);
        }
        Object obj = button.LJIIJJI.LIZJ;
        if (!(obj instanceof IExternalButton) || (iExternalButton = (IExternalButton) obj) == null) {
            return null;
        }
        if (z2) {
            return new C1471810oIK(iExternalButton);
        }
        return new C1936707bW(iExternalButton);
    }
}
