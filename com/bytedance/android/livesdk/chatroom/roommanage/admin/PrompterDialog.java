package com.bytedance.android.livesdk.chatroom.roommanage.admin;

import X.C04YG;
import X.C066Z;
import X.C07IW;
import X.C07IZ;
import X.C0XF0;
import X.C1621630sBy;
import X.C1627510sLS;
import X.C1713006gX;
import X.C183P;
import X.C1880707Ic;
import X.C1880807Id;
import X.C1881007If;
import X.C2359291HGy;
import X.C274780Aj3;
import X.C849740XEz;
import X.InterfaceC1162204Zt;
import X.InterfaceC1461790o2A;
import X.InterfaceC1606690rns;
import Y.ACListenerS17S0200000_3;
import Y.AConsumerS269S0200000_3;
import Y.AConsumerS91S0100000_3;
import android.app.Dialog;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.annie.api.AnnieHelper;
import com.bytedance.android.live.base.exception.ApiException;
import com.bytedance.android.live.base.exception.ApiServerException;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.browser.IBaseBrowserService;
import com.bytedance.android.live.browser.IBrowserService;
import com.bytedance.android.live.browser.webview.fragment.BaseWebDialogFragment;
import com.bytedance.android.live.browser.webview.fragment.IWebDialogBuilder;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.TimeUtils;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.liveinteract.api.utils.RxErrorConsumer;
import com.bytedance.android.live.network.LiveClient;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.LiveDialogFragment;
import com.bytedance.android.livesdk.admin.api.AdminApi2;
import com.bytedance.android.livesdk.admin.prompt.PrompterDataContext;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.chatroom.ui.SimpleInputDialogFragment;
import com.bytedance.android.livesdk.log.ILiveLogger;
import com.bytedance.android.livesdk.utils.SettingKeyUtils;
import com.bytedance.android.livesdkapi.arch.CommonRoomContext;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.lifecycle.ILiveLifecycle;
import com.bytedance.android.livesdkapi.lifecycle.ILiveLifecycleObserver;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes34.dex */
public final class PrompterDialog extends LiveDialogFragment implements InterfaceC1606690rns, ILiveLifecycleObserver {
    public static final C1881007If Companion = new Object() { // from class: X.07If
    };
    public Disposable delayFetchDisposable;
    public View emptyView;
    public SimpleInputDialogFragment inputDialog;
    public int inputLimit;
    public C849740XEz multiTypeAdapter;
    public int promptDisplayDuration;
    public RecyclerView recyclerView;
    public View recyclerViewFg;
    public final Long roomId;
    public final CompositeDisposable disposables = new CompositeDisposable();
    public List<C07IZ> prompts = new ArrayList();

    @Override // X.InterfaceC1606690rns
    public void onDismiss(String str) {
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onDetach() {
        super.onDetach();
        this.disposables.clear();
        ((ILiveLifecycle) ServiceManager.LJIIJ(ILiveLifecycle.class)).removeObserver(this);
    }

    public final void updateHintText() {
        TextView textView;
        View view = getView();
        if (view != null && (textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._1___res_0x7f0ab79d)) != null) {
            textView.setText(C1621630sBy.LJJIIJ(R.string.__res_0x7f11b10a, Integer.valueOf(this.promptDisplayDuration)));
        }
    }

    public PrompterDialog() {
        InterfaceC1162204Zt<Room> room;
        Room value;
        C1627510sLS c1627510sLSLJFF = C183P.LJFF(RoomContext.class);
        Long lValueOf = null;
        CommonRoomContext commonRoomContext = (CommonRoomContext) (c1627510sLSLJFF instanceof RoomContext ? c1627510sLSLJFF : null);
        if (commonRoomContext != null && (room = commonRoomContext.getRoom()) != null && (value = room.getValue()) != null) {
            lValueOf = Long.valueOf(value.getId());
        }
        this.roomId = lValueOf;
        this.promptDisplayDuration = 10;
        this.inputLimit = 50;
        setNoTitleAndCancelOutside(true);
    }

