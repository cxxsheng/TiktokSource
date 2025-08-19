package X;

import Y.ARunnableS368S0100000_32;
import android.graphics.drawable.NinePatchDrawable;
import com.bytedance.android.live.uikit.rtl.AutoRTLImageView;
import com.bytedance.android.livesdk.chatroom.bl.PlatformMessageHelper;
import java.util.Objects;
import t.TimonTransmit;

/* renamed from: X.0ruc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public class C1610870ruc implements InterfaceC1606730rnw {
    public final /* synthetic */ C1610840ruZ LIZ;

    @Override // X.InterfaceC1606730rnw
    public final void onFail() {
        C1610840ruZ c1610840ruZ = this.LIZ;
        c1610840ruZ.s = Boolean.TRUE;
        AutoRTLImageView autoRTLImageView = c1610840ruZ.b;
        PlatformMessageHelper platformMessageHelper = PlatformMessageHelper.INSTANCE;
        Objects.requireNonNull(platformMessageHelper);
        TimonTransmit.android_view_View_post(autoRTLImageView, new ARunnableS368S0100000_32(platformMessageHelper, 14));
    }

    public C1610870ruc(C1610840ruZ c1610840ruZ) {
        this.LIZ = c1610840ruZ;
    }

    @Override // X.InterfaceC1606730rnw
    public final void LIZ(NinePatchDrawable ninePatchDrawable) {
        C1610840ruZ c1610840ruZ = this.LIZ;
        if (!c1610840ruZ.j && C1639130seC.LIZ(c1610840ruZ.context)) {
            this.LIZ.b.setRotationY(180.0f);
        }
        TimonTransmit.android_view_View_post(this.LIZ.b, new ARunnableS368S0100000_32(this, 13));
    }
}
