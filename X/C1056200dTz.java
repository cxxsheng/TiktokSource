package X;

import com.ss.android.ugc.aweme.comment.CommentServiceImpl;
import com.ss.android.ugc.aweme.comment.api.bravo.config.BravoCommentConfig;
import com.ss.android.ugc.aweme.comment.api.bravo.config.BravoConfig;
import com.ss.android.ugc.aweme.comment.api.bravo.config.CommentCompatConfig;
import com.ss.android.ugc.aweme.comment.api.bravo.config.CommentListConfig;
import com.ss.android.ugc.aweme.comment.api.bravo.config.TopAreaConfig;
import com.ss.android.ugc.aweme.comment.param.CommentListPanelConfig;
import com.ss.android.ugc.aweme.comment.param.ImagePageConfig;
import com.ss.android.ugc.aweme.comment.param.NotLoginParam;
import com.ss.android.ugc.aweme.comment.param.VideoCommentPageParam;
import com.ss.android.ugc.aweme.comment.root.CommentRoot;
import com.ss.android.ugc.aweme.comment.root.GroupDataAccessor;
import com.ss.android.ugc.aweme.comment.root.ICommentGroupData;
import com.ss.android.ugc.aweme.comment.services.CommentService;
import com.ss.android.ugc.aweme.experiment.CommentEvaluatePageBuildExp;
import com.ss.android.ugc.aweme.feed.OnShowHeightChangeListener;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.profile.model.User;
import com.xiaomi.mipush.sdk.Constants;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0dTz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1056200dTz {
    /* JADX WARN: Multi-variable type inference failed */
    public static final CommentRoot<?> LIZ(final BravoConfig<?> bravoConfig, long j) {
        final CommentRoot<?> commentRoot;
        Intrinsics.checkNotNullParameter(bravoConfig, "<this>");
        T t2 = bravoConfig.LJ;
        if (t2 instanceof Aweme) {
            Intrinsics.checkNotNull(t2, "null cannot be cast to non-null type com.ss.android.ugc.aweme.feed.model.Aweme");
            commentRoot = C1050820dLJ.LIZ((Aweme) t2);
            if (bravoConfig.LJI != null && C00D6.LIZ == 1 && commentRoot != null) {
                commentRoot.LJ = new InterfaceC1049890dJo() { // from class: X.0dU3
                    @Override // X.InterfaceC1049890dJo
                    public final String LIZ() {
                        return "";
                    }

                    @Override // X.InterfaceC1049890dJo
                    public final String LIZIZ() {
                        return "";
                    }

                    @Override // X.InterfaceC1049890dJo
                    public final Integer getChannelID() {
                        return null;
                    }

                    @Override // X.InterfaceC1049890dJo
                    public final String getChannelObjID() {
                        return null;
                    }

                    @Override // X.InterfaceC1049890dJo
                    public final Map<String, String> getExtraParam() {
                        return bravoConfig.LJI;
                    }
                };
            }
        } else {
            commentRoot = new CommentRoot<>(bravoConfig.LIZIZ, bravoConfig.LIZ);
            commentRoot.LIZLLL = j;
            Object obj = bravoConfig.LJ;
            if (obj != null && (obj instanceof ICommentGroupData)) {
                Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.ss.android.ugc.aweme.comment.root.ICommentGroupData");
            } else {
                obj = new ICommentGroupData() { // from class: X.0dU8
                    @Override // com.ss.android.ugc.aweme.comment.root.ICommentGroupData
                    public final String getGroupId() {
                        return bravoConfig.LIZIZ;
                    }
                };
            }
            commentRoot.setGroupData(obj);
            final ICommentGroupData iCommentGroupData = (ICommentGroupData) commentRoot.LIZJ;
            commentRoot.setGroupDataAccessor(new GroupDataAccessor<ICommentGroupData>(iCommentGroupData) { // from class: X.0dU2
                @Override // com.ss.android.ugc.aweme.comment.root.GroupDataAccessor, com.ss.android.ugc.aweme.comment.root.IGroupDataAccessor
                public final User getGroupAuthor() {
                    return bravoConfig.LIZLLL;
                }

                @Override // com.ss.android.ugc.aweme.comment.root.GroupDataAccessor, com.ss.android.ugc.aweme.comment.root.IGroupDataAccessor
                public final long getCommentCount(long j2) {
                    return commentRoot.LIZLLL;
                }

                @Override // com.ss.android.ugc.aweme.comment.root.GroupDataAccessor, com.ss.android.ugc.aweme.comment.root.IGroupDataAccessor
                public final void setCommentCount(long j2) {
                    if (CommentEvaluatePageBuildExp.LIZ()) {
                        commentRoot.LIZLLL = j2;
                    }
                }
            });
            if (bravoConfig.LJI != null && C00D6.LIZ == 1) {
                commentRoot.LJ = new InterfaceC1049890dJo() { // from class: X.0dU4
                    @Override // X.InterfaceC1049890dJo
                    public final String LIZ() {
                        return "";
                    }

                    @Override // X.InterfaceC1049890dJo
                    public final String LIZIZ() {
                        return "";
                    }

                    @Override // X.InterfaceC1049890dJo
                    public final Integer getChannelID() {
                        return null;
                    }

                    @Override // X.InterfaceC1049890dJo
                    public final String getChannelObjID() {
                        return null;
                    }

                    @Override // X.InterfaceC1049890dJo
                    public final Map<String, String> getExtraParam() {
                        return bravoConfig.LJI;
                    }
                };
                return commentRoot;
            }
        }
        return commentRoot;
    }

    public static final VideoCommentPageParam LIZIZ(BravoCommentConfig bravoCommentConfig, BravoConfig<?> bravoConfig, final C1058920dYN panelObserver) {
        Aweme awemeLIZIZ;
        Boolean boolValueOf;
        boolean z;
        String strJoinToString$default;
        long jLIZ;
        User userLIZIZ;
        Intrinsics.checkNotNullParameter(bravoCommentConfig, "<this>");
        Intrinsics.checkNotNullParameter(bravoConfig, "bravoConfig");
        Intrinsics.checkNotNullParameter(panelObserver, "panelObserver");
        CommentRoot<?> commentRootLIZ = LIZ(bravoConfig, bravoCommentConfig.LIZIZ);
        String uid = null;
        if (commentRootLIZ != null) {
            awemeLIZIZ = C1052020dNF.LIZIZ(commentRootLIZ);
        } else {
            awemeLIZIZ = null;
        }
        VideoCommentPageParam videoCommentPageParam = new VideoCommentPageParam(bravoConfig.LIZIZ, bravoConfig.LIZJ, bravoCommentConfig.getCompatConfig().LIZ, bravoCommentConfig.LIZ);
        TopAreaConfig topAreaConfig = bravoCommentConfig.LIZJ;
        if (topAreaConfig != null) {
            boolValueOf = Boolean.valueOf(topAreaConfig.LIZ);
        } else {
            boolValueOf = null;
        }
        videoCommentPageParam.setFullScreenBtnShow(boolValueOf);
        TopAreaConfig topAreaConfig2 = bravoCommentConfig.LIZJ;
        boolean z2 = false;
        if (topAreaConfig2 != null) {
            z = topAreaConfig2.LIZIZ;
        } else {
            z = false;
        }
        videoCommentPageParam.setHideAllReplyHeader(z);
        InterfaceC1052840dOZ interfaceC1052840dOZ = bravoConfig.LJFF;
        if (interfaceC1052840dOZ != null) {
            videoCommentPageParam.setCommentHostAwemePlayerDelegate(interfaceC1052840dOZ);
        }
        CommentListConfig commentListConfig = bravoCommentConfig.LIZLLL;
        videoCommentPageParam.setForceOpenReply(commentListConfig.LIZJ);
        videoCommentPageParam.setShowReplyWithInsert(commentListConfig.LIZIZ);
        videoCommentPageParam.setForceHideKeyboard(commentListConfig.LIZLLL);
        videoCommentPageParam.forceRefresh(commentListConfig.LJ);
        if (!commentListConfig.LIZ.isEmpty()) {
            videoCommentPageParam.setInsertCids(CollectionsKt___CollectionsKt.joinToString$default(commentListConfig.LIZ, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null), videoCommentPageParam.getShowReplyWithInsert(), videoCommentPageParam.isForceOpenReply());
        }
        videoCommentPageParam.setForceLoadReplyForCid(commentListConfig.LJJI);
        videoCommentPageParam.setShowInDialog(commentListConfig.LJI);
        List<String> list = commentListConfig.LJFF;
        if (Boolean.valueOf(!list.isEmpty()).booleanValue()) {
            strJoinToString$default = CollectionsKt___CollectionsKt.joinToString$default(list, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null);
        } else {
            strJoinToString$default = null;
        }
        videoCommentPageParam.setHintCids(strJoinToString$default);
        CommentListPanelConfig.Companion.getClass();
        C1052170dNU c1052170dNU = new C1052170dNU();
        c1052170dNU.LIZLLL = commentListConfig.LJIIJ;
        c1052170dNU.LIZIZ = commentListConfig.LJIIIIZZ;
        c1052170dNU.LIZJ = commentListConfig.LJIIIZ;
        c1052170dNU.LJIIIZ = commentListConfig.LJII;
        c1052170dNU.LJ = !commentListConfig.LJIIJJI;
        c1052170dNU.LJFF = !commentListConfig.LJIIL;
        c1052170dNU.LJI = !commentListConfig.LJIILIIL;
        videoCommentPageParam.setCommentListPanelConfig(c1052170dNU.LIZ());
        videoCommentPageParam.setLongPanelStrategy(commentListConfig.LJIILL);
        List<String> list2 = commentListConfig.LJIILJJIL;
        if (!Boolean.valueOf(!list2.isEmpty()).booleanValue()) {
            list2 = null;
        }
        if (list2 != null) {
            C20224513y4.LIZ("report", list2);
        } else {
            list2 = null;
        }
        videoCommentPageParam.setCustomLongPanelConfig(list2);
        videoCommentPageParam.setLocatePageType(commentListConfig.LJIILLIIL);
        videoCommentPageParam.setCanShowTimeComment(commentListConfig.LJIIZILJ);
        videoCommentPageParam.setWithStingType(commentListConfig.LJIJ);
        videoCommentPageParam.setInsertRefId(commentListConfig.LJIJI);
        videoCommentPageParam.setInsertLikeUserIds(commentListConfig.LJIJJ);
        videoCommentPageParam.setInsertBrowseUserIds(commentListConfig.LJIL);
        videoCommentPageParam.setInsertProductCids(commentListConfig.LJJ);
        videoCommentPageParam.setDataRequest(commentListConfig.LJJIFFI);
        videoCommentPageParam.setBravoInputConfig(bravoCommentConfig.LJ);
        videoCommentPageParam.setHeaderDependency(bravoCommentConfig.LJIIJ);
        ImagePageConfig imagePageConfig = bravoCommentConfig.LJFF;
        if (imagePageConfig != null) {
            if (!imagePageConfig.getLongPressFunctions().isEmpty()) {
                C20224513y4.LIZ("report", imagePageConfig.getLongPressFunctions());
            }
        } else {
            imagePageConfig = null;
        }
        videoCommentPageParam.setImagePageConfig(imagePageConfig);
        videoCommentPageParam.setCommentTrackNode(bravoCommentConfig.LJI);
        videoCommentPageParam.setCustomColorMode(bravoCommentConfig.LJIIIIZZ);
        videoCommentPageParam.setExternalAbility(new InterfaceC1051180dLt(panelObserver) { // from class: X.0dU7
            public final C1058920dYN a;

            @Override // X.InterfaceC1051180dLt
            public final Function1<Boolean, Unit> LJJJJL() {
                return this.a.LIZJ;
            }

            @Override // X.InterfaceC1051180dLt
            public final Function1<C2082707z4, Unit> LL() {
                return this.a.LJI;
            }

            @Override // X.InterfaceC1051180dLt
            public final Function1<C1051150dLq, Unit> LLFZ() {
                this.a.getClass();
                return null;
            }

            @Override // X.InterfaceC1051180dLt
            public final Function0<Unit> LLIIZ() {
                this.a.getClass();
                return null;
            }

            @Override // X.InterfaceC1051180dLt
            public final Function0<Unit> LLLJIL() {
                this.a.getClass();
                return null;
            }

            @Override // X.InterfaceC1051180dLt
            public final Function1<C0CVR, Unit> LLLLJ() {
                this.a.getClass();
                return null;
            }

            @Override // X.InterfaceC1051180dLt
            public final Function0<Unit> LLLZZIL() {
                this.a.getClass();
                return null;
            }

            @Override // X.InterfaceC1051180dLt
            public final Function0<Unit> LLZL() {
                this.a.getClass();
                return null;
            }

            @Override // X.InterfaceC1051180dLt
            public final Function0<Unit> f() {
                this.a.getClass();
                return null;
            }

            {
                Intrinsics.checkNotNullParameter(panelObserver, "commentPanelObserver");
                this.a = panelObserver;
            }
        });
        videoCommentPageParam.setOnShowHeightChangeListener(new OnShowHeightChangeListener() { // from class: X.0dU6
            @Override // com.ss.android.ugc.aweme.feed.OnShowHeightChangeListener
            public final void ps(float f, float f2, float f3) {
            }

            @Override // com.ss.android.ugc.aweme.feed.OnShowHeightChangeListener
            public final void XH(boolean z3) {
                Function1<? super Boolean, Unit> function1 = panelObserver.LIZJ;
                if (function1 != null) {
                    function1.invoke(Boolean.valueOf(z3));
                }
            }

            @Override // com.ss.android.ugc.aweme.feed.OnShowHeightChangeListener
            public final void onShowHeightChange(float f, float f2) {
                Function2<? super Float, ? super Float, Unit> function2 = panelObserver.LIZIZ;
                if (function2 != null) {
                    function2.invoke(Float.valueOf(f), Float.valueOf(f2));
                }
            }
        });
        videoCommentPageParam.setOnCommentTransYStartListener(new InterfaceC2209508eQ() { // from class: X.0dU5
            @Override // X.InterfaceC2209508eQ
            public final boolean LIZIZ(float f, float f2, int i) {
                Function3<? super Float, ? super Float, ? super Integer, Boolean> function3 = panelObserver.LIZLLL;
                if (function3 != null) {
                    return function3.invoke(Float.valueOf(f), Float.valueOf(f2), Integer.valueOf(i)).booleanValue();
                }
                return false;
            }
        });
        videoCommentPageParam.setOnPanelTransYStartListener(new InterfaceC1058140dX7() { // from class: X.0dX2
            @Override // X.InterfaceC1058140dX7
            public final boolean LIZ(C21589719Um transYParams) {
                Intrinsics.checkNotNullParameter(transYParams, "transYParams");
                Function1<? super C21589719Um, Boolean> function1 = panelObserver.LJ;
                if (function1 != null) {
                    return function1.invoke(transYParams).booleanValue();
                }
                return false;
            }
        });
        videoCommentPageParam.setOnPanelHeightChangeListener(new InterfaceC1058130dX6() { // from class: X.0dU9
            @Override // X.InterfaceC1058130dX6
            public final void LIZ(C21588719Uc config) {
                Intrinsics.checkNotNullParameter(config, "config");
                Function1<? super C21588719Uc, Unit> function1 = panelObserver.LJFF;
                if (function1 != null) {
                    function1.invoke(config);
                }
            }
        });
        CommentCompatConfig compatConfig = bravoCommentConfig.getCompatConfig();
        videoCommentPageParam.setPageType(compatConfig.LIZ);
        videoCommentPageParam.setEnterFrom(compatConfig.LIZIZ);
        videoCommentPageParam.setOpenFromType(compatConfig.LIZJ);
        videoCommentPageParam.setSource(compatConfig.LIZLLL);
        videoCommentPageParam.setEnableComment(compatConfig.LJI);
        videoCommentPageParam.setAdCommentStruct(compatConfig.LJII);
        videoCommentPageParam.setLongItem(compatConfig.LJIIIIZZ);
        videoCommentPageParam.setAd(compatConfig.LJIIIZ);
        videoCommentPageParam.setIgnoreVideoBehavior(compatConfig.LJIIJ);
        videoCommentPageParam.setStoryListPlayer(compatConfig.LJIIJJI);
        videoCommentPageParam.setStory(compatConfig.LJIIL);
        videoCommentPageParam.setAidOfCommentReplyVideo(compatConfig.LJIILIIL);
        videoCommentPageParam.setEnterFullScreen(compatConfig.LJIILJJIL);
        videoCommentPageParam.setNoticeAccountType(compatConfig.LJIILL);
        videoCommentPageParam.setFeedPlayerContext(compatConfig.LJIILLIIL);
        videoCommentPageParam.setFavoriteCommentTimestamp(compatConfig.LJIIZILJ);
        videoCommentPageParam.setBrowseRecordStatus(compatConfig.LJIJ);
        videoCommentPageParam.setHideStyle(compatConfig.LJIJI);
        videoCommentPageParam.setBrowsePanelTitlePre(compatConfig.LJIJJ);
        videoCommentPageParam.setLabelType(compatConfig.LJIJJLI);
        videoCommentPageParam.setLabelText(compatConfig.LJIL);
        videoCommentPageParam.setExtra(compatConfig.LJ);
        videoCommentPageParam.setMobExtra(compatConfig.getMobExtra());
        CommentService.LIZ.getClass();
        videoCommentPageParam.setCommentClose(CommentServiceImpl.LLLL().LLII(awemeLIZIZ));
        if (!CommentServiceImpl.LLLL().LLII(awemeLIZIZ) && !CommentServiceImpl.LLLL().LLILL(awemeLIZIZ)) {
            z2 = true;
        }
        videoCommentPageParam.setCommentLimited(z2);
        if (commentRootLIZ != null && (userLIZIZ = commentRootLIZ.LIZIZ()) != null) {
            uid = userLIZIZ.getUid();
        }
        videoCommentPageParam.setAuthorUid(uid);
        if (commentRootLIZ != null) {
            jLIZ = CommentRoot.LIZ(commentRootLIZ);
        } else {
            jLIZ = 0;
        }
        videoCommentPageParam.setCommentCount(jLIZ);
        C1056210dU0 c1056210dU0 = bravoCommentConfig.LJII;
        if (c1056210dU0 != null) {
            videoCommentPageParam.setPoiFTaskName(c1056210dU0.LIZ);
            videoCommentPageParam.setPoiFTaskToken(c1056210dU0.LIZIZ);
            videoCommentPageParam.setPoiFSceneType(c1056210dU0.LIZJ);
            videoCommentPageParam.setNearbySubEnterFrom(c1056210dU0.LIZLLL);
            videoCommentPageParam.setCreationId(c1056210dU0.LJ);
            videoCommentPageParam.setFromGroupId(c1056210dU0.LJFF);
            videoCommentPageParam.setPreviousPage(c1056210dU0.LJI);
            videoCommentPageParam.setPreviousPagePosition(c1056210dU0.LJII);
            videoCommentPageParam.setEnterCommentMethod(c1056210dU0.LJIIIIZZ);
            videoCommentPageParam.setTabName(c1056210dU0.LJIIIZ);
            videoCommentPageParam.setAtVideo(c1056210dU0.LJIIJ);
            videoCommentPageParam.setScene(c1056210dU0.LJIIJJI);
            videoCommentPageParam.setMyProfile(c1056210dU0.LJIIL);
            videoCommentPageParam.setLogPb(c1056210dU0.LJIILIIL);
            videoCommentPageParam.setCreativeId(c1056210dU0.LJIILJJIL);
            videoCommentPageParam.setFeedLiveShareParams(c1056210dU0.LJIILL);
            videoCommentPageParam.setRequestId(c1056210dU0.LJIILLIIL);
            videoCommentPageParam.setAwemeType(c1056210dU0.LJIIZILJ);
            videoCommentPageParam.setEnterMethod(c1056210dU0.LJIJ);
            videoCommentPageParam.setSearchId(c1056210dU0.LJIJI);
            videoCommentPageParam.setSearchResultId(c1056210dU0.LJIJJ);
            videoCommentPageParam.setSearchParams(c1056210dU0.LJIJJLI);
            videoCommentPageParam.setFirstPlayCompleted(c1056210dU0.LJIL);
            videoCommentPageParam.setCurrentPlayDuration(c1056210dU0.LJJ);
            videoCommentPageParam.setLabelTracking(c1056210dU0.LJJI);
            videoCommentPageParam.setCommentFromMe(c1056210dU0.LJJIFFI);
            videoCommentPageParam.setFanNumFiveThousands(c1056210dU0.LJJII);
            videoCommentPageParam.setFirstOpenByAuto(c1056210dU0.LJJIII);
            videoCommentPageParam.setUriStr(c1056210dU0.LJJIIJ);
            videoCommentPageParam.setInnerAweme(c1056210dU0.LJJIIJZLJL);
            NotLoginParam notLoginParam = c1056210dU0.LJJIIZ;
            if (notLoginParam != null) {
                videoCommentPageParam.getNotLoginParam().setCommentInputBarDisable(notLoginParam.isCommentInputBarDisable());
                videoCommentPageParam.getNotLoginParam().setShowLoginGuide(notLoginParam.isShowLoginGuide());
                videoCommentPageParam.getNotLoginParam().setCommentPanelDisable(notLoginParam.isCommentPanelDisable());
                videoCommentPageParam.getNotLoginParam().setCommentLimitCount(notLoginParam.getCommentLimitCount());
                videoCommentPageParam.getNotLoginParam().setUpScrollLoginGuide(notLoginParam.isUpScrollLoginGuide());
            }
        }
        return videoCommentPageParam;
    }
}
