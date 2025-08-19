package X;

import Y.ACListenerS73S0100000_36;
import android.content.Context;
import android.view.View;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import com.GlobalProxyLancet;
import com.bytedance.dux.theme.ThemeHelperKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.picker.params.PickerTheme;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0xot, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1837960xot extends AbstractC1838680xq3 {
    public final String LIZIZ;
    public final String LIZJ;
    public final PickerTheme LIZLLL;

    @Override // X.AbstractC1838680xq3
    public final View LIZ(Context context) {
        InterfaceC1838030xp0 interfaceC1838030xp0LIZIZ;
        C1838550xpq c1838550xpqLIZ;
        Intrinsics.checkNotNullParameter(context, "context");
        View viewInflate = View.inflate(context, R.layout.__res_0x7f0d1bc5, null);
        Intrinsics.checkNotNull(viewInflate);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewInflate, new ACListenerS73S0100000_36(this, 22));
        InterfaceC1838040xp1 interfaceC1838040xp1 = this.LIZ;
        if (interfaceC1838040xp1 != null && (interfaceC1838030xp0LIZIZ = interfaceC1838040xp1.LIZIZ()) != null && (c1838550xpqLIZ = interfaceC1838030xp0LIZIZ.LIZ()) != null) {
            ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.u45)).setTextColor(c1838550xpqLIZ.LJII);
            ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.u44)).setTextColor(c1838550xpqLIZ.LJIIIZ);
        }
        int i = C1837970xou.LIZ[this.LIZLLL.ordinal()];
        if (i != 1) {
            if (i == 2) {
                ((AppCompatImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.fe0)).setImageDrawable(ThemeHelperKt.getNightDrawable(context, R.drawable.__res_0x7f082861));
            }
            return viewInflate;
        }
        ((AppCompatImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.fe0)).setImageDrawable(ThemeHelperKt.getLightDrawable(context, R.drawable.__res_0x7f082861));
        return viewInflate;
    }

    public C1837960xot(String enterFrom, PickerTheme pickerTheme) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(pickerTheme, "pickerTheme");
        this.LIZIZ = enterFrom;
        this.LIZJ = "comment_group_list";
        this.LIZLLL = pickerTheme;
    }
}
