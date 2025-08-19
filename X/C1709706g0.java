package X;

import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdk.chatroom.replay.toolbar.behavior.ReplayAbsToolbarMoreBehavior;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.IToolbarManager$IToolbarBehavior$CC;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.06g0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1709706g0 extends AbstractC1711206gF {
    public final ReplayAbsToolbarMoreBehavior LJIILL(final Context context, final DataCenter dataCenter) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        if ((!LJII() && (LIZLLL() || LJIIJ())) || (LJII() && LJIIIZ() && LJI())) {
            return new C1710306g6(context, dataCenter);
        }
        return new ReplayAbsToolbarMoreBehavior(context, dataCenter) { // from class: X.06g7
            public final View.OnClickListener l;

            /* renamed from: m, reason: collision with root package name */
            public View f1216m;
            public ImageView n;

            @Override // X.C078W
            public final void qd(AbstractC1128204Mr command) {
                Intrinsics.checkNotNullParameter(command, "command");
                IToolbarManager$IToolbarBehavior$CC.$default$onCommand(this, command);
                if (command instanceof C07BA) {
                    LIZ();
                }
            }

            @Override // com.bytedance.android.livesdk.chatroom.replay.toolbar.behavior.ReplayAbsToolbarMoreBehavior, android.view.View.OnClickListener
            public final void onClick(View view) {
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    LIZIZ(this, view);
                } else {
                    OperateMonitor.onClick(view, C1710406g7.class.getName());
                    LIZIZ(this, view);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(context, dataCenter, false);
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
                this.l = null;
            }

            @Override // com.bytedance.android.livesdk.chatroom.replay.toolbar.behavior.ReplayAbsToolbarMoreBehavior, X.C078W
            public final void j0(View view, DataCenter dataCenter2) {
                Intrinsics.checkNotNullParameter(view, "view");
                Intrinsics.checkNotNullParameter(dataCenter2, "dataCenter");
                super.j0(view, dataCenter2);
                this.b.removeObserver(this);
            }

            @Override // com.bytedance.android.livesdk.chatroom.replay.toolbar.behavior.ReplayAbsToolbarMoreBehavior, X.C078W
            public final void LLLLLLIL(View view, DataCenter dataCenter2) {
                Intrinsics.checkNotNullParameter(view, "view");
                Intrinsics.checkNotNullParameter(dataCenter2, "dataCenter");
                super.LLLLLLIL(view, dataCenter2);
                this.f1216m = view;
                ImageView imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.rk6);
                this.n = imageView;
                if (imageView != null) {
                    imageView.setBackgroundResource(0);
                }
                ImageView imageView2 = this.n;
                if (imageView2 != null) {
                    imageView2.setImageResource(R.drawable.__res_0x7f0870e9);
                }
            }

            /* JADX WARN: Removed duplicated region for block: B:18:0x0083  */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public static void LIZIZ(final X.C1710406g7 r8, final android.view.View r9) {
                /*
                    Method dump skipped, instructions count: 344
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C1710406g7.LIZIZ(X.06g7, android.view.View):void");
            }
        };
    }
}
