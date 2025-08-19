package com.bytedance.android.livesdk.interactivity.medialink.intercomment;

import X.C05F3;
import X.C0BVD;
import X.C1627510sLS;
import X.C1684106bs;
import X.C17GR;
import X.C17GW;
import X.C17GX;
import X.C17IR;
import X.C17J8;
import X.C17JI;
import X.C17JZ;
import X.C17LI;
import X.C183P;
import X.C183Q;
import X.C21051717Jo;
import X.C2359291HGy;
import X.C289910BHu;
import X.C306510Bt8;
import X.C951570alE;
import X.InterfaceC1162204Zt;
import X.InterfaceC1616790s4A;
import X.InterfaceC1702306eo;
import X.InterfaceC1702506eq;
import X.InterfaceC306520Bt9;
import Y.ACListenerS563S0100000_43;
import Y.AConsumerS130S0100000_43;
import Y.AObjectS180S0100000_43;
import android.content.Context;
import android.content.DialogInterface;
import android.text.TextUtils;
import android.view.ViewGroup;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.tetris.widgets.LiveWidget;
import com.bytedance.android.live.core.utils.ImageLoader;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.live.liveinteract.multianchor.model.AnchorLinkUser;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.interactivity.medialink.intercomment.MediaInteractCommentDataContext;
import com.bytedance.android.livesdk.interactivity.medialink.intercomment.MediaInteractCommentWidget;
import com.bytedance.android.livesdk.schema.interfaces.IBaseLiveActionHandler;
import com.bytedance.android.livesdk.schema.interfaces.ILiveActionHandler;
import com.bytedance.android.livesdk.sharedpref.LivePluginProperties;
import com.bytedance.android.livesdk.sharedpref.PluginProperty;
import com.bytedance.android.livesdk.widget.LiveDialog;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.ss.android.ugc.aweme.R;
import io.reactivex.Observable;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.subjects.PublishSubject;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Pair;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS874S0100000_43;
import kotlin.jvm.internal.ALambdaS927S0100000_43;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes39.dex */
public final class MediaInteractCommentWidget extends LiveWidget implements C17LI {
    public final int a;
    public final ViewGroup b;
    public final Function0<ViewGroup> c;
    public MediaInteractCommentDataContext d;
    public final CompositeDisposable e;
    public final RoomContext f;
    public final boolean g;
    public C17JI h;
    public int i;
    public final C17IR j;
    public long k;
    public boolean l;

    /* renamed from: m, reason: collision with root package name */
    public int f6633m;
    public final C17JZ n;
    public final AObjectS180S0100000_43 o;

