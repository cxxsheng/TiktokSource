package X;

import Y.ACListenerS25S0300000_24;
import Y.ACListenerS37S0200000_24;
import android.content.Context;
import android.os.Bundle;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.DialogFragment;
import androidx.lifecycle.MutableLiveData;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.ug.UGFileUtilsKt;
import com.bytedance.dux.image.DuxImageView;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.memoryx.StringBuilderCache;
import com.facebook.drawee.view.SimpleDraweeView;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.ui.AvatarImageView;
import com.ss.android.ugc.aweme.base.ui.CircleImageView;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.bizlogic.diffusion.sharepanel.SharePanelWeChatFriendConfigSettings;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.im.IMProxy;
import com.ss.android.ugc.aweme.im.abtest.IMSharePanelMoreBtnStyleExp;
import com.ss.android.ugc.aweme.im.sdk.share.panel.FriendItemHolder;
import com.ss.android.ugc.aweme.im.sdk.share.panel.model.SocialFriendItemModel;
import com.ss.android.ugc.aweme.im.sdk.share.panel.model.SocialMoreFriendModel;
import com.ss.android.ugc.aweme.im.sdk.share.panel.model.SocialNetworkCreateGroupItemModel;
import com.ss.android.ugc.aweme.im.sdk.share.panel.model.SocialRecentItemModel;
import com.ss.android.ugc.aweme.im.sdk.share.panel.model.SocialWeChatFriendItemModel;
import com.ss.android.ugc.aweme.im.sdk.share.utils.ImSharePanelPopoverHelper;
import com.ss.android.ugc.aweme.im.service.IIMService;
import com.ss.android.ugc.aweme.im.service.experiment.ImSharePanelMoreBtnExp;
import com.ss.android.ugc.aweme.im.service.experiment.ImShareRemoveAnimatorSetting;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.im.service.service.IExternalContactService;
import com.ss.android.ugc.aweme.im.service.service.IExternalShareService;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.im.share.api.abtest.IMShareContactListRefactorExp;
import com.ss.android.ugc.aweme.kiwi.presenter.QContext;
import com.ss.android.ugc.aweme.service.RelationService;
import com.ss.android.ugc.aweme.share.viewmodel.SocialIMViewModel;
import com.ss.android.ugc.aweme.sharePlatformApi.ChannelKey;
import com.ss.android.ugc.aweme.sharePlatformApi.SceneType;
import com.ss.android.ugc.aweme.shareplatform.root.ChannelUiKey;
import com.ss.android.ugc.aweme.shareplatform.root.SharePanelModel;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import com.ss.android.ugc.aweme.sharer.ui.utils.ExtraKey;
import com.ss.android.ugc.aweme.utils.StringUtilsKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.ALambdaS908S0100000_24;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import t.TimonTransmit;

