package com.bytedance.android.live.broadcast.bgbroadcast.game.link.ui;

import X.C0BAU;
import X.C0XF0;
import X.C1295704vQ;
import X.C1456640ntr;
import X.C1621630sBy;
import X.C1752906my;
import X.C17I5;
import X.C17I8;
import X.C17IZ;
import X.C17K7;
import X.C17KB;
import X.C17KO;
import X.C17KU;
import X.C17KX;
import X.C17L3;
import X.C17NR;
import X.C20991116yQ;
import X.C21050217Iz;
import X.C21051717Jo;
import X.C21053017Kb;
import X.C21053317Ke;
import X.C21055317Ky;
import X.C2359291HGy;
import X.C849740XEz;
import X.C914510ZnS;
import X.InterfaceC1226204kD;
import X.InterfaceC1456630ntq;
import X.InterfaceC21056017Lf;
import X.InterfaceC914490ZnQ;
import Y.ACListenerS43S0100000_6;
import Y.ACListenerS55S0200000_43;
import Y.ACListenerS66S0100000_29;
import Y.ASListenerS31S0100000_43;
import Y.ATListenerS635S0100000_29;
import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.os.IBinder;
import android.text.Editable;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.text.style.ForegroundColorSpan;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.lifecycle.LiveData;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.anchorlink.network.model.AnchorApplyData;
import com.bytedance.android.live.anchorlink.usercenter.AnchorLinkUserCenter;
import com.bytedance.android.live.base.exception.ApiServerException;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.base.model.user.UserIdCompat;
import com.bytedance.android.live.broadcast.bgbroadcast.game.link.ui.PKRivalsSearchHistoryView;
import com.bytedance.android.live.broadcast.bgbroadcast.game.link.ui.PkTagsContainerView;
import com.bytedance.android.live.broadcast.bgbroadcast.game.link.ui.ScreenLiveSearchPkFragment;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.ImageLoader;
import com.bytedance.android.live.core.utils.InputMethodUtil;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.live.liveinteract.multianchor.model.AnchorLinkUser;
import com.bytedance.android.live.room.IRoomService;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.interact.model.LinkInviteResult;
import com.bytedance.android.livesdk.chatroom.interact.model.LinkedUserInfo;
import com.bytedance.android.livesdk.chatroom.interact.model.LinkerInfo;
import com.bytedance.android.livesdk.chatroom.interact.model.RivalExtraInfo;
import com.bytedance.android.livesdk.chatroom.model.interact.BattleRivalTag;
import com.bytedance.android.livesdk.chatroom.model.interact.RivalsSearchAnchorInfo;
import com.bytedance.android.livesdk.chatroom.ui.SSLinearLayoutManager;
import com.bytedance.android.livesdk.chatroom.utils.LiveImageUtils;
import com.bytedance.android.livesdk.message.linker.utils.ModelXCastToKt;
import com.bytedance.android.livesdk.message.model.LinkerMessage;
import com.bytedance.android.livesdkapi.depend.live.ILiveRoomService;
import com.bytedance.android.livesdkapi.depend.model.live.LinkerDetail;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.common.utility.Lists;
import com.bytedance.common.utility.StringUtils;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.ALambdaS837S0100000_6;
import kotlin.jvm.internal.ALambdaS927S0100000_43;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import t.TimonTransmit;

/* loaded from: classes39.dex */
public final class ScreenLiveSearchPkFragment extends C17KU implements C17KX, InterfaceC1226204kD, InterfaceC914490ZnQ {
    public static final /* synthetic */ int C = 0;
    public final C17L3 A;
    public final C17IZ B;
    public final DataCenter f;
    public final Lazy g;
    public PkItemExposeRecyclerView h;
    public EditText j;
    public ImageView k;
    public C849740XEz l;

    /* renamed from: m, reason: collision with root package name */
    public RecyclerView f5583m;
    public PKRivalsSearchHistoryView n;
    public View o;
    public View p;
    public C914510ZnS q;
    public boolean r;
    public Disposable s;

    /* renamed from: t, reason: collision with root package name */
    public final List<String> f5584t;
    public final LinkedList<Object> u;
    public View v;
    public View w;
    public View x;
    public final C20991116yQ y;
    public AnchorLinkUserCenter z;

