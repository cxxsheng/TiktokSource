package X;

import android.view.View;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.utils.DataCenterMiddlewareExKt;
import com.bytedance.android.live.room.navi.userinfo_p.flipper.business.executor.DoubleLikeNextTabExecutor;
import com.bytedance.android.live.room.navi.userinfo_p.flipper.business.holder.CommonTabHolder;
import com.bytedance.android.livesdk.model.UserInfoSubTitleAnimEvent;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.KVData;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0rx0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1612350rx0 extends CommonTabHolder implements Observer<KVData> {
    public static final /* synthetic */ int i = 0;
    public UserInfoSubTitleAnimEvent h;

    @Override // com.bytedance.android.live.room.navi.userinfo_p.flipper.business.holder.CommonTabHolder
    public final void LJIIL() {
        this.b.observe("cmd_user_info_sub_title_anim", this);
    }

    @Override // com.bytedance.android.live.room.navi.userinfo_p.flipper.business.holder.CommonTabHolder, X.InterfaceC1613920rzX
    public final InterfaceC1613910rzW LJFF() {
        return new DoubleLikeNextTabExecutor(this.b, this.h);
    }

    @Override // com.bytedance.android.live.room.navi.userinfo_p.flipper.business.holder.CommonTabHolder
    public final void LJIILJJIL() {
        super.LJIILJJIL();
        this.h = null;
        this.b.removeObserver(this);
    }

    @Override // com.bytedance.android.live.room.navi.userinfo_p.flipper.business.holder.CommonTabHolder, X.InterfaceC1613920rzX
    public final boolean LIZLLL(InterfaceC1613350ryc interfaceC1613350ryc) {
        return DataCenterMiddlewareExKt.isMiddlewareAnchor(this.b, false);
    }

    @Override // com.bytedance.android.live.room.navi.userinfo_p.flipper.business.holder.CommonTabHolder
    public final void LJIIIZ(C1613010ry4 c1613010ry4) {
        if (c1613010ry4 == null) {
            return;
        }
        UserInfoSubTitleAnimEvent userInfoSubTitleAnimEvent = c1613010ry4.LJ;
        View view = null;
        if (userInfoSubTitleAnimEvent != null) {
            String content = userInfoSubTitleAnimEvent.getContent();
            int color = userInfoSubTitleAnimEvent.getColor();
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getItemView(), R.id._10d_res_0x7f0ab5e8);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById instanceof TextView) {
                view = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
            }
            TextView textView = (TextView) view;
            if (textView != null) {
                textView.setText(content);
                textView.setTextColor(color);
            }
        } else {
            userInfoSubTitleAnimEvent = null;
        }
        this.h = userInfoSubTitleAnimEvent;
    }

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        KVData kVData = (KVData) obj;
        if (kVData != null) {
            String key = kVData.getKey();
            if (key.hashCode() == -777370727 && key.equals("cmd_user_info_sub_title_anim")) {
                Object data = kVData.getData();
                View view = null;
                if (!(data instanceof UserInfoSubTitleAnimEvent)) {
                    data = null;
                }
                UserInfoSubTitleAnimEvent userInfoSubTitleAnimEvent = (UserInfoSubTitleAnimEvent) data;
                if (userInfoSubTitleAnimEvent != null) {
                    String content = userInfoSubTitleAnimEvent.getContent();
                    int color = userInfoSubTitleAnimEvent.getColor();
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getItemView(), R.id._10d_res_0x7f0ab5e8);
                    if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById instanceof TextView) {
                        view = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
                    }
                    TextView textView = (TextView) view;
                    if (textView != null) {
                        textView.setText(content);
                        textView.setTextColor(color);
                    }
                    this.h = userInfoSubTitleAnimEvent;
                }
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1612350rx0(DataCenter dataCenter, View itemView, IRoom iRoom) {
        super(dataCenter, itemView, iRoom);
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        Intrinsics.checkNotNullParameter(itemView, "itemView");
    }
}
