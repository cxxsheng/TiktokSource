package X;

import android.text.SpannableString;
import android.view.View;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.room.navi.userinfo_p.flipper.business.holder.CommonTabHolder;
import com.bytedance.android.livesdk.message.model.AnchorRoomDataChangeMessage;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.message.Text;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.ss.android.ugc.aweme.R;
import com.ss.ugc.live.sdk.message.data.IMessage;
import io.reactivex.disposables.Disposable;
import io.reactivex.disposables.Disposables;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0rx1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1612360rx1 extends CommonTabHolder {
    public static final /* synthetic */ int i = 0;
    public TextView h;

    @Override // com.bytedance.android.live.room.navi.userinfo_p.flipper.business.holder.CommonTabHolder, X.InterfaceC1613920rzX
    public final InterfaceC1613910rzW LJFF() {
        return new AbstractC1612970ry0() { // from class: X.0rxF
            @Override // X.InterfaceC1613910rzW
            public final Disposable execute() {
                Disposable disposableEmpty = Disposables.empty();
                Intrinsics.checkNotNullExpressionValue(disposableEmpty, "empty(...)");
                return disposableEmpty;
            }
        };
    }

    @Override // com.bytedance.android.live.room.navi.userinfo_p.flipper.business.holder.CommonTabHolder
    public final void LJIIJ() {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getItemView(), R.id._10d_res_0x7f0ab5e8);
        if (!(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById instanceof TextView)) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
        }
        this.h = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    @Override // com.bytedance.android.live.room.navi.userinfo_p.flipper.business.holder.CommonTabHolder
    public final void LJIIIZ(C1613010ry4 c1613010ry4) {
        IMessage iMessage;
        AnchorRoomDataChangeMessage anchorRoomDataChangeMessage;
        if (c1613010ry4 != null) {
            iMessage = c1613010ry4.LJFF;
        } else {
            iMessage = null;
        }
        if ((iMessage instanceof AnchorRoomDataChangeMessage) && (anchorRoomDataChangeMessage = (AnchorRoomDataChangeMessage) iMessage) != null) {
            if (c1613010ry4.LIZLLL == 1) {
                Text text = anchorRoomDataChangeMessage.b;
                if (text != null) {
                    AnonymousClass0671.LIZ.getClass();
                    C1596210rWy.LIZIZ.LJ(text, null, new C15812060x(0.0f), new InterfaceC1596470rXO() { // from class: X.0rx6
                        @Override // X.InterfaceC1596470rXO
                        public final void LIZ(IImageModel model) {
                            Intrinsics.checkNotNullParameter(model, "model");
                        }

                        @Override // X.InterfaceC1596470rXO
                        public final void LIZJ(SpannableString spannable, C1596560rXX info) {
                            Intrinsics.checkNotNullParameter(spannable, "spannable");
                            Intrinsics.checkNotNullParameter(info, "info");
                            TextView textView = this.LIZ.h;
                            if (textView != null) {
                                textView.setText(spannable);
                            }
                        }
                    });
                    return;
                }
                return;
            }
            Text text2 = anchorRoomDataChangeMessage.c;
            if (text2 == null) {
                return;
            }
            AnonymousClass0671.LIZ.getClass();
            C1596210rWy.LIZIZ.LJ(text2, null, new C15812060x(0.0f), new InterfaceC1596470rXO() { // from class: X.0rx6
                @Override // X.InterfaceC1596470rXO
                public final void LIZ(IImageModel model) {
                    Intrinsics.checkNotNullParameter(model, "model");
                }

                @Override // X.InterfaceC1596470rXO
                public final void LIZJ(SpannableString spannable, C1596560rXX info) {
                    Intrinsics.checkNotNullParameter(spannable, "spannable");
                    Intrinsics.checkNotNullParameter(info, "info");
                    TextView textView = this.LIZ.h;
                    if (textView != null) {
                        textView.setText(spannable);
                    }
                }
            });
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1612360rx1(DataCenter dataCenter, View itemView, IRoom iRoom) {
        super(dataCenter, itemView, iRoom);
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        Intrinsics.checkNotNullParameter(itemView, "itemView");
    }
}
