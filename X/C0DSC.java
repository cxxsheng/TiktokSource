package X;

import android.content.Context;
import android.graphics.drawable.Animatable;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.imagex.ImageExtensionsKt;
import com.bytedance.android.ec.core.widget.ECStatusView;
import com.bytedance.android.shopping.utils.CommentPagePreFetchPic;
import com.bytedance.android.ui.ec.widget.photodraweeview.transition.TransitionPhotoDraweeView;
import com.bytedance.android.ui.ec.widget.photodraweeview.transition.TransitionViewHolder;
import com.facebook.drawee.controller.BaseControllerListener;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0DSC, reason: invalid class name */
/* loaded from: classes53.dex */
public class C0DSC extends TransitionViewHolder {
    public final TransitionPhotoDraweeView a;
    public final ECStatusView b;
    public String c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0DSC(View itemView) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.o_j_res_0x7f0a65fd);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        TransitionPhotoDraweeView transitionPhotoDraweeView = (TransitionPhotoDraweeView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        this.a = transitionPhotoDraweeView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.g8l);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        ECStatusView eCStatusView = (ECStatusView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        this.b = eCStatusView;
        eCStatusView.reset();
        Context context = itemView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        eCStatusView.setEmptyViewAndErrorView(context, null, null);
        ImageExtensionsKt.LJJIIZ(transitionPhotoDraweeView, new C1886380z4z("ec_comment", "comment_previewCell"));
        transitionPhotoDraweeView.setControllerListener(new BaseControllerListener<Object>() { // from class: X.0DUC
            public long LIZ;

            @Override // com.facebook.drawee.controller.BaseControllerListener, com.facebook.drawee.controller.ControllerListener
            public final void onFailure(String str, Throwable th) {
                super.onFailure(str, th);
                this.LIZIZ.b.showError();
            }

            @Override // com.facebook.drawee.controller.BaseControllerListener, com.facebook.drawee.controller.ControllerListener
            public final void onSubmit(String str, Object obj) {
                super.onSubmit(str, obj);
                this.LIZ = System.currentTimeMillis();
                this.LIZIZ.b.showLoading();
            }

            @Override // com.facebook.drawee.controller.BaseControllerListener, com.facebook.drawee.controller.ControllerListener
            public final void onFinalImageSet(String str, Object obj, Animatable animatable) {
                super.onFinalImageSet(str, obj, animatable);
                if (this.LIZ > 0 && CommentPagePreFetchPic.LIZJ) {
                    C15UM c15um = C15UM.LIZ;
                    boolean zLIZ = CommentPagePreFetchPic.LIZ();
                    long jCurrentTimeMillis = System.currentTimeMillis() - this.LIZ;
                    int i = CommentPagePreFetchPic.LIZIZ;
                    c15um.getClass();
                    C0DUD c0dud = new C0DUD();
                    c0dud.a = zLIZ ? 1 : 0;
                    c0dud.b = jCurrentTimeMillis;
                    c0dud.c = i;
                    c0dud.post(null, null);
                    CommentPagePreFetchPic.LIZIZ = 0;
                }
                this.LIZIZ.b.reset();
            }
        });
    }
}
