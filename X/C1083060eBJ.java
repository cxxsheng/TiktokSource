package X;

import Y.ACListenerS40S0100000_2;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.lifecycle.LifecycleOwner;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.commerce.base.res.ResUtilKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.FrescoHelper;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.feed.ui.shareim.bean.FakeMoreFriendIMContact;
import com.ss.android.ugc.aweme.feed.ui.shareim.bean.VideoShareToDailyIMContact;
import com.ss.android.ugc.aweme.feed.ui.shareim.holder.HeaderViewHolder;
import com.ss.android.ugc.aweme.feed.ui.shareim.layout.IMContactDescItemLayout;
import com.ss.android.ugc.aweme.feed.ui.shareim.layout.NormalItemLayout;
import com.ss.android.ugc.aweme.im.IMProxy;
import com.ss.android.ugc.aweme.im.sdk.providedservices.ExternalIMServiceImpl;
import com.ss.android.ugc.aweme.im.sdk.relations.core.active.view.ActiveStatusViewHolderHolder;
import com.ss.android.ugc.aweme.im.service.IImUserActiveService;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.im.service.model.IMConversation;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.relations.UserActiveFetchScene;
import com.ss.android.ugc.aweme.im.service.security.IMSecurityUtils;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.ALambdaS497S0200000_24;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0eBJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1083060eBJ extends RecyclerView.Adapter<C1065603zP> {
    public final List<View> a;
    public List<IMContact> b;
    public Function4<? super View, ? super Boolean, ? super Runnable, ? super String, Unit> c;
    public final Set<IMContact> d;
    public final LinkedHashSet<IMContact> e;
    public LifecycleOwner f;

    public final int LLLLIL() {
        return ((ArrayList) this.a).size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        int size;
        List<IMContact> list = this.b;
        if (list != null) {
            size = list.size();
        } else {
            size = 0;
        }
        return size + LLLLIL();
    }

    public C1083060eBJ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = new ArrayList();
        this.d = new LinkedHashSet();
        this.e = new LinkedHashSet<>();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemViewType(int i) {
        IMContact iMContact;
        if (i < LLLLIL()) {
            return i;
        }
        List<IMContact> list = this.b;
        IMContact iMContact2 = null;
        if (list != null) {
            iMContact = list.get(i - LLLLIL());
        } else {
            iMContact = null;
        }
        if (iMContact instanceof VideoShareToDailyIMContact) {
            return 1003;
        }
        List<IMContact> list2 = this.b;
        if (list2 != null) {
            iMContact2 = list2.get(i - LLLLIL());
        }
        if (iMContact2 instanceof FakeMoreFriendIMContact) {
            return 1002;
        }
        return 1001;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onViewAttachedToWindow(RecyclerView.ViewHolder viewHolder) {
        List<IMContact> list;
        IMContact iMContact;
        C1065603zP holder = (C1065603zP) viewHolder;
        Intrinsics.checkNotNullParameter(holder, "holder");
        super.onViewAttachedToWindow(holder);
        if ((holder instanceof C1082750eAo) && (list = this.b) != null && (iMContact = list.get(holder.getAdapterPosition() - LLLLIL())) != null) {
            this.d.add(iMContact);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(final ViewGroup parent, int i) {
        View view;
        Intrinsics.checkNotNullParameter(parent, "parent");
        switch (i) {
            case 1001:
                return new C1065603zP(parent) { // from class: X.0eAo
                    public final IMContactDescItemLayout d;

                    @Override // X.C1065603zP
                    public final void i2(View view2, boolean z, Runnable runnable) {
                        Intrinsics.checkNotNullParameter(view2, "view");
                    }

                    /* JADX WARN: Illegal instructions before constructor call */
                    {
                        Intrinsics.checkNotNullParameter(parent, "parent");
                        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d08a4, parent, false);
                        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
                        super(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                        IMContactDescItemLayout iMContactDescItemLayout = (IMContactDescItemLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.fwl);
                        this.d = iMContactDescItemLayout;
                        if (iMContactDescItemLayout != null) {
                            iMContactDescItemLayout.setShareOnClick(new ALambdaS497S0200000_24(this, iMContactDescItemLayout, 109));
                        }
                    }

                    @Override // X.C1065603zP
                    public final void h2(IMContact item) {
                        InterfaceC1082820eAv interfaceC1082820eAv;
                        ActiveStatusViewHolderHolder activeStatusViewHolderHolderLJ;
                        Intrinsics.checkNotNullParameter(item, "item");
                        IMContactDescItemLayout iMContactDescItemLayout = this.d;
                        if (iMContactDescItemLayout != null) {
                            RemoteImageView remoteImageView = iMContactDescItemLayout.b;
                            if (remoteImageView != null) {
                                IMProxy.get().getGroupService().LJJJJIZL(remoteImageView, item);
                            }
                            FrescoHelper.LJIIJJI(item.getDisplayAvatar(), iMContactDescItemLayout.b);
                            StringBuilder sb = new StringBuilder();
                            Lazy lazy = IMSecurityUtils.LIZ;
                            sb.append(IMSecurityUtils.LIZ(item));
                            TextView textView = iMContactDescItemLayout.a;
                            if (textView != null) {
                                textView.setText(sb);
                            }
                            iMContactDescItemLayout.d = item;
                            if (iMContactDescItemLayout.e == null) {
                                IImUserActiveService userActiveStatusService = ExternalIMServiceImpl.createIIMServicebyMonsterPlugin(false).getUserActiveStatusService();
                                if (userActiveStatusService != null) {
                                    activeStatusViewHolderHolderLJ = userActiveStatusService.LJ((ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(iMContactDescItemLayout, R.id._4l4_res_0x7f0ac68f), UserActiveFetchScene.LONG_PRESS_PULL, iMContactDescItemLayout.getContext());
                                } else {
                                    activeStatusViewHolderHolderLJ = null;
                                }
                                iMContactDescItemLayout.e = activeStatusViewHolderHolderLJ;
                            }
                            IMContact iMContact = iMContactDescItemLayout.d;
                            if (iMContact instanceof IMUser) {
                                InterfaceC1082820eAv interfaceC1082820eAv2 = iMContactDescItemLayout.e;
                                if (interfaceC1082820eAv2 != null) {
                                    Intrinsics.checkNotNull(iMContact, "null cannot be cast to non-null type com.ss.android.ugc.aweme.im.service.model.IMUser");
                                    interfaceC1082820eAv2.LIZIZ(iMContact.getSecUid(), 0, null);
                                    return;
                                }
                                return;
                            }
                            if (!(iMContact instanceof IMConversation) || (interfaceC1082820eAv = iMContactDescItemLayout.e) == null) {
                                return;
                            }
                            Intrinsics.checkNotNull(iMContact, "null cannot be cast to non-null type com.ss.android.ugc.aweme.im.service.model.IMConversation");
                            interfaceC1082820eAv.LIZIZ(((IMConversation) iMContact).getConversationId(), 1, null);
                        }
                    }
                };
            case 1002:
                return new C1065603zP(parent) { // from class: X.044P
                    public NormalItemLayout d;

                    /* JADX WARN: Illegal instructions before constructor call */
                    {
                        Intrinsics.checkNotNullParameter(parent, "parent");
                        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d08aa, parent, false);
                        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
                        super(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                    }

                    @Override // X.C1065603zP
                    public final void h2(IMContact item) {
                        Intrinsics.checkNotNullParameter(item, "item");
                        NormalItemLayout normalItemLayout = (NormalItemLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.fwl);
                        this.d = normalItemLayout;
                        if (normalItemLayout != null) {
                            String text = ResUtilKt.getString(R.string.__res_0x7f1144ad);
                            Intrinsics.checkNotNullParameter(text, "text");
                            TextView textView = normalItemLayout.a;
                            if (textView != null) {
                                textView.setText(text);
                            }
                            ImageView imageView = normalItemLayout.b;
                            if (imageView != null) {
                                imageView.setImageResource(R.drawable.__res_0x7f0833b8);
                            }
                        }
                        NormalItemLayout normalItemLayout2 = this.d;
                        if (normalItemLayout2 != null) {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(normalItemLayout2, new ACListenerS40S0100000_2(this, 2152));
                        }
                    }
                };
            case 1003:
                return new C1082980eBB(parent);
            default:
                List<View> list = this.a;
                if (list != null && (view = (View) CollectionsKt___CollectionsKt.getOrNull(list, i)) != null) {
                    return new HeaderViewHolder(view);
                }
                return new C1065603zP(parent) { // from class: X.0eAo
                    public final IMContactDescItemLayout d;

                    @Override // X.C1065603zP
                    public final void i2(View view2, boolean z, Runnable runnable) {
                        Intrinsics.checkNotNullParameter(view2, "view");
                    }

                    /* JADX WARN: Illegal instructions before constructor call */
                    {
                        Intrinsics.checkNotNullParameter(parent, "parent");
                        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d08a4, parent, false);
                        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
                        super(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                        IMContactDescItemLayout iMContactDescItemLayout = (IMContactDescItemLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.fwl);
                        this.d = iMContactDescItemLayout;
                        if (iMContactDescItemLayout != null) {
                            iMContactDescItemLayout.setShareOnClick(new ALambdaS497S0200000_24(this, iMContactDescItemLayout, 109));
                        }
                    }

                    @Override // X.C1065603zP
                    public final void h2(IMContact item) {
                        InterfaceC1082820eAv interfaceC1082820eAv;
                        ActiveStatusViewHolderHolder activeStatusViewHolderHolderLJ;
                        Intrinsics.checkNotNullParameter(item, "item");
                        IMContactDescItemLayout iMContactDescItemLayout = this.d;
                        if (iMContactDescItemLayout != null) {
                            RemoteImageView remoteImageView = iMContactDescItemLayout.b;
                            if (remoteImageView != null) {
                                IMProxy.get().getGroupService().LJJJJIZL(remoteImageView, item);
                            }
                            FrescoHelper.LJIIJJI(item.getDisplayAvatar(), iMContactDescItemLayout.b);
                            StringBuilder sb = new StringBuilder();
                            Lazy lazy = IMSecurityUtils.LIZ;
                            sb.append(IMSecurityUtils.LIZ(item));
                            TextView textView = iMContactDescItemLayout.a;
                            if (textView != null) {
                                textView.setText(sb);
                            }
                            iMContactDescItemLayout.d = item;
                            if (iMContactDescItemLayout.e == null) {
                                IImUserActiveService userActiveStatusService = ExternalIMServiceImpl.createIIMServicebyMonsterPlugin(false).getUserActiveStatusService();
                                if (userActiveStatusService != null) {
                                    activeStatusViewHolderHolderLJ = userActiveStatusService.LJ((ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(iMContactDescItemLayout, R.id._4l4_res_0x7f0ac68f), UserActiveFetchScene.LONG_PRESS_PULL, iMContactDescItemLayout.getContext());
                                } else {
                                    activeStatusViewHolderHolderLJ = null;
                                }
                                iMContactDescItemLayout.e = activeStatusViewHolderHolderLJ;
                            }
                            IMContact iMContact = iMContactDescItemLayout.d;
                            if (iMContact instanceof IMUser) {
                                InterfaceC1082820eAv interfaceC1082820eAv2 = iMContactDescItemLayout.e;
                                if (interfaceC1082820eAv2 != null) {
                                    Intrinsics.checkNotNull(iMContact, "null cannot be cast to non-null type com.ss.android.ugc.aweme.im.service.model.IMUser");
                                    interfaceC1082820eAv2.LIZIZ(iMContact.getSecUid(), 0, null);
                                    return;
                                }
                                return;
                            }
                            if (!(iMContact instanceof IMConversation) || (interfaceC1082820eAv = iMContactDescItemLayout.e) == null) {
                                return;
                            }
                            Intrinsics.checkNotNull(iMContact, "null cannot be cast to non-null type com.ss.android.ugc.aweme.im.service.model.IMConversation");
                            interfaceC1082820eAv.LIZIZ(((IMConversation) iMContact).getConversationId(), 1, null);
                        }
                    }
                };
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        List<IMContact> list;
        IMContact iMContact;
        float f;
        InterfaceC1083080eBL interfaceC1083080eBL;
        C1065603zP holder = (C1065603zP) viewHolder;
        Intrinsics.checkNotNullParameter(holder, "holder");
        holder.a = this.c;
        holder.j2(this.f);
        if (i >= LLLLIL()) {
            Boolean boolValueOf = null;
            if (i >= LLLLIL() && i <= getItemCount() && (list = this.b) != null && (iMContact = list.get(i - LLLLIL())) != null) {
                holder.h2(iMContact);
                if (holder instanceof C1082980eBB) {
                    C1082980eBB c1082980eBB = (C1082980eBB) holder;
                    VideoShareToDailyIMContact item = (VideoShareToDailyIMContact) iMContact;
                    Intrinsics.checkNotNullParameter(item, "item");
                    Object optionAction = item.getOptionAction();
                    if ((optionAction instanceof InterfaceC1083080eBL) && (interfaceC1083080eBL = (InterfaceC1083080eBL) optionAction) != null) {
                        boolValueOf = Boolean.valueOf(interfaceC1083080eBL.canShare());
                    }
                    com.ss.android.ugc.aweme.feed.ui.masklayer2.layout.IMContactDescItemLayout iMContactDescItemLayout = c1082980eBB.d;
                    if (iMContactDescItemLayout != null) {
                        if (Intrinsics.areEqual(boolValueOf, Boolean.TRUE)) {
                            f = 1.0f;
                        } else {
                            f = 0.5f;
                        }
                        iMContactDescItemLayout.setAlpha(f);
                    }
                    com.ss.android.ugc.aweme.feed.ui.masklayer2.layout.IMContactDescItemLayout iMContactDescItemLayout2 = c1082980eBB.d;
                    if (iMContactDescItemLayout2 != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(iMContactDescItemLayout2, new ACListenerS40S0100000_2(item, 2153));
                    }
                    com.ss.android.ugc.aweme.feed.ui.masklayer2.layout.IMContactDescItemLayout iMContactDescItemLayout3 = c1082980eBB.d;
                    if (iMContactDescItemLayout3 != null) {
                        iMContactDescItemLayout3.LIZLLL(item.getV2());
                    }
                    com.ss.android.ugc.aweme.feed.ui.masklayer2.layout.IMContactDescItemLayout iMContactDescItemLayout4 = c1082980eBB.d;
                    if (iMContactDescItemLayout4 != null) {
                        iMContactDescItemLayout4.setMNeedSetPadding(false);
                    }
                }
            }
        }
    }
}
