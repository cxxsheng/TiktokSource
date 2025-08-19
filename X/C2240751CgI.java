package X;

import android.content.Context;
import android.text.TextUtils;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice;
import com.ss.android.ugc.aweme.socialnotice.bean.DiggNotice;
import com.ss.android.ugc.aweme.socialnotice.bean.InteractiveTitleStruct;
import com.ss.android.ugc.aweme.socialnotice.bean.VoteNotice;
import com.ss.android.ugc.aweme.socialnotice.utils.DiggTextEnum;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1CgI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2240751CgI {
    public final List<AbstractC205141158u> LIZ = CollectionsKt__CollectionsKt.mutableListOf(new AbstractC205141158u() { // from class: X.159Z
        @Override // X.AbstractC205141158u
        public final boolean LIZIZ(BaseNotice notice) {
            Intrinsics.checkNotNullParameter(notice, "notice");
            if (notice.getFollowNotice() != null) {
                return true;
            }
            return false;
        }

        /* JADX WARN: Removed duplicated region for block: B:24:0x00fe  */
        /* JADX WARN: Removed duplicated region for block: B:34:0x0138  */
        @Override // X.AbstractC205141158u
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final X.AnonymousClass1594 LIZ(android.content.Context r13, com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice r14, int r15) {
            /*
                Method dump skipped, instructions count: 315
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: X.C159Z.LIZ(android.content.Context, com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice, int):X.1594");
        }
    }, new AbstractC205141158u() { // from class: X.1CgF
        @Override // X.AbstractC205141158u
        public final boolean LIZIZ(BaseNotice notice) {
            Intrinsics.checkNotNullParameter(notice, "notice");
            if (notice.getDiggNotice() != null) {
                return true;
            }
            return false;
        }

        @Override // X.AbstractC205141158u
        public final AnonymousClass1594 LIZ(Context context, BaseNotice notice, int i) {
            User user;
            String string;
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(notice, "notice");
            StringBuilder sb = new StringBuilder();
            DiggNotice diggNotice = notice.getDiggNotice();
            if (diggNotice != null) {
                List<User> users = diggNotice.getUsers();
                if (users != null) {
                    user = (User) CollectionsKt___CollectionsKt.firstOrNull((List) users);
                } else {
                    user = null;
                }
                int mergeCount = diggNotice.getMergeCount();
                C375980Eht.LIZ(user, sb, i);
                String strLIZIZ = "";
                for (DiggTextEnum diggTextEnum : DiggTextEnum.values()) {
                    if (diggTextEnum.getType() == diggNotice.getDiggType()) {
                        strLIZIZ = diggTextEnum.getSessionDesc(mergeCount, diggNotice);
                    }
                }
                if (strLIZIZ.length() == 0) {
                    if (mergeCount == 1) {
                        if (!TextUtils.isEmpty(diggNotice.getTitle())) {
                            string = diggNotice.getTitle();
                        } else {
                            string = context.getString(R.string.__res_0x7f1143b6);
                        }
                        strLIZIZ = C2240811CgO.LIZIZ(diggNotice.getAweme(), string);
                    } else {
                        strLIZIZ = C2240811CgO.LIZIZ(diggNotice.getAweme(), context.getString(R.string.__res_0x7f1143a9, Integer.valueOf(mergeCount)));
                    }
                }
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(' ');
                sb2.append(strLIZIZ);
                sb.append(StringBuilderCache.release(sb2));
            }
            String string2 = sb.toString();
            Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
            return new AnonymousClass1594(string2);
        }
    }, new AbstractC205141158u() { // from class: X.1CgJ
        @Override // X.AbstractC205141158u
        public final boolean LIZIZ(BaseNotice notice) {
            Intrinsics.checkNotNullParameter(notice, "notice");
            if (notice.getViewNotice() != null) {
                return true;
            }
            return false;
        }

        /* JADX WARN: Removed duplicated region for block: B:14:0x003a  */
        @Override // X.AbstractC205141158u
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final X.AnonymousClass1594 LIZ(android.content.Context r7, com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice r8, int r9) {
            /*
                r6 = this;
                java.lang.String r0 = "context"
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
                java.lang.String r0 = "notice"
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
                java.lang.StringBuilder r3 = new java.lang.StringBuilder
                r3.<init>()
                com.ss.android.ugc.aweme.socialnotice.bean.ViewNoticeStruct r5 = r8.getViewNotice()
                if (r5 == 0) goto L5f
                java.util.List r0 = r5.getUsers()
                if (r0 == 0) goto L8c
                java.lang.Object r0 = kotlin.collections.CollectionsKt.firstOrNull(r0)
                com.ss.android.ugc.aweme.profile.model.User r0 = (com.ss.android.ugc.aweme.profile.model.User) r0
            L21:
                int r4 = r5.getMergeCount()
                X.C375980Eht.LIZ(r0, r3, r9)
                java.util.List r0 = r5.getUsers()
                r2 = 0
                if (r0 == 0) goto L8a
                int r1 = r0.size()
            L33:
                r0 = 1
                if (r4 == r0) goto L3a
                if (r1 != r0) goto L6e
                if (r4 != 0) goto L7a
            L3a:
                r0 = 2131843026(0x7f1157d2, float:1.9319405E38)
                java.lang.String r1 = r7.getString(r0)
            L41:
                kotlin.jvm.internal.Intrinsics.checkNotNull(r1)
                com.ss.android.ugc.aweme.feed.model.Aweme r0 = r5.getAweme()
                java.lang.String r2 = X.C2240811CgO.LIZIZ(r0, r1)
                java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
                r0 = 32
                r1.append(r0)
                r1.append(r2)
                java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
                r3.append(r0)
            L5f:
                X.1594 r2 = new X.1594
                java.lang.String r1 = r3.toString()
                java.lang.String r0 = "toString(...)"
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
                r2.<init>(r1)
                return r2
            L6e:
                if (r1 <= r0) goto L7a
                if (r4 != 0) goto L7a
                r0 = 2131841174(0x7f115096, float:1.9315649E38)
                java.lang.String r1 = r7.getString(r0)
                goto L41
            L7a:
                java.lang.Object[] r1 = new java.lang.Object[r0]
                java.lang.Integer r0 = java.lang.Integer.valueOf(r4)
                r1[r2] = r0
                r0 = 2131823560(0x7f110bc8, float:1.9279923E38)
                java.lang.String r1 = r7.getString(r0, r1)
                goto L41
            L8a:
                r1 = 0
                goto L33
            L8c:
                r0 = 0
                goto L21
            */
            throw new UnsupportedOperationException("Method not decompiled: X.C2240761CgJ.LIZ(android.content.Context, com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice, int):X.1594");
        }
    }, new AbstractC205141158u() { // from class: X.1CgG
        @Override // X.AbstractC205141158u
        public final boolean LIZIZ(BaseNotice notice) {
            Intrinsics.checkNotNullParameter(notice, "notice");
            if (notice.getCommentNotice() != null) {
                return true;
            }
            return false;
        }

        /* JADX WARN: Removed duplicated region for block: B:12:0x0030  */
        /* JADX WARN: Removed duplicated region for block: B:25:0x0099  */
        @Override // X.AbstractC205141158u
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final X.AnonymousClass1594 LIZ(android.content.Context r7, com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice r8, int r9) {
            /*
                r6 = this;
                java.lang.String r0 = "context"
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
                java.lang.String r0 = "notice"
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
                java.lang.StringBuilder r2 = new java.lang.StringBuilder
                r2.<init>()
                com.ss.android.ugc.aweme.socialnotice.bean.CommentNotice r5 = r8.getCommentNotice()
                if (r5 == 0) goto L3d
                int r1 = r5.getCommentType()
                r0 = 22
                if (r1 == r0) goto Le8
                r0 = 23
                if (r1 == r0) goto Le8
                switch(r1) {
                    case 0: goto Lec;
                    case 1: goto Lec;
                    case 2: goto Le4;
                    case 3: goto Le0;
                    case 4: goto Le4;
                    case 5: goto Lec;
                    case 6: goto Le4;
                    case 7: goto Ldc;
                    case 8: goto Le4;
                    case 9: goto Ld8;
                    case 10: goto Ld4;
                    case 11: goto Lec;
                    case 12: goto Ld0;
                    case 13: goto Lcc;
                    case 14: goto Lec;
                    case 15: goto Ld0;
                    case 16: goto Lcc;
                    default: goto L24;
                }
            L24:
                java.lang.String r3 = r5.getTitle()
            L28:
                boolean r0 = X.C2240661Cg9.LJ(r8)
                r4 = 32
                if (r0 == 0) goto L99
                com.ss.android.ugc.aweme.socialnotice.bean.InteractiveTitleStruct r0 = r5.getHint()
                if (r0 != 0) goto L4c
                java.lang.String r0 = java.lang.String.valueOf(r3)
                r2.append(r0)
            L3d:
                X.1594 r3 = new X.1594
                java.lang.String r1 = r2.toString()
                java.lang.String r0 = "toString(...)"
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
                r3.<init>(r1)
                return r3
            L4c:
                com.ss.android.ugc.aweme.socialnotice.bean.InteractiveTitleStruct r3 = r5.getHint()
                if (r3 == 0) goto L3d
                java.lang.String r0 = r3.getBaseStr()
                boolean r0 = android.text.TextUtils.isEmpty(r0)
                if (r0 != 0) goto L3d
                java.util.List r0 = r3.getInteractiveTitleParamsList()
                if (r0 != 0) goto L81
                com.ss.android.ugc.aweme.profile.model.User r1 = r5.getUser()
                r0 = 8
                X.C375980Eht.LIZ(r1, r2, r0)
                java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
                r1.append(r4)
                java.lang.String r0 = r3.getBaseStr()
                r1.append(r0)
                java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
                r2.append(r0)
                goto L3d
            L81:
                java.lang.String r4 = r3.getBaseStr()
                java.util.List r3 = r3.getInteractiveTitleParamsList()
                r1 = 0
                r0 = 4
                kotlin.Triple r0 = X.C21323918Qg.LIZ(r4, r3, r1, r9, r0)
                java.lang.Object r0 = r0.getThird()
                java.lang.String r0 = (java.lang.String) r0
                r2.append(r0)
                goto L3d
            L99:
                int r1 = X.C2242311Cio.LJII(r8)
                r0 = 24
                if (r1 != r0) goto Lc7
                com.ss.android.ugc.aweme.feed.model.Aweme r0 = r5.getAweme()
                if (r0 == 0) goto Lad
                com.ss.android.ugc.aweme.profile.model.User r0 = r0.getAuthor()
                if (r0 != 0) goto Lb1
            Lad:
                com.ss.android.ugc.aweme.profile.model.User r0 = r5.getUser()
            Lb1:
                X.C375980Eht.LIZ(r0, r2, r9)
                java.lang.StringBuilder r0 = com.bytedance.memoryx.StringBuilderCache.get()
                r0.append(r4)
                r0.append(r3)
                java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r0)
                r2.append(r0)
                goto L3d
            Lc7:
                com.ss.android.ugc.aweme.profile.model.User r0 = r5.getUser()
                goto Lb1
            Lcc:
                r0 = 2131833660(0x7f11333c, float:1.9300408E38)
                goto Lef
            Ld0:
                r0 = 2131850751(0x7f1175ff, float:1.9335073E38)
                goto Lef
            Ld4:
                r0 = 2131850812(0x7f11763c, float:1.9335197E38)
                goto Lef
            Ld8:
                r0 = 2131850814(0x7f11763e, float:1.93352E38)
                goto Lef
            Ldc:
                r0 = 2131826369(0x7f1116c1, float:1.928562E38)
                goto Lef
            Le0:
                r0 = 2131836230(0x7f113d46, float:1.930562E38)
                goto Lef
            Le4:
                r0 = 2131836227(0x7f113d43, float:1.9305615E38)
                goto Lef
            Le8:
                r0 = 2131823389(0x7f110b1d, float:1.9279576E38)
                goto Lef
            Lec:
                r0 = 2131836233(0x7f113d49, float:1.9305627E38)
            Lef:
                com.ss.android.ugc.aweme.feed.model.Aweme r1 = r5.getAweme()
                java.lang.String r0 = r7.getString(r0)
                java.lang.String r3 = X.C2240811CgO.LIZIZ(r1, r0)
                goto L28
            */
            throw new UnsupportedOperationException("Method not decompiled: X.C2240731CgG.LIZ(android.content.Context, com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice, int):X.1594");
        }
    }, new AbstractC205141158u() { // from class: X.1CgL
        @Override // X.AbstractC205141158u
        public final boolean LIZIZ(BaseNotice notice) {
            Intrinsics.checkNotNullParameter(notice, "notice");
            if (notice.getForwardNotice() != null) {
                return true;
            }
            return false;
        }

        @Override // X.AbstractC205141158u
        public final AnonymousClass1594 LIZ(Context context, BaseNotice notice, int i) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(notice, "notice");
            StringBuilder sb = new StringBuilder();
            C2240871CgU forwardNotice = notice.getForwardNotice();
            if (forwardNotice != null) {
                C375980Eht.LIZ(forwardNotice.getUser(), sb, i);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(' ');
                sb2.append(AppContextManager.INSTANCE.getApplicationContext().getResources().getString(R.string.__res_0x7f11330b));
                sb.append(StringBuilderCache.release(sb2));
            }
            String string = sb.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            return new AnonymousClass1594(string);
        }
    }, new AbstractC205141158u() { // from class: X.1CgM
        @Override // X.AbstractC205141158u
        public final boolean LIZIZ(BaseNotice notice) {
            Intrinsics.checkNotNullParameter(notice, "notice");
            if (notice.getVoteNotice() != null) {
                return true;
            }
            return false;
        }

        @Override // X.AbstractC205141158u
        public final AnonymousClass1594 LIZ(Context context, BaseNotice notice, int i) {
            User user;
            String string;
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(notice, "notice");
            StringBuilder sb = new StringBuilder();
            VoteNotice voteNotice = notice.getVoteNotice();
            if (voteNotice != null) {
                List<User> listLJI = voteNotice.LJI();
                if (listLJI != null) {
                    user = (User) CollectionsKt___CollectionsKt.firstOrNull((List) listLJI);
                } else {
                    user = null;
                }
                if (voteNotice.getMergeCount() == 1 && !C410370FwG.LIZ(voteNotice.LJI())) {
                    string = context.getString(R.string.__res_0x7f11b7f7, voteNotice.LIZLLL());
                    Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                } else if (voteNotice.getMergeCount() > 1) {
                    string = context.getString(R.string.__res_0x7f11b7f6, Integer.valueOf(voteNotice.getMergeCount()));
                    Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                } else {
                    string = "";
                }
                C375980Eht.LIZ(user, sb, i);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(' ');
                sb2.append(string);
                sb.append(StringBuilderCache.release(sb2));
            }
            String string2 = sb.toString();
            Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
            return new AnonymousClass1594(string2);
        }
    }, new AbstractC205141158u() { // from class: X.1CgN
        @Override // X.AbstractC205141158u
        public final boolean LIZIZ(BaseNotice notice) {
            Intrinsics.checkNotNullParameter(notice, "notice");
            if (notice.getAtMe() != null) {
                return true;
            }
            return false;
        }

        /* JADX WARN: Removed duplicated region for block: B:35:0x012e  */
        @Override // X.AbstractC205141158u
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final X.AnonymousClass1594 LIZ(android.content.Context r7, com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice r8, int r9) {
            /*
                Method dump skipped, instructions count: 375
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: X.C2240801CgN.LIZ(android.content.Context, com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice, int):X.1594");
        }
    }, new AbstractC205141158u() { // from class: X.1CgK
        @Override // X.AbstractC205141158u
        public final boolean LIZIZ(BaseNotice notice) {
            Intrinsics.checkNotNullParameter(notice, "notice");
            if (notice.visitorNoticeStruct != null) {
                return true;
            }
            return false;
        }

        @Override // X.AbstractC205141158u
        public final AnonymousClass1594 LIZ(Context context, BaseNotice notice, int i) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(notice, "notice");
            StringBuilder sb = new StringBuilder();
            C2240861CgT c2240861CgT = notice.visitorNoticeStruct;
            if (c2240861CgT != null && C19512111Fk.LIZIZ.showProfileVisitorSwitch(AccountProxyService.userService().getCurUser(), false)) {
                if (c2240861CgT.LIZIZ() == null) {
                    sb.append(c2240861CgT.LIZ());
                } else {
                    InteractiveTitleStruct interactiveTitleStructLIZIZ = c2240861CgT.LIZIZ();
                    if (interactiveTitleStructLIZIZ != null && !TextUtils.isEmpty(interactiveTitleStructLIZIZ.getBaseStr())) {
                        if (interactiveTitleStructLIZIZ.getInteractiveTitleParamsList() == null) {
                            sb.append(String.valueOf(interactiveTitleStructLIZIZ.getBaseStr()));
                        } else {
                            sb.append((String) C21323918Qg.LIZ(interactiveTitleStructLIZIZ.getBaseStr(), interactiveTitleStructLIZIZ.getInteractiveTitleParamsList(), false, i, 4).getThird());
                        }
                    }
                }
            }
            String string = sb.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            return new AnonymousClass1594(string);
        }
    }, new AbstractC205141158u() { // from class: X.1CgH
        @Override // X.AbstractC205141158u
        public final boolean LIZIZ(BaseNotice notice) {
            Intrinsics.checkNotNullParameter(notice, "notice");
            if (notice.interactiveGeneralNoticeStruct != null) {
                return true;
            }
            return false;
        }

        @Override // X.AbstractC205141158u
        public final AnonymousClass1594 LIZ(Context context, BaseNotice notice, int i) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(notice, "notice");
            StringBuilder sb = new StringBuilder();
            C2242301Cin c2242301Cin = notice.interactiveGeneralNoticeStruct;
            if (c2242301Cin != null) {
                int type = notice.getType();
                String baseStr = null;
                if (type != 31) {
                    if (type != 41) {
                        if (type != 460) {
                            if (type != 527) {
                                InteractiveTitleStruct interactiveTitleStructLJJIJIIJI = c2242301Cin.LJJIJIIJI();
                                if (interactiveTitleStructLJJIJIIJI != null && !TextUtils.isEmpty(interactiveTitleStructLJJIJIIJI.getBaseStr())) {
                                    if (interactiveTitleStructLJJIJIIJI.getInteractiveTitleParamsList() == null) {
                                        sb.append(String.valueOf(interactiveTitleStructLJJIJIIJI.getBaseStr()));
                                    } else {
                                        sb.append((String) C21323918Qg.LIZ(interactiveTitleStructLJJIJIIJI.getBaseStr(), interactiveTitleStructLJJIJIIJI.getInteractiveTitleParamsList(), false, i, 4).getThird());
                                    }
                                }
                            } else {
                                C375980Eht.LIZ(c2242301Cin.getUser(), sb, i);
                                StringBuilder sb2 = StringBuilderCache.get();
                                sb2.append(' ');
                                sb2.append(context.getString(R.string.__res_0x7f110b25));
                                sb.append(StringBuilderCache.release(sb2));
                            }
                        } else {
                            StringBuilder sb3 = StringBuilderCache.get();
                            InteractiveTitleStruct interactiveTitleStructLJJIJIIJI2 = c2242301Cin.LJJIJIIJI();
                            if (interactiveTitleStructLJJIJIIJI2 != null) {
                                baseStr = interactiveTitleStructLJJIJIIJI2.getBaseStr();
                            }
                            sb3.append(baseStr);
                            sb3.append(c2242301Cin.LJIIJ());
                            sb.append(StringBuilderCache.release(sb3));
                        }
                    } else {
                        C375980Eht.LIZ(c2242301Cin.getUser(), sb, i);
                        StringBuilder sb4 = StringBuilderCache.get();
                        sb4.append(' ');
                        InteractiveTitleStruct interactiveTitleStructLJJIJIIJI3 = c2242301Cin.LJJIJIIJI();
                        if (interactiveTitleStructLJJIJIIJI3 != null) {
                            baseStr = interactiveTitleStructLJJIJIIJI3.getBaseStr();
                        }
                        sb4.append(C2240811CgO.LIZ(notice, baseStr));
                        sb.append(StringBuilderCache.release(sb4));
                    }
                } else {
                    C2242301Cin c2242301Cin2 = notice.interactiveGeneralNoticeStruct;
                    if (c2242301Cin2 != null) {
                        User user = c2242301Cin2.getUser();
                        InteractiveTitleStruct interactiveTitleStructLJJIJIIJI4 = c2242301Cin2.LJJIJIIJI();
                        if (interactiveTitleStructLJJIJIIJI4 != null) {
                            baseStr = interactiveTitleStructLJJIJIIJI4.getBaseStr();
                        }
                        String strLIZ = C2240811CgO.LIZ(notice, baseStr);
                        if (c2242301Cin2.LJJIIZ() != 29 && c2242301Cin2.LJJIIZ() != 30) {
                            C375980Eht.LIZ(user, sb, i);
                            StringBuilder sb5 = StringBuilderCache.get();
                            sb5.append(' ');
                            sb5.append(strLIZ);
                            sb.append(StringBuilderCache.release(sb5));
                        } else {
                            InteractiveTitleStruct interactiveTitleStructLJJIJIIJI5 = c2242301Cin2.LJJIJIIJI();
                            if (interactiveTitleStructLJJIJIIJI5 != null) {
                                String baseStr2 = interactiveTitleStructLJJIJIIJI5.getBaseStr();
                                if (baseStr2 != null && baseStr2.length() != 0) {
                                    if (interactiveTitleStructLJJIJIIJI5.getInteractiveTitleParamsList() == null) {
                                        C375980Eht.LIZ(user, sb, 8);
                                        StringBuilder sb6 = StringBuilderCache.get();
                                        sb6.append(' ');
                                        sb6.append(interactiveTitleStructLJJIJIIJI5.getBaseStr());
                                        sb.append(StringBuilderCache.release(sb6));
                                    } else {
                                        sb.append((String) C21323918Qg.LIZ(interactiveTitleStructLJJIJIIJI5.getBaseStr(), interactiveTitleStructLJJIJIIJI5.getInteractiveTitleParamsList(), false, i, 4).getThird());
                                    }
                                }
                            } else {
                                sb.append(String.valueOf(strLIZ));
                            }
                        }
                    }
                }
            }
            String string = sb.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            return new AnonymousClass1594(string);
        }
    });
}
