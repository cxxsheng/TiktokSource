package X;

import com.ss.android.ugc.aweme.photo.publish.AwemePermissionModifierTag;
import com.ss.android.ugc.aweme.services.publish.PublishOutput;
import com.ss.android.ugc.aweme.shortvideo.VideoPublishEditModelExtKt;
import com.ss.android.ugc.aweme.shortvideo.edit.MicroAppModel;
import com.ss.android.ugc.aweme.shortvideo.edit.infosticker.interact.MainBusinessContext;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditMusicModel;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationStoryPublishExtKt;
import com.ss.android.ugc.aweme.shortvideo.mob.dataadapter.provider.EditModelDataProvider;
import com.ss.android.ugc.aweme.shortvideo.mob.dataadapter.provider.InfiniCreationDataProvider;
import com.ss.android.ugc.aweme.shortvideo.model.AnchorNoteModel;
import com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.PublishData;
import com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.impl.CreationDataPublishData;
import com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.impl.EditModelPublishData;
import com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.utils.UnsupportedBranchException;
import com.ss.android.ugc.aweme.shortvideo.publish.pageparams.reeditmedia.ReeditData;
import com.ss.android.ugc.aweme.shortvideo.ui.update.EditAwemeModel;
import com.ss.android.ugc.aweme.shortvideo.util.AnchorStage;
import com.ss.android.ugc.tools.utils.MobUtilsKt;
import java.io.Serializable;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0TEN, reason: invalid class name */
/* loaded from: classes11.dex */
public final class C0TEN {
    public static final EditAwemeModel LJIIIIZZ(ReeditData reeditData) {
        Intrinsics.checkNotNullParameter(reeditData, "<this>");
        Serializable serializable = reeditData.i;
        if (serializable instanceof EditAwemeModel) {
            return (EditAwemeModel) serializable;
        }
        return null;
    }

    public static final boolean LIZLLL(PublishData publishData) {
        Intrinsics.checkNotNullParameter(publishData, "<this>");
        if (publishData instanceof EditModelPublishData) {
            ((EditModelPublishData) publishData).getEditModel();
            return false;
        }
        if (publishData instanceof CreationDataPublishData) {
            return CreationStoryPublishExtKt.LIZ(((CreationDataPublishData) publishData).getCreationData(), true);
        }
        throw new IllegalStateException();
    }

    public static final AnchorNoteModel LJ(PublishData publishData) {
        Intrinsics.checkNotNullParameter(publishData, "<this>");
        if (publishData instanceof EditModelPublishData) {
            return ((EditModelPublishData) publishData).getEditModel().getAnchorNoteModel();
        }
        if (publishData instanceof CreationDataPublishData) {
            return ((CreationDataPublishData) publishData).getCreationData().getAnchorNoteModel();
        }
        throw new IllegalStateException();
    }

    public static final String LJFF(PublishData publishData) {
        Intrinsics.checkNotNullParameter(publishData, "<this>");
        if (publishData instanceof EditModelPublishData) {
            return ((EditModelPublishData) publishData).getEditModel().awemeId;
        }
        if (publishData instanceof CreationDataPublishData) {
            return ((CreationDataPublishData) publishData).getCreationData().getPublishMobData().getAwemeId();
        }
        throw new IllegalStateException();
    }

    public static final C738400Sr5 LJI(PublishData publishData) {
        Intrinsics.checkNotNullParameter(publishData, "<this>");
        if (publishData instanceof EditModelPublishData) {
            return C738390Sr4.LJ(((EditModelPublishData) publishData).getEditModel());
        }
        if (publishData instanceof CreationDataPublishData) {
            return C738390Sr4.LIZLLL(((CreationDataPublishData) publishData).getCreationData());
        }
        throw new IllegalStateException();
    }

