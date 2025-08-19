package X;

import android.app.Dialog;
import android.content.Context;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.ViewGroup;
import androidx.fragment.app.DialogFragment;
import com.GlobalProxyLancet;
import com.bytedance.commerce.base.string.StringUtilKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.comment.CommentActionParams;
import com.ss.android.ugc.aweme.comment.CommentServiceImpl;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.comment.param.VideoCommentPageParam;
import com.ss.android.ugc.aweme.comment.root.CommentRoot;
import com.ss.android.ugc.aweme.comment.services.CommentService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.longvideo.VideoHighLightIds;
import com.ss.android.ugc.aweme.feed.model.longvideo.VideoHighLightIdsKt;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.im.service.service.IImShareServiceKt;
import com.ss.android.ugc.aweme.im.share.api.sharelist.IMShareContactType;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QPresenter;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import java.io.Serializable;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0eAK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1082450eAK extends QPresenter {
    public final String a;
    public final CommentActionParams b;

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onBind(final QModel qModel) throws Resources.NotFoundException {
        DialogFragment dialogFragment;
        if (!(qModel instanceof C1069070dok)) {
            return;
        }
        C1069070dok c1069070dok = (C1069070dok) qModel;
        if (!(((LinkedHashMap) c1069070dok.j).get(this) instanceof C1065150diQ)) {
            return;
        }
        C1082440eAJ c1082440eAJ = new C1082440eAJ();
        c1082440eAJ.LIZ = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.ggv);
        AbstractC1069060doj abstractC1069060doj = c1069070dok.l;
        SharePackage sharePackageLIZIZ = null;
        if (abstractC1069060doj != null) {
            dialogFragment = abstractC1069060doj.LIZLLL;
        } else {
            dialogFragment = null;
        }
        c1082440eAJ.LIZIZ = dialogFragment;
        if (abstractC1069060doj != null) {
            sharePackageLIZIZ = abstractC1069060doj.LIZIZ();
        }
        c1082440eAJ.LIZLLL = sharePackageLIZIZ;
        C1082400eAF c1082400eAF = new C1082400eAF();
        c1082400eAF.LIZLLL = 14.0f;
        c1082400eAF.LJFF = this.a;
        c1082400eAF.LJ = new C1082380eAD(16, 0, 19, 0);
        C1082390eAE params = c1082400eAF.LIZ();
        Intrinsics.checkNotNullParameter(params, "params");
        c1082440eAJ.LJII = params;
        C1082470eAM c1082470eAM = new C1082470eAM();
        c1082470eAM.LIZ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getView().getResources(), R.color.__res_0x7f0610f3);
        int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getView().getResources(), R.color.__res_0x7f0610f3);
        C1082460eAL c1082460eAL = new C1082460eAL();
        c1082460eAL.LIZ = c1082470eAM.LIZ;
        c1082460eAL.LIZIZ = iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor;
        c1082440eAJ.LJIJI = c1082460eAL;
        c1082440eAJ.LJIILLIIL = true;
        c1082440eAJ.LJI = true;
        c1082440eAJ.LJIILJJIL = new C1082380eAD(12, 12, 0, 3);
        c1082440eAJ.LJIILL = false;
        c1082440eAJ.LJIIIIZZ = new InterfaceC1034380cun() { // from class: X.0dlU
            @Override // X.InterfaceC1034380cun
            public final void LIZ(List<IMContact> list) {
            }

            @Override // X.InterfaceC1034380cun
            public final void LIZIZ(IMContact iMContact, boolean z) {
            }

            @Override // X.InterfaceC1034380cun
            public final void LIZLLL(boolean z) {
            }

            @Override // X.InterfaceC1034380cun
            public final void LJFF(IMContact iMContact, String str) {
            }

            @Override // X.InterfaceC1034380cun
            public final void onCancelClick() {
            }

            @Override // X.InterfaceC1034380cun
            public final void onScrollStateChanged(int i) {
            }

            @Override // X.InterfaceC1034380cun
            public final void LIZJ(IMShareContactType itemType, IMContact iMContact) {
                Intrinsics.checkNotNullParameter(itemType, "itemType");
            }

            @Override // X.InterfaceC1034380cun
            public final void LJ(IMShareContactType itemType, IMContact iMContact) {
                SharePackage sharePackageLIZIZ2;
                Map<String, Object> linkedHashMap;
                String parentAid;
                Object obj;
                String str;
                Integer numValueOf;
                String str2;
                User userLIZIZ;
                Object obj2;
                Intrinsics.checkNotNullParameter(itemType, "itemType");
                if (C1081650e92.LIZ(itemType)) {
                    Dialog dialog = ((C1069070dok) qModel).e;
                    if (dialog != null) {
                        dialog.dismiss();
                        return;
                    }
                    return;
                }
                if (itemType != IMShareContactType.CONTACT) {
                    return;
                }
                C1082450eAK c1082450eAK = this;
                AbstractC1069060doj abstractC1069060doj2 = ((C1069070dok) qModel).l;
                Integer numValueOf2 = null;
                if (abstractC1069060doj2 != null) {
                    sharePackageLIZIZ2 = abstractC1069060doj2.LIZIZ();
                } else {
                    sharePackageLIZIZ2 = null;
                }
                C1082450eAK c1082450eAK2 = this;
                CommentActionParams commentActionParams = c1082450eAK2.b;
                Context context = c1082450eAK2.getView().getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                c1082450eAK.getClass();
                if (sharePackageLIZIZ2 == null) {
                    return;
                }
                CommentRoot<?> commentRoot = commentActionParams.LJI;
                Comment comment = commentActionParams.LJIIIIZZ;
                VideoCommentPageParam videoCommentPageParam = commentActionParams.LJIIL;
                if (videoCommentPageParam == null || (linkedHashMap = videoCommentPageParam.getExtra()) == null) {
                    linkedHashMap = new LinkedHashMap<>();
                }
                if (commentRoot != null) {
                    parentAid = commentRoot.LIZ;
                    obj = commentRoot.LIZJ;
                } else {
                    parentAid = null;
                    obj = null;
                }
                if (obj instanceof Aweme) {
                    if (commentRoot != null) {
                        obj2 = commentRoot.LIZJ;
                    } else {
                        obj2 = null;
                    }
                    Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type com.ss.android.ugc.aweme.feed.model.Aweme");
                    VideoHighLightIds videoHighLightIdsLIZ = VideoHighLightIdsKt.LIZ((Aweme) obj2);
                    if (videoHighLightIdsLIZ != null) {
                        parentAid = videoHighLightIdsLIZ.getParentAid();
                    }
                }
                Bundle extras = sharePackageLIZIZ2.getExtras();
                extras.putString("enter_method", "click_share_comment");
                extras.putBoolean("show_share_tip_when_comment_show", true);
                if (commentRoot != null) {
                    str = commentRoot.LIZ;
                } else {
                    str = null;
                }
                extras.putString("item_id_string", str);
                extras.putString("item_id_string", parentAid);
                String strLJ = C1390260mAn.LJ(context, C1052020dNF.LIZIZ(commentRoot));
                if (strLJ != null) {
                    extras.putString("im_share_notice_text", strLJ);
                }
                CommentService.LIZ.getClass();
                if (CommentServiceImpl.LLLL().LLILII()) {
                    HashMap map = new HashMap();
                    String str3 = ProfileManager.VERSION;
                    map.put("is_pic_inflow", ProfileManager.VERSION);
                    Object obj3 = linkedHashMap.get("inflow_icon_position");
                    if (!(obj3 instanceof String)) {
                        obj3 = null;
                    }
                    String str4 = "";
                    if (obj3 == null) {
                        obj3 = "";
                    }
                    map.put("inflow_icon_position", obj3);
                    if (commentRoot != null && (userLIZIZ = commentRoot.LIZIZ()) != null) {
                        if (!PlatformAbility.LIZIZ.getAccount().LJIIIZ(userLIZIZ)) {
                            str3 = "0";
                        }
                        map.put("is_author", str3);
                    }
                    Object obj4 = linkedHashMap.get("inner_pic_inflow");
                    if ((obj4 instanceof String) && (str2 = (String) obj4) != null) {
                        str4 = str2;
                    }
                    if (StringUtilKt.isNotNullOrEmpty(str4)) {
                        map.put("inner_pic_inflow", str4);
                    }
                    extras.putSerializable("mob_param_send_message", map);
                    extras.putSerializable("mob_param_send_message_response", map);
                }
                if (C962650b36.LIZ()) {
                    extras.putString("button_name", "捎句话");
                }
                LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                if (comment != null) {
                    numValueOf = Integer.valueOf(comment.getAiCloneComment());
                } else {
                    numValueOf = null;
                }
                linkedHashMap2.put("is_ai_comment", String.valueOf(numValueOf));
                if (comment != null) {
                    numValueOf2 = Integer.valueOf(comment.getReplyAiCloneComment());
                }
                linkedHashMap2.put("is_reply_ai_comment", String.valueOf(numValueOf2));
                IImShareServiceKt.appendSendMsgParams(sharePackageLIZIZ2, linkedHashMap2);
            }
        };
        c1082440eAJ.LJIL = new InterfaceC1840010xsC() { // from class: X.0dpU
            @Override // X.InterfaceC1840010xsC
            public final void onDialogDismiss() {
            }

            @Override // X.InterfaceC1840010xsC
            public final void onDialogShow() {
            }

            @Override // X.InterfaceC1840010xsC
            public final void LIZJ(Bundle data) {
                List<IMContact> list;
                SharePackage sharePackageLIZIZ2;
                SharePackage sharePackageLIZIZ3;
                Bundle extras;
                String str;
                Intrinsics.checkNotNullParameter(data, "data");
                boolean zAreEqual = Intrinsics.areEqual(data.getString("share_postscript_panel", ""), ProfileManager.VERSION);
                Serializable serializable = data.getSerializable("im_share_more_panel_contact");
                if ((serializable instanceof List) && (list = (List) serializable) != null) {
                    AbstractC1069060doj abstractC1069060doj2 = ((C1069070dok) qModel).l;
                    if (abstractC1069060doj2 != null && (sharePackageLIZIZ3 = abstractC1069060doj2.LIZIZ()) != null && (extras = sharePackageLIZIZ3.getExtras()) != null) {
                        if (zAreEqual) {
                            str = "click_share_comment_more";
                        } else {
                            str = "click_share_comment_group";
                        }
                        extras.putString("enter_method", str);
                    }
                    QModel qModel2 = qModel;
                    for (IMContact iMContact : list) {
                        if (iMContact != null) {
                            C0MPW awemeComment = PlatformAbility.LIZIZ.getAwemeComment();
                            AbstractC1069060doj abstractC1069060doj3 = ((C1069070dok) qModel2).l;
                            if (abstractC1069060doj3 != null) {
                                sharePackageLIZIZ2 = abstractC1069060doj3.LIZIZ();
                            } else {
                                sharePackageLIZIZ2 = null;
                            }
                            awemeComment.LJIIJ(sharePackageLIZIZ2, iMContact);
                        }
                    }
                }
            }
        };
        C1846690y2y.LIZIZ.LJFF(c1082440eAJ.LIZ());
    }

    public C1082450eAK(String titleText, CommentActionParams params) {
        Intrinsics.checkNotNullParameter(titleText, "titleText");
        Intrinsics.checkNotNullParameter(params, "params");
        this.a = titleText;
        this.b = params;
    }
}
