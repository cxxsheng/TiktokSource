package X;

import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.base.model.user.IUser;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.dmt.ui.utils.ScreenUtils;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.aspect.utils.NoDoubleClickUtils;
import com.ss.android.ugc.aweme.base.FrescoHelper;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.discover.model.ChallengeCoverRoomData;
import com.ss.android.ugc.aweme.discover.model.ChallengeCoverShopData;
import com.ss.android.ugc.aweme.discover.model.ChallengeECLiveCard;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.live.LiveOuterService;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;

/* renamed from: X.0aVD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C941640aVD extends RecyclerView.Adapter<C941650aVE> {
    public final List<ChallengeECLiveCard> a = new ArrayList();
    public String b;
    public String c;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return ((ArrayList) this.a).size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        int i2 = C941650aVE.h;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d070f, parent, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        return new C941650aVE(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        boolean z;
        String shopName;
        String packedRoomData;
        IImageModel avatarThumb;
        String nickName;
        long jLongValue;
        String roomId;
        Long longOrNull;
        final C941650aVE holder = (C941650aVE) viewHolder;
        Intrinsics.checkNotNullParameter(holder, "holder");
        final ChallengeECLiveCard ecLiveCard = (ChallengeECLiveCard) ((ArrayList) this.a).get(i);
        if (((ArrayList) this.a).size() == 1) {
            z = true;
        } else {
            z = false;
        }
        List<ChallengeECLiveCard> list = this.a;
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
        Iterator it = ((ArrayList) list).iterator();
        while (it.hasNext()) {
            ChallengeCoverRoomData roomData = ((ChallengeECLiveCard) it.next()).getRoomData();
            if (roomData != null && (roomId = roomData.getRoomId()) != null && (longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(roomId)) != null) {
                jLongValue = longOrNull.longValue();
            } else {
                jLongValue = 0;
            }
            arrayList.add(Long.valueOf(jLongValue));
        }
        final long[] roomIds = CollectionsKt___CollectionsKt.toLongArray(arrayList);
        final String str = this.b;
        final String str2 = this.c;
        holder.getClass();
        Intrinsics.checkNotNullParameter(ecLiveCard, "ecLiveCard");
        Intrinsics.checkNotNullParameter(roomIds, "roomIds");
        if (z) {
            float f = holder.itemView.getLayoutParams().height;
            float f2 = holder.itemView.getLayoutParams().width;
            float screenWidth = ScreenUtils.getScreenWidth(holder.itemView.getContext()) - (2 * UIUtils.dip2Px(holder.itemView.getContext(), 16.0f));
            holder.itemView.getLayoutParams().height = (int) ((screenWidth / f2) * f);
            holder.itemView.getLayoutParams().width = (int) screenWidth;
        }
        String cardCoverUrl = ecLiveCard.getCardCoverUrl();
        if (cardCoverUrl != null) {
            FrescoHelper.bindImage(holder.a, cardCoverUrl);
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(holder.a, new View.OnClickListener() { // from class: X.0aVC
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ViewEventTracker.onViewClick(view);
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    LIZ(this, view);
                } else {
                    OperateMonitor.onClick(view, ViewOnClickListenerC941630aVC.class.getName());
                    LIZ(this, view);
                }
            }

            public static void LIZ(ViewOnClickListenerC941630aVC viewOnClickListenerC941630aVC, View view) {
                String roomId2;
                String shopId;
                boolean z2;
                ChallengeCoverRoomData roomData2;
                String shopSchema;
                Integer coverLinkType;
                String shopId2;
                viewOnClickListenerC941630aVC.getClass();
                String simpleName = null;
                if (!NoDoubleClickUtils.isDoubleClick(view)) {
                    EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                    String str3 = str;
                    String str4 = "";
                    if (str3 == null) {
                        str3 = "";
                    }
                    eventMapBuilderNewBuilder.appendParam("challenge_id", str3);
                    String str5 = str2;
                    if (str5 == null) {
                        str5 = "";
                    }
                    eventMapBuilderNewBuilder.appendParam("task_id", str5);
                    ChallengeCoverRoomData roomData3 = ecLiveCard.getRoomData();
                    if (roomData3 == null || (roomId2 = roomData3.getRoomId()) == null) {
                        roomId2 = "";
                    }
                    eventMapBuilderNewBuilder.appendParam("room_id", roomId2);
                    TrackerAttributionWrapper.mobClickHelperOnEventV3("click_challenge_room_card", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.commerce_challenge_impl.adapter.HorizontalSlideECLiveViewHolder", "com.ss.android.ugc.aweme.commerce_challenge_impl.adapter.HorizontalSlideECLiveViewHolder$bind$2", "com_ss_android_ugc_aweme_commerce_challenge_impl_adapter_HorizontalSlideECLiveViewHolder$bind$2__onClick$___twin___", "(Landroid/view/View;)V", "0");
                    C941650aVE c941650aVE = holder;
                    ChallengeECLiveCard challengeECLiveCard = ecLiveCard;
                    c941650aVE.getClass();
                    ChallengeCoverShopData shopData = challengeECLiveCard.getShopData();
                    if (shopData != null) {
                        shopId = shopData.getShopId();
                    } else {
                        shopId = null;
                    }
                    if (shopId != null && shopId.length() != 0) {
                        z2 = false;
                    } else {
                        z2 = true;
                    }
                    if (!z2 && (coverLinkType = challengeECLiveCard.getCoverLinkType()) != null && coverLinkType.intValue() == 2) {
                        EventMapBuilder eventMapBuilderNewBuilder2 = EventMapBuilder.newBuilder();
                        eventMapBuilderNewBuilder2.appendParam("EVENT_ORIGIN_FEATURE", "TEMAI");
                        eventMapBuilderNewBuilder2.appendParam("store_type", "shop");
                        ChallengeCoverShopData shopData2 = challengeECLiveCard.getShopData();
                        if (shopData2 != null && (shopId2 = shopData2.getShopId()) != null) {
                            str4 = shopId2;
                        }
                        eventMapBuilderNewBuilder2.appendParam("shop_id", str4);
                        eventMapBuilderNewBuilder2.appendParam("entrance_location", "challenge_shop_card");
                        TrackerAttributionWrapper.mobClickHelperOnEventV3("click_store_entrance", eventMapBuilderNewBuilder2.builder(), "com.ss.android.ugc.aweme.commerce_challenge_impl.adapter.HorizontalSlideECLiveViewHolder", "com.ss.android.ugc.aweme.commerce_challenge_impl.adapter.HorizontalSlideECLiveViewHolder", "tryMobShop", "(Lcom/ss/android/ugc/aweme/discover/model/ChallengeECLiveCard;)V", "0");
                    }
                    Integer coverLinkType2 = ecLiveCard.getCoverLinkType();
                    if (coverLinkType2 != null) {
                        if (coverLinkType2.intValue() == 2) {
                            ChallengeCoverShopData shopData3 = ecLiveCard.getShopData();
                            if (shopData3 != null) {
                                shopSchema = shopData3.getShopSchema();
                            } else {
                                shopSchema = null;
                            }
                            C2249061Cth.LIZLLL();
                            C2249061Cth c2249061Cth = C2249061Cth.LJFF;
                            Context context = holder.itemView.getContext();
                            Intrinsics.checkNotNull(context, "null cannot be cast to non-null type android.app.Activity");
                            c2249061Cth.LJI((Activity) context, shopSchema);
                        } else if (coverLinkType2.intValue() == 1) {
                            C941650aVE c941650aVE2 = holder;
                            ChallengeECLiveCard challengeECLiveCard2 = ecLiveCard;
                            c941650aVE2.getClass();
                            if (challengeECLiveCard2 != null && (roomData2 = challengeECLiveCard2.getRoomData()) != null && !TextUtils.isEmpty(roomData2.getPackedRoomData())) {
                                try {
                                    Room room = (Room) GsonUtil.fromJson(roomData2.getPackedRoomData(), Room.class);
                                    if (room != null) {
                                        C941650aVE c941650aVE3 = holder;
                                        long[] jArr = roomIds;
                                        Context context2 = c941650aVE3.itemView.getContext();
                                        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                                        C923160a1P c923160a1P = new C923160a1P(context2, room);
                                        AbstractC922680a0d abstractC922680a0d = c923160a1P.LIZIZ;
                                        abstractC922680a0d.LJ = "challenge";
                                        abstractC922680a0d.LJFF = "challenge_room_card";
                                        abstractC922680a0d.LJIIJJI = jArr;
                                        LiveOuterService.LLLLLLIL().LJJLIL();
                                        C620150ODy.LIZ.LIZJ(c923160a1P);
                                    }
                                } catch (Exception e) {
                                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com15.ada.hor4", "exlivd", "java/lang/Exception", ProfileManager.VERSION);
                                }
                            }
                        }
                    }
                }
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append(",2,");
                        sb.append(viewOnClickListenerC941630aVC.toString());
                        sb.append(',');
                        if (view != null) {
                            simpleName = view.getClass().getSimpleName();
                        }
                        sb.append(simpleName);
                        sb.append(',');
                        sb.append(strLIZ);
                        C0XNL.LIZJ.LIZ(sb.toString());
                    }
                } catch (Exception e2) {
                    CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.com15.ada.HorizontalSlideECLiveViewHolder$bind$2", "com_ss_android_ugc_aweme_commerce_challenge_impl_adapter_HorizontalSlideECLiveViewHolder$bind$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        });
        Integer coverLinkType = ecLiveCard.getCoverLinkType();
        String shopLogo = null;
        urls = null;
        List<String> urls = null;
        String str3 = "";
        if (coverLinkType != null && coverLinkType.intValue() == 1) {
            ChallengeCoverRoomData roomData2 = ecLiveCard.getRoomData();
            if (roomData2 == null || (packedRoomData = roomData2.getPackedRoomData()) == null) {
                packedRoomData = "";
            }
            try {
                Room room = (Room) C09E0.LIZ().fromJson(packedRoomData, Room.class);
                if (room != null) {
                    holder.e.setText(holder.h2(room.getUserCount()));
                    holder.b.setText(room.getTitle());
                    DmtTextView dmtTextView = holder.d;
                    IUser iUserAuthor = room.author();
                    if (iUserAuthor != null && (nickName = iUserAuthor.getNickName()) != null) {
                        str3 = nickName;
                    }
                    dmtTextView.setText(C941650aVE.i2(str3));
                    UrlModel urlModel = new UrlModel();
                    IUser iUserAuthor2 = room.author();
                    if (iUserAuthor2 != null && (avatarThumb = iUserAuthor2.getAvatarThumb()) != null) {
                        urls = avatarThumb.getUrls();
                    }
                    urlModel.setUrlList(urls);
                    LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(C2227308hI.LIZ(urlModel));
                    lightenImageRequestBuilderLoad.into(holder.c);
                    lightenImageRequestBuilderLoad.bitmapConfig(Bitmap.Config.RGB_565);
                    lightenImageRequestBuilderLoad.display();
                    UrlModel urlModel2 = new UrlModel();
                    urlModel2.setUrlList(CollectionsKt__CollectionsJVMKt.listOf(C196800iZ.LIZ()));
                    LightenImageRequestBuilder lightenImageRequestBuilderLoad2 = Lighten.load(C2227308hI.LIZ(urlModel2));
                    lightenImageRequestBuilderLoad2.into(holder.g);
                    lightenImageRequestBuilderLoad2.autoPlayAnimations(true);
                    lightenImageRequestBuilderLoad2.bitmapConfig(Bitmap.Config.RGB_565);
                    lightenImageRequestBuilderLoad2.display();
                    return;
                }
                return;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com15.ada.hor4", "bi", "java/lang/Exception", ProfileManager.VERSION);
                return;
            }
        }
        Integer coverLinkType2 = ecLiveCard.getCoverLinkType();
        if (coverLinkType2 != null && coverLinkType2.intValue() == 2) {
            ChallengeCoverShopData shopData = ecLiveCard.getShopData();
            DmtTextView dmtTextView2 = holder.d;
            if (shopData != null && (shopName = shopData.getShopName()) != null) {
                str3 = shopName;
            }
            dmtTextView2.setText(C941650aVE.i2(str3));
            SmartImageView smartImageView = holder.c;
            if (shopData != null) {
                shopLogo = shopData.getShopLogo();
            }
            FrescoHelper.bindImage(smartImageView, shopLogo);
            holder.f.setVisibility(8);
        }
    }
}
