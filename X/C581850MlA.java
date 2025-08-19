package X;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.drawable.DrawableCompat;
import com.GlobalProxyLancet;
import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.im.sdk.abtest.IMCFConfigSetting;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.model.SystemContent;
import com.ss.android.ugc.aweme.im.utils.message.MessageViewHelper;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0MlA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C581850MlA implements InterfaceC581770Ml2 {
    public final String LIZ;

    @Override // X.InterfaceC581770Ml2
    public final boolean LJ() {
        return true;
    }

    @Override // X.InterfaceC581770Ml2
    public final String LIZ() {
        return this.LIZ;
    }

    public C581850MlA() {
        String NO_ACTION = SystemContent.StyleType.NO_ACTION;
        Intrinsics.checkNotNullExpressionValue(NO_ACTION, "NO_ACTION");
        this.LIZ = NO_ACTION;
    }

    @Override // X.InterfaceC581770Ml2
    public final void LIZLLL(View itemView) {
        Intrinsics.checkNotNullParameter(itemView, "itemView");
    }

    @Override // X.InterfaceC581770Ml2
    public final void LIZIZ(Message msg, SystemContent systemContent) {
        Intrinsics.checkNotNullParameter(msg, "msg");
    }

    @Override // X.InterfaceC581770Ml2
    public final void LJIIIIZZ(SystemContent systemContent, RemoteImageView remoteImageView, int i) {
        C581490Mka.LIZ(systemContent, remoteImageView, i);
    }

    @Override // X.InterfaceC581770Ml2
    public final void LJII(Message msg, SessionInfo sessionInfo, SystemContent systemContent) {
        Intrinsics.checkNotNullParameter(msg, "msg");
    }

    public static void LJIIIZ(RemoteImageView remoteImageView, Drawable drawable, boolean z) {
        int i;
        DrawableCompat.wrap(drawable);
        Intrinsics.checkNotNullExpressionValue(drawable, "wrap(...)");
        Context context = remoteImageView.getContext();
        if (z) {
            i = R.color.__res_0x7f060ea6;
        } else {
            i = R.color.__res_0x7f060152;
        }
        DrawableCompat.setTint(drawable, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, i));
        C1707880uR5.LJFF(remoteImageView);
        remoteImageView.setImageDrawable(drawable);
    }

    @Override // X.InterfaceC581770Ml2
    public final void LJFF(SystemContent systemContent, final RemoteImageView iconIv, final boolean z) {
        Intrinsics.checkNotNullParameter(iconIv, "iconIv");
        String strLIZ = ((C20549215Mh) IMCFConfigSetting.LIZIZ.getValue()).LIZ();
        if (strLIZ == null) {
            if (systemContent != null) {
                strLIZ = systemContent.getLeftIconUrl();
            } else {
                strLIZ = null;
            }
        }
        C1747390vSo.LIZ(iconIv, strLIZ, new InterfaceC1747450vSu() { // from class: X.0MlB
            @Override // X.InterfaceC1747450vSu
            public final void onFail() {
                Drawable drawable = ContextCompat.getDrawable(iconIv.getContext(), R.drawable.im_ic_notice_cf_left_icon);
                if (drawable == null) {
                    iconIv.setVisibility(8);
                    return;
                }
                C581850MlA c581850MlA = this.LIZ;
                RemoteImageView remoteImageView = iconIv;
                boolean z2 = z;
                c581850MlA.getClass();
                C581850MlA.LJIIIZ(remoteImageView, drawable, z2);
            }

            @Override // X.InterfaceC1747450vSu
            public final void LIZ(Drawable drawable) {
                Intrinsics.checkNotNullParameter(drawable, "drawable");
                C581850MlA c581850MlA = this.LIZ;
                RemoteImageView remoteImageView = iconIv;
                boolean z2 = z;
                c581850MlA.getClass();
                C581850MlA.LJIIIZ(remoteImageView, drawable, z2);
            }
        });
    }

    @Override // X.InterfaceC581770Ml2
    public final void LJI(Message message, SystemContent systemContent, Context context, SessionInfo sessionInfo) {
        C581490Mka.LIZIZ(message, context);
    }

    @Override // X.InterfaceC581770Ml2
    public final void LIZJ(Message msg, SystemContent systemContent, TextView textView, boolean z) {
        String style;
        Intrinsics.checkNotNullParameter(msg, "msg");
        Intrinsics.checkNotNullParameter(textView, "textView");
        if (systemContent != null) {
            style = systemContent.getStyle();
        } else {
            style = null;
        }
        MessageViewHelper.LJIIZILJ(msg, systemContent, textView, style, null);
    }
}
