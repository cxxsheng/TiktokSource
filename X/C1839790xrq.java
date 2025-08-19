package X;

import Y.AConsumerS100S0100000_13;
import Y.AFunctionS446S0100000_13;
import Y.AOSubscribeS34S1000000_13;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.dux.tools.ContextExtKt;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.abtest.IMRelationSelectActCloseSetting;
import com.ss.android.ugc.aweme.im.newshareconfig.BaseShareConfigRepo;
import com.ss.android.ugc.aweme.im.sdk.relations.RelationSelectActivity;
import com.ss.android.ugc.aweme.im.sdk.relations.header.F2fCreateGroupEntrance;
import com.ss.android.ugc.aweme.im.sdk.relations.newpanel.ContactSelectFragment;
import com.ss.android.ugc.aweme.im.sdk.relations.newpanel.ShareFullScreenActivity;
import com.ss.android.ugc.aweme.im.sdk.relations.newpanel.crossproess.ContactSelectActivity;
import com.ss.android.ugc.aweme.im.sdk.relations.newpanel.feedmore.ContactSelectHelper;
import com.ss.android.ugc.aweme.im.sdk.relations.newpanel.feedmore.ContactSelectHelper$enterChooseContactForParentalWithOutGroup$enterParams$1$doSearch$2;
import com.ss.android.ugc.aweme.im.sdk.relations.newpanel.feedmore.ContactSelectHelper$enterChooseContactForShareAwemeImMethod$enterParams$1$doSearch$2;
import com.ss.android.ugc.aweme.im.sdk.relations.newpanel.feedmore.ContactSelectHelper$enterChooseContactForSocialGoldWithOutGroup$enterParams$1$doSearch$2;
import com.ss.android.ugc.aweme.im.sdk.relations.newpanel.mangguo.MangoContactSelectHelper;
import com.ss.android.ugc.aweme.im.sdk.relations.newsharedata.ShareConfigRepo;
import com.ss.android.ugc.aweme.im.sdk.relations.newsharedata.parser.ShareIMContactConfigParser;
import com.ss.android.ugc.aweme.im.selectpanel.filters.RelationFilterParams;
import com.ss.android.ugc.aweme.im.service.callbacks.Callback;
import com.ss.android.ugc.aweme.im.service.model.AvatarAttachedType;
import com.ss.android.ugc.aweme.im.service.model.ChatEnterParams;
import com.ss.android.ugc.aweme.im.service.model.ChooseMode;
import com.ss.android.ugc.aweme.im.service.model.ContactParams;
import com.ss.android.ugc.aweme.im.service.model.CreateGroupParams;
import com.ss.android.ugc.aweme.im.service.model.EnterRelationEntrance;
import com.ss.android.ugc.aweme.im.service.model.EnterRelationParams;
import com.ss.android.ugc.aweme.im.service.model.EntranceParams;
import com.ss.android.ugc.aweme.im.service.model.ICellInterceptorPanelEventListener;
import com.ss.android.ugc.aweme.im.service.model.IContactSelectFragmentDismissListener;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.model.ListParams;
import com.ss.android.ugc.aweme.im.service.model.PanelEvent;
import com.ss.android.ugc.aweme.im.service.model.RelationPanelData;
import com.ss.android.ugc.aweme.im.service.model.SearchHeightType;
import com.ss.android.ugc.aweme.im.service.model.SearchParams;
import com.ss.android.ugc.aweme.im.service.model.ShareParams;
import com.ss.android.ugc.aweme.im.service.model.ShowType;
import com.ss.android.ugc.aweme.im.service.model.relationpanel.IMContactSelectDataConfig;
import com.ss.android.ugc.aweme.im.service.service.IIMContactSelectPanelService;
import com.ss.android.ugc.aweme.im.service.share.callback.IImShareCallback;
import com.ss.android.ugc.aweme.im.service.share.callback.SimpleImShareCallback;
import com.ss.android.ugc.aweme.im.service.utils.IMExtensionsKt;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.thread.ImThreadManager;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.ttm.player.MediaPlayer;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import kotlin.Deprecated;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0xrq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public class C1839790xrq implements IIMContactSelectPanelService {
    @Override // com.ss.android.ugc.aweme.im.service.service.IIMContactSelectPanelService
    public final IMContactSelectDataConfig getRecentAndFollow() {
        return ShareConfigRepo.LJ();
    }

    @Override // com.ss.android.ugc.aweme.im.service.service.IIMContactSelectPanelService
    public final IMContactSelectDataConfig groupListForIncentive() {
        IMContactSelectDataConfig iMContactSelectDataConfig = new IMContactSelectDataConfig();
        List<C1839780xrp> list = iMContactSelectDataConfig.LIZ;
        C1839780xrp c1839780xrp = new C1839780xrp();
        c1839780xrp.LIZ.add(new C1841200xu7("IncentiveChatEnteredGroup", 0, 0, null, null, null, 0, 254));
        list.add(c1839780xrp);
        return iMContactSelectDataConfig;
    }

    @Override // com.ss.android.ugc.aweme.im.service.service.IIMContactSelectPanelService
    public final IMContactSelectDataConfig getFollowEachOtherDataConfig() {
        List listListOf = CollectionsKt__CollectionsKt.listOf((Object[]) new C1840940xth[]{new C1840940xth("filter_self", null), new C1840940xth("filter_common", null), new C1840940xth("filter_BlackUid", null), new C1840940xth("filter_block", null)});
        IMContactSelectDataConfig iMContactSelectDataConfig = new IMContactSelectDataConfig();
        List<C1839780xrp> list = iMContactSelectDataConfig.LIZ;
        C1839780xrp c1839780xrp = new C1839780xrp();
        c1839780xrp.LIZ.add(new C1841200xu7("user_friend", 0, 0, CollectionsKt__CollectionsJVMKt.listOf("sort_time"), listListOf, null, 0, 230));
        list.add(c1839780xrp);
        return iMContactSelectDataConfig;
    }

    @Override // com.ss.android.ugc.aweme.im.service.service.IIMContactSelectPanelService
    public final void ensureRelationSelectionActClose(Activity activity) {
        if (((Boolean) IMRelationSelectActCloseSetting.LIZ.getValue()).booleanValue() && (activity instanceof RelationSelectActivity)) {
            EventBusWrapper.post(new C1839320xr5());
        }
    }

    @Override // com.ss.android.ugc.aweme.im.service.service.IIMContactSelectPanelService
    public final void startSimpleContactSelectPanel(final FragmentActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        int i = ContactSelectFragment.L1;
        ContactParams.Builder builder = new ContactParams.Builder();
        ListParams.Builder builder2 = new ListParams.Builder();
        builder2.showType(ShowType.SHORT);
        builder2.chooseMode(new ChooseMode.Button("自定义"));
        builder2.cellInterceptor(new ICellInterceptorPanelEventListener() { // from class: X.0xm6
            @Override // com.ss.android.ugc.aweme.im.service.model.ICellInterceptorPanelEventListener
            public final void LIZJ(boolean z) {
            }

            @Override // com.ss.android.ugc.aweme.im.service.model.ICellInterceptorPanelEventListener
            public final void onShow(BottomSheetDialog bottomSheetDialog) {
                ICellInterceptorPanelEventListener.DefaultImpls.onShow(this, bottomSheetDialog);
            }

            @Override // com.ss.android.ugc.aweme.im.service.model.ICellInterceptorPanelEventListener
            public final void LIZ(DmtStatusView statusView) {
                Intrinsics.checkNotNullParameter(statusView, "statusView");
            }

            @Override // com.ss.android.ugc.aweme.im.service.model.ICellInterceptorPanelEventListener
            public final void LJ(PanelEvent panelEvent) {
                Intrinsics.checkNotNullParameter(panelEvent, "panelEvent");
            }

            @Override // com.ss.android.ugc.aweme.im.service.model.ICellInterceptorPanelEventListener, com.ss.android.ugc.aweme.im.service.model.IPanelEventListener
            public void onPanelEvent(PanelEvent panelEvent) {
                Intrinsics.checkNotNullParameter(panelEvent, "panelEvent");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("panelEvent:");
                sb.append(panelEvent);
                IMLog.e("ContactSelectPanel", StringBuilderCache.release(sb));
            }

            @Override // com.ss.android.ugc.aweme.im.service.model.ICellInterceptorPanelEventListener
            public final boolean LIZLLL(View view, PanelEvent panelEventBeforeInterceptor, BottomSheetDialog bottomSheetDialog, InterfaceC1838970xqW interfaceC1838970xqW) {
                String displayName;
                Intrinsics.checkNotNullParameter(panelEventBeforeInterceptor, "panelEventBeforeInterceptor");
                FragmentActivity fragmentActivity = activity;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("点击了自定义，imcontact 是：");
                IMContact imContact = panelEventBeforeInterceptor.getImContact();
                if (imContact != null) {
                    displayName = imContact.getDisplayName();
                } else {
                    displayName = null;
                }
                sb.append(displayName);
                DuxToast.showText(fragmentActivity, StringBuilderCache.release(sb));
                if (bottomSheetDialog != null) {
                    bottomSheetDialog.dismiss();
                    return true;
                }
                return true;
            }
        });
        builder.LIZIZ(builder2.build());
        C1840390xso.LIZ(activity, builder.build());
    }

    @Override // com.ss.android.ugc.aweme.im.service.service.IIMContactSelectPanelService
    public final IMContactSelectDataConfig getMyOwnGroupListConfig(final List<String> list) {
        IMContactSelectDataConfig iMContactSelectDataConfig = new IMContactSelectDataConfig();
        List<C1839780xrp> list2 = iMContactSelectDataConfig.LIZ;
        C1839780xrp c1839780xrp = new C1839780xrp();
        List<C1841200xu7> list3 = c1839780xrp.LIZ;
        C1841200xu7 c1841200xu7 = new C1841200xu7("my_normal_group", 0, 0, null, null, null, 0, 254);
        if (list != null && !list.isEmpty()) {
            List<C1840940xth> listListOf = CollectionsKt__CollectionsJVMKt.listOf(new C1840940xth("filter_group_type", new EnterRelationParams.GroupTypeFilter() { // from class: com.ss.android.ugc.aweme.im.sdk.relations.newsharedata.ShareConfigRepo$getMyOwnGroupListConfig$1$1$1$1$1
                @Override // com.ss.android.ugc.aweme.im.service.model.EnterRelationParams.GroupTypeFilter
                public boolean isSupportGroupCategory(String str) {
                    return true;
                }

                @Override // com.ss.android.ugc.aweme.im.service.model.EnterRelationParams.GroupTypeFilter
                public boolean isCurrentTypeSupport(String str) {
                    return !CollectionsKt___CollectionsKt.contains(list, str);
                }
            }));
            Intrinsics.checkNotNullParameter(listListOf, "<set-?>");
            c1841200xu7.LJ = listListOf;
        }
        list3.add(c1841200xu7);
        list2.add(c1839780xrp);
        return iMContactSelectDataConfig;
    }

    @Override // com.ss.android.ugc.aweme.im.service.service.IIMContactSelectPanelService
    public final void startContactSelectPanel(FragmentActivity activity, ContactParams enterParams) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(enterParams, "enterParams");
        int i = ContactSelectFragment.L1;
        C1840390xso.LIZ(activity, enterParams);
    }

    @Override // com.ss.android.ugc.aweme.im.service.service.IIMContactSelectPanelService
    public final void startMangoContactSelectPanel(FragmentActivity activity, C575850MbU c575850MbU) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        MangoContactSelectHelper.LJIIIIZZ(activity, c575850MbU);
    }

    @Override // com.ss.android.ugc.aweme.im.service.service.IIMContactSelectPanelService
    @Deprecated(message = "see fun startContactSelectPanel()")
    public final void startRelationSelectActivity(Context context, EnterRelationParams params) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(params, "params");
        RelationSelectActivity.Z3(context, params);
    }

    @Override // com.ss.android.ugc.aweme.im.service.service.IIMContactSelectPanelService
    public final void enterChooseContactV2(FragmentActivity activity, ContactParams enterParams) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(enterParams, "enterParams");
        if (!C710302jC.LIZIZ()) {
            C1848800y6N.LJJIZ(C710302jC.LIZ(), "enterChooseContact()");
        }
        if (!PlatformAbility.LIZIZ.getAccount().isLogin()) {
            C1840210xsW.LIZ(activity);
        } else {
            int i = ContactSelectFragment.L1;
            C1840390xso.LIZ(activity, enterParams);
        }
    }

    @Override // com.ss.android.ugc.aweme.im.service.service.IIMContactSelectPanelService
    public final void startIncentiveChatGroupList(Context context, Callback<C1842280xvr> callback) {
        Intrinsics.checkNotNullParameter(context, "context");
        Activity activityLIZIZ = IMExtensionsKt.LIZIZ(context);
        if (activityLIZIZ != null) {
            InterfaceC1838950xqU interfaceC1838950xqUCreate = C1838840xqJ.LIZIZ.create();
            EnterRelationParams.V2.getClass();
            EnterRelationParams.Builder builder = new EnterRelationParams.Builder(49);
            builder.setEnterMethod("inspire_chat");
            EnterRelationParams enterRelationParams = builder.LIZ;
            enterRelationParams.f10894Y = 0;
            enterRelationParams.V = callback;
            enterRelationParams.D = 224;
            interfaceC1838950xqUCreate.LJ(activityLIZIZ, enterRelationParams);
        }
    }

    @Override // com.ss.android.ugc.aweme.im.service.service.IIMContactSelectPanelService
    public final Object loadShareIMContact(C1082710eAk c1082710eAk, Continuation<? super List<? extends List<IMContact>>> continuation) {
        RelationFilterParams relationFilterParams = new RelationFilterParams(1, c1082710eAk.LJ);
        relationFilterParams.LJFF = false;
        relationFilterParams.LJI = c1082710eAk.LIZJ;
        relationFilterParams.LJIJJ = c1082710eAk.LIZIZ;
        relationFilterParams.LIZJ = c1082710eAk.LJFF;
        ArrayList arrayList = new ArrayList();
        if (c1082710eAk.LJI) {
            arrayList.add(C0FQE.LIZ());
        }
        List<String> list = c1082710eAk.LJII;
        if (list != null) {
            arrayList.addAll(list);
        }
        relationFilterParams.LJIILIIL = arrayList;
        return new ShareIMContactConfigParser(ShareConfigRepo.LIZLLL(relationFilterParams, false, false, false, null, null, null, false, false, false, false, 4094)).LIZIZ(25, continuation);
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x00af  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00cc  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00e8  */
    @Override // com.ss.android.ugc.aweme.im.service.service.IIMContactSelectPanelService
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void enterChooseContact(android.content.Context r8, com.ss.android.ugc.aweme.im.service.model.EnterRelationParams r9) {
        /*
            Method dump skipped, instructions count: 238
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1839790xrq.enterChooseContact(android.content.Context, com.ss.android.ugc.aweme.im.service.model.EnterRelationParams):void");
    }

    @Override // com.ss.android.ugc.aweme.im.service.service.IIMContactSelectPanelService
    public final void wrapperShareToX(Activity activity, Bundle bundle, int i) {
        if (bundle != null) {
            bundle.get("share_package");
        }
    }

    @Override // com.ss.android.ugc.aweme.im.service.service.IIMContactSelectPanelService
    public final void enterChooseContactFullScreenForShare(Context context, SharePackage sharePackage, Callback<RelationPanelData> callback) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intent intent = new Intent(context, (Class<?>) ShareFullScreenActivity.class);
        C1839810xrs c1839810xrs = new C1839810xrs();
        c1839810xrs.LIZ = sharePackage;
        c1839810xrs.LIZJ = callback;
        String string = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        ShareFullScreenActivity.f.put(string, c1839810xrs);
        intent.putExtra("params_key", string);
        GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(context, intent);
    }

    @Override // com.ss.android.ugc.aweme.im.service.service.IIMContactSelectPanelService
    public final void enterChooseContactForParentalWithOutGroup(Context context, SharePackage sharePackage, boolean z) {
        IImShareCallback iImShareCallback;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        ContactSelectHelper.LIZ.getClass();
        PlatformAbility platformAbility = PlatformAbility.LIZIZ;
        if (!platformAbility.getAccount().isLogin()) {
            C1840210xsW.LIZ((Activity) context);
            return;
        }
        Object shareCallbackInMiniLunaSharePackage = platformAbility.getShare().getShareCallbackInMiniLunaSharePackage(sharePackage);
        if (shareCallbackInMiniLunaSharePackage instanceof IImShareCallback) {
            iImShareCallback = (IImShareCallback) shareCallbackInMiniLunaSharePackage;
        } else {
            iImShareCallback = null;
        }
        if (!(context instanceof FragmentActivity)) {
            return;
        }
        ContactParams.Builder builder = new ContactParams.Builder();
        SearchParams.Builder builder2 = new SearchParams.Builder();
        builder2.searchHeightType(SearchHeightType.SHORT);
        builder2.LIZIZ = new InterfaceC383400Etr<IMContact>() { // from class: X.0Lr0
            public Disposable LIZ;

            @Override // X.InterfaceC383400Etr
            public final void LIZ(final String keyword, final Function3 searchCallback, List data) {
                Intrinsics.checkNotNullParameter(keyword, "keyword");
                Intrinsics.checkNotNullParameter(data, "data");
                Intrinsics.checkNotNullParameter(searchCallback, "searchCallback");
                this.LIZ = Observable.create(new AOSubscribeS34S1000000_13(keyword, 8)).subscribeOn(ImThreadManager.LIZLLL()).observeOn(AndroidSchedulers.mainThread()).map(new AFunctionS446S0100000_13((ContactSelectHelper$enterChooseContactForParentalWithOutGroup$enterParams$1$doSearch$2) new Function1<List<IMContact>, List<IMContact>>() { // from class: com.ss.android.ugc.aweme.im.sdk.relations.newpanel.feedmore.ContactSelectHelper$enterChooseContactForParentalWithOutGroup$enterParams$1$doSearch$2
                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ List<IMContact> invoke(List<IMContact> list) {
                        List<IMContact> list2 = list;
                        Intrinsics.checkNotNullParameter(list2, "list");
                        return CollectionsKt___CollectionsKt.toMutableList((Collection) list2);
                    }
                }, 29)).subscribe(new AConsumerS100S0100000_13((Function1) new Function1<List<IMContact>, Unit>() { // from class: com.ss.android.ugc.aweme.im.sdk.relations.newpanel.feedmore.ContactSelectHelper$enterChooseContactForParentalWithOutGroup$enterParams$1$doSearch$3
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    /* JADX WARN: Multi-variable type inference failed */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(List<IMContact> list) {
                        searchCallback.invoke(keyword, list, null);
                        return Unit.INSTANCE;
                    }
                }, 78), new AConsumerS100S0100000_13((Function1) new Function1<Throwable, Unit>() { // from class: com.ss.android.ugc.aweme.im.sdk.relations.newpanel.feedmore.ContactSelectHelper$enterChooseContactForParentalWithOutGroup$enterParams$1$doSearch$4
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    /* JADX WARN: Multi-variable type inference failed */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
                        searchCallback.invoke(keyword, null, th);
                        return Unit.INSTANCE;
                    }
                }, 78));
            }
        };
        builder.LIZ.LJI = builder2.build();
        ListParams.Builder builder3 = new ListParams.Builder();
        builder3.showType(ShowType.SHORT);
        builder3.avatarAttachedType(CollectionsKt__CollectionsKt.mutableListOf(AvatarAttachedType.ONLINE));
        builder3.chatIconLocation("more_share");
        builder3.contactListConfig(ShareConfigRepo.LJI(ContactSelectHelper.LIZIZ, z, false, null, null, 508));
        builder.LIZIZ(builder3.build());
        ContactParams contactParams = builder.LIZ;
        contactParams.LJIIZILJ = sharePackage;
        contactParams.LJIJ = iImShareCallback;
        builder.LIZJ(MapsKt__MapsKt.hashMapOf(TuplesKt.to("enter_from", ""), TuplesKt.to("enter_method", "")));
        ContactParams contactParamsBuild = builder.build();
        int i = ContactSelectFragment.L1;
        C1840390xso.LIZ((FragmentActivity) context, contactParamsBuild);
    }

    @Override // com.ss.android.ugc.aweme.im.service.service.IIMContactSelectPanelService
    public final void enterChooseContactForNormalShare(Context context, SharePackage sharePackage, IImShareCallback iImShareCallback, Map<String, String> map, ChatEnterParams chatEnterParams) {
        Intrinsics.checkNotNullParameter(context, "context");
        ContactSelectHelper.LIZ.getClass();
        ContactSelectHelper.LJFF(context, sharePackage, iImShareCallback, map, chatEnterParams);
    }

    @Override // com.ss.android.ugc.aweme.im.service.service.IIMContactSelectPanelService
    public final void enterChooseContactForShareAwemeImMethod(int i, Context context, SharePackage sharePackage, SimpleImShareCallback shareCallback, final Callback<RelationPanelData> callback) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(shareCallback, "shareCallback");
        Intrinsics.checkNotNullParameter(callback, "callback");
        ContactSelectHelper.LIZ.getClass();
        if (!PlatformAbility.LIZIZ.getAccount().isLogin()) {
            C1840210xsW.LIZ((Activity) context);
            return;
        }
        IMContactSelectDataConfig iMContactSelectDataConfigLJI = ShareConfigRepo.LJI(ContactSelectHelper.LIZIZ, false, false, null, null, MediaPlayer.MEDIA_PLAYER_OPTION_LICENSE_DIR);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("enterChooseContactForShareAwemeImMethod:  context: ");
        sb.append(context);
        IMLog.i(StringBuilderCache.release(sb));
        if (!(context instanceof FragmentActivity)) {
            return;
        }
        ContactParams.Builder builder = new ContactParams.Builder();
        SearchParams.Builder builder2 = new SearchParams.Builder();
        builder2.searchHeightType(SearchHeightType.SHORT);
        builder2.LIZIZ = new InterfaceC383400Etr<IMContact>() { // from class: X.0Lr1
            public Disposable LIZ;

            @Override // X.InterfaceC383400Etr
            public final void LIZ(final String keyword, final Function3 searchCallback, List data) {
                Intrinsics.checkNotNullParameter(keyword, "keyword");
                Intrinsics.checkNotNullParameter(data, "data");
                Intrinsics.checkNotNullParameter(searchCallback, "searchCallback");
                this.LIZ = Observable.create(new AOSubscribeS34S1000000_13(keyword, 9)).subscribeOn(ImThreadManager.LIZLLL()).observeOn(AndroidSchedulers.mainThread()).map(new AFunctionS446S0100000_13((ContactSelectHelper$enterChooseContactForShareAwemeImMethod$enterParams$1$doSearch$2) new Function1<List<IMContact>, List<IMContact>>() { // from class: com.ss.android.ugc.aweme.im.sdk.relations.newpanel.feedmore.ContactSelectHelper$enterChooseContactForShareAwemeImMethod$enterParams$1$doSearch$2
                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ List<IMContact> invoke(List<IMContact> list) {
                        List<IMContact> list2 = list;
                        Intrinsics.checkNotNullParameter(list2, "list");
                        return CollectionsKt___CollectionsKt.toMutableList((Collection) list2);
                    }
                }, 29)).subscribe(new AConsumerS100S0100000_13((Function1) new Function1<List<IMContact>, Unit>() { // from class: com.ss.android.ugc.aweme.im.sdk.relations.newpanel.feedmore.ContactSelectHelper$enterChooseContactForShareAwemeImMethod$enterParams$1$doSearch$3
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    /* JADX WARN: Multi-variable type inference failed */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(List<IMContact> list) {
                        searchCallback.invoke(keyword, list, null);
                        return Unit.INSTANCE;
                    }
                }, 78), new AConsumerS100S0100000_13((Function1) new Function1<Throwable, Unit>() { // from class: com.ss.android.ugc.aweme.im.sdk.relations.newpanel.feedmore.ContactSelectHelper$enterChooseContactForShareAwemeImMethod$enterParams$1$doSearch$4
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    /* JADX WARN: Multi-variable type inference failed */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
                        searchCallback.invoke(keyword, null, th);
                        return Unit.INSTANCE;
                    }
                }, 78));
            }
        };
        builder.LIZ.LJI = builder2.build();
        builder.LIZ.LJIIIIZZ = new EntranceParams(CollectionsKt__CollectionsKt.mutableListOf(C1838960xqV.LIZIZ(C1838840xqJ.LIZIZ.create(), null, null, null, false, null, 31)), null, false, 6, null);
        ListParams.Builder builder3 = new ListParams.Builder();
        builder3.showType(ShowType.SHORT);
        builder3.avatarAttachedType(CollectionsKt__CollectionsKt.mutableListOf(AvatarAttachedType.ONLINE));
        builder3.chatIconLocation("more_share");
        builder3.contactListConfig(iMContactSelectDataConfigLJI);
        builder.LIZIZ(builder3.build());
        IContactSelectFragmentDismissListener iContactSelectFragmentDismissListener = new IContactSelectFragmentDismissListener() { // from class: X.0xrr
            @Override // com.ss.android.ugc.aweme.im.service.model.IContactSelectFragmentDismissListener
            public final void LIZ(RelationPanelData relationPanelData, List<? extends IMContact> chooseModeBtnClickList, List<? extends IMContact> chooseModeSelectedList, C1840810xtU contactUIData) {
                Intrinsics.checkNotNullParameter(relationPanelData, "relationPanelData");
                Intrinsics.checkNotNullParameter(chooseModeBtnClickList, "chooseModeBtnClickList");
                Intrinsics.checkNotNullParameter(chooseModeSelectedList, "chooseModeSelectedList");
                Intrinsics.checkNotNullParameter(contactUIData, "contactUIData");
                Callback<RelationPanelData> callback2 = callback;
                if (callback2 != null) {
                    callback2.run(relationPanelData);
                }
                EventBusWrapper.post(new C1839840xrv());
            }
        };
        ContactParams contactParams = builder.LIZ;
        contactParams.LJIILIIL = iContactSelectFragmentDismissListener;
        contactParams.LJIIZILJ = sharePackage;
        contactParams.LJIJ = shareCallback;
        ContactParams contactParamsBuild = builder.build();
        int i2 = ContactSelectFragment.L1;
        C1840390xso.LIZ((FragmentActivity) context, contactParamsBuild);
    }

    @Override // com.ss.android.ugc.aweme.im.service.service.IIMContactSelectPanelService
    public final void enterChooseContactForCoPlay(Context context, Map<String, String> mobExtra, String createSource, int i, List<String> roomUidList, List<String> invitingUidList) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(mobExtra, "mobExtra");
        Intrinsics.checkNotNullParameter(createSource, "createSource");
        Intrinsics.checkNotNullParameter(roomUidList, "roomUidList");
        Intrinsics.checkNotNullParameter(invitingUidList, "invitingUidList");
        ContactSelectHelper.LIZ.getClass();
        ContactSelectHelper.LIZIZ(context, mobExtra, createSource, i, roomUidList, invitingUidList);
    }

    @Override // com.ss.android.ugc.aweme.im.service.service.IIMContactSelectPanelService
    public final void enterChooseContactCrossProcess(Context context, SharePackage sharePackage, String str, String str2, boolean z, Callback<RelationPanelData> callback) {
        Intrinsics.checkNotNullParameter(context, "context");
        ContactSelectHelper.LIZ.getClass();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("enterChooseContactForFeedMore: enterFrom: ");
        sb.append(str);
        sb.append(", context: ");
        sb.append(context);
        IMLog.i(StringBuilderCache.release(sb));
        if (context instanceof FragmentActivity) {
            ContactSelectActivity.d = callback;
            Intent intent = new Intent(context, (Class<?>) ContactSelectActivity.class);
            intent.putExtra("share_package", sharePackage);
            intent.putExtra("enter_from", str);
            intent.putExtra("enter_method", str2);
            intent.putExtra("no_self", z);
            intent.putExtra("from_cross_process", true);
            GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(context, intent);
        }
    }

    @Override // com.ss.android.ugc.aweme.im.service.service.IIMContactSelectPanelService
    public final void enterChooseContactForSocialGoldWithOutGroup(Context context, boolean z, SharePackage sharePackage, IImShareCallback iImShareCallback, final Callback<RelationPanelData> callback, String str, String str2) {
        Bundle extras;
        View viewLIZJ;
        IImShareCallback iImShareCallback2;
        String str3 = str;
        IImShareCallback iImShareCallback3 = iImShareCallback;
        Intrinsics.checkNotNullParameter(context, "context");
        ContactSelectHelper.LIZ.getClass();
        PlatformAbility platformAbility = PlatformAbility.LIZIZ;
        if (!platformAbility.getAccount().isLogin()) {
            C1840210xsW.LIZ((Activity) context);
            return;
        }
        Object shareCallbackInMiniLunaSharePackage = platformAbility.getShare().getShareCallbackInMiniLunaSharePackage(sharePackage);
        List listListOf = null;
        if ((shareCallbackInMiniLunaSharePackage instanceof IImShareCallback) && (iImShareCallback2 = (IImShareCallback) shareCallbackInMiniLunaSharePackage) != null) {
            iImShareCallback3 = iImShareCallback2;
        }
        if (!(context instanceof FragmentActivity)) {
            return;
        }
        InterfaceC1842370xw0 gold = platformAbility.getGold();
        if (sharePackage != null) {
            extras = sharePackage.getExtras();
        } else {
            extras = null;
        }
        if (gold.showDyliteSocialGold(extras)) {
            viewLIZJ = platformAbility.getGold().LIZJ(context);
        } else {
            viewLIZJ = null;
        }
        ContactParams.Builder builder = new ContactParams.Builder();
        SearchParams.Builder builder2 = new SearchParams.Builder();
        builder2.searchHeightType(SearchHeightType.SHORT);
        builder2.LIZIZ = new InterfaceC383400Etr<IMContact>() { // from class: X.0Lr2
            public Disposable LIZ;

            @Override // X.InterfaceC383400Etr
            public final void LIZ(final String keyword, final Function3 searchCallback, List data) {
                Intrinsics.checkNotNullParameter(keyword, "keyword");
                Intrinsics.checkNotNullParameter(data, "data");
                Intrinsics.checkNotNullParameter(searchCallback, "searchCallback");
                this.LIZ = Observable.create(new AOSubscribeS34S1000000_13(keyword, 10)).subscribeOn(ImThreadManager.LIZLLL()).observeOn(AndroidSchedulers.mainThread()).map(new AFunctionS446S0100000_13((ContactSelectHelper$enterChooseContactForSocialGoldWithOutGroup$enterParams$1$doSearch$2) new Function1<List<IMContact>, List<IMContact>>() { // from class: com.ss.android.ugc.aweme.im.sdk.relations.newpanel.feedmore.ContactSelectHelper$enterChooseContactForSocialGoldWithOutGroup$enterParams$1$doSearch$2
                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ List<IMContact> invoke(List<IMContact> list) {
                        List<IMContact> list2 = list;
                        Intrinsics.checkNotNullParameter(list2, "list");
                        return CollectionsKt___CollectionsKt.toMutableList((Collection) list2);
                    }
                }, 29)).subscribe(new AConsumerS100S0100000_13((Function1) new Function1<List<IMContact>, Unit>() { // from class: com.ss.android.ugc.aweme.im.sdk.relations.newpanel.feedmore.ContactSelectHelper$enterChooseContactForSocialGoldWithOutGroup$enterParams$1$doSearch$3
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    /* JADX WARN: Multi-variable type inference failed */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(List<IMContact> list) {
                        searchCallback.invoke(keyword, list, null);
                        return Unit.INSTANCE;
                    }
                }, 78), new AConsumerS100S0100000_13((Function1) new Function1<Throwable, Unit>() { // from class: com.ss.android.ugc.aweme.im.sdk.relations.newpanel.feedmore.ContactSelectHelper$enterChooseContactForSocialGoldWithOutGroup$enterParams$1$doSearch$4
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    /* JADX WARN: Multi-variable type inference failed */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
                        searchCallback.invoke(keyword, null, th);
                        return Unit.INSTANCE;
                    }
                }, 78));
            }
        };
        builder.LIZ.LJI = builder2.build();
        if (viewLIZJ != null) {
            listListOf = CollectionsKt__CollectionsJVMKt.listOf(new Pair(viewLIZJ, 0));
        }
        builder.LIZ.LJIIIIZZ = new EntranceParams(null, listListOf, false, 5, null);
        ListParams.Builder builder3 = new ListParams.Builder();
        builder3.showType(ShowType.SHORT);
        builder3.avatarAttachedType(CollectionsKt__CollectionsKt.mutableListOf(AvatarAttachedType.ONLINE));
        builder3.chatIconLocation("more_share");
        builder3.contactListConfig(ShareConfigRepo.LJI(ContactSelectHelper.LIZIZ, z, false, null, sharePackage, 316));
        builder.LIZIZ(builder3.build());
        IContactSelectFragmentDismissListener iContactSelectFragmentDismissListener = new IContactSelectFragmentDismissListener() { // from class: X.0xrj
            @Override // com.ss.android.ugc.aweme.im.service.model.IContactSelectFragmentDismissListener
            public final void LIZ(RelationPanelData relationPanelData, List<? extends IMContact> chooseModeBtnClickList, List<? extends IMContact> chooseModeSelectedList, C1840810xtU contactUIData) {
                Intrinsics.checkNotNullParameter(relationPanelData, "relationPanelData");
                Intrinsics.checkNotNullParameter(chooseModeBtnClickList, "chooseModeBtnClickList");
                Intrinsics.checkNotNullParameter(chooseModeSelectedList, "chooseModeSelectedList");
                Intrinsics.checkNotNullParameter(contactUIData, "contactUIData");
                Callback<RelationPanelData> callback2 = callback;
                if (callback2 != null) {
                    callback2.run(relationPanelData);
                }
            }
        };
        ContactParams contactParams = builder.LIZ;
        contactParams.LJIILIIL = iContactSelectFragmentDismissListener;
        contactParams.LJIIZILJ = sharePackage;
        contactParams.LJIJ = iImShareCallback3;
        Pair[] pairArr = new Pair[2];
        String str4 = "";
        if (str3 == null) {
            str3 = "";
        }
        pairArr[0] = TuplesKt.to("enter_from", str3);
        if (str2 != null) {
            str4 = str2;
        }
        pairArr[1] = TuplesKt.to("enter_method", str4);
        builder.LIZJ(MapsKt__MapsKt.hashMapOf(pairArr));
        ContactParams contactParamsBuild = builder.build();
        int i = ContactSelectFragment.L1;
        C1840390xso.LIZ((FragmentActivity) context, contactParamsBuild);
    }

    @Override // com.ss.android.ugc.aweme.im.service.service.IIMContactSelectPanelService
    public final void openCreateGroupAndSharePanel(final Context context, SharePackage sharePackage, Map<String, String> mobExtra, String createSource, String str, List<String> list, IImShareCallback iImShareCallback) {
        List<String> arrayList;
        FragmentActivity fragmentActivity;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        Intrinsics.checkNotNullParameter(mobExtra, "mobExtra");
        Intrinsics.checkNotNullParameter(createSource, "createSource");
        ContactSelectHelper.LIZ.getClass();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("enterChooseContactForFeedLongprocess: context: ");
        sb.append(context);
        sb.append(", mobExtra: ");
        sb.append(mobExtra);
        IMLog.i(StringBuilderCache.release(sb));
        if (!PlatformAbility.LIZIZ.getAccount().isLogin()) {
            C1840210xsW.LIZ((Activity) context);
        } else {
            RelationFilterParams relationFilterParams = new RelationFilterParams(2, true);
            relationFilterParams.LJI = true;
            relationFilterParams.LJFF = true;
            relationFilterParams.LJIIIIZZ = true;
            relationFilterParams.LJIJ = true;
            String string = UUID.randomUUID().toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            ContactParams.Builder builder = new ContactParams.Builder();
            builder.LIZ.LJIIIIZZ = new EntranceParams(CollectionsKt__CollectionsKt.listOf((Object[]) new EnterRelationEntrance[]{C1838840xqJ.LIZIZ.create().LIZJ(null, str, true, true), new F2fCreateGroupEntrance(null, null, false, null)}), null, false, 6, null);
            SearchParams.Builder builder2 = new SearchParams.Builder();
            builder2.searchHeightType(SearchHeightType.SHORT);
            builder.LIZ.LJI = builder2.build();
            ListParams.Builder builder3 = new ListParams.Builder();
            builder3.chooseMode(C1839590xrW.LIZIZ);
            builder3.cellInterceptor(new ICellInterceptorPanelEventListener() { // from class: X.0xmJ
                @Override // com.ss.android.ugc.aweme.im.service.model.ICellInterceptorPanelEventListener
                public final void LIZJ(boolean z) {
                }

                @Override // com.ss.android.ugc.aweme.im.service.model.ICellInterceptorPanelEventListener, com.ss.android.ugc.aweme.im.service.model.IPanelEventListener
                public void onPanelEvent(PanelEvent panelEvent) {
                    ICellInterceptorPanelEventListener.DefaultImpls.onPanelEvent(this, panelEvent);
                }

                @Override // com.ss.android.ugc.aweme.im.service.model.ICellInterceptorPanelEventListener
                public final void onShow(BottomSheetDialog bottomSheetDialog) {
                    ICellInterceptorPanelEventListener.DefaultImpls.onShow(this, bottomSheetDialog);
                }

                @Override // com.ss.android.ugc.aweme.im.service.model.ICellInterceptorPanelEventListener
                public final void LIZ(DmtStatusView statusView) {
                    Intrinsics.checkNotNullParameter(statusView, "statusView");
                }

                @Override // com.ss.android.ugc.aweme.im.service.model.ICellInterceptorPanelEventListener
                public final void LJ(PanelEvent panelEvent) {
                    Intrinsics.checkNotNullParameter(panelEvent, "panelEvent");
                }

                @Override // com.ss.android.ugc.aweme.im.service.model.ICellInterceptorPanelEventListener
                public final boolean LIZLLL(View view, PanelEvent panelEventBeforeInterceptor, BottomSheetDialog bottomSheetDialog, InterfaceC1838970xqW interfaceC1838970xqW) {
                    List<IMContact> list2;
                    Intrinsics.checkNotNullParameter(panelEventBeforeInterceptor, "panelEventBeforeInterceptor");
                    if (Intrinsics.areEqual(panelEventBeforeInterceptor.LJ, Boolean.TRUE) || (list2 = panelEventBeforeInterceptor.LJFF) == null || list2.size() < 10) {
                        return false;
                    }
                    DuxToast.showText(context, C1740710vI2.LIZJ().getString(R.string.__res_0x7f114926, 10));
                    return true;
                }
            });
            builder3.avatarAttachedType(CollectionsKt__CollectionsKt.mutableListOf(AvatarAttachedType.ONLINE));
            if (list == null || (arrayList = CollectionsKt___CollectionsKt.toMutableList((Collection) list)) == null) {
                arrayList = new ArrayList<>();
            }
            builder3.getClass();
            builder3.LJ = arrayList;
            builder3.contactListConfig(BaseShareConfigRepo.LIZ(relationFilterParams, list, null));
            builder.LIZIZ(builder3.build());
            HashMap<String, String> map = new HashMap<>();
            map.putAll(mobExtra);
            builder.LIZ.LJIIJJI = map;
            C1839420xrF c1839420xrF = new C1839420xrF();
            C1838280xpP c1838280xpPLIZ = C1838240xpL.LIZ(CreateGroupParams.Companion);
            c1838280xpPLIZ.LJ = string;
            c1838280xpPLIZ.LIZ = createSource;
            c1838280xpPLIZ.LJII = mobExtra;
            c1838280xpPLIZ.LJI = mobExtra;
            c1839420xrF.LIZIZ(c1838280xpPLIZ.LIZ(), null);
            C1842350xvy c1842350xvy = new C1842350xvy();
            c1842350xvy.LIZJ = sharePackage;
            c1842350xvy.LJFF = iImShareCallback;
            ShareParams shareParamsLIZ = c1842350xvy.LIZ();
            c1839420xrF.LJIIIIZZ = true;
            c1839420xrF.LJIIIZ = shareParamsLIZ;
            ChatEnterParams chatEnterParams = new ChatEnterParams();
            chatEnterParams.setEnterChatWithFloatMode(true);
            c1839420xrF.LJIIJ = true;
            c1839420xrF.LJIIJJI = chatEnterParams;
            C1839430xrG mainBtnParams = c1839420xrF.LIZ();
            Intrinsics.checkNotNullParameter(mainBtnParams, "mainBtnParams");
            builder.LIZ.LJIILL = mainBtnParams;
            ContactParams contactParamsBuild = builder.build();
            Activity activityLIZ = ContextExtKt.LIZ(context);
            if ((activityLIZ instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) activityLIZ) != null) {
                int i = ContactSelectFragment.L1;
                C1840390xso.LIZ(fragmentActivity, contactParamsBuild);
            }
        }
        String str2 = C1848800y6N.LIZ;
        C1848800y6N.LJJIJIIJI(mobExtra.get("enter_method"));
    }

    @Override // com.ss.android.ugc.aweme.im.service.service.IIMContactSelectPanelService
    public final void enterChooseContactForInjectUsers(Context context, Map<String, String> mobExtra, long j, String convShortId, String createSource, int i, String str, Pair<String, String> pair, List<String> list, List<? extends IMUser> list2) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(mobExtra, "mobExtra");
        Intrinsics.checkNotNullParameter(convShortId, "convShortId");
        Intrinsics.checkNotNullParameter(createSource, "createSource");
        ContactSelectHelper.LIZ.getClass();
        ContactSelectHelper.LJ(context, mobExtra, j, convShortId, createSource, i, str, pair, list, list2);
    }

    @Override // com.ss.android.ugc.aweme.im.service.service.IIMContactSelectPanelService
    public final void enterChooseContactForFeedMore(Context context, SharePackage sharePackage, IImShareCallback iImShareCallback, String str, String str2, Callback<RelationPanelData> callback, String str3, ShowType showType, ChooseMode chooseMode, boolean z, boolean z2, List<String> list, EnterRelationParams.GroupTypeFilter groupTypeFilter, LinkedHashSet<IMContact> linkedHashSet, boolean z3, boolean z4, ChatEnterParams chatEnterParams, boolean z5, InterfaceC1840010xsC interfaceC1840010xsC, boolean z6, boolean z7) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(chooseMode, "chooseMode");
        ContactSelectHelper.LIZ.LIZJ(context, sharePackage, iImShareCallback, str, str2, callback, str3, showType, chooseMode, z, z2, list, groupTypeFilter, linkedHashSet, z3, z4, chatEnterParams, z5, interfaceC1840010xsC, z6, z7);
    }
}
