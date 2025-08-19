package com.bytedance.android.live.liveinteract.linkpanel.fragment;

import X.AbstractC295650Bbc;
import X.C05F3;
import X.C0B3X;
import X.C0XF0;
import X.C1621630sBy;
import X.C21248617yr;
import X.C295180Bar;
import X.C295580BbV;
import X.C295590BbW;
import X.C295600BbX;
import X.C295630Bba;
import X.C295660Bbd;
import X.C295680Bbf;
import X.C307660Buz;
import X.C309360Bxj;
import X.C313120C9b;
import X.C849740XEz;
import X.InterfaceC1162204Zt;
import X.InterfaceC1702306eo;
import X.InterfaceC295570BbU;
import Y.ASListenerS2S0100000_6;
import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.exception.ApiServerException;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.ScreenUtils;
import com.bytedance.android.live.core.utils.TextWatcherAdapter;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.liveinteract.linkpanel.fragment.TalkRoomSearchFragment;
import com.bytedance.android.live.liveinteract.linkpanel.util.LinkPanelUtilKt;
import com.bytedance.android.live.liveinteract.plantform.linksecurity.LinkSecurityManager;
import com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge;
import com.bytedance.android.live.liveinteract.plantform.model.IListSearchData;
import com.bytedance.android.live.liveinteract.plantform.model.IListSearchUser;
import com.bytedance.android.live.liveinteract.plantform.model.IWaitingListUser;
import com.bytedance.android.live.liveinteract.service.LinkPanelTransitService;
import com.bytedance.android.live.user.IMiddlewareUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.interact.model.LinkMicPlayMode;
import com.bytedance.android.livesdk.chatroom.ui.SSLinearLayoutManager;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.R;
import io.reactivex.disposables.Disposable;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Pair;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS302S0000000_6;
import kotlin.jvm.internal.ALambdaS890S0100000_6;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* loaded from: classes52.dex */
public final class TalkRoomSearchFragment extends AbstractC295650Bbc implements InterfaceC295570BbU {

    /* renamed from: t, reason: collision with root package name */
    public static final /* synthetic */ int f5894t = 0;
    public C295590BbW h;
    public ViewGroup j;
    public EditText k;
    public View l;

