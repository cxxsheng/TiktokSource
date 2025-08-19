package X;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.message.IBaseLiveMessage;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.MiddlewareRoomContext;
import com.bytedance.android.livesdk.interactivity.api.publicscreen.api.AudiencePanelItemSymbol;
import com.bytedance.android.livesdk.log.MiddlewareLiveLogger;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.service.IMiddlewareLiveService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.R;
import io.reactivex.disposables.CompositeDisposable;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* renamed from: X.0rJk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public abstract class AbstractC1588010rJk implements InterfaceC304160BpL {
    public final AudiencePanelItemSymbol LIZ;
    public View LIZIZ;
    public CompositeDisposable LIZJ;
    public IBaseLiveMessage LIZLLL;
    public InterfaceC1588060rJp LJ;

    public abstract int LIZJ();

    @Override // X.InterfaceC304160BpL
    public final AudiencePanelItemSymbol LIZ() {
        return this.LIZ;
    }

    @Override // X.InterfaceC304160BpL
    public void onDestroyView() {
        this.LIZIZ = null;
        CompositeDisposable compositeDisposable = this.LIZJ;
        if (compositeDisposable != null) {
            compositeDisposable.dispose();
        }
        this.LIZJ = null;
    }

    public final boolean LIZLLL() {
        String userId;
        String userId2;
        InterfaceC1162204Zt<User> user;
        User value;
        InterfaceC1588040rJn interfaceC1588040rJn;
        IBaseUser user2;
        IBaseLiveMessage iBaseLiveMessage = this.LIZLLL;
        if ((iBaseLiveMessage instanceof InterfaceC1588040rJn) && (interfaceC1588040rJn = (InterfaceC1588040rJn) iBaseLiveMessage) != null && (user2 = interfaceC1588040rJn.getUser()) != null) {
            userId = user2.getUserId();
        } else {
            userId = null;
        }
        MiddlewareRoomContext.y8.getClass();
        MiddlewareRoomContext middlewareRoomContextLIZ = C04YF.LIZ(0L, null);
        if (middlewareRoomContextLIZ != null && (user = middlewareRoomContextLIZ.getUser()) != null && (value = user.getValue()) != null) {
            userId2 = value.getUserId();
        } else {
            userId2 = null;
        }
        return StringsKt__StringsJVMKt.equals$default(userId2, userId, false, 2, null);
    }

    public AbstractC1588010rJk(AudiencePanelItemSymbol symbol) {
        Intrinsics.checkNotNullParameter(symbol, "symbol");
        this.LIZ = symbol;
        this.LIZJ = new CompositeDisposable();
    }

    public void LJFF(String name) {
        TextView textView;
        Intrinsics.checkNotNullParameter(name, "name");
        View view = this.LIZIZ;
        if (view != null && (textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.l_a)) != null) {
            textView.setText(name);
        }
    }

    @Override // X.InterfaceC304160BpL
    public final View getView(Context context) {
        if (context == null) {
            return null;
        }
        if (this.LIZIZ == null) {
            View viewInflate = LayoutInflater.from(context).inflate(LIZJ(), (ViewGroup) null);
            this.LIZIZ = viewInflate;
            if (viewInflate != null) {
                viewInflate.setTag(this.LIZ);
            }
        }
        return this.LIZIZ;
    }

    @Override // X.InterfaceC304160BpL
    public void onClick(View view) {
        String str;
        if (this.LIZ.getShowOutside()) {
            str = "main";
        } else {
            str = "secondary";
        }
        LJ("default", str, "default");
    }

    @Override // X.InterfaceC304160BpL
    public void LIZIZ(IBaseLiveMessage message, InterfaceC1588060rJp bridge) {
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(bridge, "bridge");
        this.LJ = bridge;
        LJFF(this.LIZ.getOutsideName().get(0));
    }

    public final void LJ(String functionStatus, String functionLevel, String functionValue) {
        String string;
        String str;
        C0B36 liveOntologyRecord;
        String enterFromMerge;
        Intrinsics.checkNotNullParameter(functionStatus, "functionStatus");
        Intrinsics.checkNotNullParameter(functionLevel, "functionLevel");
        Intrinsics.checkNotNullParameter(functionValue, "functionValue");
        Map extra = C1576760r1b.LIZ(this.LIZLLL);
        IBaseLiveMessage iBaseLiveMessage = this.LIZLLL;
        String str2 = "";
        if (iBaseLiveMessage == null || (string = Long.valueOf(iBaseLiveMessage.getMessageId()).toString()) == null) {
            string = "";
        }
        String function_name = String.valueOf(this.LIZ.getId());
        String event_time = String.valueOf(System.currentTimeMillis());
        Intrinsics.checkNotNullParameter(function_name, "function_name");
        Intrinsics.checkNotNullParameter(event_time, "event_time");
        Intrinsics.checkNotNullParameter(extra, "extra");
        HashMap map = new HashMap();
        map.putAll(extra);
        map.put("comment_id", string);
        if (C1576760r1b.LIZIZ()) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        map.put("is_comment_connected", str);
        map.put("function_level", functionLevel);
        map.put("function_name", function_name);
        map.put("function_status", functionStatus);
        map.put("function_value", functionValue);
        map.put("event_time", event_time);
        IMiddlewareLiveService iMiddlewareLiveService = (IMiddlewareLiveService) ServiceManager.getService(IMiddlewareLiveService.class);
        if (iMiddlewareLiveService != null && (liveOntologyRecord = iMiddlewareLiveService.getLiveOntologyRecord()) != null && (enterFromMerge = liveOntologyRecord.getEnterFromMerge()) != null) {
            str2 = enterFromMerge;
        }
        map.put("drawer_page", str2);
        MiddlewareLiveLogger.inst().sendLog("livesdk_live_message_function_click", map, new C274780Aj3(), IRoom.class);
    }
}
