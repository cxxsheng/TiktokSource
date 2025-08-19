package X;

import Y.ACListenerS19S0200000_6;
import Y.ACListenerS43S0100000_6;
import Y.AObjectS146S0100000_6;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.airbnb.lottie.LottieAnimationView;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.live.base.model.banner.OperationCard;
import com.bytedance.android.live.base.model.banner.OperationMultipleRoom;
import com.bytedance.android.live.base.model.banner.OperationSingleRoom;
import com.bytedance.android.live.base.model.feed.FeedItem;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.room.IRoomService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdkapi.depend.live.ILiveRoomService;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.ies.sdk.widgets.NextLiveData;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenConfig;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.core.converter.BaseImageUrlModel;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0B2Y, reason: invalid class name */
/* loaded from: classes52.dex */
public final class C0B2Y extends C0B2R {
    public static final /* synthetic */ int x = 0;
    public final String j;
    public boolean k;
    public final SmartImageView l;

    /* renamed from: m, reason: collision with root package name */
    public final ViewGroup f1374m;
    public final SmartImageView n;
    public final SmartImageView o;
    public final SmartImageView p;
    public final SmartImageView q;
    public final FrameLayout r;
    public final LottieAnimationView s;

    /* renamed from: t, reason: collision with root package name */
    public final TextView f1375t;
    public final TextView u;
    public boolean v;
    public OperationCard w;

    public final void onSelect() {
        UtilityKotlinExtentionsKt.LJIL(this.s);
        UtilityKotlinExtentionsKt.LJIL(this.r);
        this.s.playAnimation();
        this.v = true;
    }

