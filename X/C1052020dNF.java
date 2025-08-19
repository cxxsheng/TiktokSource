package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.comment.CommentServiceImpl;
import com.ss.android.ugc.aweme.comment.root.CommentRoot;
import com.ss.android.ugc.aweme.comment.root.HeaderConfig;
import com.ss.android.ugc.aweme.comment.root.IGroupDataAccessor;
import com.ss.android.ugc.aweme.comment.root.hotspot.HotFlowDetail;
import com.ss.android.ugc.aweme.comment.root.hotspot.HotSpotCardGroupData;
import com.ss.android.ugc.aweme.comment.root.hotspot.HotSpotPageGroupData;
import com.ss.android.ugc.aweme.comment.root.hotspot.HotSpotPageInputGroupData;
import com.ss.android.ugc.aweme.comment.services.CommentService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.utils.MusicCardExtKt;
import com.ss.android.ugc.aweme.im.service.utils.IMExtensionsKt;
import com.ss.android.ugc.aweme.miniluna.idl.media.Video;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.ugc.aweme.CommonAnchorStruct;
import com.ss.ugc.aweme.FeedCommentConfigStruct;
import com.ss.ugc.aweme.ImageChallengeStruct;
import com.ss.ugc.aweme.MusicCardInfo;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0dNF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1052020dNF {
    public static final <T> String LIZ(CommentRoot<T> commentRoot) {
        User userLIZIZ;
        if (commentRoot != null && (userLIZIZ = commentRoot.LIZIZ()) != null) {
            return userLIZIZ.getUid();
        }
        return null;
    }

    public static final long LJFF(CommentRoot commentRoot) {
        IGroupDataAccessor iGroupDataAccessor;
        if (commentRoot == null || (iGroupDataAccessor = commentRoot.LJFF) == null) {
            return -1L;
        }
        return iGroupDataAccessor.getCommentCount(-1L);
    }

    public static final <T> String LJIIJJI(CommentRoot<T> commentRoot) {
        String str;
        if (commentRoot == null || (str = commentRoot.LIZIZ) == null) {
            return "0";
        }
        return str;
    }

    public static final <T> int LJIJ(CommentRoot<T> commentRoot) {
        HotSpotPageGroupData hotSpotPageGroupData;
        T t2 = commentRoot.LIZJ;
        if ((t2 instanceof HotSpotPageGroupData) && (hotSpotPageGroupData = (HotSpotPageGroupData) t2) != null) {
            return hotSpotPageGroupData.LJ;
        }
        return 0;
    }

    public static final <T> int LJIJI(CommentRoot<T> commentRoot) {
        HotSpotPageGroupData hotSpotPageGroupData;
        T t2 = commentRoot.LIZJ;
        if ((t2 instanceof HotSpotPageGroupData) && (hotSpotPageGroupData = (HotSpotPageGroupData) t2) != null) {
            return hotSpotPageGroupData.LJFF;
        }
        return 0;
    }

    public static final <T> String LIZJ(CommentRoot<T> commentRoot) {
        FeedCommentConfigStruct feedCommentConfigStruct;
        Intrinsics.checkNotNullParameter(commentRoot, "<this>");
        Aweme awemeLIZIZ = LIZIZ(commentRoot);
        if (awemeLIZIZ != null && (feedCommentConfigStruct = awemeLIZIZ.feedCommentConfig) != null) {
            return feedCommentConfigStruct.commonFlags;
        }
        return null;
    }

    public static final <T> String LIZLLL(CommentRoot<T> commentRoot) {
        FeedCommentConfigStruct feedCommentConfigStruct;
        Intrinsics.checkNotNullParameter(commentRoot, "<this>");
        Aweme awemeLIZIZ = LIZIZ(commentRoot);
        if (awemeLIZIZ != null && (feedCommentConfigStruct = awemeLIZIZ.feedCommentConfig) != null) {
            return feedCommentConfigStruct.commonData;
        }
        return null;
    }

    public static final <T> String LJI(CommentRoot<T> commentRoot) {
        String str;
        if (commentRoot != null) {
            str = commentRoot.LIZIZ;
        } else {
            str = null;
        }
        if (str == null || Intrinsics.areEqual(commentRoot.LIZIZ, "0")) {
            return "0";
        }
        return ProfileManager.VERSION;
    }

    public static final <T> String LJIIJ(CommentRoot<T> commentRoot) {
        Aweme awemeLIZIZ;
        FeedCommentConfigStruct feedCommentConfigStruct;
        ImageChallengeStruct imageChallengeStruct;
        Intrinsics.checkNotNullParameter(commentRoot, "<this>");
        if (LJIILJJIL(commentRoot) && (awemeLIZIZ = LIZIZ(commentRoot)) != null && (feedCommentConfigStruct = awemeLIZIZ.feedCommentConfig) != null && (imageChallengeStruct = feedCommentConfigStruct.imageChallenge) != null) {
            return imageChallengeStruct.inputText;
        }
        return null;
    }

    public static final <T> boolean LJIILLIIL(CommentRoot<T> commentRoot) {
        if (commentRoot == null) {
            return false;
        }
        if (!(commentRoot.LIZJ instanceof HotSpotCardGroupData) && (commentRoot == null || !LJIIZILJ(commentRoot))) {
            return false;
        }
        return true;
    }

    public static final <T> boolean LJIIZILJ(CommentRoot<T> commentRoot) {
        T t2;
        T t3 = null;
        if (commentRoot != null) {
            t2 = commentRoot.LIZJ;
        } else {
            t2 = null;
        }
        if (!(t2 instanceof HotSpotPageGroupData)) {
            if (commentRoot != null) {
                t3 = commentRoot.LIZJ;
            }
            if (!(t3 instanceof HotSpotPageInputGroupData)) {
                return false;
            }
            return true;
        }
        return true;
    }

    public static final <T> HeaderConfig LJIIIIZZ(CommentRoot<T> commentRoot) {
        CommonAnchorStruct commonAnchorStruct;
        Aweme awemeLIZIZ;
        CommentService.LIZ.getClass();
        CommentService commentServiceLLLL = CommentServiceImpl.LLLL();
        String str = null;
        if (commentRoot != null && (awemeLIZIZ = LIZIZ(commentRoot)) != null) {
            commonAnchorStruct = awemeLIZIZ.commonAnchor;
        } else {
            commonAnchorStruct = null;
        }
        if (commentServiceLLLL.LJIJ(commonAnchorStruct)) {
            return HeaderConfig.HEADER_ANCHOR;
        }
        if (commentRoot != null) {
            str = commentRoot.LIZIZ;
        }
        if (Intrinsics.areEqual(str, "8478")) {
            return HeaderConfig.HEADER_EXT;
        }
        if (!LJIILJJIL(commentRoot)) {
            return HeaderConfig.NO_HEADER;
        }
        return HeaderConfig.HEADER_NOR;
    }

    public static final <T> String LJIIIZ(CommentRoot<T> commentRoot) {
        C1052030dNG c1052030dNG;
        T t2 = commentRoot.LIZJ;
        if (t2 instanceof HotSpotCardGroupData) {
            HotSpotCardGroupData hotSpotCardGroupData = (HotSpotCardGroupData) t2;
            if (hotSpotCardGroupData != null) {
                return hotSpotCardGroupData.LIZJ;
            }
            return null;
        }
        if (t2 instanceof HotSpotPageGroupData) {
            HotSpotPageGroupData hotSpotPageGroupData = (HotSpotPageGroupData) t2;
            if (hotSpotPageGroupData != null) {
                return hotSpotPageGroupData.LIZJ;
            }
            return null;
        }
        if (t2 instanceof HotSpotPageInputGroupData) {
            HotSpotPageInputGroupData hotSpotPageInputGroupData = (HotSpotPageInputGroupData) t2;
            if (hotSpotPageInputGroupData != null) {
                return hotSpotPageInputGroupData.LIZIZ;
            }
            return null;
        }
        if (t2 instanceof C1052040dNH) {
            C1052040dNH c1052040dNH = (C1052040dNH) t2;
            if (c1052040dNH != null) {
                return c1052040dNH.LIZIZ;
            }
            return null;
        }
        if ((t2 instanceof C1052030dNG) && (c1052030dNG = (C1052030dNG) t2) != null) {
            return c1052030dNG.LIZIZ;
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x002a A[PHI: r0
      0x002a: PHI (r0v5 java.lang.String) = (r0v4 java.lang.String), (r0v9 java.lang.String) binds: [B:18:0x0025, B:11:0x0016] A[DONT_GENERATE, DONT_INLINE], RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final <T> java.lang.String LJIILIIL(com.ss.android.ugc.aweme.comment.root.CommentRoot<T> r3) {
        /*
            if (r3 == 0) goto L28
            T r2 = r3.LIZJ
        L4:
            boolean r0 = r2 instanceof com.ss.android.ugc.aweme.comment.root.hotspot.HotSpotPageGroupData
            java.lang.String r1 = ""
            if (r0 == 0) goto L19
            T r0 = r3.LIZJ
            com.ss.android.ugc.aweme.comment.root.hotspot.HotSpotPageGroupData r0 = (com.ss.android.ugc.aweme.comment.root.hotspot.HotSpotPageGroupData) r0
            if (r0 == 0) goto L18
            com.ss.android.ugc.aweme.comment.root.hotspot.HotFlowDetail r0 = r0.LIZIZ
            if (r0 == 0) goto L18
            java.lang.String r0 = r0.LIZIZ
            if (r0 != 0) goto L2a
        L18:
            return r1
        L19:
            boolean r0 = r2 instanceof X.C1052030dNG
            if (r0 == 0) goto L18
            T r0 = r3.LIZJ
            X.0dNG r0 = (X.C1052030dNG) r0
            if (r0 == 0) goto L18
            java.lang.String r0 = r0.LIZLLL
            if (r0 != 0) goto L2a
            return r1
        L28:
            r2 = 0
            goto L4
        L2a:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1052020dNF.LJIILIIL(com.ss.android.ugc.aweme.comment.root.CommentRoot):java.lang.String");
    }

    public static final <T> boolean LJIILJJIL(CommentRoot<T> commentRoot) {
        T t2;
        T t3;
        T t4;
        T t5 = null;
        if (commentRoot != null) {
            t2 = commentRoot.LIZJ;
        } else {
            t2 = null;
        }
        if (!(t2 instanceof Aweme)) {
            if (commentRoot != null) {
                t3 = commentRoot.LIZJ;
            } else {
                t3 = null;
            }
            if (!(t3 instanceof C1052040dNH)) {
                if (commentRoot != null) {
                    t4 = commentRoot.LIZJ;
                } else {
                    t4 = null;
                }
                if (!(t4 instanceof C1052030dNG)) {
                    if (commentRoot != null) {
                        t5 = commentRoot.LIZJ;
                    }
                    if (!(t5 instanceof C1051360dMB)) {
                        return false;
                    }
                    return true;
                }
                return true;
            }
            return true;
        }
        return true;
    }

    public static final <T> boolean LJIILL(CommentRoot<T> commentRoot) {
        String str;
        if (commentRoot != null) {
            if (LJIILJJIL(commentRoot)) {
                String str2 = null;
                if (commentRoot != null && (str = commentRoot.LIZIZ) != null && str.length() != 0) {
                    if (commentRoot != null) {
                        str2 = commentRoot.LIZIZ;
                    }
                    if (!Intrinsics.areEqual(str2, "0")) {
                        return false;
                    }
                }
            } else {
                return false;
            }
        }
        return true;
    }

    public static final <T> boolean LJIJJ(CommentRoot<T> commentRoot) {
        T t2;
        String str;
        T t3 = null;
        if (commentRoot != null) {
            t2 = commentRoot.LIZJ;
        } else {
            t2 = null;
        }
        if (!(t2 instanceof Aweme)) {
            if (commentRoot != null) {
                str = commentRoot.LIZIZ;
            } else {
                str = null;
            }
            if (Intrinsics.areEqual(str, "8478")) {
                return true;
            }
        }
        if (commentRoot != null) {
            t3 = commentRoot.LIZJ;
        }
        if (!(t3 instanceof Video)) {
            return false;
        }
        return true;
    }

    public static final <T> Aweme LIZIZ(CommentRoot<T> commentRoot) {
        T t2;
        C1051360dMB c1051360dMB;
        if (commentRoot != null) {
            t2 = commentRoot.LIZJ;
        } else {
            t2 = null;
        }
        if (t2 instanceof Aweme) {
            return (Aweme) commentRoot.LIZJ;
        }
        if (t2 instanceof C1052040dNH) {
            C1052040dNH c1052040dNH = (C1052040dNH) commentRoot.LIZJ;
            if (c1052040dNH == null) {
                return null;
            }
            return c1052040dNH.LIZ;
        }
        if (t2 instanceof C1052030dNG) {
            C1052030dNG c1052030dNG = (C1052030dNG) commentRoot.LIZJ;
            if (c1052030dNG == null) {
                return null;
            }
            return c1052030dNG.LIZ;
        }
        if (t2 instanceof C1051920dN5) {
            C1051920dN5 c1051920dN5 = (C1051920dN5) commentRoot.LIZJ;
            if (c1051920dN5 == null) {
                return null;
            }
            return c1051920dN5.LIZIZ;
        }
        if (!(t2 instanceof C1051360dMB) || (c1051360dMB = (C1051360dMB) commentRoot.LIZJ) == null) {
            return null;
        }
        return c1051360dMB.LIZIZ;
    }

    public static final <T> String LJII(CommentRoot<T> commentRoot) {
        String strLIZ;
        Aweme awemeLIZIZ;
        MusicCardInfo musicCardInfo;
        InterfaceC1049890dJo interfaceC1049890dJo;
        InterfaceC1049890dJo interfaceC1049890dJo2;
        String strLIZ2 = null;
        if (commentRoot != null && (interfaceC1049890dJo2 = commentRoot.LJ) != null) {
            strLIZ = interfaceC1049890dJo2.LIZ();
        } else {
            strLIZ = null;
        }
        if (IMExtensionsKt.isNonNullOrEmpty(strLIZ)) {
            if (commentRoot != null && (interfaceC1049890dJo = commentRoot.LJ) != null) {
                strLIZ2 = interfaceC1049890dJo.LIZ();
            }
            Intrinsics.checkNotNull(strLIZ2);
        } else {
            if (!LJIILL(commentRoot)) {
                Aweme awemeLIZIZ2 = LIZIZ(commentRoot);
                if (awemeLIZIZ2 != null && MusicCardExtKt.LIZIZ(awemeLIZIZ2)) {
                    if (commentRoot == null || (awemeLIZIZ = LIZIZ(commentRoot)) == null || (musicCardInfo = awemeLIZIZ.musicCardInfo) == null || (strLIZ2 = musicCardInfo.songId) == null) {
                        return "";
                    }
                } else if (commentRoot == null || (strLIZ2 = commentRoot.LIZ) == null) {
                    return "0";
                }
            }
            return "0";
        }
        return strLIZ2;
    }

    public static final <T> String LJIIL(CommentRoot<T> commentRoot) {
        C1052100dNN c1052100dNN;
        String str;
        String channelObjID;
        String str2;
        HotFlowDetail hotFlowDetail;
        String str3;
        HotFlowDetail hotFlowDetail2;
        String str4;
        T t2 = commentRoot.LIZJ;
        if (t2 instanceof HotSpotCardGroupData) {
            HotSpotCardGroupData hotSpotCardGroupData = (HotSpotCardGroupData) t2;
            if (hotSpotCardGroupData != null && (hotFlowDetail2 = hotSpotCardGroupData.LIZIZ) != null && (str4 = hotFlowDetail2.LIZ) != null) {
                return str4;
            }
        } else if (t2 instanceof HotSpotPageGroupData) {
            HotSpotPageGroupData hotSpotPageGroupData = (HotSpotPageGroupData) t2;
            if (hotSpotPageGroupData != null && (hotFlowDetail = hotSpotPageGroupData.LIZIZ) != null && (str3 = hotFlowDetail.LIZ) != null) {
                return str3;
            }
        } else if (t2 instanceof HotSpotPageInputGroupData) {
            HotSpotPageInputGroupData hotSpotPageInputGroupData = (HotSpotPageInputGroupData) t2;
            if (hotSpotPageInputGroupData != null && (str2 = hotSpotPageInputGroupData.LIZ) != null) {
                return str2;
            }
        } else if (t2 instanceof C1061580dcf) {
            InterfaceC1049890dJo interfaceC1049890dJo = commentRoot.LJ;
            if (interfaceC1049890dJo != null && (channelObjID = interfaceC1049890dJo.getChannelObjID()) != null) {
                return channelObjID;
            }
        } else if ((t2 instanceof C1052100dNN) && (c1052100dNN = (C1052100dNN) t2) != null && (str = c1052100dNN.LIZ) != null) {
            return str;
        }
        return "";
    }

    /* JADX WARN: Removed duplicated region for block: B:59:0x009a A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final <T> java.lang.String LJ(com.ss.android.ugc.aweme.comment.root.CommentRoot<T> r4, java.lang.String r5) {
        /*
            boolean r0 = com.ss.android.ugc.aweme.experiment.CommentEvaluatePageBuildExp.LIZ()
            java.lang.String r1 = "0"
            r2 = 0
            if (r0 == 0) goto L24
            if (r4 == 0) goto L22
            java.lang.String r3 = r4.LIZIZ
        Ld:
            java.lang.String r0 = "1201"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r3, r0)
            if (r0 == 0) goto L24
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = LIZIZ(r4)
            if (r0 == 0) goto L21
            java.lang.String r0 = r0.getAid()
            if (r0 != 0) goto L24
        L21:
            return r1
        L22:
            r3 = r2
            goto Ld
        L24:
            if (r4 == 0) goto L44
            X.0dJo r0 = r4.LJ
            if (r0 == 0) goto L44
            java.lang.String r0 = r0.LIZIZ()
        L2e:
            boolean r0 = com.ss.android.ugc.aweme.im.service.utils.IMExtensionsKt.isNonNullOrEmpty(r0)
            if (r0 == 0) goto L46
            if (r4 == 0) goto L42
            X.0dJo r0 = r4.LJ
            if (r0 == 0) goto L42
            java.lang.String r5 = r0.LIZIZ()
        L3e:
            kotlin.jvm.internal.Intrinsics.checkNotNull(r5)
            return r5
        L42:
            r5 = r2
            goto L3e
        L44:
            r0 = r2
            goto L2e
        L46:
            if (r4 == 0) goto L4f
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = LIZIZ(r4)
            if (r0 != 0) goto L4f
            return r1
        L4f:
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = LIZIZ(r4)
            if (r0 == 0) goto L91
            java.lang.String r0 = r0.getAid()
            if (r0 == 0) goto L91
            int r0 = r0.length()
            if (r0 == 0) goto L91
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = LIZIZ(r4)
            if (r0 == 0) goto L6b
            java.lang.String r2 = r0.getAid()
        L6b:
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r2, r1)
            if (r0 != 0) goto L91
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = LIZIZ(r4)
            com.ss.android.ugc.aweme.feed.model.longvideo.VideoHighLightIds r0 = com.ss.android.ugc.aweme.feed.model.longvideo.VideoHighLightIdsKt.LIZ(r0)
            if (r0 == 0) goto L82
            java.lang.String r0 = r0.getParentAid()
            if (r0 == 0) goto L82
            return r0
        L82:
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = LIZIZ(r4)
            if (r0 == 0) goto L8e
            java.lang.String r0 = r0.getAid()
            if (r0 != 0) goto L9b
        L8e:
            if (r5 != 0) goto L9a
            return r1
        L91:
            if (r4 == 0) goto L97
            java.lang.String r0 = r4.LIZ
            if (r0 != 0) goto L9b
        L97:
            if (r5 != 0) goto L9a
            return r1
        L9a:
            return r5
        L9b:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1052020dNF.LJ(com.ss.android.ugc.aweme.comment.root.CommentRoot, java.lang.String):java.lang.String");
    }
}
