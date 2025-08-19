package X;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.DialogFragment;
import androidx.lifecycle.MutableLiveData;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.android.ug.legacy.deeplink.DeeplinkUtilsKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.scene.Scene;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.feed.long_press_panel.takemessage.TakeMessageServiceFactory;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.tablandguide.MobEventParamsKey;
import com.ss.android.ugc.aweme.feed.ui.masklayer2.ActionsManager;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.im.IMProxy;
import com.ss.android.ugc.aweme.im.sdk.abtest.AbImShareCandidateReduceExp;
import com.ss.android.ugc.aweme.im.sdk.abtest.AbImSharePanelRemoveWechat;
import com.ss.android.ugc.aweme.im.sdk.share.panel.model.IMShareChannelModel;
import com.ss.android.ugc.aweme.im.sdk.share.panel.model.SocialFriendItemModel;
import com.ss.android.ugc.aweme.im.sdk.share.panel.model.SocialRecentItemModel;
import com.ss.android.ugc.aweme.im.sdk.share.utils.ImSharePanelPopoverHelper;
import com.ss.android.ugc.aweme.im.service.experiment.ImShareRemoveAnimatorSetting;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.im.service.model.IMConversation;
import com.ss.android.ugc.aweme.im.service.relations.IUserActiveViewModel;
import com.ss.android.ugc.aweme.im.service.service.IExternalContactService;
import com.ss.android.ugc.aweme.im.service.service.IExternalExperimentService;
import com.ss.android.ugc.aweme.im.service.service.IImContactService;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.share.api.abtest.IMShareContactListRefactorExp;
import com.ss.android.ugc.aweme.kiwi.presenter.QContext;
import com.ss.android.ugc.aweme.refactor.douyin.share.impl.ShareExperimentImpl;
import com.ss.android.ugc.aweme.service.RelationService;
import com.ss.android.ugc.aweme.share.viewmodel.SocialIMViewModel;
import com.ss.android.ugc.aweme.sharePlatformApi.ChannelKey;
import com.ss.android.ugc.aweme.shareplatform.root.ShareChannelModel;
import com.ss.android.ugc.aweme.shareplatform.root.SharePanelModel;
import com.ss.android.ugc.aweme.shareplatform.social.SocialCoreModel;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import com.ss.android.ugc.aweme.sharer.ui.utils.ExtraKey;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.text.ParseException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS102S0400000_24;
import kotlin.jvm.internal.ALambdaS497S0200000_24;
import kotlin.jvm.internal.ALambdaS908S0100000_24;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0eAQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1082510eAQ {
    public final View LIZ;
    public final RecyclerView LIZIZ;
    public final QContext LIZJ;
    public final SharePanelModel LIZLLL;
    public final C1086920eHX LJ;
    public final String LJFF;
    public CopyOnWriteArrayList<IMShareChannelModel> LJI;
    public List<? extends IMContact> LJII;
    public IUserActiveViewModel LJIIIIZZ;

    public final void LJIIJ(C1082530eAS data) {
        Intrinsics.checkNotNullParameter(data, "data");
        if (!data.LIZJ.isEmpty()) {
            this.LIZ.setVisibility(0);
        } else {
            this.LIZ.setVisibility(8);
        }
        final RecyclerView recycleView = this.LIZIZ;
        final List<IMShareChannelModel> qUIModuleList = data.LIZJ;
        ShareChannelModel subModel = data.LIZIZ;
        List<IMContact> list = data.LIZLLL;
        Intrinsics.checkNotNullParameter(recycleView, "recycleView");
        Intrinsics.checkNotNullParameter(qUIModuleList, "qUIModuleList");
        Intrinsics.checkNotNullParameter(subModel, "subModel");
        String str = this.LJFF;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("addView qUIModuleList size ");
        sb.append(qUIModuleList.size());
        CrashlyticsWrapper.log(str, StringBuilderCache.release(sb));
        final SharePanelModel sharePanelModel = this.LIZLLL;
        if (!qUIModuleList.isEmpty()) {
            CopyOnWriteArrayList<IMShareChannelModel> copyOnWriteArrayList = new CopyOnWriteArrayList<>(qUIModuleList);
            this.LJI = copyOnWriteArrayList;
            this.LJII = list;
            LJIIIIZZ(recycleView, sharePanelModel, copyOnWriteArrayList);
            recycleView.addOnScrollListener(new RecyclerView.OnScrollListener() { // from class: X.0eAU
                @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
                public final void onScrollStateChanged(RecyclerView recyclerView, int i) {
                    MutableLiveData<Boolean> mutableLiveData;
                    Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
                    C1081060e85 c1081060e85 = (C1081060e85) C1065070diI.LIZ(sharePanelModel, C1081060e85.class, null);
                    if (c1081060e85 != null && (mutableLiveData = c1081060e85.e) != null) {
                        mutableLiveData.postValue(Boolean.TRUE);
                    }
                    super.onScrollStateChanged(recyclerView, i);
                    C1082510eAQ c1082510eAQ = this;
                    List<IMShareChannelModel> list2 = qUIModuleList;
                    RecyclerView recyclerView2 = recycleView;
                    SharePanelModel sharePanelModel2 = sharePanelModel;
                    c1082510eAQ.getClass();
                    C1082510eAQ.LJFF(recyclerView2, sharePanelModel2, list2);
                }
            });
            ThreadUtils.LIZJ(350L, new Runnable() { // from class: X.0eAV
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    C1082510eAQ c1082510eAQ = this;
                    List<IMShareChannelModel> list2 = qUIModuleList;
                    RecyclerView recyclerView = recycleView;
                    SharePanelModel sharePanelModel2 = sharePanelModel;
                    c1082510eAQ.getClass();
                    C1082510eAQ.LJFF(recyclerView, sharePanelModel2, list2);
                }
            });
        }
        this.LIZLLL.LJIIJJI().LIZ();
    }

    public static List LJ(SharePanelModel sharePanelModel, List list) {
        boolean zLIZJ;
        boolean zLIZJ2;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            IMShareChannelModel iMShareChannelModel = (IMShareChannelModel) obj;
            if (iMShareChannelModel instanceof SocialFriendItemModel) {
                ArrayList<String> arrayList2 = IMShareContactListRefactorExp.LIZ;
                if (IMShareContactListRefactorExp.LIZIZ(sharePanelModel.LJIIJ().LJIJJ)) {
                    zLIZJ = C1856520yIp.LIZIZ(((SocialFriendItemModel) iMShareChannelModel).v);
                } else {
                    ImSharePanelPopoverHelper imSharePanelPopoverHelper = ImSharePanelPopoverHelper.LIZ;
                    IMContact iMContact = ((SocialFriendItemModel) iMShareChannelModel).v;
                    imSharePanelPopoverHelper.getClass();
                    zLIZJ = ImSharePanelPopoverHelper.LIZJ(iMContact);
                }
                if (!zLIZJ) {
                    arrayList.add(obj);
                }
            } else {
                if (iMShareChannelModel instanceof SocialRecentItemModel) {
                    List<IMContact> list2 = ((SocialRecentItemModel) iMShareChannelModel).v;
                    ArrayList arrayList3 = new ArrayList();
                    for (Object obj2 : list2) {
                        IMContact iMContact2 = (IMContact) obj2;
                        ArrayList<String> arrayList4 = IMShareContactListRefactorExp.LIZ;
                        if (IMShareContactListRefactorExp.LIZIZ(sharePanelModel.LJIIJ().LJIJJ)) {
                            zLIZJ2 = C1856520yIp.LIZIZ(iMContact2);
                        } else {
                            ImSharePanelPopoverHelper.LIZ.getClass();
                            zLIZJ2 = ImSharePanelPopoverHelper.LIZJ(iMContact2);
                        }
                        if (!zLIZJ2) {
                            arrayList3.add(obj2);
                        }
                    }
                    if (arrayList3.size() <= 1) {
                    }
                }
                arrayList.add(obj);
            }
        }
        return CollectionsKt___CollectionsKt.toList(arrayList);
    }

    public static List LIZLLL(List list, SocialCoreModel socialCoreModel, SharePanelModel sharePanelModel) {
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        int i = 0;
        while (it.hasNext()) {
            arrayList.add(LIZJ((IMContact) it.next(), socialCoreModel, sharePanelModel, "", i));
            i++;
        }
        return CollectionsKt___CollectionsKt.toMutableList((Collection) arrayList);
    }

    public static int LJI(SocialCoreModel socialCoreModel, Aweme aweme, int i) {
        if (!((Boolean) AbImSharePanelRemoveWechat.LIZ.getValue()).booleanValue()) {
            RelationService relationService = RelationService.INSTANCE;
            if (relationService.sharePanelEntryService().LJI()) {
                if ((!(socialCoreModel.p instanceof C1082940eB7) || relationService.sharePanelEntryService().LJIIIZ(aweme)) && IMProxy.get().getContactService().LJJIII("getAddWechatFriendInsertIndex") <= 5 && !AbImShareCandidateReduceExp.LIZ().LIZ()) {
                    return Math.min(relationService.abService().LJIIJJI(), i);
                }
                return -1;
            }
            return -1;
        }
        return -1;
    }

    public final void LJII(IMContact iMContact, Aweme aweme, SharePackage sharePackage) {
        String string;
        String string2;
        Bundle extras;
        String string3;
        Bundle extras2;
        Bundle extras3;
        Bundle extras4;
        if (sharePackage != null && (extras4 = sharePackage.getExtras()) != null) {
            DeeplinkUtilsKt.put(extras4, "recent_share", ProfileManager.VERSION);
        }
        InterfaceC945000aad interfaceC945000aad = new InterfaceC945000aad() { // from class: X.0eAW
            @Override // X.InterfaceC945000aad
            public final void dismiss(String str) {
            }

            @Override // X.InterfaceC945000aad
            public final Context getContext() {
                return this.a.LIZJ.context();
            }
        };
        String str = "";
        if (sharePackage == null || (extras3 = sharePackage.getExtras()) == null || (string = extras3.getString(ExtraKey.enterFrom.getValue(), "")) == null) {
            string = "";
        }
        if (sharePackage == null || (extras2 = sharePackage.getExtras()) == null || (string2 = extras2.getString("enter_method", "")) == null) {
            string2 = "";
        }
        Context context = this.LIZJ.context();
        if (sharePackage != null && (extras = sharePackage.getExtras()) != null && (string3 = extras.getString(Scene.SCENE_SERVICE, "")) != null) {
            str = string3;
        }
        TakeMessageServiceFactory.LIZ().LIZLLL(iMContact, this.LIZJ.context(), sharePackage, new ActionsManager(interfaceC945000aad, aweme, string, "", string2, context, str, "", "", null, null, null, 3584));
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x00a9  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00ca A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIIIIZZ(androidx.recyclerview.widget.RecyclerView r15, com.ss.android.ugc.aweme.shareplatform.root.SharePanelModel r16, java.util.List r17) {
        /*
            r14 = this;
            java.util.ArrayList r6 = new java.util.ArrayList
            r6.<init>()
            r0 = r17
            r7 = r16
            java.util.List r0 = LJ(r7, r0)
            java.util.Iterator r5 = r0.iterator()
            r3 = 1
            r4 = 1
        L13:
            boolean r0 = r5.hasNext()
            if (r0 == 0) goto L35
            java.lang.Object r2 = r5.next()
            com.ss.android.ugc.aweme.shareplatform.root.ShareChannelModel r2 = (com.ss.android.ugc.aweme.shareplatform.root.ShareChannelModel) r2
            if (r2 == 0) goto L2f
            X.0e8D r1 = r2.LJIIJ()
            com.ss.android.ugc.aweme.sharePlatformApi.ChannelKey r0 = com.ss.android.ugc.aweme.sharePlatformApi.ChannelKey.IMFriend
            if (r1 != r0) goto L2f
            boolean r0 = r2 instanceof com.ss.android.ugc.aweme.im.sdk.share.panel.model.SocialFriendItemModel
            if (r0 == 0) goto L2f
            r2.l = r4
        L2f:
            int r4 = r4 + 1
            r6.add(r2)
            goto L13
        L35:
            X.0e93 r4 = new X.0e93
            com.ss.android.ugc.aweme.kiwi.presenter.QContext r8 = r14.LIZJ
            boolean r9 = r7.c
            X.0eHX r10 = r14.LJ
            r5 = r15
            r4.<init>(r5, r6, r7, r8, r9, r10)
            r1 = 0
            r5.setAdapter(r1)
            r5.setAdapter(r4)
            com.ss.android.ugc.aweme.im.service.IIMService r0 = com.ss.android.ugc.aweme.im.IMProxy.get()
            com.ss.android.ugc.aweme.im.service.service.IExternalShareService r0 = r0.getShareService()
            X.0lUq r0 = r0.LJZ(r3)
            r5.setItemAnimator(r0)
            com.im.platform.PlatformAbility r0 = com.im.platform.PlatformAbility.LIZIZ
            com.im.platform.aweme.ug.IShareAbility r0 = r0.getShare()
            boolean r0 = r0.supportAutoSelectContact()
            if (r0 == 0) goto Ld1
            X.0doj r0 = r7.l
            if (r0 == 0) goto Ld1
            com.ss.android.ugc.aweme.sharer.ui.SharePackage r0 = r0.LIZIZ()
            if (r0 == 0) goto Ld1
            android.os.Bundle r2 = r0.getExtras()
            if (r2 == 0) goto Ld1
            java.lang.String r0 = "inject_contacts"
            java.lang.String r2 = r2.getString(r0)
            if (r2 == 0) goto Ld1
            java.util.Iterator r5 = r6.iterator()
            r12 = 0
        L80:
            boolean r0 = r5.hasNext()
            if (r0 == 0) goto Ld1
            java.lang.Object r4 = r5.next()
            int r3 = r12 + 1
            if (r12 >= 0) goto L91
            kotlin.collections.CollectionsKt.throwIndexOverflow()
        L91:
            X.0dor r4 = (X.AbstractC1069140dor) r4
            boolean r0 = r4 instanceof com.ss.android.ugc.aweme.im.sdk.share.panel.model.SocialFriendItemModel
            if (r0 == 0) goto Lce
            com.ss.android.ugc.aweme.im.sdk.share.panel.model.SocialFriendItemModel r4 = (com.ss.android.ugc.aweme.im.sdk.share.panel.model.SocialFriendItemModel) r4
            if (r4 == 0) goto Lce
            com.ss.android.ugc.aweme.im.service.model.IMContact r11 = r4.v
            if (r11 == 0) goto Lcf
            java.lang.String r0 = r11.getSingleId()
        La3:
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r2)
            if (r0 == 0) goto Lca
            java.lang.Class<com.ss.android.ugc.aweme.share.viewmodel.SocialIMViewModel> r0 = com.ss.android.ugc.aweme.share.viewmodel.SocialIMViewModel.class
            androidx.lifecycle.ViewModel r0 = X.C1065070diI.LIZ(r7, r0, r1)
            com.ss.android.ugc.aweme.share.viewmodel.SocialIMViewModel r0 = (com.ss.android.ugc.aweme.share.viewmodel.SocialIMViewModel) r0
            if (r0 == 0) goto Lb6
            r0.Yk1(r11, r12)
        Lb6:
            androidx.recyclerview.widget.RecyclerView r0 = r14.LIZIZ
            android.content.Context r8 = r0.getContext()
            androidx.fragment.app.Fragment r9 = r7.f
            X.0doj r0 = r7.l
            if (r0 == 0) goto Lcc
            com.ss.android.ugc.aweme.sharer.ui.SharePackage r10 = r0.LIZIZ()
        Lc6:
            r13 = 1
            X.C1082360eAB.LIZ(r8, r9, r10, r11, r12, r13)
        Lca:
            r12 = r3
            goto L80
        Lcc:
            r10 = r1
            goto Lc6
        Lce:
            r11 = r1
        Lcf:
            r0 = r1
            goto La3
        Ld1:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1082510eAQ.LJIIIIZZ(androidx.recyclerview.widget.RecyclerView, com.ss.android.ugc.aweme.shareplatform.root.SharePanelModel, java.util.List):void");
    }

    public static void LJFF(RecyclerView recyclerView, SharePanelModel sharePanelModel, List list) {
        C1081060e85 c1081060e85;
        C1081060e85 c1081060e852;
        C1081060e85 c1081060e853;
        C1081060e85 c1081060e854;
        String secUid;
        C1081060e85 c1081060e855;
        C1081060e85 c1081060e856;
        RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
        Intrinsics.checkNotNull(layoutManager, "null cannot be cast to non-null type androidx.recyclerview.widget.LinearLayoutManager");
        int iFindFirstVisibleItemPosition = ((LinearLayoutManager) layoutManager).findFirstVisibleItemPosition();
        RecyclerView.LayoutManager layoutManager2 = recyclerView.getLayoutManager();
        Intrinsics.checkNotNull(layoutManager2, "null cannot be cast to non-null type androidx.recyclerview.widget.LinearLayoutManager");
        int iFindLastVisibleItemPosition = ((LinearLayoutManager) layoutManager2).findLastVisibleItemPosition();
        if (iFindFirstVisibleItemPosition < 0 || iFindLastVisibleItemPosition < 0 || list == null || list.isEmpty() || list.size() <= iFindLastVisibleItemPosition || iFindFirstVisibleItemPosition > iFindLastVisibleItemPosition) {
            return;
        }
        while (true) {
            IMShareChannelModel iMShareChannelModel = (IMShareChannelModel) list.get(iFindFirstVisibleItemPosition);
            InterfaceC1081140e8D interfaceC1081140e8DLJIIJ = iMShareChannelModel.LJIIJ();
            ChannelKey channelKey = ChannelKey.IMFriend;
            if (interfaceC1081140e8DLJIIJ == channelKey && (iMShareChannelModel instanceof SocialFriendItemModel)) {
                SocialFriendItemModel socialFriendItemModel = (SocialFriendItemModel) iMShareChannelModel;
                IMContact iMContact = socialFriendItemModel.v;
                if (iMContact != null && (c1081060e856 = (C1081060e85) C1065070diI.LIZ(sharePanelModel, C1081060e85.class, null)) != null && !((ArrayList) c1081060e856.i).contains(iMContact)) {
                    ((ArrayList) c1081060e856.i).add(iMContact);
                }
                IMContact iMContact2 = socialFriendItemModel.v;
                if (iMContact2 != null && (secUid = iMContact2.getSecUid()) != null && (c1081060e855 = (C1081060e85) C1065070diI.LIZ(sharePanelModel, C1081060e85.class, null)) != null) {
                    c1081060e855.Yk1(secUid);
                }
                IMContact iMContact3 = socialFriendItemModel.v;
                if (iMContact3 != null) {
                    if (iMContact3 instanceof IMConversation) {
                        String conversationId = ((IMConversation) iMContact3).getConversationId();
                        if (conversationId != null && (c1081060e854 = (C1081060e85) C1065070diI.LIZ(sharePanelModel, C1081060e85.class, null)) != null) {
                            c1081060e854.Yk1(conversationId);
                        }
                    } else {
                        String secUid2 = iMContact3.getSecUid();
                        if (secUid2 != null && (c1081060e853 = (C1081060e85) C1065070diI.LIZ(sharePanelModel, C1081060e85.class, null)) != null) {
                            c1081060e853.Yk1(secUid2);
                        }
                    }
                }
            }
            if (iMShareChannelModel instanceof SocialRecentItemModel) {
                SocialRecentItemModel socialRecentItemModel = (SocialRecentItemModel) iMShareChannelModel;
                if (socialRecentItemModel.w == ChannelKey.IMRecentFriend && (c1081060e852 = (C1081060e85) C1065070diI.LIZ(sharePanelModel, C1081060e85.class, null)) != null) {
                    c1081060e852.Yk1(socialRecentItemModel.w.getValue());
                }
            }
            if ((iMShareChannelModel instanceof SocialFriendItemModel) && (c1081060e85 = (C1081060e85) C1065070diI.LIZ(sharePanelModel, C1081060e85.class, null)) != null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("setVisibleActions model key ");
                sb.append(iMShareChannelModel.LJIIJ().getValue());
                CrashlyticsWrapper.log("ShareDialogViewModel", StringBuilderCache.release(sb));
                if (!((ArrayList) c1081060e85.g).contains(iMShareChannelModel.LJIIJ().getValue()) && iMShareChannelModel.LJIIJ() != channelKey) {
                    ((ArrayList) c1081060e85.g).add(iMShareChannelModel.LJIIJ().getValue());
                }
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("setVisibleActions visible action list size ");
                sb2.append(((ArrayList) c1081060e85.g).size());
                sb2.append(" visible msg list ");
                sb2.append(((ArrayList) c1081060e85.h).size());
                CrashlyticsWrapper.log("ShareDialogViewModel", StringBuilderCache.release(sb2));
            }
            if (iFindFirstVisibleItemPosition != iFindLastVisibleItemPosition) {
                iFindFirstVisibleItemPosition++;
            } else {
                return;
            }
        }
    }

    public final void LJIIIZ(final SocialCoreModel qModel, final C1069150dos rootModel, final int i, String enterFrom) {
        final Aweme awemeLIZIZ;
        String string;
        final String string2;
        String str;
        String shareUniqueId;
        String shareUniqueId2;
        List<IMContact> listLJIIZILJ;
        SocialIMViewModel socialIMViewModel;
        DialogFragment dialogFragment;
        C1081060e85 c1081060e85;
        MutableLiveData<Boolean> mutableLiveData;
        AbstractC1069060doj abstractC1069060doj;
        DialogFragment dialogFragment2;
        SocialIMViewModel socialIMViewModel2;
        MutableLiveData<IMContact> mutableLiveData2;
        DialogFragment dialogFragment3;
        SocialIMViewModel socialIMViewModel3;
        MutableLiveData<List<IMContact>> mutableLiveData3;
        String string3;
        SharePackage sharePackage;
        Bundle extras;
        String shareUniqueId3;
        SharePackage sharePackageLIZIZ;
        Bundle extras2;
        Intrinsics.checkNotNullParameter(qModel, "qModel");
        Intrinsics.checkNotNullParameter(rootModel, "rootModel");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        if (qModel.p instanceof C1082940eB7) {
            awemeLIZIZ = C1081400e8d.LIZIZ(qModel);
        } else {
            awemeLIZIZ = null;
        }
        C20648415kF.LJFF("share_im_load_time");
        IExternalExperimentService experimentService = IMProxy.get().getExperimentService();
        AbstractC1069060doj abstractC1069060doj2 = rootModel.l;
        String str2 = "";
        if (abstractC1069060doj2 != null && (sharePackageLIZIZ = abstractC1069060doj2.LIZIZ()) != null && (extras2 = sharePackageLIZIZ.getExtras()) != null) {
            string = extras2.getString(MobEventParamsKey.EnterFrom.getValue(), "");
        } else {
            string = null;
        }
        Long lLLFII = experimentService.LLFII(awemeLIZIZ, string);
        if (lLLFII == null || (string2 = lLLFII.toString()) == null) {
            string2 = "";
        }
        C1086920eHX c1086920eHX = this.LJ;
        if (c1086920eHX != null) {
            str = c1086920eHX.LJIJJ;
        } else {
            str = null;
        }
        if (IMShareContactListRefactorExp.LIZIZ(str)) {
            if (str != null) {
                str2 = str;
            }
            C1088190eJa c1088190eJa = C1088190eJa.LIZIZ;
            if (awemeLIZIZ == null || (string3 = awemeLIZIZ.getShareUniqueId()) == null) {
                C1086920eHX c1086920eHX2 = this.LJ;
                if (c1086920eHX2 != null && (sharePackage = c1086920eHX2.LJFF) != null && (extras = sharePackage.getExtras()) != null) {
                    string3 = extras.getString("share_preload_single_id");
                } else {
                    string3 = null;
                }
            }
            List<IMContact> listLIZLLL = c1088190eJa.LIZLLL(string3);
            final List<IMShareChannelModel> arrayList = new ArrayList<>();
            if (listLIZLLL == null) {
                C1846690y2y c1846690y2y = C1846690y2y.LIZIZ;
                if (awemeLIZIZ != null) {
                    shareUniqueId3 = awemeLIZIZ.getShareUniqueId();
                } else {
                    shareUniqueId3 = null;
                }
                List<IMContact> listLIZIZ = c1088190eJa.LIZIZ(shareUniqueId3);
                if (listLIZIZ == null) {
                    listLIZIZ = CollectionsKt__CollectionsKt.emptyList();
                }
                c1846690y2y.addExternalDataSource(CollectionsKt__CollectionsJVMKt.listOf(new C391060FEv(listLIZIZ)));
                final int i2 = -1;
                C1856520yIp.LIZ(str2, new Function1<List<? extends IMContact>, Unit>() { // from class: com.ss.android.ugc.aweme.im.sdk.share.panel.utils.ImSharePanelFriendListMananger$loadAllContactsByStrategy$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(List<? extends IMContact> list) throws ParseException {
                        List<? extends IMContact> it = list;
                        Intrinsics.checkNotNullParameter(it, "it");
                        this.this$0.LIZ(awemeLIZIZ, qModel, rootModel, i, arrayList, string2, CollectionsKt___CollectionsKt.toMutableList((Collection) it), i2);
                        return Unit.INSTANCE;
                    }
                });
            } else {
                LIZ(awemeLIZIZ, qModel, rootModel, i, arrayList, string2, listLIZLLL, -1);
            }
        } else {
            final ArrayList arrayList2 = new ArrayList();
            if (!ShareExperimentImpl.LJIILIIL().isDialogB() && (listLJIIZILJ = IMProxy.get().getSpService().LJIIZILJ(PlatformAbility.LIZIZ.getFlowBiz().LJ(awemeLIZIZ, enterFrom))) != null) {
                ArrayList arrayList3 = new ArrayList();
                for (Object obj : listLJIIZILJ) {
                    ImSharePanelPopoverHelper.LIZ.getClass();
                    if (!ImSharePanelPopoverHelper.LIZJ((IMContact) obj)) {
                        arrayList3.add(obj);
                    }
                }
                List mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) arrayList3);
                if (mutableList != null && (!mutableList.isEmpty()) && mutableList.size() > 1) {
                    SocialRecentItemModel socialRecentItemModel = new SocialRecentItemModel(mutableList);
                    socialRecentItemModel.p = qModel.p;
                    socialRecentItemModel.LJIILJJIL(qModel.getActivity());
                    socialRecentItemModel.b = qModel.b;
                    socialRecentItemModel.LIZ(qModel.n);
                    socialRecentItemModel.o = -1;
                    arrayList2.add(socialRecentItemModel);
                    AbstractC1082920eB5 abstractC1082920eB5 = qModel.p;
                    if (abstractC1082920eB5 != null && (socialIMViewModel = (SocialIMViewModel) abstractC1082920eB5.LIZJ(SocialIMViewModel.class, null)) != null) {
                        List<ShareChannelModel> mutableList2 = CollectionsKt___CollectionsKt.toMutableList((Collection) LIZLLL(mutableList, qModel, rootModel));
                        Intrinsics.checkNotNullParameter(mutableList2, "<set-?>");
                        socialIMViewModel.k = mutableList2;
                    }
                }
            }
            C1088190eJa c1088190eJa2 = C1088190eJa.LIZIZ;
            if (awemeLIZIZ != null) {
                shareUniqueId = awemeLIZIZ.getShareUniqueId();
            } else {
                shareUniqueId = null;
            }
            List<IMContact> listLIZLLL2 = c1088190eJa2.LIZLLL(shareUniqueId);
            if (listLIZLLL2 == null) {
                final Function1<List<IMContact>, Unit> function1 = new Function1<List<IMContact>, Unit>() { // from class: com.ss.android.ugc.aweme.im.sdk.share.panel.utils.ImSharePanelFriendListMananger$dealShareUser$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(List<IMContact> list) throws ParseException {
                        List<IMContact> it = list;
                        Intrinsics.checkNotNullParameter(it, "it");
                        this.this$0.LIZ(awemeLIZIZ, qModel, rootModel, i, arrayList2, string2, it, -1);
                        return Unit.INSTANCE;
                    }
                };
                IExternalContactService contactService = IMProxy.get().getContactService();
                C1082710eAk c1082710eAk = new C1082710eAk();
                c1082710eAk.LJIIIIZZ = awemeLIZIZ;
                c1082710eAk.LJIIIZ = enterFrom;
                if (awemeLIZIZ != null) {
                    shareUniqueId2 = awemeLIZIZ.getShareUniqueId();
                } else {
                    shareUniqueId2 = null;
                }
                c1082710eAk.LJIIJ = c1088190eJa2.LIZIZ(shareUniqueId2);
                contactService.LJJJZ(c1082710eAk, new IImContactService.ILoadCallback() { // from class: X.0FPN
                    @Override // com.ss.android.ugc.aweme.im.service.service.IImContactService.ILoadCallback
                    public final void onLoadSuccess(List<IMContact> list) {
                        Intrinsics.checkNotNullParameter(list, "list");
                        function1.invoke(list);
                    }

                    @Override // com.ss.android.ugc.aweme.im.service.service.IImContactService.ILoadCallback
                    public final void onLoadError(Throwable t2) {
                        Intrinsics.checkNotNullParameter(t2, "t");
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("loadShareUsers onLoadError t=");
                        sb.append(t2.getMessage());
                        IMLog.LIZJ(StringBuilderCache.release(sb));
                        function1.invoke(new ArrayList());
                    }
                });
            } else {
                LIZ(awemeLIZIZ, qModel, rootModel, i, arrayList2, string2, listLIZLLL2, -1);
            }
        }
        ArrayList<String> arrayList4 = C956903hs.LIZ;
        AbstractC1069060doj abstractC1069060doj3 = rootModel.l;
        if (abstractC1069060doj3 != null && (dialogFragment3 = abstractC1069060doj3.LIZLLL) != null && (socialIMViewModel3 = (SocialIMViewModel) C1065070diI.LIZ(rootModel, SocialIMViewModel.class, null)) != null && (mutableLiveData3 = socialIMViewModel3.j) != null) {
            mutableLiveData3.observe(dialogFragment3, new C509620Jrx(new ALambdaS102S0400000_24(this, awemeLIZIZ, rootModel, qModel, 6)));
        }
        if (!ImShareRemoveAnimatorSetting.LIZ() && (abstractC1069060doj = rootModel.l) != null && (dialogFragment2 = abstractC1069060doj.LIZLLL) != null && (socialIMViewModel2 = (SocialIMViewModel) C1065070diI.LIZ(rootModel, SocialIMViewModel.class, null)) != null && (mutableLiveData2 = socialIMViewModel2.h) != null) {
            mutableLiveData2.observe(dialogFragment2, new C509620Jrx(new ALambdaS497S0200000_24(this, rootModel, 115)));
        }
        AbstractC1069060doj abstractC1069060doj4 = rootModel.l;
        if (abstractC1069060doj4 != null && (dialogFragment = abstractC1069060doj4.LIZLLL) != null && (c1081060e85 = (C1081060e85) C1065070diI.LIZ(rootModel, C1081060e85.class, null)) != null && (mutableLiveData = c1081060e85.d) != null) {
            mutableLiveData.observe(dialogFragment, new C509620Jrx(new ALambdaS908S0100000_24(this, 523)));
        }
    }

    public C1082510eAQ(View container, RecyclerView recycleView, QContext qContext, C1069150dos mRootModel, C1086920eHX c1086920eHX) {
        Intrinsics.checkNotNullParameter(container, "container");
        Intrinsics.checkNotNullParameter(recycleView, "recycleView");
        Intrinsics.checkNotNullParameter(qContext, "qContext");
        Intrinsics.checkNotNullParameter(mRootModel, "mRootModel");
        this.LIZ = container;
        this.LIZIZ = recycleView;
        this.LIZJ = qContext;
        this.LIZLLL = mRootModel;
        this.LJ = c1086920eHX;
        this.LJFF = "SocialDataPresenter";
        this.LJI = new CopyOnWriteArrayList<>();
    }

    public static SocialFriendItemModel LIZJ(IMContact contact, SocialCoreModel qModel, SharePanelModel rootModel, String str, int i) {
        Intrinsics.checkNotNullParameter(contact, "contact");
        Intrinsics.checkNotNullParameter(qModel, "qModel");
        Intrinsics.checkNotNullParameter(rootModel, "rootModel");
        SocialFriendItemModel socialFriendItemModel = new SocialFriendItemModel(contact, str);
        socialFriendItemModel.p = qModel.p;
        socialFriendItemModel.LJIILJJIL(qModel.getActivity());
        socialFriendItemModel.b = qModel.b;
        socialFriendItemModel.o = qModel.o;
        socialFriendItemModel.LIZ(qModel.n);
        socialFriendItemModel.l = i;
        return socialFriendItemModel;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:102:0x02d6  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x02dc  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x02f6  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x0387  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x025d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZ(com.ss.android.ugc.aweme.feed.model.Aweme r34, com.ss.android.ugc.aweme.shareplatform.social.SocialCoreModel r35, com.ss.android.ugc.aweme.shareplatform.root.SharePanelModel r36, int r37, java.util.List<com.ss.android.ugc.aweme.im.sdk.share.panel.model.IMShareChannelModel> r38, java.lang.String r39, java.util.List<com.ss.android.ugc.aweme.im.service.model.IMContact> r40, int r41) throws java.text.ParseException {
        /*
            Method dump skipped, instructions count: 1185
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1082510eAQ.LIZ(com.ss.android.ugc.aweme.feed.model.Aweme, com.ss.android.ugc.aweme.shareplatform.social.SocialCoreModel, com.ss.android.ugc.aweme.shareplatform.root.SharePanelModel, int, java.util.List, java.lang.String, java.util.List, int):void");
    }
}