    /* JADX WARN: Removed duplicated region for block: B:50:0x00bb  */
    @Override // X.C0B2R
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void l2() {
        /*
            r9 = this;
            com.bytedance.android.live.base.model.banner.OperationCard r5 = r9.w
            com.bytedance.android.livesdk.log.ILiveLogger r1 = X.C2359291HGy.LIZLLL()
            java.lang.Class<X.0Aj3> r0 = X.C274780Aj3.class
            com.bytedance.android.livesdk.log.filter.ILiveLogFilter r0 = r1.getFilter(r0)
            java.lang.String r8 = "enter_from_merge"
            java.lang.String r3 = ""
            if (r0 == 0) goto L1e
            java.util.Map r0 = r0.getMap()
            if (r0 == 0) goto L1e
            java.lang.Object r7 = r0.get(r8)
            if (r7 != 0) goto L1f
        L1e:
            r7 = r3
        L1f:
            if (r5 == 0) goto Lbe
            java.lang.Integer r4 = r5.type
        L23:
            r2 = 3
            if (r4 == 0) goto Lbb
            int r1 = r4.intValue()
            r0 = 2
            if (r1 != r0) goto Lb1
            java.lang.String r6 = "single_room"
        L2f:
            java.util.LinkedHashMap r4 = new java.util.LinkedHashMap
            r4.<init>()
            com.bytedance.android.livesdkapi.depend.model.live.Room r0 = r9.g
            if (r0 == 0) goto L44
            com.bytedance.android.live.base.model.user.User r0 = r0.getOwner()
            if (r0 == 0) goto L44
            java.lang.String r1 = r0.getIdString()
            if (r1 != 0) goto L45
        L44:
            r1 = r3
        L45:
            java.lang.String r0 = "anchor_id"
            r4.put(r0, r1)
            com.bytedance.android.livesdkapi.depend.model.live.Room r0 = r9.g
            if (r0 == 0) goto L54
            java.lang.String r1 = r0.getIdStr()
            if (r1 != 0) goto L55
        L54:
            r1 = r3
        L55:
            java.lang.String r0 = "room_id"
            r4.put(r0, r1)
            r4.put(r8, r7)
            java.lang.String r1 = "enter_method"
            java.lang.String r0 = "drawer_operation_card"
            r4.put(r1, r0)
            java.lang.String r1 = "action_type"
            java.lang.String r0 = "click"
            r4.put(r1, r0)
            java.lang.String r0 = "operation_type"
            r4.put(r0, r6)
            com.bytedance.android.livesdkapi.depend.model.live.Room r0 = r9.g
            if (r0 == 0) goto Laf
            java.lang.String r1 = r0.getRequestId()
            if (r1 == 0) goto Laf
        L7a:
            java.lang.String r0 = "request_id"
            r4.put(r0, r1)
            com.bytedance.android.livesdkapi.depend.model.live.Room r0 = r9.g
            if (r0 == 0) goto L8a
            java.lang.String r0 = r0.getLog_pb()
            if (r0 == 0) goto L8a
            r3 = r0
        L8a:
            java.lang.String r0 = "log_pb"
            r4.put(r0, r3)
            r3 = 0
            if (r5 == 0) goto La3
            java.lang.Integer r0 = r5.type
            if (r0 == 0) goto La3
            int r0 = r0.intValue()
            if (r0 != r2) goto La3
            java.lang.String r1 = "is_group_room_outer"
            java.lang.String r0 = "1"
            r4.put(r1, r0)
        La3:
            com.bytedance.android.livesdk.log.ILiveLogger r2 = X.C2359291HGy.LIZLLL()
            java.lang.String r1 = "livesdk_live_show"
            java.lang.Object[] r0 = new java.lang.Object[r3]
            r2.sendLog(r1, r4, r0)
            return
        Laf:
            r1 = r3
            goto L7a
        Lb1:
            int r0 = r4.intValue()
            if (r0 != r2) goto Lbb
            java.lang.String r6 = "group_room"
            goto L2f
        Lbb:
            r6 = r3
            goto L2f
        Lbe:
            r4 = 0
            goto L23
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0B2Y.l2():void");
    }

    @Override // X.C0B2R
    public final void h2(int i, FeedItem feedItem) {
        Integer num;
        List<? extends Room> list;
        String str;
        Room room;
        List<String> list2;
        List<String> list3;
        List<String> list4;
        Room room2;
        ImageModel cover;
        Room room3;
        ImageModel cover2;
        Room room4;
        ImageModel cover3;
        Room room5;
        ImageModel cover4;
        OperationMultipleRoom operationMultipleRoom;
        OperationMultipleRoom operationMultipleRoom2;
        Integer num2;
        Room room6;
        String title;
        String remarkNameOrRealNickName;
        long id;
        Room currentRoomFromRoomContext;
        ImageModel cover5;
        User owner;
        OperationSingleRoom operationSingleRoom;
        OperationSingleRoom operationSingleRoom2;
        NextLiveData<Long> nextLiveData;
        Intrinsics.checkNotNullParameter(feedItem, "feedItem");
        this.h = feedItem;
        List<String> list5 = null;
        this.w = feedItem.operationCard;
        Lighten.init(LightenConfig.newBuilder(C1621630sBy.LJI()).build());
        this.r.setVisibility(8);
        UtilityKotlinExtentionsKt.LJIJI(this.s);
        UtilityKotlinExtentionsKt.LJIJI(this.r);
        this.s.pauseAnimation();
        this.v = false;
        if (!this.k) {
            C285840B2d c285840B2d = this.b;
            C286060B2z c286060B2z = c285840B2d.b;
            if (c286060B2z != null && (nextLiveData = c286060B2z.e) != null) {
                nextLiveData.observe(c285840B2d.c, new AObjectS146S0100000_6(this, 137));
            }
            this.k = true;
        }
        OperationCard operationCard = this.w;
        if (operationCard != null && (num2 = operationCard.type) != null && num2.intValue() == 2) {
            OperationCard operationCard2 = feedItem.operationCard;
            if (operationCard2 != null && (operationSingleRoom2 = operationCard2.operationSingleRoom) != null) {
                room6 = operationSingleRoom2.room;
            } else {
                room6 = null;
            }
            this.g = room6;
            TextView textView = this.f1375t;
            if (operationCard2 == null || (operationSingleRoom = operationCard2.operationSingleRoom) == null || (title = operationSingleRoom.title) == null) {
                if (room6 != null) {
                    title = room6.getTitle();
                } else {
                    title = null;
                }
            }
            textView.setText(title);
            TextView textView2 = this.u;
            StringBuilder sb = StringBuilderCache.get();
            sb.append('@');
            Room room7 = this.g;
            if (room7 != null && (owner = room7.getOwner()) != null) {
                remarkNameOrRealNickName = owner.getRemarkNameOrRealNickName();
            } else {
                remarkNameOrRealNickName = null;
            }
            sb.append(remarkNameOrRealNickName);
            textView2.setText(StringBuilderCache.release(sb));
            Room room8 = this.g;
            if (room8 != null && (cover5 = room8.getCover()) != null) {
                list5 = cover5.mUrls;
            }
            LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(new BaseImageUrlModel(list5));
            lightenImageRequestBuilderLoad.into(this.l);
            lightenImageRequestBuilderLoad.display();
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.l, new ACListenerS43S0100000_6(this, 623));
            this.l.setVisibility(0);
            ViewGroup viewGroup = this.f1374m;
            if (viewGroup != null) {
                viewGroup.setVisibility(8);
            }
            Room room9 = this.g;
            if (room9 != null) {
                Room currentRoomFromRoomContext2 = ((ILiveRoomService) ServiceManager.LJIIJ(IRoomService.class)).getCurrentRoomFromRoomContext();
                if (currentRoomFromRoomContext2 != null) {
                    id = currentRoomFromRoomContext2.getId();
                } else {
                    id = 0;
                }
                if (id == room9.getId() && (currentRoomFromRoomContext = ((ILiveRoomService) ServiceManager.LJIIJ(IRoomService.class)).getCurrentRoomFromRoomContext()) != null && !currentRoomFromRoomContext.withAggregateColumn) {
                    onSelect();
                }
            }
        } else {
            OperationCard operationCard3 = this.w;
            if (operationCard3 != null && (num = operationCard3.type) != null && num.intValue() == 3) {
                OperationCard operationCard4 = feedItem.operationCard;
                if (operationCard4 != null && (operationMultipleRoom2 = operationCard4.operationMultipleRoom) != null) {
                    list = operationMultipleRoom2.rooms;
                } else {
                    list = null;
                }
                TextView textView3 = this.f1375t;
                OperationCard operationCard5 = this.w;
                if (operationCard5 != null && (operationMultipleRoom = operationCard5.operationMultipleRoom) != null) {
                    str = operationMultipleRoom.columTitle;
                } else {
                    str = null;
                }
                textView3.setText(str);
                this.u.setText(R.string.__res_0x7f1196d7);
                if (list != null && list.size() >= 4) {
                    if (list != null) {
                        room = list.get(0);
                    } else {
                        room = null;
                    }
                    this.g = room;
                    this.l.setVisibility(8);
                    ViewGroup viewGroup2 = this.f1374m;
                    if (viewGroup2 != null) {
                        viewGroup2.setVisibility(0);
                    }
                    if (list != null && (room5 = list.get(0)) != null && (cover4 = room5.getCover()) != null) {
                        list2 = cover4.mUrls;
                    } else {
                        list2 = null;
                    }
                    LightenImageRequestBuilder lightenImageRequestBuilderLoad2 = Lighten.load(new BaseImageUrlModel(list2));
                    lightenImageRequestBuilderLoad2.into(this.n);
                    lightenImageRequestBuilderLoad2.display();
                    if (list != null && (room4 = list.get(1)) != null && (cover3 = room4.getCover()) != null) {
                        list3 = cover3.mUrls;
                    } else {
                        list3 = null;
                    }
                    LightenImageRequestBuilder lightenImageRequestBuilderLoad3 = Lighten.load(new BaseImageUrlModel(list3));
                    lightenImageRequestBuilderLoad3.into(this.o);
                    lightenImageRequestBuilderLoad3.display();
                    if (list != null && (room3 = list.get(2)) != null && (cover2 = room3.getCover()) != null) {
                        list4 = cover2.mUrls;
                    } else {
                        list4 = null;
                    }
                    LightenImageRequestBuilder lightenImageRequestBuilderLoad4 = Lighten.load(new BaseImageUrlModel(list4));
                    lightenImageRequestBuilderLoad4.into(this.p);
                    lightenImageRequestBuilderLoad4.display();
                    if (list != null && (room2 = list.get(3)) != null && (cover = room2.getCover()) != null) {
                        list5 = cover.mUrls;
                    }
                    LightenImageRequestBuilder lightenImageRequestBuilderLoad5 = Lighten.load(new BaseImageUrlModel(list5));
                    lightenImageRequestBuilderLoad5.into(this.q);
                    lightenImageRequestBuilderLoad5.display();
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.f1374m, new ACListenerS19S0200000_6(this, this.a.getContext(), 151));
                    Room currentRoomFromRoomContext3 = ((ILiveRoomService) ServiceManager.LJIIJ(IRoomService.class)).getCurrentRoomFromRoomContext();
                    if (currentRoomFromRoomContext3 != null && currentRoomFromRoomContext3.withAggregateColumn) {
                        onSelect();
                    }
                } else {
                    return;
                }
            }
        }
        i2();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0B2Y(View rootView, C285840B2d adapter, RecyclerView recyclerView, C286050B2y c286050B2y) {
        super(rootView, adapter, recyclerView, c286050B2y);
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        Intrinsics.checkNotNullParameter(adapter, "adapter");
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        this.j = "drawer_operation_card";
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.ydw);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.l = (SmartImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.ydy);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.f1374m = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.yd0);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.n = (SmartImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.yd1);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        this.o = (SmartImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.yd3);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, "findViewById(...)");
        this.p = (SmartImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.yd4);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6, "findViewById(...)");
        this.q = (SmartImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.ydz);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7, "findViewById(...)");
        this.r = (FrameLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.yd5);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8, "findViewById(...)");
        this.s = (LottieAnimationView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.ydv);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9, "findViewById(...)");
        this.f1375t = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById10 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.yd6);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById10, "findViewById(...)");
        this.u = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById10;
    }
}
