package X;

import android.graphics.drawable.NinePatchDrawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge;
import com.bytedance.android.livesdk.chatroom.utils.ResizableImageLoader;
import com.bytedance.android.livesdk.utils.TimeUtil;
import com.ss.android.ugc.aweme.R;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Bbn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C295760Bbn extends C0XF0<ILinkPlayerInfoBridge, C295770Bbo> {
    public final boolean b;
    public final Function1<ILinkPlayerInfoBridge, Unit> c;

    public static boolean LJII(ILinkPlayerInfoBridge iLinkPlayerInfoBridge) {
        int iLJIIIZ = C0Q6W.LJIIIZ();
        if (iLinkPlayerInfoBridge.getLastInvitedTimeMillis() >= 0 && TimeUtil.LIZJ() - iLinkPlayerInfoBridge.getLastInvitedTimeMillis() <= iLJIIIZ * 1000) {
            return false;
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C295760Bbn(boolean z, Function1<? super ILinkPlayerInfoBridge, Unit> onInvite) {
        Intrinsics.checkNotNullParameter(onInvite, "onInvite");
        this.b = z;
        this.c = onInvite;
    }

    @Override // X.C0XF0
    public final RecyclerView.ViewHolder LIZLLL(LayoutInflater inflater, ViewGroup parent) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d3d3f, parent, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return new C295770Bbo(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
    }

    /* JADX WARN: Code restructure failed: missing block: B:102:0x027e, code lost:
    
        r1 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:88:0x0244, code lost:
    
        r1 = null;
     */
    /* JADX WARN: Removed duplicated region for block: B:159:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0148  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0160  */
    @Override // X.C0XF0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZIZ(androidx.recyclerview.widget.RecyclerView.ViewHolder r12, com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge r13) {
        /*
            Method dump skipped, instructions count: 769
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C295760Bbn.LIZIZ(androidx.recyclerview.widget.RecyclerView$ViewHolder, java.lang.Object):void");
    }

    public final void LJIIIIZZ(LinearLayout linearLayout, final TextView textView, final IImageModel iImageModel) {
        linearLayout.setVisibility(0);
        ResizableImageLoader.Companion companion = ResizableImageLoader.LIZLLL;
        InterfaceC1606730rnw interfaceC1606730rnw = new InterfaceC1606730rnw() { // from class: X.0Beq
            @Override // X.InterfaceC1606730rnw
            public final void onFail() {
            }

            @Override // X.InterfaceC1606730rnw
            public final void LIZ(NinePatchDrawable ninePatchDrawable) {
                String name;
                IImageModel.IContent imageContent;
                Intrinsics.checkNotNullParameter(ninePatchDrawable, "ninePatchDrawable");
                TextView textView2 = textView;
                IImageModel iImageModel2 = iImageModel;
                if (iImageModel2 != null && (imageContent = iImageModel2.getImageContent()) != null) {
                    name = imageContent.getName();
                } else {
                    name = null;
                }
                textView2.setText(name);
            }
        };
        companion.getClass();
        ResizableImageLoader.Companion.LIZ(linearLayout, iImageModel, interfaceC1606730rnw, 0.0f);
    }
}
