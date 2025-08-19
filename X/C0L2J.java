package X;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.objectcontainer.ObjectContainer;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.services.composer.common.BizDataCompat;
import com.ss.android.ugc.aweme.services.composer.common.ComposerPassData;
import com.ss.android.ugc.aweme.services.composer.common.Creation;
import com.ss.android.ugc.aweme.services.composer.common.PassDataType;
import com.ss.android.ugc.aweme.services.composer.flow.result.CommentCameraParam;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.ugc.aweme.creation.BizData;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0L2J, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C0L2J extends Scene implements InterfaceC680210QfQ {
    public final ObjectContainer a;
    public final ShortVideoContext b;
    public View c;
    public TextView d;

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    public C0L2J(ObjectContainer diContainer, ShortVideoContext shortVideoContext) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        Intrinsics.checkNotNullParameter(shortVideoContext, "shortVideoContext");
        this.a = diContainer;
        this.b = shortVideoContext;
    }

    @Override // com.bytedance.scene.Scene
    public final void onViewCreated(View view, Bundle bundle) {
        BizData bizData;
        Map<PassDataType, ComposerPassData> composerPassData;
        TextView textView;
        ViewGroup.LayoutParams layoutParams;
        FrameLayout.LayoutParams layoutParams2;
        ComposerPassData composerPassData2;
        CommentCameraParam commentCameraParam;
        BizDataCompat bizDataCompat;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        Creation creation = this.b.U6;
        String cmtTipsName = null;
        if (creation != null) {
            bizData = creation.getBizData();
        } else {
            bizData = null;
        }
        if ((bizData instanceof BizDataCompat) && (bizDataCompat = (BizDataCompat) bizData) != null) {
            composerPassData = bizDataCompat.getComposerPassData();
        } else {
            composerPassData = null;
        }
        View view2 = this.c;
        if (view2 != null) {
            textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.edy);
        } else {
            textView = null;
        }
        this.d = textView;
        View view3 = this.c;
        if (view3 != null) {
            layoutParams = view3.getLayoutParams();
        } else {
            layoutParams = null;
        }
        if (layoutParams instanceof FrameLayout.LayoutParams) {
            layoutParams2 = (FrameLayout.LayoutParams) layoutParams;
            if (layoutParams2 != null) {
                layoutParams2.topMargin = C706770RhA.LJIILIIL(view.getContext());
            }
        } else {
            layoutParams2 = null;
        }
        View view4 = this.c;
        if (view4 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view4, layoutParams2);
        }
        TextView textView2 = this.d;
        if (textView2 != null) {
            if (composerPassData != null) {
                composerPassData2 = composerPassData.get(PassDataType.COMMENT_CAMERA);
            } else {
                composerPassData2 = null;
            }
            if ((composerPassData2 instanceof CommentCameraParam) && (commentCameraParam = (CommentCameraParam) composerPassData2) != null) {
                cmtTipsName = commentCameraParam.getCmtTipsName();
            }
            textView2.setText(cmtTipsName);
        }
    }

    @Override // com.bytedance.scene.Scene
    public final View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle bundle) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Intrinsics.checkNotNullParameter(container, "container");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d2e86, container, false);
        this.c = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "also(...)");
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}
