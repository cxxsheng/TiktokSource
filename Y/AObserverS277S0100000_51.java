package Y;

import X.AbstractC2342361Gfn;
import X.C1355760lH9;
import X.C1511280pJz;
import X.C1GPP;
import X.C1HOP;
import X.C1HOT;
import X.C1HOU;
import X.C21630519eG;
import X.C2182191ALu;
import X.C2321541FnJ;
import X.C2341851Gey;
import X.C2342221GfZ;
import X.C2361201HOh;
import X.C2361211HOi;
import X.C2361231HOk;
import X.C2361241HOl;
import X.C779860Ubl;
import android.content.res.Resources;
import android.text.TextUtils;
import androidx.core.view.MotionEventCompat;
import androidx.lifecycle.Observer;
import com.bytedance.android.live.platformplayer.LivePlatformPlayerManager;
import com.bytedance.android.livesdk.chatroom.ui.VideoViewParams;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.KVData;
import com.bytedance.locallife.live.goodsshelves.adapter.LiveLocalLifePagedGoodsAdapter;
import com.bytedance.locallife.live.goodsshelves.bean.LiveGoodsShelvesResponse;
import com.bytedance.locallife.live.goodsshelves.topbar.creator.LynxTopBarCreator;
import com.bytedance.locallife.live.goodsshelves.ui.GoodsShelvesContentFragment;
import com.bytedance.locallife.live.goodsshelves.ui.GoodsShelvesPagingFragment;
import com.bytedance.locallife.live.message.LiveLocalLifeMessage;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.widget.gamesticker.LivePreviewGameStickerWidgetV2;
import com.ss.android.ugc.aweme.profile.api.AuditExtraInfoResponse;
import com.ss.android.ugc.aweme.profile.ui.ProfileEditNicknameFragment;
import com.ss.android.ugc.aweme.profile.ui.ProfileEditNicknameFragmentV2;
import com.ss.android.ugc.aweme.profile.ui.ProfileEditSignatureFragment;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import com.ss.android.ugc.aweme.wechattask.DyliteGoldWechatTaskServiceImpl;
import com.ss.android.ugc.aweme.wechattask.WeChatTaskRulesManager;
import com.ss.android.ugc.incentive_social.socialgold.SocialGoldServiceImpl;
import com.ss.ugc.live.sdk.message.interfaces.IMessageManager;
import java.util.List;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.ALambdaS882S0100000_51;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;

/* loaded from: classes48.dex */
public class AObserverS277S0100000_51 implements Observer {
    public final int $t;
    public Object l0;

    public static final void onChanged$18(AObserverS277S0100000_51 aObserverS277S0100000_51, Object obj) {
        ((ProfileEditNicknameFragment) aObserverS277S0100000_51.l0).lambda$setEnterpriseNicknameRuleText$12((AuditExtraInfoResponse) obj);
    }

    public static final void onChanged$19(AObserverS277S0100000_51 aObserverS277S0100000_51, Object obj) {
        ((ProfileEditSignatureFragment) aObserverS277S0100000_51.l0).lambda$setEnterpriseSupplementaryTip$8((AuditExtraInfoResponse) obj);
    }