    public final void updateFullListFromServer() {
        if (this.roomId == null) {
            ALogger.e("PromptDialog", "input confirm, room id is null");
            return;
        }
        C1713006gX.LIZLLL().getClass();
        Disposable disposableSubscribe = ((AdminApi2) LiveClient.get().getService(AdminApi2.class)).fetchPrompts(this.roomId.longValue()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS91S0100000_3(this, 214), new RxErrorConsumer() { // from class: X.07Ie
            @Override // com.bytedance.android.live.liveinteract.api.utils.RxErrorConsumer, io.reactivex.functions.Consumer
            public final /* bridge */ /* synthetic */ void accept(Throwable th) {
                accept(th);
            }

            @Override // com.bytedance.android.live.liveinteract.api.utils.RxErrorConsumer
            /* renamed from: accept, reason: avoid collision after fix types in other method */
            public final void accept2(Throwable th) {
                super.accept(th);
                this.a.updateList(new ArrayList(), System.currentTimeMillis());
            }
        });
        if (disposableSubscribe != null) {
            this.disposables.add(disposableSubscribe);
        }
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onAttach(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        super.onAttach(context);
        ((ILiveLifecycle) ServiceManager.LJIIJ(ILiveLifecycle.class)).addObserver(this);
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setStyle(1, R.style.__res_0x7f120bc2);
        setBottomSheetSlideProcessor(new InterfaceC1461790o2A() { // from class: X.07Ig
            @Override // X.InterfaceC1461790o2A
            public final boolean LIZ(int i) {
                return false;
            }

            @Override // X.InterfaceC1461790o2A
            public final boolean LIZIZ() {
                return true;
            }
        });
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle bundle) {
        Window window;
        super.onActivityCreated(bundle);
        Dialog dialog = getDialog();
        if (dialog != null && (window = dialog.getWindow()) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setNavigationBarColor(window, 0);
            int iLIZJ = C1621630sBy.LIZJ(270.0f);
            window.setGravity(80);
            window.setLayout(-1, iLIZJ);
        }
    }

    public final void traceSendPromptException(int i) {
        String strRelease;
        InterfaceC1162204Zt<User> user;
        User value = null;
        RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3);
        if (roomContextLIZLLL != null && (user = roomContextLIZLLL.getUser()) != null) {
            value = user.getValue();
        }
        ILiveLogger iLiveLoggerLIZLLL = C2359291HGy.LIZLLL();
        PrompterDataContext.f.getClass();
        Map<String, String> mapLIZIZ = C066Z.LIZIZ(value);
        if (i != 4002140) {
            if (i != 4002143) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("unknown_");
                sb.append(i);
                strRelease = StringBuilderCache.release(sb);
            } else {
                strRelease = "break_rule";
            }
        } else {
            strRelease = "frequency_limit";
        }
        mapLIZIZ.put("fail_reason", strRelease);
        iLiveLoggerLIZLLL.sendLogAsync("livesdk_prompter_send_message_fail", mapLIZIZ, Room.class, C274780Aj3.class);
    }

    @Override // X.InterfaceC1606690rns
    public void onConfirm(String str) {
        User value;
        InterfaceC1162204Zt<User> user;
        RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3);
        if (roomContextLIZLLL != null && (user = roomContextLIZLLL.getUser()) != null) {
            value = user.getValue();
        } else {
            value = null;
        }
        if (str != null && str.length() != 0 && this.roomId != null && value != null) {
            C1713006gX.LIZLLL().getClass();
            Disposable disposableSubscribe = ((AdminApi2) LiveClient.get().getService(AdminApi2.class)).postPrompt(this.roomId.longValue(), str).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS269S0200000_3(value, this, 4), new C07IW() { // from class: X.07IX
                @Override // X.C07IW, io.reactivex.functions.Consumer
                public final /* bridge */ /* synthetic */ void accept(Throwable th) {
                    accept(th);
                }

                @Override // X.C07IW
                /* renamed from: LIZ */
                public final void accept(Throwable th) {
                    int errorCode;
                    ApiException apiException;
                    super.accept(th);
                    if ((th instanceof ApiServerException) && (apiException = (ApiException) th) != null) {
                        errorCode = apiException.getErrorCode();
                    } else {
                        errorCode = 0;
                    }
                    this.b.traceSendPromptException(errorCode);
                }
            });
            if (disposableSubscribe != null) {
                this.disposables.add(disposableSubscribe);
            }
            SimpleInputDialogFragment simpleInputDialogFragment = this.inputDialog;
            if (simpleInputDialogFragment != null) {
                simpleInputDialogFragment.hideSoftKeyBoard();
            }
            this.inputDialog = null;
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("input confirm pre-check failed, input: ");
        sb.append(str);
        sb.append(", roomId: ");
        sb.append(this.roomId);
        sb.append(", user: ");
        sb.append(value);
        ALogger.w("PromptDialog", StringBuilderCache.release(sb));
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, com.bytedance.android.livesdk.widget.LiveBottomSheetDialogFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.wpe);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.recyclerView = (RecyclerView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.zbr);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.recyclerViewFg = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._21p_res_0x7f0abc69);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.emptyView = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        C849740XEz c849740XEz = new C849740XEz();
        c849740XEz.LLLLJI(C1880707Ic.class, new C0XF0<C1880707Ic, C1880807Id>() { // from class: X.07Ia
            @Override // X.C0XF0
            public final RecyclerView.ViewHolder LIZLLL(LayoutInflater inflater, ViewGroup parent) throws Throwable {
                Intrinsics.checkNotNullParameter(inflater, "inflater");
                Intrinsics.checkNotNullParameter(parent, "parent");
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d3d17, parent, false);
                Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                return new C1880807Id(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
            }

            @Override // X.C0XF0
            public final void LIZIZ(RecyclerView.ViewHolder viewHolder, C1880707Ic c1880707Ic) {
                int i;
                C1880807Id holder = (C1880807Id) viewHolder;
                C1880707Ic item = c1880707Ic;
                Intrinsics.checkNotNullParameter(holder, "holder");
                Intrinsics.checkNotNullParameter(item, "item");
                if (item.LIZIZ) {
                    i = R.color.__res_0x7f0623b9;
                } else {
                    i = R.color.__res_0x7f0623b2;
                }
                int iLJ = C1621630sBy.LJ(i);
                holder.a.setTextColor(iLJ);
                holder.c.setTextColor(iLJ);
                holder.a.setText(TimeUtils.formatLiveDuration((int) (((item.LIZ.LIZIZ() * 1000) + Calendar.getInstance().getTimeZone().getRawOffset()) % 86400000)));
                UtilityKotlinExtentionsKt.LJJIFFI(holder.b, item.LIZIZ);
                holder.c.setText(item.LIZ.LIZ());
            }
        });
        c849740XEz.a = this.prompts;
        this.multiTypeAdapter = c849740XEz;
        RecyclerView recyclerView = this.recyclerView;
        C849740XEz c849740XEz2 = null;
        if (recyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("recyclerView");
            recyclerView = null;
        }
        C849740XEz c849740XEz3 = this.multiTypeAdapter;
        if (c849740XEz3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("multiTypeAdapter");
        } else {
            c849740XEz2 = c849740XEz3;
        }
        recyclerView.setAdapter(c849740XEz2);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.nd1), new View.OnClickListener() { // from class: X.06Qm
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                ViewEventTracker.onViewClick(view2);
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    LIZ(this, view2);
                } else {
                    OperateMonitor.onClick(view2, ViewOnClickListenerC1647706Qm.class.getName());
                    LIZ(this, view2);
                }
            }

            public static void LIZ(ViewOnClickListenerC1647706Qm viewOnClickListenerC1647706Qm, View view2) {
                viewOnClickListenerC1647706Qm.getClass();
                int iRoundToInt = MathKt__MathJVMKt.roundToInt(r2.widthPixels / view2.getContext().getResources().getDisplayMetrics().density);
                PrompterDataContext.f.getClass();
                String strLIZJ = C066Z.LIZJ();
                Object value = SettingKeyUtils.LJ.getValue();
                Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
                if (!((Boolean) value).booleanValue()) {
                    IWebDialogBuilder background = ((IBrowserService) ServiceManager.LJIIJ(IBrowserService.class)).buildWebDialog(strLIZJ).setWidth(iRoundToInt).setHeight(270).setGravity(80).setLandScapeCustomGravity(true).setLandScapeCustomHeight(true).setBackground(0);
                    background.setRadius(8, 8, 0, 0);
                    BaseWebDialogFragment baseWebDialogFragmentBuild = background.setShowDim(false).build();
                    C13472058x c13472058x = LiveDialogFragment.Companion;
                    FragmentActivity fragmentActivityLIZIZ = C1295704vQ.LIZIZ(view2.getContext());
                    c13472058x.getClass();
                    C13472058x.LIZ(fragmentActivityLIZIZ, baseWebDialogFragmentBuild);
                } else {
                    IBaseBrowserService iBaseBrowserService = (IBaseBrowserService) ServiceManager.LJIIJ(IBrowserService.class);
                    Context context = view2.getContext();
                    Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                    Uri uriBuild = AnnieHelper.createH5SchemeBuilderByUrl(strLIZJ).appendQueryParameter("width", String.valueOf(iRoundToInt)).appendQueryParameter("height", "270").appendQueryParameter("gravity", "bottom").appendQueryParameter("landscape_custom_gravity", ProfileManager.VERSION).appendQueryParameter("landscape_custom_height", ProfileManager.VERSION).appendQueryParameter("radius_top_left", "8").appendQueryParameter("radius_top_right", "8").appendQueryParameter("radius_bottom_right", "0").appendQueryParameter("radius_bottom_left", "0").appendQueryParameter("show_dim", "0").appendQueryParameter("type", "popup").build();
                    Intrinsics.checkNotNullExpressionValue(uriBuild, "build(...)");
                    iBaseBrowserService.showHybridDialog(context, uriBuild, null);
                }
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        C0XNL.LIZJ.LIZ(System.currentTimeMillis() + ",2," + viewOnClickListenerC1647706Qm.toString() + ',' + view2.getClass().getSimpleName() + ',' + v2.LIZ());
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.li.ch.roommanage.admin.PrompterDialog$onViewCreated$2", "com_bytedance_android_livesdk_chatroom_roommanage_admin_PrompterDialog$onViewCreated$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        });
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.ezr), new ACListenerS17S0200000_3(view, this, 27));
        updateHintText();
        updateFullListFromServer();
    }

    public final void updateList(List<C07IZ> list, long j) {
        boolean z;
        boolean z2 = !list.isEmpty();
        RecyclerView recyclerView = this.recyclerView;
        RecyclerView recyclerView2 = null;
        if (recyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("recyclerView");
            recyclerView = null;
        }
        UtilityKotlinExtentionsKt.LJJIFFI(recyclerView, z2);
        View view = this.recyclerViewFg;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("recyclerViewFg");
            view = null;
        }
        UtilityKotlinExtentionsKt.LJJIFFI(view, z2);
        View view2 = this.emptyView;
        if (view2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("emptyView");
            view2 = null;
        }
        UtilityKotlinExtentionsKt.LJJIFFI(view2, !z2);
        if (!z2) {
            return;
        }
        C849740XEz c849740XEz = this.multiTypeAdapter;
        if (c849740XEz == null) {
            Intrinsics.throwUninitializedPropertyAccessException("multiTypeAdapter");
            c849740XEz = null;
        }
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
        int i = 0;
        for (Object obj : list) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            C07IZ c07iz = (C07IZ) obj;
            if (i == CollectionsKt__CollectionsKt.getLastIndex(list) && j < (c07iz.LIZIZ() + c07iz.LIZJ()) * 1000) {
                z = true;
            } else {
                z = false;
            }
            arrayList.add(new C1880707Ic(c07iz, z));
            i = i2;
        }
        c849740XEz.setItems(arrayList);
        C849740XEz c849740XEz2 = this.multiTypeAdapter;
        if (c849740XEz2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("multiTypeAdapter");
            c849740XEz2 = null;
        }
        c849740XEz2.notifyDataSetChanged();
        RecyclerView recyclerView3 = this.recyclerView;
        if (recyclerView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("recyclerView");
        } else {
            recyclerView2 = recyclerView3;
        }
        recyclerView2.scrollToPosition(CollectionsKt__CollectionsKt.getLastIndex(list));
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(getLayoutInflater(), R.layout.__res_0x7f0d390b, viewGroup, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }

    @Override // com.bytedance.android.livesdkapi.lifecycle.ILiveLifecycleObserver
    public void onLifecycleEvent(ILiveLifecycleObserver.Event event, String roomId, Map<String, ? extends Object> map) {
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(roomId, "roomId");
        if (isShowing() && event == ILiveLifecycleObserver.Event.EndSession) {
            dismissAllowingStateLoss();
        }
    }
}
