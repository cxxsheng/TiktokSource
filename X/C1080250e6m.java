package X;

import Y.ACallableS26S1200000_24;
import bolts.Task;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.common.MobClickHelper;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.anchor.framework.exp.FeedAnchorLogOpt;
import com.ss.android.ugc.aweme.feed.model.AnchorInfo;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.quick.uimodule.QUIModuleBusinessScene;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.ugc.aweme.AnchorAction;
import com.ss.ugc.aweme.AnchorDetailPageInfo;
import com.ss.ugc.aweme.AnchorTextInfo;
import com.ss.ugc.aweme.CommonAnchorBasicInfoStruct;
import com.ss.ugc.aweme.CommonAnchorStruct;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.Callable;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0e6m, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1080250e6m {
    public static final /* synthetic */ int LIZ = 0;

    public static String LIZLLL(String str) {
        if (str.length() > 4 && FeedAnchorLogOpt.LIZ()) {
            String strSubstring = str.substring(0, 5);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            return strSubstring;
        }
        return str;
    }

    public static C1007470cDO LIZIZ(Aweme aweme, String str) {
        CommonAnchorBasicInfoStruct commonAnchorBasicInfoStruct;
        String aid;
        Long l;
        String str2;
        Integer numValueOf;
        String str3;
        String str4;
        String str5;
        String str6;
        AnchorAction anchorAction;
        AnchorDetailPageInfo anchorDetailPageInfo;
        AnchorAction anchorAction2;
        AnchorDetailPageInfo anchorDetailPageInfo2;
        AnchorTextInfo anchorTextInfo;
        AnchorTextInfo anchorTextInfo2;
        CommonAnchorStruct commonAnchorStruct;
        HashMap map;
        String string;
        C1007470cDO c1007470cDO = new C1007470cDO();
        String str7 = null;
        if (aweme != null && (commonAnchorStruct = aweme.commonAnchor) != null) {
            commonAnchorBasicInfoStruct = commonAnchorStruct.basicInfo;
            if (commonAnchorBasicInfoStruct != null) {
                try {
                    String str8 = commonAnchorBasicInfoStruct.tracerInfo;
                    if (str8 != null && (map = (HashMap) GsonUtil.fromJson(str8, (Class) new HashMap().getClass())) != null) {
                        for (Map.Entry entry : map.entrySet()) {
                            Intrinsics.checkNotNull(c1007470cDO);
                            String str9 = (String) entry.getKey();
                            Object value = entry.getValue();
                            if (value == null || (string = value.toString()) == null) {
                                string = "";
                            }
                            LIZJ(c1007470cDO, str9, string);
                        }
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.an.fra1.uti.anc81", "assembleDetailCommonMobParam", "java/lang/Exception", ProfileManager.VERSION);
                    C21641219fz.LIZJ("[append tracerInfo error]", e);
                }
            }
        } else {
            commonAnchorBasicInfoStruct = null;
        }
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        c1007470cDO.LIZLLL("group_id", aid);
        if (aweme != null) {
            l = aweme.authorUserId;
        } else {
            l = null;
        }
        c1007470cDO.LIZJ(l, "author_id");
        if (commonAnchorBasicInfoStruct != null) {
            str2 = commonAnchorBasicInfoStruct.id;
        } else {
            str2 = null;
        }
        c1007470cDO.LIZLLL("anchor_id_real", str2);
        if (commonAnchorBasicInfoStruct != null) {
            numValueOf = Integer.valueOf(commonAnchorBasicInfoStruct.type);
        } else {
            numValueOf = null;
        }
        c1007470cDO.LIZJ(numValueOf, "anchor_type_real");
        if (commonAnchorBasicInfoStruct != null) {
            str3 = commonAnchorBasicInfoStruct.name;
        } else {
            str3 = null;
        }
        c1007470cDO.LIZLLL("anchor_name", str3);
        c1007470cDO.LIZLLL("enter_from_real", str);
        if (commonAnchorBasicInfoStruct != null && (anchorTextInfo2 = commonAnchorBasicInfoStruct.title) != null) {
            str4 = anchorTextInfo2.content;
        } else {
            str4 = null;
        }
        c1007470cDO.LIZLLL("anchor_title_tag", str4);
        if (commonAnchorBasicInfoStruct != null && (anchorTextInfo = commonAnchorBasicInfoStruct.desc) != null) {
            str5 = anchorTextInfo.content;
        } else {
            str5 = null;
        }
        c1007470cDO.LIZLLL("anchor_title", str5);
        if (commonAnchorBasicInfoStruct != null && (anchorAction2 = commonAnchorBasicInfoStruct.action) != null && (anchorDetailPageInfo2 = anchorAction2.detailPageInfo) != null) {
            str6 = anchorDetailPageInfo2.detailPageTitle;
        } else {
            str6 = null;
        }
        c1007470cDO.LIZLLL("detail_page_title", str6);
        if (commonAnchorBasicInfoStruct != null && (anchorAction = commonAnchorBasicInfoStruct.action) != null && (anchorDetailPageInfo = anchorAction.detailPageInfo) != null) {
            str7 = anchorDetailPageInfo.detailPageDesc;
        }
        c1007470cDO.LIZLLL("detail_page_desc", str7);
        Intrinsics.checkNotNull(c1007470cDO);
        return c1007470cDO;
    }

    public static void LIZJ(C1007470cDO c1007470cDO, String key, String str) {
        Intrinsics.checkNotNullParameter(c1007470cDO, "<this>");
        Intrinsics.checkNotNullParameter(key, "key");
        if (!C1080260e6n.LIZ.contains(key)) {
            c1007470cDO.LIZLLL(key, str);
        }
    }

    public static void LJFF(final VideoItemParams videoItemParams, final QUIModuleBusinessScene businessScene, final String frameworkFrom) {
        Intrinsics.checkNotNullParameter(frameworkFrom, "frameworkFrom");
        Intrinsics.checkNotNullParameter(businessScene, "businessScene");
        if (videoItemParams == null) {
            return;
        }
        final int anchorType = videoItemParams.getAweme().getAnchorType();
        if (Intrinsics.areEqual(frameworkFrom, "anchor_info") && anchorType == 0) {
            return;
        }
        Task.call(new Callable() { // from class: X.0aUR
            @Override // java.util.concurrent.Callable
            public final Object call() {
                String aid;
                Long l;
                String strOptString;
                String strOptString2;
                CommonAnchorBasicInfoStruct commonAnchorBasicInfoStruct;
                boolean z;
                Integer type;
                C1007470cDO c1007470cDO = new C1007470cDO();
                String str = frameworkFrom;
                QUIModuleBusinessScene qUIModuleBusinessScene = businessScene;
                int i = anchorType;
                VideoItemParams videoItemParams2 = videoItemParams;
                c1007470cDO.LIZLLL("framework_from", str);
                String strName = qUIModuleBusinessScene.name();
                Locale ROOT = Locale.ROOT;
                Intrinsics.checkNotNullExpressionValue(ROOT, "ROOT");
                String lowerCase = strName.toLowerCase(ROOT);
                Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                c1007470cDO.LIZLLL("business_scene", lowerCase);
                int iIntValue = -1;
                if (i != -1) {
                    c1007470cDO.LIZ(i, "native_type");
                }
                AnchorInfo anchorInfo = videoItemParams2.getAweme().getAnchorInfo();
                if (anchorInfo != null) {
                    Integer type2 = anchorInfo.getType();
                    Intrinsics.checkNotNullExpressionValue(type2, "getType(...)");
                    c1007470cDO.LIZ(type2.intValue(), "info_type");
                    c1007470cDO.LIZLLL("info_anchor_id", anchorInfo.getId());
                }
                CommonAnchorStruct commonAnchorStruct = videoItemParams2.getAweme().commonAnchor;
                if (commonAnchorStruct != null && (commonAnchorBasicInfoStruct = commonAnchorStruct.basicInfo) != null) {
                    c1007470cDO.LIZ(commonAnchorBasicInfoStruct.type, "anchor_type");
                    c1007470cDO.LIZLLL("anchor_id", commonAnchorBasicInfoStruct.id);
                    if (anchorInfo != null && (type = anchorInfo.getType()) != null) {
                        iIntValue = type.intValue();
                    }
                    if (iIntValue != commonAnchorBasicInfoStruct.type) {
                        z = true;
                    } else {
                        z = false;
                    }
                    c1007470cDO.LIZJ(Boolean.valueOf(z), "type_diff");
                }
                c1007470cDO.LIZLLL("enter_from", videoItemParams2.getEventType());
                Aweme aweme = videoItemParams2.getAweme();
                if (aweme != null) {
                    aid = aweme.getAid();
                } else {
                    aid = null;
                }
                c1007470cDO.LIZLLL("group_id", aid);
                Aweme aweme2 = videoItemParams2.getAweme();
                if (aweme2 != null) {
                    l = aweme2.authorUserId;
                } else {
                    l = null;
                }
                c1007470cDO.LIZJ(l, "author_id");
                c1007470cDO.LIZLLL("enter_method", "click_label");
                JSONObject jSONObjectLJJIJIL = videoItemParams2.LJJIJIL();
                if (jSONObjectLJJIJIL != null) {
                    strOptString = jSONObjectLJJIJIL.optString("request_id");
                } else {
                    strOptString = null;
                }
                c1007470cDO.LIZLLL("impr_id", strOptString);
                JSONObject jSONObjectLJJIJIL2 = videoItemParams2.LJJIJIL();
                if (jSONObjectLJJIJIL2 != null) {
                    strOptString2 = jSONObjectLJJIJIL2.optString("order");
                } else {
                    strOptString2 = null;
                }
                c1007470cDO.LIZLLL("order", strOptString2);
                TrackerAttributionWrapper.mobClickHelperOnEventV3("anchor_entrance_show_check", c1007470cDO.LIZ, "com.ss.android.ugc.aweme.feed.anchor.framework.util.AnchorFrameworkMobUtil", "com.ss.android.ugc.aweme.feed.anchor.framework.util.AnchorFrameworkMobUtil$mobAnchorEntranceShowCheck$1", "call", "()Ljava/lang/Void;", "0");
                return null;
            }
        }, MobClickHelper.getExecutorService());
    }

    @JvmStatic
    public static final void LJI(final VideoItemParams videoItemParams, final Aweme aweme, final Integer num) {
        Integer type;
        if (videoItemParams != null && aweme != null && num != null) {
            num.intValue();
            final int i = aweme.originalAnchorType;
            AnchorInfo anchorInfo = aweme.getAnchorInfo();
            if (anchorInfo != null && (type = anchorInfo.getType()) != null) {
                final int iIntValue = type.intValue();
                if (i != iIntValue) {
                    Task.call(new Callable() { // from class: X.0aPw
                        @Override // java.util.concurrent.Callable
                        public final Object call() {
                            String strOptString;
                            JSONObject jSONObjectLJJIJIL = videoItemParams.LJJIJIL();
                            if (jSONObjectLJJIJIL != null) {
                                strOptString = jSONObjectLJJIJIL.optString("request_id");
                            } else {
                                strOptString = null;
                            }
                            String strLJFF = C1972707hK.LIZ.LJFF(strOptString);
                            C1007470cDO c1007470cDO = new C1007470cDO();
                            VideoItemParams videoItemParams2 = videoItemParams;
                            Aweme aweme2 = aweme;
                            int i2 = i;
                            int i3 = iIntValue;
                            c1007470cDO.LIZLLL("enter_from", videoItemParams2.getEventType());
                            c1007470cDO.LIZLLL("group_id", aweme2.getAid());
                            c1007470cDO.LIZLLL("impr_id", strOptString);
                            c1007470cDO.LIZLLL("log_pb", strLJFF);
                            c1007470cDO.LIZ(i2, "origin_type");
                            c1007470cDO.LIZ(i3, "info_type");
                            TrackerAttributionWrapper.mobClickHelperOnEventV3("anchor_type_diff_with_origin", c1007470cDO.LIZ, "com.ss.android.ugc.aweme.feed.anchor.framework.util.AnchorFrameworkMobUtil", "com.ss.android.ugc.aweme.feed.anchor.framework.util.AnchorFrameworkMobUtil$monitorAnchorTypeDiffIfNeeded$1", "call", "()V", "0");
                            return Unit.INSTANCE;
                        }
                    }, MobClickHelper.getExecutorService());
                }
                if (iIntValue != num.intValue()) {
                    Task.call(new Callable() { // from class: X.0aPv
                        @Override // java.util.concurrent.Callable
                        public final Object call() {
                            String strOptString;
                            JSONObject jSONObjectLJJIJIL = videoItemParams.LJJIJIL();
                            if (jSONObjectLJJIJIL != null) {
                                strOptString = jSONObjectLJJIJIL.optString("request_id");
                            } else {
                                strOptString = null;
                            }
                            String strLJFF = C1972707hK.LIZ.LJFF(strOptString);
                            C1007470cDO c1007470cDO = new C1007470cDO();
                            VideoItemParams videoItemParams2 = videoItemParams;
                            Aweme aweme2 = aweme;
                            int i2 = iIntValue;
                            Integer num2 = num;
                            c1007470cDO.LIZLLL("enter_from", videoItemParams2.getEventType());
                            c1007470cDO.LIZLLL("group_id", aweme2.getAid());
                            c1007470cDO.LIZLLL("impr_id", strOptString);
                            c1007470cDO.LIZLLL("log_pb", strLJFF);
                            c1007470cDO.LIZ(i2, "origin_type");
                            c1007470cDO.LIZ(num2.intValue(), "display_type");
                            TrackerAttributionWrapper.mobClickHelperOnEventV3("anchor_type_diff_with_display", c1007470cDO.LIZ, "com.ss.android.ugc.aweme.feed.anchor.framework.util.AnchorFrameworkMobUtil", "com.ss.android.ugc.aweme.feed.anchor.framework.util.AnchorFrameworkMobUtil$monitorAnchorTypeDiffIfNeeded$2", "call", "()V", "0");
                            return Unit.INSTANCE;
                        }
                    }, MobClickHelper.getExecutorService());
                }
            }
        }
    }

    public static void LJ(VideoItemParams videoItemParams, String goneReason, boolean z, QUIModuleBusinessScene scene) {
        Intrinsics.checkNotNullParameter(goneReason, "goneReason");
        Intrinsics.checkNotNullParameter(scene, "scene");
        if (!z) {
            return;
        }
        Task.call(new ACallableS26S1200000_24(videoItemParams, scene, goneReason, 5), MobClickHelper.getExecutorService());
    }

    /* JADX WARN: Removed duplicated region for block: B:114:0x0192  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x01a2  */
    /* JADX WARN: Removed duplicated region for block: B:6:0x0018  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static X.C1007470cDO LIZ(com.ss.android.ugc.aweme.feed.model.VideoItemParams r8, boolean r9, boolean r10, com.ss.android.ugc.aweme.feed.quick.uimodule.QUIModuleBusinessScene r11, com.ss.android.ugc.aweme.feed.model.Aweme r12) {
        /*
            Method dump skipped, instructions count: 589
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1080250e6m.LIZ(com.ss.android.ugc.aweme.feed.model.VideoItemParams, boolean, boolean, com.ss.android.ugc.aweme.feed.quick.uimodule.QUIModuleBusinessScene, com.ss.android.ugc.aweme.feed.model.Aweme):X.0cDO");
    }
}
