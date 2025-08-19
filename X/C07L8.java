package X;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.live.core.utils.ImageUtil;
import com.bytedance.android.live.room.api.login.ILoginGuideService;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar_behavior.watchlater.LiveWatchLaterRequestUtilsKt;
import com.bytedance.android.livesdk.dislike.ActionsManager;
import com.bytedance.android.livesdk.dislike.action.OptionAction;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.ss.android.ugc.aweme.R;
import io.reactivex.disposables.CompositeDisposable;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.ALambdaS887S0100000_3;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.07L8, reason: invalid class name */
/* loaded from: classes34.dex */
public final class C07L8 extends OptionAction {
    public final ActionsManager LJ;
    public int LJFF;
    public TextView LJI;
    public ImageView LJII;
    public final String LJIIIIZZ;
    public final int LJIIIZ;
    public final int LJIIJ;

    public final Map<String, String> LJI() {
        String str;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("from_panel", "long_press_panel");
        int i = this.LJFF;
        if (i == this.LJIIIZ) {
            str = "watch_later";
        } else if (i == this.LJIIJ) {
            str = "cancel_watch_later";
        } else {
            str = "";
        }
        linkedHashMap.put("icon_status", str);
        linkedHashMap.put("event_page", "live_detail");
        return linkedHashMap;
    }

    public final void LJII(C07L9 c07l9) {
        TextView textView = this.LJI;
        if (textView != null) {
            textView.setText(c07l9.getDisplayText());
        }
        ImageModel icon = c07l9.getIcon();
        if (icon != null) {
            ImageUtil.LJ(this.LJII, icon, 0);
        }
        String strLIZ = c07l9.LIZ();
        DataCenter dataCenter = this.LJ.LIZLLL;
        if (dataCenter != null) {
            dataCenter.lambda$put$1("action_click_panel_watch_later", strLIZ);
        }
    }

    @Override // com.bytedance.android.livesdk.dislike.action.OptionAction
    public final void LIZ(View v) {
        Intrinsics.checkNotNullParameter(v, "v");
        if (this.LJI == null) {
            this.LJI = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(v, R.id.desc);
        }
        if (this.LJII == null) {
            this.LJII = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(v, R.id.icon);
        }
        int i = this.LJFF;
        int i2 = this.LJIIIZ;
        long roomId = 0;
        if (i == i2) {
            Room room = this.LIZIZ;
            if (room != null) {
                roomId = room.getRoomId();
            }
            LiveWatchLaterRequestUtilsKt.LIZ(new C0AR0(roomId, "room_press", (CompositeDisposable) this.LIZJ.getValue(), this.LJIIIIZZ, new ALambdaS887S0100000_3(this, 756)));
            return;
        }
        if (i != this.LJIIJ) {
            return;
        }
        this.LJFF = i2;
        Room room2 = this.LIZIZ;
        if (room2 != null) {
            roomId = room2.getRoomId();
        }
        LiveWatchLaterRequestUtilsKt.LIZIZ(new C0AR0(roomId, "room_press", (CompositeDisposable) this.LIZJ.getValue(), this.LJIIIIZZ, new ALambdaS887S0100000_3(this, 757)));
    }

    @Override // com.bytedance.android.livesdk.dislike.action.OptionAction
    public final void LIZIZ(View v) {
        Intrinsics.checkNotNullParameter(v, "v");
        ILoginGuideService.Companion.getClass();
        ILoginGuideService iLoginGuideServiceLIZ = C1802606uz.LIZ();
        if (iLoginGuideServiceLIZ != null && iLoginGuideServiceLIZ.intercept(new C1803806vB(new C1803906vC(C1802706v0.LIZJ)))) {
            return;
        }
        C2359291HGy.LIZLLL().sendLog("livesdk_watch_later_icon_click", LJI(), Room.class, C274780Aj3.class);
        LIZ(v);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C07L8(ActionsManager actionsManager, C07N2 widget) {
        super(actionsManager);
        Intrinsics.checkNotNullParameter(actionsManager, "actionsManager");
        Intrinsics.checkNotNullParameter(widget, "widget");
        this.LJ = actionsManager;
        this.LJFF = widget.getId();
        this.LJIIIIZZ = "WatchLaterAction";
        this.LJIIIZ = 1;
        this.LJIIJ = 2;
        C2359291HGy.LIZLLL().sendLog("livesdk_watch_later_icon_show", LJI(), Room.class, C274780Aj3.class);
    }
}
