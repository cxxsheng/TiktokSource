package X;

import Y.ACListenerS53S0100000_16;
import android.content.Context;
import android.view.View;
import android.widget.LinearLayout;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.comment.model.CommentVideoModel;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0QQG, reason: invalid class name */
/* loaded from: classes9.dex */
public final class C0QQG extends C1FXB {
    @Override // X.C1FXB
    public final View LIZLLL() {
        LinearLayout linearLayoutLIZJ = LIZJ();
        LinearLayout linearLayoutLIZ = LIZ(R.drawable.__res_0x7f080619, R.string.__res_0x7f1185ea);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(linearLayoutLIZ, new ACListenerS53S0100000_16(this, 43));
        if (this.LJII) {
            LinearLayout linearLayoutLIZ2 = LIZ(R.drawable.__res_0x7f083328, R.string.__res_0x7f11230c);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(linearLayoutLIZ2, new ACListenerS53S0100000_16(this, 44));
            linearLayoutLIZJ.addView(linearLayoutLIZ2);
        }
        linearLayoutLIZJ.addView(linearLayoutLIZ);
        return linearLayoutLIZJ;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0QQG(final View contentView, final CommentVideoModel commentVideoModel, final InterfaceC742920SyN interfaceC742920SyN) {
        super(contentView, new C0QQD() { // from class: X.0QQk
            @Override // X.C0QQD
            public final void LIZIZ() {
            }

            @Override // X.C0QQD
            public final void LIZJ() {
            }

            @Override // X.C0QQD
            public final void LJ() {
            }

            @Override // X.C0QQD
            public final void LIZ() {
                InterfaceC742920SyN interfaceC742920SyN2 = interfaceC742920SyN;
                if (interfaceC742920SyN2 != null) {
                    interfaceC742920SyN2.LJIIIZ();
                }
            }

            @Override // X.C0QQD
            public final void LJFF() {
                CommentVideoModel commentVideoModel2 = commentVideoModel;
                if (commentVideoModel2 != null && commentVideoModel2.isVideoReply()) {
                    Context context = contentView.getContext();
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("aweme://aweme/detail/");
                    sb.append(commentVideoModel.getAwemeId());
                    SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(context, StringBuilderCache.release(sb));
                    smartRouteBuildRoute.withParam("enter_method", "video_edit_page");
                    smartRouteBuildRoute.withParam("enter_from", "video_reply");
                    smartRouteBuildRoute.open();
                }
            }
        });
        Intrinsics.checkNotNullParameter(contentView, "contentView");
    }
}
