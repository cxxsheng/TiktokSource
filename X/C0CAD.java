package X;

import Y.AConsumerS94S0100000_6;
import android.text.TextUtils;
import android.view.SurfaceView;
import android.view.TextureView;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.monitor.BaseMonitor;
import com.bytedance.android.live.core.tetris.widgets.LiveWidget;
import com.bytedance.android.live.core.utils.ExceptionUtils;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.liveinteract.plantform.api.LinkApi;
import com.bytedance.android.live.livepkaudience.base.LinkPkUserInfoCenter;
import com.bytedance.android.live.livepkaudience.base.PkAdminLinkManager;
import com.bytedance.android.live.network.LiveClient;
import com.bytedance.android.livesdk.chatroom.interact.model.LinkInviteResult;
import com.bytedance.android.livesdk.chatroom.model.LinkFinishResult;
import com.bytedance.android.livesdk.config.INETRACT_GUEST_FRAME_OPT;
import com.bytedance.android.livesdk.message.model.LinkMicMessage;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.ss.android.ugc.aweme.R;
import com.ss.avframework.livestreamv2.core.ILayerControl;
import com.ss.ugc.live.sdk.message.interfaces.IMessageManager;
import io.reactivex.Single;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS10S1100100_6;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0CAD, reason: invalid class name */
/* loaded from: classes52.dex */
public abstract class C0CAD extends LiveWidget implements InterfaceC2400371IrA, C0CAA {
    public Room a;
    public C0CAB b;
    public InterfaceC21048517Ii c;
    public int d;
    public long e;
    public int f;
    public final ArrayList<User> g = new ArrayList<>();
    public final HashMap<String, Long> h = new HashMap<>();
    public final HashMap<String, Long> i = new HashMap<>();
    public String j = "";
    public String k = "";

    public abstract int Kg();

    @Override // X.InterfaceC2400371IrA
    public final void LJIIIIZZ(String interactId, Boolean bool) {
        Intrinsics.checkNotNullParameter(interactId, "interactId");
    }

    @Override // X.InterfaceC2400371IrA
    public void LJIIJJI(String[] strArr, boolean[] zArr, int[] iArr) {
    }

    @Override // X.C0CAA
    public void LJIILIIL(String uid, Throwable th) {
        Intrinsics.checkNotNullParameter(uid, "uid");
    }

    @Override // X.InterfaceC2400371IrA
    public final void LJIILLIIL(long j) {
    }

    @Override // X.InterfaceC2400371IrA
    public final void LJJ(String interactId, Boolean bool) {
        Intrinsics.checkNotNullParameter(interactId, "interactId");
    }

    @Override // X.InterfaceC2400371IrA
    public void LJJIFFI(String str, TextureView textureView, int i, int i2) {
    }

    @Override // X.InterfaceC2400371IrA
    public void LJJIIZ(String str, SurfaceView surfaceView, int i, int i2) {
    }

    @Override // X.InterfaceC2400371IrA
    public void LJJIZ(String str, int i, int i2) {
    }

    @Override // X.InterfaceC2400371IrA
    public void LJJJ(String str, ILayerControl.ILayer iLayer, int i, int i2) {
    }

    @Override // X.InterfaceC2400371IrA
    public final void LLI(int i, int i2) {
    }

    @Override // X.InterfaceC2400371IrA
    public final void LLIIIILZ(String str, String message) {
        Intrinsics.checkNotNullParameter(message, "message");
    }

    @Override // X.C0CAA
    public void LLJJLIIIJLLLLLLLZ(String uid, Throwable th) {
        Intrinsics.checkNotNullParameter(uid, "uid");
    }

    @Override // X.C0CAA
    public final void LLLLIILL(String uid, Throwable th) {
        Intrinsics.checkNotNullParameter(uid, "uid");
    }

    @Override // X.C0CAA
    public void M5(LinkMicMessage message) {
        Intrinsics.checkNotNullParameter(message, "message");
    }

    @Override // X.C0CAA
    public void Q7(String uid, LinkInviteResult result) {
        Intrinsics.checkNotNullParameter(uid, "uid");
        Intrinsics.checkNotNullParameter(result, "result");
    }

    public abstract LinkPkUserInfoCenter getLinkUserCenter();

    @Override // X.C0CAA
    public void onPermitSuccess(String uid) {
        Intrinsics.checkNotNullParameter(uid, "uid");
    }

