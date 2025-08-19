package X;

import Y.ACListenerS40S0100000_2;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.dux.text.DuxTextView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.comment.constants.CommentColorMode;
import com.ss.android.ugc.aweme.comment.model.CommentGuideInfo;
import com.ss.android.ugc.aweme.comment.model.CommentGuideModel;
import com.ss.android.ugc.aweme.comment.util.CommentColorUtil;
import com.ss.android.ugc.aweme.comment.viewmodel.CommentColorViewModel;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0dEa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1046650dEa extends RecyclerView.ViewHolder implements InterfaceC1041650d6W<CommentGuideModel> {
    public final DuxTextView a;
    public final ImageView b;
    public final ImageView c;
    public final DuxTextView d;
    public final View e;
    public final View f;
    public final CommentColorMode g;
    public CommentGuideInfo h;
    public CommentGuideModel i;
    public Drawable j;
    public InterfaceC1043310d9C k;

    @Override // X.InterfaceC1041650d6W
    public final void onUnbind() {
        CommentGuideModel commentGuideModel = this.i;
        if (commentGuideModel != null) {
            commentGuideModel.setShowInList(false);
        }
    }

    public final void j2() {
        Context context = this.itemView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        Drawable drawableTintDrawable = CommentColorUtil.tintDrawable(context, R.drawable.__res_0x7f08300e, R.color.__res_0x7f060198, this.g);
        this.j = drawableTintDrawable;
        this.b.setImageDrawable(drawableTintDrawable);
    }

    public final void i2() {
        String biz;
        C1046630dEY c1046630dEYGI;
        InterfaceC1043310d9C interfaceC1043310d9C;
        C1046630dEY c1046630dEYGI2;
        InterfaceC1046640dEZ<InterfaceC1045840dDH> interfaceC1046640dEZ;
        CommentGuideInfo cmtGuideInfo;
        CommentGuideModel commentGuideModel = this.i;
        if (commentGuideModel != null && (cmtGuideInfo = commentGuideModel.getCmtGuideInfo()) != null) {
            biz = cmtGuideInfo.getBiz();
        } else {
            biz = null;
        }
        if (Intrinsics.areEqual(biz, "delete_permission_guide") && (interfaceC1043310d9C = this.k) != null && (c1046630dEYGI2 = interfaceC1043310d9C.gI()) != null && (interfaceC1046640dEZ = c1046630dEYGI2.c.get(0)) != null) {
            interfaceC1046640dEZ.LIZIZ();
        }
        InterfaceC1043310d9C interfaceC1043310d9C2 = this.k;
        if (interfaceC1043310d9C2 != null && (c1046630dEYGI = interfaceC1043310d9C2.gI()) != null) {
            c1046630dEYGI.Zk1("click");
        }
    }

    @Override // X.InterfaceC1041650d6W
    public final /* bridge */ /* synthetic */ void onBind(CommentGuideModel commentGuideModel) {
        h2(null);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C1046650dEa(ViewGroup viewGroup) throws Throwable {
        FragmentActivity fragmentActivity;
        CommentColorMode commentColorModeYk1;
        View itemView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(viewGroup.getContext()), R.layout.__res_0x7f0d048b, viewGroup, false);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        super(itemView);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._0l1_res_0x7f0aad49);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.a = (DuxTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._0lt_res_0x7f0aad41);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        ImageView imageView = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        this.b = imageView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._0ln_res_0x7f0aad3b);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.c = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._0lm_res_0x7f0aad3a);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        this.d = (DuxTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.f_s_res_0x7f0a2ccf);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, "findViewById(...)");
        this.e = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.f_n_res_0x7f0a2cca);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6, "findViewById(...)");
        this.f = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6;
        CommentColorMode commentColorMode = CommentColorMode.MODE_LIGHT;
        this.g = commentColorMode;
        if (itemView.getContext() instanceof FragmentActivity) {
            Context context = itemView.getContext();
            if (context instanceof FragmentActivity) {
                fragmentActivity = (FragmentActivity) context;
            } else {
                fragmentActivity = null;
            }
            CommentColorViewModel commentColorViewModelLIZIZ = C1041280d5v.LIZIZ(fragmentActivity);
            if (commentColorViewModelLIZIZ != null && (commentColorModeYk1 = commentColorViewModelLIZIZ.Yk1()) != null) {
                commentColorMode = commentColorModeYk1;
            }
            this.g = commentColorMode;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView, new ACListenerS40S0100000_2(this, 1609));
    }

    /* JADX WARN: Removed duplicated region for block: B:48:0x0145  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void h2(com.ss.android.ugc.aweme.comment.model.CommentGuideModel r10) {
        /*
            Method dump skipped, instructions count: 465
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1046650dEa.h2(com.ss.android.ugc.aweme.comment.model.CommentGuideModel):void");
    }
}
