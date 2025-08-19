package X;

import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleRegistry;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelStore;
import androidx.lifecycle.ViewModelStoreOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.utils.LayoutParamExtensionsKt;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.live.liveinteract.api.fulllink.TalkRoomBusinessFullLinkMonitor;
import com.bytedance.android.live.liveinteract.api.utils.LiveSeiUtil;
import com.bytedance.android.live.liveinteract.pre.VerticalNitaInflate;
import com.bytedance.android.live.liveinteract.view.RadioTextBoardView;
import com.bytedance.android.live.ui.LiveThemeController;
import com.bytedance.android.livesdk.chatroom.model.interact.SubtitleEventType;
import com.bytedance.android.livesdk.config.LIVE_AUDIO_SUBTITLE_SEI_CHECK;
import com.bytedance.android.livesdk.message.model.ILinkmicPlaymodeMessage;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.model.SeiAppData;
import com.bytedance.android.livesdkapi.service.MessageHub;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonObject;
import com.ss.android.ugc.aweme.R;
import com.ss.ugc.live.sdk.message.data.IMessage;
import com.ss.ugc.live.sdk.message.interfaces.OnMessageListener;
import defpackage.v2;
import io.reactivex.disposables.CompositeDisposable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONObject;

/* renamed from: X.0Q7Q, reason: invalid class name */
/* loaded from: classes8.dex */
public final class C0Q7Q extends FrameLayout implements InterfaceC669510Q7u, InterfaceC1429805bx, ViewModelStoreOwner, C0Q2G {
    public final int a;
    public Map<Integer, View> b;
    public C0Q80 c;
    public C0Q8P d;
    public final CompositeDisposable e;
    public final HSImageView f;
    public final HSImageView g;
    public IRoom h;
    public C669300Q6z i;
    public LiveThemeController j;
    public final boolean k;
    public boolean l;

    /* renamed from: m, reason: collision with root package name */
    public ViewModelStore f2007m;
    public ViewModelProvider n;
    public DataCenter o;
    public LifecycleRegistry p;
    public boolean q;
    public C0Q3K r;
    public boolean s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f2008t;
    public final C0Q7S u;

    @Override // X.C0Q2G
    public final boolean LIZ() {
        return false;
    }

    @Override // X.InterfaceC669510Q7u
    public final void LIZIZ() {
    }

    @Override // X.C0Q2G
    public final void LJFF(int i) {
    }

    @Override // X.C0Q2G
    public final void LJII() {
    }

    @Override // X.InterfaceC669510Q7u
    public final void LJIIIZ() {
    }

    @Override // X.C0Q2G
    public final int LJIIL() {
        return 0;
    }

    @Override // X.InterfaceC669510Q7u
    public final void LJIJI() {
    }

    @Override // X.InterfaceC669510Q7u
    public final void LJJZ(String seiString) {
        Intrinsics.checkNotNullParameter(seiString, "seiString");
    }

    @Override // X.InterfaceC669510Q7u
    public final void LJJZZI() {
    }

    @Override // X.InterfaceC669510Q7u
    public final void LJJZZIII(SeiAppData seiAppData) {
        Intrinsics.checkNotNullParameter(seiAppData, "seiAppData");
    }

    @Override // X.InterfaceC669510Q7u
    public final void LJLIL() {
    }

    @Override // X.InterfaceC669510Q7u
    public final void LJLILLLLZI(int i, int i2) {
    }

    @Override // X.InterfaceC669510Q7u
    public final void LJLJI() {
    }

    public HashMap<String, Object> getChatRoomEnterRoomExtraParam() {
        return null;
    }

    @Override // X.InterfaceC669510Q7u
    public String getFeedViewName() {
        return "MultiLinkRadioFeedView";
    }

    @Override // X.InterfaceC669510Q7u
    public HashMap<String, Object> getLinkSeatReuseUIProperty() {
        return null;
    }

    @Override // X.C0Q2G
    public JsonObject getLinkmicAreaFrameInfo() {
        return null;
    }

    @Override // X.C0Q2G
    public JsonObject getLinkmicSeatListInfo() {
        return null;
    }

    public int getMicSeatRvViewId() {
        return -1;
    }

