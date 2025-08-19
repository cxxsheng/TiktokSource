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
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge;
import com.bytedance.android.livesdk.chatroom.event.UserProfileEvent;
import com.bytedance.android.livesdk.chatroom.utils.ResizableImageLoader;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.ss.android.ugc.aweme.R;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Bbk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C295730Bbk extends C0XF0<ILinkPlayerInfoBridge, C295740Bbl> {
    public final boolean b;
    public final Function1<ILinkPlayerInfoBridge, Unit> c;
    public final IRoom d;

    public final void LJIIIIZZ(IBaseUser iBaseUser) {
        if (iBaseUser == null) {
            return;
        }
        RxBus rxBusLIZJ = RxBus.LIZJ();
        UserProfileEvent userProfileEvent = new UserProfileEvent(iBaseUser);
        userProfileEvent.setClickUserPosition("pk_linked_audience");
        userProfileEvent.setReportSource("audience_audio");
        userProfileEvent.setReportType("data_card_linked_audience");
        rxBusLIZJ.LIZ(userProfileEvent);
    }

    @Override // X.C0XF0
    public final RecyclerView.ViewHolder LIZLLL(LayoutInflater inflater, ViewGroup parent) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d3d44, parent, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return new C295740Bbl(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C295730Bbk(boolean z, Function1<? super ILinkPlayerInfoBridge, Unit> onAccept) {
        IRoom value;
        Intrinsics.checkNotNullParameter(onAccept, "onAccept");
        this.b = z;
        this.c = onAccept;
        InterfaceC1162204Zt<IRoom> room = C309360Bxj.LJIIJ().getRoom();
        if (room != null) {
            value = room.getValue();
        } else {
            value = null;
        }
        this.d = value;
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x02b8  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x02cc  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x02d5  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x02d8  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x031f  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x0328  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x0332  */
    /* JADX WARN: Removed duplicated region for block: B:180:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00f3  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0103  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0125  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0147  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0160  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0178  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0182  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0198  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x01c3  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x01e9  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0253  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x02ab  */
    @Override // X.C0XF0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZIZ(androidx.recyclerview.widget.RecyclerView.ViewHolder r17, com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge r18) {
        /*
            Method dump skipped, instructions count: 1051
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C295730Bbk.LIZIZ(androidx.recyclerview.widget.RecyclerView$ViewHolder, java.lang.Object):void");
    }

    public final void LJII(LinearLayout linearLayout, final TextView textView, final IImageModel iImageModel) {
        linearLayout.setVisibility(0);
        ResizableImageLoader.Companion companion = ResizableImageLoader.LIZLLL;
        InterfaceC1606730rnw interfaceC1606730rnw = new InterfaceC1606730rnw() { // from class: X.0Bep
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