    public static final String LJII(PublishData publishData) {
        Intrinsics.checkNotNullParameter(publishData, "<this>");
        if (publishData instanceof EditModelPublishData) {
            return VideoPublishEditModelExtKt.LJIL(((EditModelPublishData) publishData).getEditModel());
        }
        if (publishData instanceof CreationDataPublishData) {
            return CreationReviewerExtKt.LJJIL(((CreationDataPublishData) publishData).getCreationData());
        }
        throw new IllegalStateException();
    }

    public static final EditMusicModel LJIIIZ(PublishData publishData) {
        Intrinsics.checkNotNullParameter(publishData, "<this>");
        if (publishData instanceof EditModelPublishData) {
            EditMusicModel editMusicModel = ((EditModelPublishData) publishData).getEditModel().getEditMusicModel();
            Intrinsics.checkNotNullExpressionValue(editMusicModel, "getEditMusicModel(...)");
            return editMusicModel;
        }
        if (publishData instanceof CreationDataPublishData) {
            return ((CreationDataPublishData) publishData).getCreationData().getEditorData().getAudioData().getMusicModel();
        }
        throw new IllegalStateException();
    }

    public static final MainBusinessContext LJIIJ(PublishData publishData) {
        Intrinsics.checkNotNullParameter(publishData, "<this>");
        if (publishData instanceof EditModelPublishData) {
            return ((EditModelPublishData) publishData).getEditModel().getMainBusinessContext();
        }
        if (publishData instanceof CreationDataPublishData) {
            return ((CreationDataPublishData) publishData).getCreationData().getMainBusinessContext();
        }
        throw new IllegalStateException();
    }

    public static final String LJIIJJI(PublishData publishData) {
        Intrinsics.checkNotNullParameter(publishData, "<this>");
        if (publishData instanceof EditModelPublishData) {
            return ((EditModelPublishData) publishData).getEditModel().getMainBusinessData();
        }
        if (publishData instanceof CreationDataPublishData) {
            return ((CreationDataPublishData) publishData).getCreationData().getMainBusinessData();
        }
        throw new IllegalStateException();
    }

    public static final String LJIIL(PublishData publishData) {
        Intrinsics.checkNotNullParameter(publishData, "<this>");
        if (publishData instanceof EditModelPublishData) {
            return ((EditModelPublishData) publishData).getEditModel().musicId;
        }
        if (publishData instanceof CreationDataPublishData) {
            return ((CreationDataPublishData) publishData).getCreationData().getEditorData().getAudioData().getMusicId();
        }
        throw new IllegalStateException();
    }

    public static final String LJIILIIL(PublishData publishData) {
        Intrinsics.checkNotNullParameter(publishData, "<this>");
        if (publishData instanceof EditModelPublishData) {
            return ((EditModelPublishData) publishData).getEditModel().getStickers();
        }
        if (publishData instanceof CreationDataPublishData) {
            return CreationReviewerExtKt.LJJJLL(((CreationDataPublishData) publishData).getCreationData());
        }
        throw new IllegalStateException();
    }

    public static final Pair<Integer, Integer> LJIILJJIL(PublishData publishData) {
        Intrinsics.checkNotNullParameter(publishData, "<this>");
        if (publishData instanceof EditModelPublishData) {
            return MobUtilsKt.LJJLIIIJ(((EditModelPublishData) publishData).getEditModel());
        }
        if (publishData instanceof CreationDataPublishData) {
            C711530Roq mediaCount = ((CreationDataPublishData) publishData).getCreationData().getEditorData().getMediaCount();
            return new Pair<>(Integer.valueOf(mediaCount.LIZ), Integer.valueOf(mediaCount.LIZIZ));
        }
        throw new IllegalStateException();
    }

    public static final boolean LJIILL(PublishData publishData) {
        Intrinsics.checkNotNullParameter(publishData, "<this>");
        if (publishData instanceof EditModelPublishData) {
            return ((EditModelPublishData) publishData).getEditModel().isEditAwemeMode();
        }
        if (publishData instanceof CreationDataPublishData) {
            return ((CreationDataPublishData) publishData).getCreationData().getPublishMobData().isEditAwemeAfterPublish();
        }
        throw new IllegalStateException();
    }

