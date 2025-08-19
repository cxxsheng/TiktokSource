package X;

import Y.AConsumerS135S0100000_48;
import Y.AFunctionS479S0100000_48;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonObject;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.FeedItemList;
import com.ss.android.ugc.aweme.profile.panda.basic.alog.data.TriggerType;
import com.ss.android.ugc.aweme.profile.panda.utils.PandaLog;
import com.ss.android.ugc.aweme.profile.tab.api.data.WeakItem;
import com.ss.android.ugc.aweme.profile.tab.api.data.WeakPostAwemeList;
import com.ss.android.ugc.aweme.profile.tab.model.PostAwemeModel;
import com.ss.android.ugc.aweme.profile.tab.util.ProfileWeakPostManager;
import com.ss.android.ugc.aweme.profile.tab2.post_tab.PostAwemeAdapter;
import com.ss.android.ugc.aweme.profile.tab2.post_tab.PostTabFragment2;
import com.ss.android.ugc.aweme.utils.FormatExtensionKtKt;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS482S0200000_9;
import kotlin.jvm.internal.ALambdaS520S0200000_48;
import kotlin.jvm.internal.ALambdaS932S0100000_48;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Da1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2262341Da1 implements InterfaceC2263301DbZ, InterfaceC2262811Dam {
    public PostAwemeModel a;
    public InterfaceC2262711Dac b;
    public boolean c;

    @Override // X.InterfaceC1023640cdT
    public final /* synthetic */ void onItemDeletedNew(int i, String str) {
    }

    @Override // X.InterfaceC1023640cdT
    public final /* synthetic */ boolean onItemInsertedNew(C21012084x c21012084x) {
        return false;
    }

    @Override // X.InterfaceC2262811Dam
    public final void Fr() {
        PostAwemeModel postAwemeModel = this.a;
        if (postAwemeModel != null) {
            postAwemeModel.clearNotifyListener(this);
        }
        this.a = null;
    }

    @Override // X.InterfaceC2262811Dam
    public final boolean isLoading() {
        PostAwemeModel postAwemeModel = this.a;
        if (postAwemeModel != null) {
            return postAwemeModel.isLoading();
        }
        return false;
    }

    @Override // X.InterfaceC2262811Dam
    public final void unBindView() {
        this.b = null;
        PostAwemeModel postAwemeModel = this.a;
        if (postAwemeModel != null) {
            postAwemeModel.clearNotifyListener(this);
        }
        this.a = null;
    }

    public final void LIZLLL() {
        Integer numValueOf;
        InterfaceC2262711Dac interfaceC2262711Dac;
        PostAwemeModel postAwemeModel = this.a;
        if (postAwemeModel != null && (numValueOf = Integer.valueOf(postAwemeModel.getListQueryType())) != null) {
            if (numValueOf.intValue() == 1) {
                InterfaceC2262711Dac interfaceC2262711Dac2 = this.b;
                if (interfaceC2262711Dac2 != null) {
                    interfaceC2262711Dac2.showLoading();
                    return;
                }
                return;
            }
            if (numValueOf.intValue() == 4) {
                InterfaceC2262711Dac interfaceC2262711Dac3 = this.b;
                if (interfaceC2262711Dac3 == null) {
                    return;
                }
                interfaceC2262711Dac3.showLoadMoreLoading();
                return;
            }
            if (numValueOf.intValue() == Integer.MAX_VALUE) {
                InterfaceC2262711Dac interfaceC2262711Dac4 = this.b;
                if (interfaceC2262711Dac4 == null) {
                    return;
                }
                interfaceC2262711Dac4.showLoadMoreLoading();
                return;
            }
            if (numValueOf.intValue() != 2 || (interfaceC2262711Dac = this.b) == null) {
                return;
            }
            interfaceC2262711Dac.qf();
        }
    }

    public final void LIZ() {
        PostAwemeAdapter awemeAdapter;
        Observable observableLJJJJL;
        Observable map;
        Observable observableObserveOn;
        final PostAwemeAdapter awemeAdapter2;
        Observable<WeakPostAwemeList> observableLJJJJLI;
        Observable<R> map2;
        Observable observableObserveOn2;
        if (this.c) {
            return;
        }
        if (ProfileWeakPostManager.LIZ.LIZLLL()) {
            try {
                InterfaceC2262711Dac interfaceC2262711Dac = this.b;
                if (interfaceC2262711Dac != null && (awemeAdapter2 = interfaceC2262711Dac.getAwemeAdapter()) != null) {
                    this.c = true;
                    final LinkedHashMap<WeakItem, Integer> linkedHashMapLJIIJJI = C2261691DXo.LJIIJJI(awemeAdapter2.mItems);
                    PostAwemeModel postAwemeModel = this.a;
                    if (postAwemeModel != null && (observableLJJJJLI = postAwemeModel.LJJJJLI(FormatExtensionKtKt.toJSONString(linkedHashMapLJIIJJI.keySet()))) != null && (map2 = observableLJJJJLI.map(new AFunctionS479S0100000_48((Function1) new Function1<WeakPostAwemeList, WeakPostAwemeList>() { // from class: com.ss.android.ugc.aweme.profile.tab.presenter.PostAwemeListPresenter$fetchWeakPostList2$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        /* JADX WARN: Removed duplicated region for block: B:44:0x014e  */
                        /* JADX WARN: Removed duplicated region for block: B:47:0x015e  */
                        @Override // kotlin.jvm.functions.Function1
                        /*
                            Code decompiled incorrectly, please refer to instructions dump.
                            To view partially-correct add '--show-bad-code' argument
                        */
                        public /* bridge */ /* synthetic */ com.ss.android.ugc.aweme.profile.tab.api.data.WeakPostAwemeList invoke(com.ss.android.ugc.aweme.profile.tab.api.data.WeakPostAwemeList r15) {
                            /*
                                Method dump skipped, instructions count: 1140
                                To view this dump add '--comments-level debug' option
                            */
                            throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.profile.tab.presenter.PostAwemeListPresenter$fetchWeakPostList2$1.invoke(java.lang.Object):java.lang.Object");
                        }
                    }, 27))) != 0 && (observableObserveOn2 = map2.observeOn(AndroidSchedulers.mainThread())) != null) {
                        observableObserveOn2.subscribe(new AConsumerS135S0100000_48((Function1) new ALambdaS520S0200000_48(this, awemeAdapter2, 100), 78), new AConsumerS135S0100000_48((Function1) new ALambdaS932S0100000_48(this, 375), 78));
                        return;
                    }
                    return;
                }
                return;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.pr.tab.pre.pos23", "fetchWeakPostList2", "java/lang/Throwable", ProfileManager.VERSION);
                C10RI.LIZIZ(th);
                this.c = false;
                return;
            }
        }
        try {
            InterfaceC2262711Dac interfaceC2262711Dac2 = this.b;
            if (interfaceC2262711Dac2 != null && (awemeAdapter = interfaceC2262711Dac2.getAwemeAdapter()) != null) {
                LinkedHashMap<String, Integer> linkedHashMapLJ = C2261691DXo.LJ(awemeAdapter.mItems);
                if (!linkedHashMapLJ.isEmpty()) {
                    this.c = true;
                    JsonObject jsonObjectLJFF = C2261691DXo.LJFF(awemeAdapter.mItems);
                    PostAwemeModel postAwemeModel2 = this.a;
                    if (postAwemeModel2 != null && (observableLJJJJL = postAwemeModel2.LJJJJL(jsonObjectLJFF, FormatExtensionKtKt.toJSONString(linkedHashMapLJ.keySet()))) != null && (map = observableLJJJJL.map(new AFunctionS479S0100000_48((Function1) new ALambdaS482S0200000_9((Map) linkedHashMapLJ, (Map<String, Integer>) awemeAdapter, (PostAwemeAdapter) 52), 27))) != null && (observableObserveOn = map.observeOn(AndroidSchedulers.mainThread())) != null) {
                        observableObserveOn.subscribe(new AConsumerS135S0100000_48((Function1) new ALambdaS520S0200000_48(this, awemeAdapter, 99), 78), new AConsumerS135S0100000_48((Function1) new ALambdaS932S0100000_48(this, 374), 78));
                    }
                }
            }
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.pr.tab.pre.pos23", "fetweapoli", "java/lang/Throwable", ProfileManager.VERSION);
            C10RI.LIZIZ(th2);
            this.c = false;
        }
    }

    @Override // X.InterfaceC410620Fwf
    public final void onSuccess() {
        Integer numValueOf;
        InterfaceC2262711Dac interfaceC2262711Dac;
        FeedItemList feedItemList;
        FeedItemList feedItemList2;
        FeedItemList feedItemList3;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("post aweme list presenter onsuccess type:");
        PostAwemeModel postAwemeModel = this.a;
        FeedItemList feedItemList4 = null;
        List<Aweme> items = null;
        FeedItemList feedItemList5 = null;
        FeedItemList feedItemList6 = null;
        if (postAwemeModel != null) {
            numValueOf = Integer.valueOf(postAwemeModel.getListQueryType());
        } else {
            numValueOf = null;
        }
        sb.append(numValueOf);
        PandaLog.LIZLLL("PostTabFragment2TAG", StringBuilderCache.release(sb));
        LIZIZ(true, this.a, null);
        PostAwemeModel postAwemeModel2 = this.a;
        if (postAwemeModel2 != null) {
            Integer numValueOf2 = Integer.valueOf(postAwemeModel2.getListQueryType());
            int i = 0;
            boolean zIsHasMore = false;
            int i2 = 0;
            if (numValueOf2 != null) {
                if (numValueOf2.intValue() == 1) {
                    PostAwemeModel postAwemeModel3 = this.a;
                    if (postAwemeModel3 != null && postAwemeModel3.isDataEmpty()) {
                        InterfaceC2262711Dac interfaceC2262711Dac2 = this.b;
                        if (interfaceC2262711Dac2 != null) {
                            interfaceC2262711Dac2.showLoadEmpty();
                            return;
                        }
                        return;
                    }
                    InterfaceC2262711Dac interfaceC2262711Dac3 = this.b;
                    if (interfaceC2262711Dac3 == null) {
                        return;
                    }
                    PostAwemeModel postAwemeModel4 = this.a;
                    if (postAwemeModel4 != null) {
                        items = postAwemeModel4.getItems();
                    }
                    PostAwemeModel postAwemeModel5 = this.a;
                    if (postAwemeModel5 != null) {
                        zIsHasMore = postAwemeModel5.isHasMore();
                    }
                    interfaceC2262711Dac3.onRefreshResult(items, zIsHasMore);
                    return;
                }
                if (numValueOf2.intValue() == 4) {
                    InterfaceC2262711Dac interfaceC2262711Dac4 = this.b;
                    if (interfaceC2262711Dac4 == null) {
                        return;
                    }
                    PostAwemeModel postAwemeModel6 = this.a;
                    if (postAwemeModel6 != null) {
                        feedItemList5 = postAwemeModel6.k;
                        i2 = postAwemeModel6.o;
                    }
                    interfaceC2262711Dac4.Zb(feedItemList5, i2);
                    return;
                }
                if (numValueOf2.intValue() == 2) {
                    InterfaceC2262711Dac interfaceC2262711Dac5 = this.b;
                    if (interfaceC2262711Dac5 == null) {
                        return;
                    }
                    PostAwemeModel postAwemeModel7 = this.a;
                    if (postAwemeModel7 != null) {
                        feedItemList2 = postAwemeModel7.k;
                        feedItemList3 = postAwemeModel7.f11850m;
                        feedItemList6 = postAwemeModel7.l;
                    } else {
                        feedItemList2 = null;
                        feedItemList3 = null;
                    }
                    interfaceC2262711Dac5.Mc(feedItemList2, feedItemList3, feedItemList6);
                    return;
                }
                if (numValueOf2.intValue() != Integer.MAX_VALUE || (interfaceC2262711Dac = this.b) == null) {
                    return;
                }
                PostAwemeModel postAwemeModel8 = this.a;
                if (postAwemeModel8 != null) {
                    feedItemList = postAwemeModel8.k;
                    feedItemList4 = postAwemeModel8.l;
                    i = postAwemeModel8.p;
                } else {
                    feedItemList = null;
                }
                interfaceC2262711Dac.uc(feedItemList, feedItemList4, i);
            }
        }
    }

    @Override // X.InterfaceC1023640cdT
    public final void onDelete(C083W c083w) {
        InterfaceC2262711Dac interfaceC2262711Dac = this.b;
        if (interfaceC2262711Dac != null) {
            interfaceC2262711Dac.onDelete(c083w);
        }
    }

    @Override // X.InterfaceC1023640cdT
    public final void onItemChanged(int i) {
        InterfaceC2262711Dac interfaceC2262711Dac = this.b;
        if (interfaceC2262711Dac != null) {
            interfaceC2262711Dac.onItemChanged(i);
        }
    }

    @Override // X.InterfaceC1023640cdT
    public final void onItemDeleted(int i) {
        InterfaceC2262711Dac interfaceC2262711Dac = this.b;
        if (interfaceC2262711Dac != null) {
            interfaceC2262711Dac.onItemDeleted(i);
        }
    }

    @Override // X.InterfaceC2262811Dam
    public final boolean lh1(Aweme aweme) {
        PostAwemeModel postAwemeModel = this.a;
        if (postAwemeModel != null) {
            return postAwemeModel.deleteItem(aweme);
        }
        return false;
    }

    @Override // X.InterfaceC2262811Dam
    public final void tr0(InterfaceC2262781Daj interfaceC2262781Daj) {
        InterfaceC2262711Dac interfaceC2262711Dac;
        if (interfaceC2262781Daj instanceof InterfaceC2262711Dac) {
            interfaceC2262711Dac = (InterfaceC2262711Dac) interfaceC2262781Daj;
        } else {
            interfaceC2262711Dac = null;
        }
        this.b = interfaceC2262711Dac;
    }

    @Override // X.InterfaceC2262811Dam
    public final void NP0(AbstractC1023460cdB<Aweme, FeedItemList> model) {
        PostAwemeModel postAwemeModel;
        Intrinsics.checkNotNullParameter(model, "model");
        if ((model instanceof PostAwemeModel) && (postAwemeModel = (PostAwemeModel) model) != null) {
            this.a = postAwemeModel;
            postAwemeModel.addNotifyListener(this);
        }
    }

    public final void LIZJ(String newPageFrom) {
        Intrinsics.checkNotNullParameter(newPageFrom, "newPageFrom");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("sendRequest() queryType: ");
        sb.append(1);
        sb.append(", awemeId: ");
        sb.append((String) null);
        PandaLog.LIZLLL("PostTabFragment2TAG", StringBuilderCache.release(sb));
        zp(new C2262581DaP(1, null, 0L, 0, 0, null, newPageFrom, false, false, 0, null, null, 4028));
    }

    @Override // X.InterfaceC2262811Dam
    public final void v31(C2262611DaS param) {
        Intrinsics.checkNotNullParameter(param, "param");
        zp(new C2262581DaP(param.LIZ, param.LIZIZ, 0L, 0, 0, param.LIZLLL, param.LJ, param.LJFF, false, param.LJI, param.LJII, param.LJIIIIZZ, 284));
    }

    @Override // X.InterfaceC410620Fwf
    public final void onFailed(Exception exc) {
        Integer numValueOf;
        InterfaceC2262711Dac interfaceC2262711Dac;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("post aweme list presenter onFailed type:");
        PostAwemeModel postAwemeModel = this.a;
        Integer numValueOf2 = null;
        if (postAwemeModel != null) {
            numValueOf2 = Integer.valueOf(postAwemeModel.getListQueryType());
        }
        sb.append(numValueOf2);
        PandaLog.LIZLLL("PostTabFragment2TAG", StringBuilderCache.release(sb));
        LIZIZ(false, this.a, exc);
        PostAwemeModel postAwemeModel2 = this.a;
        if (postAwemeModel2 != null && (numValueOf = Integer.valueOf(postAwemeModel2.getListQueryType())) != null) {
            if (numValueOf.intValue() == 1) {
                InterfaceC2262711Dac interfaceC2262711Dac2 = this.b;
                if (interfaceC2262711Dac2 != null) {
                    interfaceC2262711Dac2.showLoadError(exc);
                    return;
                }
                return;
            }
            if (numValueOf.intValue() == 4) {
                InterfaceC2262711Dac interfaceC2262711Dac3 = this.b;
                if (interfaceC2262711Dac3 == null) {
                    return;
                }
                interfaceC2262711Dac3.showLoadMoreError(exc);
                return;
            }
            if (numValueOf.intValue() == 2) {
                InterfaceC2262711Dac interfaceC2262711Dac4 = this.b;
                if (interfaceC2262711Dac4 == null) {
                    return;
                }
                interfaceC2262711Dac4.qh(exc);
                return;
            }
            if (numValueOf.intValue() != Integer.MAX_VALUE || (interfaceC2262711Dac = this.b) == null) {
                return;
            }
            interfaceC2262711Dac.Q5(exc);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:78:0x00d9  */
    /* JADX WARN: Removed duplicated region for block: B:88:? A[RETURN, SYNTHETIC] */
    @Override // X.InterfaceC2262811Dam
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void zp(X.C2262581DaP r13) {
        /*
            Method dump skipped, instructions count: 224
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2262341Da1.zp(X.1DaP):void");
    }

    @Override // X.InterfaceC2262811Dam
    public final void hx(int i, Aweme aweme) {
        PostAwemeModel postAwemeModel = this.a;
        if (postAwemeModel != null) {
            postAwemeModel.LJJJJJ(i, aweme);
        }
    }

    @Override // X.InterfaceC1023640cdT
    public final void onItemInserted(List<Aweme> list, int i) {
        InterfaceC2262711Dac interfaceC2262711Dac = this.b;
        if (interfaceC2262711Dac != null) {
            interfaceC2262711Dac.onItemInserted(list, i);
        }
    }

    @Override // X.InterfaceC2262811Dam
    public final boolean j4(int i, Aweme aweme) {
        PostAwemeModel postAwemeModel = this.a;
        if (postAwemeModel != null) {
            return postAwemeModel.insertItem(i, aweme);
        }
        return false;
    }

    public final void LIZIZ(boolean z, PostAwemeModel postAwemeModel, Throwable th) {
        C2262331Da0 c2262331Da0;
        PostTabFragment2 postTabFragment2;
        C565660M0j c565660M0jQq;
        C0LQF c0lqf;
        int size;
        if (!C01AV.LIZ) {
            return;
        }
        InterfaceC2262711Dac interfaceC2262711Dac = this.b;
        String uid = null;
        if (!(interfaceC2262711Dac instanceof C2262331Da0) || (c2262331Da0 = (C2262331Da0) interfaceC2262711Dac) == null || (postTabFragment2 = c2262331Da0.b) == null || (c565660M0jQq = postTabFragment2.qq()) == null || (c0lqf = (C0LQF) c565660M0jQq.LIZIZ(C0LQF.class)) == null || postAwemeModel == null) {
            return;
        }
        int listQueryType = postAwemeModel.getListQueryType();
        boolean zIsHasMore = postAwemeModel.isHasMore();
        List<Aweme> items = postAwemeModel.getItems();
        if (items != null) {
            size = items.size();
        } else {
            size = -1;
        }
        int i = postAwemeModel.E;
        FeedItemList data = postAwemeModel.getData();
        if (data != null) {
            uid = data.getUid();
        }
        c0lqf.oi0(new C547110LRa(TriggerType.POST_RESPONSE, new C2263931Dca(listQueryType, z, zIsHasMore, size, i, uid, th)));
    }
}
