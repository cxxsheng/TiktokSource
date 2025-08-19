package X;

import com.ss.android.ugc.aweme.comment.model.CommentVideoModel;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoEditPageMobHelper;
import com.ss.android.ugc.aweme.sticker.delegate.IEditDataDelegate;
import com.ss.android.ugc.gamora.editor.v2.sticker.interact2.business.sticker.reply.helper.ReplyStickerMobHelper;
import com.ss.android.ugc.gamora.editor.v2.sticker.interact2.business.sticker.tag.TagPanelApi;
import com.ss.android.ugc.gamora.editor.v2.sticker.service.EditStickerServiceComponent;
import com.ss.android.ugc.tools.sticker.manager.BaseSticker;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Spr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C737640Spr implements InterfaceC736600SoB {
    public final /* synthetic */ EditStickerServiceComponent a;

    @Override // X.InterfaceC736600SoB
    public final void LJLLLLLL() {
    }

    public C737640Spr(EditStickerServiceComponent editStickerServiceComponent) {
        this.a = editStickerServiceComponent;
    }

    @Override // X.InterfaceC736600SoB
    public final void LLJLIL(BaseSticker baseSticker, String str) {
        C721720SCp.LIZJ(baseSticker, str);
    }

    @Override // X.InterfaceC736600SoB
    public final void LLLLLJIL(BaseSticker baseSticker, String str) {
        C721720SCp.LIZIZ(baseSticker, str);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.InterfaceC736600SoB
    public final void LJZL(int i, BaseSticker baseSticker, String packUuid) {
        CommentVideoModel commentVideoModelCopy;
        String str;
        Intrinsics.checkNotNullParameter(packUuid, "packUuid");
        String str2 = null;
        if (baseSticker instanceof C733480Sj9) {
            ((C0SZ4) this.a.d.getValue()).PK0((C733480Sj9) baseSticker);
        } else if (baseSticker instanceof C734880SlP) {
            ((InterfaceC737810Sq8) this.a.e.getValue()).PW((C734880SlP) baseSticker);
        } else if (baseSticker instanceof C737070Sow) {
            IEditDataDelegate iEditDataDelegateLIZLLL = this.a.jy().LIZLLL();
            CommentVideoModel commentVideoModel = this.a.jy().LIZLLL().getCommentVideoModel();
            if (commentVideoModel != null && (commentVideoModelCopy = commentVideoModel.copy(commentVideoModel.userId, commentVideoModel.userName, commentVideoModel.userAvatar, commentVideoModel.commentMsg, commentVideoModel.commentId, commentVideoModel.awemeId, commentVideoModel.replyId, commentVideoModel.replyToReplyId, commentVideoModel.channelId, commentVideoModel.enterMethod, commentVideoModel.emoji, commentVideoModel.commentRelationTag, commentVideoModel.commentSelf, 0, commentVideoModel.followStatus, commentVideoModel.followerStatus, commentVideoModel.type, commentVideoModel.title, commentVideoModel.coverImage, commentVideoModel.awemeType, commentVideoModel.publishInCommentPanel, commentVideoModel.replyAwemeId, commentVideoModel.secUserId, commentVideoModel.replyAwemeVersion, commentVideoModel.commentContent, commentVideoModel.commentTextExtraList, commentVideoModel.questionReplyAuthorList, commentVideoModel.totalReplyCount, commentVideoModel.replyToCommentSource, commentVideoModel.clusterID)) != null) {
                EditStickerServiceComponent editStickerServiceComponent = this.a;
                CommentVideoModel commentVideoModel2 = editStickerServiceComponent.jy().LIZLLL().getCommentVideoModel();
                Intrinsics.checkNotNull(commentVideoModel2);
                commentVideoModelCopy.setX(commentVideoModel2.getX());
                CommentVideoModel commentVideoModel3 = editStickerServiceComponent.jy().LIZLLL().getCommentVideoModel();
                Intrinsics.checkNotNull(commentVideoModel3);
                commentVideoModelCopy.setY(commentVideoModel3.getY());
                CommentVideoModel commentVideoModel4 = editStickerServiceComponent.jy().LIZLLL().getCommentVideoModel();
                Intrinsics.checkNotNull(commentVideoModel4);
                commentVideoModelCopy.setScale(commentVideoModel4.getScale());
                CommentVideoModel commentVideoModel5 = editStickerServiceComponent.jy().LIZLLL().getCommentVideoModel();
                Intrinsics.checkNotNull(commentVideoModel5);
                commentVideoModelCopy.setRotate(commentVideoModel5.getRotate());
                commentVideoModelCopy.setDeleted(true);
            } else {
                commentVideoModelCopy = null;
            }
            iEditDataDelegateLIZLLL.LJLLLLLL(commentVideoModelCopy);
            ReplyStickerMobHelper.LIZ();
        } else if (baseSticker instanceof C733600SjL) {
            ((InterfaceC734140SkD) this.a.f.getValue()).ip((C733600SjL) baseSticker);
        } else if (baseSticker instanceof C739020Ss5) {
            InterfaceC739180SsL interfaceC739180SsL = (InterfaceC739180SsL) this.a.h.getValue();
            if (interfaceC739180SsL != null) {
                interfaceC739180SsL.xQ0(null);
            }
            InterfaceC734300SkT interfaceC734300SkT = (InterfaceC734300SkT) this.a.j.getValue();
            if (interfaceC734300SkT != null) {
                interfaceC734300SkT.jS(C738770Srg.LIZ);
            }
        } else if (baseSticker instanceof C736840SoZ) {
            TagPanelApi tagPanelApi = (TagPanelApi) this.a.f13947m.getValue();
            if (tagPanelApi != null) {
                tagPanelApi.onGestureEvent((C736840SoZ) baseSticker, TagPanelApi.TagStickerGestureEventType.REMOVE);
            }
        } else if (baseSticker instanceof C735090Slk) {
            baseSticker.getClass();
            throw null;
        }
        if (baseSticker instanceof InterfaceC738050SqW) {
            InterfaceC734300SkT interfaceC734300SkT2 = (InterfaceC734300SkT) this.a.j.getValue();
            if (interfaceC734300SkT2 != null) {
                interfaceC734300SkT2.jS((InterfaceC734580Skv) baseSticker);
            }
            ((InterfaceC734140SkD) this.a.f.getValue()).Wd0(true);
            InterfaceC738070SqY interfaceC738070SqYLJIIIIZZ = this.a.jy().LJIIIIZZ();
            if (interfaceC738070SqYLJIIIIZZ != null) {
                interfaceC738070SqYLJIIIIZZ.Sc((InterfaceC738050SqW) baseSticker);
            }
            IEditDataDelegate iEditDataDelegateLIZLLL2 = this.a.jy().LIZLLL();
            switch (i) {
                case 1000:
                    str = "clean_input";
                    str2 = "clip_edit_page";
                    break;
                case 1001:
                    str = "corner_function";
                    str2 = "clip_edit_page";
                    break;
                case 1002:
                    str = "click_button";
                    str2 = "clip_edit_page";
                    break;
                case 1003:
                    str = "undo_redo";
                    str2 = "clip_edit_page";
                    break;
                case 1004:
                    str = "track_linkage";
                    str2 = "clip_edit_page";
                    break;
                default:
                    str = "drag";
                    switch (i) {
                        case 1000:
                        case 1001:
                        case 1002:
                        case 1003:
                        case 1004:
                            str2 = "clip_edit_page";
                            break;
                    }
            }
            VideoEditPageMobHelper.LLFFF(iEditDataDelegateLIZLLL2, str, str2, 8);
        }
    }
}
