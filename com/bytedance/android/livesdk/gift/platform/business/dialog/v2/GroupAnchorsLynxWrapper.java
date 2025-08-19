package com.bytedance.android.livesdk.gift.platform.business.dialog.v2;

import X.C1486800ogV;
import X.C1646450sq0;
import X.C1646710sqQ;
import X.C1650630swk;
import X.C17AI;
import X.C17MJ;
import X.C21240917xc;
import X.C21241117xe;
import X.C266510APu;
import X.C946800adX;
import android.content.Context;
import android.net.Uri;
import com.GlobalProxyLancet;
import com.bytedance.android.live.GsonHelper;
import com.bytedance.android.live.api.IFollowInfo;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.repo.receiver.GiftReceiverRepoService;
import com.bytedance.android.livesdk.gift.platform.core.scope.GiftScope;
import com.bytedance.android.scope.ScopeManager;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.ALambdaS927S0100000_43;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes39.dex */
public final class GroupAnchorsLynxWrapper {
    public static final /* synthetic */ int LIZJ = 0;
    public final Context LIZ;
    public C17MJ LIZIZ;

    public final void LIZ() {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "GroupAnchorsLynxWrapper_release");
        transmitHandler.post(new Runnable() { // from class: X.17xb
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.LIZIZ = null;
            }
        });
    }

    public final void LIZIZ() {
        Object objLJFF;
        LIZ();
        C266510APu c266510APuLJIIJJI = null;
        String strLIZIZ = ((C1646710sqQ) C1646450sq0.LIZIZ.getValue(null, C1646450sq0.LIZ[0])).LIZIZ();
        GiftScope giftScopeLIZIZ = C1650630swk.LIZIZ();
        if (giftScopeLIZIZ != null) {
            ScopeManager.LIZ.getClass();
            objLJFF = ScopeManager.LJFF(giftScopeLIZIZ, GiftReceiverRepoService.class);
        } else {
            objLJFF = null;
        }
        GiftReceiverRepoService giftReceiverRepoService = (GiftReceiverRepoService) objLJFF;
        if (giftReceiverRepoService != null) {
            c266510APuLJIIJJI = giftReceiverRepoService.LJIIJJI();
        }
        this.LIZIZ = ((C17AI) C1486800ogV.LIZ(C17AI.class)).W7(this.LIZ, Uri.parse(strLIZIZ).buildUpon().appendQueryParameter("group_live_data", GsonProtectorUtils.toJson(GsonHelper.get(), LIZJ(c266510APuLJIIJJI))).build(), new ALambdaS927S0100000_43(this, 301));
    }

    public GroupAnchorsLynxWrapper(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.LIZ = context;
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [X.17xc] */
    /* JADX WARN: Type inference failed for: r3v0, types: [X.17xg] */
    /* JADX WARN: Type inference failed for: r4v0, types: [X.17xd, java.lang.Object] */
    public static C21240917xc LIZJ(C266510APu c266510APu) {
        long followerCount;
        if (c266510APu == null) {
            return null;
        }
        ?? r2 = new Object() { // from class: X.17xc

            @SerializedName("group_show_users")
            public List<C21241017xd> LIZ;

            @SerializedName("description_style")
            public long LIZIZ;

            @SerializedName(MiPushMessage.KEY_TITLE)
            public String LIZJ;

            @SerializedName("sub_title")
            public String LIZLLL;

            @SerializedName("background_image")
            public IImageModel LJ;

            @SerializedName("group_show_scene")
            public int LJFF;

            @SerializedName("is_live_show")
            public boolean LJI;

            @SerializedName("toast_text")
            public String LJII = "";

            @SerializedName("server_time")
            public long LJIIIIZZ;

            public final void LIZ(IImageModel iImageModel) {
                this.LJ = iImageModel;
            }

            public final void LIZIZ(long j) {
                this.LIZIZ = j;
            }

            public final void LIZJ(int i) {
                this.LJFF = i;
            }

            public final void LIZLLL(List<C21241017xd> list) {
                this.LIZ = list;
            }

            public final void LJ(boolean z) {
                this.LJI = z;
            }

            public final void LJFF(long j) {
                this.LJIIIIZZ = j;
            }

            public final void LJI(String str) {
                this.LIZLLL = str;
            }

            public final void LJII(String str) {
                this.LIZJ = str;
            }

            public final void LJIIIIZZ(String str) {
                Intrinsics.checkNotNullParameter(str, "<set-?>");
                this.LJII = str;
            }
        };
        r2.LIZIZ(c266510APu.LIZIZ);
        r2.LJII(c266510APu.LIZJ);
        r2.LJI(c266510APu.LIZLLL);
        r2.LIZ(c266510APu.LJ);
        r2.LIZJ(c266510APu.LJFF);
        r2.LJ(c266510APu.LJI);
        String toastText = c266510APu.LJII;
        Intrinsics.checkNotNullExpressionValue(toastText, "toastText");
        r2.LJIIIIZZ(toastText);
        List<C21241117xe> groupShowUsers = c266510APu.LIZ;
        Intrinsics.checkNotNullExpressionValue(groupShowUsers, "groupShowUsers");
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(groupShowUsers, 10));
        for (C21241117xe c21241117xe : groupShowUsers) {
            ?? r4 = new Object() { // from class: X.17xd

                @SerializedName("group_show_user")
                public C21241317xg LIZ;

                @SerializedName(MiPushMessage.KEY_DESC)
                public String LIZIZ;

                @SerializedName("send_button_text")
                public String LIZJ;

                @SerializedName("group_show_fan_ticket_count")
                public long LIZLLL;

                @SerializedName("group_show_cur_round_fan_ticket_count")
                public long LJ;

                @SerializedName("show_end_time")
                public long LJFF;

                @SerializedName("identity_label")
                public int LJI;

                @SerializedName("live_avatar_frame_image")
                public IImageModel LJII;

                @SerializedName("bg_image")
                public IImageModel LJIIIIZZ;

                @SerializedName("show_status_label")
                public C266700AQn LJIIIZ;

                @SerializedName("is_best_shower")
                public boolean LJIIJ;

                @SerializedName("show_status")
                public int LJIIJJI;

                public final void LIZ(int i) {
                    this.LJI = i;
                }

                public final void LIZIZ(IImageModel iImageModel) {
                    this.LJII = iImageModel;
                }

                public final void LIZJ(IImageModel iImageModel) {
                    this.LJIIIIZZ = iImageModel;
                }

                public final void LIZLLL(boolean z) {
                    this.LJIIJ = z;
                }

                public final void LJ(long j) {
                    this.LJ = j;
                }

                public final void LJFF(String str) {
                    this.LIZIZ = str;
                }

                public final void LJI(long j) {
                    this.LIZLLL = j;
                }

                public final void LJII(String str) {
                    this.LIZJ = str;
                }

                public final void LJIIIIZZ(long j) {
                    this.LJFF = j;
                }

                public final void LJIIIZ(int i) {
                    this.LJIIJJI = i;
                }

                public final void LJIIJ(C266700AQn c266700AQn) {
                    this.LJIIIZ = c266700AQn;
                }

                public final void LJIIJJI(C21241317xg c21241317xg) {
                    this.LIZ = c21241317xg;
                }
            };
            r4.LJFF(c21241117xe.LIZIZ);
            r4.LJII(c21241117xe.LIZJ);
            r4.LJI(c21241117xe.LIZLLL);
            r4.LJ(c21241117xe.LJ);
            r4.LJIIIIZZ(c21241117xe.LJFF);
            r4.LIZ(c21241117xe.LJI);
            r4.LIZIZ(c21241117xe.LJII);
            r4.LIZJ(c21241117xe.LJIIIIZZ);
            r4.LJIIJ(c21241117xe.LJIIIZ);
            r4.LIZLLL(c21241117xe.LJIIJ);
            r4.LJIIIZ(c21241117xe.LJIIJJI);
            ?? r3 = new Object() { // from class: X.17xg

                @SerializedName("avatar_thumb")
                public IImageModel LIZ;

                @SerializedName("nickname")
                public String LIZIZ;

                @SerializedName("follower_count")
                public long LIZJ;

                @SerializedName("id")
                public String LIZLLL = "";

                @SerializedName("sec_uid")
                public String LJ;

                public final void LIZ(IImageModel iImageModel) {
                    this.LIZ = iImageModel;
                }

                public final void LIZIZ(long j) {
                    this.LIZJ = j;
                }

                public final void LIZLLL(String str) {
                    this.LIZIZ = str;
                }

                public final void LJ(String str) {
                    this.LJ = str;
                }

                public final void LIZJ(String str) {
                    Intrinsics.checkNotNullParameter(str, "<set-?>");
                    this.LIZLLL = str;
                }
            };
            r3.LIZJ(c21241117xe.LIZ.getIdString());
            r3.LIZ(c21241117xe.LIZ.getAvatarThumb());
            r3.LIZLLL(c21241117xe.LIZ.getNickName());
            IFollowInfo followInfo = c21241117xe.LIZ.getFollowInfo();
            if (followInfo != null) {
                followerCount = followInfo.getFollowerCount();
            } else {
                followerCount = 0;
            }
            r3.LIZIZ(followerCount);
            r3.LJ(c21241117xe.LIZ.getSecUid());
            r4.LJIIJJI(r3);
            arrayList.add(r4);
        }
        r2.LIZLLL(arrayList);
        r2.LJFF(C946800adX.LIZIZ());
        return r2;
    }
}