    @Override // X.C17K3, X.C04YA, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/bytedance/android/live/broadcast/bgbroadcast/game/link/ui/ScreenLiveSearchPkFragment";
    }

    @Override // X.C17K3, X.C04YA, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "ScreenLiveSearchPkFragment";
    }

    @Override // X.C17K3
    public final String getTitle() {
        return "";
    }

    public final void CV() {
        RecyclerView recyclerView = this.f5583m;
        if (recyclerView != null) {
            recyclerView.setVisibility(8);
        }
    }

    @Override // X.C17K3
    public final ViewGroup xV() {
        return (ViewGroup) this.g.getValue();
    }

    @Override // X.InterfaceC1226204kD
    public final void y3() {
        T t2 = this.e;
        Intrinsics.checkNotNull(t2, "null cannot be cast to non-null type com.bytedance.android.live.broadcast.bgbroadcast.game.link.presenter.ScreenLiveLinkSearchPresenter");
        ((C17K7) t2).LJI();
    }

    @Override // X.C17KU
    public final void AV() {
        T t2 = this.e;
        Intrinsics.checkNotNull(t2, "null cannot be cast to non-null type com.bytedance.android.live.broadcast.bgbroadcast.game.link.presenter.ScreenLiveLinkSearchPresenter");
        ((C17K7) t2).LJIIL.postValue(Boolean.FALSE);
    }

    @Override // X.C04YA, androidx.fragment.app.Fragment
    public final void onDestroy() {
        super.onDestroy();
        this.e.LIZ = null;
        C20991116yQ c20991116yQ = this.y;
        if (c20991116yQ != null) {
            c20991116yQ.LIZLLL(14, this.B);
        }
        AnchorLinkUserCenter anchorLinkUserCenter = this.z;
        if (anchorLinkUserCenter != null) {
            anchorLinkUserCenter.LIZLLL(this.A);
        }
    }

    @Override // X.C17K3
    public final float uV() {
        return C1752906my.LIZLLL(C1621630sBy.LJI(), C1752906my.LIZJ(C1621630sBy.LJI()) * 1.2f) - 48;
    }

    public final void BV() {
        Object systemService;
        Object systemService2;
        Activity activityLIZ = C1295704vQ.LIZ(getContext());
        IBinder windowToken = null;
        if (activityLIZ != null) {
            systemService = activityLIZ.getSystemService("input_method");
        } else {
            systemService = null;
        }
        if (systemService instanceof InputMethodManager) {
            Activity activityLIZ2 = C1295704vQ.LIZ(getContext());
            if (activityLIZ2 != null) {
                systemService2 = activityLIZ2.getSystemService("input_method");
            } else {
                systemService2 = null;
            }
            Intrinsics.checkNotNull(systemService2, "null cannot be cast to non-null type android.view.inputmethod.InputMethodManager");
            InputMethodManager inputMethodManager = (InputMethodManager) systemService2;
            EditText editText = this.j;
            if (editText != null) {
                windowToken = editText.getWindowToken();
            }
            inputMethodManager.hideSoftInputFromWindow(windowToken, 0);
        }
    }

    @Override // X.C04YA, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        T t2 = this.e;
        Intrinsics.checkNotNull(t2, "null cannot be cast to non-null type com.bytedance.android.live.broadcast.bgbroadcast.game.link.presenter.ScreenLiveLinkSearchPresenter");
        C17K7 c17k7 = (C17K7) t2;
        c17k7.getClass();
        Iterator it = ((ArrayList) c17k7.LJI).iterator();
        while (it.hasNext()) {
            ((LiveData) it.next()).removeObservers(this);
        }
        super.onDestroyView();
    }

    @Override // X.C17KU
    public final void zV(Throwable th) {
        T t2 = this.e;
        Intrinsics.checkNotNull(t2, "null cannot be cast to non-null type com.bytedance.android.live.broadcast.bgbroadcast.game.link.presenter.ScreenLiveLinkSearchPresenter");
        ((C17K7) t2).LJIIL.postValue(Boolean.FALSE);
    }

    @Override // X.InterfaceC914490ZnQ
    public final void J(String str) {
        CV();
        PKRivalsSearchHistoryView pKRivalsSearchHistoryView = this.n;
        if (pKRivalsSearchHistoryView != null) {
            pKRivalsSearchHistoryView.setVisibility(8);
        }
        View view = this.o;
        if (view != null) {
            view.setVisibility(8);
        }
        BV();
        EditText editText = this.j;
        if (editText != null) {
            editText.setText(str);
        }
        this.r = true;
        EditText editText2 = this.j;
        if (editText2 != null) {
            editText2.setCursorVisible(false);
        }
        Disposable disposable = this.s;
        if (disposable != null && !disposable.isDisposed()) {
            disposable.dispose();
        }
    }

    /* JADX WARN: Type inference failed for: r0v10, types: [X.17L3] */
    /* JADX WARN: Type inference failed for: r0v11, types: [X.17IZ] */
    public ScreenLiveSearchPkFragment(DataCenter mDataCenter) {
        Intrinsics.checkNotNullParameter(mDataCenter, "mDataCenter");
        this.f = mDataCenter;
        this.g = LazyKt__LazyJVMKt.lazy(new ALambdaS837S0100000_6(this, 17));
        this.f5584t = new ArrayList();
        this.u = new LinkedList<>();
        C17I8.LIZ.getClass();
        this.y = C17I5.LIZ();
        ((ILiveRoomService) ServiceManager.LJIIJ(IRoomService.class)).getCurrentRoom();
        this.A = new C21051717Jo() { // from class: X.17L3
        };
        this.B = new C21050217Iz() { // from class: X.17IZ
            @Override // X.C21050217Iz, X.InterfaceC20990816yN
            public final void b8(C20990916yO params) {
                Intrinsics.checkNotNullParameter(params, "params");
                C849740XEz c849740XEz = this.a.l;
                if (c849740XEz != null) {
                    c849740XEz.notifyDataSetChanged();
                }
            }

            @Override // X.C21050217Iz, X.InterfaceC20990816yN
            public final void E6(C20991016yP params, Throwable th) {
                Intrinsics.checkNotNullParameter(params, "params");
                C849740XEz c849740XEz = this.a.l;
                if (c849740XEz != null) {
                    c849740XEz.notifyDataSetChanged();
                }
            }

            @Override // X.C21050217Iz, X.InterfaceC20990816yN
            public final void Sd(LinkerMessage linkerMessage, AbstractC20957716t2 abstractC20957716t2) {
                CopyOnWriteArrayList<User> copyOnWriteArrayList;
                AnchorLinkUserCenter anchorLinkUserCenter;
                AnchorLinkUserCenter anchorLinkUserCenter2;
                Intrinsics.checkNotNullParameter(linkerMessage, "linkerMessage");
                AnchorLinkUserCenter anchorLinkUserCenter3 = this.a.z;
                CopyOnWriteArrayList<User> copyOnWriteArrayList2 = null;
                if (anchorLinkUserCenter3 != null) {
                    copyOnWriteArrayList = anchorLinkUserCenter3.e;
                } else {
                    copyOnWriteArrayList = null;
                }
                Intrinsics.checkNotNull(copyOnWriteArrayList);
                Iterator<User> it = copyOnWriteArrayList.iterator();
                while (it.hasNext()) {
                    User next = it.next();
                    if (Intrinsics.areEqual(next.getIdStr(), linkerMessage.mReply.getToUserId()) && (anchorLinkUserCenter2 = this.a.z) != null) {
                        anchorLinkUserCenter2.LLJ(next);
                    }
                }
                AnchorLinkUserCenter anchorLinkUserCenter4 = this.a.z;
                if (anchorLinkUserCenter4 != null) {
                    copyOnWriteArrayList2 = anchorLinkUserCenter4.f;
                }
                Intrinsics.checkNotNull(copyOnWriteArrayList2);
                Iterator<User> it2 = copyOnWriteArrayList2.iterator();
                while (it2.hasNext()) {
                    User next2 = it2.next();
                    if (Intrinsics.areEqual(next2.getIdStr(), linkerMessage.mReply.getToUserId()) && (anchorLinkUserCenter = this.a.z) != null) {
                        anchorLinkUserCenter.LJIIIZ(next2);
                    }
                }
                C849740XEz c849740XEz = this.a.l;
                if (c849740XEz != null) {
                    c849740XEz.notifyDataSetChanged();
                }
            }

            @Override // X.C21050217Iz, X.InterfaceC20990816yN
            public final void p0(C20990216yH params, Throwable th) {
                String message;
                Intrinsics.checkNotNullParameter(params, "params");
                C849740XEz c849740XEz = this.a.l;
                if (c849740XEz != null) {
                    c849740XEz.notifyDataSetChanged();
                }
                if (th instanceof ApiServerException) {
                    ApiServerException apiServerException = (ApiServerException) th;
                    int errorCode = apiServerException.getErrorCode();
                    if (errorCode == 31012) {
                        this.a.c.dismiss();
                    }
                    String errorMsg = apiServerException.getErrorMsg();
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("target:");
                    sb.append(params.LJII.getId());
                    C17NR.LIZ(errorCode, "invite_end", errorMsg, StringBuilderCache.release(sb));
                    return;
                }
                if (th == null || (message = th.getMessage()) == null) {
                    message = "unknown";
                }
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("target:");
                sb2.append(params.LJII.getId());
                C17NR.LIZ(-1, "invite_end", message, StringBuilderCache.release(sb2));
            }

            @Override // X.C21050217Iz, X.InterfaceC20990816yN
            public final void b4(C20991016yP applyParams, AnchorApplyData applyResult, long j) {
                Intrinsics.checkNotNullParameter(applyParams, "applyParams");
                Intrinsics.checkNotNullParameter(applyResult, "applyResult");
                super.b4(applyParams, applyResult, j);
                AnchorLinkUserCenter anchorLinkUserCenter = this.a.z;
                if (anchorLinkUserCenter != null) {
                    User owner = applyParams.LJII.getOwner();
                    Intrinsics.checkNotNull(owner);
                    anchorLinkUserCenter.LJFF(owner);
                }
                AnchorLinkUserCenter anchorLinkUserCenter2 = this.a.z;
                if (anchorLinkUserCenter2 != null) {
                    anchorLinkUserCenter2.LIZJ(4, "apply_success_callback");
                }
                C849740XEz c849740XEz = this.a.l;
                if (c849740XEz != null) {
                    c849740XEz.notifyDataSetChanged();
                }
            }

            @Override // X.C21050217Iz, X.InterfaceC20990816yN
            public final void P9(C20990216yH params, long j, LinkInviteResult inviteResult, AbstractC20957716t2 abstractC20957716t2) {
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(inviteResult, "inviteResult");
                super.P9(params, j, inviteResult, abstractC20957716t2);
                User owner = params.LJII.getOwner();
                if (owner != null) {
                    AnchorLinkUserCenter anchorLinkUserCenter = this.a.z;
                    if (anchorLinkUserCenter != null) {
                        anchorLinkUserCenter.LLILZLL(owner);
                    }
                    C1456640ntr c1456640ntr = InterfaceC1456630ntq.f2;
                    String idStr = owner.getIdStr();
                    Intrinsics.checkNotNullExpressionValue(idStr, "getIdStr(...)");
                    c1456640ntr.getClass();
                    InterfaceC1456630ntq interfaceC1456630ntqLIZ = C1456640ntr.LIZ();
                    if (interfaceC1456630ntqLIZ != null) {
                        interfaceC1456630ntqLIZ.Ya(idStr, "game_search_bar");
                    }
                }
                AnchorLinkUserCenter anchorLinkUserCenter2 = this.a.z;
                Intrinsics.checkNotNull(anchorLinkUserCenter2);
                anchorLinkUserCenter2.LIZJ(4, "invite_success_callback");
                C849740XEz c849740XEz = this.a.l;
                if (c849740XEz != null) {
                    c849740XEz.notifyDataSetChanged();
                }
                C17NR.LIZ(0, "invite_end", "", "");
            }
        };
    }

    @Override // X.InterfaceC1226204kD
    public final void M0(String words) {
        int iLLILZ;
        Intrinsics.checkNotNullParameter(words, "words");
        ((C17KO) this.e).LJFF(0, 20, words, "", true);
        J(words);
        Pair[] pairArr = new Pair[5];
        pairArr[0] = TuplesKt.to("source", "game");
        pairArr[1] = TuplesKt.to("click_context", words);
        pairArr[2] = TuplesKt.to("channel_id", "");
        AnchorLinkUserCenter anchorLinkUserCenter = this.z;
        if (anchorLinkUserCenter != null) {
            iLLILZ = anchorLinkUserCenter.LLILZ();
        } else {
            iLLILZ = 0;
        }
        pairArr[3] = TuplesKt.to("anchor_connect_status", String.valueOf(iLLILZ));
        pairArr[4] = TuplesKt.to("pk_id", "0");
        C2359291HGy.LIZLLL().sendLog("livesdk_pk_history_search_click", MapsKt__MapsKt.hashMapOf(pairArr), Room.class);
    }

    @Override // X.C04YA, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        AnchorLinkUserCenter anchorLinkUserCenter;
        super.onCreate(bundle);
        this.e.LIZ = this;
        InterfaceC1456630ntq.f2.getClass();
        if (C1456640ntr.LIZ() != null) {
            InterfaceC1456630ntq interfaceC1456630ntqLIZ = C1456640ntr.LIZ();
            Intrinsics.checkNotNull(interfaceC1456630ntqLIZ);
            interfaceC1456630ntqLIZ.getLinkOutManager();
        }
        C20991116yQ c20991116yQ = this.y;
        if (c20991116yQ != null) {
            c20991116yQ.LIZ(14, this.B);
        }
        if (C1456640ntr.LIZ() != null) {
            InterfaceC1456630ntq interfaceC1456630ntqLIZ2 = C1456640ntr.LIZ();
            Intrinsics.checkNotNull(interfaceC1456630ntqLIZ2);
            anchorLinkUserCenter = interfaceC1456630ntqLIZ2.getLinkUserCenter();
        } else {
            DataCenter dataCenter = this.f;
            InterfaceC21056017Lf interfaceC21056017Lf = new InterfaceC21056017Lf() { // from class: X.17LG
                @Override // X.InterfaceC21056017Lf
                public final long getChannelId() {
                    return 0L;
                }
            };
            Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
            ALogger.e("ttlive_anchor_link_users", "create empty AnchorLinkUserCenter");
            anchorLinkUserCenter = new AnchorLinkUserCenter(dataCenter, interfaceC21056017Lf, 0);
        }
        this.z = anchorLinkUserCenter;
        if (anchorLinkUserCenter != null) {
            anchorLinkUserCenter.LJ(this.A);
        }
        C17NR.LIZ(0, "show_search_panel", "", "");
    }

    @Override // X.C17KX
    public final void gk(Room room, int i) {
        ((C17KO) this.e).LIZLLL(room, i);
    }

    public final void EV(int i, List<String> list) {
        int length;
        Editable text;
        if (list != null) {
            if (i != 1) {
                if (i == 2) {
                    C914510ZnS c914510ZnS = this.q;
                    if (c914510ZnS != null) {
                        EditText editText = this.j;
                        if (editText != null && (text = editText.getText()) != null) {
                            length = text.length();
                        } else {
                            length = 0;
                        }
                        c914510ZnS.d = i;
                        ((ArrayList) c914510ZnS.e).clear();
                        ((ArrayList) c914510ZnS.e).addAll(list);
                        c914510ZnS.f = length;
                    }
                    C914510ZnS c914510ZnS2 = this.q;
                    if (c914510ZnS2 != null) {
                        c914510ZnS2.notifyDataSetChanged();
                    }
                    RecyclerView recyclerView = this.f5583m;
                    if (recyclerView != null) {
                        recyclerView.setVisibility(0);
                        return;
                    }
                    return;
                }
                return;
            }
            PKRivalsSearchHistoryView pKRivalsSearchHistoryView = this.n;
            if (pKRivalsSearchHistoryView != null) {
                pKRivalsSearchHistoryView.setData(list);
            }
            View view = this.o;
            if (view != null) {
                view.setVisibility(0);
            }
            if (!list.isEmpty()) {
                PKRivalsSearchHistoryView pKRivalsSearchHistoryView2 = this.n;
                if (pKRivalsSearchHistoryView2 == null) {
                    return;
                }
                pKRivalsSearchHistoryView2.setVisibility(0);
                return;
            }
            PKRivalsSearchHistoryView pKRivalsSearchHistoryView3 = this.n;
            if (pKRivalsSearchHistoryView3 == null) {
                return;
            }
            pKRivalsSearchHistoryView3.setVisibility(8);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) throws Throwable {
        boolean z;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        Editable text;
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById((View) this.g.getValue(), R.id.b5b);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, new ACListenerS43S0100000_6(this, 29));
        }
        ImageView imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById((View) this.g.getValue(), R.id.du1);
        this.k = imageView;
        if (imageView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView, new ACListenerS66S0100000_29(this, 2));
        }
        EditText editText = (EditText) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById((View) this.g.getValue(), R.id.w8e);
        this.j = editText;
        InputMethodUtil.showImm(editText);
        EditText editText2 = this.j;
        if (editText2 != null) {
            GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(editText2, new ATListenerS635S0100000_29(this, 1));
        }
        EditText editText3 = this.j;
        if (editText3 != null) {
            editText3.addTextChangedListener(new TextWatcher() { // from class: com.bytedance.android.live.broadcast.bgbroadcast.game.link.ui.ScreenLiveSearchPkFragment$initTopViewOnCreateView$4
                @Override // android.text.TextWatcher
                public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
                }

                @Override // android.text.TextWatcher
                public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
                }

                /* JADX WARN: Removed duplicated region for block: B:21:0x007b  */
                @Override // android.text.TextWatcher
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final void afterTextChanged(android.text.Editable r7) {
                    /*
                        r6 = this;
                        com.bytedance.android.live.broadcast.bgbroadcast.game.link.ui.ScreenLiveSearchPkFragment r0 = r6.a
                        android.widget.EditText r0 = r0.j
                        r2 = 0
                        if (r0 == 0) goto L7b
                        android.text.Editable r0 = r0.getText()
                        if (r0 == 0) goto L7b
                        int r1 = r0.length()
                        r0 = 1
                        if (r1 <= 0) goto L7b
                    L14:
                        r1 = 8
                        if (r0 == 0) goto L7d
                        com.bytedance.android.live.broadcast.bgbroadcast.game.link.ui.ScreenLiveSearchPkFragment r0 = r6.a
                        android.widget.ImageView r0 = r0.k
                        if (r0 == 0) goto L21
                        r0.setVisibility(r2)
                    L21:
                        com.bytedance.android.live.broadcast.bgbroadcast.game.link.ui.ScreenLiveSearchPkFragment r0 = r6.a
                        com.bytedance.android.live.broadcast.bgbroadcast.game.link.ui.PKRivalsSearchHistoryView r0 = r0.n
                        if (r0 == 0) goto L2a
                        r0.setVisibility(r1)
                    L2a:
                        com.bytedance.android.live.broadcast.bgbroadcast.game.link.ui.ScreenLiveSearchPkFragment r0 = r6.a
                        android.view.View r0 = r0.o
                        if (r0 == 0) goto L33
                        r0.setVisibility(r1)
                    L33:
                        com.bytedance.android.live.broadcast.bgbroadcast.game.link.ui.ScreenLiveSearchPkFragment r5 = r6.a
                        com.bytedance.android.live.network.LiveClient r1 = com.bytedance.android.live.network.LiveClient.get()
                        java.lang.Class<com.bytedance.android.live.broadcast.bgbroadcast.game.link.network.LinkSearchApi> r0 = com.bytedance.android.live.broadcast.bgbroadcast.game.link.network.LinkSearchApi.class
                        java.lang.Object r4 = r1.getService(r0)
                        com.bytedance.android.live.broadcast.bgbroadcast.game.link.network.LinkSearchApi r4 = (com.bytedance.android.live.broadcast.bgbroadcast.game.link.network.LinkSearchApi) r4
                        java.lang.String r3 = java.lang.String.valueOf(r7)
                        java.lang.String r2 = "live_pk"
                        r0 = 30010(0x753a, double:1.4827E-319)
                        io.reactivex.Observable r1 = r4.searchRivalsHint(r2, r0, r3)
                        io.reactivex.Scheduler r0 = io.reactivex.android.schedulers.AndroidSchedulers.mainThread()
                        io.reactivex.Observable r4 = r1.observeOn(r0)
                        kotlin.jvm.internal.ALambdaS927S0100000_43 r2 = new kotlin.jvm.internal.ALambdaS927S0100000_43
                        com.bytedance.android.live.broadcast.bgbroadcast.game.link.ui.ScreenLiveSearchPkFragment r1 = r6.a
                        r0 = 40
                        r2.<init>(r1, r0)
                        Y.AConsumerS130S0100000_43 r3 = new Y.AConsumerS130S0100000_43
                        r0 = 73
                        r3.<init>(r2, r0)
                        r0 = 45
                        kotlin.jvm.internal.AFLambdaS356S0000000_4 r2 = kotlin.jvm.internal.AFLambdaS356S0000000_4.get$arr$(r0)
                        kotlin.jvm.internal.AFLambdaS356S0000000_4 r2 = (kotlin.jvm.internal.AFLambdaS356S0000000_4) r2
                        Y.AConsumerS130S0100000_43 r1 = new Y.AConsumerS130S0100000_43
                        r0 = 73
                        r1.<init>(r2, r0)
                        io.reactivex.disposables.Disposable r0 = r4.subscribe(r3, r1)
                        r5.s = r0
                        return
                    L7b:
                        r0 = 0
                        goto L14
                    L7d:
                        com.bytedance.android.live.broadcast.bgbroadcast.game.link.ui.ScreenLiveSearchPkFragment r0 = r6.a
                        android.widget.ImageView r0 = r0.k
                        if (r0 == 0) goto L86
                        r0.setVisibility(r1)
                    L86:
                        com.bytedance.android.live.broadcast.bgbroadcast.game.link.ui.ScreenLiveSearchPkFragment r0 = r6.a
                        r0.CV()
                        com.bytedance.android.live.broadcast.bgbroadcast.game.link.ui.ScreenLiveSearchPkFragment r0 = r6.a
                        T extends X.17Jn r1 = r0.e
                        java.lang.String r0 = "null cannot be cast to non-null type com.bytedance.android.live.broadcast.bgbroadcast.game.link.presenter.ScreenLiveLinkSearchPresenter"
                        kotlin.jvm.internal.Intrinsics.checkNotNull(r1, r0)
                        X.17K7 r1 = (X.C17K7) r1
                        r1.LJIIIZ()
                        return
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.broadcast.bgbroadcast.game.link.ui.ScreenLiveSearchPkFragment$initTopViewOnCreateView$4.afterTextChanged(android.text.Editable):void");
                }
            });
        }
        EditText editText4 = this.j;
        if (editText4 != null) {
            editText4.setOnEditorActionListener(new TextView.OnEditorActionListener() { // from class: X.17KC
                @Override // android.widget.TextView.OnEditorActionListener
                public final boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
                    Editable text2;
                    Editable text3;
                    int iLLILZ;
                    if (i == 3) {
                        ScreenLiveSearchPkFragment screenLiveSearchPkFragment = this.a;
                        EditText editText5 = screenLiveSearchPkFragment.j;
                        if (editText5 != null && (text2 = editText5.getText()) != null && text2.length() > 0) {
                            screenLiveSearchPkFragment.BV();
                            C17KO c17ko = (C17KO) screenLiveSearchPkFragment.e;
                            EditText editText6 = screenLiveSearchPkFragment.j;
                            Editable text4 = null;
                            if (editText6 != null) {
                                text3 = editText6.getText();
                            } else {
                                text3 = null;
                            }
                            c17ko.LJFF(0, 20, String.valueOf(text3), "", true);
                            screenLiveSearchPkFragment.CV();
                            PKRivalsSearchHistoryView pKRivalsSearchHistoryView = screenLiveSearchPkFragment.n;
                            if (pKRivalsSearchHistoryView != null) {
                                pKRivalsSearchHistoryView.setVisibility(8);
                            }
                            View view = screenLiveSearchPkFragment.o;
                            if (view != null) {
                                view.setVisibility(8);
                            }
                            EditText editText7 = screenLiveSearchPkFragment.j;
                            if (editText7 != null) {
                                editText7.setCursorVisible(false);
                            }
                            Pair[] pairArr = new Pair[5];
                            pairArr[0] = TuplesKt.to("source", "game");
                            EditText editText8 = screenLiveSearchPkFragment.j;
                            if (editText8 != null) {
                                text4 = editText8.getText();
                            }
                            pairArr[1] = TuplesKt.to("search_context", String.valueOf(text4));
                            pairArr[2] = TuplesKt.to("channel_id", "");
                            pairArr[3] = TuplesKt.to("pk_id", "0");
                            AnchorLinkUserCenter anchorLinkUserCenter = screenLiveSearchPkFragment.z;
                            if (anchorLinkUserCenter != null) {
                                iLLILZ = anchorLinkUserCenter.LLILZ();
                            } else {
                                iLLILZ = 0;
                            }
                            pairArr[4] = TuplesKt.to("anchor_connect_status", String.valueOf(iLLILZ));
                            C2359291HGy.LIZLLL().sendLog("livesdk_connection_tab_search_button_click", MapsKt__MapsKt.hashMapOf(pairArr), Room.class);
                        } else {
                            ToastUtil.centerToast(R.string.__res_0x7f119bda);
                            return false;
                        }
                    }
                    return false;
                }
            });
        }
        EditText editText5 = this.j;
        if (editText5 != null && (text = editText5.getText()) != null && text.length() == 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            T t2 = this.e;
            Intrinsics.checkNotNull(t2, "null cannot be cast to non-null type com.bytedance.android.live.broadcast.bgbroadcast.game.link.presenter.ScreenLiveLinkSearchPresenter");
            ((C17K7) t2).LJIIIZ();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d3be7, viewGroup, false);
        PkItemExposeRecyclerView pkItemExposeRecyclerView = (PkItemExposeRecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.tfg);
        this.h = pkItemExposeRecyclerView;
        if (pkItemExposeRecyclerView != null) {
            pkItemExposeRecyclerView.setLayoutManager(new LinearLayoutManager(getContext()));
        }
        PkItemExposeRecyclerView pkItemExposeRecyclerView2 = this.h;
        if (pkItemExposeRecyclerView2 != null) {
            pkItemExposeRecyclerView2.setInviteIconPanelType("search");
        }
        PkItemExposeRecyclerView pkItemExposeRecyclerView3 = this.h;
        if (pkItemExposeRecyclerView3 != null) {
            pkItemExposeRecyclerView3.setLayoutManager(new SSLinearLayoutManager(getContext(), 1));
        }
        PkItemExposeRecyclerView pkItemExposeRecyclerView4 = this.h;
        if (pkItemExposeRecyclerView4 != null) {
            pkItemExposeRecyclerView4.setItemViewCacheSize(8);
        }
        PkItemExposeRecyclerView pkItemExposeRecyclerView5 = this.h;
        HSImageView hSImageView = null;
        if (pkItemExposeRecyclerView5 != null) {
            pkItemExposeRecyclerView5.setItemAnimator(null);
        }
        PkItemExposeRecyclerView pkItemExposeRecyclerView6 = this.h;
        if (pkItemExposeRecyclerView6 != null) {
            pkItemExposeRecyclerView6.addOnScrollListener(new ASListenerS31S0100000_43(this, 0));
        }
        C849740XEz c849740XEz = new C849740XEz();
        this.l = c849740XEz;
        final DataCenter dataCenter = this.f;
        c849740XEz.LLLLJI(C21053317Ke.class, new C0XF0<C21053317Ke, C17KB>(this, dataCenter) { // from class: X.17KA
            public final C17KX b;
            public final DataCenter c;

            @Override // X.C0XF0
            public final void LJI(RecyclerView.ViewHolder viewHolder) {
                C17KB holder = (C17KB) viewHolder;
                Intrinsics.checkNotNullParameter(holder, "holder");
                holder.o.c = 0;
            }

            {
                Intrinsics.checkNotNullParameter(this, "mListener");
                Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
                this.b = this;
                this.c = dataCenter;
            }

            @Override // X.C0XF0
            public final RecyclerView.ViewHolder LIZLLL(LayoutInflater inflater2, ViewGroup parent) {
                Intrinsics.checkNotNullParameter(inflater2, "inflater");
                Intrinsics.checkNotNullParameter(parent, "parent");
                return new C17KB(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater2, R.layout.__res_0x7f0d3d30, parent, false), this.b, this.c);
            }

            @Override // X.C0XF0
            public final void LIZIZ(RecyclerView.ViewHolder viewHolder, C21053317Ke c21053317Ke) throws Throwable {
                boolean z2;
                LinkerDetail linkerDetail;
                List<Long> list;
                List<Long> list2;
                LinkerDetail linkerDetail2;
                List<Long> list3;
                List<Long> list4;
                List<Long> list5;
                LinkerDetail linkerDetail3;
                List<Long> list6;
                LinkerInfo linkerInfo;
                AnchorLinkUser next;
                User user;
                C17KB holder = (C17KB) viewHolder;
                C21053317Ke item = c21053317Ke;
                Intrinsics.checkNotNullParameter(holder, "holder");
                Intrinsics.checkNotNullParameter(item, "item");
                RivalsSearchAnchorInfo rivalsSearchAnchorInfo = item.LIZ;
                if (rivalsSearchAnchorInfo == null) {
                    holder.getClass();
                    return;
                }
                holder.f4427m = 5;
                holder.s = rivalsSearchAnchorInfo;
                LiveImageUtils.LJJ(holder.a, rivalsSearchAnchorInfo.getAvatarThumb(), holder.a.getWidth(), holder.a.getHeight(), R.drawable.__res_0x7f086941);
                holder.e.setText(rivalsSearchAnchorInfo.getNickName());
                final boolean z3 = false;
                holder.f.setText(C1621630sBy.LJJIIJ(R.string.__res_0x7f11914e, rivalsSearchAnchorInfo.getDisplayId()));
                holder.f.setVisibility(0);
                holder.g.setText(C1621630sBy.LJJIIJ(R.string.__res_0x7f11914f, C1478810oTc.LIZLLL(rivalsSearchAnchorInfo.getFansNum(), "w")));
                if (rivalsSearchAnchorInfo.getRoomId() != 0) {
                    holder.d.setVisibility(0);
                } else {
                    holder.d.setVisibility(8);
                }
                if (!StringUtils.isEmpty(rivalsSearchAnchorInfo.getCustomVerify())) {
                    holder.b.setVisibility(0);
                } else {
                    holder.b.setVisibility(8);
                }
                int i = rivalsSearchAnchorInfo.gender;
                if (i == 1) {
                    holder.c.setImageResource(R.drawable.__res_0x7f086828);
                    holder.c.setVisibility(0);
                } else if (i == 2) {
                    holder.c.setImageResource(R.drawable.__res_0x7f086827);
                    holder.c.setVisibility(0);
                } else {
                    holder.c.setVisibility(8);
                }
                holder.h.setVisibility(0);
                holder.i.setImageResource(R.drawable.__res_0x7f08633b);
                holder.j.setText(R.string.__res_0x7f11914d);
                holder.j.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#ffffff"));
                holder.k.setVisibility(8);
                if (rivalsSearchAnchorInfo.getRoomId() == 0) {
                    holder.h.setVisibility(8);
                    holder.k.setText(R.string.__res_0x7f119155);
                    holder.k.setVisibility(0);
                }
                ViewGroup.LayoutParams layoutParams = holder.h.getLayoutParams();
                layoutParams.width = C1621630sBy.LIZJ(64.0f);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(holder.h, layoutParams);
                final ArrayList arrayList = new ArrayList();
                InterfaceC1456630ntq.f2.getClass();
                if (C1456640ntr.LIZ() != null && C1456640ntr.LIZ().getLinkUserCenter() != null) {
                    List<AnchorLinkUser> listLLILZIL = C1456640ntr.LIZ().getLinkUserCenter().LLILZIL();
                    String userId = rivalsSearchAnchorInfo.getUserId();
                    if (listLLILZIL != null) {
                        Iterator<AnchorLinkUser> it = listLLILZIL.iterator();
                        while (true) {
                            if (!it.hasNext() || (user = (next = it.next()).getUser()) == null) {
                                break;
                            }
                            if (TextUtils.equals(C1639270seQ.LIZ(user), userId)) {
                                if (next.getStatus() == 2) {
                                    holder.h.setVisibility(8);
                                    holder.k.setVisibility(0);
                                    holder.k.setText(R.string.__res_0x7f119129);
                                } else if (next.getStatus() == 1) {
                                    holder.h.setVisibility(8);
                                    holder.k.setVisibility(0);
                                    holder.k.setText(R.string.__res_0x7f118f35);
                                }
                            }
                        }
                    }
                }
                arrayList.addAll(rivalsSearchAnchorInfo.tags);
                holder.o.setOldTag(true);
                final PkTagsContainerView pkTagsContainerView = holder.o;
                pkTagsContainerView.getClass();
                String strRelease = "";
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews((ViewGroup) pkTagsContainerView.LIZ());
                int i2 = pkTagsContainerView.c;
                final int i3 = 9;
                if (i2 == 0) {
                    TimonTransmit.android_view_View_post(pkTagsContainerView.LIZ(), new Runnable() { // from class: X.0B7M
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() throws Throwable {
                            PkTagsContainerView pkTagsContainerView2 = pkTagsContainerView;
                            if (pkTagsContainerView2.c > 0) {
                                return;
                            }
                            pkTagsContainerView2.c = PkTagsContainerView.LIZIZ(pkTagsContainerView2.LIZ());
                            PkTagsContainerView pkTagsContainerView3 = pkTagsContainerView;
                            pkTagsContainerView3.b = pkTagsContainerView3.c;
                            Iterator<BattleRivalTag> it2 = arrayList.iterator();
                            while (it2.hasNext()) {
                                pkTagsContainerView.LIZJ(it2.next(), i3, z3);
                            }
                        }
                    });
                } else {
                    pkTagsContainerView.b = i2;
                    Iterator it2 = arrayList.iterator();
                    while (it2.hasNext()) {
                        pkTagsContainerView.LIZJ((BattleRivalTag) it2.next(), 9, false);
                    }
                }
                ArrayList arrayList2 = new ArrayList();
                RivalExtraInfo rivalExtraInfo = rivalsSearchAnchorInfo.rivalExtraInfo;
                if (rivalExtraInfo != null && (linkerInfo = rivalExtraInfo.linkerInfo) != null && !Lists.isEmpty(linkerInfo.linkedUserInfos)) {
                    for (LinkedUserInfo linkedUserInfo : rivalsSearchAnchorInfo.rivalExtraInfo.linkerInfo.linkedUserInfos) {
                        if (!UserIdCompat.CC.compareEqual(linkedUserInfo.getUserIdStr(), rivalsSearchAnchorInfo.getUserId())) {
                            arrayList2.add(linkedUserInfo);
                        }
                    }
                }
                if (arrayList2.size() == 0) {
                    holder.p.setVisibility(8);
                } else if (arrayList2.size() == 1) {
                    holder.p.setVisibility(0);
                    holder.p.getIvAnchorAvatar1().setVisibility(0);
                    LiveImageUtils.LJJ(holder.p.getIvAnchorAvatar1(), ((LinkedUserInfo) arrayList2.get(0)).getAvatarThumb(), holder.p.getIvAnchorAvatar1().getWidth(), holder.p.getIvAnchorAvatar1().getHeight(), R.drawable.__res_0x7f086941);
                    strRelease = holder.k2(10, ((LinkedUserInfo) arrayList2.get(0)).getNickName());
                } else if (arrayList2.size() == 2) {
                    holder.p.setVisibility(0);
                    holder.p.getIvAnchorAvatar1().setVisibility(0);
                    holder.p.getIvAnchorAvatar2().setVisibility(0);
                    LiveImageUtils.LJJ(holder.p.getIvAnchorAvatar1(), ((LinkedUserInfo) arrayList2.get(0)).getAvatarThumb(), holder.p.getIvAnchorAvatar1().getWidth(), holder.p.getIvAnchorAvatar1().getHeight(), R.drawable.__res_0x7f086941);
                    LiveImageUtils.LJJ(holder.p.getIvAnchorAvatar2(), ((LinkedUserInfo) arrayList2.get(1)).getAvatarThumb(), holder.p.getIvAnchorAvatar2().getWidth(), holder.p.getIvAnchorAvatar2().getHeight(), R.drawable.__res_0x7f086941);
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(holder.k2(6, ((LinkedUserInfo) arrayList2.get(0)).getNickName()));
                    sb.append("、");
                    sb.append(holder.k2(6, ((LinkedUserInfo) arrayList2.get(1)).getNickName()));
                    strRelease = StringBuilderCache.release(sb);
                } else if (arrayList2.size() == 3) {
                    holder.p.setVisibility(0);
                    holder.p.getIvAnchorAvatar1().setVisibility(0);
                    holder.p.getIvAnchorAvatar2().setVisibility(0);
                    holder.p.getIvAnchorAvatar3().setVisibility(0);
                    LiveImageUtils.LJJ(holder.p.getIvAnchorAvatar1(), ((LinkedUserInfo) arrayList2.get(0)).getAvatarThumb(), holder.p.getIvAnchorAvatar1().getWidth(), holder.p.getIvAnchorAvatar1().getHeight(), R.drawable.__res_0x7f086941);
                    LiveImageUtils.LJJ(holder.p.getIvAnchorAvatar2(), ((LinkedUserInfo) arrayList2.get(1)).getAvatarThumb(), holder.p.getIvAnchorAvatar2().getWidth(), holder.p.getIvAnchorAvatar2().getHeight(), R.drawable.__res_0x7f086941);
                    LiveImageUtils.LJJ(holder.p.getIvAnchorAvatar3(), ((LinkedUserInfo) arrayList2.get(2)).getAvatarThumb(), holder.p.getIvAnchorAvatar3().getWidth(), holder.p.getIvAnchorAvatar3().getHeight(), R.drawable.__res_0x7f086941);
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append(holder.k2(4, ((LinkedUserInfo) arrayList2.get(0)).getNickName()));
                    sb2.append("、");
                    sb2.append(holder.k2(4, ((LinkedUserInfo) arrayList2.get(1)).getNickName()));
                    sb2.append("、");
                    sb2.append(holder.k2(4, ((LinkedUserInfo) arrayList2.get(2)).getNickName()));
                    strRelease = StringBuilderCache.release(sb2);
                }
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(C1621630sBy.LJJIIJ(R.string.__res_0x7f119137, strRelease));
                Room room = (Room) ModelXCastToKt.getFlexOriginInstance(rivalsSearchAnchorInfo.getRoom());
                if (room != null && (linkerDetail3 = room.linkerDetail) != null && (list6 = linkerDetail3.playModes) != null && list6.contains(27L)) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (z2) {
                    spannableStringBuilder = new SpannableStringBuilder(C1621630sBy.LJJIIJ(R.string.__res_0x7f119146, strRelease));
                    spannableStringBuilder.setSpan(new ForegroundColorSpan(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#161823")), 2, strRelease.length() + 2, 33);
                } else if (room != null) {
                    LinkerDetail linkerDetail4 = room.linkerDetail;
                    if (linkerDetail4 != null && (list2 = linkerDetail4.playModes) != null && list2.contains(30L)) {
                        spannableStringBuilder = new SpannableStringBuilder(C1621630sBy.LJJIIJ(R.string.__res_0x7f11912b, strRelease));
                        spannableStringBuilder.setSpan(new ForegroundColorSpan(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#161823")), 2, strRelease.length() + 2, 33);
                    } else if ((room.getLinkMicInfo() != null && room.getLinkMicInfo().battleSetting != null && room.getLinkMicInfo().battleSetting.duration > 0) || ((room.getLinkMap() != null && room.getLinkMap().containsKey(String.valueOf(1))) || ((linkerDetail = room.linkerDetail) != null && (list = linkerDetail.playModes) != null && list.contains(3L)))) {
                        spannableStringBuilder = new SpannableStringBuilder(C1621630sBy.LJJIIJ(R.string.__res_0x7f11913f, strRelease));
                        spannableStringBuilder.setSpan(new ForegroundColorSpan(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#161823")), 2, strRelease.length() + 2, 33);
                    }
                }
                holder.p.getTvAnchorLinkInfo().setText(spannableStringBuilder);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(holder.h, new ACListenerS55S0200000_43(holder, rivalsSearchAnchorInfo, 0));
                if (room != null) {
                    if (!TextUtils.isEmpty(rivalsSearchAnchorInfo.linkText)) {
                        holder.h.setVisibility(8);
                        holder.k.setVisibility(0);
                        holder.k.setText(rivalsSearchAnchorInfo.linkText);
                        rivalsSearchAnchorInfo.getLinkStatus();
                    } else if (room.getLinkMicInfo() != null) {
                        LinkerDetail linkerDetail5 = room.linkerDetail;
                        if (linkerDetail5 != null && (list5 = linkerDetail5.playModes) != null && list5.contains(27L)) {
                            holder.h.setVisibility(8);
                            holder.k.setVisibility(0);
                            holder.k.setText(R.string.__res_0x7f119147);
                        } else {
                            holder.h.setVisibility(8);
                            holder.k.setVisibility(0);
                            holder.k.setText(R.string.__res_0x7f119140);
                        }
                    } else if (room.getLinkMap() == null || room.getLinkMap().isEmpty() || ((room.getLinkMap().containsKey(String.valueOf(4)) && room.getLinkMap().size() == 1) || ((linkerDetail2 = room.linkerDetail) != null && TextUtils.equals(linkerDetail2.functionType2, "new_audience")))) {
                        if (holder.j2(room.getOwner())) {
                            holder.h.setVisibility(0);
                            holder.k.setVisibility(8);
                            holder.i.setImageResource(R.drawable.__res_0x7f086432);
                            holder.j.setText(R.string.__res_0x7f118edd);
                            holder.j.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#161823"));
                        } else {
                            holder.h.setVisibility(0);
                            holder.k.setVisibility(8);
                            holder.i.setImageResource(R.drawable.__res_0x7f08633b);
                            holder.j.setText(R.string.__res_0x7f11914d);
                            holder.j.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#ffffff"));
                        }
                    } else if (room.getLinkMap().containsKey(String.valueOf(7))) {
                        LinkerDetail linkerDetail6 = room.linkerDetail;
                        if (linkerDetail6 != null && (list4 = linkerDetail6.playModes) != null && list4.contains(27L)) {
                            holder.h.setVisibility(8);
                            holder.k.setVisibility(0);
                            holder.k.setText(R.string.__res_0x7f119147);
                        } else {
                            LinkerDetail linkerDetail7 = room.linkerDetail;
                            if (linkerDetail7 != null && (list3 = linkerDetail7.playModes) != null && list3.contains(3L)) {
                                holder.h.setVisibility(8);
                                holder.k.setVisibility(0);
                                holder.k.setText(R.string.__res_0x7f119140);
                            } else {
                                LinkerDetail linkerDetail8 = room.linkerDetail;
                                if (linkerDetail8 != null && linkerDetail8.forbidApplyFromOther) {
                                    holder.h.setVisibility(8);
                                    holder.k.setVisibility(0);
                                    holder.k.setText(R.string.__res_0x7f119159);
                                } else if (arrayList2.size() == 3) {
                                    holder.h.setVisibility(8);
                                    holder.k.setVisibility(0);
                                    holder.k.setText(R.string.__res_0x7f119126);
                                } else if (holder.i2(room.getOwner())) {
                                    holder.h.setVisibility(0);
                                    holder.k.setVisibility(8);
                                    holder.i.setImageResource(R.drawable.__res_0x7f086432);
                                    holder.j.setText(R.string.__res_0x7f118edc);
                                    holder.j.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#161823"));
                                } else if (C17J1.LIZ() != 0 && room.getLinkMap().get(String.valueOf(7)).longValue() == C17J1.LIZ()) {
                                    holder.h.setVisibility(8);
                                    holder.k.setVisibility(0);
                                    holder.k.setText(R.string.__res_0x7f119129);
                                } else {
                                    holder.h.setVisibility(0);
                                    holder.k.setVisibility(8);
                                    holder.i.setImageResource(R.drawable.__res_0x7f08633b);
                                    holder.j.setText(R.string.__res_0x7f118ed0);
                                    holder.j.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#ffffff"));
                                }
                            }
                        }
                    }
                }
                if (!UserIdCompat.CC.compareEqual(((IUserService) ServiceManager.getService(IUserService.class)).user().getCurrentUser().getIdString(), rivalsSearchAnchorInfo.getUserId())) {
                    return;
                }
                holder.h.setVisibility(8);
                holder.k.setText(R.string.__res_0x7f119154);
                holder.k.setVisibility(0);
            }
        });
        C849740XEz c849740XEz2 = this.l;
        if (c849740XEz2 != null) {
            c849740XEz2.LLLLJI(C21055317Ky.class, new C0XF0<C21055317Ky, C21053017Kb>() { // from class: X.17KI
                @Override // X.C0XF0
                public final void LIZIZ(RecyclerView.ViewHolder viewHolder, C21055317Ky c21055317Ky) {
                    C21053017Kb holderScreenLive = (C21053017Kb) viewHolder;
                    C21055317Ky item = c21055317Ky;
                    Intrinsics.checkNotNullParameter(holderScreenLive, "holderScreenLive");
                    Intrinsics.checkNotNullParameter(item, "item");
                    if (item.LIZ == 0) {
                        holderScreenLive.a.setText(R.string.__res_0x7f11aaf6);
                    } else {
                        holderScreenLive.getClass();
                    }
                }

                @Override // X.C0XF0
                public final RecyclerView.ViewHolder LIZLLL(LayoutInflater inflater2, ViewGroup parent) {
                    Intrinsics.checkNotNullParameter(inflater2, "inflater");
                    Intrinsics.checkNotNullParameter(parent, "parent");
                    return new C21053017Kb(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater2, R.layout.__res_0x7f0d4136, parent, false));
                }
            });
        }
        PkItemExposeRecyclerView pkItemExposeRecyclerView7 = this.h;
        if (pkItemExposeRecyclerView7 != null) {
            pkItemExposeRecyclerView7.setAdapter(this.l);
        }
        RecyclerView recyclerView = (RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.w9__res_0x7f0a97d8);
        this.f5583m = recyclerView;
        if (recyclerView != null) {
            recyclerView.setAdapter(this.q);
        }
        RecyclerView recyclerView2 = this.f5583m;
        if (recyclerView2 != null) {
            recyclerView2.setLayoutManager(new SSLinearLayoutManager(getContext(), 1));
        }
        RecyclerView recyclerView3 = this.f5583m;
        if (recyclerView3 != null) {
            recyclerView3.setItemViewCacheSize(16);
        }
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        T t3 = this.e;
        Intrinsics.checkNotNull(t3, "null cannot be cast to non-null type com.bytedance.android.live.broadcast.bgbroadcast.game.link.presenter.ScreenLiveLinkSearchPresenter");
        this.q = new C914510ZnS(contextRequireContext, (C17K7) t3, this);
        PKRivalsSearchHistoryView pKRivalsSearchHistoryView = (PKRivalsSearchHistoryView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.w_a_res_0x7f0a97da);
        this.n = pKRivalsSearchHistoryView;
        if (pKRivalsSearchHistoryView != null) {
            pKRivalsSearchHistoryView.setCallBack(this);
        }
        this.o = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.w4y);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.w_3_res_0x7f0a9870);
        this.p = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3.bringToFront();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.ufy);
        this.w = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, R.id.gb5);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
        }
        this.v = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        this.x = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.xp7);
        T t4 = this.e;
        Intrinsics.checkNotNull(t4, "null cannot be cast to non-null type com.bytedance.android.live.broadcast.bgbroadcast.game.link.presenter.ScreenLiveLinkSearchPresenter");
        ((C17K7) t4).LIZLLL.observe(getViewLifecycleOwner(), new C0BAU(new ALambdaS927S0100000_43(this, 41)));
        T t5 = this.e;
        Intrinsics.checkNotNull(t5, "null cannot be cast to non-null type com.bytedance.android.live.broadcast.bgbroadcast.game.link.presenter.ScreenLiveLinkSearchPresenter");
        ((C17K7) t5).LJFF.observe(getViewLifecycleOwner(), new C0BAU(new ALambdaS927S0100000_43(this, 42)));
        T t6 = this.e;
        Intrinsics.checkNotNull(t6, "null cannot be cast to non-null type com.bytedance.android.live.broadcast.bgbroadcast.game.link.presenter.ScreenLiveLinkSearchPresenter");
        ((C17K7) t6).LJIIL.observe(getViewLifecycleOwner(), new C0BAU(new ALambdaS927S0100000_43(this, 43)));
        T t7 = this.e;
        Intrinsics.checkNotNull(t7, "null cannot be cast to non-null type com.bytedance.android.live.broadcast.bgbroadcast.game.link.presenter.ScreenLiveLinkSearchPresenter");
        ((C17K7) t7).LJII.observe(getViewLifecycleOwner(), new C0BAU(new ALambdaS927S0100000_43(this, 44)));
        T t8 = this.e;
        Intrinsics.checkNotNull(t8, "null cannot be cast to non-null type com.bytedance.android.live.broadcast.bgbroadcast.game.link.presenter.ScreenLiveLinkSearchPresenter");
        ((C17K7) t8).LJIIJ.observe(getViewLifecycleOwner(), new C0BAU(new ALambdaS927S0100000_43(this, 45)));
        View view = this.x;
        if (view != null) {
            hSImageView = (HSImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.hno);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("https://");
        sb.append("lf1-webcastcdn-tos.douyinstatic.com");
        sb.append("/obj/live-android/ttlive_bg_pk_rivals_search_empty_dy.png");
        ImageLoader.LJIIJ(hSImageView, StringBuilderCache.release(sb));
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }

    @Override // X.C17KX
    public final void UB(Room room, int i, RivalExtraInfo rivalExtraInfo, int i2) {
        ((C17KO) this.e).LIZJ(room, i);
    }

    @Override // X.C17KX
    public final void lN(Room room, int i, RivalExtraInfo rivalExtraInfo, int i2) {
        String idStr;
        String ownerUserIdString;
        int iLLILZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("target:");
        String ownerUserIdString2 = null;
        if (room != null) {
            idStr = room.getIdStr();
        } else {
            idStr = null;
        }
        sb.append(idStr);
        sb.append(",uid:");
        if (room != null) {
            ownerUserIdString = room.getOwnerUserIdString();
        } else {
            ownerUserIdString = null;
        }
        sb.append(ownerUserIdString);
        C17NR.LIZ(0, "invite_start", "", StringBuilderCache.release(sb));
        ((C17KO) this.e).LJ(room, i, rivalExtraInfo);
        Pair[] pairArr = new Pair[6];
        pairArr[0] = TuplesKt.to("source", "game");
        pairArr[1] = TuplesKt.to("channel_id", "");
        if (room != null) {
            ownerUserIdString2 = room.getOwnerUserIdString();
        }
        pairArr[2] = TuplesKt.to("click_anchor_id", String.valueOf(ownerUserIdString2));
        pairArr[3] = TuplesKt.to("pk_id", "0");
        AnchorLinkUserCenter anchorLinkUserCenter = this.z;
        if (anchorLinkUserCenter != null) {
            iLLILZ = anchorLinkUserCenter.LLILZ();
        } else {
            iLLILZ = 0;
        }
        pairArr[4] = TuplesKt.to("anchor_connect_status", String.valueOf(iLLILZ));
        T t2 = this.e;
        Intrinsics.checkNotNull(t2, "null cannot be cast to non-null type com.bytedance.android.live.broadcast.bgbroadcast.game.link.presenter.ScreenLiveLinkSearchPresenter");
        C17K7 c17k7 = (C17K7) t2;
        c17k7.getClass();
        JSONArray jSONArray = new JSONArray();
        List<RivalsSearchAnchorInfo> value = c17k7.LJFF.getValue();
        if (value != null) {
            Iterator<T> it = value.iterator();
            while (it.hasNext()) {
                jSONArray.put(UserIdCompat.Companion.toUserIdCompatibleType(((RivalsSearchAnchorInfo) it.next()).getUserId()));
            }
        }
        pairArr[5] = TuplesKt.to("search_result", String.valueOf(jSONArray));
        C2359291HGy.LIZLLL().sendLog("livesdk_pk_search_result_click", MapsKt__MapsKt.hashMapOf(pairArr), Room.class);
    }
}
