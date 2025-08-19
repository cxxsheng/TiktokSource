package X;

import Y.ACListenerS40S0100000_2;
import Y.AConsumerS90S0100000_2;
import Y.AObjectS142S0100000_2;
import android.content.Context;
import android.util.SparseArray;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.ViewModel;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.livesdk.LiveAccessibilityHelper;
import com.bytedance.android.livesdk.chatroom.MiddlewareRoomContext;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.chatroom.utils.LiveImageUtils;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ToolbarButton;
import com.bytedance.android.livesdk.view.LivePlaceHolderView;
import com.bytedance.android.livesdkapi.depend.model.live.ToolbarComponentData;
import com.bytedance.android.livesdkapi.room.handler.toolbar.NewToolbarButtonConstants;
import com.bytedance.android.livesdkapi.room.handler.viewinterface.ILivePlayFragmentCreatedEnv;
import com.bytedance.android.livesdkapi.room.handler.viewinterface.IToolbarHandler;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS355S0000000_3;
import kotlin.jvm.internal.ALambdaS887S0100000_3;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.06vw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1808506vw extends ViewModel implements InterfaceC1617180s4n {
    public static final /* synthetic */ int l = 0;
    public Context e;
    public DataCenter f;
    public RoomContext g;
    public ViewGroup j;
    public ArrayList<ToolbarComponentData> a = new ArrayList<>();
    public final HashMap<ToolbarButton, View> b = new HashMap<>();
    public final HashMap<String, IToolbarHandler> c = new HashMap<>();
    public final SparseArray<AbstractC1941107cE> d = new SparseArray<>();
    public boolean h = true;
    public final CompositeDisposable i = new CompositeDisposable();
    public final AObjectS142S0100000_2 k = new AObjectS142S0100000_2(this, 37);

    @Override // androidx.lifecycle.ViewModel
    public final void onCleared() {
        this.i.clear();
        Iterator<Map.Entry<String, IToolbarHandler>> it = this.c.entrySet().iterator();
        while (it.hasNext()) {
            it.next().getValue().onDestroy();
        }
        this.c.clear();
        this.b.clear();
        this.d.clear();
        DataCenter dataCenter = this.f;
        if (dataCenter != null) {
            dataCenter.removeObserver("data_is_toolbar_inited", this.k);
        }
        this.e = null;
    }

    @Override // X.InterfaceC1617180s4n
    public final View lW(ToolbarButton button) {
        Intrinsics.checkNotNullParameter(button, "button");
        return this.b.get(button);
    }

    public final void Yk1(NewToolbarButtonConstants constant) {
        Intrinsics.checkNotNullParameter(constant, "constant");
        ToolbarComponentData toolbarComponentData = new ToolbarComponentData();
        toolbarComponentData.setId(constant.getId());
        toolbarComponentData.setGroupId(constant.LIZIZ);
        toolbarComponentData.setName(constant.LIZJ);
        toolbarComponentData.setShowType(1);
        this.a = CollectionsKt__CollectionsKt.arrayListOf(toolbarComponentData);
    }

    public final void Zk1(ViewGroup containerView, Context context, DataCenter dataCenter, RoomContext roomContext) {
        ToolbarButton toolbarButtonLJIIJJI;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        Object obj;
        ILivePlayFragmentCreatedEnv iLivePlayFragmentCreatedEnv;
        IToolbarHandler toolbarHandler;
        InterfaceC1702506eq interfaceC1702506eq;
        Intrinsics.checkNotNullParameter(containerView, "containerView");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        Intrinsics.checkNotNullParameter(roomContext, "roomContext");
        this.e = context;
        this.f = dataCenter;
        this.g = roomContext;
        this.h = C1808706vy.LIZIZ(Boolean.FALSE);
        this.j = containerView;
        C07HO c07ho = new C07HO(context, dataCenter);
        this.d.put(((NewToolbarButtonConstants) c07ho.LIZLLL.getValue()).getId(), c07ho);
        C1939207bv c1939207bv = new C1939207bv(context, dataCenter);
        this.d.put(((NewToolbarButtonConstants) c1939207bv.LIZLLL.getValue()).getId(), c1939207bv);
        Iterator<ToolbarComponentData> it = this.a.iterator();
        while (it.hasNext()) {
            ToolbarComponentData next = it.next();
            View view = null;
            if (this.e != null && (toolbarButtonLJIIJJI = this.d.get(next.getId()).LJIIJJI(false, false)) != null) {
                int layoutId = toolbarButtonLJIIJJI.getLayoutId();
                LayoutInflater layoutInflaterLIZ = LivePlaceHolderView.LIZ(LayoutInflater.from(this.e));
                if (layoutInflaterLIZ != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(layoutInflaterLIZ, layoutId, containerView, false)) != null) {
                    if (this.h && viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate.getLayoutParams().width == viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate.getLayoutParams().height && viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate.getLayoutParams().width == C1621630sBy.LIZJ(36.0f)) {
                        UIUtils.setLayoutParams(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, C1621630sBy.LIZJ(38.0f), C1621630sBy.LIZJ(38.0f));
                    }
                    RoomContext roomContext2 = this.g;
                    if (roomContext2 != null && (interfaceC1702506eq = (InterfaceC1702506eq) roomContext2.V1.LIZ(roomContext2, MiddlewareRoomContext.z8[57])) != null) {
                        obj = (ViewModel) interfaceC1702506eq.getValue();
                    } else {
                        obj = null;
                    }
                    if (obj instanceof ILivePlayFragmentCreatedEnv) {
                        iLivePlayFragmentCreatedEnv = (ILivePlayFragmentCreatedEnv) obj;
                    } else {
                        iLivePlayFragmentCreatedEnv = null;
                    }
                    String str = "";
                    if (iLivePlayFragmentCreatedEnv != null) {
                        String name = next.getName();
                        if (name == null) {
                            name = "";
                        }
                        toolbarHandler = iLivePlayFragmentCreatedEnv.getToolbarHandler(name);
                        if (toolbarHandler != null) {
                            HashMap<String, IToolbarHandler> map = this.c;
                            String name2 = next.getName();
                            if (name2 != null) {
                                str = name2;
                            }
                            map.put(str, toolbarHandler);
                        }
                    } else {
                        toolbarHandler = null;
                    }
                    if (toolbarButtonLJIIJJI.getLayoutId() == R.layout.__res_0x7f0d42ef) {
                        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.icon);
                        ImageModel icon = next.getIcon();
                        if (icon != null) {
                            RxUtilKt.LIZIZ(LiveImageUtils.LJIIJ(icon).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS90S0100000_2((Function1) new ALambdaS887S0100000_3(new ALambdaS887S0100000_3(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, 618), (Function1<? super C1906107Rw, Unit>) 619), 58), new AConsumerS90S0100000_2((Function1) AFLambdaS355S0000000_3.get$arr$(392), 58)), this.i);
                        } else if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setBackgroundResource(toolbarButtonLJIIJJI.getDrawableUnfolded());
                        }
                    } else {
                        if (toolbarHandler != null) {
                            Context context2 = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate.getContext();
                            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                            view = toolbarHandler.getView(context2);
                        }
                        if ((viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate instanceof ViewGroup) && view != null) {
                            ((ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate).addView(view);
                        }
                    }
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, new ACListenerS40S0100000_2(toolbarHandler, 642));
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate.setTag(toolbarButtonLJIIJJI);
                    LiveAccessibilityHelper.LJI(toolbarButtonLJIIJJI, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                    this.b.put(toolbarButtonLJIIJJI, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("view create : ");
                    sb.append(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate.hashCode());
                    ALogger.i("ToolbarPreload", StringBuilderCache.release(sb));
                    containerView.addView(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                }
            }
        }
        dataCenter.observe("data_is_toolbar_inited", this.k);
    }
}
