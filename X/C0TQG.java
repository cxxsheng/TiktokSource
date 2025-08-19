package X;

import android.text.TextUtils;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.comment.model.CommentVideoModel;
import com.ss.android.ugc.aweme.commercialize.anchor.AnchorBusinessType;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import com.ss.android.ugc.aweme.services.composer.editor.ClipComposer;
import com.ss.android.ugc.aweme.services.composer.editor.PackComposer;
import com.ss.android.ugc.aweme.shortvideo.ExtraSession;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.edit.infosticker.interact.InteractTrackPage;
import com.ss.android.ugc.aweme.shortvideo.edit.infosticker.interact.MainBusinessContext;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditReportModel;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniClipOriginalData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackDataReviewerExtKt;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackLivePhotoData;
import com.ss.android.ugc.aweme.shortvideo.infini.UploadData;
import com.ss.android.ugc.aweme.tools.biz.render.InfiniPackMode;
import com.ss.android.ugc.aweme.tools.biz.render.InfiniResourceFrom;
import com.ss.android.ugc.tools.CukaieManifest;
import com.ss.ugc.aweme.commerce.Anchor;
import com.ss.ugc.aweme.commerce.CommerceModel;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* renamed from: X.0TQG, reason: invalid class name */
/* loaded from: classes11.dex */
public final class C0TQG {
    public static final void LJIIZILJ(String tag, Function0<String> msgBuilder) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(msgBuilder, "msgBuilder");
    }

    public static final C0TQL LIZ(ShortVideoContext shortVideoContext) {
        Anchor anchor;
        Intrinsics.checkNotNullParameter(shortVideoContext, "<this>");
        CommerceModel commerceModel = shortVideoContext.L0;
        C0TQK c0tqk = null;
        if (commerceModel != null && (anchor = commerceModel.getAnchor()) != null && anchor.getType() != AnchorBusinessType.NO_TYPE.getTYPE()) {
            c0tqk = new C0TQK(anchor.getType(), anchor.getId(), anchor.getFrom());
        }
        return new C0TQL(c0tqk);
    }

    public static final C0TQL LIZIZ(CreationData creationData) {
        Anchor anchor;
        Intrinsics.checkNotNullParameter(creationData, "<this>");
        CommerceModel commerceModel = creationData.getCommerceModel();
        C0TQK c0tqk = null;
        if (commerceModel != null && (anchor = commerceModel.getAnchor()) != null && anchor.getType() != AnchorBusinessType.NO_TYPE.getTYPE()) {
            c0tqk = new C0TQK(anchor.getType(), anchor.getId(), anchor.getFrom());
        }
        return new C0TQL(c0tqk);
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [X.0TQQ] */
    public static final C0TQQ LJIIJJI(CreationData creationData) {
        Intrinsics.checkNotNullParameter(creationData, "<this>");
        final String shootWay = creationData.getEditReportModel().getShootWay();
        final String str = "error";
        if (shootWay == null) {
            shootWay = "error";
        }
        String enterFrom = creationData.getEditReportModel().getEnterFrom();
        if (enterFrom != null) {
            str = enterFrom;
        }
        final C0TQL c0tqlLIZIZ = LIZIZ(creationData);
        final int iLJJLIL = CreationReviewerExtKt.LJJLIL(creationData);
        final int iLJJIJIL = CreationReviewerExtKt.LJJIJIL(creationData);
        final String strLJJIL = CreationReviewerExtKt.LJJIL(creationData);
        final String strLJJIJLIJ = CreationReviewerExtKt.LJJIJLIJ(creationData);
        return new C0TQP(shootWay, str, c0tqlLIZIZ, iLJJLIL, iLJJIJIL, strLJJIL, strLJJIJLIJ) { // from class: X.0TQQ

            @SerializedName("original")
            public final int LIZLLL;

            @SerializedName("aweme_type")
            public final int LJ;

            @SerializedName("content_type")
            public final String LJFF;

            @SerializedName("content_source")
            public final String LJI;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(shootWay, str, c0tqlLIZIZ);
                Intrinsics.checkNotNullParameter(shootWay, "shootWay");
                Intrinsics.checkNotNullParameter(str, "enterFrom");
                this.LIZLLL = iLJJLIL;
                this.LJ = iLJJIJIL;
                this.LJFF = strLJJIL;
                this.LJI = strLJJIJLIJ;
            }
        };
    }

    public static final C0TQS LJIILLIIL(ShortVideoContext shortVideoContext) {
        Intrinsics.checkNotNullParameter(shortVideoContext, "<this>");
        String shootWay = shortVideoContext.getEditReportModel().getShootWay();
        String str = "error";
        if (shootWay == null) {
            shootWay = "error";
        }
        String enterFrom = shortVideoContext.getEditReportModel().getEnterFrom();
        if (enterFrom != null) {
            str = enterFrom;
        }
        return new C0TQS(shootWay, str, LIZ(shortVideoContext));
    }

    public static final String LJIJ(InfiniPackMode packMode) {
        Intrinsics.checkNotNullParameter(packMode, "packMode");
        int i = C0TMJ.LIZIZ[packMode.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i == 4) {
                        return "unknown";
                    }
                    throw new NoWhenBranchMatchedException();
                }
                return "multi";
            }
            return "single_image";
        }
        return "single_video";
    }

    public static final String LJIJI(InfiniResourceFrom from) {
        Intrinsics.checkNotNullParameter(from, "from");
        int i = C0TMJ.LIZ[from.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i == 3) {
                    return "unknown";
                }
                throw new NoWhenBranchMatchedException();
            }
            return "shoot";
        }
        return "upload";
    }

    public static final List LIZJ(PackComposer packComposer) {
        C761100Tmb c761100Tmb;
        Intrinsics.checkNotNullParameter(packComposer, "<this>");
        List<ClipComposer> clips = packComposer.getClips();
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(clips, 10));
        for (ClipComposer clipComposer : clips) {
            if (clipComposer.getFileUrl().length() != 0 && !TextUtils.equals(clipComposer.getFileUri(), clipComposer.getFileUrl())) {
                c761100Tmb = new C761100Tmb(clipComposer.getFileUrl(), "album_add", clipComposer.getFileUri());
            } else {
                c761100Tmb = new C761100Tmb(clipComposer.getFileUri(), "album_add", null);
            }
            arrayList.add(c761100Tmb);
        }
        return arrayList;
    }

    public static final List<C761100Tmb> LIZLLL(InfiniPackData infiniPackData) {
        C761100Tmb c761100Tmb;
        Intrinsics.checkNotNullParameter(infiniPackData, "<this>");
        List<InfiniClipOriginalData> originDataList = infiniPackData.getOriginDataList();
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(originDataList, 10));
        for (InfiniClipOriginalData infiniClipOriginalData : originDataList) {
            if (infiniClipOriginalData.getDraftDirFilePath().length() != 0 && !TextUtils.equals(infiniClipOriginalData.getDraftDirFilePath(), infiniClipOriginalData.getOriginResourcePath())) {
                c761100Tmb = new C761100Tmb(infiniClipOriginalData.getDraftDirFilePath(), LJIJI(infiniClipOriginalData.getFrom()), infiniClipOriginalData.getOriginResourcePath());
            } else {
                c761100Tmb = new C761100Tmb(infiniClipOriginalData.getOriginResourcePath(), LJIJI(infiniClipOriginalData.getFrom()), null);
            }
            arrayList.add(c761100Tmb);
        }
        return arrayList;
    }

    public static final String LJIIIIZZ(String draftFilePath) {
        Intrinsics.checkNotNullParameter(draftFilePath, "draftFilePath");
        String strLIZJ = C2268221DjV.LIZ().LIZ().getFileProvider().LIZJ(null);
        if (StringsKt__StringsJVMKt.endsWith$default(strLIZJ, "/", false, 2, null) && !StringsKt__StringsJVMKt.endsWith$default(draftFilePath, "/", false, 2, null)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(draftFilePath);
            sb.append('/');
            draftFilePath = StringBuilderCache.release(sb);
        }
        if (!StringsKt__StringsJVMKt.startsWith$default(draftFilePath, strLIZJ, false, 2, null)) {
            return null;
        }
        StringBuilder sb2 = new StringBuilder();
        int length = draftFilePath.length();
        for (int length2 = strLIZJ.length(); length2 < length && draftFilePath.charAt(length2) != '/'; length2++) {
            sb2.append(draftFilePath.charAt(length2));
        }
        String string = sb2.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    /* JADX WARN: Type inference failed for: r5v0, types: [X.0TPs] */
    public static final C750610TPs LJIILIIL(ShortVideoContext shortVideoContext) {
        final Integer forceAwemeType;
        boolean z;
        Intrinsics.checkNotNullParameter(shortVideoContext, "<this>");
        EditReportModel editReportModel = shortVideoContext.getEditReportModel();
        if (editReportModel != null) {
            forceAwemeType = editReportModel.getForceAwemeType();
        } else {
            forceAwemeType = null;
        }
        CommentVideoModel commentVideoModel = shortVideoContext.s;
        boolean z2 = false;
        if (commentVideoModel != null && commentVideoModel.getType() == 5) {
            z = true;
        } else {
            z = false;
        }
        final Boolean boolValueOf = Boolean.valueOf(z);
        ExtraSession extraSession = shortVideoContext.V3;
        if (extraSession != null && !TextUtils.isEmpty(extraSession.a)) {
            z2 = !CollectionUtils.isEmpty(C0TMS.LIZIZ((MainBusinessContext) GsonProtectorUtils.fromJson(CukaieManifest.LJ(), shortVideoContext.V3.a, MainBusinessContext.class), InteractTrackPage.TRACK_PAGE_RECORD));
        }
        final Boolean boolValueOf2 = Boolean.valueOf(z2);
        return new Object(forceAwemeType, boolValueOf, boolValueOf2) { // from class: X.0TPs

            @SerializedName("force_aweme_type")
            public final Integer LIZ;

            @SerializedName("is_replay_comment")
            public final Boolean LIZIZ;

            @SerializedName("has_business_sticker")
            public final Boolean LIZJ;

            {
                this.LIZ = forceAwemeType;
                this.LIZIZ = boolValueOf;
                this.LIZJ = boolValueOf2;
            }
        };
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [X.0TQO] */
    public static final C0TQO LJIILJJIL(CreationData creationData) {
        boolean z;
        Intrinsics.checkNotNullParameter(creationData, "<this>");
        final String shootWay = creationData.getEditReportModel().getShootWay();
        final String str = "error";
        if (shootWay == null) {
            shootWay = "error";
        }
        String enterFrom = creationData.getEditReportModel().getEnterFrom();
        if (enterFrom != null) {
            str = enterFrom;
        }
        final C0TQL c0tqlLIZIZ = LIZIZ(creationData);
        final int iLJJLIL = CreationReviewerExtKt.LJJLIL(creationData);
        final int iLJJIJIL = CreationReviewerExtKt.LJJIJIL(creationData);
        final String strLJJIL = CreationReviewerExtKt.LJJIL(creationData);
        final String strLJJIJLIJ = CreationReviewerExtKt.LJJIJLIJ(creationData);
        final Boolean boolValueOf = Boolean.valueOf(creationData.fromDraft());
        if (!CreationReviewerExtKt.LLLLZLLIL(creationData) && !CreationReviewerExtKt.LLLZ(creationData)) {
            z = false;
        } else {
            z = true;
        }
        final Boolean boolValueOf2 = Boolean.valueOf(z);
        return new C0TQP(shootWay, str, c0tqlLIZIZ, iLJJLIL, iLJJIJIL, strLJJIL, strLJJIJLIJ, boolValueOf, boolValueOf2) { // from class: X.0TQO

            @SerializedName("original")
            public final int LIZLLL;

            @SerializedName("aweme_type")
            public final int LJ;

            @SerializedName("content_type")
            public final String LJFF;

            @SerializedName("content_source")
            public final String LJI;

            @SerializedName("is_draft")
            public final Boolean LJII;

            @SerializedName("is_note")
            public final Boolean LJIIIIZZ;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(shootWay, str, c0tqlLIZIZ);
                Intrinsics.checkNotNullParameter(shootWay, "shootWay");
                Intrinsics.checkNotNullParameter(str, "enterFrom");
                this.LIZLLL = iLJJLIL;
                this.LJ = iLJJIJIL;
                this.LJFF = strLJJIL;
                this.LJI = strLJJIJLIJ;
                this.LJII = boolValueOf;
                this.LJIIIIZZ = boolValueOf2;
            }
        };
    }

    /* JADX WARN: Removed duplicated region for block: B:49:0x00ed  */
    /* JADX WARN: Type inference failed for: r7v0, types: [X.0TPr] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final X.C750600TPr LJIIJ(com.ss.android.ugc.aweme.shortvideo.infini.CreationData r19) {
        /*
            java.lang.String r0 = "<this>"
            r3 = r19
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
            X.0T3x r5 = com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt.D0(r3)
            r6 = 1
            r2 = 0
            if (r5 == 0) goto Led
            com.ss.android.ugc.aweme.shortvideo.editmodel.EditPageSlideEffectMobModel r1 = r5.rl()
            if (r1 == 0) goto Lcd
            boolean r0 = r1.isAICreationProp()
            if (r0 == 0) goto Lcd
            com.ss.android.ugc.aweme.shortvideo.editmodel.AigcInfoModel r0 = r5.getAigcInfoModel()
            com.ss.ugc.aweme.AwemeAigcStruct r1 = com.ss.android.ugc.aweme.shortvideo.editmodel.EditReportModelKt.LJIIJ(r1, r0)
        L23:
            X.0TPr r7 = new X.0TPr
            com.ss.android.ugc.aweme.shortvideo.editmodel.EditReportModel r0 = r3.getEditReportModel()
            if (r0 == 0) goto Lca
            java.lang.Integer r8 = r0.getForceAwemeType()
        L2f:
            com.ss.android.ugc.aweme.comment.model.CommentVideoModel r0 = r3.getCommentVideoModel()
            if (r0 == 0) goto Lc7
            int r4 = r0.getType()
            r0 = 5
            if (r4 != r0) goto Lc7
            r0 = 1
        L3d:
            java.lang.Boolean r9 = java.lang.Boolean.valueOf(r0)
            boolean r0 = X.C0TMS.LJIIZILJ(r3)
            if (r0 != 0) goto Lc5
            com.ss.android.ugc.aweme.shortvideo.edit.infosticker.interact.MainBusinessContext r5 = r3.getMainBusinessContext()
            r4 = 2
            com.ss.android.ugc.aweme.shortvideo.edit.infosticker.interact.InteractTrackPage r0 = com.ss.android.ugc.aweme.shortvideo.edit.infosticker.interact.InteractTrackPage.TRACK_PAGE_EDIT
            java.util.List r0 = X.C0TMS.LJIIJJI(r5, r4, r0)
            boolean r0 = com.bytedance.common.utility.collection.CollectionUtils.isEmpty(r0)
            if (r0 == 0) goto Lc5
            r0 = 0
        L59:
            java.lang.Boolean r10 = java.lang.Boolean.valueOf(r0)
            boolean r0 = com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt.LLLLLLLLLL(r3)
            if (r0 != 0) goto Lc3
            boolean r0 = com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt.LLLF(r3)
            if (r0 != 0) goto Lc3
            r0 = 0
        L6a:
            java.lang.Boolean r11 = java.lang.Boolean.valueOf(r0)
            int r0 = com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt.LJLJI(r3)
            java.lang.Integer r12 = java.lang.Integer.valueOf(r0)
            boolean r0 = com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt.LJZL(r3)
            java.lang.Boolean r13 = java.lang.Boolean.valueOf(r0)
            boolean r0 = com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt.a(r3)
            java.lang.Boolean r14 = java.lang.Boolean.valueOf(r0)
            boolean r0 = com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt.LLD(r3)
            if (r0 == 0) goto Lc1
            boolean r0 = com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt.LLLLJI(r3)
            if (r0 != 0) goto Lc1
        L92:
            java.lang.Boolean r15 = java.lang.Boolean.valueOf(r6)
            boolean r0 = com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt.LLII(r3)
            java.lang.Boolean r16 = java.lang.Boolean.valueOf(r0)
            X.0Tsv r0 = X.C2268221DjV.LIZ()
            X.0T2c r0 = r0.LJIIZILJ()
            boolean r0 = r0.LJJII(r3)
            java.lang.Boolean r17 = java.lang.Boolean.valueOf(r0)
            if (r1 == 0) goto Lbe
            int r0 = r1.aigcType
            java.lang.Integer r18 = java.lang.Integer.valueOf(r0)
            java.lang.String r2 = r1.aigcStickerId
        Lb8:
            r19 = r2
            r7.<init>(r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19)
            return r7
        Lbe:
            r18 = r2
            goto Lb8
        Lc1:
            r6 = 0
            goto L92
        Lc3:
            r0 = 1
            goto L6a
        Lc5:
            r0 = 1
            goto L59
        Lc7:
            r0 = 0
            goto L3d
        Lca:
            r8 = r2
            goto L2f
        Lcd:
            com.ss.ugc.aweme.creative.RecordSegmentStickerModel r4 = r5.Nr()
            if (r4 == 0) goto Led
            java.lang.String r0 = r4.getAigcType()
            if (r0 == 0) goto Led
            int r0 = r0.length()
            if (r0 == 0) goto Led
            com.ss.android.ugc.aweme.shortvideo.editmodel.EditPageSlideEffectMobModel r1 = r5.rl()
            com.ss.android.ugc.aweme.shortvideo.editmodel.AigcInfoModel r0 = r5.getAigcInfoModel()
            com.ss.ugc.aweme.AwemeAigcStruct r1 = com.ss.android.ugc.aweme.shortvideo.editmodel.EditReportModelKt.LJIIJJI(r4, r1, r0)
            goto L23
        Led:
            r1 = r2
            goto L23
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0TQG.LJIIJ(com.ss.android.ugc.aweme.shortvideo.infini.CreationData):X.0TPr");
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [X.0TQM] */
    public static final C0TQM LJIIL(CreationData creationData) {
        boolean z;
        final String str;
        Intrinsics.checkNotNullParameter(creationData, "<this>");
        final String shootWay = creationData.getEditReportModel().getShootWay();
        final String str2 = "error";
        if (shootWay == null) {
            shootWay = "error";
        }
        String enterFrom = creationData.getEditReportModel().getEnterFrom();
        if (enterFrom != null) {
            str2 = enterFrom;
        }
        final C0TQL c0tqlLIZIZ = LIZIZ(creationData);
        final int iLJJLIL = CreationReviewerExtKt.LJJLIL(creationData);
        final int iLJJIJIL = CreationReviewerExtKt.LJJIJIL(creationData);
        final String strLJJIL = CreationReviewerExtKt.LJJIL(creationData);
        final String strLJJIJLIJ = CreationReviewerExtKt.LJJIJLIJ(creationData);
        final Boolean boolValueOf = Boolean.valueOf(creationData.fromDraft());
        if (!CreationReviewerExtKt.LLLLZLLIL(creationData) && !CreationReviewerExtKt.LLLZ(creationData)) {
            z = false;
        } else {
            z = true;
        }
        final Boolean boolValueOf2 = Boolean.valueOf(z);
        if (CreationReviewerExtKt.LLLZZIL(creationData)) {
            str = "reedit_during_publish";
        } else if (creationData.fromDraft() && creationData.getPublishMobData().getPublishStage() == 57) {
            str = "reedit_after_publish";
        } else if (CreationReviewerExtKt.LLLIIII(creationData)) {
            str = "crash";
        } else if (CreationReviewerExtKt.LLLIIIIL(creationData)) {
            str = "draft";
        } else {
            str = LiveAudienceAvatarConfig.DEFAULT;
        }
        return new C0TQP(shootWay, str2, c0tqlLIZIZ, iLJJLIL, iLJJIJIL, strLJJIL, strLJJIJLIJ, boolValueOf, boolValueOf2, str) { // from class: X.0TQM

            @SerializedName("original")
            public final int LIZLLL;

            @SerializedName("aweme_type")
            public final int LJ;

            @SerializedName("content_type")
            public final String LJFF;

            @SerializedName("content_source")
            public final String LJI;

            @SerializedName("is_draft")
            public final Boolean LJII;

            @SerializedName("is_note")
            public final Boolean LJIIIIZZ;

            @SerializedName("start_from")
            public final String LJIIIZ;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(shootWay, str2, c0tqlLIZIZ);
                Intrinsics.checkNotNullParameter(shootWay, "shootWay");
                Intrinsics.checkNotNullParameter(str2, "enterFrom");
                this.LIZLLL = iLJJLIL;
                this.LJ = iLJJIJIL;
                this.LJFF = strLJJIL;
                this.LJI = strLJJIJLIJ;
                this.LJII = boolValueOf;
                this.LJIIIIZZ = boolValueOf2;
                this.LJIIIZ = str;
            }
        };
    }

    /* JADX WARN: Type inference failed for: r3v0, types: [X.0TQR] */
    public static final C0TQR LJIIIZ(ShortVideoContext shortVideoContext, final int i) {
        Intrinsics.checkNotNullParameter(shortVideoContext, "<this>");
        final String shootWay = shortVideoContext.getEditReportModel().getShootWay();
        final String str = "error";
        if (shootWay == null) {
            shootWay = "error";
        }
        String enterFrom = shortVideoContext.getEditReportModel().getEnterFrom();
        if (enterFrom != null) {
            str = enterFrom;
        }
        final C0TQL c0tqlLIZ = LIZ(shortVideoContext);
        return new C0TQP(shootWay, str, c0tqlLIZ, i) { // from class: X.0TQR

            @SerializedName("choose_scene")
            public final int LIZLLL;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(shootWay, str, c0tqlLIZ);
                Intrinsics.checkNotNullParameter(shootWay, "shootWay");
                Intrinsics.checkNotNullParameter(str, "enterFrom");
                this.LIZLLL = i;
            }
        };
    }

    public static final List<C0TQU> LJFF(CreationData creationData, boolean z, boolean z2) {
        Intrinsics.checkNotNullParameter(creationData, "<this>");
        List<InfiniPackData> packData = creationData.getEditorData().getPackData();
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(packData, 10));
        Iterator<T> it = packData.iterator();
        while (it.hasNext()) {
            arrayList.add(LJ((InfiniPackData) it.next(), z, z2));
        }
        return arrayList;
    }

    public static final C0TQU LJ(InfiniPackData infiniPackData, boolean z, boolean z2) {
        ArrayList arrayList;
        ArrayList arrayList2;
        InfiniPackLivePhotoData livePhotoData;
        String uuid = infiniPackData.getUuid();
        String strLJIJ = LJIJ(infiniPackData.getMode());
        String nleString = infiniPackData.getNleString();
        if (nleString == null) {
            nleString = "error";
        }
        List<C761100Tmb> listLIZLLL = LIZLLL(infiniPackData);
        Integer numValueOf = null;
        if (z) {
            arrayList = new ArrayList();
            String outputPath = C0TGL.LIZJ(infiniPackData).getOutputPath();
            if (outputPath.length() > 0) {
                arrayList.add(new C761100Tmb(outputPath, "compile", null));
            }
            String outputPath2 = C0TGL.LIZJ(infiniPackData).getLowVersionData().getOutputPath();
            if (outputPath2.length() > 0) {
                arrayList.add(new C761100Tmb(outputPath2, "compile", null));
            }
            String outputPath3 = C0TGL.LIZ(infiniPackData).getOutputPath();
            if (outputPath3.length() > 0) {
                arrayList.add(new C761100Tmb(outputPath3, "compile", null));
            }
        } else {
            arrayList = null;
        }
        if (z2) {
            arrayList2 = new ArrayList();
            UploadData.Video videoLIZJ = C0TGL.LIZJ(infiniPackData);
            if (videoLIZJ.getVideoId().length() > 0) {
                arrayList2.add(new C1898780zOz(videoLIZJ.getOutputPath(), videoLIZJ.getVideoId()));
            }
            UploadData.Image lowVersionData = C0TGL.LIZJ(infiniPackData).getLowVersionData();
            if (lowVersionData.getUploadTosKey().length() > 0) {
                arrayList2.add(new C1898780zOz(lowVersionData.getOutputPath(), lowVersionData.getUploadTosKey()));
            }
            UploadData.Image imageLIZ = C0TGL.LIZ(infiniPackData);
            if (imageLIZ.getUploadTosKey().length() > 0) {
                arrayList2.add(new C1898780zOz(imageLIZ.getOutputPath(), imageLIZ.getUploadTosKey()));
            }
        } else {
            arrayList2 = null;
        }
        Boolean boolValueOf = Boolean.valueOf(InfiniPackDataReviewerExtKt.LJJJJLL(infiniPackData));
        if (InfiniPackDataReviewerExtKt.LJJJJLL(infiniPackData) && (livePhotoData = infiniPackData.getLivePhotoData()) != null) {
            numValueOf = Integer.valueOf(livePhotoData.getMode());
        }
        return new C0TQU(uuid, strLJIJ, nleString, listLIZLLL, arrayList, arrayList2, new C0TQT(boolValueOf, numValueOf));
    }

    public static List LJII(List list, boolean z, boolean z2, int i) {
        if ((i & 1) != 0) {
            z = false;
        }
        if ((i & 2) != 0) {
            z2 = false;
        }
        Intrinsics.checkNotNullParameter(list, "<this>");
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(LJ((InfiniPackData) it.next(), z, z2));
        }
        return arrayList;
    }

    /* JADX WARN: Type inference failed for: r8v0, types: [X.0TQN] */
    public static final C0TQN LJIILL(CreationData creationData, final String publishId, C0TQH from, final int i, final String publisherName) {
        boolean z;
        final String str;
        Intrinsics.checkNotNullParameter(creationData, "<this>");
        Intrinsics.checkNotNullParameter(publishId, "publishId");
        Intrinsics.checkNotNullParameter(from, "from");
        Intrinsics.checkNotNullParameter(publisherName, "publisherName");
        final String shootWay = creationData.getEditReportModel().getShootWay();
        if (shootWay == null) {
            shootWay = "error";
        }
        final String enterFrom = creationData.getEditReportModel().getEnterFrom();
        if (enterFrom == null) {
            enterFrom = "error";
        }
        final C0TQL c0tqlLIZIZ = LIZIZ(creationData);
        final int iLJJLIL = CreationReviewerExtKt.LJJLIL(creationData);
        final int iLJJIJIL = CreationReviewerExtKt.LJJIJIL(creationData);
        final String strLJJIL = CreationReviewerExtKt.LJJIL(creationData);
        final String strLJJIJLIJ = CreationReviewerExtKt.LJJIJLIJ(creationData);
        boolean zFromDraft = creationData.fromDraft();
        final boolean zAreEqual = Intrinsics.areEqual(creationData.getQuickStoryModel().is24Story(), Boolean.TRUE);
        if (!CreationReviewerExtKt.LLLLZLLIL(creationData) && !CreationReviewerExtKt.LLLZ(creationData)) {
            z = false;
        } else {
            z = true;
        }
        int i2 = C0TMJ.LIZJ[from.LIZ.ordinal()];
        final String str2 = "not_start";
        if (i2 != 1) {
            if (i2 != 2) {
                if (i2 == 3) {
                    str = "not_start";
                } else {
                    throw new NoWhenBranchMatchedException();
                }
            } else {
                str = "publish_page";
            }
        } else {
            str = "edit_page";
        }
        switch (C0TMJ.LIZLLL[from.LIZIZ.ordinal()]) {
            case 1:
                str2 = "auto_retry";
                break;
            case 2:
                str2 = "app_restart_auto_retry";
                break;
            case 3:
                str2 = "notification_auto_retry";
                break;
            case 4:
                str2 = "user_retry";
                break;
            case 5:
                str2 = "dynamic_publish_page";
                break;
            case 6:
                str2 = "edit_page_normal";
                break;
            case 7:
                str2 = "edit_page_story";
                break;
            case 8:
                str2 = "publish_page_normal";
                break;
            case 9:
                str2 = "publish_page_story";
                break;
            case 10:
                str2 = "edit_aweme";
                break;
            case 11:
                str2 = "xigua";
                break;
            case 12:
                str2 = "draft";
                break;
            case 13:
                str2 = "origin_text";
                break;
            case 14:
                str2 = "outer";
                break;
            case 15:
                break;
            default:
                throw new NoWhenBranchMatchedException();
        }
        final Boolean boolValueOf = Boolean.valueOf(zFromDraft);
        final Boolean boolValueOf2 = Boolean.valueOf(z);
        return new C0TQP(shootWay, enterFrom, c0tqlLIZIZ, iLJJLIL, iLJJIJIL, strLJJIL, strLJJIJLIJ, boolValueOf, boolValueOf2, zAreEqual, publishId, i, publisherName, str, str2) { // from class: X.0TQN

            @SerializedName("original")
            public final int LIZLLL;

            @SerializedName("aweme_type")
            public final int LJ;

            @SerializedName("content_type")
            public final String LJFF;

            @SerializedName("content_source")
            public final String LJI;

            @SerializedName("is_draft")
            public final Boolean LJII;

            @SerializedName("is_note")
            public final Boolean LJIIIIZZ;

            @SerializedName("is_story")
            public final boolean LJIIIZ;

            @SerializedName("publish_id")
            public final String LJIIJ;

            @SerializedName("publish_type")
            public final int LJIIJJI;

            @SerializedName("publisher_name")
            public final String LJIIL;

            @SerializedName("pre_start_from")
            public final String LJIILIIL;

            @SerializedName("real_start_from")
            public final String LJIILJJIL;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(shootWay, enterFrom, c0tqlLIZIZ);
                Intrinsics.checkNotNullParameter(shootWay, "shootWay");
                Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
                this.LIZLLL = iLJJLIL;
                this.LJ = iLJJIJIL;
                this.LJFF = strLJJIL;
                this.LJI = strLJJIJLIJ;
                this.LJII = boolValueOf;
                this.LJIIIIZZ = boolValueOf2;
                this.LJIIIZ = zAreEqual;
                this.LJIIJ = publishId;
                this.LJIIJJI = i;
                this.LJIIL = publisherName;
                this.LJIILIIL = str;
                this.LJIILJJIL = str2;
            }
        };
    }
}
