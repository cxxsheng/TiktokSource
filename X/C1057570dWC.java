package X;

import Y.ACListenerS61S0100000_24;
import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.comment.constants.CommentColorMode;
import com.ss.android.ugc.aweme.comment.viewmodel.CommentColorViewModel;
import com.ss.android.ugc.aweme.feed.api.GlobalApiKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.ALambdaS961S0100000_24;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.0dWC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1057570dWC extends C1038650d1g<C1057500dW5, C1057380dVt> {
    public final C1057070dVO e;
    public ImageView f;
    public CommentColorMode g;

    @Override // com.ss.android.ugc.aweme.arch.ui2.UIModule
    public final void LJJII(View rootView) {
        CommentColorMode commentColorModeYk1;
        CommentColorViewModel commentColorViewModelLIZIZ;
        int i;
        String string;
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        super.LJJII(rootView);
        ImageView imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.back_btn);
        this.f = imageView;
        if (imageView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView, new ACListenerS61S0100000_24(this, 66));
        }
        C1065250dia.LIZJ(this.f);
        ImageView imageView2 = this.f;
        if (imageView2 != null) {
            Context contextLJJ = LJJ();
            if (contextLJJ != null) {
                string = contextLJJ.getString(R.string.__res_0x7f11093d);
            } else {
                string = null;
            }
            imageView2.setContentDescription(string);
        }
        boolean z = !this.e.LIZ();
        ImageView imageView3 = this.f;
        if (imageView3 != null) {
            if (!z && !C1068910doU.LIZIZ.LIZIZ(this.e.LIZJ)) {
                i = 8;
            } else {
                i = 0;
            }
            imageView3.setVisibility(i);
        }
        FragmentActivity fragmentActivity = this.e.LIZJ;
        if (fragmentActivity == null || (commentColorViewModelLIZIZ = C1041280d5v.LIZIZ(fragmentActivity)) == null || (commentColorModeYk1 = commentColorViewModelLIZIZ.Yk1()) == null) {
            commentColorModeYk1 = CommentColorMode.MODE_LIGHT;
        }
        this.g = commentColorModeYk1;
        GlobalApiKt.ifNotNull(LJJ(), this.f, new ALambdaS961S0100000_24(this, 31));
        VM vm = this.a;
        InterfaceC1056560dUZ interfaceC1056560dUZ = new InterfaceC1056560dUZ() { // from class: X.0dWD
            @Override // X.InterfaceC1056560dUZ
            public void onEventReceive(C08TW event) {
                final C1057570dWC c1057570dWC;
                ImageView imageView4;
                int i2;
                Intrinsics.checkNotNullParameter(event, "event");
                if (event instanceof C1047950dGg) {
                    C1057570dWC c1057570dWC2 = this.LIZ;
                    boolean z2 = !c1057570dWC2.e.LIZ();
                    ImageView imageView5 = c1057570dWC2.f;
                    if (imageView5 != null) {
                        if (!z2 && !C1068910doU.LIZIZ.LIZIZ(c1057570dWC2.e.LIZJ)) {
                            i2 = 8;
                        } else {
                            i2 = 0;
                        }
                        imageView5.setVisibility(i2);
                        return;
                    }
                    return;
                }
                if (!(event instanceof C1056910dV8) || (imageView4 = (c1057570dWC = this.LIZ).f) == null) {
                    return;
                }
                TimonTransmit.android_view_View_postDelayed(imageView4, new Runnable() { // from class: X.0dWE
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        ImageView imageView6 = c1057570dWC.f;
                        if (imageView6 != null) {
                            imageView6.sendAccessibilityEvent(128);
                        }
                    }
                }, 100L);
            }
        };
        vm.getClass();
        vm.e = interfaceC1056560dUZ;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1057570dWC(C1057380dVt vm, C1057070dVO cmtContext) {
        super(vm);
        Intrinsics.checkNotNullParameter(vm, "vm");
        Intrinsics.checkNotNullParameter(cmtContext, "cmtContext");
        this.e = cmtContext;
        this.g = CommentColorMode.MODE_LIGHT;
    }
}
