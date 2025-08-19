package Y;

import X.AbstractC1843920xyV;
import X.C06SA;
import X.C0FXG;
import X.C16ET;
import X.C1726060uuP;
import X.C1745020vOz;
import X.C1831510xeU;
import X.C1835210xkS;
import X.C1837890xom;
import X.C1837900xon;
import X.C1843910xyU;
import X.C1843930xyW;
import X.C1844970y0C;
import X.C1848800y6N;
import X.C1849320y7D;
import X.C1854550yFe;
import X.C1866710yZG;
import android.app.Activity;
import android.content.DialogInterface;
import android.util.Log;
import androidx.core.view.MotionEventCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.xr.xrsdk_api.base.permission.PermissionRequestCallback;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.NetworkUtils;
import com.bytedance.common.utility.collection.WeakHandler;
import com.bytedance.ies.im.core.client.ConversationModelImpl;
import com.bytedance.ies.ugc.aweme.classroom.homework.fragment.PaperEditFragment;
import com.bytedance.im.core.client.callback.IRequestListener;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.IMError;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.scene.Scene;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.business.chat.feature.actionbar.schema.BlockUserRoute;
import com.ss.android.ugc.aweme.im.compatible.CommonNetApiUtil;
import com.ss.android.ugc.aweme.im.group.impl.business.setting.ui.GroupAvatarDetailActivity;
import com.ss.android.ugc.aweme.im.group.impl.business.setting.ui.GroupInfoEditFragment;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.sdk.detail.EditGroupInfoFragment;
import com.ss.android.ugc.aweme.im.sdk.detail.ImAvatarPreviewFragment;
import com.ss.android.ugc.aweme.im.sdk.group.GroupMemberFansFragment;
import com.ss.android.ugc.aweme.im.sdk.group.recommend.NormalGroupRecommendManager;
import com.ss.android.ugc.aweme.im.sdk.relations.CloseFriendsGuideTopWindowLongClickRoute;
import com.ss.android.ugc.aweme.im.sdk.relations.RelationSelectShareDelegate;
import com.ss.android.ugc.aweme.im.sdk.relations.VirtualAvatarEntryTopWindowLongClickRoute;
import com.ss.android.ugc.aweme.im.sdk.relations.adapter.VirtualAvatarEntryViewHolder;
import com.ss.android.ugc.aweme.im.sdk.relations.viewholder.VirtualSelfViewHolder;
import com.ss.android.ugc.aweme.im.sdk.verify.RealNameManager;
import com.ss.android.ugc.aweme.im.sdk.verify.network.IImVerifyApi;
import com.ss.android.ugc.aweme.im.sdk.verify.network.VerifyTicketModel;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.sticker.generic.model.GenericEffectCategoryModel;
import com.ss.android.ugc.aweme.sticker.generic.model.GenericEffectPanelModel;
import com.ss.android.ugc.aweme.sticker.generic.model.GenericEffectPanelModelKt;
import com.ss.android.ugc.aweme.tools.infini.effect.panel.mob.GenericEffectPanelMob;
import com.ss.android.ugc.aweme.tools.infini.generictemplate.bigpanel.oneclickfilm.OneClickFilmPanelComponent;
import com.ss.android.ugc.aweme.utils.FactoryPermissionUtils;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.rxretrofit.ApiObserver;
import io.reactivex.Observable;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public class ACListenerS558S0100000_36 implements DialogInterface.OnClickListener {
    public final int $t;
    public Object l0;

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        switch (this.$t) {
            case 0:
                onClick$0(this, dialogInterface, i);
                break;
            case 1:
                onClick$1(this, dialogInterface, i);
                break;
            case 2:
                onClick$2(this, dialogInterface, i);
                break;
            case 3:
                onClick$3(this, dialogInterface, i);
                break;
            case 4:
                onClick$4(this, dialogInterface, i);
                break;
            case 5:
                onClick$5(this, dialogInterface, i);
                break;
            case 6:
                onClick$6(this, dialogInterface, i);
                break;
            case 7:
                onClick$7(this, dialogInterface, i);
                break;
            case 8:
                onClick$8(this, dialogInterface, i);
                break;
            case 9:
                onClick$9(this, dialogInterface, i);
                break;
            case 10:
                onClick$10(this, dialogInterface, i);
                break;
            case 11:
                onClick$11(this, dialogInterface, i);
                break;
            case 12:
                onClick$12(this, dialogInterface, i);
                break;
            case 13:
                onClick$13(this, dialogInterface, i);
                break;
            case 14:
                onClick$14(this, dialogInterface, i);
                break;
            case 15:
                onClick$15(this, dialogInterface, i);
                break;
            case 16:
                onClick$16(this, dialogInterface, i);
                break;
            case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                onClick$17(this, dialogInterface, i);
                break;
            case 18:
                onClick$18(this, dialogInterface, i);
                break;
            case 19:
                onClick$19(this, dialogInterface, i);
                break;
            case 20:
                onClick$20(this, dialogInterface, i);
                break;
            case 21:
                onClick$21(this, dialogInterface, i);
                break;
            case MotionEventCompat.AXIS_GAS /* 22 */:
                onClick$22(this, dialogInterface, i);
                break;
        }
    }

    public ACListenerS558S0100000_36(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }

    public static final void onClick$0(ACListenerS558S0100000_36 aCListenerS558S0100000_36, DialogInterface dialogInterface, int i) {
        ((PermissionRequestCallback) aCListenerS558S0100000_36.l0).onDenied();
    }

    public static final void onClick$1(ACListenerS558S0100000_36 aCListenerS558S0100000_36, DialogInterface dialogInterface, int i) {
        ((PermissionRequestCallback) aCListenerS558S0100000_36.l0).onGranted();
    }

    public static final void onClick$14(ACListenerS558S0100000_36 aCListenerS558S0100000_36, DialogInterface dialogInterface, int i) {
        ((CloseFriendsGuideTopWindowLongClickRoute) aCListenerS558S0100000_36.l0).dialog = null;
    }

    public static final void onClick$17(ACListenerS558S0100000_36 aCListenerS558S0100000_36, DialogInterface dialogInterface, int i) {
        ((VirtualAvatarEntryTopWindowLongClickRoute) aCListenerS558S0100000_36.l0).dialog = null;
    }

    public static final void onClick$18(ACListenerS558S0100000_36 aCListenerS558S0100000_36, DialogInterface dialogInterface, int i) {
        ((VirtualAvatarEntryViewHolder) aCListenerS558S0100000_36.l0).l = null;
    }

    public static final void onClick$19(ACListenerS558S0100000_36 aCListenerS558S0100000_36, DialogInterface dialogInterface, int i) {
        ((VirtualSelfViewHolder) aCListenerS558S0100000_36.l0).f10843O = null;
    }

    public static final void onClick$8(ACListenerS558S0100000_36 aCListenerS558S0100000_36, DialogInterface dialogInterface, int i) {
        FactoryPermissionUtils.openSettingActivity((GroupAvatarDetailActivity) aCListenerS558S0100000_36.l0);
    }

    public static final void onClick$10(ACListenerS558S0100000_36 aCListenerS558S0100000_36, DialogInterface dialogInterface, int i) {
        C06SA c06sa = ((EditGroupInfoFragment) aCListenerS558S0100000_36.l0).c;
        if (c06sa != null) {
            c06sa.x(-9999, null);
        }
    }

    public static final void onClick$11(ACListenerS558S0100000_36 aCListenerS558S0100000_36, DialogInterface dialogInterface, int i) {
        FactoryPermissionUtils.openSettingActivity(((ImAvatarPreviewFragment) aCListenerS558S0100000_36.l0).getContext());
    }

    public static final void onClick$12(ACListenerS558S0100000_36 aCListenerS558S0100000_36, DialogInterface dialogInterface, int i) {
        FragmentActivity activity = ((GroupMemberFansFragment) aCListenerS558S0100000_36.l0).getActivity();
        if (activity != null) {
            activity.finish();
        }
    }

    public static final void onClick$16(ACListenerS558S0100000_36 aCListenerS558S0100000_36, DialogInterface dialogInterface, int i) {
        Intrinsics.checkNotNullParameter(dialogInterface, "<unused var>");
        ((RelationSelectShareDelegate) aCListenerS558S0100000_36.l0).a.finish();
    }

    public static final void onClick$5(ACListenerS558S0100000_36 aCListenerS558S0100000_36, DialogInterface dialogInterface, int i) {
        ((C1835210xkS) aCListenerS558S0100000_36.l0).LJJJ();
        dialogInterface.dismiss();
    }

    public static final void onClick$6(ACListenerS558S0100000_36 aCListenerS558S0100000_36, DialogInterface dialogInterface, int i) {
        C06SA c06sa = ((GroupInfoEditFragment) aCListenerS558S0100000_36.l0).c;
        if (c06sa != null) {
            c06sa.x(-9999, null);
        }
    }

    public static final void onClick$2(ACListenerS558S0100000_36 aCListenerS558S0100000_36, DialogInterface dialogInterface, int i) {
        ((PaperEditFragment) aCListenerS558S0100000_36.l0).BV().al1(((PaperEditFragment) aCListenerS558S0100000_36.l0).h, true);
        dialogInterface.dismiss();
    }

    public static final void onClick$4(ACListenerS558S0100000_36 aCListenerS558S0100000_36, DialogInterface dialogInterface, int i) {
        C1837900xon c1837900xonLIZ = C1837890xom.LIZ();
        final C1835210xkS c1835210xkS = (C1835210xkS) aCListenerS558S0100000_36.l0;
        c1837900xonLIZ.LIZ(c1835210xkS.f3733t, new IRequestListener<Conversation>() { // from class: X.0xkU
            @Override // com.bytedance.im.core.client.callback.IRequestListener
            public final void onFailure(IMError iMError) {
                c1835210xkS.LJJJ();
            }

            @Override // com.bytedance.im.core.client.callback.IRequestListener
            public final void onSuccess(Conversation conversation) {
                Conversation conversationLIZIZ;
                c1835210xkS.LJJJ();
                ConversationModelImpl conversationModelImpl = c1835210xkS.y;
                if (conversationModelImpl != null && (conversationLIZIZ = conversationModelImpl.LIZIZ()) != null) {
                    c1835210xkS.getClass();
                    ArrayList arrayList = new ArrayList();
                    arrayList.add("mentioned_by_user");
                    arrayList.add("send_by_group_owner");
                    ArrayList arrayList2 = new ArrayList();
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        arrayList2.add(new C1434605cj((String) it.next(), "0"));
                    }
                    final C1835210xkS c1835210xkS2 = c1835210xkS;
                    ConversationExtKt.LJFF(arrayList2, conversationLIZIZ, new IRequestListener<Conversation>() { // from class: X.0xkV
                        @Override // com.bytedance.im.core.client.callback.IRequestListener
                        public final void onFailure(IMError iMError) {
                            IMLog.LIZJ("the changePartMsgReminderSetting fail");
                        }

                        @Override // com.bytedance.im.core.client.callback.IRequestListener
                        public final void onSuccess(Conversation conversation2) {
                            ConversationModelImpl conversationModelImpl2 = c1835210xkS2.y;
                            if (conversationModelImpl2 != null) {
                                conversationModelImpl2.LJ(true, new IRequestListener<Conversation>() { // from class: X.0FGb
                                    @Override // com.bytedance.im.core.client.callback.IRequestListener
                                    public final /* bridge */ /* synthetic */ void onSuccess(Conversation conversation3) {
                                    }

                                    @Override // com.bytedance.im.core.client.callback.IRequestListener
                                    public final void onFailure(IMError iMError) {
                                        C398470Fd4.LIZJ(C1740710vI2.LIZJ(), iMError, true);
                                    }
                                });
                            }
                        }
                    });
                }
            }
        });
        C1854550yFe.LJJJJLL("chat_setting", ((C1835210xkS) aCListenerS558S0100000_36.l0).f3733t, "on");
    }

    public static final void onClick$15(ACListenerS558S0100000_36 aCListenerS558S0100000_36, DialogInterface dialogInterface, int i) {
        Intrinsics.checkNotNullParameter(dialogInterface, "<unused var>");
        ((RelationSelectShareDelegate) aCListenerS558S0100000_36.l0).a.finishAffinity();
        C16ET c16etLIZ = C1726060uuP.LIZ("aweme://main", "relation_select_share_from_sys");
        c16etLIZ.LIZJ.putExtra("com.ss.android.ugc.aweme.intent.extra.EXTRA_AWEME_PUSH_TAB", "NOTIFICATION");
        c16etLIZ.LIZJ.addFlags(67108864);
        c16etLIZ.LJFF = "smart_router";
        c16etLIZ.LIZIZ();
    }

    public static final void onClick$20(ACListenerS558S0100000_36 aCListenerS558S0100000_36, DialogInterface dialogInterface, int i) {
        RealNameManager realNameManager = RealNameManager.LIZ;
        final Activity activity = (Activity) aCListenerS558S0100000_36.l0;
        realNameManager.getClass();
        if (!NetworkUtils.isNetworkAvailable(activity.getApplicationContext())) {
            C1745020vOz.LJII(activity, R.string.__res_0x7f113cfb, 0, 12);
        } else {
            IImVerifyApi.LIZ.getClass();
            Observable<VerifyTicketModel> observableFetchVerifyTicket = IImVerifyApi.Companion.LIZIZ.getValue().fetchVerifyTicket();
            final LifecycleOwner lifecycleOwnerLIZJ = C0FXG.LIZJ(activity);
            C1831510xeU.LIZJ(observableFetchVerifyTicket, new ApiObserver<VerifyTicketModel>(lifecycleOwnerLIZJ) { // from class: X.0xeV
                @Override // com.ss.android.ugc.rxretrofit.ApiObserver, io.reactivex.Observer
                public final void onError(Throwable e) {
                    Intrinsics.checkNotNullParameter(e, "e");
                    super.onError(e);
                    C1745020vOz.LJII(activity, R.string.__res_0x7f116154, 0, 12);
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("RealNameManager doVerifyRealName onError，");
                    sb.append(Log.getStackTraceString(e));
                    IMLog.LIZJ(StringBuilderCache.release(sb));
                }

                @Override // com.ss.android.ugc.rxretrofit.ApiObserver
                public final void LIZJ(VerifyTicketModel verifyTicketModel) {
                    String strLJJLIIIJLJLI;
                    VerifyTicketModel verifyTicketModel2 = verifyTicketModel;
                    if (verifyTicketModel2 != null) {
                        strLJJLIIIJLJLI = verifyTicketModel2.LJJLIIIJLJLI();
                    } else {
                        strLJJLIIIJLJLI = null;
                    }
                    if (strLJJLIIIJLJLI != null && strLJJLIIIJLJLI.length() != 0) {
                        PlatformAbility.LIZIZ.getCert().LIZ(activity, "", "", MapsKt__MapsKt.hashMapOf(TuplesKt.to(Scene.SCENE_SERVICE, "aweme_im_face_verify"), TuplesKt.to("mode", ProfileManager.VERSION), TuplesKt.to("ticket", strLJJLIIIJLJLI), TuplesKt.to("cert_app_id", "1128")), false);
                    } else {
                        C1745020vOz.LJII(activity, R.string.__res_0x7f116154, 0, 12);
                    }
                }
            }, null);
        }
        dialogInterface.dismiss();
    }

    public static final void onClick$7(ACListenerS558S0100000_36 aCListenerS558S0100000_36, DialogInterface dialogInterface, int i) {
        Conversation conversationLIZIZ;
        ConversationModelImpl conversationModelImpl = ((GroupInfoEditFragment) aCListenerS558S0100000_36.l0).s;
        if (conversationModelImpl != null && (conversationLIZIZ = conversationModelImpl.LIZIZ()) != null) {
            GroupInfoEditFragment groupInfoEditFragment = (GroupInfoEditFragment) aCListenerS558S0100000_36.l0;
            String str = groupInfoEditFragment.f10621t;
            if (str != null && Intrinsics.areEqual(str, "live_fans_group")) {
                C06SA c06sa = groupInfoEditFragment.c;
                if (c06sa != null) {
                    c06sa.x(-9999, null);
                    return;
                }
                return;
            }
            C06SA c06sa2 = groupInfoEditFragment.c;
            if (c06sa2 == null) {
                return;
            }
            c06sa2.x(-9998, conversationLIZIZ);
            return;
        }
        C06SA c06sa3 = ((GroupInfoEditFragment) aCListenerS558S0100000_36.l0).c;
        if (c06sa3 == null) {
            return;
        }
        c06sa3.x(-9999, null);
    }

    public static final void onClick$9(ACListenerS558S0100000_36 aCListenerS558S0100000_36, DialogInterface dialogInterface, int i) {
        Integer num = ((EditGroupInfoFragment) aCListenerS558S0100000_36.l0).s;
        if (num != null && num.intValue() == 0) {
            ((EditGroupInfoFragment) aCListenerS558S0100000_36.l0).BV();
            return;
        }
        Integer num2 = ((EditGroupInfoFragment) aCListenerS558S0100000_36.l0).s;
        if (num2 == null || num2.intValue() != 1) {
            return;
        }
        ((EditGroupInfoFragment) aCListenerS558S0100000_36.l0).CV();
    }

    public static final void onClick$13(ACListenerS558S0100000_36 aCListenerS558S0100000_36, DialogInterface dialogInterface, int i) {
        if (i == -1) {
            NormalGroupRecommendManager normalGroupRecommendManager = NormalGroupRecommendManager.LIZ;
            String str = ((C1844970y0C) aCListenerS558S0100000_36.l0).a;
            normalGroupRecommendManager.getClass();
            NormalGroupRecommendManager.LJFF(str, true);
            String str2 = C1848800y6N.LIZ;
            C1848800y6N.LJLIIL("chat_delete_click", "click", String.valueOf(((C1844970y0C) aCListenerS558S0100000_36.l0).l.getGroupId()), "message");
            C1844970y0C c1844970y0C = (C1844970y0C) aCListenerS558S0100000_36.l0;
            C1843930xyW c1843930xyW = new AbstractC1843920xyV() { // from class: X.0xyW
            };
            c1844970y0C.getClass();
            new C1843910xyU(c1843930xyW).report();
        }
        if (dialogInterface != null) {
            dialogInterface.dismiss();
        }
    }

    public static final void onClick$22(ACListenerS558S0100000_36 aCListenerS558S0100000_36, DialogInterface dialogInterface, int i) {
        Effect effect;
        String name;
        CreationData creationData = ((OneClickFilmPanelComponent) aCListenerS558S0100000_36.l0).getCreationData();
        GenericEffectPanelModel currentEffect = ((OneClickFilmPanelComponent) aCListenerS558S0100000_36.l0).z0().getCurrentEffect();
        if (currentEffect != null) {
            effect = GenericEffectPanelModelKt.getEffect(currentEffect);
        } else {
            effect = null;
        }
        GenericEffectCategoryModel currentCategoryModel = ((OneClickFilmPanelComponent) aCListenerS558S0100000_36.l0).z0().getCurrentCategoryModel();
        if (currentCategoryModel != null) {
            name = currentCategoryModel.getName();
        } else {
            name = null;
        }
        GenericEffectPanelMob.LIZIZ(effect, creationData, name, ((OneClickFilmPanelComponent) aCListenerS558S0100000_36.l0).B0());
        OneClickFilmPanelComponent oneClickFilmPanelComponent = (OneClickFilmPanelComponent) aCListenerS558S0100000_36.l0;
        Effect effect2 = oneClickFilmPanelComponent.v;
        oneClickFilmPanelComponent.w = effect2;
        oneClickFilmPanelComponent.u0(effect2, null);
        ((OneClickFilmPanelComponent) aCListenerS558S0100000_36.l0).hidePanel();
    }

    public static final void onClick$3(ACListenerS558S0100000_36 aCListenerS558S0100000_36, DialogInterface dialogInterface, int i) {
        String uid;
        String secUid;
        String uid2;
        if (i == -1) {
            PlatformAbility.LIZIZ.getProfile().LJIILLIIL();
            C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
            c1849320y7D.LJJIFFI("enter_from", "message_chat");
            IMUser mUser = ((BlockUserRoute) aCListenerS558S0100000_36.l0).getMUser();
            String str = "";
            if (mUser == null || (uid = mUser.getUid()) == null) {
                uid = "";
            }
            c1849320y7D.LJJIFFI("to_user_id", uid);
            C1866710yZG.LJFF("confirm_block", c1849320y7D.builder());
            IMUser mUser2 = ((BlockUserRoute) aCListenerS558S0100000_36.l0).getMUser();
            if (mUser2 != null && (secUid = mUser2.getSecUid()) != null) {
                BlockUserRoute blockUserRoute = (BlockUserRoute) aCListenerS558S0100000_36.l0;
                WeakHandler weakHandler = blockUserRoute.mHandler;
                IMUser mUser3 = blockUserRoute.getMUser();
                if (mUser3 != null && (uid2 = mUser3.getUid()) != null) {
                    str = uid2;
                }
                CommonNetApiUtil.LIZ(weakHandler, str, secUid, 1, 1);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x006b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void onClick$21(Y.ACListenerS558S0100000_36 r18, android.content.DialogInterface r19, int r20) {
        /*
            r2 = r18
            java.lang.Object r0 = r2.l0
            X.0xVy r0 = (X.C1826230xVy) r0
            com.ss.android.ugc.aweme.shortvideo.infini.CreationData r4 = r0.getCreationData()
            java.lang.Object r0 = r2.l0
            X.0xVy r0 = (X.C1826230xVy) r0
            com.ss.android.ugc.aweme.sticker.generic.presenter.IGenericEffectDataManager r0 = r0.A0()
            com.ss.android.ugc.aweme.sticker.generic.model.GenericEffectPanelModel r0 = r0.getCurrentEffect()
            r6 = 0
            if (r0 == 0) goto La5
            com.ss.android.ugc.effectmanager.effect.model.Effect r3 = com.ss.android.ugc.aweme.sticker.generic.model.GenericEffectPanelModelKt.getEffect(r0)
        L1d:
            java.lang.Object r0 = r2.l0
            X.0xVy r0 = (X.C1826230xVy) r0
            com.ss.android.ugc.aweme.sticker.generic.presenter.IGenericEffectDataManager r0 = r0.A0()
            com.ss.android.ugc.aweme.sticker.generic.model.GenericEffectCategoryModel r0 = r0.getCurrentCategoryModel()
            if (r0 == 0) goto La3
            java.lang.String r1 = r0.getName()
        L2f:
            java.lang.String r0 = ""
            com.ss.android.ugc.aweme.tools.infini.effect.panel.mob.GenericEffectPanelMob.LIZIZ(r3, r4, r1, r0)
            java.lang.Object r3 = r2.l0
            X.0xVy r3 = (X.C1826230xVy) r3
            X.0RVK<?> r5 = r3.u
            boolean r0 = r5 instanceof X.C700680RTr
            if (r0 == 0) goto La1
            X.0RTr r5 = (X.C700680RTr) r5
        L40:
            com.ss.android.ugc.effectmanager.effect.model.Effect r7 = r3.f3785t
            X.0QyN r4 = r3.O0()
            if (r4 == 0) goto L61
            if (r5 == 0) goto L6b
            if (r7 == 0) goto L69
            java.lang.String r1 = com.ss.android.ugc.aweme.sticker.generic.model.GenericEffectPanelModelKt.getModelId(r7)
        L50:
            com.ss.android.ugc.effectmanager.effect.model.Effect r0 = r5.LIZ
            java.lang.String r0 = com.ss.android.ugc.aweme.sticker.generic.model.GenericEffectPanelModelKt.getModelId(r0)
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L6b
            r3.v = r5
            r3.a1(r5)
        L61:
            java.lang.Object r0 = r2.l0
            X.0xVy r0 = (X.C1826230xVy) r0
            r0.hidePanel()
            return
        L69:
            r1 = r6
            goto L50
        L6b:
            if (r7 == 0) goto L96
            com.ss.android.ugc.aweme.sticker.dispatcher.request.RequestSource r9 = com.ss.android.ugc.aweme.sticker.dispatcher.request.RequestSource.UI_CLICK
            android.os.Bundle r11 = new android.os.Bundle
            r11.<init>()
            java.lang.String r1 = "tab_type"
            java.lang.String r0 = "main_panel"
            r11.putString(r1, r0)
            r8 = 1
            r10 = 0
            r14 = 0
            java.lang.String r15 = "热门"
            r20 = 3636(0xe34, float:5.095E-42)
            r12 = r10
            r13 = r10
            r16 = r8
            r17 = r14
            r18 = r14
            r19 = r10
            X.0RTr r0 = X.C708970Rki.LIZIZ(r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20)
            r3.v = r0
            r3.a1(r0)
            goto L61
        L96:
            r3.v = r6
            r0 = 7
            X.0RSg r0 = X.C708970Rki.LIZ(r6, r6, r6, r0)
            r4.LJFF(r0)
            goto L61
        La1:
            r5 = r6
            goto L40
        La3:
            r1 = r6
            goto L2f
        La5:
            r3 = r6
            goto L1d
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.ACListenerS558S0100000_36.onClick$21(Y.ACListenerS558S0100000_36, android.content.DialogInterface, int):void");
    }
}
