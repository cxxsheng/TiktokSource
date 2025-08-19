package X;

import android.text.TextUtils;
import android.view.View;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.bytedance.dux.text.DuxTextView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.compliance.business.guestmode.uiwidget.widget.Utils;
import com.ss.android.ugc.aweme.utils.StringUtilsKt;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0k9e, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1312670k9e extends AbstractC1312530k9Q {
    public DuxTextView i;

    @Override // X.AbstractC1312530k9Q
    public final void LIZJ() {
    }

    @Override // X.AbstractC1312530k9Q
    public final void LJI(Fragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
    }

    @Override // X.AbstractC1312530k9Q
    public final void LJII() {
    }

    @Override // X.AbstractC1312530k9Q
    public final void LJIIJ() {
    }

    @Override // X.AbstractC1312530k9Q
    public final void LIZIZ() {
        boolean z;
        if (this.i == null) {
            this.i = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.a, R.id.desc);
            this.f.post(new Runnable() { // from class: X.0k9g
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    DuxTextView duxTextView = this.a.i;
                    if (duxTextView != null) {
                        duxTextView.setEllipsize(TextUtils.TruncateAt.END);
                    }
                }
            });
        }
        final DuxTextView duxTextView = this.i;
        if (duxTextView != null) {
            if ((StringUtilsKt.isNonNullOrEmpty(LJ().getDesc()) || C399750Ff8.LIZ(LJ()) || LJ().isForwardAweme()) && !C10W6.LJIIIZ() && !C2026907q4.LIZIZ(LJ())) {
                z = true;
            } else {
                z = false;
            }
            final String str = "";
            if (!z) {
                this.f.post(new Runnable() { // from class: X.0k9f
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        DuxTextView duxTextView2 = this.a.i;
                        if (duxTextView2 != null) {
                            duxTextView2.setText(str);
                        }
                    }
                });
                Utils.LIZJ(8, duxTextView);
                return;
            }
            Utils.LIZJ(0, duxTextView);
            this.f.post(new Runnable() { // from class: X.0k9f
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    DuxTextView duxTextView2 = this.a.i;
                    if (duxTextView2 != null) {
                        duxTextView2.setText(str);
                    }
                }
            });
            if (!LJ().isHashTag()) {
                LJ().convertChallengeToHashTag();
            }
            this.f.post(new Runnable() { // from class: X.0k9h
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    duxTextView.setMaxLines(3);
                    duxTextView.setMinLines(0);
                }
            });
            String desc = LJ().getDesc();
            if (desc != null) {
                str = desc;
            }
            this.f.post(new Runnable() { // from class: X.0k9f
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    DuxTextView duxTextView2 = this.a.i;
                    if (duxTextView2 != null) {
                        duxTextView2.setText(str);
                    }
                }
            });
            this.f.post(new Runnable() { // from class: X.0k9R
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    DuxTextView duxTextView2 = duxTextView;
                    TransmitHandler transmitHandler = Utils.LIZ;
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxTextView2, Utils.LIZIZ(this.c));
                }
            });
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1312670k9e(Fragment fragment, View view) {
        super(fragment, view);
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(fragment, "fragment");
    }
}
