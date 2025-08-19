package X;

import android.content.res.ColorStateList;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.lighten.loader.SmartCircleImageView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.invite.model.InvitePanelConfig;
import io.reactivex.disposables.Disposable;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Cwd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2250881Cwd extends AbstractC2250891Cwe {

    /* renamed from: m, reason: collision with root package name */
    public static final /* synthetic */ int f4673m = 0;
    public final SmartCircleImageView g;
    public final DmtTextView h;
    public final DmtTextView i;
    public final View j;
    public Disposable k;
    public final int l;

    public static String k2(boolean z) {
        return z ? ProfileManager.VERSION : "0";
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2250881Cwd(View view) {
        super(view);
        Intrinsics.checkNotNullParameter(view, "view");
        this.l = 300000;
        this.g = (SmartCircleImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.ljh);
        this.h = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._3oj_res_0x7f0ac0a6);
        DmtTextView dmtTextView = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._3n3_res_0x7f0ac092);
        this.i = dmtTextView;
        this.j = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._34t_res_0x7f0ac336);
        if (dmtTextView != null) {
            dmtTextView.setTextColor(new ColorStateList(new int[][]{new int[]{android.R.attr.state_enabled}, new int[]{-16842910}}, new int[]{GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(dmtTextView.getContext(), R.color.white), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(dmtTextView.getContext(), R.color.TextReverse3)}));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:125:0x01a7  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x01b8  */
    /* JADX WARN: Removed duplicated region for block: B:195:0x0302  */
    /* JADX WARN: Removed duplicated region for block: B:204:0x0327  */
    /* JADX WARN: Removed duplicated region for block: B:227:0x037c  */
    @Override // X.AbstractC2250891Cwe
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void h2(X.C2250971Cwm r21) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 911
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2250881Cwd.h2(X.1Cwm):void");
    }

    @Override // X.AbstractC2250891Cwe
    public final void i2(C2250971Cwm c2250971Cwm, List<Object> list) {
        Boolean bool;
        String strLJIILIIL;
        C2251091Cwy c2251091Cwy;
        if (list != null) {
            for (Object obj : list) {
                if ((obj instanceof C2250941Cwj) && (bool = ((C2250941Cwj) obj).LIZ) != null) {
                    boolean zBooleanValue = bool.booleanValue();
                    if (c2250971Cwm != null && (c2251091Cwy = c2250971Cwm.LIZ) != null) {
                        strLJIILIIL = c2251091Cwy.LJIILIIL();
                    } else {
                        strLJIILIIL = null;
                    }
                    j2(this.i, strLJIILIIL, zBooleanValue);
                }
            }
        }
    }

    public final void j2(View view, String str, boolean z) {
        InvitePanelConfig invitePanelConfig;
        Map<String, Long> map;
        CharSequence text;
        if (view != null && view.getTag() != null && TextUtils.equals(view.getTag().toString(), str)) {
            view.setEnabled(z);
            if (view instanceof TextView) {
                TextView textView = (TextView) view;
                if (!z) {
                    InvitePanelConfig invitePanelConfig2 = this.a;
                    if (invitePanelConfig2 == null || (text = invitePanelConfig2.LJII) == null) {
                        text = textView.getContext().getResources().getText(R.string.__res_0x7f112dfb);
                    }
                } else {
                    InvitePanelConfig invitePanelConfig3 = this.a;
                    if (invitePanelConfig3 == null || (text = invitePanelConfig3.LJI) == null) {
                        text = textView.getContext().getResources().getText(R.string.__res_0x7f112df9);
                    }
                }
                textView.setText(text);
            }
            InvitePanelConfig invitePanelConfig4 = this.a;
            if (invitePanelConfig4 != null && invitePanelConfig4.LIZJ() && (invitePanelConfig = this.a) != null && (map = invitePanelConfig.LJIJJ) != null) {
                if (str == null) {
                    str = "";
                }
                map.put(str, Long.valueOf(SystemClock.elapsedRealtime()));
            }
        }
    }
}
