package X;

import android.text.TextUtils;
import com.ss.android.ugc.aweme.discover.model.TaskMentionedUser;
import com.ss.android.ugc.aweme.draft.model.CutSameEditData;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt;
import com.ss.android.ugc.aweme.shortvideo.model.VideoBindMaterial;
import com.ss.android.ugc.aweme.shortvideo.view.HashTagMentionEditText;
import com.ss.android.ugc.aweme.shortvideo.view.MentionEditText;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0TSP, reason: invalid class name */
/* loaded from: classes11.dex */
public final class C0TSP {
    /* JADX WARN: Can't wrap try/catch for region: R(11:14|(1:47)(1:18)|(1:52)(2:(1:26)(1:23)|(2:57|56)(1:53))|27|(1:31)|49|32|35|(1:59)(4:55|39|(3:41|(1:63)(2:45|61)|46)|60)|56|12) */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x0055, code lost:
    
        r4 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x0056, code lost:
    
        com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, "c.s.a.u.aw.sho.uti.com218", "gcom7testi", "java/lang/Throwable", com.bytedance.common.profilesdk.ProfileManager.VERSION);
        r0 = null;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.util.List LIZ(java.util.List r10) {
        /*
            r6 = 1
            if (r10 == 0) goto Le
            boolean r0 = r10.isEmpty()
            if (r0 != 0) goto Le
            r0 = 0
        La:
            r9 = 0
            if (r0 == 0) goto L10
            return r9
        Le:
            r0 = 1
            goto La
        L10:
            java.util.ArrayList r5 = new java.util.ArrayList
            r5.<init>()
            kotlin.jvm.internal.Intrinsics.checkNotNull(r10)
            java.util.Iterator r8 = r10.iterator()
        L1c:
            boolean r0 = r8.hasNext()
            if (r0 == 0) goto L82
            java.lang.Object r1 = r8.next()
            com.ss.android.ugc.aweme.editSticker.model.StickerItemModel r1 = (com.ss.android.ugc.aweme.editSticker.model.StickerItemModel) r1
            if (r1 == 0) goto L80
            boolean r0 = r1.isTextSticker()
            if (r0 != r6) goto L80
            r0 = 1
        L31:
            if (r0 != 0) goto L41
            if (r1 == 0) goto L3f
            boolean r0 = r1.isTextTemplateSticker()
            if (r0 != r6) goto L3f
            r0 = 1
        L3c:
            if (r0 != 0) goto L41
            goto L1c
        L3f:
            r0 = 0
            goto L3c
        L41:
            com.google.gson.Gson r2 = com.ss.android.ugc.tools.CukaieManifest.LJ()
            java.lang.String r7 = ""
            if (r1 == 0) goto L4d
            java.lang.String r1 = r1.extra
            if (r1 != 0) goto L4e
        L4d:
            r1 = r7
        L4e:
            java.lang.Class<com.ss.android.ugc.aweme.shortvideo.edit.model.SimpleTextStickerData> r0 = com.ss.android.ugc.aweme.shortvideo.edit.model.SimpleTextStickerData.class
            java.lang.Object r0 = r2.fromJson(r1, r0)     // Catch: java.lang.Throwable -> L55
            goto L62
        L55:
            r4 = move-exception
            java.lang.String r3 = "c.s.a.u.aw.sho.uti.com218"
            java.lang.String r2 = "gcom7testi"
            java.lang.String r1 = "java/lang/Throwable"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
            r0 = r9
        L62:
            com.ss.android.ugc.aweme.shortvideo.edit.model.SimpleTextStickerData r0 = (com.ss.android.ugc.aweme.shortvideo.edit.model.SimpleTextStickerData) r0
            if (r0 == 0) goto L1c
            java.lang.String[] r4 = r0.getTextStrAry()
            if (r4 == 0) goto L1c
            int r3 = r4.length
            r2 = 0
        L6e:
            if (r2 >= r3) goto L1c
            r1 = r4[r2]
            if (r1 == 0) goto L7d
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r7)
            if (r0 != 0) goto L7d
            r5.add(r1)
        L7d:
            int r2 = r2 + 1
            goto L6e
        L80:
            r0 = 0
            goto L31
        L82:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0TSP.LIZ(java.util.List):java.util.List");
    }

    @JvmStatic
    public static final VideoBindMaterial LIZJ(CreationData creationData, HashTagMentionEditText hashTagMentionEditText) {
        String cutSameMvId;
        if (creationData == null) {
            return null;
        }
        VideoBindMaterial videoBindMaterial = new VideoBindMaterial();
        String str = "";
        if (CreationReviewerExtKt.LJJIJIIJI(creationData) != null && !Intrinsics.areEqual(CreationReviewerExtKt.LJJIJIIJI(creationData), "")) {
            ArrayList arrayList = new ArrayList();
            arrayList.add(CreationReviewerExtKt.LJJIJIIJI(creationData));
            videoBindMaterial.setStickerIds(arrayList);
        }
        if (creationData.getCutSameEditData() != null) {
            ArrayList arrayList2 = new ArrayList();
            CutSameEditData cutSameEditData = creationData.getCutSameEditData();
            if (cutSameEditData != null && (cutSameMvId = cutSameEditData.getCutSameMvId()) != null) {
                str = cutSameMvId;
            }
            arrayList2.add(str);
            videoBindMaterial.setMvIds(arrayList2);
        }
        videoBindMaterial.setDuetId(creationData.getEditDuetModel().getDuetOrigin());
        List<String> listLIZ = LIZ(CreationReviewerExtKt.p0(creationData));
        if (listLIZ != null) {
            videoBindMaterial.setStickerTextList(listLIZ);
        }
        LIZLLL(hashTagMentionEditText, videoBindMaterial);
        return videoBindMaterial;
    }

    public static void LIZLLL(HashTagMentionEditText hashTagMentionEditText, VideoBindMaterial videoBindMaterial) {
        MentionEditText.MentionSpan[] mentionText;
        boolean z;
        if (hashTagMentionEditText != null && (mentionText = hashTagMentionEditText.getMentionText()) != null) {
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            for (MentionEditText.MentionSpan mentionSpan : mentionText) {
                if (mentionSpan != null && !TextUtils.isEmpty(mentionSpan.b)) {
                    int i = mentionSpan.c;
                    if (i == 0) {
                        TaskMentionedUser taskMentionedUser = new TaskMentionedUser();
                        taskMentionedUser.setNickname(mentionSpan.b);
                        taskMentionedUser.setSecUid(mentionSpan.g);
                        arrayList2.add(taskMentionedUser);
                    } else if (i == 1) {
                        String str = mentionSpan.b;
                        Intrinsics.checkNotNullExpressionValue(str, "getText(...)");
                        arrayList.add(str);
                    }
                }
            }
            if (arrayList.size() > 0) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                videoBindMaterial.setChallengeNames(arrayList);
            }
            if (arrayList2.size() > 0) {
                videoBindMaterial.setMentionedUsers(arrayList2);
            }
        }
    }

    @JvmStatic
    public static final VideoBindMaterial LIZIZ(VideoPublishEditModel videoPublishEditModel, HashTagMentionEditText hashTagMentionEditText) {
        List<String> listLIZ;
        String cutSameMvId;
        if (videoPublishEditModel == null) {
            return null;
        }
        VideoBindMaterial videoBindMaterial = new VideoBindMaterial();
        String str = "";
        if (videoPublishEditModel.getStickers() != null && !Intrinsics.areEqual(videoPublishEditModel.getStickers(), "")) {
            ArrayList arrayList = new ArrayList();
            arrayList.add(videoPublishEditModel.getStickers());
            videoBindMaterial.setStickerIds(arrayList);
        }
        String str2 = videoPublishEditModel.musicId;
        if (str2 != null && !Intrinsics.areEqual(str2, "")) {
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(videoPublishEditModel.musicId);
            videoBindMaterial.setMusicIds(arrayList2);
        }
        if (videoPublishEditModel.isCutSameVideoType()) {
            ArrayList arrayList3 = new ArrayList();
            CutSameEditData cutSameEditData = videoPublishEditModel.getCutSameEditData();
            if (cutSameEditData != null && (cutSameMvId = cutSameEditData.getCutSameMvId()) != null) {
                str = cutSameMvId;
            }
            arrayList3.add(str);
            videoBindMaterial.setMvIds(arrayList3);
        } else if (videoPublishEditModel.uploadMiscInfoStruct != null) {
            ArrayList arrayList4 = new ArrayList();
            String str3 = videoPublishEditModel.uploadMiscInfoStruct.mvThemeId;
            if (str3 != null) {
                str = str3;
            }
            arrayList4.add(str);
            videoBindMaterial.setMvIds(arrayList4);
        }
        videoBindMaterial.setDuetId(videoPublishEditModel.getEditDuetModel().getDuetOrigin());
        if (videoPublishEditModel.hasInfoStickers() && (listLIZ = LIZ(videoPublishEditModel.infoStickerModel.stickers)) != null) {
            videoBindMaterial.setStickerTextList(listLIZ);
        }
        LIZLLL(hashTagMentionEditText, videoBindMaterial);
        return videoBindMaterial;
    }
}
