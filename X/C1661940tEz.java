package X;

import android.content.res.Resources;
import android.view.View;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;
import com.bytedance.android.horizon.adapter.HorizonPagerAdapter;
import com.bytedance.android.horizon.base.model.HorizonModel;
import com.bytedance.android.horizon.util.HorizonExecutors;
import com.bytedance.android.horizon.view.HandyViewPager;
import com.bytedance.ies.ugc.aweme.photos.detail.slides.utils.SlidesUtils;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.comment.model.CommentImageStruct;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.horizon.api.ICommonHorizonView;
import com.ss.android.ugc.aweme.horizon.model.CommonHorizonModel;
import com.ss.android.ugc.aweme.horizon.model.CommonHorizonParams;
import com.ss.android.ugc.aweme.horizon.model.CommonHorizonStruct;
import com.ss.android.ugc.aweme.horizon.presenter.BaseCommonHorizonPresenter;
import com.ss.android.ugc.aweme.horizon.viewmodel.HolderAbilityVM;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ugc.aweme.TagBean;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ExecutorService;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* renamed from: X.0tEz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1661940tEz extends BaseCommonHorizonPresenter implements InterfaceC1028620clV {
    @Override // com.ss.android.ugc.aweme.horizon.presenter.BaseCommonHorizonPresenter
    public final void onBind(CommonHorizonModel model) {
        Intrinsics.checkNotNullParameter(model, "model");
    }

    @Override // com.bytedance.android.horizon.presenter.BaseHorizonViewPresenter
    public final void onUnbind() {
    }

    @Override // X.InterfaceC1028620clV
    public final void LJIJI(TagBean bean) throws Resources.NotFoundException {
        Intrinsics.checkNotNullParameter(bean, "bean");
        SlidesUtils.LJ(getParams().LIZLLL, bean, getParams().getAweme(), getParams().getEventType());
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1661940tEz(CommonHorizonParams params) {
        super(params);
        Intrinsics.checkNotNullParameter(params, "params");
        String str = C1661950tF0.LIZIZ;
        String str2 = C1661950tF0.LIZIZ;
        InterfaceC1659940tBl interfaceC1659940tBlLIZ = params.LIZ(str2);
        C1661950tF0 c1661950tF0 = (!(interfaceC1659940tBlLIZ instanceof C1661950tF0) || (c1661950tF0 = (C1661950tF0) interfaceC1659940tBlLIZ) == null) ? new C1661950tF0() : c1661950tF0;
        c1661950tF0.LIZ = this;
        params.LJ(str2, c1661950tF0);
    }

    /* JADX WARN: Removed duplicated region for block: B:53:0x0096 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:58:0x003a A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJIJIIJI(java.util.List<? extends com.bytedance.android.horizon.base.model.HorizonStruct> r7) {
        /*
            r6 = this;
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r6.getAweme()
            if (r0 == 0) goto Lba
            java.util.List r0 = r0.getInteractStickerStructs()
            if (r0 == 0) goto Lba
            java.util.ArrayList r4 = new java.util.ArrayList
            r4.<init>()
            java.util.Iterator r3 = r0.iterator()
        L15:
            boolean r0 = r3.hasNext()
            if (r0 == 0) goto L36
            java.lang.Object r2 = r3.next()
            r1 = r2
            com.ss.android.ugc.aweme.sticker.data.InteractStickerStruct r1 = (com.ss.android.ugc.aweme.sticker.data.InteractStickerStruct) r1
            com.ss.ugc.aweme.TagInteractionStickerStruct r0 = r1.tagInteraction
            if (r0 == 0) goto L15
            java.lang.Integer r0 = r1.imageIndex
            int r1 = X.C0G0D.LJI(r0)
            int r0 = r7.size()
            if (r1 >= r0) goto L15
            r4.add(r2)
            goto L15
        L36:
            java.util.Iterator r5 = r4.iterator()
        L3a:
            boolean r0 = r5.hasNext()
            if (r0 == 0) goto Lba
            java.lang.Object r2 = r5.next()
            com.ss.android.ugc.aweme.sticker.data.InteractStickerStruct r2 = (com.ss.android.ugc.aweme.sticker.data.InteractStickerStruct) r2
            kotlin.jvm.internal.Intrinsics.checkNotNull(r2)
            com.ss.android.ugc.aweme.feed.model.Aweme r1 = r6.getAweme()
            com.ss.android.ugc.aweme.horizon.model.CommonHorizonParams r0 = r6.getParams()
            java.lang.String r0 = r0.getEventType()
            com.ss.ugc.aweme.TagBean r4 = X.C1665820tLF.LIZ(r2, r1, r0)
            if (r4 == 0) goto L3a
            int r0 = r4.getPageIndex()
            java.lang.Object r1 = kotlin.collections.CollectionsKt.getOrNull(r7, r0)
            com.bytedance.android.horizon.base.model.HorizonStruct r1 = (com.bytedance.android.horizon.base.model.HorizonStruct) r1
            r3 = 0
            if (r1 == 0) goto Lb8
            java.lang.String r0 = X.C1660560tCl.LIZIZ
            java.lang.String r0 = X.C1660560tCl.LIZIZ
            X.0tCk r1 = r1.getBizData(r0)
        L70:
            boolean r0 = r1 instanceof X.C1660560tCl
            if (r0 == 0) goto L9a
            if (r1 == 0) goto L9a
            int r0 = r4.getPageIndex()
            java.lang.Object r1 = kotlin.collections.CollectionsKt.getOrNull(r7, r0)
            com.bytedance.android.horizon.base.model.HorizonStruct r1 = (com.bytedance.android.horizon.base.model.HorizonStruct) r1
            if (r1 == 0) goto L8a
            java.lang.String r0 = X.C1660560tCl.LIZIZ
            java.lang.String r0 = X.C1660560tCl.LIZIZ
            X.0tCk r3 = r1.getBizData(r0)
        L8a:
            boolean r0 = r3 instanceof X.C1660560tCl
            if (r0 == 0) goto L3a
            X.0tCl r3 = (X.C1660560tCl) r3
            if (r3 == 0) goto L3a
        L92:
            java.util.List<com.ss.ugc.aweme.TagBean> r0 = r3.LIZ
            if (r0 == 0) goto L3a
            r0.add(r4)
            goto L3a
        L9a:
            X.0tCl r3 = new X.0tCl
            r3.<init>()
            int r0 = r4.getPageIndex()
            java.lang.Object r2 = kotlin.collections.CollectionsKt.getOrNull(r7, r0)
            com.bytedance.android.horizon.base.model.HorizonStruct r2 = (com.bytedance.android.horizon.base.model.HorizonStruct) r2
            if (r2 == 0) goto L92
            java.lang.String r0 = X.C1660560tCl.LIZIZ
            java.lang.String r1 = X.C1660560tCl.LIZIZ
            java.lang.String r0 = "<get-KEY>(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            r2.putBizData(r1, r3)
            goto L92
        Lb8:
            r1 = r3
            goto L70
        Lba:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1661940tEz.LJJIJIIJI(java.util.List):void");
    }

    @Override // com.bytedance.android.horizon.presenter.BaseHorizonViewPresenter, com.bytedance.android.horizon.presenter.IHorizonViewPresenter
    public final void bind(HorizonModel model) {
        final String aid;
        Comment comment;
        CommonHorizonStruct commonHorizonStruct;
        CommonHorizonStruct commonHorizonStruct2;
        Intrinsics.checkNotNullParameter(model, "model");
        Aweme aweme = getParams().getAweme();
        if (aweme != null && (comment = aweme.commentFeedOuterComment) != null) {
            Video video = aweme.getVideo();
            UrlModel cover = null;
            if (video != null && video.getCover() != null) {
                Object orNull = CollectionsKt___CollectionsKt.getOrNull(model.LIZJ(), 0);
                if ((orNull instanceof CommonHorizonStruct) && (commonHorizonStruct2 = (CommonHorizonStruct) orNull) != null) {
                    Video video2 = aweme.getVideo();
                    if (video2 != null) {
                        cover = video2.getCover();
                    }
                    commonHorizonStruct2.setLowImageUri(C1044620dBJ.LJJ(cover));
                }
            } else {
                List<CommentImageStruct> imageList = comment.getImageList();
                if (imageList != null) {
                    int i = 0;
                    for (Object obj : imageList) {
                        int i2 = i + 1;
                        if (i < 0) {
                            CollectionsKt__CollectionsKt.throwIndexOverflow();
                        }
                        CommentImageStruct commentImageStruct = (CommentImageStruct) obj;
                        Object orNull2 = CollectionsKt___CollectionsKt.getOrNull(model.LIZJ(), 0);
                        if ((orNull2 instanceof CommonHorizonStruct) && (commonHorizonStruct = (CommonHorizonStruct) orNull2) != null) {
                            commonHorizonStruct.setLowImageUri(C1044620dBJ.LJJ(commentImageStruct.getMediumUrl()));
                        }
                        i = i2;
                    }
                }
            }
        }
        if (getParams().LIZIZ().LJJJIL) {
            CommonHorizonParams params = getParams();
            String str = C1660560tCl.LIZJ;
            params.LJ(str, new C1660540tCj(false));
            final ArrayList arrayList = new ArrayList(model.LIZJ());
            if (C1660350tCQ.LIZ.optimizeSticker) {
                Aweme aweme2 = getAweme();
                if (aweme2 != null && (aid = aweme2.getAid()) != null) {
                    ((ExecutorService) HorizonExecutors.LJ.getValue()).execute(new Runnable() { // from class: X.0tBs
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            String aid2;
                            String aid3;
                            Aweme aweme3 = this.a.getAweme();
                            String aid4 = null;
                            if (aweme3 != null) {
                                aid2 = aweme3.getAid();
                            } else {
                                aid2 = null;
                            }
                            if (!Intrinsics.areEqual(aid2, aid)) {
                                return;
                            }
                            this.a.LJJIJIIJI(arrayList);
                            Aweme aweme4 = this.a.getAweme();
                            if (aweme4 != null) {
                                aid3 = aweme4.getAid();
                            } else {
                                aid3 = null;
                            }
                            if (!Intrinsics.areEqual(aid3, aid)) {
                                return;
                            }
                            C1661940tEz c1661940tEz = this.a;
                            c1661940tEz.LJJIJIIJIL(c1661940tEz.getAweme(), arrayList);
                            Aweme aweme5 = this.a.getAweme();
                            if (aweme5 != null) {
                                aid4 = aweme5.getAid();
                            }
                            if (!Intrinsics.areEqual(aid4, aid)) {
                                return;
                            }
                            TransmitHandler transmitHandler = HorizonExecutors.LIZ;
                            final C1661940tEz c1661940tEz2 = this.a;
                            final String str2 = aid;
                            transmitHandler.post(new Runnable() { // from class: X.0tC0
                                public CallbackRunnable _d_p;

                                @Override // java.lang.Runnable
                                public final void run() {
                                    String aid5;
                                    ICommonHorizonView commonHorizonView;
                                    Aweme aweme6 = c1661940tEz2.getAweme();
                                    if (aweme6 != null) {
                                        aid5 = aweme6.getAid();
                                    } else {
                                        aid5 = null;
                                    }
                                    if (Intrinsics.areEqual(aid5, str2) && (commonHorizonView = c1661940tEz2.getParams().getCommonHorizonView()) != null) {
                                        CommonHorizonParams params2 = c1661940tEz2.getParams();
                                        String str3 = C1660560tCl.LIZIZ;
                                        params2.LJ(C1660560tCl.LIZJ, new C1660540tCj(true));
                                        HandyViewPager handyViewPager = commonHorizonView.getHandyViewPager();
                                        Iterator<Integer> it = RangesKt___RangesKt.until(0, handyViewPager.getChildCount()).iterator();
                                        while (it.hasNext()) {
                                            View childAt = handyViewPager.getChildAt(((IntIterator) it).nextInt());
                                            Intrinsics.checkNotNullExpressionValue(childAt, "getChildAt(...)");
                                            HorizonPagerAdapter.Holder childViewHolder = commonHorizonView.getChildViewHolder(childAt);
                                            if (childViewHolder != null) {
                                                ViewModel viewModel = new ViewModelProvider(childViewHolder.getInnerOwner()).get((Class<ViewModel>) HolderAbilityVM.class);
                                                Intrinsics.checkNotNullExpressionValue(viewModel, "ViewModelProvider(innerOwner).get(VM::class.java)");
                                                HolderAbilityVM holderAbilityVM = (HolderAbilityVM) viewModel;
                                                if (holderAbilityVM != null) {
                                                    holderAbilityVM.i.LJII(Boolean.TRUE);
                                                }
                                            }
                                        }
                                    }
                                }
                            });
                        }
                    });
                    return;
                }
                return;
            }
            getParams().LJ(str, new C1660540tCj(true));
            LJJIJIIJI(arrayList);
            LJJIJIIJIL(getAweme(), arrayList);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0073  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0102  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0131 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJIJIIJIL(com.ss.android.ugc.aweme.feed.model.Aweme r14, java.util.List<? extends com.bytedance.android.horizon.base.model.HorizonStruct> r15) {
        /*
            Method dump skipped, instructions count: 313
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1661940tEz.LJJIJIIJIL(com.ss.android.ugc.aweme.feed.model.Aweme, java.util.List):void");
    }
}
