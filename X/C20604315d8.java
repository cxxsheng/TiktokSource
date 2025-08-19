package X;

import Y.ACListenerS40S0100000_2;
import android.content.Context;
import android.content.ContextWrapper;
import android.os.Bundle;
import android.util.TypedValue;
import android.view.ContextThemeWrapper;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.MutableLiveData;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.sdk.providedservices.ExternalIMServiceImpl;
import com.ss.android.ugc.aweme.im.service.IIMService;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.im.service.relations.UserActiveFetchScene;
import com.ss.android.ugc.aweme.im.service.service.IExternalContactService;
import com.ss.android.ugc.aweme.invite.model.InvitePanelConfig;
import com.ss.android.ugc.aweme.invite.multiselect.BaseViewHolder;
import com.ss.android.ugc.aweme.invite.multiselect.FamiliarInviteRecommendUserViewHolder;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.15d8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20604315d8 extends RecyclerView.Adapter<BaseViewHolder> {
    public InvitePanelConfig a;
    public Fragment b;
    public final List<C20605015dF> c = new ArrayList();
    public final Set<String> d = new LinkedHashSet();

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return ((ArrayList) this.c).size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemViewType(int i) {
        Integer num = ((C20605015dF) ((ArrayList) this.c).get(i)).LIZ;
        if (num != null) {
            return num.intValue();
        }
        return 0;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onViewAttachedToWindow(RecyclerView.ViewHolder viewHolder) {
        FamiliarInviteRecommendUserViewHolder familiarInviteRecommendUserViewHolder;
        String strP2;
        BaseViewHolder holder = (BaseViewHolder) viewHolder;
        Intrinsics.checkNotNullParameter(holder, "holder");
        super.onViewAttachedToWindow(holder);
        if ((holder instanceof FamiliarInviteRecommendUserViewHolder) && (strP2 = (familiarInviteRecommendUserViewHolder = (FamiliarInviteRecommendUserViewHolder) holder).p2()) != null && !StringsKt__StringsKt.isBlank(strP2) && this.d.add(strP2)) {
            familiarInviteRecommendUserViewHolder.r2("impression");
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        BaseViewHolder holder = (BaseViewHolder) viewHolder;
        Intrinsics.checkNotNullParameter(holder, "holder");
        holder.h2((C20605015dF) ((ArrayList) this.c).get(i));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) {
        final Context context;
        BaseViewHolder familiarInviteRecommendUserViewHolder;
        Intrinsics.checkNotNullParameter(parent, "parent");
        if (parent.getContext() instanceof ContextThemeWrapper) {
            Context context2 = parent.getContext();
            Intrinsics.checkNotNull(context2, "null cannot be cast to non-null type android.view.ContextThemeWrapper");
            context = ((ContextWrapper) context2).getBaseContext();
        } else {
            context = parent.getContext();
        }
        switch (i) {
            case 1:
                Intrinsics.checkNotNull(context);
                familiarInviteRecommendUserViewHolder = new BaseViewHolder(context) { // from class: X.15d7
                    @Override // com.ss.android.ugc.aweme.invite.multiselect.BaseViewHolder
                    public final void h2(C20605015dF c20605015dF) {
                    }

                    @Override // com.ss.android.ugc.aweme.invite.multiselect.BaseViewHolder
                    public final void j2() {
                        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.lvx);
                        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                            float fRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 8, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setBackground(C20604015d5.LIZ(fRoundToInt, fRoundToInt, fRoundToInt, fRoundToInt, -1));
                        }
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.itemView, new ACListenerS40S0100000_2(this, 3009));
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(C20604415d9.LIZ(R.layout.__res_0x7f0d1036, context));
                        Intrinsics.checkNotNullParameter(context, "ctx");
                    }
                };
                familiarInviteRecommendUserViewHolder.init();
                break;
            case 2:
                Intrinsics.checkNotNull(context);
                familiarInviteRecommendUserViewHolder = new BaseViewHolder(context) { // from class: X.15d6
                    @Override // com.ss.android.ugc.aweme.invite.multiselect.BaseViewHolder
                    public final void h2(C20605015dF c20605015dF) {
                    }

                    @Override // com.ss.android.ugc.aweme.invite.multiselect.BaseViewHolder
                    public final void j2() {
                        float f = 8;
                        this.itemView.setBackground(C20604015d5.LIZ(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), 0.0f, 0.0f, -1));
                        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.w0l);
                        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setBackground(C20604015d5.LIZIZ(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), "#0D161823"));
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new ACListenerS40S0100000_2(this, 3008));
                        }
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(C20604415d9.LIZ(R.layout.__res_0x7f0d1035, context));
                        Intrinsics.checkNotNullParameter(context, "ctx");
                    }
                };
                familiarInviteRecommendUserViewHolder.init();
                break;
            case 3:
                Intrinsics.checkNotNull(context);
                familiarInviteRecommendUserViewHolder = new C0QVN(context) { // from class: X.0QVO
                    public final String d;

                    @Override // X.C0QVN
                    public final int l2() {
                        return 0;
                    }

                    @Override // X.C0QVN
                    public final String k2() {
                        return this.d;
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(context);
                        Intrinsics.checkNotNullParameter(context, "context");
                        this.d = "最近";
                    }
                };
                familiarInviteRecommendUserViewHolder.init();
                break;
            case 4:
                Intrinsics.checkNotNull(context);
                familiarInviteRecommendUserViewHolder = new AbstractC20604515dA(context) { // from class: X.15dC
                    public final InterfaceC1082820eAv k;

                    @Override // com.ss.android.ugc.aweme.invite.multiselect.BaseViewHolder
                    public final void j2() {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.itemView, new ACListenerS40S0100000_2(this, 3007));
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(context, C20604415d9.LIZ(R.layout.__res_0x7f0d1033, context));
                        Intrinsics.checkNotNullParameter(context, "ctx");
                        this.k = ExternalIMServiceImpl.createIIMServicebyMonsterPlugin(false).getUserActiveStatusService().LJII((ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.ntz), UserActiveFetchScene.SHARE_PULL, context, true);
                    }

                    @Override // X.AbstractC20604515dA, com.ss.android.ugc.aweme.invite.multiselect.BaseViewHolder
                    public final void h2(final C20605015dF c20605015dF) {
                        InterfaceC20604815dD interfaceC20604815dD;
                        String displayName;
                        IExternalContactService contactService;
                        String value;
                        MutableLiveData<String> mutableLiveData;
                        super.h2(c20605015dF);
                        IIMService iIMService = this.i;
                        if (iIMService != null && (contactService = iIMService.getContactService()) != null) {
                            DmtTextView dmtTextView = this.e;
                            IMContact iMContact = this.h;
                            C20603415cz c20603415czI2 = i2();
                            if (c20603415czI2 == null || (mutableLiveData = c20603415czI2.b) == null || (value = mutableLiveData.getValue()) == null) {
                                value = "";
                            }
                            contactService.LJJI(dmtTextView, iMContact, value);
                        }
                        InterfaceC1082820eAv interfaceC1082820eAv = this.k;
                        if (interfaceC1082820eAv != null) {
                            interfaceC1082820eAv.LIZ(this.h, new InterfaceC781030Ude() { // from class: X.15dB
                                @Override // X.InterfaceC781030Ude
                                public final void LIZ(Pair<Boolean, String> pair) {
                                    String displayName2;
                                    boolean zBooleanValue = pair.getFirst().booleanValue();
                                    C20605015dF c20605015dF2 = c20605015dF;
                                    if (c20605015dF2 != null) {
                                        if (c20605015dF2.LIZIZ == null) {
                                            c20605015dF2.LIZIZ = new Bundle();
                                        }
                                        Bundle bundle = c20605015dF2.LIZIZ;
                                        if (bundle != null) {
                                            bundle.putBoolean("isOnline", zBooleanValue);
                                        }
                                    }
                                    C20604715dC c20604715dC = this;
                                    DmtTextView dmtTextView2 = c20604715dC.e;
                                    if (dmtTextView2 != null) {
                                        C20605015dF c20605015dF3 = c20605015dF;
                                        IMContact iMContact2 = c20604715dC.h;
                                        if (iMContact2 != null) {
                                            displayName2 = iMContact2.getDisplayName();
                                        } else {
                                            displayName2 = null;
                                        }
                                        dmtTextView2.setContentDescription(AbstractC20604515dA.k2(c20605015dF3, displayName2));
                                    }
                                }
                            });
                        }
                        ImageView imageView = this.f;
                        if (imageView != null) {
                            imageView.setSelected(m2());
                        }
                        AbstractC20604515dA.l2(c20605015dF, m2());
                        DmtTextView dmtTextView2 = this.e;
                        C2250901Cwf c2250901CwfLIZ = null;
                        if (dmtTextView2 != null) {
                            IMContact iMContact2 = this.h;
                            if (iMContact2 != null) {
                                displayName = iMContact2.getDisplayName();
                            } else {
                                displayName = null;
                            }
                            dmtTextView2.setContentDescription(AbstractC20604515dA.k2(c20605015dF, displayName));
                        }
                        InvitePanelConfig invitePanelConfig = this.a;
                        if (invitePanelConfig != null && (interfaceC20604815dD = invitePanelConfig.LJJJJJL) != null) {
                            IMContact iMContact3 = this.h;
                            if (iMContact3 != null) {
                                c2250901CwfLIZ = C20528015Ed.LIZ(iMContact3);
                            }
                            interfaceC20604815dD.LIZ(c2250901CwfLIZ);
                        }
                    }
                };
                familiarInviteRecommendUserViewHolder.init();
                break;
            case 5:
            default:
                Intrinsics.checkNotNull(context);
                familiarInviteRecommendUserViewHolder = new BaseViewHolder(context) { // from class: X.0QcM
                    @Override // com.ss.android.ugc.aweme.invite.multiselect.BaseViewHolder
                    public final void h2(C20605015dF c20605015dF) {
                    }

                    @Override // com.ss.android.ugc.aweme.invite.multiselect.BaseViewHolder
                    public final void j2() {
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(new View(context));
                        Intrinsics.checkNotNullParameter(context, "ctx");
                    }
                };
                break;
            case 6:
                Intrinsics.checkNotNull(context);
                familiarInviteRecommendUserViewHolder = new BaseViewHolder(context) { // from class: X.0QVb
                    @Override // com.ss.android.ugc.aweme.invite.multiselect.BaseViewHolder
                    public final void h2(C20605015dF c20605015dF) {
                    }

                    @Override // com.ss.android.ugc.aweme.invite.multiselect.BaseViewHolder
                    public final void j2() {
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(new FrameLayout(context));
                        Intrinsics.checkNotNullParameter(context, "ctx");
                    }
                };
                familiarInviteRecommendUserViewHolder.init();
                break;
            case 7:
                Intrinsics.checkNotNull(context);
                familiarInviteRecommendUserViewHolder = new C0QVN(context) { // from class: X.0QVP
                    public final String d;
                    public final int e;

                    @Override // X.C0QVN
                    public final String k2() {
                        return this.d;
                    }

                    @Override // X.C0QVN
                    public final int l2() {
                        return this.e;
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(context);
                        Intrinsics.checkNotNullParameter(context, "context");
                        this.d = "推荐好友";
                        this.e = 16;
                    }
                };
                familiarInviteRecommendUserViewHolder.init();
                break;
            case 8:
                Intrinsics.checkNotNull(context);
                familiarInviteRecommendUserViewHolder = new FamiliarInviteRecommendUserViewHolder(context);
                familiarInviteRecommendUserViewHolder.init();
                break;
        }
        familiarInviteRecommendUserViewHolder.a = this.a;
        familiarInviteRecommendUserViewHolder.b = this.b;
        return familiarInviteRecommendUserViewHolder;
    }
}
