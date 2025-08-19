package X;

import android.text.TextUtils;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.apm.ApmAgent;
import com.bytedance.apm.util.ListUtils;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ttnet.TTNetInit;
import com.ss.android.ugc.aweme.RefreshTrigger;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.api.exceptions.ApiException;
import com.ss.android.ugc.aweme.base.api.exceptions.server.ApiServerException;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.common.presenter.BaseListPresenter;
import com.ss.android.ugc.aweme.feed.experiment.FollowLiveBubbleInsertUnbindExp;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.play.FollowFeedGlobalUnwatchStateMachine;
import com.ss.android.ugc.aweme.feed.vm.FeedFollowLeakAb;
import com.ss.android.ugc.aweme.follow.preload.FollowFeedRequestViewModel;
import com.ss.android.ugc.aweme.follow.presenter.FollowFeed;
import com.ss.android.ugc.aweme.follow.presenter.FollowFeedList;
import com.ss.android.ugc.aweme.follow.presenter.FollowFeedListWrapper;
import com.ss.android.ugc.aweme.follow.presenter.newmodel.FollowFeedModelV2;
import com.ss.android.ugc.aweme.legou.biz.api.LegouBizServiceDefault;
import com.ss.android.ugc.aweme.newfollow.model.BaseFlowFeed;
import com.ss.android.ugc.aweme.nonetopt.FeedNetworkStateManager;
import com.ss.android.ugc.aweme.ug.report.FrameTabReporter;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.IUnwatchStateMachine;
import com.xiaomi.mipush.sdk.PushMessageHelper;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.13xl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C20222613xl extends BaseListPresenter<FollowFeedModelV2> {
    public boolean a;
    public C0Z31 b;
    public boolean c;
    public boolean d;
    public boolean e = true;
    public final Set<InterfaceC1022320cbL<FollowFeedListWrapper>> f = new HashSet();
    public boolean g = true;
    public InterfaceC1023630cdS h;

    public final boolean LJJJLZIJ() {
        T t2 = this.mModel;
        if (t2 != 0 && ((AbstractC1023460cdB) t2).isDataEmpty()) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.common.presenter.BaseListPresenter, X.C2244551CmQ
    public final void unBindView() {
        super.unBindView();
        this.h = null;
        if (((Boolean) FeedFollowLeakAb.LIZ.getValue()).booleanValue()) {
            this.b = null;
        }
    }

    public final void LJJJLIIL() {
        if (this.a) {
            this.a = false;
            this.mModel.getClass();
        }
        if (this.d) {
            EventBusWrapper.post(new C20222813xn("FOLLOW"));
        } else {
            EventBusWrapper.post(new C20222813xn());
        }
    }

    public final boolean LJJLI() {
        T t2 = this.mModel;
        if (t2 == 0) {
            return false;
        }
        FollowFeedList followFeedList = (FollowFeedList) t2.getData();
        HashSet hashSet = new HashSet();
        hashSet.add(5001);
        if (followFeedList == null || CollectionUtils.isEmpty(followFeedList.getItems())) {
            return false;
        }
        List<FollowFeed> items = followFeedList.getItems();
        Intrinsics.checkNotNull(items);
        if (items.size() < 1) {
            return false;
        }
        List<FollowFeed> items2 = followFeedList.getItems();
        Intrinsics.checkNotNull(items2);
        if (items2.get(0).getAweme() == null) {
            return false;
        }
        List<FollowFeed> items3 = followFeedList.getItems();
        Intrinsics.checkNotNull(items3);
        Aweme aweme = items3.get(0).getAweme();
        Intrinsics.checkNotNull(aweme);
        if (!hashSet.contains(Integer.valueOf(aweme.getAwemeType()))) {
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.common.presenter.BaseListPresenter, X.C2244551CmQ, X.InterfaceC410620Fwf
    public final void onSuccess() {
        K k;
        C1289380jY5.LJI("feed", "follow", null);
        Map<String, Boolean> map = FrameTabReporter.LIZ;
        boolean z = false;
        FrameTabReporter.LJIIJ(0, "homepage_follow", "success", null);
        LJJJLIIL();
        C0Z31 c0z31 = this.b;
        if (c0z31 != null) {
            c0z31.Sn(this.c);
        }
        this.c = false;
        T t2 = this.mModel;
        if (t2 == 0) {
            return;
        }
        int listQueryType = ((AbstractC1023460cdB) t2).getListQueryType();
        if (listQueryType != 1) {
            if (listQueryType != 2) {
                if (listQueryType == 4 && (k = this.mView) != 0) {
                    C0XH9 c0xh9 = (C0XH9) k;
                    List<Aweme> listLJJIZ = ((FollowFeedModelV2) this.mModel).LJJIZ();
                    if (((AbstractC1023460cdB) this.mModel).isHasMore() && !((AbstractC1023460cdB) this.mModel).isNewDataEmpty()) {
                        z = true;
                    }
                    c0xh9.onLoadMoreResult(listLJJIZ, z);
                }
            } else {
                K k2 = this.mView;
                if (k2 != 0) {
                    ((C0XH9) k2).onLoadLatestResult(((FollowFeedModelV2) this.mModel).LJJIZ(), !((AbstractC1023460cdB) this.mModel).isNewDataEmpty());
                }
            }
        } else {
            if (((AbstractC1023460cdB) this.mModel).isDataEmpty()) {
                if (C20137313k0.LIZ == 1 && this.mModel.getData() != null && ((FollowFeedList) this.mModel.getData()).isHasMore() && this.g) {
                    this.g = false;
                    C20218813x9.LJJIJLIJ.getClass();
                    sendRequest(1, new C20220313xO(1));
                    C20219013xB.LIZ("on_response_refresh_empty", "", "", null, null);
                    return;
                }
                K k3 = this.mView;
                if (k3 != 0) {
                    ((C0XH9) k3).showLoadEmpty();
                }
            } else {
                K k4 = this.mView;
                if (k4 != 0) {
                    ((C0XH9) k4).onRefreshResult(((FollowFeedModelV2) this.mModel).LJJIZ(), ((AbstractC1023460cdB) this.mModel).isHasMore());
                }
            }
            this.g = true;
            if (this.e) {
                LJJLIIIIJ("no_data_refresh_success");
                this.e = false;
            }
        }
        FeedNetworkStateManager.LIZ.getClass();
        FeedNetworkStateManager.LIZIZ();
        C410240Fw3.LIZ(((FollowFeedModelV2) this.mModel).LJJIZ());
    }

    @Override // com.ss.android.ugc.aweme.common.presenter.BaseListPresenter
    public final void LJJJJL(InterfaceC1023630cdS interfaceC1023630cdS) {
        this.h = interfaceC1023630cdS;
    }

    @Override // com.ss.android.ugc.aweme.common.presenter.BaseListPresenter, X.InterfaceC1023640cdT
    public final void onDelete(C083W c083w) {
        InterfaceC1023630cdS interfaceC1023630cdS = this.h;
        if (interfaceC1023630cdS != null) {
            interfaceC1023630cdS.onDelete(c083w);
        }
    }

    @Override // com.ss.android.ugc.aweme.common.presenter.BaseListPresenter, X.InterfaceC1023640cdT
    public final void onItemDeleted(int i) {
        InterfaceC1023630cdS interfaceC1023630cdS = this.h;
        if (interfaceC1023630cdS != null) {
            interfaceC1023630cdS.onItemDeleted(i);
        }
    }

    @Override // X.C2244551CmQ
    /* renamed from: LJJJJZI, reason: merged with bridge method [inline-methods] */
    public final void bindModel(FollowFeedModelV2 followFeedModelV2) {
        super.bindModel(followFeedModelV2);
        InterfaceC1022320cbL<FollowFeedListWrapper> interfaceC1022320cbL = new InterfaceC1022320cbL<FollowFeedListWrapper>() { // from class: X.13ot
            @Override // X.InterfaceC1022320cbL
            public final void onFail() {
            }

            @Override // X.InterfaceC1022320cbL
            /* renamed from: LIZIZ, reason: merged with bridge method [inline-methods] */
            public final void LIZ(int i, FollowFeedListWrapper followFeedListWrapper) {
                C20222613xl c20222613xl = this.LIZ;
                c20222613xl.getClass();
                FollowFeedList followFeedList = followFeedListWrapper.b;
                if (C20137313k0.LIZIZ && followFeedList != null && !CollectionUtils.isEmpty(followFeedList.getItems())) {
                    Iterator<FollowFeed> it = followFeedList.getItems().iterator();
                    while (it.hasNext()) {
                        Aweme aweme = it.next().getAweme();
                        if (aweme != null && !TextUtils.isEmpty(aweme.getAid()) && !TextUtils.isEmpty(aweme.getAuthorUid())) {
                            HashSet hashSet = new HashSet();
                            hashSet.add(new C19470910zo(aweme.getAid(), aweme.getAuthorUid(), true, (IUnwatchStateMachine.WatchedScene) null));
                            HashMap map = new HashMap();
                            map.put(aweme.getAuthorUid(), hashSet);
                            FollowFeedGlobalUnwatchStateMachine followFeedGlobalUnwatchStateMachine = FollowFeedGlobalUnwatchStateMachine.b;
                            followFeedGlobalUnwatchStateMachine.getClass();
                            followFeedGlobalUnwatchStateMachine.a.LIZLLL(map);
                        }
                    }
                }
                Iterator it2 = ((HashSet) c20222613xl.f).iterator();
                while (it2.hasNext()) {
                    ((InterfaceC1022320cbL) it2.next()).LIZ(i, followFeedListWrapper);
                }
            }
        };
        followFeedModelV2.getClass();
        followFeedModelV2.y.add(interfaceC1022320cbL);
    }

    @Override // com.ss.android.ugc.aweme.common.presenter.BaseListPresenter
    public final boolean LJJJJLL(Object obj) {
        if (obj instanceof Aweme) {
            List items = ((AbstractC1023460cdB) this.mModel).getItems();
            if (!CollectionUtils.isEmpty(items)) {
                int size = items.size();
                for (int i = 0; i < size; i++) {
                    BaseFlowFeed baseFlowFeed = (BaseFlowFeed) items.get(i);
                    if (TextUtils.equals(((Aweme) obj).getAid(), C16EO.LIZIZ(baseFlowFeed.getAweme()))) {
                        ((AbstractC1023460cdB) this.mModel).deleteItem(baseFlowFeed);
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public final void LJJLIIIIJ(String str) {
        if (!ApmAgent.getServiceSwitch(str)) {
            return;
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("network_speed", Double.valueOf(C13Q2.LIZ().LIZ));
        eventMapBuilderNewBuilder.appendParam("network_speed_timestamp", C13Q2.LIZ().LIZIZ);
        eventMapBuilderNewBuilder.appendParam("network_status", TTNetInit.getEffectiveConnectionType());
        eventMapBuilderNewBuilder.appendParam("enter_from", "homepage_follow");
        TrackerAttributionWrapper.mobClickHelperOnEventV3(str, eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feed.presenter.FullFeedFollowFetchPresenter", "com.ss.android.ugc.aweme.feed.presenter.FullFeedFollowFetchPresenter", "reportNetInfoEvent", "(Ljava/lang/String;)V", "0");
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0043  */
    @Override // X.C2244551CmQ
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean sendRequest(java.lang.Object... r5) {
        /*
            r4 = this;
            boolean r0 = r4.LJJJLZIJ()
            if (r0 == 0) goto Lb
            java.lang.String r0 = "no_data_refresh_page"
            r4.LJJLIIIIJ(r0)
        Lb:
            X.0Z31 r1 = r4.b
            if (r1 == 0) goto L14
            boolean r0 = r4.c
            r1.Sn(r0)
        L14:
            if (r5 == 0) goto L43
            int r0 = r5.length
            if (r0 <= 0) goto L43
            r0 = 0
            r1 = r5[r0]
            boolean r0 = r1 instanceof java.lang.Integer
            if (r0 == 0) goto L43
            java.lang.Integer r1 = (java.lang.Integer) r1
            int r1 = r1.intValue()
        L26:
            T extends X.0G80 r0 = r4.mModel
            if (r0 == 0) goto L3e
            boolean r0 = r4.isLoading()
            if (r0 != 0) goto L3e
            java.util.Map<java.lang.String, java.lang.Boolean> r0 = com.ss.android.ugc.aweme.ug.report.FrameTabReporter.LIZ
            java.lang.Integer r3 = java.lang.Integer.valueOf(r1)
            java.lang.String r2 = "homepage_follow"
            java.lang.String r1 = "start"
            r0 = 0
            com.ss.android.ugc.aweme.ug.report.FrameTabReporter.LJIIJ(r3, r2, r1, r0)
        L3e:
            boolean r0 = super.sendRequest(r5)
            return r0
        L43:
            r1 = -1
            goto L26
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C20222613xl.sendRequest(java.lang.Object[]):boolean");
    }

    @Override // com.ss.android.ugc.aweme.common.presenter.BaseListPresenter, X.C2244551CmQ, X.InterfaceC410620Fwf
    public final void onFailed(Exception exc) {
        String message;
        K k;
        C1289380jY5.LIZIZ(C2178201A6l.LIZ(AppContextManager.INSTANCE.getApplicationContext(), exc), "feed", "follow", null);
        if (exc != null) {
            message = exc.getMessage();
        } else {
            message = "";
        }
        Map<String, Boolean> map = FrameTabReporter.LIZ;
        FrameTabReporter.LJIIJ(0, "homepage_follow", "failed", message);
        LJJJLIIL();
        C0Z31 c0z31 = this.b;
        if (c0z31 != null) {
            c0z31.Sn(this.c);
        }
        this.c = false;
        T t2 = this.mModel;
        if (t2 == 0) {
            return;
        }
        int listQueryType = ((AbstractC1023460cdB) t2).getListQueryType();
        if (listQueryType != 1) {
            if (listQueryType != 2) {
                if (listQueryType == 4 && (k = this.mView) != 0) {
                    ((C0XH9) k).showLoadMoreError(exc);
                }
            } else {
                K k2 = this.mView;
                if (k2 != 0) {
                    ((C0XH9) k2).showLoadLatestError(exc);
                }
            }
        } else {
            K k3 = this.mView;
            if (k3 != 0) {
                ((C0XH9) k3).showLoadError(exc);
            }
        }
        if (exc instanceof ApiServerException) {
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam(PushMessageHelper.ERROR_TYPE, "follow_feed_error");
            eventMapBuilderNewBuilder.appendParam("error_code", ((ApiException) exc).getErrorCode());
            TrackerAttributionWrapper.mobClickHelperOnEventV3("homepage_follow_monitor", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feed.presenter.FullFeedFollowFetchPresenter", "com.ss.android.ugc.aweme.feed.presenter.FullFeedFollowFetchPresenter", "onFailed", "(Ljava/lang/Exception;)V", "0");
            return;
        }
        EventMapBuilder eventMapBuilderNewBuilder2 = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder2.appendParam(PushMessageHelper.ERROR_TYPE, "follow_feed_error");
        eventMapBuilderNewBuilder2.appendParam("error_code", 4);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("homepage_follow_monitor", eventMapBuilderNewBuilder2.builder(), "com.ss.android.ugc.aweme.feed.presenter.FullFeedFollowFetchPresenter", "com.ss.android.ugc.aweme.feed.presenter.FullFeedFollowFetchPresenter", "onFailed", "(Ljava/lang/Exception;)V", "0");
    }

    @Override // com.ss.android.ugc.aweme.common.presenter.BaseListPresenter, X.InterfaceC1023640cdT
    public final void onItemInserted(List list, int i) {
        InterfaceC1023630cdS interfaceC1023630cdS = this.h;
        if (interfaceC1023630cdS != null) {
            interfaceC1023630cdS.onItemInserted(list, i);
        }
    }

    public final boolean LJJJLL(Object obj, int i) {
        List items = ((AbstractC1023460cdB) this.mModel).getItems();
        if (CollectionUtils.isEmpty(items)) {
            items = new ArrayList();
        }
        if (items.isEmpty()) {
            i = 0;
        } else {
            if (i >= 0) {
            }
            return false;
        }
        if (i <= items.size()) {
            items.add(i, obj);
            ((AbstractC1023460cdB) this.mModel).setItems(items);
            if (this.mView != 0) {
                if (((AbstractC1023460cdB) this.mModel).isDataEmpty()) {
                    ((C0XH9) this.mView).showLoadEmpty();
                    return true;
                }
                onItemInserted(((FollowFeedModelV2) this.mModel).LJJIZ(), i);
                return true;
            }
            return true;
        }
        return false;
    }

    public final void LJJLIIIJ(FragmentActivity fragmentActivity, boolean z, boolean z2, String str, int i, RefreshTrigger trigger, boolean z3, boolean z4) {
        String str2;
        String strLIZLLL;
        boolean z5;
        boolean z6;
        boolean z7;
        int i2;
        int i3;
        if (fragmentActivity == null) {
            return;
        }
        if (z3) {
            C1299460joL c1299460joLZk1 = C1299460joL.Zk1(fragmentActivity);
            if (c1299460joLZk1.Yk1()) {
                c1299460joLZk1.bl1("click_to_request");
            }
            if (z4) {
                ((FollowFeedModelV2) getModel()).b = System.currentTimeMillis();
                LJJ(new C1015390cQA<List<Aweme>>() { // from class: X.0cQ9
                    @Override // X.C1015390cQA, X.C0XH9
                    public final void showLoadEmpty() {
                        C1289380jY5.LJI("feed", "follow", null);
                    }

                    @Override // X.C1015390cQA, X.C0XH9
                    public final void showLoadError(Exception exc) {
                        C1289380jY5.LIZIZ(C2178201A6l.LIZ(AppContextManager.INSTANCE.getApplicationContext(), exc), "feed", "follow", null);
                    }

                    @Override // X.C1015390cQA, X.C0XH9
                    public final void onRefreshResult(List<List<Aweme>> list, boolean z8) {
                        int size;
                        C1289380jY5.LJI("feed", "follow", null);
                        InterfaceC20123613hn interfaceC20123613hnLIZJ = C19353610gt.LIZJ("homepage_follow");
                        if (list != null) {
                            size = list.size();
                        } else {
                            size = 0;
                        }
                        interfaceC20123613hnLIZJ.LJII(size);
                    }
                });
            }
        }
        if (z3) {
            int i4 = C20223013xp.LIZ(fragmentActivity).c;
            if (i4 != 2) {
                if (i4 != 3) {
                    i3 = 2;
                } else {
                    i3 = 7;
                }
            } else {
                i3 = 8;
            }
            C20223013xp.LIZ(fragmentActivity).Zk1(Integer.valueOf(i3));
        } else if (!z) {
            C20223013xp.LIZ(fragmentActivity).Zk1(3);
        }
        C1289380jY5.LJIIJJI(z2 ? 1 : 0, 0, "feed", "follow");
        List<Long> arrayList = new ArrayList<>();
        LegouBizServiceDefault.LJJIJLIJ().LJIJI();
        if (z3 && !z4) {
            C20223513xu c20223513xu = C782140UfR.LIZ(fragmentActivity).c;
            str2 = c20223513xu.LJFF;
            c20223513xu.LJFF = null;
        } else {
            str2 = null;
        }
        String str3 = "";
        if ((TextUtils.equals(str2, "widget") && !TextUtils.isEmpty(str)) || trigger == RefreshTrigger.BY_WIDGET) {
            strLIZLLL = "";
            str3 = str;
        } else if (!TextUtils.isEmpty("")) {
            strLIZLLL = "";
        } else {
            C142P c142p = C142P.LIZ;
            strLIZLLL = C142P.LIZLLL(false);
            if (!TextUtils.isEmpty(strLIZLLL)) {
                str3 = strLIZLLL;
            } else {
                str3 = strLIZLLL;
                strLIZLLL = "";
            }
        }
        Pair pair = new Pair(str3, strLIZLLL);
        String str4 = (String) pair.getFirst();
        String str5 = (String) pair.getSecond();
        if (TextUtils.isEmpty(str)) {
            C20222713xm c20222713xm = (C20222713xm) FollowLiveBubbleInsertUnbindExp.LIZIZ.getValue();
            if (c20222713xm == null) {
                c20222713xm = FollowLiveBubbleInsertUnbindExp.LIZ;
            }
            if (c20222713xm.LIZ()) {
                arrayList = C142P.LIZ.LJIILL();
            }
            if (C142P.LJI > 0 && System.currentTimeMillis() - C142P.LJI <= 30000) {
                C142P.LJFF = 1;
            }
            LegouBizServiceDefault.LJJIJLIJ().LJJII();
        }
        C142P.LIZ.LJJIIJZLJL();
        if (TextUtils.isEmpty(str4) && TextUtils.isEmpty(str) && ListUtils.isEmpty(arrayList)) {
            z5 = false;
        } else {
            z5 = true;
        }
        boolean z8 = FollowFeedRequestViewModel.g;
        C782100UfN.LIZ(fragmentActivity).d = z5;
        C782100UfN.LIZ(fragmentActivity).Yk1(str5, arrayList);
        if (z3 && !z4) {
            C19353610gt.LIZJ("homepage_follow").LJIIZILJ();
        }
        C20218813x9.LJJIJLIJ.getClass();
        C20220313xO c20220313xO = new C20220313xO(1);
        c20220313xO.LJIILJJIL = i;
        boolean z9 = !TextUtils.isEmpty(str5);
        c20220313xO.LJIIIIZZ = str4;
        c20220313xO.LJIIIZ = z9;
        boolean z10 = !arrayList.isEmpty();
        c20220313xO.LJIIL = arrayList;
        c20220313xO.LJIIJ = z10;
        C454030HkU pushDislikeBarParam = C454070HkY.LIZ().getDislikeBarData();
        Intrinsics.checkNotNullParameter(pushDislikeBarParam, "pushDislikeBarParam");
        c20220313xO.LJIJ = pushDislikeBarParam;
        if (!z4) {
            c20220313xO.LJII = str;
        }
        C20191513sk c20191513sk = C782140UfR.LIZ(fragmentActivity).d;
        if (trigger == RefreshTrigger.BY_FEED_BTN) {
            Intrinsics.checkNotNullParameter(trigger, "trigger");
            c20220313xO.LJJIJIIJIL = trigger;
            String str6 = c20191513sk.LIZIZ;
            c20191513sk.LIZIZ = null;
            c20220313xO.LJJIJIL = str6;
            String str7 = c20191513sk.LIZ;
            c20191513sk.LIZ = null;
            c20220313xO.LJJIJL = str7;
        }
        if (!z3) {
            if (trigger != RefreshTrigger.BY_NAV && trigger != RefreshTrigger.BY_PULL_DOWN) {
                z6 = false;
            } else {
                z6 = true;
            }
            if ((!z5) && z6) {
                z7 = true;
            } else {
                z7 = false;
            }
            c20220313xO.LJIILLIIL = z7;
            if (trigger == RefreshTrigger.AFTER_VCD_AUTHORIZE) {
                i2 = 1;
            } else {
                i2 = 0;
            }
            c20220313xO.LJI = i2;
        }
        sendRequest(1, c20220313xO);
        C454070HkY.LIZ().removePushDislikeBarData();
    }
}
