package X;

import Y.ACListenerS3S0301000_6;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.commerce.base.string.StringUtilKt;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.ConversationCoreInfo;
import com.bytedance.im.core.model.metrics.TraceLog;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.ui.AvatarImageView;
import com.ss.android.ugc.aweme.im.sdk.components.common.BaseImComponent;
import com.ss.android.ugc.aweme.im.sdk.group.fansgroup.unreadsessions.component.PrivateChatManagerRootComponent;
import com.ss.android.ugc.aweme.im.sdk.group.fansgroup.unreadsessions.component.PrivateSessionsManageLiveDatas;
import com.ss.android.ugc.aweme.im.sdk.group.fansgroup.unreadsessions.component.SessionsManageComponent;
import com.ss.android.ugc.aweme.im.sdk.module.session.event.SessionPageEventUtils;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import java.util.ArrayList;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS850S0100000_19;
import kotlin.jvm.internal.ALambdaS853S0100000_22;
import kotlin.jvm.internal.ALambdaS859S0100000_28;
import kotlin.jvm.internal.ALambdaS860S0100000_29;
import kotlin.jvm.internal.ALambdaS867S0100000_36;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0xp2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public class C1838050xp2 extends C1859030yMs {
    public final InterfaceC1838070xp4 H0;
    public AbstractC1859050yMu L0;
    public final Lazy P0;
    public final Lazy V0;
    public final C0B7U Z;
    public final Lazy b1;
    public final Lazy g1;
    public final Lazy p1;

    @Override // X.C1859020yMr
    public final Boolean x2() {
        return Boolean.FALSE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public boolean K2() {
        MutableLiveData<InterfaceC1835920xlb> mutableLiveDataLIZ;
        InterfaceC1835920xlb value;
        FragmentActivity fragmentActivity;
        BaseImComponent baseImComponent;
        SessionsManageComponent sessionsManageComponent;
        PrivateSessionsManageLiveDatas privateSessionsManageLiveDatas;
        InterfaceC1835920xlb value2;
        Context context = this.itemView.getContext();
        String strLIZJ = null;
        if ((context instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) context) != null && (baseImComponent = (BaseImComponent) C530250Kk8.LIZIZ(fragmentActivity, PrivateChatManagerRootComponent.class).getValue()) != null && (sessionsManageComponent = (SessionsManageComponent) baseImComponent.LJIILJJIL(SessionsManageComponent.class)) != null && (privateSessionsManageLiveDatas = (PrivateSessionsManageLiveDatas) sessionsManageComponent.n.getValue()) != null) {
            mutableLiveDataLIZ = privateSessionsManageLiveDatas.LIZ();
            if (mutableLiveDataLIZ != null && (value2 = mutableLiveDataLIZ.getValue()) != null) {
                strLIZJ = value2.LIZJ();
            }
        } else {
            mutableLiveDataLIZ = null;
        }
        if (!Intrinsics.areEqual(strLIZJ, "key_important") && mutableLiveDataLIZ != null && (value = mutableLiveDataLIZ.getValue()) != null && value.LIZJ() != null) {
            return false;
        }
        return true;
    }

    @Override // X.C1859030yMs, X.C1859020yMr
    public final void h2(LifecycleOwner lifecycleOwner) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        super.h2(lifecycleOwner);
    }

    @Override // X.C1859020yMr
    public final void v2(AbstractC1859050yMu abstractC1859050yMu, AppCompatImageView appCompatImageView) {
        if (K2()) {
            C1511405p7.LIZIZ(this.a);
        } else {
            super.v2(abstractC1859050yMu, appCompatImageView);
        }
    }

    @Override // X.C1859020yMr
    public void r2(C1859600yNn params, LifecycleOwner lifecycleOwner) {
        int iLJIILIIL;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        params.LJIILIIL = "click_message_tab";
        params.LJIIJ = "chat_manage";
        AbstractC1859050yMu abstractC1859050yMu = this.y;
        int iLJIJJLI = 0;
        if (abstractC1859050yMu != null) {
            iLJIILIIL = abstractC1859050yMu.LJIILIIL();
        } else {
            iLJIILIIL = 0;
        }
        params.LJIIJJI = iLJIILIIL;
        AbstractC1859050yMu abstractC1859050yMu2 = this.y;
        if (abstractC1859050yMu2 != null) {
            iLJIJJLI = abstractC1859050yMu2.LJIJJLI();
        }
        params.LJIIL = iLJIJJLI;
        SessionPageEventUtils.LJ(params);
    }

    @Override // X.C1859030yMs, X.C1859020yMr
    public void j2(AbstractC1859050yMu abstractC1859050yMu, int i) {
        String strLJFF;
        ConversationCoreInfo coreInfo;
        ImageView imageView;
        this.L0 = abstractC1859050yMu;
        String name = null;
        if (abstractC1859050yMu != null && C1723450uqC.LIZ().LJII(abstractC1859050yMu.LJIIZILJ()) == null) {
            InterfaceC1838070xp4 interfaceC1838070xp4 = this.H0;
            String strLJIIZILJ = abstractC1859050yMu.LJIIZILJ();
            Intrinsics.checkNotNullExpressionValue(strLJIIZILJ, "getSessionID(...)");
            Conversation conversation = interfaceC1838070xp4.getConversation(strLJIIZILJ);
            if (conversation != null) {
                ArrayList arrayList = new ArrayList();
                arrayList.add(conversation);
                C20433414qf c20433414qfLIZ = C1723450uqC.LIZ();
                TraceLog traceLog = new TraceLog(System.currentTimeMillis());
                traceLog.LIZIZ("PrivateSessionManagerViewHolder_bind", true);
                c20433414qfLIZ.getClass();
                C20433614qh.LJ().M2(arrayList, "business-layer", traceLog);
            }
        }
        i2(i, abstractC1859050yMu);
        ViewStub viewStub = (ViewStub) this.g1.getValue();
        if (viewStub != null) {
            viewStub.setVisibility(0);
        }
        View view = (View) this.p1.getValue();
        if (view != null) {
            view.setVisibility(0);
        }
        InterfaceC1838070xp4 interfaceC1838070xp42 = this.H0;
        String strLJIIZILJ2 = abstractC1859050yMu.LJIIZILJ();
        Intrinsics.checkNotNullExpressionValue(strLJIIZILJ2, "getSessionID(...)");
        C964080b5P c964080b5PWz = interfaceC1838070xp42.wz(strLJIIZILJ2);
        if (c964080b5PWz != null) {
            strLJFF = c964080b5PWz.LJFF();
        } else {
            strLJFF = null;
        }
        if (StringUtilKt.isNotNullOrEmpty(strLJFF)) {
            TextView textView = (TextView) this.p1.getValue();
            if (textView != null) {
                textView.setText(strLJFF);
            }
        } else {
            View view2 = (View) this.p1.getValue();
            if (view2 != null) {
                view2.setVisibility(8);
            }
        }
        ImageView imageView2 = (ImageView) this.P0.getValue();
        if (imageView2 != null) {
            imageView2.setVisibility(8);
        }
        if (this.L0 != null && (imageView = (ImageView) this.P0.getValue()) != null) {
            imageView.setSelected(false);
        }
        View view3 = (View) this.V0.getValue();
        if (view3 != null) {
            view3.setVisibility(0);
        }
        View view4 = this.itemView;
        View view5 = (View) this.b1.getValue();
        if (view5 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view5, new ACListenerS3S0301000_6(view4, this, i, abstractC1859050yMu, 1));
        }
        AvatarImageView avatarImageView = this.b;
        if (avatarImageView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(avatarImageView, new ACListenerS3S0301000_6(view4, this, i, abstractC1859050yMu, 2));
        }
        this.f3828t.setVisibility(4);
        StringBuilder sb = StringBuilderCache.get();
        Conversation conversationG2 = G2();
        if (conversationG2 != null && (coreInfo = conversationG2.getCoreInfo()) != null) {
            name = coreInfo.getName();
        }
        sb.append(name);
        sb.append(':');
        sb.append(strLJFF);
        IMLog.LIZ(StringBuilderCache.release(sb));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1838050xp2(View view, C0B7U c0b7u, InterfaceC1838070xp4 sessionManageDataProvider) {
        ViewGroup viewGroup;
        super(view, c0b7u, "");
        Intrinsics.checkNotNullParameter(sessionManageDataProvider, "sessionManageDataProvider");
        this.Z = c0b7u;
        this.H0 = sessionManageDataProvider;
        View viewInflate = LayoutInflater.from(this.a.getContext()).inflate(R.layout.__res_0x7f0d1724, (ViewGroup) null);
        View view2 = this.a;
        if ((view2 instanceof ViewGroup) && (viewGroup = (ViewGroup) view2) != null) {
            viewGroup.addView(viewInflate, 0);
        }
        this.P0 = LazyKt__LazyJVMKt.lazy(new ALambdaS850S0100000_19(view, 505));
        this.V0 = LazyKt__LazyJVMKt.lazy(new ALambdaS853S0100000_22(view, 748));
        this.b1 = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(view, 425));
        this.g1 = LazyKt__LazyJVMKt.lazy(new ALambdaS859S0100000_28(view, 356));
        this.p1 = LazyKt__LazyJVMKt.lazy(new ALambdaS867S0100000_36(view, 512));
    }
}