    @Override // X.InterfaceC669510Q7u
    public View getViewCompat() {
        return this;
    }

    @Override // X.InterfaceC669510Q7u
    public final void onViewHolderUnSelected() {
        this.l = false;
    }

    @Override // X.C0Q2G
    public final boolean LJI() {
        return this.f2008t;
    }

    public final DataCenter getFeedDataCenter() {
        return this.o;
    }

    public final ViewModelStore getMViewModelStore() {
        return this.f2007m;
    }

    public final ViewModelProvider getViewModelProvider() {
        return this.n;
    }

    @Override // X.C0Q2G
    public final Integer LJ() {
        return 0;
    }

    @Override // X.InterfaceC669510Q7u
    public FrameLayout.LayoutParams getKtvComponentLayoutParams() {
        return new FrameLayout.LayoutParams(-1, -2);
    }

    @Override // androidx.lifecycle.LifecycleOwner
    public Lifecycle getLifecycle() {
        return getLifecycleCompat();
    }

    @Override // androidx.lifecycle.ViewModelStoreOwner
    public ViewModelStore getViewModelStore() {
        return LJIILLIIL();
    }

    @Override // X.C0Q2G
    public final MessageHub LJIILIIL() {
        C0Q80 c0q80 = this.c;
        if (c0q80 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("configOuterProvider");
            c0q80 = null;
        }
        return c0q80.getMessageHub();
    }

    @Override // X.C0Q2G
    public final IRoom LJIILL() {
        C0Q80 c0q80 = this.c;
        if (c0q80 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("configOuterProvider");
            c0q80 = null;
        }
        return c0q80.getRoom();
    }

    public final ViewModelStore LJIILLIIL() {
        ViewModelStore viewModelStore = this.f2007m;
        if (viewModelStore == null) {
            return new ViewModelStore();
        }
        return viewModelStore;
    }

    @Override // X.InterfaceC1429805bx
    public Lifecycle getLifecycleCompat() {
        LifecycleRegistry lifecycleRegistry = this.p;
        if (lifecycleRegistry == null) {
            return new LifecycleRegistry(this);
        }
        return lifecycleRegistry;
    }

    public final boolean LJIIJ() {
        C0Q80 c0q80 = this.c;
        if (c0q80 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("configOuterProvider");
            c0q80 = null;
        }
        if (!C666900Pz3.LIZ(c0q80.LJJLIIIJLJLI()) || !C669130Q6i.LIZLLL(false)) {
            return false;
        }
        return true;
    }

    @Override // X.InterfaceC669510Q7u
    public final void release() {
        this.e.clear();
        ViewModelStore viewModelStore = this.f2007m;
        if (viewModelStore != null) {
            viewModelStore.clear();
        }
        C0Q80 c0q80 = null;
        this.f2007m = null;
        this.n = null;
        this.o = null;
        C0Q80 c0q802 = this.c;
        if (c0q802 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("configOuterProvider");
        } else {
            c0q80 = c0q802;
        }
        MessageHub messageHub = c0q80.getMessageHub();
        if (messageHub != null) {
            messageHub.removeMessageListener(MessageType.LINK_MIC_PLAYMODE.getIntType(), this.u);
        }
    }

    public final void setFeedDataCenter(DataCenter dataCenter) {
        this.o = dataCenter;
    }

    public final void setMViewModelStore(ViewModelStore viewModelStore) {
        this.f2007m = viewModelStore;
    }

    public final void setViewModelProvider(ViewModelProvider viewModelProvider) {
        this.n = viewModelProvider;
    }

    @Override // X.InterfaceC669510Q7u
    public final void LJJIJIIJI(String sei) {
        Intrinsics.checkNotNullParameter(sei, "sei");
    }

    @Override // X.InterfaceC669510Q7u
    public final void LJJJJ(String sei) {
        Intrinsics.checkNotNullParameter(sei, "sei");
    }

    @Override // X.InterfaceC669510Q7u
    public final void LJJLL(String sei) {
        Intrinsics.checkNotNullParameter(sei, "sei");
    }