    /* renamed from: m, reason: collision with root package name */
    public View f5895m;
    public RecyclerView n;
    public TextView o;
    public int r;
    public int f = -1;
    public int g = -1;
    public final LinkedList<Object> p = new LinkedList<>();
    public final Lazy q = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) AFLambdaS302S0000000_6.get$arr$(132));
    public boolean s = true;

    @Override // X.C0BW2, X.C04YA, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/bytedance/android/live/liveinteract/linkpanel/fragment/TalkRoomSearchFragment";
    }

    @Override // X.C0BW2, X.C04YA, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "TalkRoomSearchFragment";
    }

    @Override // X.C0BW2
    public final String getTitle() {
        return "";
    }

    public final C849740XEz HV() {
        return (C849740XEz) this.q.getValue();
    }

    @Override // X.C0BW2
    public final float vV() {
        return UtilityKotlinExtentionsKt.LJIIJJI(ScreenUtils.getScreenHeight() * 0.73f);
    }

    @Override // X.C0BW2
    public final ViewGroup zV() {
        ViewGroup viewGroup = this.j;
        if (viewGroup == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mTopView");
            return null;
        }
        return viewGroup;
    }

    @Override // X.C04YA, androidx.fragment.app.Fragment
    public final void onDestroy() {
        super.onDestroy();
        C295590BbW c295590BbW = this.h;
        if (c295590BbW == null) {
            Intrinsics.throwUninitializedPropertyAccessException("presenter");
            c295590BbW = null;
        }
        c295590BbW.LIZ = null;
    }

    public final void GV() {
        this.r = 0;
        this.s = true;
        this.p.clear();
        RecyclerView recyclerView = this.n;
        C295590BbW c295590BbW = null;
        if (recyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("searchResultView");
            recyclerView = null;
        }
        recyclerView.scrollToPosition(0);
        C295590BbW c295590BbW2 = this.h;
        if (c295590BbW2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("presenter");
        } else {
            c295590BbW = c295590BbW2;
        }
        Disposable disposable = c295590BbW.LIZJ;
        if (disposable != null) {
            disposable.dispose();
        }
    }

    @Override // X.C04YA, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        C295590BbW c295590BbW = this.h;
        if (c295590BbW == null) {
            Intrinsics.throwUninitializedPropertyAccessException("presenter");
            c295590BbW = null;
        }
        c295590BbW.LIZ = this;
    }

    @Override // X.AbstractC295650Bbc
    public final void EV(Throwable throwable) {
        Intrinsics.checkNotNullParameter(throwable, "throwable");
        if (throwable instanceof ApiServerException) {
            ApiServerException apiServerException = (ApiServerException) throwable;
            if (!TextUtils.isEmpty(apiServerException.getPrompt())) {
                ToastUtil.centerToast(apiServerException.getPrompt());
            }
        }
        ALogger.e("TalkRoomSearchFragment", throwable);
    }

    public final boolean IV(IListSearchUser iListSearchUser) {
        String idString;
        Object next;
        String idString2;
        C295630Bba c295630Bba;
        IListSearchUser iListSearchUser2;
        IBaseUser user;
        Iterator<Object> it = this.p.iterator();
        do {
            idString = null;
            if (it.hasNext()) {
                next = it.next();
                if ((next instanceof C295630Bba) && (c295630Bba = (C295630Bba) next) != null && (iListSearchUser2 = c295630Bba.LIZ) != null && (user = iListSearchUser2.getUser()) != null) {
                    idString2 = user.getIdString();
                } else {
                    idString2 = null;
                }
                IBaseUser user2 = iListSearchUser.getUser();
                if (user2 != null) {
                    idString = user2.getIdString();
                }
            } else {
                return true;
            }
        } while (!Intrinsics.areEqual(idString2, idString));
        if (next != null) {
            return false;
        }
        return true;
    }

    @Override // X.AbstractC295650Bbc
    public final void CV(List<? extends IListSearchUser> users) {
        Intrinsics.checkNotNullParameter(users, "users");
        GV();
        boolean z = false;
        this.s = false;
        for (IListSearchUser iListSearchUser : users) {
            if (IV(iListSearchUser)) {
                this.p.add(new C295630Bba(iListSearchUser, "", true));
            }
        }
        this.p.add(new C295660Bbd(1));
        HV().setItems(this.p);
        HV().notifyDataSetChanged();
        TextView textView = this.o;
        LiveMode value = null;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("historyTv");
            textView = null;
        }
        textView.setText(C1621630sBy.LJJIII(R.string.__res_0x7f119fb4));
        if (this.p.size() > 1) {
            TextView textView2 = this.o;
            if (textView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("historyTv");
                textView2 = null;
            }
            UtilityKotlinExtentionsKt.LJIL(textView2);
            RecyclerView recyclerView = this.n;
            if (recyclerView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("searchResultView");
                recyclerView = null;
            }
            UtilityKotlinExtentionsKt.LJIL(recyclerView);
        } else {
            TextView textView3 = this.o;
            if (textView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("historyTv");
                textView3 = null;
            }
            UtilityKotlinExtentionsKt.LJIJI(textView3);
            RecyclerView recyclerView2 = this.n;
            if (recyclerView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("searchResultView");
                recyclerView2 = null;
            }
            UtilityKotlinExtentionsKt.LJIJI(recyclerView2);
        }
        InterfaceC1702306eo<LiveMode> liveMode = C309360Bxj.LJIIJ().getLiveMode();
        if (liveMode != null) {
            value = liveMode.getValue();
        }
        if (value == LiveMode.AUDIO) {
            z = true;
        }
        C295180Bar.LJIJI(this.f, this.p.size() - 1, "0", z);
    }

    @Override // X.AbstractC295650Bbc
    public final void FV(IListSearchData result) {
        Intrinsics.checkNotNullParameter(result, "result");
        this.r++;
        this.s = result.getHasMore();
        if (this.p.size() > 0) {
            LinkedList<Object> linkedList = this.p;
            if (linkedList.get(linkedList.size() - 1) instanceof C295660Bbd) {
                this.p.removeLast();
            }
        }
        int size = this.p.size();
        List<IListSearchUser> users = result.getUsers();
        boolean z = false;
        LiveMode value = null;
        if (users != null) {
            for (IListSearchUser iListSearchUser : users) {
                if (IV(iListSearchUser)) {
                    LinkedList<Object> linkedList2 = this.p;
                    EditText editText = this.k;
                    if (editText == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("searchEt");
                        editText = null;
                    }
                    linkedList2.add(new C295630Bba(iListSearchUser, editText.getText().toString(), false));
                }
            }
        }
        this.p.add(new C295660Bbd(!this.s ? 1 : 0));
        HV().setItems(this.p);
        if (size > 0) {
            HV().notifyItemInserted(size);
        } else {
            HV().notifyDataSetChanged();
        }
        TextView textView = this.o;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("historyTv");
            textView = null;
        }
        textView.setText(C1621630sBy.LJJIII(R.string.__res_0x7f119fb6));
        if (this.p.size() > 1) {
            TextView textView2 = this.o;
            if (textView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("historyTv");
                textView2 = null;
            }
            UtilityKotlinExtentionsKt.LJIJI(textView2);
            RecyclerView recyclerView = this.n;
            if (recyclerView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("searchResultView");
                recyclerView = null;
            }
            UtilityKotlinExtentionsKt.LJIL(recyclerView);
        } else {
            TextView textView3 = this.o;
            if (textView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("historyTv");
                textView3 = null;
            }
            UtilityKotlinExtentionsKt.LJIL(textView3);
            RecyclerView recyclerView2 = this.n;
            if (recyclerView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("searchResultView");
                recyclerView2 = null;
            }
            UtilityKotlinExtentionsKt.LJIJI(recyclerView2);
        }
        InterfaceC1702306eo<LiveMode> liveMode = C309360Bxj.LJIIJ().getLiveMode();
        if (liveMode != null) {
            value = liveMode.getValue();
        }
        if (value == LiveMode.AUDIO) {
            z = true;
        }
        C295180Bar.LJIJI(this.f, this.p.size() - 1, ProfileManager.VERSION, z);
    }

    @Override // X.InterfaceC295570BbU
    public final void Mj(IListSearchUser user, int i) {
        LiveMode value;
        IBaseUser user2;
        Intrinsics.checkNotNullParameter(user, "user");
        HV().notifyItemChanged(i);
        C295600BbX.LIZ(user);
        InterfaceC1702306eo<LiveMode> liveMode = C309360Bxj.LJIIJ().getLiveMode();
        if (liveMode != null) {
            value = liveMode.getValue();
        } else {
            value = null;
        }
        if (value == LiveMode.VIDEO) {
            IWaitingListUser waitingInfo = user.getWaitingInfo();
            if (waitingInfo != null) {
                ILinkPlayerInfoBridge iLinkPlayerInfoBridgeLJJIZ = LinkPanelUtilKt.LJJIZ(waitingInfo);
                if (!C307660Buz.LIZLLL() && !((IMiddlewareUserService) ServiceManager.LJIIJ(IMiddlewareUserService.class)).user().isTalkRoomAdmin()) {
                    if (((IMiddlewareUserService) ServiceManager.LJIIJ(IMiddlewareUserService.class)).user().isAdmin()) {
                        ToastUtil.centerToast(R.string.__res_0x7f118dff);
                        return;
                    } else {
                        ToastUtil.centerToast(R.string.__res_0x7f1199f6);
                        return;
                    }
                }
                C0B3X linkPanelTransitService = ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).getLinkPanelTransitService();
                if (linkPanelTransitService == null) {
                    return;
                }
                IBaseUser user3 = iLinkPlayerInfoBridgeLJJIZ.getUser();
                if (user3 == null) {
                    user3 = (IBaseUser) C21248617yr.LIZLLL(IBaseUser.class);
                }
                ((LinkPanelTransitService) linkPanelTransitService).LJII(user3, null);
                return;
            }
            return;
        }
        IWaitingListUser waitingInfo2 = user.getWaitingInfo();
        if (waitingInfo2 == null || (user2 = LinkPanelUtilKt.LJJIZ(waitingInfo2).getUser()) == null) {
            return;
        }
        if (!C307660Buz.LIZLLL() && !((IMiddlewareUserService) ServiceManager.LJIIJ(IMiddlewareUserService.class)).user().isTalkRoomAdmin()) {
            if (((IMiddlewareUserService) ServiceManager.LJIIJ(IMiddlewareUserService.class)).user().isAdmin()) {
                ToastUtil.centerToast(R.string.__res_0x7f118dff);
                return;
            } else {
                ToastUtil.centerToast(R.string.__res_0x7f1199f6);
                return;
            }
        }
        C0B3X linkPanelTransitService2 = ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).getLinkPanelTransitService();
        if (linkPanelTransitService2 == null) {
            return;
        }
        ((LinkPanelTransitService) linkPanelTransitService2).LJII(user2, null);
    }

    @Override // X.C04YA, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        final String str;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.s8c);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.n = (RecyclerView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._2fh_res_0x7f0ab8e6);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.o = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View view2 = this.f5895m;
        C295590BbW c295590BbW = null;
        if (view2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("cancelBtn");
            view2 = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view2, C05F3.LIZ(500L, new ALambdaS890S0100000_6(this, 193)));
        View view3 = this.l;
        if (view3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("clearBtn");
            view3 = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view3, C05F3.LIZ(500L, new ALambdaS890S0100000_6(this, 194)));
        EditText editText = this.k;
        if (editText == null) {
            Intrinsics.throwUninitializedPropertyAccessException("searchEt");
            editText = null;
        }
        editText.setOnEditorActionListener(new TextView.OnEditorActionListener() { // from class: X.0BbY
            @Override // android.widget.TextView.OnEditorActionListener
            public final boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
                Object systemService;
                Object systemService2;
                TalkRoomSearchFragment talkRoomSearchFragment = this.a;
                if (i == 3) {
                    EditText editText2 = talkRoomSearchFragment.k;
                    EditText editText3 = null;
                    if (editText2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("searchEt");
                        editText2 = null;
                    }
                    Editable text = editText2.getText();
                    Intrinsics.checkNotNullExpressionValue(text, "getText(...)");
                    if (text.length() > 0) {
                        talkRoomSearchFragment.GV();
                        Activity activityLIZ = C1295704vQ.LIZ(talkRoomSearchFragment.getContext());
                        if (activityLIZ != null) {
                            systemService = activityLIZ.getSystemService("input_method");
                        } else {
                            systemService = null;
                        }
                        if (systemService instanceof InputMethodManager) {
                            Activity activityLIZ2 = C1295704vQ.LIZ(talkRoomSearchFragment.getContext());
                            if (activityLIZ2 != null) {
                                systemService2 = activityLIZ2.getSystemService("input_method");
                            } else {
                                systemService2 = null;
                            }
                            Intrinsics.checkNotNull(systemService2, "null cannot be cast to non-null type android.view.inputmethod.InputMethodManager");
                            InputMethodManager inputMethodManager = (InputMethodManager) systemService2;
                            EditText editText4 = talkRoomSearchFragment.k;
                            if (editText4 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("searchEt");
                                editText4 = null;
                            }
                            inputMethodManager.hideSoftInputFromWindow(editText4.getWindowToken(), 0);
                        }
                        C295590BbW c295590BbW2 = talkRoomSearchFragment.h;
                        if (c295590BbW2 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("presenter");
                            c295590BbW2 = null;
                        }
                        long jLIZJ = LinkSecurityManager.LIZJ();
                        EditText editText5 = talkRoomSearchFragment.k;
                        if (editText5 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("searchEt");
                        } else {
                            editText3 = editText5;
                        }
                        c295590BbW2.LJ(talkRoomSearchFragment.r, jLIZJ, editText3.getText().toString());
                        return true;
                    }
                    ToastUtil.centerToast("请输入用户名字/抖音号");
                    return true;
                }
                talkRoomSearchFragment.getClass();
                return false;
            }
        });
        EditText editText2 = this.k;
        if (editText2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("searchEt");
            editText2 = null;
        }
        editText2.addTextChangedListener(new TextWatcherAdapter() { // from class: X.0BbZ
            @Override // com.bytedance.android.live.core.utils.TextWatcherAdapter, android.text.TextWatcher
            public final void afterTextChanged(Editable editable) {
                EditText editText3 = this.a.k;
                View view4 = null;
                if (editText3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("searchEt");
                    editText3 = null;
                }
                if (TextUtils.isEmpty(editText3.getText())) {
                    View view5 = this.a.l;
                    if (view5 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("clearBtn");
                    } else {
                        view4 = view5;
                    }
                    UtilityKotlinExtentionsKt.LJIJI(view4);
                    return;
                }
                View view6 = this.a.l;
                if (view6 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("clearBtn");
                } else {
                    view4 = view6;
                }
                UtilityKotlinExtentionsKt.LJIL(view4);
            }
        });
        if (this.f == 1) {
            str = "invite";
        } else {
            str = "apply";
        }
        HV().LLLLJI(C295630Bba.class, new C0XF0<C295630Bba, C295580BbV>(str, this) { // from class: X.0Bbv
            public final String b;
            public final InterfaceC295570BbU c;

            {
                Intrinsics.checkNotNullParameter(str, "requestPage");
                Intrinsics.checkNotNullParameter(this, "listener");
                this.b = str;
                this.c = this;
            }

            @Override // X.C0XF0
            public final RecyclerView.ViewHolder LIZLLL(LayoutInflater inflater, ViewGroup parent) throws Throwable {
                Intrinsics.checkNotNullParameter(inflater, "inflater");
                Intrinsics.checkNotNullParameter(parent, "parent");
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d3d47, parent, false);
                List<InterfaceC295990BcA> listListOf = CollectionsKt__CollectionsKt.listOf((Object[]) new InterfaceC295990BcA[]{C295910Bc2.LIZ, C295900Bc1.LIZ, C295930Bc4.LIZ, C296120BcN.LIZ});
                LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt___RangesKt.coerceAtLeast(MapsKt__MapsJVMKt.mapCapacity(CollectionsKt__IterablesKt.collectionSizeOrDefault(listListOf, 10)), 16));
                for (InterfaceC295990BcA interfaceC295990BcA : listListOf) {
                    AbstractC296050BcG abstractC296050BcGLIZIZ = interfaceC295990BcA.LIZIZ();
                    Context context = inflater.getContext();
                    Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                    Pair pair = new Pair(abstractC296050BcGLIZIZ, interfaceC295990BcA.LIZ(context, (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.rx5)));
                    linkedHashMap.put(pair.getFirst(), pair.getSecond());
                }
                Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                return new C295580BbV(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, this.c, this.b, linkedHashMap);
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Removed duplicated region for block: B:106:0x0245  */
            /* JADX WARN: Removed duplicated region for block: B:116:0x0270  */
            /* JADX WARN: Removed duplicated region for block: B:119:0x0276 A[PHI: r12 r14
              0x0276: PHI (r12v6 java.lang.String) = (r12v4 java.lang.String), (r12v12 java.lang.String) binds: [B:105:0x0243, B:56:0x016c] A[DONT_GENERATE, DONT_INLINE]
              0x0276: PHI (r14v4 java.lang.Long) = (r14v2 java.lang.Long), (r14v7 java.lang.Long) binds: [B:105:0x0243, B:56:0x016c] A[DONT_GENERATE, DONT_INLINE]] */
            /* JADX WARN: Removed duplicated region for block: B:120:0x0279  */
            /* JADX WARN: Removed duplicated region for block: B:122:0x0283  */
            /* JADX WARN: Removed duplicated region for block: B:123:0x0293  */
            /* JADX WARN: Removed duplicated region for block: B:57:0x016e  */
            /* JADX WARN: Removed duplicated region for block: B:60:0x017c  */
            /* JADX WARN: Removed duplicated region for block: B:73:0x01b6  */
            /* JADX WARN: Removed duplicated region for block: B:79:0x01c8  */
            /* JADX WARN: Removed duplicated region for block: B:90:0x0202  */
            /* JADX WARN: Type inference failed for: r1v2, types: [T, java.lang.Object, java.lang.String] */
            /* JADX WARN: Type inference failed for: r6v0, types: [java.lang.String] */
            /* JADX WARN: Type inference failed for: r6v6 */
            @Override // X.C0XF0
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void LIZIZ(androidx.recyclerview.widget.RecyclerView.ViewHolder r17, X.C295630Bba r18) {
                /*
                    Method dump skipped, instructions count: 878
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C295840Bbv.LIZIZ(androidx.recyclerview.widget.RecyclerView$ViewHolder, java.lang.Object):void");
            }
        });
        HV().LLLLJI(C295660Bbd.class, new C0XF0<C295660Bbd, C295680Bbf>() { // from class: X.0Bbe
            @Override // X.C0XF0
            public final RecyclerView.ViewHolder LIZLLL(LayoutInflater inflater, ViewGroup parent) throws Throwable {
                Intrinsics.checkNotNullParameter(inflater, "inflater");
                Intrinsics.checkNotNullParameter(parent, "parent");
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d3d46, parent, false);
                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
                return new C295680Bbf(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
            }

            @Override // X.C0XF0
            public final void LIZIZ(RecyclerView.ViewHolder viewHolder, C295660Bbd c295660Bbd) {
                C295680Bbf holder = (C295680Bbf) viewHolder;
                C295660Bbd item = c295660Bbd;
                Intrinsics.checkNotNullParameter(holder, "holder");
                Intrinsics.checkNotNullParameter(item, "item");
                int i = item.LIZ;
                if (i != 0) {
                    if (i != 1) {
                        holder.getClass();
                        return;
                    } else {
                        holder.a.setText(R.string.__res_0x7f119fb5);
                        return;
                    }
                }
                holder.a.setText(R.string.__res_0x7f119fb1);
            }
        });
        RecyclerView recyclerView = this.n;
        if (recyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("searchResultView");
            recyclerView = null;
        }
        recyclerView.setAdapter(HV());
        RecyclerView recyclerView2 = this.n;
        if (recyclerView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("searchResultView");
            recyclerView2 = null;
        }
        recyclerView2.setLayoutManager(new SSLinearLayoutManager(getContext(), 1));
        RecyclerView recyclerView3 = this.n;
        if (recyclerView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("searchResultView");
            recyclerView3 = null;
        }
        recyclerView3.setItemViewCacheSize(8);
        RecyclerView recyclerView4 = this.n;
        if (recyclerView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("searchResultView");
            recyclerView4 = null;
        }
        recyclerView4.setItemAnimator(null);
        RecyclerView recyclerView5 = this.n;
        if (recyclerView5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("searchResultView");
            recyclerView5 = null;
        }
        recyclerView5.addOnScrollListener(new ASListenerS2S0100000_6(this, 3));
        C295590BbW c295590BbW2 = this.h;
        if (c295590BbW2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("presenter");
        } else {
            c295590BbW = c295590BbW2;
        }
        c295590BbW.LIZLLL();
    }

    @Override // X.InterfaceC295570BbU
    public final void Ep(IListSearchUser user, int i) {
        LiveMode value;
        IRoom value2;
        C0B3X linkPanelTransitService;
        int i2;
        IRoom value3;
        int i3;
        int i4;
        Intrinsics.checkNotNullParameter(user, "user");
        HV().notifyItemChanged(i);
        C295600BbX.LIZ(user);
        InterfaceC1702306eo<LiveMode> liveMode = C309360Bxj.LJIIJ().getLiveMode();
        IBaseUser user2 = null;
        if (liveMode != null) {
            value = liveMode.getValue();
        } else {
            value = null;
        }
        if (value == LiveMode.VIDEO) {
            InterfaceC1162204Zt<IRoom> room = C309360Bxj.LJIIJ().getRoom();
            if (room != null) {
                value3 = room.getValue();
            } else {
                value3 = null;
            }
            ILinkPlayerInfoBridge inviteInfo = user.getInviteInfo();
            if (inviteInfo != null) {
                user2 = inviteInfo.getUser();
            }
            if (value3 != null && user2 != null) {
                if (C307660Buz.LIZLLL()) {
                    C0B3X linkPanelTransitService2 = ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).getLinkPanelTransitService();
                    if (linkPanelTransitService2 != null) {
                        if (LinkPanelUtilKt.LIZJ() != 12 && !LinkPanelUtilKt.LJJIIJ()) {
                            i4 = this.g + 1;
                        } else {
                            i4 = this.g;
                        }
                        C313120C9b c313120C9b = new C313120C9b(value3, user2, i4);
                        c313120C9b.LJII = 4;
                        ((LinkPanelTransitService) linkPanelTransitService2).LJFF(c313120C9b);
                        return;
                    }
                    return;
                }
                if (((IMiddlewareUserService) ServiceManager.LJIIJ(IMiddlewareUserService.class)).user().isTalkRoomAdmin()) {
                    C0B3X linkPanelTransitService3 = ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).getLinkPanelTransitService();
                    if (linkPanelTransitService3 == null) {
                        return;
                    }
                    if (LinkPanelUtilKt.LIZJ() != 12 && !LinkPanelUtilKt.LJJIIJ()) {
                        i3 = this.g + 1;
                    } else {
                        i3 = this.g;
                    }
                    C313120C9b c313120C9b2 = new C313120C9b(value3, user2, i3);
                    c313120C9b2.LJII = 4;
                    ((LinkPanelTransitService) linkPanelTransitService3).LJFF(c313120C9b2);
                    return;
                }
                if (((IMiddlewareUserService) ServiceManager.LJIIJ(IMiddlewareUserService.class)).user().isAdmin()) {
                    ToastUtil.centerToast(R.string.__res_0x7f118dff);
                    return;
                } else {
                    ToastUtil.centerToast(R.string.__res_0x7f1199f6);
                    return;
                }
            }
            return;
        }
        if (!C307660Buz.LIZLLL() && !((IMiddlewareUserService) ServiceManager.LJIIJ(IMiddlewareUserService.class)).user().isTalkRoomAdmin()) {
            if (((IMiddlewareUserService) ServiceManager.LJIIJ(IMiddlewareUserService.class)).user().isAdmin()) {
                ToastUtil.centerToast(R.string.__res_0x7f118dff);
                return;
            } else {
                ToastUtil.centerToast(R.string.__res_0x7f1199f6);
                return;
            }
        }
        InterfaceC1162204Zt<IRoom> room2 = C309360Bxj.LJIIJ().getRoom();
        if (room2 != null) {
            value2 = room2.getValue();
        } else {
            value2 = null;
        }
        ILinkPlayerInfoBridge inviteInfo2 = user.getInviteInfo();
        if (inviteInfo2 != null) {
            user2 = inviteInfo2.getUser();
        }
        if (value2 == null || user2 == null || (linkPanelTransitService = ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).getLinkPanelTransitService()) == null) {
            return;
        }
        if (this.g < 0) {
            i2 = -1;
        } else if (!LinkMicPlayMode.isEqualOnVoice(value2) && !LinkPanelUtilKt.LJIIJ() && LinkPanelUtilKt.LIZLLL() != 26) {
            i2 = 1 + this.g;
        } else {
            i2 = this.g;
        }
        ((LinkPanelTransitService) linkPanelTransitService).LJFF(new C313120C9b(value2, user2, i2));
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d3bf0, viewGroup, false);
        ViewGroup viewGroup2 = null;
        View viewInflate = LayoutInflater.from(getContext()).inflate(R.layout.__res_0x7f0d3aba, (ViewGroup) null);
        Intrinsics.checkNotNull(viewInflate, "null cannot be cast to non-null type android.view.ViewGroup");
        ViewGroup viewGroup3 = (ViewGroup) viewInflate;
        this.j = viewGroup3;
        if (viewGroup3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mTopView");
            viewGroup3 = null;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup3, R.id.w8e);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.k = (EditText) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        ViewGroup viewGroup4 = this.j;
        if (viewGroup4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mTopView");
            viewGroup4 = null;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup4, R.id.v44);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.l = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        ViewGroup viewGroup5 = this.j;
        if (viewGroup5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mTopView");
        } else {
            viewGroup2 = viewGroup5;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup2, R.id.cancel_btn);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.f5895m = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}