    public static final boolean LJIILLIIL(PublishData publishData) throws UnsupportedBranchException {
        Intrinsics.checkNotNullParameter(publishData, "<this>");
        if (!(publishData instanceof EditModelPublishData)) {
            if (publishData instanceof CreationDataPublishData) {
                CreationData creationData = ((CreationDataPublishData) publishData).getCreationData();
                if (CreationReviewerExtKt.LLZZZIL(creationData) && !C2268221DjV.LIZ().LJIIZILJ().LJJII(creationData)) {
                    return true;
                }
                return false;
            }
            throw new IllegalStateException();
        }
        ((EditModelPublishData) publishData).getEditModel();
        throw new UnsupportedBranchException();
    }

    public static final boolean LJIIZILJ(PublishData publishData) {
        Intrinsics.checkNotNullParameter(publishData, "<this>");
        if (publishData instanceof EditModelPublishData) {
            ((EditModelPublishData) publishData).getEditModel();
            return false;
        }
        if (publishData instanceof CreationDataPublishData) {
            return C0TEH.LIZ(((CreationDataPublishData) publishData).getCreationData());
        }
        throw new IllegalStateException();
    }

    public static final InterfaceC744940T3x LIZJ(PublishData publishData) {
        Intrinsics.checkNotNullParameter(publishData, "<this>");
        if (publishData instanceof EditModelPublishData) {
            return new EditModelDataProvider(((EditModelPublishData) publishData).getEditModel());
        }
        if (publishData instanceof CreationDataPublishData) {
            CreationData creationData = ((CreationDataPublishData) publishData).getCreationData();
            C0T4E businessType = publishData.getBusinessType();
            if (businessType instanceof C0T52) {
                publishData.getBusinessType().getClass();
                return new InfiniCreationDataProvider(creationData);
            }
            if (businessType instanceof C0T4G) {
                if (publishData.getBusinessType().LIZIZ && creationData.getEditorData().getPackData().isEmpty()) {
                    return new InfiniCreationDataProvider(creationData);
                }
                return new C749120TJz(creationData, 0);
            }
            if (businessType instanceof C0T53) {
                publishData.getBusinessType().getClass();
                return new InfiniCreationDataProvider(creationData);
            }
            throw new NoWhenBranchMatchedException();
        }
        throw new IllegalStateException();
    }

    public static final PublishOutput LJIJJLI(PublishData publishData) {
        String appId;
        Intrinsics.checkNotNullParameter(publishData, "<this>");
        if (publishData instanceof EditModelPublishData) {
            return C0TES.LIZ(((EditModelPublishData) publishData).getEditModel());
        }
        if (publishData instanceof CreationDataPublishData) {
            CreationData creationData = ((CreationDataPublishData) publishData).getCreationData();
            Intrinsics.checkNotNullParameter(creationData, "<this>");
            String creationId = creationData.getEditContextModel().getCreationId();
            String creationId2 = creationData.getEditContextModel().getCreationId();
            String musicId = creationData.getEditorData().getAudioData().getMusicId();
            boolean zIsCommerceMusic = creationData.getEditorData().getAudioData().getMusicModel().isCommerceMusic();
            boolean zIsOriginalSound = creationData.getEditorData().getAudioData().getMusicModel().isOriginalSound();
            String strLJJIJIIJI = CreationReviewerExtKt.LJJIJIIJI(creationData);
            MicroAppModel microAppModel = creationData.getMiniAppModel().getMicroAppModel();
            if (microAppModel != null) {
                appId = microAppModel.getAppId();
            } else {
                appId = null;
            }
            return new PublishOutput(creationId, creationId2, musicId, zIsCommerceMusic, zIsOriginalSound, strLJJIJIIJI, null, null, null, appId);
        }
        throw new IllegalStateException();
    }

