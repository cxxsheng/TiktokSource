package X;

import android.content.Context;
import android.text.TextUtils;
import android.text.method.LinkMovementMethod;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.comment.DetailTailServiceImpl;
import com.ss.android.ugc.aweme.comment.IDetailTailService;
import com.ss.android.ugc.aweme.comment.constants.CommentColorMode;
import com.ss.android.ugc.aweme.comment.model.CommentImageStruct;
import com.ss.android.ugc.aweme.emoji.model.Emoji;
import com.ss.android.ugc.aweme.familiar.service.BrandService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.notice.api.utils.NoticeAbTestManager;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.socialnotice.bean.AtMe;
import com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice;
import com.ss.android.ugc.aweme.socialnotice.utils.emoji.NoticeEmojiImageController;
import java.util.ArrayList;
import java.util.List;
import kotlin.Pair;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1CjK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2242631CjK {
    public final List<InterfaceC2242851Cjg> LIZ = CollectionsKt__CollectionsKt.mutableListOf(new InterfaceC2242851Cjg() { // from class: X.1CjG
        @Override // X.InterfaceC2242851Cjg
        public final boolean LIZIZ(BaseNotice baseNotice) {
            AtMe atMe;
            if (baseNotice.getAtMe() == null) {
                return false;
            }
            AtMe atMe2 = baseNotice.getAtMe();
            if ((atMe2 == null || atMe2.getSubType() != 1) && ((atMe = baseNotice.getAtMe()) == null || atMe.getSubType() != 6)) {
                return false;
            }
            return true;
        }

        @Override // X.InterfaceC2242851Cjg
        public final String LIZ(C2242671CjO holder, BaseNotice baseNotice, boolean z, User user) {
            Integer numValueOf;
            String string;
            Intrinsics.checkNotNullParameter(holder, "holder");
            String content = holder.D.getContent();
            AtMe atMe = baseNotice.getAtMe();
            Aweme aweme = null;
            if (atMe != null) {
                numValueOf = Integer.valueOf(atMe.getSubType());
            } else {
                numValueOf = null;
            }
            if (holder.V) {
                holder.z.setVisibility(8);
                return content;
            }
            if (!TextUtils.isEmpty(content)) {
                holder.z.setVisibility(0);
                StringBuilder sb = StringBuilderCache.get();
                sb.append(holder.k.getString(R.string.__res_0x7f11444a));
                sb.append(' ');
                sb.append(content);
                String strRelease = StringBuilderCache.release(sb);
                Boolean boolValueOf = holder.i;
                if (boolValueOf == null) {
                    boolValueOf = Boolean.valueOf(z);
                }
                holder.S2(Intrinsics.areEqual(boolValueOf, Boolean.TRUE), user, "at", holder.p1);
                C20280414Gx.LIZJ(holder.z, holder.D.getComment(), strRelease);
                return strRelease;
            }
            holder.z.setVisibility(0);
            if (numValueOf != null && numValueOf.intValue() == 1) {
                if (holder.D.getVsNoticeDetail() != null) {
                    string = holder.k.getString(R.string.__res_0x7f113eea);
                } else {
                    AtMe atMe2 = baseNotice.getAtMe();
                    if (atMe2 != null) {
                        aweme = atMe2.getAweme();
                    }
                    if (C21629519e6.LJJJZ(aweme)) {
                        string = BrandService.INSTANCE.getString(R.string.__res_0x7f114b43);
                    } else {
                        string = holder.k.getString(R.string.__res_0x7f114449);
                    }
                }
            } else {
                string = holder.k.getString(R.string.__res_0x7f114447);
            }
            Boolean boolValueOf2 = holder.i;
            if (boolValueOf2 == null) {
                boolValueOf2 = Boolean.valueOf(z);
            }
            holder.S2(Intrinsics.areEqual(boolValueOf2, Boolean.TRUE), user, "at", holder.p1);
            return string;
        }
    }, new InterfaceC2242851Cjg() { // from class: X.1CjL
        @Override // X.InterfaceC2242851Cjg
        public final boolean LIZIZ(BaseNotice baseNotice) {
            AtMe atMe;
            if (baseNotice.getAtMe() == null) {
                return false;
            }
            AtMe atMe2 = baseNotice.getAtMe();
            if ((atMe2 == null || atMe2.getSubType() != 2) && ((atMe = baseNotice.getAtMe()) == null || atMe.getSubType() != 5)) {
                return false;
            }
            return true;
        }

        @Override // X.InterfaceC2242851Cjg
        public final String LIZ(C2242671CjO holder, BaseNotice baseNotice, boolean z, User user) {
            String strRelease;
            int length;
            int length2;
            Emoji emoji;
            boolean z2;
            Intrinsics.checkNotNullParameter(holder, "holder");
            String content = holder.D.getContent();
            if (holder.D.getCommentStatus() == 0) {
                holder.W = true;
                holder.z.setVisibility(8);
                holder.z.setImportantForAccessibility(2);
                return content;
            }
            if (holder.D.getShowCommentInvisible()) {
                holder.f4660X = true;
                holder.z.setVisibility(8);
                holder.z.setImportantForAccessibility(2);
                return content;
            }
            holder.W = false;
            ArrayList arrayList = new ArrayList();
            String strLIZ = C2242321Cip.LIZ(holder.D);
            if (!TextUtils.isEmpty(strLIZ)) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(content);
                sb.append(strLIZ);
                content = StringBuilderCache.release(sb);
                if (content != null) {
                    length = content.length();
                } else {
                    length = 0;
                }
                if (strLIZ != null) {
                    length2 = strLIZ.length();
                } else {
                    length2 = 0;
                }
                int i = length - length2;
                C1066820dl7 c1066820dl7 = NoticeEmojiImageController.LJIIJ;
                AtMe atMe = holder.D;
                List<CommentImageStruct> imageList = null;
                if (atMe != null) {
                    emoji = atMe.getEmoji();
                } else {
                    emoji = null;
                }
                AtMe atMe2 = holder.D;
                if (atMe2 != null) {
                    imageList = atMe2.getImageList();
                }
                c1066820dl7.getClass();
                Pair pairLIZIZ = C1066820dl7.LIZIZ(emoji, imageList);
                Emoji emoji2 = (Emoji) pairLIZIZ.getFirst();
                List list = (List) pairLIZIZ.getSecond();
                IDetailTailService iDetailTailServiceLIZJ = DetailTailServiceImpl.LIZJ();
                Context context = holder.z.getContext();
                boolean zLIZJ = C2242321Cip.LIZJ(holder.D);
                CommentColorMode commentColorMode = CommentColorMode.MODE_LIGHT_OR_DARK;
                C1071070dry c1071070dry = new C1071070dry();
                c1071070dry.LIZ = C0G9R.LIZ();
                c1071070dry.LIZJ = R.drawable.__res_0x7f080858;
                AtMe atMe3 = holder.D;
                if (atMe3 != null && atMe3.getCommentAudioStruct() != null) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                c1071070dry.LIZLLL = Boolean.valueOf(z2);
                arrayList.addAll(iDetailTailServiceLIZJ.LIZ(new C1071060drx(context, emoji2, list, zLIZJ, false, i, length, "message", commentColorMode, c1071070dry, false, (Function0) null, 7184)));
            }
            holder.z.setVisibility(0);
            if (content != null && content.length() == 0) {
                strRelease = holder.k.getString(R.string.__res_0x7f114445);
            } else {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(holder.k.getString(R.string.__res_0x7f11444a));
                sb2.append(' ');
                sb2.append(content);
                strRelease = StringBuilderCache.release(sb2);
            }
            C20280414Gx.LIZJ(holder.z, holder.D.getComment(), strRelease);
            holder.z.LJJIFFI(arrayList, new C861070XjS(NoticeAbTestManager.LIZ.isChallengeToHashTag()));
            holder.z.setMovementMethod(LinkMovementMethod.getInstance());
            if (arrayList.isEmpty()) {
                holder.z.setImportantForAccessibility(2);
            } else {
                holder.z.setImportantForAccessibility(1);
            }
            Boolean boolValueOf = holder.i;
            if (boolValueOf == null) {
                boolValueOf = Boolean.valueOf(z);
            }
            holder.S2(Intrinsics.areEqual(boolValueOf, Boolean.TRUE), user, "at", holder.p1);
            return strRelease;
        }
    }, new InterfaceC2242851Cjg() { // from class: X.1CjH
        @Override // X.InterfaceC2242851Cjg
        public final boolean LIZIZ(BaseNotice baseNotice) {
            AtMe atMe;
            if (baseNotice.getAtMe() == null) {
                return false;
            }
            AtMe atMe2 = baseNotice.getAtMe();
            if ((atMe2 == null || atMe2.getSubType() != 7) && ((atMe = baseNotice.getAtMe()) == null || atMe.getSubType() != 8)) {
                return false;
            }
            return true;
        }

        @Override // X.InterfaceC2242851Cjg
        public final String LIZ(C2242671CjO holder, BaseNotice baseNotice, boolean z, User user) {
            Intrinsics.checkNotNullParameter(holder, "holder");
            holder.D.getContent();
            String title = holder.D.getTitle();
            holder.z.setVisibility(8);
            Boolean boolValueOf = holder.i;
            if (boolValueOf == null) {
                boolValueOf = Boolean.valueOf(z);
            }
            holder.S2(Intrinsics.areEqual(boolValueOf, Boolean.TRUE), user, "at", holder.p1);
            return title;
        }
    }, new InterfaceC2242851Cjg() { // from class: X.1CjI
        @Override // X.InterfaceC2242851Cjg
        public final boolean LIZIZ(BaseNotice baseNotice) {
            AtMe atMe;
            if (baseNotice.getAtMe() == null || (atMe = baseNotice.getAtMe()) == null || atMe.getSubType() != 10) {
                return false;
            }
            return true;
        }

        @Override // X.InterfaceC2242851Cjg
        public final String LIZ(C2242671CjO holder, BaseNotice baseNotice, boolean z, User user) {
            Intrinsics.checkNotNullParameter(holder, "holder");
            String content = holder.D.getContent();
            if (!holder.V && !TextUtils.isEmpty(content)) {
                holder.z.setVisibility(0);
                holder.z.setText(content);
            } else {
                holder.z.setVisibility(8);
            }
            Boolean boolValueOf = holder.i;
            if (boolValueOf == null) {
                boolValueOf = Boolean.valueOf(z);
            }
            holder.S2(Intrinsics.areEqual(boolValueOf, Boolean.TRUE), user, "at", holder.p1);
            return content;
        }
    }, new InterfaceC2242851Cjg() { // from class: X.1CjJ
        @Override // X.InterfaceC2242851Cjg
        public final boolean LIZIZ(BaseNotice baseNotice) {
            if (baseNotice.getAtMe() != null) {
                return true;
            }
            return false;
        }

        @Override // X.InterfaceC2242851Cjg
        public final String LIZ(C2242671CjO holder, BaseNotice baseNotice, boolean z, User user) {
            Intrinsics.checkNotNullParameter(holder, "holder");
            String content = holder.D.getContent();
            if (!holder.V && !TextUtils.isEmpty(content)) {
                holder.z.setVisibility(0);
                holder.z.setText(content);
            } else {
                holder.z.setVisibility(8);
            }
            Boolean boolValueOf = holder.i;
            if (boolValueOf == null) {
                boolValueOf = Boolean.valueOf(z);
            }
            holder.S2(Intrinsics.areEqual(boolValueOf, Boolean.TRUE), user, "at", holder.p1);
            return content;
        }
    });
}
