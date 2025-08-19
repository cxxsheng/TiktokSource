package X;

import Y.AConsumerS117S0100000_30;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.tetris.widgets.LiveWidget;
import com.bytedance.android.live.core.utils.DataCenterExtensionsKt;
import com.bytedance.android.live.link.ILinkServiceExternal;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.event.LinkCrossRoomEvent;
import com.bytedance.android.livesdk.chatroom.event.LiveEvent;
import com.bytedance.android.livesdk.chatroom.viewmodule.AudienceStickerWrapperWidget;
import com.bytedance.android.livesdk.chatroom.viewmodule.StickerScope;
import com.bytedance.android.livesdk.chatroom.widget.DecorationView;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdkapi.depend.model.live.DecorationDetail;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.RoomDecoration;
import com.bytedance.android.livesdkapi.depend.model.live.RoomSpecificSceneTypeInfo;
import com.bytedance.android.scope.ScopeManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.KVData;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.functions.Consumer;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.0oWP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public abstract class AbstractC1480540oWP extends LiveWidget implements InterfaceC1480510oWM, Observer<KVData>, InterfaceC1420350mxK {
    public static final /* synthetic */ int j = 0;
    public InterfaceC1533705si a;
    public Function0<Void> b;
    public boolean f;
    public AbstractC1480480oWJ g;
    public int[] c = new int[4];
    public final int[] d = new int[4];
    public final List<DecorationView> e = new ArrayList();
    public String h = "0";
    public Room i = new Room();

    public void I2() {
    }

    public void Jg(RoomDecoration roomDecoration, boolean z) {
        Intrinsics.checkNotNullParameter(roomDecoration, "roomDecoration");
    }

    public int Lg(int i) {
        return i;
    }

    @Override // X.InterfaceC1420350mxK
    public boolean e0(long j2) {
        return false;
    }

    @Override // com.bytedance.ies.sdk.widgets.Widget
    public int getLayoutId() {
        return R.layout.__res_0x7f0d4387;
    }

    @Override // com.bytedance.android.livesdk.chatroom.viewmodule.IWidget
    public final /* synthetic */ String getLogTag() {
        return getClass().getName();
    }

    @Override // X.InterfaceC1420350mxK
    public boolean hd(long j2) {
        return false;
    }

    @Override // X.InterfaceC1420350mxK
    public void ib() {
    }

    @Override // com.bytedance.android.livesdk.chatroom.viewmodule.IWidget
    public final /* synthetic */ void logThrowable(Throwable th) {
        ALogger.stacktrace(6, getLogTag(), th.getStackTrace());
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // X.InterfaceC1420350mxK
    public C1480460oWH t6() {
        return null;
    }

    public void th(KVData kvData) {
        Intrinsics.checkNotNullParameter(kvData, "kvData");
    }

    public void vh(RoomDecoration decoration) {
        Intrinsics.checkNotNullParameter(decoration, "decoration");
    }

    public final AbstractC1480480oWJ Kg() {
        AbstractC1480480oWJ abstractC1480480oWJ = this.g;
        if (abstractC1480480oWJ != null) {
            return abstractC1480480oWJ;
        }
        Intrinsics.throwUninitializedPropertyAccessException("mPresenter");
        return null;
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, com.bytedance.ies.sdk.widgets.Widget
    public void onDestroy() {
        super.onDestroy();
        StickerScope stickerScope = C1420150mx0.LIZ;
        if (stickerScope != null) {
            C21234017wV.LIZJ(stickerScope);
        }
        C1420150mx0.LIZ = null;
        this.dataCenter.removeObserver(this);
        Kg().detachView();
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public void onCreate() {
        String idStr;
        super.onCreate();
        Object obj = this.dataCenter.get("data_room", (String) null);
        Intrinsics.checkNotNull(obj);
        this.i = (Room) obj;
        DataCenter dataCenter = this.dataCenter;
        Intrinsics.checkNotNullExpressionValue(dataCenter, "dataCenter");
        DataCenterExtensionsKt.isPortrait(dataCenter, true);
        User owner = this.i.getOwner();
        if (owner == null || (idStr = owner.getIdStr()) == null) {
            idStr = "0";
        }
        this.h = idStr;
        registerRxBus(LiveEvent.class, new AConsumerS117S0100000_30(this, 478));
        DataCenter dataCenter2 = this.dataCenter;
        dataCenter2.observeForever("cmd_pk_state_change", this);
        dataCenter2.observeForever("data_keyboard_status_douyin", this);
        ScopeManager.LIZ.getClass();
        StickerScope.__ScopeImpl __scopeimpl = new StickerScope.__ScopeImpl(ScopeManager.LJ);
        __scopeimpl.setManager(this);
        __scopeimpl.__buildScope();
        C1420150mx0.LIZ = __scopeimpl;
        C21234017wV.LIZ(__scopeimpl);
    }

    @Override // X.InterfaceC1480510oWM
    public void p51(final DecorationDetail decorationDetail) {
        View view = this.contentView;
        if (view != null) {
            TimonTransmit.android_view_View_post(view, new Runnable() { // from class: X.0oWU
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    DecorationDetail decorationDetail2 = decorationDetail;
                    if (decorationDetail2 != null) {
                        AbstractC1480540oWP abstractC1480540oWP = this;
                        RoomDecoration textDecoration = decorationDetail2.getTextDecoration();
                        if (textDecoration != null) {
                            abstractC1480540oWP.Ig(textDecoration);
                            abstractC1480540oWP.vh(textDecoration);
                        }
                        RoomDecoration imageDecoration = decorationDetail2.getImageDecoration();
                        if (imageDecoration != null) {
                            abstractC1480540oWP.Ig(imageDecoration);
                            abstractC1480540oWP.vh(imageDecoration);
                        }
                    }
                    this.I2();
                }
            });
        }
    }

    @Override // X.InterfaceC1420350mxK
    public final int cf(long j2) {
        Iterator it = ((ArrayList) this.e).iterator();
        while (it.hasNext()) {
            Object next = it.next();
            if (((DecorationView) next).getRoomDecoration().getId() == j2) {
                if (next != null) {
                    return 1;
                }
                return 0;
            }
        }
        return 0;
    }

    public final void onEvent(LiveEvent liveEvent) {
        int action = liveEvent.getAction();
        if (action != 30) {
            if (action == 31) {
                this.contentView.setVisibility(0);
                if (this instanceof AudienceStickerWrapperWidget) {
                    ((AudienceStickerWrapperWidget) this).Ah();
                    return;
                }
                return;
            }
            return;
        }
        this.contentView.setVisibility(8);
    }

    public final void Ig(RoomDecoration roomDecoration) {
        Intrinsics.checkNotNullParameter(roomDecoration, "roomDecoration");
        RoomSpecificSceneTypeInfo roomSpecificSceneTypeInfo = this.i.sceneTypeInfo;
        if ((roomSpecificSceneTypeInfo != null && roomSpecificSceneTypeInfo.isLandscapeVertical()) || !isViewValid()) {
            return;
        }
        uh(roomDecoration, true);
        if (isViewValid() && this.context != null && !this.f) {
            int[] iArr = new int[2];
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationInWindow(this.contentView, iArr);
            int height = (iArr[1] + this.contentView.getHeight()) - C1621630sBy.LJIIIIZZ(R.dimen.__res_0x7f070b3a);
            int screenWidth = UIUtils.getScreenWidth(this.context);
            int[] iArr2 = this.d;
            iArr2[0] = 0;
            iArr2[1] = height;
            iArr2[2] = 0;
            iArr2[3] = screenWidth;
            int iLg = Lg(height);
            int[] iArr3 = this.c;
            iArr3[0] = 0;
            iArr3[1] = iLg;
            iArr3[2] = 0;
            iArr3[3] = screenWidth;
            this.f = true;
        }
        Jg(roomDecoration, true);
    }

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        int i;
        KVData kVData = (KVData) obj;
        if (isViewValid() && kVData != null && !TextUtils.isEmpty(kVData.getKey()) && kVData.getData() != null) {
            String key = kVData.getKey();
            int iHashCode = key.hashCode();
            if (iHashCode != -1540323875) {
                if (iHashCode == 294674590 && key.equals("data_keyboard_status_douyin")) {
                    Object data = kVData.getData();
                    Intrinsics.checkNotNull(data);
                    boolean zBooleanValue = ((Boolean) data).booleanValue();
                    ViewGroup viewGroup = this.containerView;
                    if (zBooleanValue) {
                        i = 8;
                    } else {
                        i = 0;
                    }
                    UIUtils.setViewVisibility(viewGroup, i);
                    if ((this instanceof AudienceStickerWrapperWidget) && zBooleanValue) {
                        ((AudienceStickerWrapperWidget) this).Ah();
                        return;
                    }
                    return;
                }
            } else if (key.equals("cmd_pk_state_change")) {
                LinkCrossRoomEvent linkCrossRoomEvent = (LinkCrossRoomEvent) kVData.getData();
                Intrinsics.checkNotNull(linkCrossRoomEvent);
                int i2 = linkCrossRoomEvent.LIZ;
                if (i2 == 0) {
                    C1479660oUz c1479660oUzBc = ((ILinkServiceExternal) ServiceManager.LJIIJ(ILinkServiceExternal.class)).getPkServiceExternal().Bc();
                    this.c[1] = c1479660oUzBc.LIZ + c1479660oUzBc.LIZJ;
                } else if (i2 != 1) {
                    return;
                } else {
                    this.c = this.d;
                }
                Iterator it = ((ArrayList) this.e).iterator();
                while (it.hasNext()) {
                    ((DecorationView) it.next()).LJIIJ(this.c);
                }
                return;
            }
            th(kVData);
        }
    }

    public final <T> void registerRxBus(Class<T> clazz, Consumer<? super T> consumer) {
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        Intrinsics.checkNotNullParameter(consumer, "consumer");
        ((InterfaceC918970Zue) RxBus.LIZJ().LIZIZ(clazz).as(autoDispose())).LIZ(consumer);
    }

    public void uh(RoomDecoration decoration, boolean z) {
        Intrinsics.checkNotNullParameter(decoration, "decoration");
        if (!isViewValid()) {
            return;
        }
        for (int size = ((ArrayList) this.e).size() - 1; -1 < size; size--) {
            if (((DecorationView) ((ArrayList) this.e).get(size)).getType() == decoration.getType()) {
                View view = this.contentView;
                Intrinsics.checkNotNull(view, "null cannot be cast to non-null type android.view.ViewGroup");
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView((ViewGroup) view, (View) ((ArrayList) this.e).get(size));
                ((ArrayList) this.e).remove(size);
            }
        }
    }
}