/* renamed from: X.0e93, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1081660e93 extends RecyclerView.Adapter<AbstractC1081740e9B> {
    public static final List<InterfaceC1082590eAY> h = CollectionsKt__CollectionsKt.listOf((Object[]) new SceneType[]{SceneType.landscape, SceneType.isprivate, SceneType.knowledge, SceneType.forward, SceneType.xiGua, SceneType.others});
    public final RecyclerView a;
    public final List<AbstractC1069140dor> b;
    public final SharePanelModel c;
    public final QContext d;
    public final boolean e;
    public final C1086920eHX f;
    public boolean g;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return this.b.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemViewType(int i) {
        InterfaceC1081140e8D interfaceC1081140e8DLJIIJ = this.b.get(i).LJIIJ();
        if (interfaceC1081140e8DLJIIJ == ChannelKey.IMFriend) {
            return 0;
        }
        if (interfaceC1081140e8DLJIIJ == ChannelKey.IMFriendMore) {
            return this.b.get(i).LJIIIIZZ();
        }
        if (interfaceC1081140e8DLJIIJ == ChannelKey.IMRecentFriend) {
            return 2;
        }
        if (interfaceC1081140e8DLJIIJ == ChannelKey.addWeChatFriends) {
            return 3;
        }
        if (interfaceC1081140e8DLJIIJ == ChannelKey.addFriends) {
            return 7;
        }
        if (interfaceC1081140e8DLJIIJ == ChannelKey.navo) {
            return 5;
        }
        if (interfaceC1081140e8DLJIIJ == ChannelKey.addSocialNetworkCreateGroup) {
            return 6;
        }
        return -1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onViewAttachedToWindow(RecyclerView.ViewHolder viewHolder) {
        IMContact iMContact;
        SharePackage sharePackageLIZIZ;
        HashMap<String, String> map;
        String string;
        Bundle extras;
        Bundle extras2;
        Map<String, String> mapLIZIZ;
        SocialIMViewModel socialIMViewModel;
        LinkedHashSet<AbstractC1069140dor> linkedHashSet;
        LinkedHashSet<AbstractC1069140dor> linkedHashSet2;
        SocialNetworkCreateGroupItemModel socialNetworkCreateGroupItemModel;
        String string2;
        Bundle extras3;
        AbstractC1081740e9B holder = (AbstractC1081740e9B) viewHolder;
        Intrinsics.checkNotNullParameter(holder, "holder");
        super.onViewAttachedToWindow(holder);
        if ((holder instanceof C1070290dqi) && !this.g) {
            ((C1070290dqi) holder).i2("show");
            this.g = true;
        }
        if (holder instanceof C1081690e96) {
            Object tag = holder.itemView.getTag(R.id.zzw);
            Boolean bool = Boolean.TRUE;
            if (!Intrinsics.areEqual(tag, bool)) {
                holder.itemView.setTag(R.id.zzw, bool);
                if (holder.getAdapterPosition() < this.b.size() && (this.b.get(holder.getAdapterPosition()) instanceof SocialNetworkCreateGroupItemModel)) {
                    AbstractC1069140dor abstractC1069140dor = this.b.get(holder.getAdapterPosition());
                    if ((abstractC1069140dor instanceof SocialNetworkCreateGroupItemModel) && (socialNetworkCreateGroupItemModel = (SocialNetworkCreateGroupItemModel) abstractC1069140dor) != null) {
                        IMProxy.get().getShareService().LJLZ();
                        C1849620y7h c1849620y7h = C1849620y7h.LIZ;
                        C1081890e9Q c1081890e9Q = socialNetworkCreateGroupItemModel.v;
                        SharePackage sharePackageLJJ = socialNetworkCreateGroupItemModel.LJJ();
                        String str = "";
                        if (sharePackageLJJ == null || (extras3 = sharePackageLJJ.getExtras()) == null || (string2 = extras3.getString("enter_from")) == null) {
                            string2 = "";
                        }
                        String aid = C1081400e8d.LIZ(socialNetworkCreateGroupItemModel).getAid();
                        if (aid != null) {
                            str = aid;
                        }
                        c1849620y7h.LJFF(c1081890e9Q, string2, "direct_share", str);
                    }
                }
            }
        }
        if (holder.getAdapterPosition() < this.b.size() && (this.b.get(holder.getAdapterPosition()) instanceof SocialFriendItemModel)) {
            AbstractC1069140dor abstractC1069140dor2 = this.b.get(holder.getAdapterPosition());
            Intrinsics.checkNotNull(abstractC1069140dor2, "null cannot be cast to non-null type com.ss.android.ugc.aweme.im.sdk.share.panel.model.SocialFriendItemModel");
            iMContact = ((SocialFriendItemModel) abstractC1069140dor2).v;
        } else {
            iMContact = null;
        }
        if (holder.getAdapterPosition() < this.b.size()) {
            AbstractC1069060doj abstractC1069060doj = this.c.l;
            if (abstractC1069060doj != null) {
                sharePackageLIZIZ = abstractC1069060doj.LIZIZ();
            } else {
                sharePackageLIZIZ = null;
            }
            AbstractC1069140dor abstractC1069140dor3 = this.b.get(holder.getAdapterPosition());
            SocialIMViewModel socialIMViewModel2 = (SocialIMViewModel) C1065070diI.LIZ(this.c, SocialIMViewModel.class, null);
            if (socialIMViewModel2 == null || (linkedHashSet2 = socialIMViewModel2.g) == null || !linkedHashSet2.contains(abstractC1069140dor3)) {
                if (sharePackageLIZIZ != null && (extras2 = sharePackageLIZIZ.getExtras()) != null && (mapLIZIZ = C1837340xnt.LIZIZ(extras2, "share_icon_flip_params")) != null) {
                    map = new HashMap<>(mapLIZIZ);
                } else {
                    map = null;
                }
                IExternalContactService contactService = IMProxy.get().getContactService();
                int adapterPosition = holder.getAdapterPosition();
                Aweme awemeExtractAwemeFromSharePackage = PlatformAbility.LIZIZ.getShare().extractAwemeFromSharePackage(sharePackageLIZIZ);
                boolean z = holder instanceof C1081760e9D;
                if (sharePackageLIZIZ != null && (extras = sharePackageLIZIZ.getExtras()) != null) {
                    string = extras.getString("enter_from");
                } else {
                    string = null;
                }
                contactService.LJIJJLI(adapterPosition, iMContact, awemeExtractAwemeFromSharePackage, z, string, "click_share_button", map);
            }
            if (abstractC1069140dor3 != null && (socialIMViewModel = (SocialIMViewModel) C1065070diI.LIZ(this.c, SocialIMViewModel.class, null)) != null && (linkedHashSet = socialIMViewModel.g) != null && !linkedHashSet.contains(abstractC1069140dor3)) {
                linkedHashSet.add(abstractC1069140dor3);
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, final int i) {
        final IExternalShareService shareService;
        AbstractC1081740e9B holder = (AbstractC1081740e9B) viewHolder;
        Intrinsics.checkNotNullParameter(holder, "holder");
        IMModuleTag iMModuleTag = IMModuleTag.SHARE_PANEL;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("IMViewOptAdapter onBindViewHolder: ");
        sb.append(i);
        sb.append(", ");
        sb.append(hashCode());
        sb.append(' ');
        sb.append(holder.hashCode());
        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
        holder.h2(this.b.get(i));
        IIMService iIMService = IMProxy.get();
        if (iIMService != null && (shareService = iIMService.getShareService()) != null && shareService.LJ()) {
            TimonTransmit.android_view_View_post(holder.itemView, new Runnable() { // from class: X.0e94
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    LinearLayoutManager linearLayoutManager;
                    int iFindLastVisibleItemPosition;
                    String strLIZIZ;
                    SharePackage sharePackageLIZIZ;
                    if (!shareService.LJ()) {
                        return;
                    }
                    RecyclerView recyclerView = this.a;
                    RecyclerView.LayoutManager layoutManager = null;
                    if (recyclerView != null) {
                        layoutManager = recyclerView.getLayoutManager();
                    }
                    if ((layoutManager instanceof LinearLayoutManager) && (linearLayoutManager = (LinearLayoutManager) layoutManager) != null) {
                        if (linearLayoutManager.getStackFromEnd()) {
                            iFindLastVisibleItemPosition = linearLayoutManager.findFirstVisibleItemPosition();
                        } else {
                            iFindLastVisibleItemPosition = linearLayoutManager.findLastVisibleItemPosition();
                        }
                        if (iFindLastVisibleItemPosition == i) {
                            shareService.LJLLILLLL("has_user");
                            C1847680y4Z c1847680y4Z = C1847680y4Z.LIZIZ;
                            AbstractC1069060doj abstractC1069060doj = this.c.l;
                            if (abstractC1069060doj == null || (sharePackageLIZIZ = abstractC1069060doj.LIZIZ()) == null || (strLIZIZ = C1841940xvJ.LIZIZ(sharePackageLIZIZ)) == null) {
                                strLIZIZ = "";
                            }
                            c1847680y4Z.LIZJ(1, strLIZIZ, false, null, null, Boolean.FALSE);
                        }
                    }
                }
            });
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        IMModuleTag iMModuleTag = IMModuleTag.SHARE_PANEL;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("IMViewOptAdapter onCreateViewHolder: ");
        sb.append(i);
        sb.append(", ");
        sb.append(hashCode());
        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
        if (i == 0) {
            C1088190eJa c1088190eJa = C1088190eJa.LIZIZ;
            Context context = parent.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            View viewLIZJ = c1088190eJa.LIZJ(context);
            if (viewLIZJ == null) {
                viewLIZJ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d3568, parent, false);
            }
            Intrinsics.checkNotNull(viewLIZJ);
            FriendItemHolder friendItemHolder = new FriendItemHolder(viewLIZJ, this.c, this.d, this.e, new C970203k1(C23474091p.LIZ(R.id.yn4, viewLIZJ), CollectionsKt__CollectionsJVMKt.listOf(C23474091p.LIZ(R.id.yn4, viewLIZJ))), this.f);
            friendItemHolder.f = this.a;
            return friendItemHolder;
        }
        if (i == 2) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d3391, parent, false);
            Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
            return new AbstractC1081740e9B(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, this.c, this.d, this.e, new C970203k1(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, CollectionsKt__CollectionsKt.listOf((Object[]) new View[]{C23474091p.LIZ(R.id.afr, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate), C23474091p.LIZ(R.id.bgn, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate), C23474091p.LIZ(R.id.aft, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate)}))) { // from class: X.0e9D
                public final boolean h;
                public final AvatarImageView i;
                public final AvatarImageView j;
                public final DmtTextView k;
                public final DmtTextView l;

                /* renamed from: m, reason: collision with root package name */
                public final View f2929m;

                @Override // X.AbstractC1081740e9B
                public final void h2(AbstractC1069140dor qModule) {
                    boolean z;
                    String strLIZ;
                    boolean zLIZJ;
                    String string;
                    AvatarImageView avatarImageView;
                    AvatarImageView avatarImageView2;
                    String strLIZIZ;
                    View view;
                    Intrinsics.checkNotNullParameter(qModule, "qModule");
                    super.h2(qModule);
                    if (!(qModule instanceof SocialRecentItemModel)) {
                        return;
                    }
                    SocialRecentItemModel socialRecentItemModel = (SocialRecentItemModel) qModule;
                    if (socialRecentItemModel.o == ChannelUiKey.COMMON_RECENT_BG.getKey() && (view = this.f2929m) != null) {
                        view.setBackgroundResource(R.drawable.__res_0x7f085976);
                    }
                    InterfaceC821540W4n spService = IMProxy.get().getSpService();
                    Aweme awemeLIZ = C1081350e8Y.LIZ(socialRecentItemModel.p);
                    String string2 = C1081400e8d.LIZLLL(qModule).getExtras().getString(ExtraKey.enterFrom.getValue(), "");
                    Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                    List<C1082790eAs> listLJJ = spService.LJJ(awemeLIZ, string2);
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
                    if (listLJJ != null) {
                        ArrayList arrayList = new ArrayList();
                        for (Object obj : listLJJ) {
                            C1082790eAs c1082790eAs = (C1082790eAs) obj;
                            ImSharePanelPopoverHelper imSharePanelPopoverHelper = ImSharePanelPopoverHelper.LIZ;
                            if (c1082790eAs.LIZJ() == 1) {
                                strLIZIZ = c1082790eAs.LIZLLL();
                            } else if (c1082790eAs.LIZJ() == 2) {
                                strLIZIZ = c1082790eAs.LIZIZ();
                            } else {
                                strLIZIZ = null;
                            }
                            int iLIZ = c1082790eAs.LIZ();
                            imSharePanelPopoverHelper.getClass();
                            if (!ImSharePanelPopoverHelper.LIZLLL(iLIZ, strLIZIZ)) {
                                arrayList.add(obj);
                            }
                        }
                        if ((!arrayList.isEmpty()) && (avatarImageView2 = this.i) != null) {
                            i2(avatarImageView2, (C1082790eAs) arrayList.get(0));
                        }
                        if (arrayList.size() > 1 && (avatarImageView = this.j) != null) {
                            i2(avatarImageView, (C1082790eAs) arrayList.get(1));
                        }
                    }
                    DmtTextView dmtTextView = this.k;
                    if (dmtTextView != null) {
                        C964740b6T c964740b6T = C963980b5F.LIZ;
                        if (c964740b6T.LIZJ()) {
                            string = c964740b6T.LIZIZ();
                            if (string == null) {
                                string = UGFileUtilsKt.getContext().getString(R.string.__res_0x7f11815d);
                                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                            }
                        } else if (socialRecentItemModel.v.size() < C382801Tz.LIZ()) {
                            string = UGFileUtilsKt.getContext().getString(R.string.__res_0x7f11815c, Integer.valueOf(socialRecentItemModel.v.size()));
                            Intrinsics.checkNotNull(string);
                        } else {
                            string = UGFileUtilsKt.getContext().getString(R.string.__res_0x7f11815d);
                            Intrinsics.checkNotNull(string);
                        }
                        dmtTextView.setText(string);
                    }
                    C964740b6T c964740b6T2 = C963980b5F.LIZ;
                    if (c964740b6T2.LIZJ() && (strLIZ = c964740b6T2.LIZ()) != null) {
                        DmtTextView dmtTextView2 = this.l;
                        if (dmtTextView2 != null) {
                            Object[] objArr = new Object[1];
                            List<IMContact> list = socialRecentItemModel.v;
                            ArrayList arrayList2 = new ArrayList();
                            for (Object obj2 : list) {
                                IMContact iMContact = (IMContact) obj2;
                                ArrayList<String> arrayList3 = IMShareContactListRefactorExp.LIZ;
                                if (IMShareContactListRefactorExp.LIZIZ(this.a.LJIIJ().LJIJJ)) {
                                    zLIZJ = C1856520yIp.LIZIZ(iMContact);
                                } else {
                                    ImSharePanelPopoverHelper.LIZ.getClass();
                                    zLIZJ = ImSharePanelPopoverHelper.LIZJ(iMContact);
                                }
                                if (!zLIZJ) {
                                    arrayList2.add(obj2);
                                }
                            }
                            objArr[0] = String.valueOf(arrayList2.size());
                            String str = String.format(strLIZ, Arrays.copyOf(objArr, 1));
                            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                            dmtTextView2.setText(str);
                        }
                        DmtTextView dmtTextView3 = this.l;
                        if (dmtTextView3 != null) {
                            dmtTextView3.setVisibility(0);
                        }
                    }
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.itemView, new ACListenerS37S0200000_24(qModule, this, 50));
                    if (this.h) {
                        View view2 = this.itemView;
                        if (view2 != null) {
                            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id._36f_res_0x7f0ac379);
                        }
                        C20647415k5 c20647415k5 = C20647415k5.LIZIZ;
                        if (c20647415k5.enableElderMode()) {
                            View view3 = this.itemView;
                            if (view3 != null) {
                                C20647315k4.LIZLLL(view3, null, Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 84, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))), Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 123, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))), false);
                            }
                            DmtTextView dmtTextView4 = this.k;
                            if (dmtTextView4 != null) {
                                C20647315k4.LIZJ(dmtTextView4, Float.valueOf(18.0f));
                            }
                            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                                C20647315k4.LIZLLL(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 72, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))), null, null, false);
                            }
                            AvatarImageView avatarImageView3 = this.i;
                            if (avatarImageView3 != null) {
                                C20647315k4.LIZLLL(avatarImageView3, Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 48, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))), null, null, false);
                            }
                            AvatarImageView avatarImageView4 = this.j;
                            if (avatarImageView4 != null) {
                                C20647315k4.LIZLLL(avatarImageView4, Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 48, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))), null, null, false);
                            }
                            View view4 = this.f2929m;
                            if (view4 != null) {
                                C20647315k4.LIZLLL(view4, Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 57, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))), null, null, false);
                            }
                            DmtTextView dmtTextView5 = this.l;
                            if (dmtTextView5 != null) {
                                C20647315k4.LIZJ(dmtTextView5, Float.valueOf(13.0f));
                                return;
                            }
                            return;
                        }
                        float bigFontScale = c20647415k5.getBigFontScale();
                        if (bigFontScale == 1.15f) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (z) {
                            if (c20647415k5.LIZ()) {
                                View view5 = this.itemView;
                                if (view5 != null) {
                                    C20647315k4.LIZLLL(view5, null, null, Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 101, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))), false);
                                }
                            } else {
                                View view6 = this.itemView;
                                if (view6 != null) {
                                    C20647315k4.LIZLLL(view6, null, Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 76, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))), Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 109, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))), false);
                                }
                                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                                    C20647315k4.LIZLLL(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 64, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))), null, null, false);
                                }
                                AvatarImageView avatarImageView5 = this.i;
                                if (avatarImageView5 != null) {
                                    C20647315k4.LIZLLL(avatarImageView5, Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 42, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))), null, null, false);
                                }
                                AvatarImageView avatarImageView6 = this.j;
                                if (avatarImageView6 != null) {
                                    C20647315k4.LIZLLL(avatarImageView6, Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 42, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))), null, null, false);
                                }
                                View view7 = this.f2929m;
                                if (view7 != null) {
                                    C20647315k4.LIZLLL(view7, Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 50, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))), null, null, false);
                                }
                            }
                            DmtTextView dmtTextView6 = this.k;
                            if (dmtTextView6 != null) {
                                C20647315k4.LIZJ(dmtTextView6, Float.valueOf(14.0f));
                            }
                            DmtTextView dmtTextView7 = this.l;
                            if (dmtTextView7 == null) {
                                return;
                            }
                            C20647315k4.LIZJ(dmtTextView7, Float.valueOf(12.0f));
                            return;
                        }
                        if (bigFontScale != 1.3f) {
                            return;
                        }
                        View view8 = this.itemView;
                        if (view8 != null) {
                            C20647315k4.LIZLLL(view8, null, Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 84, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))), Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 111, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))), false);
                        }
                        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                            C20647315k4.LIZLLL(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 64, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))), null, null, false);
                        }
                        AvatarImageView avatarImageView7 = this.i;
                        if (avatarImageView7 != null) {
                            C20647315k4.LIZLLL(avatarImageView7, Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 42, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))), null, null, false);
                        }
                        AvatarImageView avatarImageView8 = this.j;
                        if (avatarImageView8 != null) {
                            C20647315k4.LIZLLL(avatarImageView8, Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 42, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))), null, null, false);
                        }
                        View view9 = this.f2929m;
                        if (view9 != null) {
                            C20647315k4.LIZLLL(view9, Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 50, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))), null, null, false);
                        }
                        DmtTextView dmtTextView8 = this.k;
                        if (dmtTextView8 != null) {
                            C20647315k4.LIZJ(dmtTextView8, Float.valueOf(15.0f));
                        }
                        DmtTextView dmtTextView9 = this.l;
                        if (dmtTextView9 == null) {
                            return;
                        }
                        C20647315k4.LIZJ(dmtTextView9, Float.valueOf(13.0f));
                    }
                }

                public final void i2(AvatarImageView avatarImageView, C1082790eAs c1082790eAs) {
                    IMProxy.get().getSpService().LJI(c1082790eAs, avatarImageView);
                    IMProxy.get().getShareService().LJJJLL(avatarImageView, Boolean.FALSE, Boolean.FALSE);
                    avatarImageView.p = true;
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, mRootModel, qContext, c970203k1);
                    Intrinsics.checkNotNullParameter(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "itemView");
                    Intrinsics.checkNotNullParameter(mRootModel, "mRootModel");
                    Intrinsics.checkNotNullParameter(qContext, "qContext");
                    this.h = z;
                    this.i = (AvatarImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.afr);
                    this.j = (AvatarImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.aft);
                    this.k = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.tv_name);
                    this.l = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id._3b0_res_0x7f0abea8);
                    this.f2929m = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.bgn);
                }
            };
        }
        if (i == 3) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d3361, parent, false);
            Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2);
            return new AbstractC1081740e9B(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2, this.c, this.d, this.e, new C970203k1(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2, CollectionsKt__CollectionsJVMKt.listOf(C23474091p.LIZ(R.id.x05, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2)))) { // from class: X.0e81
                public final RemoteImageView h;
                public final TextView i;
                public final TextView j;

                @Override // X.AbstractC1081740e9B
                public final void h2(AbstractC1069140dor qModule) {
                    Intrinsics.checkNotNullParameter(qModule, "qModule");
                    if (!(qModule instanceof SocialWeChatFriendItemModel)) {
                        return;
                    }
                    super.h2(qModule);
                    RemoteImageView remoteImageView = this.h;
                    RelationService.INSTANCE.sharePanelEntryService().LJIIL();
                    remoteImageView.setActualImageResource(R.drawable.__res_0x7f0852a4);
                    this.i.setText(SharePanelWeChatFriendConfigSettings.LIZ());
                    String strLIZ = ((C1081040e83) SharePanelWeChatFriendConfigSettings.LIZIZ.getValue()).LIZ();
                    if (StringUtilsKt.isNonNullOrEmpty(strLIZ)) {
                        this.j.setVisibility(0);
                        this.j.setText(strLIZ);
                    }
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.itemView, new ACListenerS37S0200000_24(this, qModule, 47));
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    boolean z;
                    super(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2, mRootModel, qContext, c970203k1);
                    Intrinsics.checkNotNullParameter(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2, "itemView");
                    Intrinsics.checkNotNullParameter(mRootModel, "mRootModel");
                    Intrinsics.checkNotNullParameter(qContext, "qContext");
                    RemoteImageView image = (RemoteImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2, R.id.x05);
                    this.h = image;
                    TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2, R.id.x0__res_0x7f0a9cc2);
                    this.i = textView;
                    TextView textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2, R.id._33p_res_0x7f0ac30a);
                    this.j = textView2;
                    if (z) {
                        C20647415k5 c20647415k5 = C20647415k5.LIZIZ;
                        if (c20647415k5.enableElderMode()) {
                            View view = this.itemView;
                            if (view != null) {
                                C20647315k4.LIZLLL(view, null, Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 84, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))), Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 123, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))), false);
                            }
                            if (textView != null) {
                                C20647315k4.LIZJ(textView, Float.valueOf(18.0f));
                            }
                            Intrinsics.checkNotNullExpressionValue(image, "image");
                            C20647315k4.LIZLLL(image, Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 72, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))), null, null, false);
                            if (textView2 != null) {
                                C20647315k4.LIZJ(textView2, Float.valueOf(13.0f));
                                return;
                            }
                            return;
                        }
                        float bigFontScale = c20647415k5.getBigFontScale();
                        if (bigFontScale == 1.15f) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (z) {
                            if (c20647415k5.LIZ()) {
                                View view2 = this.itemView;
                                if (view2 != null) {
                                    C20647315k4.LIZLLL(view2, null, null, Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 101, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))), false);
                                }
                            } else {
                                View view3 = this.itemView;
                                if (view3 != null) {
                                    C20647315k4.LIZLLL(view3, null, Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 76, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))), Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 109, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))), false);
                                }
                                Intrinsics.checkNotNullExpressionValue(image, "image");
                                C20647315k4.LIZLLL(image, Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 64, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))), null, null, false);
                            }
                            if (textView != null) {
                                C20647315k4.LIZJ(textView, Float.valueOf(14.0f));
                            }
                            if (textView2 == null) {
                                return;
                            }
                            C20647315k4.LIZJ(textView2, Float.valueOf(12.0f));
                            return;
                        }
                        if (bigFontScale != 1.3f) {
                            return;
                        }
                        View view4 = this.itemView;
                        if (view4 != null) {
                            C20647315k4.LIZLLL(view4, null, Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 84, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))), Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 111, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))), false);
                        }
                        if (textView != null) {
                            C20647315k4.LIZJ(textView, Float.valueOf(15.0f));
                        }
                        Intrinsics.checkNotNullExpressionValue(image, "image");
                        C20647315k4.LIZLLL(image, Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 64, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))), null, null, false);
                        if (textView2 == null) {
                            return;
                        }
                        C20647315k4.LIZJ(textView2, Float.valueOf(13.0f));
                    }
                }
            };
        }
        if (i == 7) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d1c3a, parent, false);
            Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate3);
            return new C1070290dqi(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate3, this.c, this.d, this.e, new C970203k1(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate3, CollectionsKt__CollectionsKt.listOf((Object[]) new View[]{C23474091p.LIZ(R.id.x4v, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate3), C23474091p.LIZ(R.id.x4w, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate3)})));
        }
        if (i == 6) {
            final View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d3390, parent, false);
            Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate4);
            final SharePanelModel sharePanelModel = this.c;
            final QContext qContext = this.d;
            final boolean z = this.e;
            final C970203k1 c970203k1 = new C970203k1(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate4, CollectionsKt__CollectionsKt.listOf((Object[]) new View[]{C23474091p.LIZ(R.id.x05, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate4), C23474091p.LIZ(R.id.dw, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate4)}));
            return new AbstractC1081740e9B(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate4, sharePanelModel, qContext, z, c970203k1) { // from class: X.0e96
                public final DuxImageView h;
                public final DuxTextView i;
                public final AvatarImageView j;
                public final AvatarImageView k;
                public final ConstraintLayout l;

                /* renamed from: m, reason: collision with root package name */
                public final CircleImageView f2928m;
                public final DuxImageView n;

                /* JADX WARN: Removed duplicated region for block: B:17:0x004b  */
                /* JADX WARN: Removed duplicated region for block: B:26:0x0085  */
                /* JADX WARN: Removed duplicated region for block: B:30:0x00bc  */
                @Override // X.AbstractC1081740e9B
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final void h2(X.AbstractC1069140dor r6) {
                    /*
                        r5 = this;
                        java.lang.String r0 = "qModule"
                        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
                        super.h2(r6)
                        boolean r0 = r6 instanceof com.ss.android.ugc.aweme.im.sdk.share.panel.model.SocialNetworkCreateGroupItemModel
                        if (r0 != 0) goto Ld
                        return
                    Ld:
                        com.bytedance.dux.text.DuxTextView r2 = r5.i
                        android.content.Context r1 = com.bytedance.android.ug.UGFileUtilsKt.getContext()
                        r0 = 2131853619(0x7f118133, float:1.934089E38)
                        java.lang.CharSequence r0 = r1.getText(r0)
                        r2.setText(r0)
                        r0 = r6
                        com.ss.android.ugc.aweme.im.sdk.share.panel.model.SocialNetworkCreateGroupItemModel r0 = (com.ss.android.ugc.aweme.im.sdk.share.panel.model.SocialNetworkCreateGroupItemModel) r0
                        X.0e9Q r0 = r0.v
                        r2 = 0
                        if (r0 == 0) goto Lcf
                        java.lang.String r4 = r0.LIZ
                        java.lang.String r2 = r0.LIZIZ
                        r3 = 0
                        if (r4 == 0) goto L3a
                        int r0 = r4.length()
                        if (r0 == 0) goto L3a
                        if (r2 == 0) goto L3a
                        int r0 = r2.length()
                        if (r0 != 0) goto L3b
                    L3a:
                        r3 = 1
                    L3b:
                        com.ss.android.ugc.aweme.im.service.experiment.SharePanelSocialNetworkCreateGroup r0 = com.ss.android.ugc.aweme.im.service.experiment.SharePanelSocialNetworkCreateGroup.LIZ
                        r0.getClass()
                        X.0y7m r0 = com.ss.android.ugc.aweme.im.service.experiment.SharePanelSocialNetworkCreateGroup.LIZIZ()
                        int r1 = r0.LJ()
                        r0 = 3
                        if (r1 != r0) goto L85
                        if (r3 != 0) goto Lbc
                        com.bytedance.dux.image.DuxImageView r0 = r5.h
                        com.ss.android.ugc.aweme.profile.util.extensions.UtilityKotlinExtentionsKt.setVisibilityGone(r0)
                        if (r4 == 0) goto L61
                        com.ss.android.ugc.aweme.im.service.IIMService r0 = com.ss.android.ugc.aweme.im.IMProxy.get()
                        com.ss.android.ugc.aweme.im.service.service.IExternalContactService r1 = r0.getContactService()
                        com.ss.android.ugc.aweme.base.ui.AvatarImageView r0 = r5.j
                        r1.LJIIIZ(r4, r0)
                    L61:
                        if (r2 == 0) goto L70
                        com.ss.android.ugc.aweme.im.service.IIMService r0 = com.ss.android.ugc.aweme.im.IMProxy.get()
                        com.ss.android.ugc.aweme.im.service.service.IExternalContactService r1 = r0.getContactService()
                        com.ss.android.ugc.aweme.base.ui.AvatarImageView r0 = r5.k
                        r1.LJIIIZ(r2, r0)
                    L70:
                        com.bytedance.dux.image.DuxImageView r1 = r5.n
                        r0 = 2131241088(0x7f082880, float:1.809853E38)
                        r1.setImageResource(r0)
                    L78:
                        android.view.View r2 = r5.itemView
                        Y.ACListenerS25S0300000_24 r1 = new Y.ACListenerS25S0300000_24
                        r0 = 23
                        r1.<init>(r6, r6, r5, r0)
                        com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(r2, r1)
                        return
                    L85:
                        r0 = 2
                        if (r1 != r0) goto Lbc
                        if (r3 != 0) goto Lbc
                        com.bytedance.dux.image.DuxImageView r0 = r5.h
                        com.ss.android.ugc.aweme.profile.util.extensions.UtilityKotlinExtentionsKt.setVisibilityGone(r0)
                        com.ss.android.ugc.aweme.base.ui.CircleImageView r0 = r5.f2928m
                        com.ss.android.ugc.aweme.profile.util.extensions.UtilityKotlinExtentionsKt.setVisibilityGone(r0)
                        com.bytedance.dux.image.DuxImageView r0 = r5.n
                        com.ss.android.ugc.aweme.profile.util.extensions.UtilityKotlinExtentionsKt.setVisibilityGone(r0)
                        com.ss.android.ugc.aweme.im.service.IIMService r0 = com.ss.android.ugc.aweme.im.IMProxy.get()
                        com.ss.android.ugc.aweme.im.service.service.IExternalContactService r2 = r0.getContactService()
                        com.ss.android.ugc.aweme.account.service.IAccountUserService r0 = com.ss.android.ugc.aweme.account.AccountProxyService.userService()
                        java.lang.String r1 = r0.getCurUserId()
                        java.lang.String r0 = "getCurUserId(...)"
                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
                        com.ss.android.ugc.aweme.base.ui.AvatarImageView r0 = r5.j
                        r2.LJIIIZ(r1, r0)
                        com.ss.android.ugc.aweme.base.ui.AvatarImageView r1 = r5.k
                        r0 = 2131241089(0x7f082881, float:1.8098532E38)
                        r1.setActualImageResource(r0)
                        goto L78
                    Lbc:
                        com.bytedance.dux.image.DuxImageView r0 = r5.h
                        com.ss.android.ugc.aweme.profile.util.extensions.UtilityKotlinExtentionsKt.setVisibilityVisible(r0)
                        com.bytedance.dux.image.DuxImageView r1 = r5.h
                        r0 = 2131241087(0x7f08287f, float:1.8098528E38)
                        r1.setImageResource(r0)
                        androidx.constraintlayout.widget.ConstraintLayout r0 = r5.l
                        com.ss.android.ugc.aweme.profile.util.extensions.UtilityKotlinExtentionsKt.setVisibilityGone(r0)
                        goto L78
                    Lcf:
                        r4 = r2
                        goto L3a
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C1081690e96.h2(X.0dor):void");
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    int i2;
                    int i3;
                    int i4;
                    int i5;
                    int i6;
                    int i7;
                    int i8;
                    int i9;
                    int i10;
                    int i11;
                    int i12;
                    int i13;
                    int i14;
                    super(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate4, sharePanelModel, qContext, c970203k1);
                    Intrinsics.checkNotNullParameter(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate4, "itemView");
                    Intrinsics.checkNotNullParameter(sharePanelModel, "mRootModel");
                    Intrinsics.checkNotNullParameter(qContext, "qContext");
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate4, R.id.x05);
                    Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
                    DuxImageView duxImageView = (DuxImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
                    this.h = duxImageView;
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate4, R.id.x0__res_0x7f0a9cc2);
                    Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
                    DuxTextView duxTextView = (DuxTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
                    this.i = duxTextView;
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate4, R.id.dw);
                    Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
                    ConstraintLayout constraintLayout = (ConstraintLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
                    this.l = constraintLayout;
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate4, R.id.q);
                    Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
                    AvatarImageView avatarImageView = (AvatarImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
                    this.j = avatarImageView;
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate4, R.id.r);
                    Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, "findViewById(...)");
                    AvatarImageView avatarImageView2 = (AvatarImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
                    this.k = avatarImageView2;
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate4, R.id.bdz);
                    Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6, "findViewById(...)");
                    CircleImageView circleImageView = (CircleImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6;
                    this.f2928m = circleImageView;
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate4, R.id.fem);
                    Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7, "findViewById(...)");
                    DuxImageView duxImageView2 = (DuxImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7;
                    this.n = duxImageView2;
                    if (z) {
                        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.bdy);
                        C20647415k5 c20647415k5 = C20647415k5.LIZIZ;
                        if (c20647415k5.enableElderMode()) {
                            View view = this.itemView;
                            if (view != null) {
                                C20647315k4.LIZLLL(view, null, Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 84, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))), Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 123, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))), false);
                            }
                            if (duxTextView != null) {
                                C20647315k4.LIZJ(duxTextView, Float.valueOf(18.0f));
                            }
                            if (duxImageView != null) {
                                i10 = 48;
                                i9 = 23;
                                C20647315k4.LIZLLL(duxImageView, Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 72, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))), null, null, false);
                            } else {
                                i9 = 23;
                                i10 = 48;
                            }
                            if (constraintLayout != null) {
                                i11 = 18;
                                C20647315k4.LIZLLL(constraintLayout, Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 72, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))), null, null, false);
                            } else {
                                i11 = 18;
                            }
                            if (avatarImageView != null) {
                                i12 = 57;
                                i13 = 48;
                                i14 = 1;
                                C20647315k4.LIZLLL(avatarImageView, Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, i10, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))), null, null, false);
                            } else {
                                i12 = 57;
                                i13 = 48;
                                i14 = 1;
                            }
                            if (avatarImageView2 != null) {
                                C20647315k4.LIZLLL(avatarImageView2, Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(i14, i13, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))), null, null, false);
                            }
                            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8 != null) {
                                C20647315k4.LIZLLL(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8, Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(i14, i12, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))), null, null, false);
                            }
                            if (circleImageView != null) {
                                C20647315k4.LIZLLL(circleImageView, Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(i14, i9, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))), null, null, false);
                            }
                            if (duxImageView2 != null) {
                                C20647315k4.LIZLLL(duxImageView2, Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(i14, i11, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))), null, null, false);
                                return;
                            }
                            return;
                        }
                        float bigFontScale = c20647415k5.getBigFontScale();
                        if (bigFontScale == 1.15f) {
                            View view2 = this.itemView;
                            if (view2 != null) {
                                C20647315k4.LIZLLL(view2, null, Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 76, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))), Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 109, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))), false);
                            }
                            if (duxImageView != null) {
                                C20647315k4.LIZLLL(duxImageView, Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 64, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))), null, null, false);
                            }
                            if (constraintLayout != null) {
                                C20647315k4.LIZLLL(constraintLayout, Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 64, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))), null, null, false);
                            }
                            if (duxTextView != null) {
                                C20647315k4.LIZJ(duxTextView, Float.valueOf(14.0f));
                            }
                            if (avatarImageView != null) {
                                i8 = 1;
                                C20647315k4.LIZLLL(avatarImageView, Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 42, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))), null, null, false);
                            } else {
                                i8 = 1;
                            }
                            if (avatarImageView2 != null) {
                                C20647315k4.LIZLLL(avatarImageView2, Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(i8, 42, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))), null, null, false);
                            }
                            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8 != null) {
                                C20647315k4.LIZLLL(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8, Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(i8, 50, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))), null, null, false);
                            }
                            if (circleImageView != null) {
                                C20647315k4.LIZLLL(circleImageView, Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(i8, 20, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))), null, null, false);
                            }
                            if (duxImageView2 == null) {
                                return;
                            }
                            C20647315k4.LIZLLL(duxImageView2, Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(i8, 16, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))), null, null, false);
                            return;
                        }
                        if (bigFontScale != 1.3f) {
                            return;
                        }
                        View view3 = this.itemView;
                        if (view3 != null) {
                            C20647315k4.LIZLLL(view3, null, Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 84, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))), Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 119, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))), false);
                        }
                        if (duxTextView != null) {
                            C20647315k4.LIZJ(duxTextView, Float.valueOf(15.0f));
                        }
                        if (duxImageView != null) {
                            i2 = 48;
                            i3 = 1;
                            C20647315k4.LIZLLL(duxImageView, Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 72, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))), null, null, false);
                        } else {
                            i2 = 48;
                            i3 = 1;
                        }
                        if (constraintLayout != null) {
                            C20647315k4.LIZLLL(constraintLayout, Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(i3, 72, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))), null, null, false);
                        }
                        if (avatarImageView != null) {
                            Integer numValueOf = Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(i3, i2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                            i4 = 57;
                            i5 = 23;
                            i6 = 48;
                            i7 = 18;
                            C20647315k4.LIZLLL(avatarImageView, numValueOf, null, null, false);
                        } else {
                            i4 = 57;
                            i5 = 23;
                            i6 = 48;
                            i7 = 18;
                        }
                        if (avatarImageView2 != null) {
                            C20647315k4.LIZLLL(avatarImageView2, Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(i3, i6, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))), null, null, false);
                        }
                        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8 != null) {
                            C20647315k4.LIZLLL(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8, Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(i3, i4, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))), null, null, false);
                        }
                        if (circleImageView != null) {
                            C20647315k4.LIZLLL(circleImageView, Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(i3, i5, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))), null, null, false);
                        }
                        if (duxImageView2 == null) {
                            return;
                        }
                        C20647315k4.LIZLLL(duxImageView2, Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(i3, i7, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))), null, null, false);
                    }
                }
            };
        }
        if (i == ChannelUiKey.SOCIAL_HOR_COMMON_TYPE.getKey()) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d3567, parent, false);
            Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate5);
            return new AbstractC1081740e9B(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate5, this.c, this.d, this.e, new C970203k1(C23474091p.LIZ(R.id.yn4, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate5), CollectionsKt__CollectionsJVMKt.listOf(C23474091p.LIZ(R.id.yn4, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate5)))) { // from class: X.0e8a
                public int h;

                public final void j2() {
                    TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.yog);
                    textView.setText(this.b.context().getResources().getString(R.string.__res_0x7f1144ad));
                    if (Intrinsics.areEqual(ImSharePanelMoreBtnExp.LIZ().LIZJ(), Boolean.TRUE)) {
                        textView.setText(ImSharePanelMoreBtnExp.LIZ().LIZ());
                    }
                    Intrinsics.checkNotNull(textView);
                    C1081350e8Y.LIZIZ(textView);
                }

                @Override // X.AbstractC1081740e9B
                public final void h2(AbstractC1069140dor qModule) {
                    Intrinsics.checkNotNullParameter(qModule, "qModule");
                    super.h2(qModule);
                    if (!(qModule instanceof SocialMoreFriendModel)) {
                        return;
                    }
                    SocialMoreFriendModel socialMoreFriendModel = (SocialMoreFriendModel) qModule;
                    if (socialMoreFriendModel.o == ChannelUiKey.SOCIAL_HOR_COMMON_TYPE.getKey()) {
                        C1081400e8d.LIZLLL(qModule).getExtras().putBoolean("enable_new_panel_ui", true);
                        i2(socialMoreFriendModel, this.a);
                        j2();
                    } else {
                        i2(socialMoreFriendModel, this.a);
                        j2();
                    }
                }

                public final void i2(SocialMoreFriendModel socialMoreFriendModel, SharePanelModel sharePanelModel2) {
                    Integer numValueOf;
                    SimpleDraweeView simpleDraweeView = (SimpleDraweeView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.yn4);
                    if (IMSharePanelMoreBtnStyleExp.LIZ()) {
                        simpleDraweeView.setImageResource(R.drawable.__res_0x7f085994);
                    } else {
                        if (Intrinsics.areEqual(ImSharePanelMoreBtnExp.LIZ().LIZIZ(), Boolean.FALSE)) {
                            numValueOf = Integer.valueOf(R.drawable.__res_0x7f08108c);
                        } else {
                            numValueOf = null;
                        }
                        IMProxy.get().getShareService().LLFZ(simpleDraweeView, this.h, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FFFFFF"), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#0FFFFFFF"), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#161823"), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FFFFFF"), numValueOf);
                        if (simpleDraweeView == null) {
                            return;
                        }
                    }
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(simpleDraweeView, new ACListenerS25S0300000_24(this, socialMoreFriendModel, sharePanelModel2, 22));
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
                    boolean z2;
                    super(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate5, mRootModel, qContext, c970203k1);
                    Intrinsics.checkNotNullParameter(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate5, "itemView");
                    Intrinsics.checkNotNullParameter(mRootModel, "mRootModel");
                    Intrinsics.checkNotNullParameter(qContext, "qContext");
                    this.h = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 56, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                    if (z) {
                        View view = this.itemView;
                        if (view != null) {
                            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.yn4);
                        } else {
                            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
                        }
                        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.yog);
                        C20647415k5 c20647415k5 = C20647415k5.LIZIZ;
                        if (c20647415k5.enableElderMode()) {
                            View view2 = this.itemView;
                            if (view2 != null) {
                                C20647315k4.LIZLLL(view2, null, Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 84, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))), Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 123, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))), false);
                            }
                            if (textView != null) {
                                C20647315k4.LIZJ(textView, Float.valueOf(18.0f));
                            }
                            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                                C20647315k4.LIZLLL(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 72, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))), null, null, false);
                            }
                            this.h = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 72, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                            return;
                        }
                        float bigFontScale = c20647415k5.getBigFontScale();
                        if (bigFontScale == 1.15f) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        if (z2) {
                            if (!c20647415k5.LIZ()) {
                                View view3 = this.itemView;
                                if (view3 != null) {
                                    C20647315k4.LIZLLL(view3, null, null, Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 101, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))), false);
                                }
                            } else {
                                View view4 = this.itemView;
                                if (view4 != null) {
                                    C20647315k4.LIZLLL(view4, null, Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 76, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))), Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 109, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))), false);
                                }
                                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                                    C20647315k4.LIZLLL(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 64, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))), null, null, false);
                                }
                            }
                            if (textView != null) {
                                C20647315k4.LIZJ(textView, Float.valueOf(14.0f));
                            }
                            this.h = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 64, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                            return;
                        }
                        if (bigFontScale != 1.3f) {
                            return;
                        }
                        if (textView != null) {
                            C20647315k4.LIZJ(textView, Float.valueOf(15.0f));
                        }
                        View view5 = this.itemView;
                        if (view5 != null) {
                            C20647315k4.LIZLLL(view5, null, Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 84, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))), Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 111, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))), false);
                        }
                        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                            C20647315k4.LIZLLL(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 64, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))), null, null, false);
                        }
                        this.h = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 64, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                    }
                }
            };
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d356e, parent, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate6);
        return new AbstractC1081740e9B(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate6, this.c, this.d, this.e, null) { // from class: X.0e8a
            public int h;

            public final void j2() {
                TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.yog);
                textView.setText(this.b.context().getResources().getString(R.string.__res_0x7f1144ad));
                if (Intrinsics.areEqual(ImSharePanelMoreBtnExp.LIZ().LIZJ(), Boolean.TRUE)) {
                    textView.setText(ImSharePanelMoreBtnExp.LIZ().LIZ());
                }
                Intrinsics.checkNotNull(textView);
                C1081350e8Y.LIZIZ(textView);
            }

            @Override // X.AbstractC1081740e9B
            public final void h2(AbstractC1069140dor qModule) {
                Intrinsics.checkNotNullParameter(qModule, "qModule");
                super.h2(qModule);
                if (!(qModule instanceof SocialMoreFriendModel)) {
                    return;
                }
                SocialMoreFriendModel socialMoreFriendModel = (SocialMoreFriendModel) qModule;
                if (socialMoreFriendModel.o == ChannelUiKey.SOCIAL_HOR_COMMON_TYPE.getKey()) {
                    C1081400e8d.LIZLLL(qModule).getExtras().putBoolean("enable_new_panel_ui", true);
                    i2(socialMoreFriendModel, this.a);
                    j2();
                } else {
                    i2(socialMoreFriendModel, this.a);
                    j2();
                }
            }

            public final void i2(SocialMoreFriendModel socialMoreFriendModel, SharePanelModel sharePanelModel2) {
                Integer numValueOf;
                SimpleDraweeView simpleDraweeView = (SimpleDraweeView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.yn4);
                if (IMSharePanelMoreBtnStyleExp.LIZ()) {
                    simpleDraweeView.setImageResource(R.drawable.__res_0x7f085994);
                } else {
                    if (Intrinsics.areEqual(ImSharePanelMoreBtnExp.LIZ().LIZIZ(), Boolean.FALSE)) {
                        numValueOf = Integer.valueOf(R.drawable.__res_0x7f08108c);
                    } else {
                        numValueOf = null;
                    }
                    IMProxy.get().getShareService().LLFZ(simpleDraweeView, this.h, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FFFFFF"), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#0FFFFFFF"), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#161823"), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FFFFFF"), numValueOf);
                    if (simpleDraweeView == null) {
                        return;
                    }
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(simpleDraweeView, new ACListenerS25S0300000_24(this, socialMoreFriendModel, sharePanelModel2, 22));
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
                boolean z2;
                super(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate6, mRootModel, qContext, c970203k1);
                Intrinsics.checkNotNullParameter(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate6, "itemView");
                Intrinsics.checkNotNullParameter(mRootModel, "mRootModel");
                Intrinsics.checkNotNullParameter(qContext, "qContext");
                this.h = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 56, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                if (z) {
                    View view = this.itemView;
                    if (view != null) {
                        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.yn4);
                    } else {
                        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
                    }
                    TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.yog);
                    C20647415k5 c20647415k5 = C20647415k5.LIZIZ;
                    if (c20647415k5.enableElderMode()) {
                        View view2 = this.itemView;
                        if (view2 != null) {
                            C20647315k4.LIZLLL(view2, null, Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 84, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))), Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 123, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))), false);
                        }
                        if (textView != null) {
                            C20647315k4.LIZJ(textView, Float.valueOf(18.0f));
                        }
                        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                            C20647315k4.LIZLLL(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 72, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))), null, null, false);
                        }
                        this.h = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 72, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                        return;
                    }
                    float bigFontScale = c20647415k5.getBigFontScale();
                    if (bigFontScale == 1.15f) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if (z2) {
                        if (!c20647415k5.LIZ()) {
                            View view3 = this.itemView;
                            if (view3 != null) {
                                C20647315k4.LIZLLL(view3, null, null, Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 101, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))), false);
                            }
                        } else {
                            View view4 = this.itemView;
                            if (view4 != null) {
                                C20647315k4.LIZLLL(view4, null, Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 76, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))), Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 109, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))), false);
                            }
                            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                                C20647315k4.LIZLLL(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 64, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))), null, null, false);
                            }
                        }
                        if (textView != null) {
                            C20647315k4.LIZJ(textView, Float.valueOf(14.0f));
                        }
                        this.h = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 64, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                        return;
                    }
                    if (bigFontScale != 1.3f) {
                        return;
                    }
                    if (textView != null) {
                        C20647315k4.LIZJ(textView, Float.valueOf(15.0f));
                    }
                    View view5 = this.itemView;
                    if (view5 != null) {
                        C20647315k4.LIZLLL(view5, null, Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 84, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))), Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 111, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))), false);
                    }
                    if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                        C20647315k4.LIZLLL(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 64, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))), null, null, false);
                    }
                    this.h = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 64, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                }
            }
        };
    }

    public C1081660e93(RecyclerView recyclerView, List<AbstractC1069140dor> list, SharePanelModel mRootModel, QContext qContext, boolean z, C1086920eHX c1086920eHX) {
        AbstractC1069060doj abstractC1069060doj;
        DialogFragment dialogFragment;
        SocialIMViewModel socialIMViewModel;
        MutableLiveData<IMContact> mutableLiveData;
        DialogFragment dialogFragment2;
        SocialIMViewModel socialIMViewModel2;
        MutableLiveData<List<IMContact>> mutableLiveData2;
        Intrinsics.checkNotNullParameter(list, "list");
        Intrinsics.checkNotNullParameter(mRootModel, "mRootModel");
        Intrinsics.checkNotNullParameter(qContext, "qContext");
        this.a = recyclerView;
        this.b = list;
        this.c = mRootModel;
        this.d = qContext;
        this.e = z;
        this.f = c1086920eHX;
        AbstractC1069060doj abstractC1069060doj2 = mRootModel.l;
        if (abstractC1069060doj2 != null && (dialogFragment2 = abstractC1069060doj2.LIZLLL) != null && (socialIMViewModel2 = (SocialIMViewModel) C1065070diI.LIZ(mRootModel, SocialIMViewModel.class, null)) != null && (mutableLiveData2 = socialIMViewModel2.j) != null) {
            mutableLiveData2.observe(dialogFragment2, new C1081590e8w(new ALambdaS908S0100000_24(this, 521)));
        }
        if (ImShareRemoveAnimatorSetting.LIZ() && (abstractC1069060doj = mRootModel.l) != null && (dialogFragment = abstractC1069060doj.LIZLLL) != null && (socialIMViewModel = (SocialIMViewModel) C1065070diI.LIZ(mRootModel, SocialIMViewModel.class, null)) != null && (mutableLiveData = socialIMViewModel.h) != null) {
            mutableLiveData.observe(dialogFragment, new C1081590e8w(new ALambdaS908S0100000_24(this, 522)));
        }
    }
}
