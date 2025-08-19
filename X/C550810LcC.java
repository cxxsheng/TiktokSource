package X;

import Y.ACListenerS40S0100000_2;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import com.GlobalProxyLancet;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.im.core.proto.GroupRole;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.group.impl.service.sub.CollectServiceImpl;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.ss.android.ugc.aweme.views.DoubleBallSwipeRefreshLayout;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0LcC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C550810LcC {
    public final Context LIZ;
    public final Function0<Unit> LIZIZ;
    public DoubleBallSwipeRefreshLayout LIZJ;
    public DmtStatusView LIZLLL;
    public String LJ;

    public final View LIZ(boolean z) {
        AppCompatImageView appCompatImageView;
        TextView textView;
        TextView textView2;
        String strLJFF;
        int i;
        String strLJFF2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
        View viewInflate = LayoutInflater.from(this.LIZ).inflate(R.layout.__res_0x7f0d1c4c, (ViewGroup) null);
        if (viewInflate != null) {
            appCompatImageView = (AppCompatImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.niz);
            textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id._2_k_res_0x7f0abdf8);
            textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id._2_j_res_0x7f0abdf7);
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.bl9);
        } else {
            appCompatImageView = null;
            textView = null;
            textView2 = null;
        }
        if (z) {
            if (textView != null) {
                if (CollectServiceImpl.LIZ.LJII(this.LJ)) {
                    strLJFF2 = C817760Vvn.LJFF(R.string.__res_0x7f11453e);
                    Intrinsics.checkNotNull(strLJFF2);
                } else {
                    strLJFF2 = C817760Vvn.LJFF(R.string.__res_0x7f1142f5);
                    Intrinsics.checkNotNull(strLJFF2);
                }
                textView.setText(strLJFF2);
            }
            CollectServiceImpl collectServiceImpl = CollectServiceImpl.LIZ;
            if (collectServiceImpl.LJII(this.LJ)) {
                if (Intrinsics.areEqual(CollectServiceImpl.LJIILJJIL(this.LJ), CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{Integer.valueOf(GroupRole.OWNER.getValue()), Integer.valueOf(GroupRole.MANAGER.getValue())}))) {
                    strLJFF = C817760Vvn.LJFF(R.string.__res_0x7f1145d9);
                    Intrinsics.checkNotNull(strLJFF);
                } else {
                    strLJFF = C817760Vvn.LJFF(R.string.__res_0x7f114416);
                    Intrinsics.checkNotNull(strLJFF);
                }
            } else if (C559050LpU.LIZJ(this.LJ)) {
                strLJFF = C817760Vvn.LJFF(R.string.__res_0x7f114aa1);
                Intrinsics.checkNotNull(strLJFF);
            } else {
                strLJFF = C817760Vvn.LJFF(R.string.__res_0x7f114aa0);
                Intrinsics.checkNotNull(strLJFF);
            }
            if (StringExtKt.isNotNullOrEmpty(strLJFF) && textView2 != null) {
                textView2.setText(strLJFF);
                ViewExtensionsKt.LJIIIIZZ(textView2);
            }
            if (appCompatImageView != null) {
                if (collectServiceImpl.LJII(this.LJ)) {
                    i = R.drawable.im_ic_folder_start;
                } else {
                    i = R.drawable.im_ic_shared_album_empty;
                }
                appCompatImageView.setImageResource(i);
            }
        } else {
            if (textView != null) {
                textView.setText(C817760Vvn.LJFF(R.string.__res_0x7f11452a));
            }
            if (textView2 != null) {
                textView2.setText(C817760Vvn.LJFF(R.string.__res_0x7f114530));
            }
            if (appCompatImageView != null) {
                appCompatImageView.setImageResource(R.drawable.__res_0x7f08348a);
            }
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                ViewExtensionsKt.LJIIIIZZ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new ACListenerS40S0100000_2(this, 2569));
            }
        }
        Intrinsics.checkNotNull(viewInflate);
        return viewInflate;
    }

    public C550810LcC(Context context, Function0<Unit> refreshCallback) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(refreshCallback, "refreshCallback");
        this.LIZ = context;
        this.LIZIZ = refreshCallback;
    }
}
