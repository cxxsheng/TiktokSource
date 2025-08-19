package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.utils.RelationLog;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__IndentKt;

/* renamed from: X.1D9v, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2255521D9v {
    public static final /* synthetic */ int LIZ = 0;

    public static String LIZIZ(int i) {
        return i != 0 ? i != 1 ? i != 2 ? i != 3 ? i != 4 ? "默认值，普通发布" : "长按面板的权限设置" : "外露的权限设置" : "分享按钮的权限设置" : "草稿" : "普通发布";
    }

    public static String LIZJ(Integer num) {
        if (num != null) {
            if (num.intValue() == 1) {
                return "允许分发到同城";
            }
            if (num.intValue() == 0) {
                return "不允许分发到同城";
            }
            if (num.intValue() == 2) {
                return "优先分发到同城";
            }
            return "默认值，允许分发到同城";
        }
        return "默认值，允许分发到同城";
    }

    public static String LIZ(String str) {
        if (str == null) {
            return "默认值，允许合拍";
        }
        switch (str.hashCode()) {
            case 48:
                if (!str.equals("0")) {
                    return "默认值，允许合拍";
                }
                return "允许合拍";
            case 49:
                if (!str.equals(ProfileManager.VERSION)) {
                    return "默认值，允许合拍";
                }
                return "用户关闭合拍";
            case 50:
                if (!str.equals("2")) {
                    return "默认值，允许合拍";
                }
                return "广告侧关闭合拍";
            case 51:
                if (!str.equals("3")) {
                    return "默认值，允许合拍";
                }
                return "仅朋友可合拍";
            default:
                return "默认值，允许合拍";
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x007a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LJI(X.C2255531D9w r7) {
        /*
            java.lang.String r0 = "data"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            int r2 = r7.LIZ
            java.lang.String r1 = r7.LIZIZ
            int r6 = r7.LIZJ
            int r5 = r7.LIZLLL
            int r4 = r7.LJ
            java.lang.StringBuilder r3 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "\n                全路径节点："
            r3.append(r0)
            r3.append(r1)
            java.lang.String r0 = "\n                来自页面："
            r3.append(r0)
            java.lang.String r0 = LIZIZ(r2)
            r3.append(r0)
            java.lang.String r0 = "\n                可见性："
            r3.append(r0)
            com.ss.android.ugc.aweme.privacy.service.PrivacyPermissionService r1 = com.ss.android.ugc.aweme.privacy.service.PrivacyPermissionService.LIZIZ
            java.lang.String r0 = ""
            r2 = 1
            java.lang.String r0 = r1.getVisiblePermissionDesc(r6, r2, r0)
            r3.append(r0)
            java.lang.String r0 = "\n                同城推荐："
            r3.append(r0)
            java.lang.Integer r0 = java.lang.Integer.valueOf(r4)
            java.lang.String r0 = LIZJ(r0)
            r3.append(r0)
            java.lang.String r0 = "\n                推荐给可能认识的人："
            r3.append(r0)
            java.lang.Integer r1 = java.lang.Integer.valueOf(r5)
            if (r1 == 0) goto L7a
            int r0 = r1.intValue()
            if (r0 != 0) goto L71
            java.lang.String r0 = "允许"
        L5b:
            r3.append(r0)
            java.lang.String r0 = "\n            "
            r3.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r3)
            java.lang.String r1 = kotlin.text.StringsKt.trimIndent(r0)
            java.lang.String r0 = "PrivacyPermissionLog"
            com.ss.android.ugc.aweme.utils.RelationLog.i(r0, r1)
            return
        L71:
            int r0 = r1.intValue()
            if (r0 != r2) goto L7a
            java.lang.String r0 = "不允许"
            goto L5b
        L7a:
            java.lang.String r0 = "默认值，不允许"
            goto L5b
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2255521D9v.LJI(X.1D9w):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x00b4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LJII(com.ss.android.ugc.aweme.shortvideo.BaseShortVideoContext r21, java.lang.String r22) {
        /*
            java.lang.String r0 = "nodeDesc"
            r7 = r22
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            java.lang.String r0 = "model"
            r1 = r21
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r0)
            java.lang.String r6 = "\n                全路径节点："
            java.lang.String r8 = "\n                可见性："
            java.lang.String r5 = ""
            com.ss.android.ugc.aweme.shortvideo.editmodel.EditPermissionModel r4 = r1.getEditPermissionModel()
            java.lang.String r0 = "getEditPermissionModel(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r4, r0)
            X.0T5o r2 = X.C0TDB.LJIILIIL(r1)
            com.ss.android.ugc.aweme.privacy.service.PrivacyPermissionService r3 = com.ss.android.ugc.aweme.privacy.service.PrivacyPermissionService.LIZIZ
            com.ss.android.ugc.aweme.photo.publish.AwemePermissionDependScene r0 = com.ss.android.ugc.aweme.photo.publish.AwemePermissionDependScene.PERMISSION_GET_DESC
            int r2 = X.C0TDB.LIZJ(r4, r0, r2)
            r0 = 1
            java.lang.String r9 = r3.getVisiblePermissionDesc(r2, r0, r5)
            java.lang.String r10 = "\n                合拍："
            com.ss.android.ugc.aweme.shortvideo.editmodel.EditPermissionModel r2 = r1.getEditPermissionModel()
            java.lang.String r2 = r2.getDuetType()
            java.lang.String r11 = LIZ(r2)
            java.lang.String r12 = "\n                下载："
            com.ss.android.ugc.aweme.shortvideo.editmodel.EditPermissionModel r2 = r1.getEditPermissionModel()
            java.lang.String r4 = r2.getDownloadType()
            java.lang.String r2 = "0"
            boolean r2 = kotlin.jvm.internal.Intrinsics.areEqual(r4, r2)
            if (r2 == 0) goto Lbb
            java.lang.String r13 = "允许下载"
        L50:
            java.lang.String r14 = "\n                平台同步："
            com.ss.android.ugc.aweme.account.service.IAccountUserService r2 = com.ss.android.ugc.aweme.account.AccountProxyService.userService()
            boolean r2 = r2.shouldSyncToToutiao()
            if (r2 == 0) goto Lb9
            boolean r2 = r3.LJJLIIIJ()
            if (r2 != 0) goto Lb9
            r2 = 1
        L63:
            java.lang.Boolean r15 = java.lang.Boolean.valueOf(r2)
            java.lang.String r16 = " mSyncPlatforms="
            com.ss.android.ugc.aweme.shortvideo.editmodel.EditShareModel r2 = r1.getShareModel()
            java.lang.String r17 = r2.getSyncPlatForms()
            java.lang.String r18 = "\n                同城推荐："
            com.ss.ugc.aweme.commerce.NearbyModel r2 = r1.nearbyModel
            if (r2 == 0) goto Lb7
            java.lang.Integer r2 = r2.getDouyinNearbyPublishMode()
        L7b:
            java.lang.String r19 = LIZJ(r2)
            java.lang.String r20 = "\n                推荐给可能认识的人："
            com.ss.android.ugc.aweme.shortvideo.editmodel.EditPermissionModel r1 = r1.getEditPermissionModel()
            int r1 = r1.getAllowRecommend()
            java.lang.Integer r2 = java.lang.Integer.valueOf(r1)
            if (r2 == 0) goto Lb4
            int r1 = r2.intValue()
            if (r1 != 0) goto Lab
            java.lang.String r21 = "允许"
        L97:
            java.lang.String r22 = "\n            "
            java.lang.Object[] r0 = new java.lang.Object[]{r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22}
            java.lang.String r0 = O.O.C(r0)
            java.lang.String r1 = kotlin.text.StringsKt.trimIndent(r0)
            java.lang.String r0 = "PrivacyPermissionLog"
            com.ss.android.ugc.aweme.utils.RelationLog.i(r0, r1)
            return
        Lab:
            int r1 = r2.intValue()
            if (r1 != r0) goto Lb4
            java.lang.String r21 = "不允许"
            goto L97
        Lb4:
            java.lang.String r21 = "默认值，不允许"
            goto L97
        Lb7:
            r2 = 0
            goto L7b
        Lb9:
            r2 = 0
            goto L63
        Lbb:
            java.lang.String r2 = "3"
            boolean r2 = kotlin.jvm.internal.Intrinsics.areEqual(r4, r2)
            if (r2 == 0) goto Lc6
            java.lang.String r13 = "不允许下载"
            goto L50
        Lc6:
            java.lang.String r13 = "默认值，允许下载(非日常)"
            goto L50
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2255521D9v.LJII(com.ss.android.ugc.aweme.shortvideo.BaseShortVideoContext, java.lang.String):void");
    }

    @JvmStatic
    public static final void LIZLLL(int i, String enterFromDesc, String nodeDesc, String str) {
        String str2;
        Intrinsics.checkNotNullParameter(enterFromDesc, "enterFromDesc");
        Intrinsics.checkNotNullParameter(nodeDesc, "nodeDesc");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("\n                全路径节点：");
        sb.append(nodeDesc);
        sb.append("\n                来自页面：");
        sb.append(enterFromDesc);
        sb.append("\n                对方uid: ");
        sb.append(str);
        sb.append("\n                当前开关状态：");
        if (i != 1) {
            if (i != 2) {
                str2 = "默认值";
            } else {
                str2 = "已设置";
            }
        } else {
            str2 = "未设置";
        }
        sb.append(str2);
        sb.append("\n            ");
        RelationLog.i("不让Ta看", StringsKt__IndentKt.trimIndent(StringBuilderCache.release(sb)));
    }

    public static void LJ(int i, int i2, String nodeDesc, boolean z) {
        Object obj;
        String str;
        Intrinsics.checkNotNullParameter(nodeDesc, "nodeDesc");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("\n                全路径节点：");
        sb.append(nodeDesc);
        sb.append("\n                来自页面：");
        sb.append(LIZIZ(i));
        sb.append("\n                合拍：");
        sb.append(LIZ(String.valueOf(i2)));
        sb.append("\n                下载：");
        if (z) {
            obj = "0";
        } else {
            obj = "3";
        }
        if (Intrinsics.areEqual(obj, "0")) {
            str = "允许下载";
        } else if (Intrinsics.areEqual(obj, "3")) {
            str = "不允许下载";
        } else {
            str = "默认值，允许下载(非日常)";
        }
        sb.append(str);
        sb.append("\n            ");
        RelationLog.i("PrivacyPermissionLog", StringsKt__IndentKt.trimIndent(StringBuilderCache.release(sb)));
    }

    @JvmStatic
    public static final void LJFF(int i, String enterFromDesc, String nodeDesc, String str) {
        String str2;
        Intrinsics.checkNotNullParameter(enterFromDesc, "enterFromDesc");
        Intrinsics.checkNotNullParameter(nodeDesc, "nodeDesc");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("\n                全路径节点：");
        sb.append(nodeDesc);
        sb.append("\n                来自页面：");
        sb.append(enterFromDesc);
        sb.append("\n                对方uid: ");
        sb.append(str);
        sb.append("\n                当前开关状态：");
        if (i != 0) {
            if (i != 1) {
                str2 = "默认值";
            } else {
                str2 = "已设置";
            }
        } else {
            str2 = "未设置";
        }
        sb.append(str2);
        sb.append("\n            ");
        RelationLog.i("不看Ta", StringsKt__IndentKt.trimIndent(StringBuilderCache.release(sb)));
    }
}