    public static final void LJIJ(PublishData publishData, String str) {
        Intrinsics.checkNotNullParameter(publishData, "<this>");
        if (publishData instanceof EditModelPublishData) {
            ((EditModelPublishData) publishData).getEditModel().setMainBusinessData(str);
        } else {
            if (publishData instanceof CreationDataPublishData) {
                ((CreationDataPublishData) publishData).getCreationData().setMainBusinessData(str);
                return;
            }
            throw new IllegalStateException();
        }
    }

    public static final void LJIJI(PublishData publishData, int i) {
        Intrinsics.checkNotNullParameter(publishData, "<this>");
        if (publishData instanceof EditModelPublishData) {
            ((EditModelPublishData) publishData).getEditModel().mentionEditTextLength = i;
        } else {
            if (publishData instanceof CreationDataPublishData) {
                ((CreationDataPublishData) publishData).getCreationData().getPublishMobData().setMentionEditTextLength(i);
                return;
            }
            throw new IllegalStateException();
        }
    }

    public static final void LIZIZ(PublishData publishData, PublishData publishData2) {
        Intrinsics.checkNotNullParameter(publishData, "<this>");
        if (!(publishData instanceof CreationDataPublishData) || !(publishData2 instanceof CreationDataPublishData)) {
            return;
        }
        CreationDataPublishData creationDataPublishData = (CreationDataPublishData) publishData;
        CreationDataPublishData creationDataPublishData2 = (CreationDataPublishData) publishData2;
        creationDataPublishData.getCreationData().setEditorData(creationDataPublishData2.getCreationData().getEditorData());
        creationDataPublishData.getCreationData().setEditPermissionModel(creationDataPublishData2.getCreationData().getEditPermissionModel(), AwemePermissionModifierTag.COPY_FROM_EDIT_FOR_PASS);
        creationDataPublishData.getCreationData().setPublishModel(creationDataPublishData2.getCreationData().getPublishModel());
        if (creationDataPublishData.getCreationData().getEditorData().getProjectStickerData().getFlashMobStickerStruct() == null) {
            creationDataPublishData.getCreationData().getEditReportModel().setFlashMobStruct(null);
        }
    }

    public static final void LIZ(PublishData publishData, AnchorStage type, String msg, C0TKL c0tkl) {
        Intrinsics.checkNotNullParameter(publishData, "<this>");
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(msg, "msg");
        if (publishData instanceof EditModelPublishData) {
            C0TKI.LIZIZ(((EditModelPublishData) publishData).getEditModel(), type, msg, c0tkl);
        } else {
            if (publishData instanceof CreationDataPublishData) {
                C0TKI.LIZJ(((CreationDataPublishData) publishData).getCreationData(), type, msg, c0tkl);
                return;
            }
            throw new IllegalStateException();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:107:0x02b3  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x012a A[EDGE_INSN: B:131:0x012a->B:35:0x012a BREAK  A[LOOP:1: B:23:0x00e7->B:136:0x00e7]] */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0173  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0190  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x01ac  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x01b6  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x01bf  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x01e0  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x01f6  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0210  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0238  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x023b  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0259  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x025d  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0264  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x026e  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0272  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final com.ss.android.ugc.aweme.services.publish.ExtensionMisc LJIJJ(final com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.PublishData r36, com.ss.android.ugc.aweme.shortvideo.ui.common.utils.PublishExtensionComponent r37, com.ss.android.ugc.aweme.services.publish.ExtensionDataRepo r38, X.C0TMA r39, com.ss.android.ugc.aweme.utils.AnchorChecker r40) throws com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.utils.UnsupportedBranchException {
        /*
            Method dump skipped, instructions count: 764
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0TEN.LJIJJ(com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.PublishData, com.ss.android.ugc.aweme.shortvideo.ui.common.utils.PublishExtensionComponent, com.ss.android.ugc.aweme.services.publish.ExtensionDataRepo, X.0TMA, com.ss.android.ugc.aweme.utils.AnchorChecker):com.ss.android.ugc.aweme.services.publish.ExtensionMisc");
    }
}