    public static final void onChanged$20(AObserverS277S0100000_51 aObserverS277S0100000_51, Object obj) {
        ((ProfileEditNicknameFragmentV2) aObserverS277S0100000_51.l0).lambda$setEnterpriseNicknameRuleText$8((AuditExtraInfoResponse) obj);
    }

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) throws Resources.NotFoundException {
        switch (this.$t) {
            case 0:
                onChanged$0(this, obj);
                break;
            case 1:
                onChanged$1(this, obj);
                break;
            case 2:
                onChanged$2(this, obj);
                break;
            case 3:
                onChanged$3(this, obj);
                break;
            case 4:
                onChanged$4(this, obj);
                break;
            case 5:
                onChanged$5(this, obj);
                break;
            case 6:
                onChanged$6(this, obj);
                break;
            case 7:
                onChanged$7(this, obj);
                break;
            case 8:
                onChanged$8(this, obj);
                break;
            case 9:
                onChanged$9(this, obj);
                break;
            case 10:
                onChanged$10(this, obj);
                break;
            case 11:
                onChanged$11(this, obj);
                break;
            case 12:
                onChanged$12(this, obj);
                break;
            case 13:
                onChanged$13(this, obj);
                break;
            case 14:
                onChanged$14(this, obj);
                break;
            case 15:
                onChanged$15(this, obj);
                break;
            case 16:
                onChanged$16(this, obj);
                break;
            case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                onChanged$17(this, obj);
                break;
            case 18:
                onChanged$18(this, obj);
                break;
            case 19:
                onChanged$19(this, obj);
                break;
            case 20:
                onChanged$20(this, obj);
                break;
            case 21:
                onChanged$21(this, obj);
                break;
            case MotionEventCompat.AXIS_GAS /* 22 */:
                onChanged$22(this, obj);
                break;
            case MotionEventCompat.AXIS_BRAKE /* 23 */:
                onChanged$23(this, obj);
                break;
            case 24:
                onChanged$24(this, obj);
                break;
            case MotionEventCompat.AXIS_TILT /* 25 */:
                onChanged$25(this, obj);
                break;
        }
    }

    public AObserverS277S0100000_51(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }

    public static final void onChanged$15(AObserverS277S0100000_51 aObserverS277S0100000_51, Object obj) {
        ((Number) obj).intValue();
        ((C2361211HOi) aObserverS277S0100000_51.l0).LIZLLL();
    }

    public static final void onChanged$16(AObserverS277S0100000_51 aObserverS277S0100000_51, Object obj) {
        ((Number) obj).intValue();
        ((C2361201HOh) aObserverS277S0100000_51.l0).LIZLLL();
    }

    public static final void onChanged$17(AObserverS277S0100000_51 aObserverS277S0100000_51, Object it) {
        Intrinsics.checkNotNullParameter(it, "it");
        ((C2361201HOh) aObserverS277S0100000_51.l0).LIZLLL();
    }

    public static final void onChanged$5(AObserverS277S0100000_51 aObserverS277S0100000_51, Object obj) {
        ((LiveLocalLifePagedGoodsAdapter) aObserverS277S0100000_51.l0).d.invoke();
    }

    public static final void onChanged$0(AObserverS277S0100000_51 aObserverS277S0100000_51, Object obj) {
        ((Number) obj).intValue();
        C2361241HOl c2361241HOl = (C2361241HOl) aObserverS277S0100000_51.l0;
        DataCenter dataCenter = c2361241HOl.LIZLLL;
        VideoViewParams videoViewParams = null;
        if (dataCenter != null) {
            videoViewParams = (VideoViewParams) dataCenter.get("live_render_view_params", (String) null);
        }
        c2361241HOl.LJ(videoViewParams);
    }

    public static final void onChanged$11(AObserverS277S0100000_51 aObserverS277S0100000_51, Object obj) {
        GoodsShelvesContentFragment goodsShelvesContentFragment;
        LiveGoodsShelvesResponse liveGoodsShelvesResponse;
        Boolean it = (Boolean) obj;
        Intrinsics.checkNotNullExpressionValue(it, "it");
        if (it.booleanValue() && (liveGoodsShelvesResponse = (goodsShelvesContentFragment = (GoodsShelvesContentFragment) aObserverS277S0100000_51.l0).f8004m) != null) {
            goodsShelvesContentFragment.uV(liveGoodsShelvesResponse);
        }
    }

    public static final void onChanged$12(AObserverS277S0100000_51 aObserverS277S0100000_51, Object obj) {
        LynxTopBarCreator lynxTopBarCreator = ((GoodsShelvesContentFragment) aObserverS277S0100000_51.l0).zV().LIZ;
        List<? extends Object> listListOf = CollectionsKt__CollectionsJVMKt.listOf(obj);
        lynxTopBarCreator.getClass();
        C2321541FnJ c2321541FnJ = (C2321541FnJ) lynxTopBarCreator.LIZ;
        if (c2321541FnJ != null) {
            c2321541FnJ.onEvent("goodsShelvesSlide", listListOf);
        }
    }

    public static final void onChanged$2(AObserverS277S0100000_51 aObserverS277S0100000_51, Object obj) {
        ((Number) obj).intValue();
        C2361231HOk c2361231HOk = (C2361231HOk) aObserverS277S0100000_51.l0;
        DataCenter dataCenter = c2361231HOk.LIZLLL;
        VideoViewParams videoViewParams = null;
        if (dataCenter != null) {
            videoViewParams = (VideoViewParams) dataCenter.get("live_render_view_params", (String) null);
        }
        c2361231HOk.LIZLLL(videoViewParams);
    }

    public static final void onChanged$24(AObserverS277S0100000_51 aObserverS277S0100000_51, Object obj) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        C1HOP c1hop = (C1HOP) aObserverS277S0100000_51.l0;
        c1hop.vh(LivePlatformPlayerManager.curPlayer(c1hop.c, false));
        C1HOU c1hou = ((C1HOP) aObserverS277S0100000_51.l0).e;
        if (c1hou != null) {
            c1hou.LJFF(zBooleanValue);
        }
    }

    public static final void onChanged$25(AObserverS277S0100000_51 aObserverS277S0100000_51, Object obj) {
        String sei = (String) obj;
        Intrinsics.checkNotNullParameter(sei, "sei");
        ((C1HOP) aObserverS277S0100000_51.l0).uh("onSei");
        C2182191ALu.LIZ.LIZIZ(((C1HOP) aObserverS277S0100000_51.l0).Lg(), sei);
    }

    public static final void onChanged$7(AObserverS277S0100000_51 aObserverS277S0100000_51, Object obj) {
        int i;
        AbstractC2342361Gfn abstractC2342361Gfn = ((GoodsShelvesContentFragment) aObserverS277S0100000_51.l0).u;
        if (abstractC2342361Gfn instanceof GoodsShelvesPagingFragment) {
            GoodsShelvesPagingFragment goodsShelvesPagingFragment = (GoodsShelvesPagingFragment) abstractC2342361Gfn;
            if (goodsShelvesPagingFragment.f != null) {
                i = UserPublishActiveness.INVALID_VALUE;
            } else {
                i = -1;
            }
            goodsShelvesPagingFragment.HV().LLLLLLJ(goodsShelvesPagingFragment.k, i);
        }
    }

    public static final void onChanged$1(AObserverS277S0100000_51 aObserverS277S0100000_51, Object obj) {
        VideoViewParams videoViewParams;
        KVData t2 = (KVData) obj;
        Intrinsics.checkNotNullParameter(t2, "t");
        if (Intrinsics.areEqual(t2.getKey(), "live_render_view_params") && (videoViewParams = (VideoViewParams) t2.getData()) != null) {
            ((C2361241HOl) aObserverS277S0100000_51.l0).LJ(videoViewParams);
        }
    }

    public static final void onChanged$13(AObserverS277S0100000_51 aObserverS277S0100000_51, Object obj) {
        Boolean needRequest = (Boolean) obj;
        Intrinsics.checkNotNullExpressionValue(needRequest, "needRequest");
        if (needRequest.booleanValue()) {
            GoodsShelvesContentFragment.wV((GoodsShelvesContentFragment) aObserverS277S0100000_51.l0, 1, 0, null, null, 30);
            ((GoodsShelvesContentFragment) aObserverS277S0100000_51.l0).d.V.setValue(Boolean.FALSE);
        }
    }

    public static final void onChanged$14(AObserverS277S0100000_51 aObserverS277S0100000_51, Object obj) {
        String idStr;
        String it = (String) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ((LivePreviewGameStickerWidgetV2) aObserverS277S0100000_51.l0).xi("onSei");
        ((LivePreviewGameStickerWidgetV2) aObserverS277S0100000_51.l0).getClass();
        C1HOT c1hotZi = LivePreviewGameStickerWidgetV2.zi();
        if (c1hotZi != null) {
            c1hotZi.getTaskManager();
            C2182191ALu c2182191ALu = C2182191ALu.LIZ;
            Room room = ((LivePreviewGameStickerWidgetV2) aObserverS277S0100000_51.l0).o;
            if (room == null || (idStr = room.getIdStr()) == null) {
                idStr = "";
            }
            c2182191ALu.LIZIZ(idStr, it);
        }
    }

    public static final void onChanged$23(AObserverS277S0100000_51 aObserverS277S0100000_51, Object obj) {
        ((C1HOP) aObserverS277S0100000_51.l0).g = (IMessageManager) ((KVData) obj).getData();
        IMessageManager iMessageManager = ((C1HOP) aObserverS277S0100000_51.l0).g;
        if (iMessageManager != null) {
            iMessageManager.addMessageListener(MessageType.GAME_ROOM_STICKER_OPR_MESSAGE.getIntType(), ((C1HOP) aObserverS277S0100000_51.l0).r);
        }
    }

    public static final void onChanged$3(AObserverS277S0100000_51 aObserverS277S0100000_51, Object obj) {
        VideoViewParams videoViewParams;
        KVData t2 = (KVData) obj;
        Intrinsics.checkNotNullParameter(t2, "t");
        if (Intrinsics.areEqual(t2.getKey(), "live_render_view_params") && (videoViewParams = (VideoViewParams) t2.getData()) != null) {
            ((C2361231HOk) aObserverS277S0100000_51.l0).LIZLLL(videoViewParams);
        }
    }

    public static final void onChanged$4(AObserverS277S0100000_51 aObserverS277S0100000_51, Object obj) {
        Boolean it = (Boolean) obj;
        LiveLocalLifePagedGoodsAdapter liveLocalLifePagedGoodsAdapter = (LiveLocalLifePagedGoodsAdapter) aObserverS277S0100000_51.l0;
        Intrinsics.checkNotNullExpressionValue(it, "it");
        boolean zBooleanValue = it.booleanValue();
        if (zBooleanValue != liveLocalLifePagedGoodsAdapter.b) {
            liveLocalLifePagedGoodsAdapter.b = zBooleanValue;
            if (zBooleanValue) {
                liveLocalLifePagedGoodsAdapter.LLLLLJIL(new ALambdaS882S0100000_51(liveLocalLifePagedGoodsAdapter, 192));
            } else {
                liveLocalLifePagedGoodsAdapter.LLLLLJIL(new ALambdaS882S0100000_51(liveLocalLifePagedGoodsAdapter, 193));
            }
        }
    }

    public static final void onChanged$6(AObserverS277S0100000_51 aObserverS277S0100000_51, Object obj) {
        LiveLocalLifeMessage liveLocalLifeMessage = new LiveLocalLifeMessage();
        liveLocalLifeMessage.type = -1;
        C2341851Gey c2341851Gey = new C2341851Gey(-1, -1L, null, null, null, null, null, null, null, false);
        c2341851Gey.LJIIJ = "from_shelves_method";
        liveLocalLifeMessage.messageBody = c2341851Gey;
        GoodsShelvesContentFragment.wV((GoodsShelvesContentFragment) aObserverS277S0100000_51.l0, 1, 1, (Map) obj, liveLocalLifeMessage, 8);
    }

    public static final void onChanged$10(AObserverS277S0100000_51 aObserverS277S0100000_51, Object obj) {
        C1511280pJz c1511280pJz = (C1511280pJz) obj;
        ((GoodsShelvesContentFragment) aObserverS277S0100000_51.l0).u.AV(c1511280pJz.LIZ, c1511280pJz.LIZIZ);
        C2342221GfZ c2342221GfZ = ((GoodsShelvesContentFragment) aObserverS277S0100000_51.l0).d.B;
        if (c2342221GfZ != null) {
            c2342221GfZ.LIZ(MapsKt__MapsKt.mapOf(TuplesKt.to("tab_id", Integer.valueOf(c1511280pJz.LIZ)), TuplesKt.to("need_showing", Boolean.valueOf(c1511280pJz.LIZIZ))), "tabClick");
        }
    }

    public static final void onChanged$21(AObserverS277S0100000_51 aObserverS277S0100000_51, Object obj) {
        boolean z;
        C21630519eG data = (C21630519eG) obj;
        Intrinsics.checkNotNullParameter(data, "data");
        if (data.LIZJ == 3) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("state is ");
            sb.append(data.LIZJ);
            sb.append(" to clear task");
            C779860Ubl.LIZJ("DyliteGoldWechatTaskServiceImpl", StringBuilderCache.release(sb));
            WeChatTaskRulesManager weChatTaskRulesManager = ((DyliteGoldWechatTaskServiceImpl) aObserverS277S0100000_51.l0).rulesManager;
            weChatTaskRulesManager.LJ = null;
            weChatTaskRulesManager.LIZIZ.clear();
            weChatTaskRulesManager.LIZJ.clear();
        }
        if (data.LIZJ == 2) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("state is ");
            sb2.append(data.LIZJ);
            sb2.append(" to end this aid:");
            sb2.append(data.LIZ);
            C779860Ubl.LIZJ("DyliteGoldWechatTaskServiceImpl", StringBuilderCache.release(sb2));
            WeChatTaskRulesManager weChatTaskRulesManager2 = ((DyliteGoldWechatTaskServiceImpl) aObserverS277S0100000_51.l0).rulesManager;
            String str = data.LIZ;
            weChatTaskRulesManager2.getClass();
            if (!TextUtils.isEmpty(str)) {
                TypeIntrinsics.asMutableMap(weChatTaskRulesManager2.LIZIZ).remove(str);
            }
        }
    }

    public static final void onChanged$22(AObserverS277S0100000_51 aObserverS277S0100000_51, Object obj) {
        C1355760lH9 data = (C1355760lH9) obj;
        Intrinsics.checkNotNullParameter(data, "data");
        int i = data.LIZJ;
        if (i == 2 || i == 3) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("state is ");
            sb.append(data.LIZJ);
            sb.append(" to clear task");
            C779860Ubl.LIZJ("SocialGoldServiceImpl", StringBuilderCache.release(sb));
            C1GPP c1gpp = ((SocialGoldServiceImpl) aObserverS277S0100000_51.l0).rulesManager;
            c1gpp.LJI = null;
            c1gpp.LIZIZ.clear();
            c1gpp.LIZJ.clear();
            c1gpp.LIZLLL.clear();
            c1gpp.LJ.clear();
            c1gpp.LJFF.clear();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:48:0x00a8  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void onChanged$8(Y.AObserverS277S0100000_51 r4, java.lang.Object r5) {
        /*
            java.lang.Object r1 = r4.l0
            com.bytedance.locallife.live.goodsshelves.ui.GoodsShelvesContentFragment r1 = (com.bytedance.locallife.live.goodsshelves.ui.GoodsShelvesContentFragment) r1
            X.1Gfn r0 = r1.u
            boolean r0 = r0 instanceof com.bytedance.locallife.live.goodsshelves.ui.GoodsShelvesPagingFragment
            if (r0 == 0) goto L91
            java.lang.String r0 = r1.c
            com.bytedance.locallife.live.viewmodel.LiveLocalLifeViewModel r0 = X.C1511300pK1.LIZ(r0)
            r3 = 0
            if (r0 == 0) goto L38
            com.bytedance.locallife.live.goodsshelves.ui.GoodsShelvesDialogFragment r1 = r0.G
            if (r1 == 0) goto L38
            java.lang.Object r0 = r4.l0
            com.bytedance.locallife.live.goodsshelves.ui.GoodsShelvesContentFragment r0 = (com.bytedance.locallife.live.goodsshelves.ui.GoodsShelvesContentFragment) r0
            com.bytedance.locallife.live.goodsshelves.viewmodel.LiveGoodsShelvesViewModel r0 = r0.d
            androidx.lifecycle.MutableLiveData<X.1Gep> r0 = r0.I
            java.lang.Object r0 = r0.getValue()
            X.1Gep r0 = (X.C2341761Gep) r0
            if (r0 == 0) goto Laa
            com.bytedance.locallife.live.goodsshelves.bean.LiveGoodsShelvesResponse r0 = r0.e
            if (r0 == 0) goto Laa
            java.util.List r0 = r0.getCard_list()
            if (r0 == 0) goto Laa
            int r0 = r0.size()
        L35:
            r1.setProductCount(r0)
        L38:
            java.lang.Object r0 = r4.l0
            com.bytedance.locallife.live.goodsshelves.ui.GoodsShelvesContentFragment r0 = (com.bytedance.locallife.live.goodsshelves.ui.GoodsShelvesContentFragment) r0
            X.1Gfn r5 = r0.u
            com.bytedance.locallife.live.goodsshelves.ui.GoodsShelvesPagingFragment r5 = (com.bytedance.locallife.live.goodsshelves.ui.GoodsShelvesPagingFragment) r5
            com.bytedance.locallife.live.goodsshelves.viewmodel.LiveGoodsShelvesViewModel r0 = r0.d
            androidx.lifecycle.MutableLiveData<X.1Gep> r0 = r0.I
            java.lang.Object r4 = r0.getValue()
            X.1Gep r4 = (X.C2341761Gep) r4
            if (r4 == 0) goto La8
            r5.getClass()
            com.bytedance.locallife.live.goodsshelves.bean.LiveGoodsShelvesResponse r0 = r4.e
            if (r0 == 0) goto La8
            int r0 = r0.getLive_room_type()
        L57:
            r5.j = r0
            com.bytedance.locallife.live.goodsshelves.service.CardShowManager r2 = r5.l
            if (r2 == 0) goto L6a
            if (r4 == 0) goto La5
            com.bytedance.locallife.live.goodsshelves.bean.LiveGoodsShelvesResponse r0 = r4.e
            if (r0 == 0) goto La5
            long r0 = r0.getServer_time()
        L67:
            r2.setServerTime(r0)
        L6a:
            r5.k = r4
            if (r4 == 0) goto L92
            com.bytedance.locallife.live.goodsshelves.bean.LiveGoodsShelvesResponse r0 = r4.e
            if (r0 == 0) goto L92
            int r0 = r0.getSelectedTabId()
        L76:
            r5.e = r0
            com.bytedance.locallife.live.goodsshelves.adapter.LiveLocalLifePagedGoodsAdapter r2 = r5.HV()
            androidx.fragment.app.FragmentActivity r1 = r5.getActivity()
            if (r4 == 0) goto L8d
            r2.getClass()
            com.bytedance.locallife.live.goodsshelves.bean.LiveGoodsShelvesResponse r0 = r4.e
            if (r0 == 0) goto L8d
            int r3 = r0.getLive_room_type()
        L8d:
            r2.h = r3
            r2.i = r1
        L91:
            return
        L92:
            kotlin.Lazy r0 = com.bytedance.locallife.live.goodsshelves.manager.ShelfDefaultTabManager.LIZ
            if (r4 == 0) goto La3
            com.bytedance.locallife.live.goodsshelves.bean.LiveGoodsShelvesResponse r0 = r4.e
            if (r0 == 0) goto La3
            com.bytedance.locallife.live.goodsshelves.bean.LynxTopbarData r0 = r0.getLynxTopbarData()
        L9e:
            int r0 = com.bytedance.locallife.live.goodsshelves.manager.ShelfDefaultTabManager.LIZ(r0)
            goto L76
        La3:
            r0 = 0
            goto L9e
        La5:
            r0 = -1
            goto L67
        La8:
            r0 = 0
            goto L57
        Laa:
            r0 = 0
            goto L35
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.AObserverS277S0100000_51.onChanged$8(Y.AObserverS277S0100000_51, java.lang.Object):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:178:0x03cd  */
    /* JADX WARN: Removed duplicated region for block: B:185:0x03e5  */
    /* JADX WARN: Removed duplicated region for block: B:186:0x03ea  */
    /* JADX WARN: Removed duplicated region for block: B:187:0x03ef  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00ef  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0100  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x010b  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0115  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0128  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x012a  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x013b  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0185  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0189  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x01a4 A[LOOP:0: B:78:0x019e->B:80:0x01a4, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:81:0x01b2  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x01b7  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x01c6  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void onChanged$9(Y.AObserverS277S0100000_51 r21, java.lang.Object r22) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 1076
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.AObserverS277S0100000_51.onChanged$9(Y.AObserverS277S0100000_51, java.lang.Object):void");
    }
}