    public final View LIZLLL(int i) {
        if (this.b == null) {
            this.b = new LinkedHashMap();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = this.b.get(Integer.valueOf(i));
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, i);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                this.b.put(Integer.valueOf(i), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            } else {
                return null;
            }
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    @Override // X.InterfaceC669510Q7u
    public final void LJJJJLI(JSONObject sei) {
        RadioTextBoardView radioTextBoardView;
        Intrinsics.checkNotNullParameter(sei, "sei");
        View viewLIZLLL = LIZLLL(R.id.vb__res_0x7f0a8c27);
        if (viewLIZLLL != null && viewLIZLLL.getVisibility() == 0 && this.k && (radioTextBoardView = (RadioTextBoardView) LIZLLL(R.id.vb__res_0x7f0a8c27)) != null) {
            radioTextBoardView.D1(sei);
        }
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.l.liv1.fee91.fee36.MultiLinkRadioFeedView", "com_bytedance_android_live_liveinteract_feedv2_feedview_MultiLinkRadioFeedView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // X.InterfaceC669510Q7u
    public final void LJJIL(String sei) {
        String string;
        Intrinsics.checkNotNullParameter(sei, "sei");
        if (!LJIIJ()) {
            return;
        }
        if (this.s && this.f2008t && !this.q) {
            this.q = true;
            C0Q3K c0q3k = this.r;
            if (c0q3k != null) {
                c0q3k.LIZJ();
            }
        }
        if (StringsKt__StringsKt.contains$default((CharSequence) sei, (CharSequence) "audio_subtitle", false, 2, (Object) null)) {
            LiveSeiUtil liveSeiUtil = LiveSeiUtil.INSTANCE;
            if (!liveSeiUtil.checkSeiValid(sei) || (LIVE_AUDIO_SUBTITLE_SEI_CHECK.INSTANCE.getValue().booleanValue() && !C0Q99.LIZLLL(sei))) {
                TalkRoomBusinessFullLinkMonitor.LIZ.getClass();
                TalkRoomBusinessFullLinkMonitor.LJFF(sei);
                return;
            }
            try {
                String string2 = JSONObjectProtectorUtils.getString(liveSeiUtil.getRawSeiJsonObject(sei), "audio_subtitle");
                if (string2 == null || (string = JSONObjectProtectorUtils.getString(new JSONObject(string2), "subtitles")) == null) {
                    return;
                }
                ArrayList arrayList = new ArrayList();
                C0Q8P c0q8p = this.d;
                if (c0q8p == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("configInnerProvider");
                    c0q8p = null;
                }
                List<C0CI6> value = c0q8p.LIZ().LJ.getValue();
                if (value != null) {
                    Iterator<T> it = value.iterator();
                    while (it.hasNext()) {
                        arrayList.add(((C0CI6) it.next()).LIZ);
                    }
                }
                List listLJ = C0Q99.LJ(string, arrayList);
                if (!((ArrayList) listLJ).isEmpty() && !C0Q93.LIZ(listLJ, this.q)) {
                    Iterator it2 = ((ArrayList) listLJ).iterator();
                    while (it2.hasNext()) {
                        C666310Py6 c666310Py6 = (C666310Py6) it2.next();
                        if (c666310Py6.LIZ == null) {
                            C0Q80 c0q80 = this.c;
                            if (c0q80 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("configOuterProvider");
                                c0q80 = null;
                            }
                            c666310Py6.LIZ = c0q80.getRoom().getOwner();
                        }
                    }
                    C0Q93.LIZIZ(listLJ);
                    if (!this.q) {
                        return;
                    }
                    JsonObject jsonObjectLJIIIIZZ = C666200Pxv.LJIIIIZZ(listLJ);
                    jsonObjectLJIIIIZZ.addProperty("type", Integer.valueOf(SubtitleEventType.CONTENT.ordinal()));
                    C0Q3K c0q3k2 = this.r;
                    if (c0q3k2 == null) {
                        return;
                    }
                    c0q3k2.LJ(jsonObjectLJIIIIZZ);
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.l.liv1.fee91.fee36.MultiLinkRadioFeedView", "usub2sei", "java/lang/Exception", ProfileManager.VERSION);
                TalkRoomBusinessFullLinkMonitor.LIZ.getClass();
                TalkRoomBusinessFullLinkMonitor.LJFF(sei);
            }
        }
    }

    @Override // X.InterfaceC669510Q7u
    public final void LJLIIL(Object obj, String syncKey) {
        Intrinsics.checkNotNullParameter(syncKey, "syncKey");
    }

    public final void LJIILJJIL(int i, View view) {
        int iLJIIIZ = (int) (UtilityKotlinExtentionsKt.LJIIIZ(i) * (view.getWidth() / C1621630sBy.LJJI()));
        LayoutParamExtensionsKt.LJIILL(LIZLLL(R.id._08__res_0x7f0ab104), iLJIIIZ);
        LayoutParamExtensionsKt.LJIIJ(LIZLLL(R.id._08__res_0x7f0ab104), iLJIIIZ);
        int i2 = (int) (iLJIIIZ * 1.5f);
        LayoutParamExtensionsKt.LJIILL(LIZLLL(R.id.vbz), i2);
        LayoutParamExtensionsKt.LJIIJ(LIZLLL(R.id.vbz), i2);
        LayoutParamExtensionsKt.LJIILL(LIZLLL(R.id.y_5), i2);
        LayoutParamExtensionsKt.LJIIJ(LIZLLL(R.id.y_5), i2);
        LayoutParamExtensionsKt.LJIIJ(LIZLLL(R.id.amf), i2);
    }

    /* JADX WARN: Removed duplicated region for block: B:117:0x025e  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x0261  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0090  */
    @Override // X.InterfaceC669510Q7u
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJL(X.C0Q80 r12, X.C0Q8P r13) {
        /*
            Method dump skipped, instructions count: 658
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0Q7Q.LJL(X.0Q80, X.0Q8P):void");
    }

    @Override // X.C0Q2G
    public final void updateViewInLiveBg(String str, JsonObject jsonObject, C0C3W c0c3w) {
        C0Q3Q.LIZ(str, jsonObject, (C645510PDm) c0c3w);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v7, types: [X.0Q7S] */
    public C0Q7Q(Context context, int i, int i2) throws Throwable {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = i2;
        this.b = new LinkedHashMap();
        this.e = new CompositeDisposable();
        this.f = new HSImageView(context);
        this.g = new HSImageView(context);
        this.k = C668970Q5s.LIZLLL();
        this.u = new OnMessageListener() { // from class: X.0Q7S
            @Override // com.ss.ugc.live.sdk.message.interfaces.OnMessageListener
            public final void onMessage(IMessage iMessage) {
                boolean z;
                if (iMessage instanceof ILinkmicPlaymodeMessage) {
                    C0Q7Q c0q7q = this.a;
                    ILinkmicPlaymodeMessage iLinkmicPlaymodeMessage = (ILinkmicPlaymodeMessage) iMessage;
                    C0Q80 c0q80 = c0q7q.c;
                    if (c0q80 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("configOuterProvider");
                        c0q80 = null;
                    }
                    c0q80.a8(c0q7q.hashCode(), "MultiLinkRadioFeedView", "consumeLinkmicPlaymodeMessage", false);
                    if (StringsKt__StringsJVMKt.equals$default(iLinkmicPlaymodeMessage.getWrdsSubKeyFlex(), "SubtitleStatusSubSyncKey", false, 2, null)) {
                        if (iLinkmicPlaymodeMessage.getLinkmicSubtitleSettingStatus() != null && !c0q7q.s) {
                            c0q7q.s = true;
                        }
                        if (iLinkmicPlaymodeMessage.getLinkmicSubtitleSettingStatus() != null) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (z != c0q7q.f2008t) {
                            c0q7q.f2008t = z;
                            if (z) {
                                c0q7q.q = true;
                                C0Q3K c0q3k = c0q7q.r;
                                if (c0q3k != null) {
                                    c0q3k.LIZJ();
                                    return;
                                }
                                return;
                            }
                            c0q7q.q = false;
                            C0Q3K c0q3k2 = c0q7q.r;
                            if (c0q3k2 == null) {
                                return;
                            }
                            c0q3k2.LIZLLL();
                        }
                    }
                }
            }
        };
        C0C3V.LIZ.LIZ(hashCode(), i);
        VerticalNitaInflate.LIZ(R.layout.__res_0x7f0d428a, context, this, "CommonMultiLinkFeedView_container", true);
    }
}