    public MediaInteractCommentWidget() {
        throw null;
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    public final ViewGroup Ig() {
        ViewGroup viewGroup = this.b;
        if (viewGroup == null) {
            Function0<ViewGroup> function0 = this.c;
            if (function0 != null) {
                return function0.invoke();
            }
            return null;
        }
        return viewGroup;
    }

    public final MediaInteractCommentView Jg() {
        ViewGroup viewGroupIg = Ig();
        if (viewGroupIg != null) {
            return (MediaInteractCommentView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroupIg, R.id.l07);
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.C17LI
    public final boolean g0() {
        MutableLiveData mutableLiveData;
        Integer num;
        MediaInteractCommentDataContext mediaInteractCommentDataContext = this.d;
        if (mediaInteractCommentDataContext != null && (mutableLiveData = mediaInteractCommentDataContext.h) != null && (num = (Integer) mutableLiveData.getValue()) != null && num.intValue() == 4) {
            return true;
        }
        return false;
    }

    public final void th() {
        String str = C17GW.LIZ.getValue().LJIIIZ;
        if (str != null && !TextUtils.isEmpty(str)) {
            ((IBaseLiveActionHandler) ServiceManager.LJIIJ(ILiveActionHandler.class)).handle(this.context, str);
        }
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onDestroy() {
        MutableLiveData mutableLiveData;
        super.onDestroy();
        ViewGroup viewGroupIg = Ig();
        if (viewGroupIg != null) {
            viewGroupIg.setVisibility(8);
        }
        this.e.dispose();
        MediaInteractCommentDataContext mediaInteractCommentDataContext = this.d;
        if (mediaInteractCommentDataContext != null && (mutableLiveData = mediaInteractCommentDataContext.h) != null) {
            mutableLiveData.removeObserver(this.o);
        }
        C17JI c17ji = this.h;
        if (c17ji != null) {
            c17ji.LIZLLL(this.n);
        }
        if (!this.g) {
            C2359291HGy.LIZLLL().removeSendLogFilter(Reflection.getOrCreateKotlinClass(C17J8.class));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.C17LI
    public final void x6() {
        MutableLiveData mutableLiveData;
        MediaInteractCommentView mediaInteractCommentViewJg;
        MediaInteractCommentDataContext mediaInteractCommentDataContext = this.d;
        if (mediaInteractCommentDataContext != null && (mutableLiveData = mediaInteractCommentDataContext.h) != null) {
            Integer num = (Integer) mutableLiveData.getValue();
            int i = R.drawable.__res_0x7f086d65;
            if (num != null) {
                if (num.intValue() == 4) {
                    MediaInteractCommentView mediaInteractCommentViewJg2 = Jg();
                    if (mediaInteractCommentViewJg2 != null) {
                        boolean z = !this.g;
                        HSImageView hSImageView = (HSImageView) mediaInteractCommentViewJg2.LIZ(R.id.qn2);
                        if (!z) {
                            i = R.drawable.__res_0x7f086d63;
                        }
                        ImageLoader.LIZIZ(hSImageView, i);
                    }
                } else if (num.intValue() == 0 && (mediaInteractCommentViewJg = Jg()) != null) {
                    boolean z2 = !this.g;
                    HSImageView hSImageView2 = (HSImageView) mediaInteractCommentViewJg.LIZ(R.id.qn2);
                    if (!z2) {
                        i = R.drawable.__res_0x7f086d60;
                    }
                    ImageLoader.LIZIZ(hSImageView2, i);
                }
            }
        }
        uh();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void Lg() {
        int iIntValue;
        int i;
        MutableLiveData mutableLiveData;
        Integer num;
        MediaInteractCommentDataContext mediaInteractCommentDataContext = this.d;
        if (mediaInteractCommentDataContext != null && (mutableLiveData = mediaInteractCommentDataContext.h) != null && (num = (Integer) mutableLiveData.getValue()) != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = 0;
        }
        if (!this.g) {
            if (iIntValue == 4) {
                ToastUtil.centerToast(R.string.__res_0x7f11a5f2);
            }
            this.j.getClass();
            C17IR.LIZIZ(iIntValue, false);
            return;
        }
        if (iIntValue == 0) {
            if (LivePluginProperties.LIVE_MEDIA_INTER_COMMENT_INVITE_DIALOG_ENABLE.LIZ().booleanValue()) {
                Context context = this.context;
                Intrinsics.checkNotNullExpressionValue(context, "context");
                GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(new MediaInteractCommentInviteDialog(context, new C17GX() { // from class: X.17J7
                    @Override // X.C17GX
                    public final void LIZ() {
                        this.LIZ.th();
                        this.LIZ.j.getClass();
                        C17IR.LIZLLL(true);
                    }

                    @Override // X.C17GX
                    public final void LIZIZ(boolean z) {
                        MediaInteractCommentWidget mediaInteractCommentWidget = this.LIZ;
                        if (mediaInteractCommentWidget.g) {
                            mediaInteractCommentWidget.j.getClass();
                            C17IR.LJ(true, z);
                        }
                        PluginProperty<Boolean> pluginProperty = LivePluginProperties.LIVE_MEDIA_INTER_COMMENT_INVITE_DIALOG_ENABLE;
                        Boolean boolValueOf = Boolean.valueOf(!z);
                        pluginProperty.getClass();
                        C289910BHu.LJ(pluginProperty, boolValueOf);
                        MediaInteractCommentDataContext mediaInteractCommentDataContext2 = this.LIZ.d;
                        if (mediaInteractCommentDataContext2 != null) {
                            mediaInteractCommentDataContext2.Zk1();
                        }
                    }
                }));
            } else {
                if (this.g) {
                    this.j.getClass();
                    C17IR.LJ(false, false);
                }
                MediaInteractCommentDataContext mediaInteractCommentDataContext2 = this.d;
                if (mediaInteractCommentDataContext2 != null) {
                    mediaInteractCommentDataContext2.Zk1();
                }
            }
            MediaInteractCommentView mediaInteractCommentViewJg = Jg();
            if (mediaInteractCommentViewJg != null) {
                mediaInteractCommentViewJg.LIZ(R.id.qnw).setVisibility(8);
            }
            PluginProperty<Integer> pluginProperty = LivePluginProperties.LIVE_MEDIA_INTER_COMMENT_INTRO_DOT_SHOW;
            pluginProperty.getClass();
            C289910BHu.LJ(pluginProperty, 2);
        } else if (iIntValue == 1) {
            ToastUtil.centerToast(R.string.__res_0x7f11a5f3);
        } else if (iIntValue == 4) {
            C0BVD c0bvdLIZ = C0BVD.LIZ();
            Context context2 = getContext();
            c0bvdLIZ.getClass();
            LiveDialog.Builder builder = new LiveDialog.Builder(context2, 4);
            builder.LJI(R.string.__res_0x7f11a5f7);
            if (this.i >= 3 || (System.currentTimeMillis() > this.k && System.currentTimeMillis() - this.k <= 30000)) {
                i = R.string.__res_0x7f11a5f6;
            } else {
                i = R.string.__res_0x7f11a5f5;
            }
            builder.LJFF(i);
            builder.LIZIZ(0, R.string.__res_0x7f11a812, new ACListenerS563S0100000_43(this, 1));
            builder.LIZIZ(1, R.string.__res_0x7f11921e, new DialogInterface.OnClickListener() { // from class: X.17Ku
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i2) {
                    dialogInterface.dismiss();
                }
            });
            builder.LJII();
        }
        if (this.g) {
            this.j.getClass();
            C17IR.LIZIZ(iIntValue, true);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void uh() {
        boolean z;
        boolean z2;
        MutableLiveData<Boolean> mutableLiveData;
        MediaInteractCommentDataContext mediaInteractCommentDataContext;
        MutableLiveData mutableLiveData2;
        Integer num;
        C17JI c17ji;
        List<AnchorLinkUser> onlineUserList;
        C17JI c17ji2;
        List<AnchorLinkUser> onlineUserList2;
        MediaInteractCommentDataContext mediaInteractCommentDataContext2;
        MutableLiveData mutableLiveData3;
        Integer num2;
        boolean z3 = true;
        if (this.g && ((Kg(this.a) || ((mediaInteractCommentDataContext2 = this.d) != null && (mutableLiveData3 = mediaInteractCommentDataContext2.h) != null && (num2 = (Integer) mutableLiveData3.getValue()) != null && num2.intValue() == 4)) && (((c17ji2 = this.h) == null || (onlineUserList2 = c17ji2.getOnlineUserList()) == null || onlineUserList2.size() <= 2) && !C1684106bs.LIZ()))) {
            z = true;
        } else {
            z = false;
        }
        if (!this.g && Kg(this.a) && (mediaInteractCommentDataContext = this.d) != null && (mutableLiveData2 = mediaInteractCommentDataContext.h) != null && (num = (Integer) mutableLiveData2.getValue()) != null && num.intValue() == 4 && (((c17ji = this.h) == null || (onlineUserList = c17ji.getOnlineUserList()) == null || onlineUserList.size() <= 2) && Intrinsics.areEqual(C17GW.LIZ.getValue().LJIIIIZZ, Boolean.TRUE) && !C1684106bs.LIZ())) {
            z2 = true;
        } else {
            z2 = false;
        }
        ViewGroup viewGroupIg = Ig();
        if (z) {
            if (!this.l && this.f6633m != 0) {
                this.l = true;
                this.j.LIZJ(true);
            }
            if (viewGroupIg != null && viewGroupIg.getVisibility() != 0) {
                viewGroupIg.setVisibility(0);
            }
        } else if (z2) {
            if (viewGroupIg != null) {
                this.j.LIZJ(false);
                if (viewGroupIg.getVisibility() != 0) {
                    viewGroupIg.setVisibility(0);
                }
            }
        } else if (viewGroupIg != null) {
            viewGroupIg.setVisibility(8);
        }
        MediaInteractCommentDataContext mediaInteractCommentDataContext3 = this.d;
        if (mediaInteractCommentDataContext3 != null && (mutableLiveData = mediaInteractCommentDataContext3.j) != null) {
            if (!z && !z2) {
                z3 = false;
            }
            mutableLiveData.setValue(Boolean.valueOf(z3));
        }
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onCreate() {
        InterfaceC1162204Zt<Integer> cleanMode;
        Observable<Integer> observableOnValueChanged;
        Disposable disposableSubscribe;
        int iIntValue;
        InterfaceC1616790s4A interfaceC1616790s4A;
        PublishSubject publishSubjectOnEvent;
        Disposable disposableSubscribe2;
        MutableLiveData mutableLiveData;
        C17JI linkUserCenter;
        super.onCreate();
        Pair pairLIZ = C183P.LIZ(new ALambdaS874S0100000_43(this, 90));
        this.d = (MediaInteractCommentDataContext) pairLIZ.getFirst();
        C183Q.LIZ("MediaInteractCommentDataContext", (C1627510sLS) pairLIZ.getFirst());
        MediaInteractCommentDataContext mediaInteractCommentDataContext = (MediaInteractCommentDataContext) pairLIZ.getFirst();
        C951570alE c951570alE = mediaInteractCommentDataContext.b;
        KProperty<?>[] kPropertyArr = MediaInteractCommentDataContext.q;
        ((InterfaceC1702506eq) c951570alE.LIZ(mediaInteractCommentDataContext, kPropertyArr[0])).LIZLLL(this);
        this.e.add((Disposable) pairLIZ.getSecond());
        if (this.a == 17) {
            InterfaceC306520Bt9.Y2.getClass();
            InterfaceC306520Bt9 interfaceC306520Bt9LIZ = C306510Bt8.LIZ();
            if (interfaceC306520Bt9LIZ != null) {
                linkUserCenter = interfaceC306520Bt9LIZ.getLinkUserCenter();
            } else {
                linkUserCenter = null;
            }
            this.h = linkUserCenter;
            if (linkUserCenter != null) {
                linkUserCenter.LJ(this.n);
            }
        }
        MediaInteractCommentDataContext mediaInteractCommentDataContext2 = this.d;
        if (mediaInteractCommentDataContext2 != null && (mutableLiveData = mediaInteractCommentDataContext2.h) != null) {
            mutableLiveData.observeForever(this.o);
        }
        uh();
        MediaInteractCommentDataContext mediaInteractCommentDataContext3 = this.d;
        if (mediaInteractCommentDataContext3 != null && (interfaceC1616790s4A = (InterfaceC1616790s4A) mediaInteractCommentDataContext3.i.LIZ(mediaInteractCommentDataContext3, kPropertyArr[1])) != null && (publishSubjectOnEvent = interfaceC1616790s4A.onEvent()) != null && (disposableSubscribe2 = publishSubjectOnEvent.subscribe(new AConsumerS130S0100000_43(this, 211))) != null) {
            this.e.add(disposableSubscribe2);
        }
        ViewGroup viewGroupIg = Ig();
        if (viewGroupIg != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewGroupIg, C05F3.LIZ(500L, new ALambdaS927S0100000_43(this, 380)));
        }
        C17GR value = C17GW.LIZ.getValue();
        Boolean bool = value.LJII;
        Boolean bool2 = Boolean.TRUE;
        if (Intrinsics.areEqual(bool, bool2)) {
            Integer num = value.LJIIJ;
            if (num != null) {
                iIntValue = num.intValue();
            } else {
                iIntValue = 1;
            }
            if (iIntValue > LivePluginProperties.LIVE_MEDIA_INTER_COMMENT_INTRO_VERSION.LIZ().intValue()) {
                PluginProperty<Boolean> pluginProperty = LivePluginProperties.LIVE_MEDIA_INTER_COMMENT_INVITE_DIALOG_ENABLE;
                if (!pluginProperty.LIZ().booleanValue()) {
                    C289910BHu.LJ(pluginProperty, bool2);
                }
                PluginProperty<Integer> pluginProperty2 = LivePluginProperties.LIVE_MEDIA_INTER_COMMENT_INTRO_VERSION;
                int i = value.LJIIJ;
                if (i == null) {
                    i = 1;
                }
                pluginProperty2.getClass();
                C289910BHu.LJ(pluginProperty2, i);
            }
        }
        RoomContext roomContext = this.f;
        if (roomContext != null && (cleanMode = roomContext.getCleanMode()) != null && (observableOnValueChanged = cleanMode.onValueChanged()) != null && (disposableSubscribe = observableOnValueChanged.subscribe(new AConsumerS130S0100000_43((Function1) new ALambdaS927S0100000_43(this, 381), 212))) != null) {
            RxUtilKt.LIZIZ(disposableSubscribe, this.e);
        }
        if (!this.g) {
            C2359291HGy.LIZLLL().addSendLogFilter(Reflection.getOrCreateKotlinClass(C17J8.class), C17J8.a);
        }
    }

    public final boolean Kg(int i) {
        RoomContext roomContext;
        InterfaceC1162204Zt<Room> room;
        Room value;
        Map<String, String> map;
        if (i == 17 && (roomContext = this.f) != null && (room = roomContext.getRoom()) != null && (value = room.getValue()) != null && (map = value.anchorAbMap) != null && map.containsKey("chat_intercommunicate_multi_anchor")) {
            return Intrinsics.areEqual(map.get("chat_intercommunicate_multi_anchor"), "2");
        }
        return false;
    }

    /* JADX WARN: Type inference failed for: r0v7, types: [X.17JZ] */
    public MediaInteractCommentWidget(Function0 function0) {
        boolean zBooleanValue;
        InterfaceC1702306eo<Boolean> interfaceC1702306eoIsAnchor;
        this.a = 17;
        this.b = null;
        this.c = function0;
        this.e = new CompositeDisposable();
        C1627510sLS c1627510sLSLJFF = C183P.LJFF(RoomContext.class);
        RoomContext roomContext = (RoomContext) (c1627510sLSLJFF instanceof RoomContext ? c1627510sLSLJFF : null);
        this.f = roomContext;
        if (roomContext != null && (interfaceC1702306eoIsAnchor = roomContext.isAnchor()) != null) {
            zBooleanValue = interfaceC1702306eoIsAnchor.getValue().booleanValue();
        } else {
            zBooleanValue = false;
        }
        this.g = zBooleanValue;
        this.j = new C17IR();
        this.n = new C21051717Jo() { // from class: X.17JZ
            @Override // X.C21051717Jo, X.C17JX
            public final void LIZJ(int i, List<AnchorLinkUser> list) {
                int size;
                if (list == null || ((CopyOnWriteArrayList) list).size() != this.a.f6633m) {
                    MediaInteractCommentWidget mediaInteractCommentWidget = this.a;
                    if (list != null) {
                        size = ((CopyOnWriteArrayList) list).size();
                    } else {
                        size = 0;
                    }
                    mediaInteractCommentWidget.f6633m = size;
                    this.a.l = false;
                }
                this.a.uh();
            }
        };
        this.o = new AObjectS180S0100000_43(this, (MediatorLiveData<Integer>) 28);
    }
}