    @Override // X.InterfaceC2400371IrA
    public final void onPushStreamQuality(long j, long j2) {
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // X.InterfaceC2400371IrA
    public final void onUserBinaryMessageReceived(String str, ByteBuffer byteBuffer) {
    }

    @Override // X.InterfaceC2400371IrA
    public final void onUserJoined(String interactId) {
        Intrinsics.checkNotNullParameter(interactId, "interactId");
    }

    @Override // X.C0CAA
    public void s0(String uid, String str) {
        Intrinsics.checkNotNullParameter(uid, "uid");
    }

    public final C0CAB Jg() {
        C0CAB c0cab = this.b;
        if (c0cab != null) {
            return c0cab;
        }
        Intrinsics.throwUninitializedPropertyAccessException("linkManager");
        return null;
    }

    public final Room getRoom() {
        Room room = this.a;
        if (room != null) {
            return room;
        }
        Intrinsics.throwUninitializedPropertyAccessException("room");
        return null;
    }

    @Override // X.InterfaceC2400371IrA
    public void LJFF() {
        Iterator<User> it = this.g.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (it.hasNext()) {
            User next = it.next();
            Intrinsics.checkNotNullExpressionValue(next, "next(...)");
            User user = next;
            C0CAB c0cabJg = Jg();
            String idString = user.getIdString();
            Intrinsics.checkNotNullExpressionValue(idString, "<get-idString>(...)");
            c0cabJg.LJ(idString, user.getSecUid());
        }
        this.g.clear();
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, com.bytedance.ies.sdk.widgets.Widget
    public void onDestroy() {
        super.onDestroy();
        getLinkUserCenter().LJII();
        Jg().LJFF(this);
        Jg().LIZIZ();
        this.k = "";
        C0C58.LJIIL().LJIILIIL(Boolean.FALSE);
    }

    @Override // X.C0CAA
    public void LJJJJZ() {
        if (TextUtils.equals(this.k, "stop_normally") || TextUtils.equals(this.k, "pre_apply")) {
            C0C7H.LJIIJ().LJIILL(0);
            DataCenter dataCenter = this.dataCenter;
            if (dataCenter != null) {
                dataCenter.lambda$put$1("cmd_interact_state_change", new C304610Bq4(8));
            }
            RxBus.LIZJ().LIZ(new C0BYY(1));
            RxBus.LIZJ().LIZ(new C304610Bq4(15));
            C312600C7b.LJ(this.dataCenter, this.e, this.f, getRoom().circleInfo, 48);
            this.k = "";
        }
    }

    /* JADX WARN: Type inference failed for: r2v1, types: [X.0CAB] */
    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public void onCreate() {
        C20933116p4 c20933116p4LJLJLJ;
        super.onCreate();
        Object obj = this.dataCenter.get("data_room", (String) new Room());
        Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
        Room room = (Room) obj;
        Intrinsics.checkNotNullParameter(room, "<set-?>");
        this.a = room;
        DataCenter dataCenter = this.dataCenter;
        Intrinsics.checkNotNullExpressionValue(dataCenter, "dataCenter");
        this.b = new PkAdminLinkManager(dataCenter) { // from class: X.0CAB
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(dataCenter);
                Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
            }
        };
        C0CAB c0cabJg = Jg();
        IMessageManager iMessageManager = c0cabJg.b;
        if (iMessageManager != null) {
            iMessageManager.addMessageListener(MessageType.LINK_MIC.getIntType(), c0cabJg);
        }
        C0CPA.LIZ.getClass();
        C0CPA c0cpaLIZ = C0CPB.LIZ();
        if (c0cpaLIZ != null) {
            c20933116p4LJLJLJ = c0cpaLIZ.LJLJLJ();
        } else {
            c20933116p4LJLJLJ = null;
        }
        this.c = c20933116p4LJLJLJ;
        this.d = Kg();
        getLinkUserCenter().LJFF();
        Jg().LIZ(this);
    }

    @Override // X.C0CAA
    public final void LJJJJJ(Throwable th) {
        ExceptionUtils.handleException(this.context, th);
    }

    private final void Lg(String str) throws JSONException {
        String idStr;
        User userLJIJJ = getLinkUserCenter().LJIJJ(str);
        if (userLJIJJ != null && (idStr = userLJIJJ.getIdStr()) != null) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            Long l = this.h.get(idStr);
            if (l != null) {
                long jLongValue = l.longValue();
                if (jLongValue > 0) {
                    C0CB7.LJJIJ(1, jCurrentTimeMillis - jLongValue);
                }
                this.h.remove(idStr);
            }
            C0C58.LJIIL().LJIJI.remove(idStr);
        }
    }

    @Override // X.C0CAA
    public void Q5(LinkMicMessage message) {
        Intrinsics.checkNotNullParameter(message, "message");
        if (message.replyType == 1) {
            InterfaceC21048517Ii interfaceC21048517Ii = this.c;
            if (interfaceC21048517Ii != null) {
                interfaceC21048517Ii.LJ(this);
                return;
            }
            return;
        }
        if (!TextUtils.isEmpty(message.replyPrompts)) {
            ToastUtil.centerToast(message.replyPrompts);
        } else {
            ToastUtil.centerToast(R.string.__res_0x7f11a1d8);
        }
    }

