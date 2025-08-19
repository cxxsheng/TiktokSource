package X;

import Y.ACListenerS40S0100000_2;
import Y.AObjectS80S0200000_24;
import Y.ASListenerS8S0200000_24;
import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelProviders;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.model.response.PromotionCommentsDTO;
import com.bytedance.android.ec.model.response.PromotionProductCommentDTO;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.NetworkUtils;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.uikit.base.AbsFragment;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.awemeservice.AwemeService;
import com.ss.android.ugc.aweme.awemeservice.api.IAwemeService;
import com.ss.android.ugc.aweme.comment.list.ICommentListPageContainer;
import com.ss.android.ugc.aweme.comment.model.CommentItemList;
import com.ss.android.ugc.aweme.comment.param.VideoCommentPageParam;
import com.ss.android.ugc.aweme.comment.root.CommentRoot;
import com.ss.android.ugc.aweme.comment.util.CommentDisplayHelper;
import com.ss.android.ugc.aweme.commerce.sdk.commentlist.adapter.CommentListAdapter;
import com.ss.android.ugc.aweme.commerce.sdk.commentlist.manager.DisplayCommentManager;
import com.ss.android.ugc.aweme.commerce.sdk.commentlist.manager.PostCommentManager;
import com.ss.android.ugc.aweme.commerce.sdk.commentlist.manager.bravo.InputControllerBravo;
import com.ss.android.ugc.aweme.commerce.sdk.commentlist.model.ProductCommentParams;
import com.ss.android.ugc.aweme.commerce.sdk.commentlist.viewholder.CommentViewHolder;
import com.ss.android.ugc.aweme.commerce.sdk.commentlist.widget.CommonLoadingStatusView;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.ugc.aweme.large_font_mode_impl.service.LargeFontModeService;
import io.reactivex.Observable;
import io.reactivex.Observer;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.BiFunction;
import io.reactivex.schedulers.Schedulers;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0dMT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1051540dMT extends AbsFragment implements InterfaceC1057810dWa {
    public static final /* synthetic */ int r = 0;
    public RecyclerView c;
    public CommonLoadingStatusView d;
    public View e;
    public ICommentListPageContainer f;
    public C1050560dKt g;
    public C1046450dEG h;
    public C1051640dMd j;
    public PostCommentManager k;
    public DisplayCommentManager l;

    /* renamed from: m, reason: collision with root package name */
    public CommentListAdapter f2858m;
    public ProductCommentParams n;
    public VideoCommentPageParam o;
    public Aweme p;
    public long q;

    @Override // com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/commerce/sdk/commentlist/ProductCommentListFragment";
    }

    @Override // com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "ProductCommentListFragment";
    }

    @Override // X.InterfaceC1057810dWa
    public final void onCommentPageDismiss(Activity activity, String clickType) {
        Intrinsics.checkNotNullParameter(clickType, "clickType");
    }

    @Override // X.InterfaceC1057810dWa
    public final void onCommentPageScreenStateChange(boolean z) {
    }

    @Override // X.InterfaceC1057810dWa
    public final RecyclerView provideScrollView() {
        RecyclerView recyclerView = this.c;
        if (recyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("recyclerView");
            return null;
        }
        return recyclerView;
    }

    @Override // X.InterfaceC1057810dWa
    public final String getTabDisplayTitle() {
        Context applicationContext = AppContextManager.INSTANCE.getApplicationContext();
        Object[] objArr = new Object[1];
        String displayCount = CommentDisplayHelper.getDisplayCount(Long.valueOf(this.q));
        if (LargeFontModeService.LIZ().inFeatureListExperimentGroups() && displayCount.contains("w")) {
            displayCount = displayCount.replace("w", "万");
        }
        objArr[0] = displayCount;
        return applicationContext.getString(R.string.__res_0x7f111918, objArr);
    }

    @Override // X.InterfaceC1057810dWa
    public final void setCommentListPageContainer(ICommentListPageContainer commentListPageContainer) {
        Intrinsics.checkNotNullParameter(commentListPageContainer, "commentListPageContainer");
        this.f = commentListPageContainer;
    }

    @Override // X.InterfaceC1057810dWa
    public final void onCommentRootChange(CommentRoot<?> commentRoot) {
        Aweme awemeLIZIZ;
        String awemeId;
        String aid = null;
        if (commentRoot != null) {
            awemeLIZIZ = C1052020dNF.LIZIZ(commentRoot);
        } else {
            awemeLIZIZ = null;
        }
        ProductCommentParams productCommentParams = this.n;
        if (productCommentParams != null) {
            awemeId = productCommentParams.getAwemeId();
        } else {
            awemeId = null;
        }
        if (awemeLIZIZ != null) {
            aid = awemeLIZIZ.getAid();
        }
        if (Intrinsics.areEqual(awemeId, aid)) {
            return;
        }
        setAweme(awemeLIZIZ);
        CommentListAdapter commentListAdapter = this.f2858m;
        if (commentListAdapter != null) {
            ((ArrayList) commentListAdapter.d).clear();
            commentListAdapter.notifyDataSetChanged();
        }
        C1046450dEG c1046450dEG = this.h;
        if (c1046450dEG != null) {
            C1051640dMd c1051640dMd = c1046450dEG.a;
            if (c1051640dMd != null) {
                List<C1051720dMl> list = c1051640dMd.LIZIZ;
                if (list != null) {
                    ((ArrayList) list).clear();
                }
                c1051640dMd.LIZJ.clear();
                c1051640dMd.LIZ = new ArrayList();
            }
            C1051640dMd c1051640dMd2 = c1046450dEG.a;
            if (c1051640dMd2 != null) {
                c1051640dMd2.LJI = false;
            }
        }
        ICommentListPageContainer iCommentListPageContainer = this.f;
        if (iCommentListPageContainer != null) {
            iCommentListPageContainer.Lo(this);
        }
    }

    @Override // com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        Serializable serializable;
        String awemeId;
        FragmentActivity activity;
        super.onCreate(bundle);
        Bundle arguments = getArguments();
        VideoCommentPageParam videoCommentPageParam = null;
        if (arguments != null) {
            serializable = arguments.getSerializable("comment_params");
        } else {
            serializable = null;
        }
        ProductCommentParams productCommentParams = (ProductCommentParams) serializable;
        this.n = productCommentParams;
        if (productCommentParams != null && (activity = getActivity()) != null) {
            C1065310dig.LIZ(activity, C1051570dMW.LIZ(productCommentParams));
        }
        IAwemeService iAwemeServiceLJIJI = AwemeService.LJIJI();
        if (iAwemeServiceLJIJI != null) {
            ProductCommentParams productCommentParams2 = this.n;
            if (productCommentParams2 != null) {
                awemeId = productCommentParams2.getAwemeId();
            } else {
                awemeId = null;
            }
            Aweme awemeById = iAwemeServiceLJIJI.getAwemeById(awemeId);
            if (awemeById != null) {
                this.p = awemeById;
            }
        }
        ProductCommentParams productCommentParams3 = this.n;
        if (productCommentParams3 != null) {
            videoCommentPageParam = productCommentParams3.getVideoCommentPageParam();
        }
        this.o = videoCommentPageParam;
    }

    @Override // X.InterfaceC1057810dWa
    public final void onTabSelected(String str) {
        boolean z;
        CommentViewHolder commentViewHolder;
        String str2;
        boolean zAreEqual = Intrinsics.areEqual(str, "click_tab");
        VideoCommentPageParam videoCommentPageParam = this.o;
        if (videoCommentPageParam != null && videoCommentPageParam.getLocatePageType() == 5) {
            z = true;
        } else {
            z = false;
        }
        FragmentActivity activity = getActivity();
        if (activity != null) {
            String commentNum = C1030330coG.LIZIZ(this.q).toString();
            Intrinsics.checkNotNullParameter(commentNum, "commentNum");
            C1051590dMY c1051590dMY = new C1051590dMY("click_product_comment_tab");
            c1051590dMY.LJ = commentNum;
            if (z) {
                str2 = "default";
            } else if (zAreEqual) {
                str2 = "click";
            } else {
                str2 = "draw";
            }
            c1051590dMY.LJFF = str2;
            C1065300dif.LIZ(c1051590dMY, activity);
        }
        CommentListAdapter commentListAdapter = this.f2858m;
        if (commentListAdapter != null) {
            int basicItemCount = commentListAdapter.getBasicItemCount();
            for (int i = 0; i < basicItemCount; i++) {
                RecyclerView.ViewHolder viewHolderFindViewHolderForLayoutPosition = commentListAdapter.c.findViewHolderForLayoutPosition(i);
                if ((viewHolderFindViewHolderForLayoutPosition instanceof CommentViewHolder) && (commentViewHolder = (CommentViewHolder) viewHolderFindViewHolderForLayoutPosition) != null) {
                    commentViewHolder.X1();
                }
            }
        }
    }

    public final void vV(boolean z) {
        C1051560dMV c1051560dMV;
        CommonLoadingStatusView commonLoadingStatusView = null;
        if (z) {
            CommentListAdapter commentListAdapter = this.f2858m;
            if (commentListAdapter != null && (c1051560dMV = commentListAdapter.e) != null) {
                TextView tvErrorView = c1051560dMV.c;
                Intrinsics.checkNotNullExpressionValue(tvErrorView, "tvErrorView");
                tvErrorView.setVisibility(8);
            }
            CommonLoadingStatusView commonLoadingStatusView2 = this.d;
            if (commonLoadingStatusView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("loadingView");
                commonLoadingStatusView2 = null;
            }
            commonLoadingStatusView2.LIZ();
            CommonLoadingStatusView commonLoadingStatusView3 = this.d;
            if (commonLoadingStatusView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("loadingView");
            } else {
                commonLoadingStatusView = commonLoadingStatusView3;
            }
            commonLoadingStatusView.setVisibility(0);
            commonLoadingStatusView.setECStatus(0);
            return;
        }
        CommonLoadingStatusView commonLoadingStatusView4 = this.d;
        if (commonLoadingStatusView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("loadingView");
        } else {
            commonLoadingStatusView = commonLoadingStatusView4;
        }
        commonLoadingStatusView.LIZ();
    }

    /* JADX WARN: Removed duplicated region for block: B:43:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:60:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void setAweme(com.ss.android.ugc.aweme.feed.model.Aweme r10) {
        /*
            r9 = this;
            r9.p = r10
            com.ss.android.ugc.aweme.commerce.sdk.commentlist.model.ProductCommentParams r0 = r9.n
            if (r0 != 0) goto L16
            com.ss.android.ugc.aweme.commerce.sdk.commentlist.model.ProductCommentParams r0 = new com.ss.android.ugc.aweme.commerce.sdk.commentlist.model.ProductCommentParams
            r8 = 0
            r4 = 0
            java.lang.String r1 = ""
            r2 = r1
            r3 = r1
            r6 = r1
            r7 = r1
            r0.<init>(r1, r2, r3, r4, r6, r7, r8)
            r9.n = r0
        L16:
            com.ss.android.ugc.aweme.commerce.sdk.commentlist.model.ProductCommentParams r1 = r9.n
            r5 = 0
            if (r1 == 0) goto L24
            if (r10 == 0) goto La5
            java.lang.String r0 = r10.getAuthorUid()
        L21:
            r1.setAuthorId(r0)
        L24:
            com.ss.android.ugc.aweme.commerce.sdk.commentlist.model.ProductCommentParams r1 = r9.n
            if (r1 == 0) goto L31
            if (r10 == 0) goto La3
            java.lang.String r0 = r10.getAid()
        L2e:
            r1.setAwemeId(r0)
        L31:
            if (r10 == 0) goto La1
            com.ss.android.ugc.aweme.commerce.model.SimplePromotion r6 = r10.getPromotion()
        L37:
            r1 = 0
            if (r6 != 0) goto L80
            if (r10 == 0) goto L7d
            com.ss.ugc.aweme.SpecialImageStruct r0 = r10.specialImageInfo
            if (r0 == 0) goto L7d
            int r3 = r0.imageType
            r0 = 1
            if (r3 != r0) goto L7d
            com.ss.ugc.aweme.SpecialImageStruct r0 = r10.specialImageInfo
            if (r0 == 0) goto L50
            com.ss.ugc.aweme.ProductImagePriceInfo r0 = r0.productInfo
            if (r0 == 0) goto L50
            long r1 = r0.commentCount
        L50:
            r9.q = r1
            com.ss.android.ugc.aweme.commerce.sdk.commentlist.model.ProductCommentParams r2 = r9.n
            if (r2 == 0) goto L6d
            if (r10 == 0) goto L6a
            com.ss.ugc.aweme.SpecialImageStruct r0 = r10.specialImageInfo
            if (r0 == 0) goto L6a
            com.ss.ugc.aweme.ProductImagePriceInfo r0 = r0.productInfo
            if (r0 == 0) goto L6a
            long r0 = r0.productId
            java.lang.Long r0 = java.lang.Long.valueOf(r0)
            java.lang.String r5 = r0.toString()
        L6a:
            r2.setProductId(r5)
        L6d:
            com.ss.android.ugc.aweme.commerce.sdk.commentlist.model.ProductCommentParams r2 = r9.n
            if (r2 == 0) goto L76
            long r0 = r9.q
            r2.setCommentCount(r0)
        L76:
            X.0dEG r0 = r9.h
            if (r0 == 0) goto L7c
            r0.c = r10
        L7c:
            return
        L7d:
            r3 = 0
            goto L84
        L80:
            long r3 = r6.getCommentCount()
        L84:
            r9.q = r3
            com.ss.android.ugc.aweme.commerce.sdk.commentlist.model.ProductCommentParams r0 = r9.n
            if (r0 == 0) goto L93
            if (r6 == 0) goto L90
            java.lang.String r5 = r6.getProductId()
        L90:
            r0.setProductId(r5)
        L93:
            com.ss.android.ugc.aweme.commerce.sdk.commentlist.model.ProductCommentParams r0 = r9.n
            if (r0 == 0) goto L76
            if (r6 == 0) goto L9d
            long r1 = r6.getCommentCount()
        L9d:
            r0.setCommentCount(r1)
            goto L76
        La1:
            r6 = r5
            goto L37
        La3:
            r0 = r5
            goto L2e
        La5:
            r0 = r5
            goto L21
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1051540dMT.setAweme(com.ss.android.ugc.aweme.feed.model.Aweme):void");
    }

    public final void uV(int i) {
        String productId;
        C1051560dMV c1051560dMV;
        String productId2;
        VideoCommentPageParam videoCommentPageParam;
        String insertRefId;
        Long lValueOf;
        ProductCommentParams productCommentParams;
        VideoCommentPageParam videoCommentPageParam2;
        C1045970dDU c1045970dDU;
        String insertProductCids;
        String productId3;
        VideoCommentPageParam videoCommentPageParam3;
        final C1050560dKt c1050560dKt = this.g;
        if (c1050560dKt != null) {
            View view = this.e;
            String anchorCommentExtra = null;
            if (view == null) {
                Intrinsics.throwUninitializedPropertyAccessException("noCommentDataView");
                view = null;
            }
            view.setVisibility(8);
            long j = 0;
            if (i == 1) {
                ProductCommentParams productCommentParams2 = this.n;
                if (productCommentParams2 != null && (videoCommentPageParam = productCommentParams2.getVideoCommentPageParam()) != null && (insertRefId = videoCommentPageParam.getInsertRefId()) != null) {
                    try {
                        lValueOf = Long.valueOf(Long.parseLong(insertRefId));
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.s.a.u.aw.com2.sd.com33.pro191", "locom1d", "java/lang/Throwable", ProfileManager.VERSION);
                        lValueOf = null;
                        if (insertRefId != null) {
                        }
                    }
                    if (insertRefId.length() > 0 && (productCommentParams = this.n) != null && (videoCommentPageParam2 = productCommentParams.getVideoCommentPageParam()) != null && videoCommentPageParam2.getInsertProductCids() != null) {
                        vV(true);
                        C1046450dEG c1046450dEG = this.h;
                        if (c1046450dEG != null) {
                            c1045970dDU = c1046450dEG.Yk1();
                        } else {
                            c1045970dDU = new C1045970dDU();
                        }
                        ProductCommentParams productCommentParams3 = this.n;
                        if (productCommentParams3 != null && (videoCommentPageParam3 = productCommentParams3.getVideoCommentPageParam()) != null) {
                            insertProductCids = videoCommentPageParam3.getInsertProductCids();
                        } else {
                            insertProductCids = null;
                        }
                        c1045970dDU.LJI = insertProductCids;
                        c1045970dDU.LJIILIIL = 3;
                        ProductCommentParams productCommentParams4 = this.n;
                        if (productCommentParams4 != null && (productId3 = productCommentParams4.getProductId()) != null) {
                            j = Long.parseLong(productId3);
                        }
                        ProductCommentParams productCommentParams5 = this.n;
                        if (productCommentParams5 != null) {
                            anchorCommentExtra = productCommentParams5.getAnchorCommentExtra();
                        }
                        final C1050590dKw c1050590dKw = new C1050590dKw(j, 0L, insertRefId, 1, anchorCommentExtra, 252);
                        C1046540dEP c1046540dEP = new C1046540dEP(new C1046280dDz(c1045970dDU), 0L, lValueOf, 1201, 1);
                        c1050560dKt.d = true;
                        C1050530dKq.a.getClass();
                        C1050550dKs.a.getClass();
                        Observable<PromotionCommentsDTO> observableSubscribeOn = C1050550dKs.b.request(c1050590dKw).subscribeOn(Schedulers.io());
                        Intrinsics.checkNotNullExpressionValue(observableSubscribeOn, "subscribeOn(...)");
                        Observable<CommentItemList> observableSubscribeOn2 = C1050530dKq.b.request(c1046540dEP).subscribeOn(Schedulers.io());
                        Intrinsics.checkNotNullExpressionValue(observableSubscribeOn2, "subscribeOn(...)");
                        Observable observableZip = Observable.zip(observableSubscribeOn, observableSubscribeOn2, new BiFunction() { // from class: X.0dMZ
                            @Override // io.reactivex.functions.BiFunction
                            public final Object apply(Object obj, Object obj2) {
                                PromotionCommentsDTO promotionCommentsDTO = (PromotionCommentsDTO) obj;
                                CommentItemList commentItemList = (CommentItemList) obj2;
                                Intrinsics.checkNotNullParameter(promotionCommentsDTO, "promotionCommentsDTO");
                                Intrinsics.checkNotNullParameter(commentItemList, "commentItemList");
                                return new C1050630dL0(promotionCommentsDTO, commentItemList);
                            }
                        });
                        Intrinsics.checkNotNullExpressionValue(observableZip, "zip(...)");
                        observableZip.observeOn(AndroidSchedulers.mainThread()).subscribe(new Observer<C1050630dL0>() { // from class: X.0dKz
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
                                C1050560dKt c1050560dKt2 = c1050560dKt;
                                c1050560dKt2.d = false;
                                c1050560dKt2.c.postValue(new Pair<>(Boolean.FALSE, 0));
                            }

                            @Override // io.reactivex.Observer
                            public final void onNext(C1050630dL0 c1050630dL0) {
                                Long lValueOf2;
                                int size;
                                String str;
                                C1050630dL0 t2 = c1050630dL0;
                                Intrinsics.checkNotNullParameter(t2, "t");
                                PromotionCommentsDTO promotionCommentsDTO = t2.LIZ;
                                CommentItemList commentItemList = t2.LIZIZ;
                                if (c1050560dKt.a != null) {
                                    C1051640dMd.LJ(commentItemList);
                                }
                                if (promotionCommentsDTO != null && promotionCommentsDTO.getStatusCode() == 0) {
                                    ArrayList arrayList = new ArrayList();
                                    List<PromotionProductCommentDTO> value = c1050560dKt.b.getValue();
                                    if (value != null) {
                                        arrayList.addAll(value);
                                    }
                                    List<PromotionProductCommentDTO> comments = promotionCommentsDTO.getComments();
                                    if (comments != null) {
                                        arrayList.addAll(comments);
                                    }
                                    try {
                                        str = c1050590dKw.LJIIIIZZ;
                                    } catch (Throwable th2) {
                                        CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.com2.sd.com33.vie1.ProductCommentViewModel$refreshCommentListFromSchema$1", "onex", "java/lang/Throwable", ProfileManager.VERSION);
                                    }
                                    if (str != null) {
                                        lValueOf2 = Long.valueOf(Long.parseLong(str));
                                    } else {
                                        lValueOf2 = null;
                                    }
                                    C1051640dMd c1051640dMd = c1050560dKt.a;
                                    if (c1051640dMd != null) {
                                        c1051640dMd.LIZ(arrayList, commentItemList, lValueOf2);
                                    }
                                    c1050560dKt.b.postValue(arrayList);
                                    c1050560dKt.g = arrayList.size();
                                    c1050560dKt.e = promotionCommentsDTO.getHasMore();
                                    MutableLiveData<Pair<Boolean, Integer>> mutableLiveData = c1050560dKt.c;
                                    Boolean boolValueOf = Boolean.valueOf(promotionCommentsDTO.getHasMore());
                                    List<PromotionProductCommentDTO> comments2 = promotionCommentsDTO.getComments();
                                    if (comments2 != null) {
                                        size = comments2.size();
                                    } else {
                                        size = 0;
                                    }
                                    mutableLiveData.postValue(new Pair<>(boolValueOf, Integer.valueOf(size)));
                                } else {
                                    c1050560dKt.c.postValue(new Pair<>(Boolean.FALSE, 0));
                                }
                                c1050560dKt.d = false;
                            }
                        });
                        return;
                    }
                }
                vV(true);
                ProductCommentParams productCommentParams6 = this.n;
                if (productCommentParams6 != null && (productId2 = productCommentParams6.getProductId()) != null) {
                    j = Long.parseLong(productId2);
                }
                ProductCommentParams productCommentParams7 = this.n;
                if (productCommentParams7 != null) {
                    anchorCommentExtra = productCommentParams7.getAnchorCommentExtra();
                }
                c1050560dKt.jJ(new C1050590dKw(j, 0L, null, null, anchorCommentExtra, 1020));
                return;
            }
            CommentListAdapter commentListAdapter = this.f2858m;
            if (commentListAdapter != null && (c1051560dMV = commentListAdapter.e) != null) {
                c1051560dMV.b.showLoading();
                TextView tvErrorView = c1051560dMV.c;
                Intrinsics.checkNotNullExpressionValue(tvErrorView, "tvErrorView");
                tvErrorView.setVisibility(8);
            }
            ProductCommentParams productCommentParams8 = this.n;
            if (productCommentParams8 != null && (productId = productCommentParams8.getProductId()) != null) {
                j = Long.parseLong(productId);
            }
            long j2 = c1050560dKt.g;
            ProductCommentParams productCommentParams9 = this.n;
            if (productCommentParams9 != null) {
                anchorCommentExtra = productCommentParams9.getAnchorCommentExtra();
            }
            c1050560dKt.hD(new C1050590dKw(j, j2, null, null, anchorCommentExtra, 1020));
        }
    }

    @Override // X.InterfaceC1057810dWa
    public final void onCommentPageShow(Activity activity, Integer num) {
        if (activity != null) {
            String commentNum = C1030330coG.LIZIZ(this.q).toString();
            Intrinsics.checkNotNullParameter(commentNum, "commentNum");
            C1051590dMY c1051590dMY = new C1051590dMY("show_product_comment_tab");
            c1051590dMY.LJ = commentNum;
            C1065300dif.LIZ(c1051590dMY, activity);
        }
    }

    @Override // X.InterfaceC1057810dWa
    public final void onPageParamChange(VideoCommentPageParam videoCommentPageParam, boolean z) {
        String enterFrom;
        this.o = videoCommentPageParam;
        ProductCommentParams productCommentParams = this.n;
        if (productCommentParams != null) {
            if (videoCommentPageParam != null) {
                enterFrom = videoCommentPageParam.getEnterFrom();
            } else {
                enterFrom = null;
            }
            productCommentParams.setEnterFrom(enterFrom);
        }
        if (z) {
            uV(1);
            ICommentListPageContainer iCommentListPageContainer = this.f;
            if (iCommentListPageContainer != null) {
                iCommentListPageContainer.Lo(this);
            }
        }
    }

    @Override // com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        ViewModelProvider viewModelProviderOf = ViewModelProviders.of(this);
        Intrinsics.checkNotNullExpressionValue(viewModelProviderOf, "of(...)");
        this.g = (C1050560dKt) viewModelProviderOf.get(C1050560dKt.class);
        ViewModelProvider viewModelProviderOf2 = ViewModelProviders.of(this);
        Intrinsics.checkNotNullExpressionValue(viewModelProviderOf2, "of(...)");
        this.h = (C1046450dEG) viewModelProviderOf2.get(C1046450dEG.class);
        C1051640dMd c1051640dMd = new C1051640dMd();
        if (c1051640dMd.LIZIZ == null) {
            c1051640dMd.LIZIZ = new ArrayList();
        }
        if (c1051640dMd.LIZ == null) {
            c1051640dMd.LIZ = new ArrayList();
        }
        this.j = c1051640dMd;
        this.k = new PostCommentManager(this, this.h);
        this.l = new DisplayCommentManager(this, this.h);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.gs7);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        RecyclerView recyclerView = (RecyclerView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        this.c = recyclerView;
        RecyclerView recyclerView2 = null;
        if (recyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("recyclerView");
            recyclerView = null;
        }
        C1050560dKt c1050560dKt = this.g;
        DisplayCommentManager displayCommentManager = this.l;
        RecyclerView recyclerView3 = this.c;
        if (recyclerView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("recyclerView");
            recyclerView3 = null;
        }
        this.f2858m = new CommentListAdapter(c1050560dKt, displayCommentManager, recyclerView3);
        recyclerView.setLayoutManager(new LinearLayoutManager(recyclerView.getContext(), 1, false));
        recyclerView.setAdapter(this.f2858m);
        recyclerView.addOnScrollListener(new ASListenerS8S0200000_24(recyclerView, this, 9));
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.gvr);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.d = (CommonLoadingStatusView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.gvw);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.e = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.eel);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, new ACListenerS40S0100000_2(this, 4643));
        }
        if (!NetworkUtils.isNetworkAvailable(getContext())) {
            View view2 = this.e;
            if (view2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("noCommentDataView");
                view2 = null;
            }
            view2.setVisibility(0);
        } else {
            View view3 = this.e;
            if (view3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("noCommentDataView");
                view3 = null;
            }
            view3.setVisibility(8);
        }
        C1050560dKt c1050560dKt2 = this.g;
        if (c1050560dKt2 != null) {
            c1050560dKt2.b.observe(this, new AObjectS80S0200000_24(c1050560dKt2, this, 17));
            c1050560dKt2.c.observe(this, new AObjectS80S0200000_24(c1050560dKt2, this, 18));
            c1050560dKt2.a = this.j;
        }
        C1046450dEG c1046450dEG = this.h;
        if (c1046450dEG != null) {
            c1046450dEG.b = this;
            c1046450dEG.d = this.f2858m;
            c1046450dEG.c = this.p;
            c1046450dEG.e = this.o;
            c1046450dEG.a = this.j;
        }
        uV(1);
        PostCommentManager postCommentManager = this.k;
        if (postCommentManager != null) {
            RecyclerView recyclerView4 = this.c;
            if (recyclerView4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("recyclerView");
            } else {
                recyclerView2 = recyclerView4;
            }
            postCommentManager.f = recyclerView2;
        }
        CommentListAdapter commentListAdapter = this.f2858m;
        if (commentListAdapter != null) {
            commentListAdapter.h = this.k;
        }
        PostCommentManager postCommentManager2 = this.k;
        if (postCommentManager2 != null) {
            InputControllerBravo inputControllerBravo = (InputControllerBravo) postCommentManager2.i.getValue();
            C1051520dMR c1051520dMRLIZ = ((InterfaceC1051330dM8) inputControllerBravo.LJ.getValue()).LIZ();
            c1051520dMRLIZ.LJ(inputControllerBravo.LJFF);
            c1051520dMRLIZ.LJFF(inputControllerBravo.LJI);
            c1051520dMRLIZ.LIZJ(inputControllerBravo.LJII);
            c1051520dMRLIZ.LIZIZ(inputControllerBravo.LJIIIIZZ);
            c1051520dMRLIZ.LIZLLL(inputControllerBravo.LJIIIZ);
            c1051520dMRLIZ.LJI(inputControllerBravo.LJIIJ);
            c1051520dMRLIZ.LIZ(inputControllerBravo.LJIIJJI);
            c1051520dMRLIZ.LIZ.LIZLLL().LIZIZ(inputControllerBravo.LJIIL);
        }
        DisplayCommentManager displayCommentManager2 = this.l;
        if (displayCommentManager2 != null) {
            displayCommentManager2.LIZJ = this.k;
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d072b, viewGroup, false);
    }
}
