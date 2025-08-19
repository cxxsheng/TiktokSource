package X;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.activity.result.ActivityResultCaller;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.dux.window.DuxWindowAdaptManager;
import com.bytedance.dux.window.bean.BreakPointConfig;
import com.bytedance.dux.window.bean.BreakPointUpdate;
import com.bytedance.dux.window.interfaces.OnBreakPointChangeListener;
import com.bytedance.ies.ugc.aha.util.AhaUtil;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.DeleteConversationInfo;
import com.bytedance.im.core.model.IConversationListObserver;
import com.bytedance.im.core.model.IConversationObserver;
import com.bytedance.im.core.model.UpdateConversationInfo;
import com.bytedance.im.core.model.metrics.TraceLog;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.timon.scenecontext.SceneContextTracker;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.im.b2c.manager.EnterpriseModeManager;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.sdk.module.session.rips.MessagesFragment3;
import com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.interact.IMSessionInteract;
import com.ss.android.ugc.aweme.im.service.rips.SessionInteract;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.0yY9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1866020yY9 extends C1865950yY2 implements InterfaceC1866060yYD, InterfaceC1754870ves, InterfaceC1738340vED, InterfaceC1710080uUd, InterfaceC20407614mV, OnBreakPointChangeListener {
    public static InterfaceC1861910yRW p;
    public LinearLayout e;
    public FrameLayout f;
    public View g;
    public ImageView h;
    public boolean j;
    public int k;
    public Runnable l;

    /* renamed from: m, reason: collision with root package name */
    public String f3844m;
    public boolean n;
    public Observer<BreakPointUpdate> o;

    @Override // X.InterfaceC1866060yYD
    public final void WC(boolean z) {
    }

    @Override // X.C1865950yY2, X.AbstractC1866010yY8, com.ss.android.ugc.aweme.base.ui.CommonPageFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/im/sdk/module/session/rips/MessageFragmentPad";
    }

    @Override // X.C1865950yY2, X.AbstractC1866010yY8, com.ss.android.ugc.aweme.base.ui.CommonPageFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "MessageFragmentPad";
    }

    @Override // com.bytedance.im.core.model.IConversationObserver
    public final /* synthetic */ int getSortSeq() {
        return 0;
    }

    @Override // X.InterfaceC1866060yYD
    public final void lI() {
    }

    @Override // com.bytedance.im.core.model.IConversationObserver
    public final /* synthetic */ void onAddMembers(List list) {
    }

    @Override // com.bytedance.im.core.model.IConversationObserver
    public final /* synthetic */ void onCreateConversation(Conversation conversation) {
    }

    @Override // com.bytedance.im.core.model.IConversationObserver
    public final /* synthetic */ void onDissolveConversation(Conversation conversation) {
    }

    @Override // com.bytedance.im.core.model.IConversationObserver
    public final /* synthetic */ void onLeaveConversation(Conversation conversation) {
    }

    @Override // com.bytedance.im.core.model.IConversationObserver
    public final /* synthetic */ void onLoadMember2(String str, List list) {
        IConversationObserver.CC.$default$onLoadMember2(this, str, list);
    }

    @Override // com.bytedance.im.core.model.IConversationObserver
    public final /* synthetic */ void onPreloadMember(Map map) {
        IConversationObserver.CC.$default$onPreloadMember(this, map);
    }

    @Override // com.bytedance.im.core.model.IConversationListObserver
    public final /* synthetic */ void onQueryConversationPage(List list, boolean z, long j, String str, TraceLog traceLog) {
    }

    @Override // X.InterfaceC20407614mV
    public final void onRemoveConversationFromBox(Conversation conversation) {
    }

    @Override // com.bytedance.im.core.model.IConversationObserver
    public final /* synthetic */ void onRemoveMembers(List list) {
    }

    @Override // com.bytedance.im.core.model.IConversationObserver
    public final /* synthetic */ void onTopMessageUpdate(Conversation conversation) {
        IConversationObserver.CC.$default$onTopMessageUpdate(this, conversation);
    }

    @Override // com.bytedance.im.core.model.IConversationObserver
    public final /* synthetic */ void onUpdateConversation(Conversation conversation, int i) {
    }

    @Override // com.bytedance.im.core.model.IConversationObserver
    public final /* synthetic */ boolean onUpdateConversation(Conversation conversation, UpdateConversationInfo updateConversationInfo) {
        return IConversationObserver.CC.$default$onUpdateConversation(this, conversation, updateConversationInfo);
    }

    @Override // com.bytedance.im.core.model.IConversationListObserver
    public final /* synthetic */ void onUpdateConversation2(UpdateConversationInfo updateConversationInfo) {
        IConversationListObserver.CC.$default$onUpdateConversation2(this, updateConversationInfo);
    }

    @Override // X.InterfaceC20407614mV
    public final void onUpdateConversationInBox(Conversation conversation, int i) {
    }

    @Override // com.bytedance.im.core.model.IConversationObserver
    public final /* synthetic */ void onUpdateConversationInternal(Conversation conversation, int i) {
        IConversationObserver.CC.$default$onUpdateConversationInternal(this, conversation, i);
    }

    @Override // com.bytedance.im.core.model.IConversationObserver
    public final /* synthetic */ void onUpdateMembers(List list) {
    }

    @Override // com.bytedance.im.core.model.IConversationObserver
    public final /* synthetic */ void onUpdateStrangerConversation(Conversation conversation, UpdateConversationInfo updateConversationInfo) {
        IConversationObserver.CC.$default$onUpdateStrangerConversation(this, conversation, updateConversationInfo);
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, androidx.fragment.app.Fragment
    public final void onDetach() {
        super.onDetach();
    }

    @Override // X.AbstractC1866010yY8, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onPause() {
        super.onPause();
        this.n = true;
    }

    @Override // X.InterfaceC1754870ves
    public final Fragment MH() {
        return getChildFragmentManager().findFragmentByTag("chat_room_fragment");
    }

    @Override // X.InterfaceC1866060yYD
    public final void Ow() {
        InterfaceC1866060yYD interfaceC1866060yYDMV = MV();
        if (interfaceC1866060yYDMV != null) {
            interfaceC1866060yYDMV.Ow();
        }
    }

    @Override // com.ss.android.ugc.aweme.base.ui.CommonPageFragment, com.ss.android.ugc.aweme.base.ui.IBackClick
    public final boolean handleBackPress() {
        InterfaceC1866050yYC interfaceC1866050yYCNV = NV();
        if (interfaceC1866050yYCNV == null) {
            return false;
        }
        return interfaceC1866050yYCNV.HT();
    }

    @Override // X.InterfaceC1866060yYD
    public final void pn() {
        InterfaceC1866060yYD interfaceC1866060yYDMV = MV();
        if (interfaceC1866060yYDMV != null) {
            interfaceC1866060yYDMV.pn();
        }
    }

    @Override // X.InterfaceC1866060yYD
    public final void rP() {
        InterfaceC1866060yYD interfaceC1866060yYDMV = MV();
        if (interfaceC1866060yYDMV != null) {
            interfaceC1866060yYDMV.rP();
        }
    }

    public final InterfaceC1866060yYD MV() {
        ActivityResultCaller activityResultCallerFindFragmentByTag = getChildFragmentManager().findFragmentByTag("message_fragment3_real_pad_mode");
        if (activityResultCallerFindFragmentByTag instanceof InterfaceC1866060yYD) {
            return (InterfaceC1866060yYD) activityResultCallerFindFragmentByTag;
        }
        return null;
    }

    public final InterfaceC1866050yYC NV() {
        ActivityResultCaller activityResultCallerFindFragmentById = getChildFragmentManager().findFragmentById(R.id.xj1);
        if (activityResultCallerFindFragmentById instanceof InterfaceC1866050yYC) {
            return (InterfaceC1866050yYC) activityResultCallerFindFragmentById;
        }
        return null;
    }

    @Override // X.C1865950yY2, X.AbstractC1866010yY8, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onResume() {
        super.onResume();
        this.n = false;
        Runnable runnable = this.l;
        if (runnable != null) {
            runnable.run();
            this.l = null;
        }
    }

    public final void JV() {
        ViewGroup.LayoutParams layoutParams;
        ViewGroup.LayoutParams layoutParams2;
        LinearLayout linearLayout = this.e;
        if (linearLayout != null && (layoutParams2 = linearLayout.getLayoutParams()) != null && (layoutParams2 instanceof LinearLayout.LayoutParams)) {
            layoutParams2.width = 0;
            layoutParams2.height = -1;
        }
        FrameLayout frameLayout = this.f;
        if (frameLayout != null && (layoutParams = frameLayout.getLayoutParams()) != null && (layoutParams instanceof LinearLayout.LayoutParams)) {
            LinearLayout.LayoutParams layoutParams3 = (LinearLayout.LayoutParams) layoutParams;
            layoutParams3.weight = 1.0f;
            layoutParams.height = -1;
            layoutParams3.bottomMargin = 0;
        }
    }

    public final void KV() {
        ViewGroup.LayoutParams layoutParams;
        ViewGroup.LayoutParams layoutParams2;
        LinearLayout linearLayout = this.e;
        if (linearLayout != null && (layoutParams2 = linearLayout.getLayoutParams()) != null && (layoutParams2 instanceof LinearLayout.LayoutParams)) {
            layoutParams2.width = -1;
            layoutParams2.height = -1;
        }
        FrameLayout frameLayout = this.f;
        if (frameLayout != null && (layoutParams = frameLayout.getLayoutParams()) != null && (layoutParams instanceof LinearLayout.LayoutParams)) {
            layoutParams.width = 0;
            ((LinearLayout.LayoutParams) layoutParams).weight = 0.0f;
            layoutParams.height = -1;
        }
        FrameLayout frameLayout2 = this.f;
        if (frameLayout2 != null) {
            frameLayout2.requestLayout();
        }
    }

    public final void OV() {
        IV(this.j);
        int i = 0;
        if (this.j) {
            PlatformAbility.LIZIZ.getCleanMode().LIZIZ(this);
        } else if (NV() != null) {
            PlatformAbility.LIZIZ.getCleanMode().LIZ(this);
        }
        if (this.j) {
            i = this.k;
        }
        InterfaceC1866050yYC interfaceC1866050yYCNV = NV();
        if (interfaceC1866050yYCNV != null) {
            interfaceC1866050yYCNV.vN(i, this.j);
        }
        InterfaceC1866060yYD interfaceC1866060yYDMV = MV();
        if (interfaceC1866060yYDMV != null) {
            interfaceC1866060yYDMV.WC(this.j);
        }
    }

    @Override // X.AbstractC1866010yY8, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onDestroy() {
        super.onDestroy();
        this.l = null;
        p = null;
        C1837890xom.LIZ().getClass();
        C20433614qh.LJIIIZ().LLLZZ(this);
        C1723450uqC.LIZ().LJJI(this);
        DuxWindowAdaptManager duxWindowAdaptManager = DuxWindowAdaptManager.INSTANCE;
        Observer<BreakPointUpdate> observer = this.o;
        duxWindowAdaptManager.getClass();
        DuxWindowAdaptManager.LJIJ(observer);
    }

    @Override // X.InterfaceC1754870ves
    public final void Ar(String str) {
        if (str == null) {
            return;
        }
        this.f3844m = str;
    }

    @Override // X.InterfaceC1866060yYD
    public final void lg(String messageTabName) {
        Intrinsics.checkNotNullParameter(messageTabName, "messageTabName");
        InterfaceC1866060yYD interfaceC1866060yYDMV = MV();
        if (interfaceC1866060yYDMV != null) {
            interfaceC1866060yYDMV.lg(messageTabName);
        }
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, androidx.fragment.app.Fragment
    public final void onAttach(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        super.onAttach(activity);
    }

    @Override // X.C1865950yY2, X.AbstractC1866010yY8, androidx.fragment.app.Fragment
    public final void onHiddenChanged(boolean z) {
        Fragment fragment;
        Object objMV = MV();
        if ((objMV instanceof Fragment) && (fragment = (Fragment) objMV) != null) {
            fragment.onHiddenChanged(z);
        }
    }

    @Override // X.InterfaceC1866060yYD
    public final void HA(String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        PlatformAbility platformAbility = PlatformAbility.LIZIZ;
        platformAbility.getAwemeMain().h1();
        if (Intrinsics.areEqual(name, "NOTIFICATION")) {
            Runnable runnable = this.l;
            if (runnable != null) {
                runnable.run();
            }
            this.l = null;
        }
        InterfaceC1866050yYC interfaceC1866050yYCNV = NV();
        if (interfaceC1866050yYCNV != null) {
            platformAbility.getAwemeMain().h1();
            interfaceC1866050yYCNV.WM(Intrinsics.areEqual(name, "NOTIFICATION"));
        }
    }

    @Override // X.InterfaceC1754870ves
    public final void HQ(final SessionInteract interact) {
        String id;
        FrameLayout frameLayout;
        Intrinsics.checkNotNullParameter(interact, "interact");
        String str = interact.a;
        InterfaceC1861910yRW interfaceC1861910yRW = p;
        if (interfaceC1861910yRW != null) {
            id = interfaceC1861910yRW.getId();
        } else {
            id = null;
        }
        if (TextUtils.equals(str, id)) {
            return;
        }
        if ((Intrinsics.areEqual(interact.a, "fans_session") || Intrinsics.areEqual(interact.a, "interactive_session") || (interact instanceof IMSessionInteract)) && (frameLayout = this.f) != null) {
            TimonTransmit.android_view_View_post(frameLayout, new Runnable() { // from class: X.0yQt
                public CallbackRunnable _d_p;

                /* JADX WARN: Type inference failed for: r1v1, types: [X.0yQq, X.0yRW] */
                @Override // java.lang.Runnable
                public final void run() {
                    this.a.getClass();
                    InterfaceC1861910yRW interfaceC1861910yRW2 = C1866020yY9.p;
                    if (interfaceC1861910yRW2 != null) {
                        interfaceC1861910yRW2.LIZLLL();
                    }
                    IMLog2.LJIIJ(IMModuleTag.PAD_MODE, "recordClick ", null);
                    ?? r1 = new InterfaceC1861910yRW(interact) { // from class: X.0yQq
                        public final SessionInteract LIZ;

                        @Override // X.InterfaceC1861910yRW
                        public final String getId() {
                            String str2;
                            SessionInteract sessionInteract = this.LIZ;
                            if (sessionInteract == null || (str2 = sessionInteract.a) == null) {
                                return "";
                            }
                            return str2;
                        }

                        public final void LIZ() {
                            WeakReference<InterfaceC1861800yRL> weakReference;
                            InterfaceC1861800yRL interfaceC1861800yRL;
                            InterfaceC1861840yRP interfaceC1861840yRPLIZ;
                            SessionInteract sessionInteract = this.LIZ;
                            if (sessionInteract != null && (weakReference = sessionInteract.e) != null && (interfaceC1861800yRL = weakReference.get()) != null && (interfaceC1861840yRPLIZ = interfaceC1861800yRL.LIZ()) != null) {
                                interfaceC1861840yRPLIZ.LIZIZ(sessionInteract.a);
                            }
                            if (EnterpriseModeManager.LIZJ()) {
                                SessionInteract sessionInteract2 = this.LIZ;
                                if (sessionInteract2 instanceof IMSessionInteract) {
                                    ConversationExtKt.LLLII(((IMSessionInteract) sessionInteract2).LJIJI(), "a:s_pad_local_selected", ProfileManager.VERSION, true);
                                }
                            }
                        }

                        @Override // X.InterfaceC1861910yRW
                        public final void LIZLLL() {
                            WeakReference<InterfaceC1861800yRL> weakReference;
                            InterfaceC1861800yRL interfaceC1861800yRL;
                            InterfaceC1861840yRP interfaceC1861840yRPLIZ;
                            SessionInteract sessionInteract = this.LIZ;
                            if (sessionInteract != null && (weakReference = sessionInteract.e) != null && (interfaceC1861800yRL = weakReference.get()) != null && (interfaceC1861840yRPLIZ = interfaceC1861800yRL.LIZ()) != null) {
                                interfaceC1861840yRPLIZ.LIZIZ(sessionInteract.a);
                            }
                            if (EnterpriseModeManager.LIZJ()) {
                                SessionInteract sessionInteract2 = this.LIZ;
                                if (sessionInteract2 instanceof IMSessionInteract) {
                                    ConversationExtKt.LLLII(((IMSessionInteract) sessionInteract2).LJIJI(), "a:s_pad_local_selected", "0", true);
                                }
                            }
                        }

                        {
                            this.LIZ = sessionInteract;
                        }
                    };
                    C1866020yY9.p = r1;
                    r1.LIZ();
                }
            });
        }
    }

    @Override // X.InterfaceC1754870ves
    public final void bL(final String str) {
        String id;
        FrameLayout frameLayout;
        if (str == null || TextUtils.isEmpty(str)) {
            return;
        }
        InterfaceC1861910yRW interfaceC1861910yRW = p;
        if (interfaceC1861910yRW != null) {
            id = interfaceC1861910yRW.getId();
        } else {
            id = null;
        }
        if (!TextUtils.equals(str, id) && (frameLayout = this.f) != null) {
            TimonTransmit.android_view_View_post(frameLayout, new Runnable() { // from class: X.0ySQ
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.getClass();
                    InterfaceC1861910yRW interfaceC1861910yRW2 = C1866020yY9.p;
                    if (interfaceC1861910yRW2 != null) {
                        interfaceC1861910yRW2.LIZLLL();
                    }
                    C1866020yY9.p = new InterfaceC1861910yRW(str) { // from class: X.0ySP
                        public final String LIZ;

                        @Override // X.InterfaceC1861910yRW
                        public final String getId() {
                            return this.LIZ;
                        }

                        @Override // X.InterfaceC1861910yRW
                        public final void LIZLLL() {
                            Conversation conversationLJII = C1723450uqC.LIZ().LJII(this.LIZ);
                            if (conversationLJII != null) {
                                ConversationExtKt.LLLII(conversationLJII, "a:s_pad_local_selected", "0", true);
                            }
                        }

                        {
                            Intrinsics.checkNotNullParameter(cid, "cid");
                            this.LIZ = cid;
                        }
                    };
                }
            });
        }
    }

    @Override // X.InterfaceC20407614mV
    public final void onAddConversationToBox(Conversation conversation) {
        String conversationId;
        Fragment fragmentMH;
        String id = null;
        if (conversation != null) {
            conversationId = conversation.getConversationId();
        } else {
            conversationId = null;
        }
        InterfaceC1861910yRW interfaceC1861910yRW = p;
        if (interfaceC1861910yRW != null) {
            id = interfaceC1861910yRW.getId();
        }
        if (TextUtils.equals(conversationId, id) && (fragmentMH = MH()) != null) {
            HR(fragmentMH, true);
        }
    }

    @Override // X.InterfaceC20407614mV
    public final void onBatchAddConversationToBox(ArrayList<Conversation> conversations) {
        String id;
        Fragment fragmentMH;
        Intrinsics.checkNotNullParameter(conversations, "conversations");
        Iterator<Conversation> it = conversations.iterator();
        while (it.hasNext()) {
            String conversationId = it.next().getConversationId();
            InterfaceC1861910yRW interfaceC1861910yRW = p;
            if (interfaceC1861910yRW != null) {
                id = interfaceC1861910yRW.getId();
            } else {
                id = null;
            }
            if (TextUtils.equals(conversationId, id) && (fragmentMH = MH()) != null) {
                HR(fragmentMH, true);
            }
        }
    }

    public final void IV(boolean z) {
        ViewGroup.LayoutParams layoutParams;
        ViewGroup.LayoutParams layoutParams2;
        if (z) {
            LinearLayout linearLayout = this.e;
            if (linearLayout != null && (layoutParams2 = linearLayout.getLayoutParams()) != null && (layoutParams2 instanceof LinearLayout.LayoutParams)) {
                AhaUtil.Companion.getClass();
                layoutParams2.width = C1865690yXc.LIZ(390.0f);
                layoutParams2.height = -1;
            }
            FrameLayout frameLayout = this.f;
            if (frameLayout != null && (layoutParams = frameLayout.getLayoutParams()) != null && (layoutParams instanceof LinearLayout.LayoutParams)) {
                LinearLayout.LayoutParams layoutParams3 = (LinearLayout.LayoutParams) layoutParams;
                layoutParams3.weight = 1.0f;
                layoutParams.height = -1;
                layoutParams3.bottomMargin = this.k;
            }
            if (NV() != null) {
                ImageView imageView = this.h;
                if (imageView != null) {
                    imageView.setVisibility(4);
                }
            } else {
                ImageView imageView2 = this.h;
                if (imageView2 != null) {
                    imageView2.setVisibility(0);
                }
            }
            View view = this.g;
            if (view != null) {
                view.setVisibility(0);
                return;
            }
            return;
        }
        View view2 = this.g;
        if (view2 != null) {
            view2.setVisibility(8);
        }
        ImageView imageView3 = this.h;
        if (imageView3 != null) {
            imageView3.setVisibility(4);
        }
        if (NV() != null) {
            JV();
        } else {
            KV();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x009f  */
    @Override // com.bytedance.dux.window.interfaces.OnBreakPointChangeListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onChange(com.bytedance.dux.window.bean.BreakPointUpdate r9) {
        /*
            r8 = this;
            java.lang.String r0 = "breakPointUpdate"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
            com.im.platform.PlatformAbility r7 = com.im.platform.PlatformAbility.LIZIZ
            X.0vZ8 r0 = r7.getPad()
            boolean r0 = r0.LIZIZ()
            r4 = 1
            r3 = 0
            r2 = 0
            if (r0 == 0) goto L9f
            com.bytedance.dux.window.bean.AvailableWindowSize r6 = r9.getPageSize()
            com.ss.android.ugc.aweme.im.service.utils.IMModuleTag r5 = com.ss.android.ugc.aweme.im.service.utils.IMModuleTag.PAD_MODE
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "pageSize width: "
            r1.append(r0)
            float r0 = r6.getWidth()
            r1.append(r0)
            java.lang.String r0 = " height "
            r1.append(r0)
            float r0 = r6.getHeight()
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            com.ss.android.ugc.aweme.im.service.utils.IMLog2.LJIIJ(r5, r0, r3)
            float r1 = r6.getWidth()
            float r0 = r6.getHeight()
            int r0 = (r1 > r0 ? 1 : (r1 == r0 ? 0 : -1))
            if (r0 < 0) goto L9f
            float r1 = r6.getWidth()
            r0 = 1145569280(0x44480000, float:800.0)
            int r0 = (r1 > r0 ? 1 : (r1 == r0 ? 0 : -1))
            if (r0 < 0) goto L9f
            r0 = 1
        L54:
            r8.j = r0
            com.ss.android.ugc.aweme.im.service.utils.IMModuleTag r5 = com.ss.android.ugc.aweme.im.service.utils.IMModuleTag.PAD_MODE
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "onOrientationChanged call isLandsScope "
            r1.append(r0)
            boolean r0 = r8.j
            r1.append(r0)
            java.lang.String r0 = " isPause "
            r1.append(r0)
            boolean r0 = r8.n
            r1.append(r0)
            java.lang.String r0 = " isVisible "
            r1.append(r0)
            boolean r0 = r8.isVisible()
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            com.ss.android.ugc.aweme.im.service.utils.IMLog2.LJIIJ(r5, r0, r3)
            X.0yXr r1 = r7.getAwemeMain()
            androidx.fragment.app.FragmentActivity r0 = r8.getActivity()
            boolean r0 = r1.U(r0)
            if (r0 != 0) goto La1
            boolean r0 = r8.isVisible()
            if (r0 != 0) goto La1
            X.0yYI r0 = new X.0yYI
            r0.<init>()
            r8.l = r0
            return
        L9f:
            r0 = 0
            goto L54
        La1:
            boolean r0 = r8.n
            if (r0 == 0) goto Ld2
            android.app.Activity r0 = com.ss.android.ugc.aweme.utils.ActivityStack.getTopActivity()
            if (r0 == 0) goto Ld2
            java.lang.String r5 = r0.getLocalClassName()
            r1 = 2
            if (r5 == 0) goto Ld2
            java.lang.String r0 = "VideoRecordNewActivity"
            boolean r0 = kotlin.text.StringsKt.contains$default(r5, r0, r2, r1, r3)
            if (r0 == r4) goto Lca
            java.lang.String r0 = "ImPictureSwitchCameraActivity"
            boolean r0 = kotlin.text.StringsKt.contains$default(r5, r0, r2, r1, r3)
            if (r0 == r4) goto Lca
            java.lang.String r0 = "MomentActivity"
            boolean r0 = kotlin.text.StringsKt.contains$default(r5, r0, r2, r1, r3)
            if (r0 != r4) goto Ld2
        Lca:
            X.0yYH r0 = new X.0yYH
            r0.<init>()
            r8.l = r0
            return
        Ld2:
            r8.OV()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1866020yY9.onChange(com.bytedance.dux.window.bean.BreakPointUpdate):void");
    }

    @Override // com.bytedance.im.core.model.IConversationObserver
    public final void onDeleteConversation(Conversation conversation, DeleteConversationInfo deleteConversationInfo) {
        String id;
        String conversationId;
        String conversationId2;
        if (deleteConversationInfo == null) {
            return;
        }
        InterfaceC1861910yRW interfaceC1861910yRW = p;
        if (interfaceC1861910yRW != null) {
            id = interfaceC1861910yRW.getId();
        } else {
            id = null;
        }
        if (conversation != null) {
            conversationId = conversation.getConversationId();
        } else {
            conversationId = null;
        }
        if (!TextUtils.equals(id, conversationId)) {
            return;
        }
        if (deleteConversationInfo.LIZ == 2) {
            if (conversation != null) {
                conversationId2 = conversation.getConversationId();
            } else {
                conversationId2 = null;
            }
            if (!TextUtils.equals(conversationId2, this.f3844m)) {
                return;
            }
        }
        Fragment fragmentMH = MH();
        if (fragmentMH != null) {
            HR(fragmentMH, true);
            if (deleteConversationInfo.LIZ == 2) {
                this.f3844m = null;
            }
        }
    }

    @Override // X.InterfaceC1738340vED
    public final void HR(final Fragment fragment, boolean z) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        IMModuleTag iMModuleTag = IMModuleTag.PAD_MODE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("removeSecondContent fragment ");
        sb.append(fragment);
        sb.append(' ');
        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
        if (isAdded() && isVisible()) {
            try {
                FragmentTransaction fragmentTransactionBeginTransaction = getChildFragmentManager().beginTransaction();
                Intrinsics.checkNotNullExpressionValue(fragmentTransactionBeginTransaction, "beginTransaction(...)");
                if (z) {
                    fragmentTransactionBeginTransaction.setCustomAnimations(R.anim.slide_in_left, R.anim.slide_out_right);
                }
                fragmentTransactionBeginTransaction.remove(fragment);
                if (z) {
                    fragmentTransactionBeginTransaction.commitNowAllowingStateLoss();
                } else {
                    fragmentTransactionBeginTransaction.commitAllowingStateLoss();
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.mod.ses.ri.mes17", "remcon4fr", "java/lang/Exception", ProfileManager.VERSION);
                IMLog2.LIZJ(IMModuleTag.PAD_MODE, "removeContainerFragment error " + e.getMessage());
            }
        }
        FrameLayout frameLayout = this.f;
        if (frameLayout != null) {
            TimonTransmit.android_view_View_post(frameLayout, new Runnable() { // from class: X.0yYA
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    String id;
                    C1866020yY9 c1866020yY9 = this.a;
                    ActivityResultCaller activityResultCaller = fragment;
                    c1866020yY9.getClass();
                    IMLog2.LJIIJ(IMModuleTag.PAD_MODE, "onRemoveContainerFragment", null);
                    if (!c1866020yY9.j) {
                        c1866020yY9.KV();
                        PlatformAbility.LIZIZ.getCleanMode().LIZIZ(c1866020yY9);
                    } else {
                        ImageView imageView = c1866020yY9.h;
                        if (imageView != null) {
                            imageView.setVisibility(0);
                        }
                    }
                    if (c1866020yY9.j && (activityResultCaller instanceof InterfaceC1866050yYC)) {
                        String strAE = ((InterfaceC1866050yYC) activityResultCaller).AE();
                        InterfaceC1861910yRW interfaceC1861910yRW = C1866020yY9.p;
                        if (interfaceC1861910yRW != null) {
                            id = interfaceC1861910yRW.getId();
                        } else {
                            id = null;
                        }
                        if (TextUtils.equals(strAE, id)) {
                            return;
                        }
                    }
                    InterfaceC1861910yRW interfaceC1861910yRW2 = C1866020yY9.p;
                    if (interfaceC1861910yRW2 == null) {
                        return;
                    }
                    C1866020yY9.p = null;
                    interfaceC1861910yRW2.LIZLLL();
                }
            });
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v7, types: [X.0yXz] */
    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        MessagesFragment3 messagesFragment3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        this.e = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.qsy);
        this.f = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.xj0);
        this.h = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.xj3);
        this.g = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.ldx);
        C1723450uqC.LIZ().LIZ(this);
        C1837890xom.LIZ().getClass();
        C20433614qh.LJIIIZ().d3(this);
        PlatformAbility platformAbility = PlatformAbility.LIZIZ;
        int iS = platformAbility.getAwemeMain().S();
        this.k = iS;
        if (iS == 0) {
            IMLog2.LIZJ(IMModuleTag.PAD_MODE, "init bottomBarHeight is 0 backup");
            this.k = (int) UIUtils.dip2Px(view.getContext(), 50.0f);
        }
        IMModuleTag iMModuleTag = IMModuleTag.PAD_MODE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("bottomBarHeight ");
        sb.append(this.k);
        IMLog2.LIZJ(iMModuleTag, StringBuilderCache.release(sb));
        boolean zLIZIZ = platformAbility.getPad().LIZIZ();
        this.j = zLIZIZ;
        IV(zLIZIZ);
        BreakPointConfig breakPointConfig = new BreakPointConfig(view);
        DuxWindowAdaptManager.INSTANCE.getClass();
        this.o = DuxWindowAdaptManager.LIZ(breakPointConfig, this);
        if (C1754270vdu.LJI().LJIILJJIL()) {
            messagesFragment3 = new C1865920yXz();
        } else {
            messagesFragment3 = new MessagesFragment3();
        }
        messagesFragment3.lI();
        FragmentManager childFragmentManager = getChildFragmentManager();
        Intrinsics.checkNotNullExpressionValue(childFragmentManager, "getChildFragmentManager(...)");
        FragmentTransaction fragmentTransactionBeginTransaction = childFragmentManager.beginTransaction();
        Intrinsics.checkNotNullExpressionValue(fragmentTransactionBeginTransaction, "beginTransaction(...)");
        try {
            fragmentTransactionBeginTransaction.replace(R.id.qsy, messagesFragment3, "message_fragment3_real_pad_mode");
            fragmentTransactionBeginTransaction.commitAllowingStateLoss();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.mod.ses.ri.mes17", "inmefr", "java/lang/Exception", ProfileManager.VERSION);
            View view2 = getView();
            if (view2 != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.message_fragment3_container);
            } else {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("no view found for id, container: ");
            sb2.append(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            IMLog.LIZJ(StringBuilderCache.release(sb2));
            C559630LqQ.LJI(e, false, false, 14);
        }
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d1bfe, viewGroup, false);
    }

    @Override // androidx.fragment.app.Fragment
    public final void onActivityResult(int i, int i2, Intent intent) {
        boolean zPush = SceneContextTracker.push(this, "onActivityResult", "fragment");
        super.onActivityResult(i, i2, intent);
        Object objMV = MV();
        if (objMV instanceof Fragment) {
            ((Fragment) objMV).onActivityResult(i, i2, intent);
        }
        SceneContextTracker.pop(zPush);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.InterfaceC1754870ves
    public final void AS(Bundle bundle, String tag, Fragment fragment) {
        int i;
        int screenWidth;
        Intrinsics.checkNotNullParameter(tag, "tag");
        if (fragment == 0) {
            return;
        }
        IMModuleTag iMModuleTag = IMModuleTag.PAD_MODE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("addIntoSecondContainer tag ");
        sb.append(tag);
        sb.append(' ');
        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
        IMModuleTag iMModuleTag2 = IMModuleTag.ENTER_CHAT_ACTION;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("addIntoSecondContainer tag ");
        sb2.append(tag);
        IMLog2.LJIIJ(iMModuleTag2, StringBuilderCache.release(sb2), null);
        if (bundle == null) {
            bundle = new Bundle();
        }
        bundle.putBoolean("key_is_pad_mode", true);
        if (this.j) {
            i = this.k;
        } else {
            i = 0;
        }
        FrameLayout frameLayout = this.f;
        if (frameLayout != null) {
            screenWidth = frameLayout.getMeasuredWidth();
        } else {
            screenWidth = UIUtils.getScreenWidth(getContext());
        }
        bundle.putBoolean("pad_init_orientation_is_land_scope", this.j);
        bundle.putInt("pad_init_container_margin_bottom", i);
        bundle.putInt("pad_init_container_max_width", screenWidth);
        if (fragment.getArguments() != null) {
            Bundle arguments = fragment.getArguments();
            if (arguments != null) {
                arguments.putAll(bundle);
            }
        } else {
            fragment.setArguments(bundle);
        }
        FragmentManager childFragmentManager = getChildFragmentManager();
        Intrinsics.checkNotNullExpressionValue(childFragmentManager, "getChildFragmentManager(...)");
        FragmentTransaction fragmentTransactionBeginTransaction = childFragmentManager.beginTransaction();
        Intrinsics.checkNotNullExpressionValue(fragmentTransactionBeginTransaction, "beginTransaction(...)");
        fragmentTransactionBeginTransaction.replace(R.id.xj1, fragment, tag);
        fragmentTransactionBeginTransaction.commitAllowingStateLoss();
        if (fragment instanceof InterfaceC1866050yYC) {
            ((InterfaceC1866050yYC) fragment).lu(this);
        }
        if (this.j) {
            ImageView imageView = this.h;
            if (imageView != null) {
                imageView.setVisibility(4);
                return;
            }
            return;
        }
        JV();
        PlatformAbility.LIZIZ.getCleanMode().LIZ(this);
    }
}