    @Override // X.InterfaceC2400371IrA
    public final void onFirstRemoteAudioFrame(String str) throws JSONException {
        String idStr;
        int i;
        User userLJIJJ = getLinkUserCenter().LJIJJ(str);
        if (userLJIJJ != null && (idStr = userLJIJJ.getIdStr()) != null) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            Long l = this.i.get(idStr);
            if (l != null) {
                long jLongValue = l.longValue();
                if (jLongValue > 0) {
                    long j = jCurrentTimeMillis - jLongValue;
                    String str2 = this.j;
                    if (INETRACT_GUEST_FRAME_OPT.INSTANCE.getValue().booleanValue()) {
                        i = 111;
                    } else {
                        i = 11;
                    }
                    int i2 = 1;
                    if (str2 != null && str2.length() > 0) {
                        if (!Intrinsics.areEqual(str2, "apply")) {
                            i2 = 2;
                        }
                        i += i2 * 1000;
                    }
                    JSONObject jSONObject = new JSONObject();
                    if (str2 == null) {
                        str2 = "";
                    }
                    BaseMonitor.LJIILJJIL(jSONObject, "join_channel_type", str2);
                    BaseMonitor.LJIIL(jSONObject, "stats", i);
                    BaseMonitor.LJIILIIL(jSONObject, "duration", j);
                    C316620CMn.LJJIJ("interaction_mode_anchor_connection_success", jSONObject);
                }
                this.i.remove(idStr);
                this.j = "";
            }
        }
    }

    @Override // X.InterfaceC2400371IrA
    public void LJJI(long j, Exception exc) {
        Ig(this.d, "stop_on_rtc_error");
    }

    @Override // X.InterfaceC2400371IrA
    public void LJII(long j, Exception exc) {
        ALogger.e("ttlive_link", "", exc);
        this.g.clear();
        C0CAB c0cabJg = Jg();
        c0cabJg.g.clear();
        c0cabJg.h.clear();
        DataCenter dataCenter = this.dataCenter;
        if (dataCenter != null) {
            dataCenter.lambda$put$1("cmd_interact_state_change", new C304610Bq4(8));
        }
    }

    public final void Ig(int i, String requestFrom) {
        Intrinsics.checkNotNullParameter(requestFrom, "requestFrom");
        this.k = requestFrom;
        C0CAB c0cabJg = Jg();
        c0cabJg.getClass();
        if (!c0cabJg.i) {
            c0cabJg.i = true;
            long jCurrentTimeMillis = System.currentTimeMillis();
            Single<C12M5<LinkFinishResult>> singleFinishV1 = ((LinkApi) LiveClient.get().getService(LinkApi.class)).finishV1(c0cabJg.d.getId(), i, requestFrom);
            C1637570sbg c1637570sbg = RxUtil.LIZ;
            c0cabJg.c.add(singleFinishV1.compose(new C945080aal()).subscribe(new AConsumerS94S0100000_6((Function1) new ALambdaS10S1100100_6(c0cabJg, jCurrentTimeMillis, requestFrom, 29), 223), new AConsumerS94S0100000_6((Function1) new ALambdaS10S1100100_6(c0cabJg, jCurrentTimeMillis, requestFrom, 30), 223)));
        }
        this.g.clear();
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0043  */
    @Override // X.InterfaceC2400371IrA
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void LJJIL(java.lang.String r6, long r7) {
        /*
            r5 = this;
            com.bytedance.android.live.livepkaudience.base.LinkPkUserInfoCenter r1 = r5.getLinkUserCenter()
            java.lang.String r0 = "0"
            com.bytedance.android.live.liveinteract.plantform.model.LinkPlayerInfo r4 = r1.getGuestInfo(r0, r6)
            r1 = 1
            int r0 = (r7 > r1 ? 1 : (r7 == r1 ? 0 : -1))
            if (r0 != 0) goto L48
            com.bytedance.android.livesdk.config.LINK_INTERACT_AUDIENCE_OPT_ENABLE r0 = com.bytedance.android.livesdk.config.LINK_INTERACT_AUDIENCE_OPT_ENABLE.INSTANCE
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto L48
            if (r4 == 0) goto L43
            com.bytedance.android.live.base.model.user.IBaseUser r0 = r4.getUser()
            if (r0 == 0) goto L37
            X.0CAB r3 = r5.Jg()
            java.lang.String r2 = r0.getIdString()
            java.lang.String r1 = r0.getSecUid()
            java.lang.String r0 = "rtc_user_lost"
            r3.LIZLLL(r2, r1, r0)
        L37:
            com.bytedance.android.live.base.model.user.IBaseUser r0 = r4.getUser()
            if (r0 == 0) goto L43
            java.lang.String r0 = r0.getIdString()
            if (r0 != 0) goto L45
        L43:
            java.lang.String r0 = ""
        L45:
            X.C0CB7.LJJIII(r0)
        L48:
            com.bytedance.android.live.livepkaudience.base.LinkPkUserInfoCenter r0 = r5.getLinkUserCenter()
            r0.LJJIIZI(r6)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0CAD.LJJIL(java.lang.String, long):void");
    }

    @Override // X.InterfaceC2400371IrA
    public void LJIJI(String str, TextureView textureView, int i, int i2) throws JSONException {
        Lg(str);
    }

    @Override // X.InterfaceC2400371IrA
    public void LJIJJ(String str, SurfaceView surfaceView, int i, int i2) throws JSONException {
        Lg(str);
    }

    @Override // X.InterfaceC2400371IrA
    public final void LJZ(String str, ILayerControl.ILayer iLayer, int i, int i2) throws JSONException {
        Lg(str);
    }
}
