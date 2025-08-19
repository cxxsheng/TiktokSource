package X;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.LifecycleOwner;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.model.ECUrlModel;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.ies.uikit.recyclerview.RecyclerViewWithFooterAdapter;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.facebook.drawee.view.SimpleDraweeView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.commerce.model.CommerceBaseResponse;
import com.ss.android.ugc.aweme.commerce.sdk.eckolvideo.model.KolVideoParams;
import com.ss.android.ugc.aweme.commerce.sdk.eckolvideo.utils.KolVideoDataExtension;
import com.ss.android.ugc.aweme.commerce.sdk.eckolvideo.utils.KolVideoListRepository;
import com.ss.android.ugc.aweme.commerce.sdk.eckolvideo.viewmodel.ECKolVideoDoubleListVM;
import com.ss.android.ugc.aweme.detail.arch.DetailFeedRouter;
import com.ss.android.ugc.aweme.detail.extensions.data.DetailDataEvent;
import com.ss.android.ugc.aweme.detail.listener.IDetailFeedListener;
import com.ss.android.ugc.aweme.detail.param.DetailFeedParam;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeStatistics;
import io.reactivex.Observable;
import io.reactivex.Observer;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.149r, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C202616149r extends RecyclerViewWithFooterAdapter {
    public final LifecycleOwner a;
    public final RecyclerView b;
    public final ECKolVideoDoubleListVM c;
    public final List<Aweme> d;
    public C1051560dMV e;
    public final ArrayList<String> f;
    public String g;
    public final C202619149u h;

    @Override // com.bytedance.ies.uikit.recyclerview.RecyclerViewWithFooterAdapter
    public final int getBasicItemCount() {
        return ((ArrayList) this.d).size();
    }

    @Override // com.bytedance.ies.uikit.recyclerview.RecyclerViewWithFooterAdapter
    public final void onBindFooterViewHolder(RecyclerView.ViewHolder viewHolder) {
        C1051560dMV c1051560dMV;
        if ((viewHolder instanceof C1051560dMV) && (c1051560dMV = (C1051560dMV) viewHolder) != null) {
            DmtStatusView.Builder builderCreateDefaultBuilder = DmtStatusView.Builder.createDefaultBuilder(c1051560dMV.a.getContext());
            builderCreateDefaultBuilder.setColorMode(0);
            c1051560dMV.b.setBuilder(builderCreateDefaultBuilder);
        }
    }

    public final boolean LLLLIL(String str) {
        if (str == null) {
            return true;
        }
        for (Aweme aweme : this.d) {
            if (Intrinsics.areEqual(aweme.getAid(), str)) {
                if (aweme != null) {
                    this.b.scrollToPosition(((ArrayList) this.d).indexOf(aweme));
                    return true;
                }
                return false;
            }
        }
        return false;
    }

    @Override // com.bytedance.ies.uikit.recyclerview.RecyclerViewWithFooterAdapter
    public final RecyclerView.ViewHolder onCreateFooterViewHolder(ViewGroup parent) throws Throwable {
        StaggeredGridLayoutManager.LayoutParams layoutParams;
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d072d, parent, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        C1051560dMV c1051560dMV = new C1051560dMV(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        ViewGroup.LayoutParams layoutParams2 = c1051560dMV.itemView.getLayoutParams();
        if ((layoutParams2 instanceof StaggeredGridLayoutManager.LayoutParams) && (layoutParams = (StaggeredGridLayoutManager.LayoutParams) layoutParams2) != null) {
            layoutParams.setFullSpan(true);
        }
        this.e = c1051560dMV;
        Intrinsics.checkNotNull(c1051560dMV, "null cannot be cast to non-null type com.ss.android.ugc.aweme.commerce.sdk.commentlist.viewholder.LoadMoreViewHolder");
        return c1051560dMV;
    }

    @Override // com.bytedance.ies.uikit.recyclerview.RecyclerViewWithFooterAdapter
    public final RecyclerView.ViewHolder onCreateBasicViewHolder(ViewGroup parent, int i) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        int i2 = C202615149q.e;
        ArrayList<String> watchedVideoList = this.f;
        Map<String, Integer> awemeSourceTypeData = this.c.b;
        Intrinsics.checkNotNullParameter(watchedVideoList, "watchedVideoList");
        Intrinsics.checkNotNullParameter(awemeSourceTypeData, "awemeSourceTypeData");
        Context context = parent.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        return new C202615149q(new C1363850lUC(context), watchedVideoList, awemeSourceTypeData);
    }

    @Override // com.bytedance.ies.uikit.recyclerview.RecyclerViewWithFooterAdapter
    public final void onBindBasicViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        final C202615149q c202615149q;
        C1363850lUC c1363850lUC;
        List<String> urlList;
        String uri;
        int iIntValue;
        Integer height;
        Integer width;
        String str = null;
        if ((viewHolder instanceof C202615149q) && (c202615149q = (C202615149q) viewHolder) != null) {
            final Aweme item = (Aweme) ((ArrayList) this.d).get(i);
            final ECKolVideoDoubleListVM viewModel = this.c;
            final LifecycleOwner lifecycleOwner = this.a;
            final C202619149u exitListener = this.h;
            Intrinsics.checkNotNullParameter(item, "item");
            Intrinsics.checkNotNullParameter(viewModel, "viewModel");
            Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
            Intrinsics.checkNotNullParameter(exitListener, "exitListener");
            C202614149p c202614149pLIZ = C407830FsA.LIZ(item);
            c202614149pLIZ.LJIIJ = c202615149q.c.get(c202614149pLIZ.LIZ);
            c202615149q.d = c202614149pLIZ;
            View view = c202615149q.itemView;
            if ((view instanceof C1363850lUC) && (c1363850lUC = (C1363850lUC) view) != null) {
                C202614149p cardVO = C407830FsA.LIZ(item);
                C0G2L c0g2l = new C0G2L() { // from class: X.0G24
                    /* JADX WARN: Type inference failed for: r3v0, types: [X.0G2K] */
                    @Override // X.C0G2L
                    public final void LIZ(long j, String str2, boolean z) {
                        final ECKolVideoDoubleListVM eCKolVideoDoubleListVM = viewModel;
                        Long lValueOf = Long.valueOf(Long.parseLong(str2));
                        final C408320Fsx c408320Fsx = new C408320Fsx(lValueOf, z, j, System.currentTimeMillis());
                        final C202615149q c202615149q2 = c202615149q;
                        final ?? r3 = new C0G23() { // from class: X.0G2K
                            @Override // X.C0G23
                            public final void LIZ(long j2, String awemeId, boolean z2) {
                                C1363850lUC c1363850lUC2;
                                Intrinsics.checkNotNullParameter(awemeId, "awemeId");
                                View view2 = c202615149q2.itemView;
                                if ((view2 instanceof C1363850lUC) && (c1363850lUC2 = (C1363850lUC) view2) != null) {
                                    c1363850lUC2.LIZ(j2, z2);
                                }
                            }
                        };
                        eCKolVideoDoubleListVM.getClass();
                        if (lValueOf != null) {
                            lValueOf.longValue();
                            KolVideoListRepository.a.getClass();
                            Observable<CommerceBaseResponse> observableSubscribeOn = KolVideoListRepository.c.diggVideo(lValueOf, z ? 1 : 0, null, System.currentTimeMillis(), 0, 0).subscribeOn(Schedulers.io());
                            Intrinsics.checkNotNullExpressionValue(observableSubscribeOn, "subscribeOn(...)");
                            observableSubscribeOn.observeOn(AndroidSchedulers.mainThread()).subscribe(new Observer<CommerceBaseResponse>() { // from class: X.0G22
                                @Override // io.reactivex.Observer
                                public final void onComplete() {
                                }

                                @Override // io.reactivex.Observer
                                public final void onSubscribe(Disposable d) {
                                    Intrinsics.checkNotNullParameter(d, "d");
                                }

                                @Override // io.reactivex.Observer
                                public final void onError(Throwable e) {
                                    Intrinsics.checkNotNullParameter(e, "e");
                                    C0G23 c0g23 = r3;
                                    if (c0g23 != null) {
                                        String string = c408320Fsx.LIZ.toString();
                                        C408320Fsx c408320Fsx2 = c408320Fsx;
                                        c0g23.LIZ(c408320Fsx2.LIZJ, string, c408320Fsx2.LIZIZ);
                                    }
                                }

                                @Override // io.reactivex.Observer
                                public final void onNext(CommerceBaseResponse commerceBaseResponse) {
                                    List<Aweme> second;
                                    Object next;
                                    long j2;
                                    CommerceBaseResponse t2 = commerceBaseResponse;
                                    Intrinsics.checkNotNullParameter(t2, "t");
                                    if (t2.getStatusCode() == 0) {
                                        Pair<Boolean, List<Aweme>> value = eCKolVideoDoubleListVM.a.getValue();
                                        if (value != null && (second = value.getSecond()) != null) {
                                            C408320Fsx c408320Fsx2 = c408320Fsx;
                                            Iterator<T> it = second.iterator();
                                            while (true) {
                                                if (it.hasNext()) {
                                                    next = it.next();
                                                    if (Intrinsics.areEqual(((Aweme) next).getAid(), c408320Fsx2.LIZ.toString())) {
                                                        break;
                                                    }
                                                } else {
                                                    next = null;
                                                    break;
                                                }
                                            }
                                            Aweme aweme = (Aweme) next;
                                            if (aweme != null) {
                                                C408320Fsx c408320Fsx3 = c408320Fsx;
                                                C0G23 c0g23 = r3;
                                                aweme.setUserDigg(c408320Fsx3.LIZIZ ? 1 : 0);
                                                AwemeStatistics statistics = aweme.getStatistics();
                                                if (statistics != null) {
                                                    long diggCount = statistics.getDiggCount();
                                                    if (c408320Fsx3.LIZIZ) {
                                                        j2 = diggCount + 1;
                                                    } else {
                                                        j2 = diggCount - 1;
                                                    }
                                                    AwemeStatistics statistics2 = aweme.getStatistics();
                                                    if (statistics2 != null) {
                                                        statistics2.setDiggCount(j2);
                                                    }
                                                    if (c0g23 != null) {
                                                        c0g23.LIZ(j2, c408320Fsx3.LIZ.toString(), c408320Fsx3.LIZIZ);
                                                        return;
                                                    }
                                                    return;
                                                }
                                                return;
                                            }
                                            return;
                                        }
                                        return;
                                    }
                                    C0G23 c0g232 = r3;
                                    if (c0g232 == null) {
                                        return;
                                    }
                                    String string = c408320Fsx.LIZ.toString();
                                    C408320Fsx c408320Fsx4 = c408320Fsx;
                                    c0g232.LIZ(c408320Fsx4.LIZJ, string, c408320Fsx4.LIZIZ);
                                }
                            });
                        }
                    }
                };
                Intrinsics.checkNotNullParameter(cardVO, "cardVO");
                c1363850lUC.h = cardVO.LIZ;
                c1363850lUC.i = cardVO.LJI;
                c1363850lUC.j = cardVO.LJII;
                c1363850lUC.k = c0g2l;
                UrlModel urlModel = cardVO.LJ;
                String str2 = cardVO.LIZJ;
                if (cardVO.LIZIZ == 68) {
                    c1363850lUC.a.setAspectRatio(1.0f);
                    c1363850lUC.g.setVisibility(8);
                } else {
                    c1363850lUC.a.setAspectRatio(0.8262911f);
                    c1363850lUC.g.setVisibility(0);
                }
                SimpleDraweeView simpleDraweeView = c1363850lUC.a;
                C1894460zI1 c1894460zI1 = C1894460zI1.LIZ;
                C0DOK.LIZ(c1894460zI1).setCallerContext(simpleDraweeView, "ec_comment", "kol_video_card_cover");
                int iIntValue2 = -1;
                C0DOK.LIZ(c1894460zI1).bindImage(simpleDraweeView, str2, -1, -1);
                ECUrlModel eCUrlModel = new ECUrlModel();
                if (urlModel != null) {
                    urlList = urlModel.getUrlList();
                } else {
                    urlList = null;
                }
                eCUrlModel.setUrlList(urlList);
                if (urlModel != null) {
                    uri = urlModel.getUri();
                } else {
                    uri = null;
                }
                eCUrlModel.setUri(uri);
                if (urlModel != null && (width = urlModel.getWidth()) != null) {
                    iIntValue = width.intValue();
                } else {
                    iIntValue = -1;
                }
                eCUrlModel.setWidth(iIntValue);
                if (urlModel != null && (height = urlModel.getHeight()) != null) {
                    iIntValue2 = height.intValue();
                }
                eCUrlModel.setHeight(iIntValue2);
                List<String> urlList2 = eCUrlModel.getUrlList();
                if (urlList2 != null) {
                    str = (String) CollectionsKt___CollectionsKt.firstOrNull((List) urlList2);
                }
                if (C1027390cjW.LIZ(str)) {
                    SimpleDraweeView simpleDraweeView2 = c1363850lUC.b;
                    C0DOK.LIZ(c1894460zI1).setCallerContext(simpleDraweeView2, "ec_comment", "kol_video_card_avatar");
                    C0DOK.LIZ(c1894460zI1).bindImage(simpleDraweeView2, eCUrlModel, eCUrlModel.getWidth(), eCUrlModel.getHeight());
                }
                c1363850lUC.c.setText(cardVO.LIZLLL);
                c1363850lUC.d.setText(cardVO.LJFF);
                c1363850lUC.LIZ(cardVO.LJII, cardVO.LJI);
            }
            View view2 = c202615149q.itemView;
            if ((view2 instanceof C1363850lUC) && view2 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view2, new C04DP() { // from class: X.149n
                    @Override // X.C04DP
                    public final void LIZ(View v) throws JSONException {
                        String str3;
                        Integer numValueOf;
                        String str4;
                        Integer num;
                        Integer num2;
                        Integer num3;
                        String enterFrom;
                        String str5;
                        int iIntValue3;
                        String strOptString;
                        Intrinsics.checkNotNullParameter(v, "v");
                        Context context = c202615149q.a.getContext();
                        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                        C202615149q c202615149q2 = c202615149q;
                        C202614149p c202614149p = c202615149q2.d;
                        int adapterPosition = c202615149q2.getAdapterPosition() + 1;
                        C202610149l c202610149l = new C202610149l("kol_video_click");
                        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = null;
                        if (c202614149p != null) {
                            str3 = c202614149p.LIZ;
                        } else {
                            str3 = null;
                        }
                        c202610149l.LJ = str3;
                        if (c202614149p != null) {
                            numValueOf = Integer.valueOf(c202614149p.LIZIZ);
                        } else {
                            numValueOf = null;
                        }
                        c202610149l.LJFF = numValueOf;
                        if (c202614149p != null) {
                            str4 = c202614149p.LJIIIZ;
                        } else {
                            str4 = null;
                        }
                        c202610149l.LJII = str4;
                        c202610149l.LJI = Integer.valueOf(adapterPosition);
                        if (c202614149p != null) {
                            num = c202614149p.LJIIJ;
                        } else {
                            num = null;
                        }
                        c202610149l.LJIIIIZZ = num;
                        c202610149l.LJIIIZ = "kol_video_page";
                        if (c202614149p != null) {
                            num2 = c202614149p.LJIIJ;
                        } else {
                            num2 = null;
                        }
                        C1067640dmR.LIZIZ(c202610149l, context, num2);
                        Context context2 = c202615149q.a.getContext();
                        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                        Aweme aweme = item;
                        C202615149q c202615149q3 = c202615149q;
                        C202614149p c202614149p2 = c202615149q3.d;
                        if (c202614149p2 != null) {
                            num3 = c202614149p2.LJIIJ;
                        } else {
                            num3 = null;
                        }
                        ECKolVideoDoubleListVM viewModel2 = viewModel;
                        int adapterPosition2 = c202615149q3.getAdapterPosition() + 1;
                        LifecycleOwner lifecycleOwner2 = lifecycleOwner;
                        final InterfaceC202620149v interfaceC202620149v = exitListener;
                        Intrinsics.checkNotNullParameter(aweme, "aweme");
                        Intrinsics.checkNotNullParameter(viewModel2, "viewModel");
                        if (lifecycleOwner2 != null) {
                            DetailFeedParam detailFeedParam = new DetailFeedParam();
                            detailFeedParam.setAid(aweme.getAid());
                            detailFeedParam.setEnterFrom("kol_video_page");
                            KolVideoParams kolVideoParams = viewModel2.i;
                            if (kolVideoParams != null) {
                                enterFrom = kolVideoParams.getEnterFrom();
                            } else {
                                enterFrom = null;
                            }
                            detailFeedParam.setPreviousPage(enterFrom);
                            KolVideoParams kolVideoParams2 = viewModel2.i;
                            if (kolVideoParams2 != null) {
                                JSONObject jSONObject = new JSONObject();
                                try {
                                    jSONObject.put("EVENT_ORIGIN_FEATURE", "TEMAI");
                                    jSONObject.put("kol_video_rank", adapterPosition2);
                                    jSONObject.put("kol_video_id", aweme.getAid());
                                    if (aweme.getAwemeType() == 68) {
                                        str5 = "tuwen";
                                    } else {
                                        str5 = UGCMonitor.TYPE_VIDEO;
                                    }
                                    jSONObject.put("kol_video_type", str5);
                                    jSONObject.put("kol_author_id", aweme.getAuthorUid());
                                    if (num3 != null) {
                                        iIntValue3 = num3.intValue();
                                    } else {
                                        iIntValue3 = -1;
                                    }
                                    jSONObject.put("is_pioneer_test_video", String.valueOf(iIntValue3));
                                    jSONObject.put("kol_video_source_page", "kol_video_page");
                                    JSONObject jSONObjectLJ = C1027390cjW.LJ(C1067630dmQ.LIZ(kolVideoParams2, num3).getTracker());
                                    if (jSONObjectLJ != null && (strOptString = jSONObjectLJ.optString("entrance_info")) != null) {
                                        jSONObject.put("entrance_info", strOptString);
                                    }
                                } catch (JSONException e) {
                                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.eck.ut.kol", "stawli", "org/json/JSONException", ProfileManager.VERSION);
                                    EnsureManager.ensureNotReachHere(e);
                                }
                                strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
                            }
                            detailFeedParam.setTracker(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
                            IDetailFeedListener iDetailFeedListener = new IDetailFeedListener() { // from class: X.149s
                                @Override // com.ss.android.ugc.aweme.detail.listener.IDetailFeedListener
                                public final void onExit() {
                                    IDetailFeedListener.DefaultImpls.onExit(this);
                                }

                                @Override // com.ss.android.ugc.aweme.detail.listener.IDetailFeedListener
                                public final void LJLIIL(Aweme aweme2) {
                                    IDetailFeedListener.DefaultImpls.onFeedScroll(this, aweme2);
                                }

                                @Override // com.ss.android.ugc.aweme.detail.listener.IDetailFeedListener
                                public final void O1(DetailDataEvent detailDataEvent) {
                                    IDetailFeedListener.DefaultImpls.onDataChange(this, detailDataEvent);
                                }

                                @Override // com.ss.android.ugc.aweme.detail.listener.IDetailFeedListener
                                public final void LJIIJ(Aweme aweme2) {
                                    Intrinsics.checkNotNullParameter(aweme2, "aweme");
                                    InterfaceC202620149v interfaceC202620149v2 = interfaceC202620149v;
                                    if (interfaceC202620149v2 != null) {
                                        interfaceC202620149v2.LIZ(aweme2);
                                    }
                                }
                            };
                            DetailFeedRouter detailFeedRouterBuildRoute = DetailFeedRouter.Companion.buildRoute(context2);
                            detailFeedRouterBuildRoute.feedParam(detailFeedParam);
                            detailFeedRouterBuildRoute.dataExtension(KolVideoDataExtension.class, viewModel2);
                            detailFeedRouterBuildRoute.listener(iDetailFeedListener, lifecycleOwner2);
                            detailFeedRouterBuildRoute.open();
                        }
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }
                });
            }
        }
    }

    /* JADX WARN: Type inference failed for: r0v5, types: [X.149u] */
    public C202616149r(LifecycleOwner lifecylerOwner, RecyclerView recyclerView, ECKolVideoDoubleListVM viewModel) {
        Intrinsics.checkNotNullParameter(lifecylerOwner, "lifecylerOwner");
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        this.a = lifecylerOwner;
        this.b = recyclerView;
        this.c = viewModel;
        this.d = new ArrayList();
        this.f = new ArrayList<>();
        this.h = new InterfaceC202620149v() { // from class: X.149u
            @Override // X.InterfaceC202620149v
            public final void LIZ(Aweme exitAweme) {
                Intrinsics.checkNotNullParameter(exitAweme, "exitAweme");
                if (!this.LIZ.LLLLIL(exitAweme.getAid())) {
                    this.LIZ.g = exitAweme.getAid();
                }
            }
        };
    }
}
