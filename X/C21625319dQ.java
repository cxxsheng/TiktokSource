package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.experiment.AwemeIntroHideForBarrageExp;
import com.ss.android.ugc.aweme.feed.anchor.framework.exp.FeedAnchorFrameworkEnable;
import com.ss.android.ugc.aweme.feed.anchor.framework.exp.FeedAnchorFrameworkVisibilityEnable;
import com.ss.android.ugc.aweme.feed.anchor.framework.exp.FeedAnchorLogOpt;
import com.ss.android.ugc.aweme.feed.anchor.framework.service.IFeedAnchorFrameworkService;
import com.ss.android.ugc.aweme.feed.anchor.framework.service.IFeedAnchorFrameworkVisibility;
import com.ss.android.ugc.aweme.feed.model.AnchorInfo;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.quick.uimodule.QUIModuleBusinessScene;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.ugc.aweme.CommonAnchorBasicInfoStruct;
import com.ss.ugc.aweme.CommonAnchorStruct;
import com.ss.ugc.aweme.FeedComponentHideCtrl;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.19dQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21625319dQ {
    public static final /* synthetic */ int LIZ = 0;

    /* JADX WARN: Removed duplicated region for block: B:13:0x0021  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean LIZIZ(com.ss.ugc.aweme.AnchorTextInfo r4) {
        /*
            java.lang.String r0 = r4.content
            r3 = 0
            if (r0 == 0) goto L23
            int r2 = r0.length()
        L9:
            com.ss.ugc.aweme.AnchorTextStyle r0 = r4.textStyle
            if (r0 == 0) goto L21
            int r0 = r0.maxLen
            java.lang.Integer r1 = java.lang.Integer.valueOf(r0)
            int r0 = r1.intValue()
            if (r0 <= 0) goto L21
            int r0 = r1.intValue()
        L1d:
            if (r2 <= r0) goto L20
            r3 = 1
        L20:
            return r3
        L21:
            r0 = 4
            goto L1d
        L23:
            r2 = 0
            goto L9
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C21625319dQ.LIZIZ(com.ss.ugc.aweme.AnchorTextInfo):boolean");
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x002c, code lost:
    
        if (kotlin.text.StringsKt__StringsKt.isBlank(r0) == false) goto L20;
     */
    /* JADX WARN: Removed duplicated region for block: B:12:0x001d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static X.C1060790dbO LIZ(com.ss.ugc.aweme.CommonAnchorBasicInfoStruct r4) {
        /*
            r3 = 0
            if (r4 != 0) goto Lb
            X.0dbO r1 = new X.0dbO
            com.ss.android.ugc.aweme.feed.anchor.framework.visibility.AnchorInfoValidityCheckResultMsg r0 = com.ss.android.ugc.aweme.feed.anchor.framework.visibility.AnchorInfoValidityCheckResultMsg.CommonAnchorIsNull
            r1.<init>(r3, r0)
            return r1
        Lb:
            com.ss.ugc.aweme.AnchorTextInfo r0 = r4.title
            r2 = 1
            if (r0 == 0) goto L1d
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            java.lang.String r0 = r0.content
            if (r0 == 0) goto L1d
            boolean r0 = kotlin.text.StringsKt.isBlank(r0)
            if (r0 == 0) goto L36
        L1d:
            com.ss.ugc.aweme.AnchorTextInfo r0 = r4.desc
            if (r0 == 0) goto L2e
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            java.lang.String r0 = r0.content
            if (r0 == 0) goto L2e
            boolean r0 = kotlin.text.StringsKt.isBlank(r0)
            if (r0 == 0) goto L36
        L2e:
            X.0dbO r1 = new X.0dbO
            com.ss.android.ugc.aweme.feed.anchor.framework.visibility.AnchorInfoValidityCheckResultMsg r0 = com.ss.android.ugc.aweme.feed.anchor.framework.visibility.AnchorInfoValidityCheckResultMsg.WrongContent
            r1.<init>(r3, r0)
            return r1
        L36:
            com.ss.ugc.aweme.AnchorTextInfo r0 = r4.title
            if (r0 == 0) goto L48
            boolean r0 = LIZIZ(r0)
            if (r0 != r2) goto L48
        L40:
            X.0dbO r1 = new X.0dbO
            com.ss.android.ugc.aweme.feed.anchor.framework.visibility.AnchorInfoValidityCheckResultMsg r0 = com.ss.android.ugc.aweme.feed.anchor.framework.visibility.AnchorInfoValidityCheckResultMsg.OverMaxLength
            r1.<init>(r3, r0)
            return r1
        L48:
            com.ss.ugc.aweme.AnchorTextInfo r0 = r4.funcDesc
            if (r0 == 0) goto L53
            boolean r0 = LIZIZ(r0)
            if (r0 != r2) goto L53
            goto L40
        L53:
            com.ss.ugc.aweme.AnchorAction r0 = r4.action
            if (r0 == 0) goto L9a
            int r1 = r0.schemaType
            com.ss.android.ugc.aweme.feed.anchor.framework.constant.AnchorSchemaType r0 = com.ss.android.ugc.aweme.feed.anchor.framework.constant.AnchorSchemaType.DetailPageTemplate
            int r0 = r0.getValue()
            if (r1 != r0) goto L9a
            com.ss.ugc.aweme.AnchorAction r1 = r4.action
            if (r1 == 0) goto L83
            com.ss.ugc.aweme.AnchorDetailPageInfo r0 = r1.detailPageInfo
            if (r0 == 0) goto L83
            if (r1 == 0) goto L83
            com.ss.ugc.aweme.AnchorDetailPageInfo r0 = r1.detailPageInfo
            if (r0 == 0) goto L83
            java.lang.String r0 = r0.lynxInfo
            if (r0 == 0) goto L83
            if (r1 == 0) goto L8b
            com.ss.ugc.aweme.AnchorDetailPageInfo r0 = r1.detailPageInfo
            if (r0 == 0) goto L8b
            java.lang.String r0 = r0.lynxInfo
            if (r0 == 0) goto L8b
            boolean r0 = kotlin.text.StringsKt.isBlank(r0)
            if (r0 != r2) goto L8b
        L83:
            X.0dbO r1 = new X.0dbO
            com.ss.android.ugc.aweme.feed.anchor.framework.visibility.AnchorInfoValidityCheckResultMsg r0 = com.ss.android.ugc.aweme.feed.anchor.framework.visibility.AnchorInfoValidityCheckResultMsg.DetailPageInfoNull
            r1.<init>(r3, r0)
            return r1
        L8b:
            com.ss.ugc.aweme.AnchorAction r0 = r4.action
            if (r0 == 0) goto L83
            java.lang.String r0 = r0.schema
            if (r0 == 0) goto L83
            boolean r0 = kotlin.text.StringsKt.isBlank(r0)
            if (r0 == 0) goto L9a
            goto L83
        L9a:
            X.0dbO r1 = new X.0dbO
            com.ss.android.ugc.aweme.feed.anchor.framework.visibility.AnchorInfoValidityCheckResultMsg r0 = com.ss.android.ugc.aweme.feed.anchor.framework.visibility.AnchorInfoValidityCheckResultMsg.Success
            r1.<init>(r2, r0)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C21625319dQ.LIZ(com.ss.ugc.aweme.CommonAnchorBasicInfoStruct):X.0dbO");
    }

    public static boolean LIZJ(QModel qModel, QUIModuleBusinessScene businessScene, boolean z) {
        CommonAnchorBasicInfoStruct commonAnchorBasicInfoStruct;
        Aweme aweme;
        Aweme aweme2;
        FeedComponentHideCtrl feedComponentHideCtrl;
        Integer numValueOf;
        AnchorInfo anchorInfo;
        CommonAnchorStruct commonAnchorStruct;
        Intrinsics.checkNotNullParameter(businessScene, "businessScene");
        if (((Boolean) FeedAnchorFrameworkEnable.LIZ.getValue()).booleanValue() && (qModel instanceof VideoItemParams)) {
            VideoItemParams videoItemParams = (VideoItemParams) qModel;
            Aweme aweme3 = videoItemParams.getAweme();
            Integer type = null;
            if (aweme3 != null && (commonAnchorStruct = aweme3.commonAnchor) != null) {
                commonAnchorBasicInfoStruct = commonAnchorStruct.basicInfo;
            } else {
                commonAnchorBasicInfoStruct = null;
            }
            C1060790dbO c1060790dbOLIZ = LIZ(commonAnchorBasicInfoStruct);
            if (!c1060790dbOLIZ.LIZ) {
                if (C1757470vj4.LIZ[c1060790dbOLIZ.LIZIZ.ordinal()] == 1) {
                    Aweme aweme4 = videoItemParams.getAweme();
                    if (aweme4 != null) {
                        aweme4.getAnchorInfo();
                    }
                    return false;
                }
                C1080250e6m.LJ(videoItemParams, c1060790dbOLIZ.LIZIZ.getValue(), z, businessScene);
                return false;
            }
            Aweme aweme5 = videoItemParams.getAweme();
            if (aweme5 != null && aweme5.getAnchorInfo() != null) {
                if (commonAnchorBasicInfoStruct != null) {
                    numValueOf = Integer.valueOf(commonAnchorBasicInfoStruct.type);
                } else {
                    numValueOf = null;
                }
                Aweme aweme6 = videoItemParams.getAweme();
                if (aweme6 != null && (anchorInfo = aweme6.getAnchorInfo()) != null) {
                    type = anchorInfo.getType();
                }
                if (!Intrinsics.areEqual(numValueOf, type)) {
                    C1080250e6m.LJ(videoItemParams, "anchor_type_is_different", z, businessScene);
                }
            }
            if (!FeedAnchorLogOpt.LIZ()) {
                QUIModuleBusinessScene qUIModuleBusinessScene = QUIModuleBusinessScene.FEED;
                if (businessScene == qUIModuleBusinessScene && Intrinsics.areEqual("homepage_hot", videoItemParams.getEventType()) && (aweme2 = videoItemParams.getAweme()) != null && (feedComponentHideCtrl = aweme2.feedComponentHideCtrl) != null && feedComponentHideCtrl.hideAnchor) {
                    C1080250e6m.LJ(videoItemParams, "homepage_hot_hideAnchor_is_true", z, businessScene);
                    return false;
                }
                if (businessScene == qUIModuleBusinessScene && (C1697760uAl.LIZIZ.LJIILJJIL(videoItemParams.getAweme()) || C1694520u5X.LIZIZ.LJIIJJI(videoItemParams.getAweme()) || C1691500u0f.LIZIZ.LJIILIIL(videoItemParams.getAweme()) || C1692490u2G.LIZIZ.LJIIIZ(videoItemParams.getAweme()) || ((aweme = videoItemParams.getAweme()) != null && C1693080u3D.LJIIJ(aweme)))) {
                    C1080250e6m.LJ(videoItemParams, "feed_is_pay_video", z, businessScene);
                    return false;
                }
                if (videoItemParams.LJJJJIZL() && ((Boolean) AwemeIntroHideForBarrageExp.LIZ.getValue()).booleanValue()) {
                    C1080250e6m.LJ(videoItemParams, "is_barrage_mode", z, businessScene);
                    return false;
                }
                if (((Boolean) FeedAnchorFrameworkVisibilityEnable.LIZ.getValue()).booleanValue()) {
                    Set<IFeedAnchorFrameworkVisibility> services = ServiceManager.get().getServices(IFeedAnchorFrameworkVisibility.class);
                    Intrinsics.checkExpressionValueIsNotNull(services, "ServiceManager.get().getServices(T::class.java)");
                    for (IFeedAnchorFrameworkVisibility iFeedAnchorFrameworkVisibility : services) {
                        if (iFeedAnchorFrameworkVisibility.LIZ(videoItemParams, businessScene)) {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("by_");
                            iFeedAnchorFrameworkVisibility.getOwner();
                            sb.append("xuliangdong");
                            sb.append('_');
                            iFeedAnchorFrameworkVisibility.getDescription();
                            sb.append("热点内流需要对标签和锚点进行避让");
                            C1080250e6m.LJ(videoItemParams, StringBuilderCache.release(sb), z, businessScene);
                            return false;
                        }
                    }
                }
            }
            if (commonAnchorBasicInfoStruct != null) {
                IFeedAnchorFrameworkService iFeedAnchorFrameworkServiceLIZ = C02FS.LIZ(commonAnchorBasicInfoStruct.type);
                if (iFeedAnchorFrameworkServiceLIZ == null || iFeedAnchorFrameworkServiceLIZ.LJIIL(videoItemParams, commonAnchorBasicInfoStruct, businessScene)) {
                    return true;
                }
                C1080250e6m.LJ(videoItemParams, "by_impl", z, businessScene);
                return false;
            }
            C1080250e6m.LJ(videoItemParams, "other", z, businessScene);
        }
        return false;
    }
}
