package X;

import android.content.res.Resources;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import androidx.core.view.MotionEventCompat;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.base.FrescoHelper;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.base.ui.AvatarImageView;
import com.ss.android.ugc.aweme.base.ui.AvatarImageWithVerify;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.emoji.utils.EmojiViewHelper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeStatus;
import com.ss.android.ugc.aweme.feed.model.ImageInfo;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.interaction.api.profilevisitor.experiment.ProfileVisitorTextSetting;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice;
import com.ss.android.ugc.aweme.socialnotice.bean.CommentNotice;
import com.ss.android.ugc.aweme.socialnotice.bean.DiggNotice;
import com.ss.android.ugc.aweme.socialnotice.bean.VoteNotice;
import com.ss.android.ugc.aweme.socialnotice.listener.INoticeMobParams;
import com.ss.android.ugc.aweme.socialnotice.utils.NoticeMobParams;
import com.ss.android.ugc.aweme.socialnotice.utils.NotificationColorRingUtil;
import com.ss.android.ugc.aweme.socialnotice.view.delegate.AtNoticeTypeDelegate;
import com.ss.android.ugc.aweme.socialnotice.view.transmit.LightInteractionType;
import com.ss.android.ugc.aweme.socialnotice.view.transmit.NoticeDelegateActionTransmitType;
import com.ss.android.ugc.aweme.utils.UserVerify;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1CjW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2242751CjW {
    public static final List<InterfaceC2242861Cjh> LIZ = CollectionsKt__CollectionsKt.mutableListOf(new InterfaceC2242861Cjh() { // from class: X.1CjP
        @Override // X.InterfaceC2242861Cjh
        public final boolean LIZIZ(BaseNotice baseNotice) {
            if (baseNotice != null) {
                if (baseNotice.getDiggNotice() == null) {
                    if (baseNotice != null && baseNotice.getViewNotice() != null) {
                        return true;
                    }
                    return false;
                }
                return true;
            }
            return false;
        }

        public static GradientDrawable LJ(C2242671CjO c2242671CjO, String str) {
            GradientDrawable gradientDrawable = new GradientDrawable();
            gradientDrawable.setShape(0);
            StringBuilder sb = StringBuilderCache.get();
            sb.append('#');
            sb.append(str);
            gradientDrawable.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(StringBuilderCache.release(sb)));
            gradientDrawable.setCornerRadius(UIUtils.dip2Px(c2242671CjO.k, 12.0f));
            return gradientDrawable;
        }

        @Override // X.InterfaceC2242861Cjh
        public final void LIZJ(View view, C2242671CjO holder) {
            boolean z;
            User user;
            Intrinsics.checkNotNullParameter(view, "view");
            Intrinsics.checkNotNullParameter(holder, "holder");
            if (holder.L.getVisibility() == 8) {
                z = true;
            } else {
                z = false;
            }
            LJFF(holder, z, "click");
            if (holder.F == null && holder.H == null && holder.f4658J == null) {
                return;
            }
            Map<NoticeDelegateActionTransmitType, C2242541CjB> map = C2242551CjC.LIZ;
            C2242541CjB c2242541CjBLIZ = C2242551CjC.LIZ(NoticeDelegateActionTransmitType.LIKE);
            List<User> users = holder.f4658J.getUsers();
            if (users != null) {
                user = (User) CollectionsKt___CollectionsKt.firstOrNull((List) users);
            } else {
                user = null;
            }
            int id = view.getId();
            if (id == R.id.iv_avatar) {
                String accountType = holder.G2;
                Intrinsics.checkNotNullExpressionValue(accountType, "accountType");
                c2242541CjBLIZ.LIZIZ(holder, user, accountType, "click_head");
                return;
            }
            if (id == R.id.seb) {
                String accountType2 = holder.G2;
                Intrinsics.checkNotNullExpressionValue(accountType2, "accountType");
                c2242541CjBLIZ.LIZIZ(holder, user, accountType2, "click_name");
                return;
            }
            if (id != R.id.sef && id != R.id.sev && id != R.id.ste) {
                if (id == R.id._25h_res_0x7f0abd02) {
                    c2242541CjBLIZ.LIZJ(holder);
                    return;
                }
                String str = "";
                if (id == R.id.u_o_res_0x7f0a8bbf) {
                    LightInteractionType lightInteractionType = LightInteractionType.LIGHT;
                    String str2 = holder.V1;
                    if (str2 != null) {
                        str = str2;
                    }
                    c2242541CjBLIZ.LIZLLL(holder, lightInteractionType, user, "normal_notice_like", str);
                    return;
                }
                if (id == R.id.vab) {
                    LightInteractionType lightInteractionType2 = LightInteractionType.REPLY;
                    String str3 = holder.V1;
                    if (str3 != null) {
                        str = str3;
                    }
                    c2242541CjBLIZ.LIZLLL(holder, lightInteractionType2, user, "normal_notice_like", str);
                    return;
                }
                if (id != R.id.pn9) {
                    return;
                }
                c2242541CjBLIZ.LJ(holder);
                return;
            }
            c2242541CjBLIZ.LIZ(view, holder);
        }

        public static void LIZLLL(Aweme aweme, RemoteImageView remoteImageView, C2242671CjO c2242671CjO) {
            Video video;
            List<ImageInfo> imageInfos;
            ImageInfo imageInfo;
            AwemeStatus status;
            if ((aweme.getStatus() != null && (status = aweme.getStatus()) != null && status.isDelete()) || ViewOnClickListenerC2242151CiY.D2(aweme, c2242671CjO.Q)) {
                c2242671CjO.getClass();
                FrescoHelper.bindDrawableResource(remoteImageView, C2242891Cjk.LIZ());
                return;
            }
            UrlModel originCover = null;
            if (aweme.getAwemeType() == 2) {
                if (CollectionUtils.isEmpty(aweme.getImageInfos()) || (imageInfos = aweme.getImageInfos()) == null || imageInfos.get(0) == null) {
                    return;
                }
                List<ImageInfo> imageInfos2 = aweme.getImageInfos();
                if (imageInfos2 != null && (imageInfo = imageInfos2.get(0)) != null) {
                    originCover = imageInfo.getLabelThumb();
                }
                FrescoHelper.LJIIJJI(originCover, remoteImageView);
                return;
            }
            if (aweme.getVideo() == null || (video = aweme.getVideo()) == null || video.getOriginCover() == null) {
                return;
            }
            Video video2 = aweme.getVideo();
            if (video2 != null) {
                originCover = video2.getOriginCover();
            }
            FrescoHelper.LJIIJJI(originCover, remoteImageView);
        }

        public static void LJFF(C2242671CjO c2242671CjO, boolean z, String str) {
            String str2;
            DiggNotice diggNotice = c2242671CjO.F;
            if (diggNotice != null) {
                switch (diggNotice.getDiggType()) {
                    case 11:
                        str2 = "like_avatar";
                        break;
                    case 12:
                    case 16:
                    default:
                        str2 = "like";
                        break;
                    case 13:
                        str2 = "color_emotion_like";
                        break;
                    case 14:
                        str2 = "like_profile";
                        break;
                    case 15:
                        str2 = "mention_feedback";
                        break;
                    case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                        str2 = "like_share";
                        break;
                }
                c2242671CjO.G2 = str2;
            } else if (c2242671CjO.H != null) {
                c2242671CjO.G2 = "view_history";
            }
            int adapterPosition = c2242671CjO.getAdapterPosition();
            C19853212fH c19853212fH = NoticeMobParams.Companion;
            INoticeMobParams iNoticeMobParams = c2242671CjO.H2;
            c19853212fH.getClass();
            c2242671CjO.u2(adapterPosition, z, "", false, C19853212fH.LIZ(iNoticeMobParams).setActionType(str).setAccountType(c2242671CjO.G2).setContainGraph(c2242671CjO.P2.LIZ()), false);
        }

        /* JADX WARN: Removed duplicated region for block: B:106:0x01e3  */
        /* JADX WARN: Removed duplicated region for block: B:146:0x02b1  */
        /* JADX WARN: Removed duplicated region for block: B:153:0x02c5  */
        /* JADX WARN: Removed duplicated region for block: B:157:0x02d7  */
        /* JADX WARN: Removed duplicated region for block: B:179:0x0362  */
        /* JADX WARN: Removed duplicated region for block: B:195:0x0398  */
        /* JADX WARN: Removed duplicated region for block: B:208:0x03d5  */
        /* JADX WARN: Removed duplicated region for block: B:209:0x03eb  */
        /* JADX WARN: Removed duplicated region for block: B:210:0x03ee  */
        /* JADX WARN: Removed duplicated region for block: B:220:0x0423  */
        /* JADX WARN: Removed duplicated region for block: B:221:0x0430  */
        /* JADX WARN: Removed duplicated region for block: B:227:0x0446  */
        /* JADX WARN: Removed duplicated region for block: B:229:0x0457  */
        /* JADX WARN: Removed duplicated region for block: B:232:0x046e  */
        /* JADX WARN: Removed duplicated region for block: B:234:0x0476  */
        /* JADX WARN: Removed duplicated region for block: B:283:0x0525  */
        /* JADX WARN: Removed duplicated region for block: B:287:0x0546  */
        /* JADX WARN: Removed duplicated region for block: B:299:0x0575  */
        /* JADX WARN: Removed duplicated region for block: B:302:0x058e  */
        /* JADX WARN: Removed duplicated region for block: B:303:0x0596  */
        /* JADX WARN: Removed duplicated region for block: B:342:0x068d  */
        /* JADX WARN: Removed duplicated region for block: B:348:0x06a9  */
        /* JADX WARN: Removed duplicated region for block: B:350:0x06b4 A[PHI: r3
          0x06b4: PHI (r3v4 java.lang.String) = (r3v5 java.lang.String), (r3v6 java.lang.String) binds: [B:349:0x06b2, B:356:0x06e9] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Removed duplicated region for block: B:40:0x0088  */
        /* JADX WARN: Removed duplicated region for block: B:43:0x00bb  */
        /* JADX WARN: Removed duplicated region for block: B:74:0x0156  */
        /* JADX WARN: Removed duplicated region for block: B:94:0x01b7  */
        @Override // X.InterfaceC2242861Cjh
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final void LIZ(com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice r21, final X.C2242671CjO r22, boolean r23) {
            /*
                Method dump skipped, instructions count: 1799
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: X.C2242681CjP.LIZ(com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice, X.1CjO, boolean):void");
        }
    }, new AtNoticeTypeDelegate(), new InterfaceC2242861Cjh() { // from class: X.1CjR
        @Override // X.InterfaceC2242861Cjh
        public final boolean LIZIZ(BaseNotice baseNotice) {
            if (baseNotice != null && baseNotice.getVoteNotice() != null) {
                return true;
            }
            return false;
        }

        public static String LIZLLL(VoteNotice voteNotice, FragmentActivity fragmentActivity) {
            if (CollectionUtils.isEmpty(voteNotice.LJI())) {
                return "";
            }
            int mergeCount = voteNotice.getMergeCount();
            if (mergeCount == 1) {
                if (voteNotice.LJI() != null && (!r0.isEmpty())) {
                    String string = fragmentActivity.getString(R.string.__res_0x7f11b7f7, voteNotice.LIZLLL());
                    Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                    return string;
                }
            } else if (mergeCount > 1) {
                String string2 = fragmentActivity.getString(R.string.__res_0x7f11b7f6, Integer.valueOf(mergeCount));
                Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                return string2;
            }
            return "";
        }

        @Override // X.InterfaceC2242861Cjh
        public final void LIZJ(View view, C2242671CjO holder) {
            boolean z;
            User user;
            User user2;
            User user3;
            Intrinsics.checkNotNullParameter(view, "view");
            Intrinsics.checkNotNullParameter(holder, "holder");
            int adapterPosition = holder.getAdapterPosition();
            if (holder.L.getVisibility() == 8) {
                z = true;
            } else {
                z = false;
            }
            C19853212fH c19853212fH = NoticeMobParams.Companion;
            INoticeMobParams iNoticeMobParams = holder.H2;
            c19853212fH.getClass();
            holder.u2(adapterPosition, z, "", false, C19853212fH.LIZ(iNoticeMobParams).setActionType("click").setAccountType(holder.G2), false);
            holder.G2 = "pollsticker";
            List<User> listLJI = holder.C.LJI();
            User user4 = null;
            if (listLJI != null) {
                user = (User) CollectionsKt___CollectionsKt.firstOrNull((List) listLJI);
            } else {
                user = null;
            }
            Map<NoticeDelegateActionTransmitType, C2242541CjB> map = C2242551CjC.LIZ;
            C2242541CjB c2242541CjBLIZ = C2242551CjC.LIZ(NoticeDelegateActionTransmitType.VOTE);
            int id = view.getId();
            if (id == R.id.iv_avatar) {
                String accountType = holder.G2;
                Intrinsics.checkNotNullExpressionValue(accountType, "accountType");
                c2242541CjBLIZ.LIZIZ(holder, user, accountType, "click_head");
            } else if (id == R.id.seb) {
                String accountType2 = holder.G2;
                Intrinsics.checkNotNullExpressionValue(accountType2, "accountType");
                c2242541CjBLIZ.LIZIZ(holder, user, accountType2, "click_name");
            } else if (id != R.id.sef && id != R.id.sev && id != R.id.ste) {
                if (id == R.id._25h_res_0x7f0abd02) {
                    c2242541CjBLIZ.LIZJ(holder);
                } else if (id == R.id.u_o_res_0x7f0a8bbf) {
                    LightInteractionType lightInteractionType = LightInteractionType.LIGHT;
                    VoteNotice voteNotice = holder.C;
                    if (voteNotice != null) {
                        user3 = voteNotice.getUser();
                    } else {
                        user3 = null;
                    }
                    VoteNotice mVoteNotice = holder.C;
                    Intrinsics.checkNotNullExpressionValue(mVoteNotice, "mVoteNotice");
                    FragmentActivity mActivity = holder.k;
                    Intrinsics.checkNotNullExpressionValue(mActivity, "mActivity");
                    c2242541CjBLIZ.LIZLLL(holder, lightInteractionType, user3, "normal_notice_at", LIZLLL(mVoteNotice, mActivity));
                } else if (id == R.id.vab) {
                    LightInteractionType lightInteractionType2 = LightInteractionType.REPLY;
                    VoteNotice voteNotice2 = holder.C;
                    if (voteNotice2 != null) {
                        user2 = voteNotice2.getUser();
                    } else {
                        user2 = null;
                    }
                    VoteNotice mVoteNotice2 = holder.C;
                    Intrinsics.checkNotNullExpressionValue(mVoteNotice2, "mVoteNotice");
                    FragmentActivity mActivity2 = holder.k;
                    Intrinsics.checkNotNullExpressionValue(mActivity2, "mActivity");
                    c2242541CjBLIZ.LIZLLL(holder, lightInteractionType2, user2, "normal_notice_at", LIZLLL(mVoteNotice2, mActivity2));
                }
            } else {
                c2242541CjBLIZ.LIZ(view, holder);
            }
            if (holder.H3 > 0) {
                VoteNotice voteNotice3 = holder.C;
                if (voteNotice3 != null) {
                    user4 = voteNotice3.getUser();
                }
                VoteNotice mVoteNotice3 = holder.C;
                Intrinsics.checkNotNullExpressionValue(mVoteNotice3, "mVoteNotice");
                FragmentActivity mActivity3 = holder.k;
                Intrinsics.checkNotNullExpressionValue(mActivity3, "mActivity");
                String strLIZLLL = LIZLLL(mVoteNotice3, mActivity3);
                int id2 = view.getId();
                if ((id2 == R.id.om8 && view.getTag() == "light_interaction_tag") || (id2 == R.id.orh && view.getTag() == "light_interaction_tag")) {
                    c2242541CjBLIZ.LIZLLL(holder, LightInteractionType.LIGHT, user4, "normal_notice_at", strLIZLLL);
                    return;
                }
                if (id2 == R.id.om8) {
                    if (view.getTag() != "chat_tag") {
                        return;
                    }
                } else if (id2 != R.id.orh || view.getTag() != "chat_tag") {
                    return;
                }
                c2242541CjBLIZ.LIZLLL(holder, LightInteractionType.REPLY, user4, "normal_notice_at", strLIZLLL);
            }
        }

        /* JADX WARN: Removed duplicated region for block: B:58:0x018d  */
        /* JADX WARN: Removed duplicated region for block: B:60:0x01be  */
        /* JADX WARN: Removed duplicated region for block: B:61:0x01c8  */
        @Override // X.InterfaceC2242861Cjh
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final void LIZ(com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice r21, X.C2242671CjO r22, boolean r23) {
            /*
                Method dump skipped, instructions count: 461
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: X.C2242701CjR.LIZ(com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice, X.1CjO, boolean):void");
        }
    }, new InterfaceC2242861Cjh() { // from class: X.1CjT
        @Override // X.InterfaceC2242861Cjh
        public final boolean LIZIZ(BaseNotice baseNotice) {
            if (baseNotice != null && baseNotice.getForwardNotice() != null) {
                return true;
            }
            return false;
        }

        @Override // X.InterfaceC2242861Cjh
        public final void LIZJ(View view, C2242671CjO holder) {
            Intrinsics.checkNotNullParameter(view, "view");
            Intrinsics.checkNotNullParameter(holder, "holder");
            User user = holder.K.getUser();
            if (user == null) {
                return;
            }
            Map<NoticeDelegateActionTransmitType, C2242541CjB> map = C2242551CjC.LIZ;
            C2242541CjB c2242541CjBLIZ = C2242551CjC.LIZ(NoticeDelegateActionTransmitType.FORWARD);
            int id = view.getId();
            if (id == R.id.iv_avatar) {
                c2242541CjBLIZ.LIZIZ(holder, user, "", "click_head");
                return;
            }
            if (id == R.id.seb) {
                c2242541CjBLIZ.LIZIZ(holder, user, "", "click_name");
                return;
            }
            if (id != R.id.sef && id != R.id.sev) {
                if (id != R.id._25h_res_0x7f0abd02) {
                    return;
                }
                c2242541CjBLIZ.LIZJ(holder);
                return;
            }
            c2242541CjBLIZ.LIZ(view, holder);
        }

        @Override // X.InterfaceC2242861Cjh
        public final void LIZ(BaseNotice baseNotice, C2242671CjO holder, boolean z) throws Resources.NotFoundException {
            String strLIZ;
            boolean z2;
            Video video;
            List<ImageInfo> imageInfos;
            ImageInfo imageInfo;
            boolean z3;
            AwemeStatus status;
            Intrinsics.checkNotNullParameter(holder, "holder");
            User user = holder.K.getUser();
            if (user != null) {
                UrlModel avatarThumb = user.avatar168x168;
                if (avatarThumb == null) {
                    avatarThumb = user.getAvatarThumb();
                }
                holder.f4662m.setUserData(new UserVerify(avatarThumb, user.getCustomVerify(), user.getEnterpriseVerifyReason(), Integer.valueOf(user.getVerificationType()), user.getWeiboVerify(), user.getAccountCertInfoStruct()));
                AvatarImageWithVerify mAiHead = holder.f4662m;
                Intrinsics.checkNotNullExpressionValue(mAiHead, "mAiHead");
                ViewExtensionsKt.LJIIIIZZ(mAiHead);
                NotificationColorRingUtil.LIZIZ(holder.y2, user);
            }
            if (holder.K.getAweme() != null) {
                Aweme aweme = holder.K.getAweme();
                if (aweme != null && (status = aweme.getStatus()) != null && status.isDelete()) {
                    holder.V = true;
                    FrescoHelper.bindDrawableResource(holder.f4663t, C2242891Cjk.LIZ());
                } else {
                    holder.V = false;
                    if (aweme != null) {
                        if (aweme.getAwemeType() == 2) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        UrlModel originCover = null;
                        if (z2) {
                            if (!CollectionUtils.isEmpty(aweme.getImageInfos()) && (imageInfos = aweme.getImageInfos()) != null && imageInfos.get(0) != null) {
                                RemoteImageView remoteImageView = holder.f4663t;
                                List<ImageInfo> imageInfos2 = aweme.getImageInfos();
                                if (imageInfos2 != null && (imageInfo = imageInfos2.get(0)) != null) {
                                    originCover = imageInfo.getLabelThumb();
                                }
                                FrescoHelper.LJIIJJI(originCover, remoteImageView);
                            }
                        } else if (aweme != null && (video = aweme.getVideo()) != null && video.getOriginCover() != null) {
                            RemoteImageView remoteImageView2 = holder.f4663t;
                            Video video2 = aweme.getVideo();
                            if (video2 != null) {
                                originCover = video2.getOriginCover();
                            }
                            FrescoHelper.LJIIJJI(originCover, remoteImageView2);
                        }
                    }
                }
                if (!holder.V && holder.K.LIZJ() != null && !ViewOnClickListenerC2242151CiY.D2(holder.K.getAweme(), holder.Q)) {
                    z3 = false;
                } else {
                    z3 = true;
                }
                holder.T2(z3);
            }
            if (holder.K.LIZJ() == null || ViewOnClickListenerC2242151CiY.D2(holder.K.getAweme(), holder.Q)) {
                FrescoHelper.bindDrawableResource(holder.f4663t, C2242891Cjk.LIZ());
            }
            holder.W2(holder.K.getUser());
            holder.A.setVisibility(0);
            if (TextUtils.isEmpty(holder.K.LIZ())) {
                strLIZ = holder.k.getResources().getString(R.string.__res_0x7f11330b);
            } else {
                strLIZ = holder.K.LIZ();
            }
            holder.V2(strLIZ, C207520162h.LJ(baseNotice.getCreateTime() * 1000, holder.k), holder.A, null, null, false);
            holder.f4663t.setVisibility(0);
            holder.z.setVisibility(8);
            EmojiViewHelper.checkEmoji(holder.A);
            holder.M.LJIL(holder.K.getRelationLabel());
            holder.C2.LIZLLL(holder.K.getLabelText());
            holder.C2.LIZJ(user);
            if (ViewOnClickListenerC2242151CiY.C2(holder.K.getLabelType()) && user != null) {
                holder.N2(user);
                if (user.getFollowStatus() == 1 || user.getFollowStatus() == 2) {
                    holder.J2();
                }
            }
            int adapterPosition = holder.getAdapterPosition();
            C19853212fH c19853212fH = NoticeMobParams.Companion;
            INoticeMobParams iNoticeMobParams = holder.H2;
            c19853212fH.getClass();
            holder.u2(adapterPosition, z, "forward_only", false, C19853212fH.LIZ(iNoticeMobParams).setActionType("show").setAccountType(UGCMonitor.EVENT_COMMENT), false);
        }
    }, new InterfaceC2242861Cjh() { // from class: X.1CjM
        @Override // X.InterfaceC2242861Cjh
        public final boolean LIZIZ(BaseNotice baseNotice) {
            if (baseNotice != null && baseNotice.getCommentNotice() != null && !C2240661Cg9.LJ(baseNotice)) {
                return true;
            }
            return false;
        }

        public static String LIZLLL(BaseNotice baseNotice) {
            String authorUid;
            Aweme aweme;
            if (baseNotice == null) {
                return "0";
            }
            String curUserId = AccountProxyService.userService().getCurUserId();
            CommentNotice commentNotice = baseNotice.getCommentNotice();
            if (commentNotice != null && (aweme = commentNotice.getAweme()) != null) {
                authorUid = aweme.getAuthorUid();
            } else {
                authorUid = null;
            }
            if (!Intrinsics.areEqual(curUserId, authorUid)) {
                return "0";
            }
            return ProfileManager.VERSION;
        }

        /* JADX WARN: Removed duplicated region for block: B:48:0x00f6  */
        @Override // X.InterfaceC2242861Cjh
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final void LIZJ(android.view.View r15, X.C2242671CjO r16) {
            /*
                Method dump skipped, instructions count: 255
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: X.C2242651CjM.LIZJ(android.view.View, X.1CjO):void");
        }

        /* JADX WARN: Removed duplicated region for block: B:210:0x056d  */
        @Override // X.InterfaceC2242861Cjh
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final void LIZ(com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice r29, final X.C2242671CjO r30, boolean r31) {
            /*
                Method dump skipped, instructions count: 1392
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: X.C2242651CjM.LIZ(com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice, X.1CjO, boolean):void");
        }
    }, new InterfaceC2242861Cjh() { // from class: X.1CjS
        @Override // X.InterfaceC2242861Cjh
        public final boolean LIZIZ(BaseNotice baseNotice) {
            if (baseNotice != null && baseNotice.getCommentNotice() != null && C2240661Cg9.LJ(baseNotice)) {
                return true;
            }
            return false;
        }

        @Override // X.InterfaceC2242861Cjh
        public final void LIZJ(View view, C2242671CjO holder) {
            boolean z;
            Intrinsics.checkNotNullParameter(view, "view");
            Intrinsics.checkNotNullParameter(holder, "holder");
            if (holder.E == null) {
                return;
            }
            int adapterPosition = holder.getAdapterPosition();
            if (holder.L.getVisibility() == 8) {
                z = true;
            } else {
                z = false;
            }
            String strM2 = holder.M2();
            C19853212fH c19853212fH = NoticeMobParams.Companion;
            INoticeMobParams iNoticeMobParams = holder.H2;
            c19853212fH.getClass();
            holder.u2(adapterPosition, z, strM2, false, C19853212fH.LIZ(iNoticeMobParams).setActionType("click").setAccountType(holder.G2), false);
            Map<NoticeDelegateActionTransmitType, C2242541CjB> map = C2242551CjC.LIZ;
            C2242541CjB c2242541CjBLIZ = C2242551CjC.LIZ(NoticeDelegateActionTransmitType.MERGECOMMENT);
            int id = view.getId();
            if (id == R.id.sev) {
                c2242541CjBLIZ.LIZ(view, holder);
                return;
            }
            User user = null;
            if (id == R.id.seb) {
                List<User> users = holder.E.getUsers();
                if (!CollectionUtils.isEmpty(users)) {
                    if (users != null) {
                        user = (User) CollectionsKt___CollectionsKt.firstOrNull((List) users);
                    }
                    c2242541CjBLIZ.LIZIZ(holder, user, "", "click_name");
                    return;
                }
                holder.L2();
                return;
            }
            if (id == R.id.iv_avatar) {
                List<User> users2 = holder.E.getUsers();
                if (!CollectionUtils.isEmpty(users2) && users2 != null && users2.size() == 1) {
                    c2242541CjBLIZ.LIZIZ(holder, (User) CollectionsKt___CollectionsKt.firstOrNull((List) users2), "", "click_head");
                    return;
                } else {
                    holder.L2();
                    return;
                }
            }
            holder.L2();
        }

        @Override // X.InterfaceC2242861Cjh
        public final void LIZ(BaseNotice baseNotice, C2242671CjO holder, boolean z) throws Resources.NotFoundException {
            CommentNotice commentNotice;
            String content;
            Intrinsics.checkNotNullParameter(holder, "holder");
            holder.G2 = C2241731Chs.LJI(baseNotice);
            if (holder.Q != null && (commentNotice = holder.E) != null) {
                if (commentNotice.getAweme() == null && holder.E.getCommentType() != 33) {
                    return;
                }
                holder.M.setVisibility(8);
                holder.A.setVisibility(0);
                holder.z.setVisibility(8);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(holder.w, holder);
                holder.H2();
                List<User> users = holder.E.getUsers();
                if (users != null && !users.isEmpty()) {
                    holder.W2(users.get(0));
                    holder.U2(R.drawable.__res_0x7f080943);
                    if (users.size() >= 2) {
                        holder.R2(users);
                    } else {
                        User user = users.get(0);
                        UrlModel avatarThumb = user.avatar168x168;
                        if (avatarThumb == null) {
                            avatarThumb = user.getAvatarThumb();
                        }
                        holder.f4662m.setUserData(new UserVerify(avatarThumb, user.getCustomVerify(), user.getEnterpriseVerifyReason(), Integer.valueOf(user.getVerificationType()), user.getWeiboVerify(), user.getAccountCertInfoStruct()));
                        holder.f4662m.setUserContentDescription(user);
                        AvatarImageWithVerify mAiHead = holder.f4662m;
                        Intrinsics.checkNotNullExpressionValue(mAiHead, "mAiHead");
                        ViewExtensionsKt.LJIIIIZZ(mAiHead);
                        NotificationColorRingUtil.LIZIZ(holder.y2, user);
                    }
                } else {
                    AvatarImageView mGeneralAvatarIcon = holder.o;
                    Intrinsics.checkNotNullExpressionValue(mGeneralAvatarIcon, "mGeneralAvatarIcon");
                    ViewExtensionsKt.LJIIIIZZ(mGeneralAvatarIcon);
                    holder.o.setImageResource(R.drawable.__res_0x7f08093e);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(holder.o, holder);
                }
                if (TextUtils.isEmpty(holder.E.getContent())) {
                    content = holder.k.getResources().getString(R.string.__res_0x7f110b63, String.valueOf(holder.E.getMergeCount()));
                } else {
                    content = holder.E.getContent();
                }
                holder.V2(content, C207520162h.LJ(holder.Q.getCreateTime() * 1000, holder.k), holder.A, null, null, false);
                if (holder.E.getCommentType() == 33) {
                    List<C2242211Cie> labelList = holder.E.getLabelList();
                    if (labelList != null) {
                        holder.P = holder.j2(labelList, holder.N, holder.M, holder.f4659O);
                    }
                } else {
                    holder.C2.LIZLLL(holder.E.getLabelText());
                }
                int adapterPosition = holder.getAdapterPosition();
                String strM2 = holder.M2();
                C19853212fH c19853212fH = NoticeMobParams.Companion;
                INoticeMobParams iNoticeMobParams = holder.H2;
                c19853212fH.getClass();
                holder.u2(adapterPosition, z, strM2, false, C19853212fH.LIZ(iNoticeMobParams).setActionType("show").setAccountType(holder.G2), false);
            }
        }
    }, new InterfaceC2242861Cjh() { // from class: X.1CjQ
        @Override // X.InterfaceC2242861Cjh
        public final boolean LIZIZ(BaseNotice baseNotice) {
            if (baseNotice != null && baseNotice.visitorNoticeStruct != null) {
                return true;
            }
            return false;
        }

        public static User LIZLLL(C2240861CgT c2240861CgT) {
            List<User> listLIZLLL;
            List<User> listLIZLLL2;
            if (c2240861CgT == null || (listLIZLLL = c2240861CgT.LIZLLL()) == null || !(!listLIZLLL.isEmpty()) || c2240861CgT == null || (listLIZLLL2 = c2240861CgT.LIZLLL()) == null) {
                return null;
            }
            return (User) CollectionsKt___CollectionsKt.firstOrNull((List) listLIZLLL2);
        }

        @Override // X.InterfaceC2242861Cjh
        public final void LIZJ(View view, C2242671CjO holder) {
            boolean z;
            User user;
            String strLIZ;
            String strLIZ2;
            Intrinsics.checkNotNullParameter(view, "view");
            Intrinsics.checkNotNullParameter(holder, "holder");
            int adapterPosition = holder.getAdapterPosition();
            if (holder.L.getVisibility() == 8) {
                z = true;
            } else {
                z = false;
            }
            C19853212fH c19853212fH = NoticeMobParams.Companion;
            INoticeMobParams iNoticeMobParams = holder.H2;
            c19853212fH.getClass();
            holder.u2(adapterPosition, z, "", false, C19853212fH.LIZ(iNoticeMobParams).setActionType("click").setAccountType(holder.G2), false);
            if (holder.I == null) {
                return;
            }
            Map<NoticeDelegateActionTransmitType, C2242541CjB> map = C2242551CjC.LIZ;
            C2242541CjB c2242541CjBLIZ = C2242551CjC.LIZ(NoticeDelegateActionTransmitType.DEFAULT);
            int id = view.getId();
            String str = "";
            if (id != R.id.sef && id != R.id.sd6 && id != R.id.seb && id != R.id.iv_avatar && id != R.id.sd3 && id != R.id.ste) {
                if (id == R.id.u_o_res_0x7f0a8bbf) {
                    LightInteractionType lightInteractionType = LightInteractionType.LIGHT;
                    User userLIZLLL = LIZLLL(holder.I);
                    String strLIZ3 = holder.I.LIZ();
                    if (strLIZ3 == null) {
                        strLIZ3 = "";
                    }
                    c2242541CjBLIZ.LIZLLL(holder, lightInteractionType, userLIZLLL, "normal_notice_like", strLIZ3);
                } else if (id == R.id.vab) {
                    LightInteractionType lightInteractionType2 = LightInteractionType.REPLY;
                    User userLIZLLL2 = LIZLLL(holder.I);
                    String strLIZ4 = holder.I.LIZ();
                    if (strLIZ4 == null) {
                        strLIZ4 = "";
                    }
                    c2242541CjBLIZ.LIZLLL(holder, lightInteractionType2, userLIZLLL2, "normal_notice_like", strLIZ4);
                }
            } else {
                List<User> listLIZLLL = holder.I.LIZLLL();
                if (!CollectionUtils.isEmpty(listLIZLLL)) {
                    if (listLIZLLL != null) {
                        user = listLIZLLL.get(0);
                    } else {
                        user = null;
                    }
                    if (id == R.id.seb) {
                        if (user != null) {
                            holder.m2(holder.k, user, null);
                            return;
                        }
                    } else if (id == R.id.iv_avatar && listLIZLLL != null && listLIZLLL.size() == 1 && user != null) {
                        holder.m2(holder.k, user, null);
                        return;
                    }
                }
                if (holder.I != null) {
                    FragmentActivity mActivity = holder.k;
                    Intrinsics.checkNotNullExpressionValue(mActivity, "mActivity");
                    C19512111Fk c19512111Fk = C19512111Fk.LIZIZ;
                    if (c19512111Fk.profileVisitorSwitchAutoOff(AccountProxyService.userService().getCurUser())) {
                        DmtToast.makeNeutralToast(mActivity, mActivity.getString(R.string.__res_0x7f110b8d)).show();
                        return;
                    }
                    if (!c19512111Fk.showProfileVisitorSwitch(AccountProxyService.userService().getCurUser(), false)) {
                        ProfileVisitorTextSetting.LIZ.getClass();
                        String experimentCloseToast = ProfileVisitorTextSetting.LIZ().getExperimentCloseToast();
                        if (experimentCloseToast == null && (experimentCloseToast = ProfileVisitorTextSetting.LIZIZ.getExperimentCloseToast()) == null) {
                            experimentCloseToast = "";
                        }
                        DmtToast.makeNeutralToast(mActivity, experimentCloseToast).show();
                        return;
                    }
                    Bundle bundle = new Bundle();
                    bundle.putString("enter_from", "message");
                    bundle.putString("refer", "message");
                    bundle.putString("enter_method", "click");
                    if (!C194969119o.LIZIZ.LIZLLL(bundle)) {
                        SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(mActivity, "aweme://familiar/profilevisitor");
                        smartRouteBuildRoute.withParam(bundle);
                        smartRouteBuildRoute.open();
                    }
                }
                holder.A2(true);
            }
            if (holder.H3 > 0) {
                User userLIZLLL3 = LIZLLL(holder.I);
                C2240861CgT c2240861CgT = holder.I;
                int id2 = view.getId();
                if ((id2 == R.id.om8 && view.getTag() == "light_interaction_tag") || (id2 == R.id.orh && view.getTag() == "light_interaction_tag")) {
                    LightInteractionType lightInteractionType3 = LightInteractionType.LIGHT;
                    if (c2240861CgT != null && (strLIZ2 = c2240861CgT.LIZ()) != null) {
                        str = strLIZ2;
                    }
                    c2242541CjBLIZ.LIZLLL(holder, lightInteractionType3, userLIZLLL3, "normal_notice_like", str);
                    return;
                }
                if (id2 == R.id.om8) {
                    if (view.getTag() != "chat_tag") {
                        return;
                    }
                } else if (id2 != R.id.orh || view.getTag() != "chat_tag") {
                    return;
                }
                LightInteractionType lightInteractionType4 = LightInteractionType.REPLY;
                if (c2240861CgT != null && (strLIZ = c2240861CgT.LIZ()) != null) {
                    str = strLIZ;
                }
                c2242541CjBLIZ.LIZLLL(holder, lightInteractionType4, userLIZLLL3, "normal_notice_like", str);
            }
        }

        /* JADX WARN: Removed duplicated region for block: B:74:0x01d6  */
        /* JADX WARN: Removed duplicated region for block: B:76:0x020c  */
        /* JADX WARN: Removed duplicated region for block: B:77:0x0214  */
        @Override // X.InterfaceC2242861Cjh
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final void LIZ(com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice r19, X.C2242671CjO r20, boolean r21) {
            /*
                Method dump skipped, instructions count: 542
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: X.C2242691CjQ.LIZ(com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice, X.1CjO, boolean):void");
        }
    });

    public static InterfaceC2242861Cjh LIZ(BaseNotice baseNotice) {
        Object next;
        Iterator<T> it = LIZ.iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (((InterfaceC2242861Cjh) next).LIZIZ(baseNotice)) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        return (InterfaceC2242861Cjh) next;
    }
}
