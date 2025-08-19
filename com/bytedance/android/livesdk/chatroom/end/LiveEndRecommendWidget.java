package com.bytedance.android.livesdk.chatroom.end;

import X.C1621630sBy;
import X.C17MU;
import X.C17MV;
import X.C17MW;
import X.C17MX;
import X.C1IE6;
import X.C273120AgN;
import X.C274780Aj3;
import X.C276910AmU;
import X.C284030Axy;
import X.C286290B3w;
import X.C940730aTk;
import X.C940780aTp;
import X.C947000adr;
import X.InterfaceC1698806eF;
import X.InterfaceC918970Zue;
import X.RunnableC940760aTn;
import Y.ACListenerS40S0100000_2;
import Y.AConsumerS109S0100000_22;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.base.model.Appointment;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.commonui.ENABLE_PREVIEW_RECOMMEND_DRAW;
import com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget;
import com.bytedance.android.live.core.utils.DataCenterCommonFields;
import com.bytedance.android.live.core.utils.DataCenterExtensionsKt;
import com.bytedance.android.live.core.utils.ImageLoadListenerAdapter;
import com.bytedance.android.live.core.utils.ImageLoader;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.live.room.IMiddlewareMicRoomService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.business.IMiddlewareHostBusiness;
import com.bytedance.android.livesdk.chatroom.RoomBundleUtilsKt;
import com.bytedance.android.livesdk.chatroom.event.LiveEvent;
import com.bytedance.android.livesdk.chatroom.model.EndingPageAnchorInfo;
import com.bytedance.android.livesdk.chatroom.model.LiveEndInfo;
import com.bytedance.android.livesdk.chatroom.reserve.IAppointmentService;
import com.bytedance.android.livesdk.live.provider.EntryInfoContainer;
import com.bytedance.android.livesdk.log.MiddlewareLiveLogger;
import com.bytedance.android.livesdk.log.Mob;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdk.schema.interfaces.IBaseLiveActionHandler;
import com.bytedance.android.livesdk.widget.LiveCoverOptView;
import com.bytedance.android.livesdkapi.depend.model.live.OfficialChannelInfo;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.RoomAppearance;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.KVData;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS906S0100000_22;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes16.dex */
public class LiveEndRecommendWidget extends LiveRecyclableWidget implements InterfaceC1698806eF<KVData> {
    public C947000adr A;
    public boolean B;
    public RelativeLayout e;
    public LinearLayout f;
    public LinearLayout g;
    public LinearLayout h;
    public ConstraintLayout i;
    public TextView j;
    public Room l;
    public Bundle n;
    public LiveEndInfo o;
    public int p;
    public List<? extends Appointment> u;
    public LiveCoverStreamPlayView w;
    public boolean z;
    public final int a = 2;
    public final float b = 16.0f;
    public final float c = 16.0f;
    public final int d = -1;
    public final HashMap<Integer, Room> k = new HashMap<>();

    /* renamed from: m, reason: collision with root package name */
    public Boolean f6265m = Boolean.FALSE;
    public final int q = C1621630sBy.LIZJ(80.0f);
    public boolean r = true;
    public final IAppointmentService s = (IAppointmentService) ServiceManager.getService(IAppointmentService.class);

    /* renamed from: t, reason: collision with root package name */
    public final CompositeDisposable f6266t = new CompositeDisposable();
    public final int v = 3;
    public final List<LiveCoverStreamPlayView> x = new ArrayList();
    public final boolean y = C284030Axy.LIZIZ(true);
    public final ACListenerS40S0100000_2 C = new ACListenerS40S0100000_2(this, 552);
    public final RunnableC940760aTn D = new Runnable() { // from class: X.0aTn
        public CallbackRunnable _d_p;

        /* JADX WARN: Removed duplicated region for block: B:103:0x02cd  */
        /* JADX WARN: Removed duplicated region for block: B:117:0x0309  */
        /* JADX WARN: Removed duplicated region for block: B:203:0x05b8  */
        /* JADX WARN: Removed duplicated region for block: B:206:0x05c9  */
        @Override // java.lang.Runnable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final void run() throws org.json.JSONException {
            /*
                Method dump skipped, instructions count: 1709
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: X.RunnableC940760aTn.run():void");
        }
    };

    @Override // com.bytedance.ies.sdk.widgets.Widget
    public int getLayoutId() {
        return R.layout.__res_0x7f0d3e64;
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    public final LinearLayout Ig() {
        LinearLayout linearLayout = this.f;
        if (linearLayout != null) {
            return linearLayout;
        }
        Intrinsics.throwUninitializedPropertyAccessException("container1");
        return null;
    }

    public final LinearLayout Jg() {
        LinearLayout linearLayout = this.g;
        if (linearLayout != null) {
            return linearLayout;
        }
        Intrinsics.throwUninitializedPropertyAccessException("container2");
        return null;
    }

    public final ConstraintLayout Kg() {
        ConstraintLayout constraintLayout = this.i;
        if (constraintLayout != null) {
            return constraintLayout;
        }
        Intrinsics.throwUninitializedPropertyAccessException("mLlRecommendTitleParent");
        return null;
    }

    public final LinearLayout Lg() {
        LinearLayout linearLayout = this.h;
        if (linearLayout != null) {
            return linearLayout;
        }
        Intrinsics.throwUninitializedPropertyAccessException("programListContainer");
        return null;
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onDestroy() {
        super.onDestroy();
        if (!this.y) {
            LiveCoverStreamPlayView liveCoverStreamPlayView = this.w;
            if (liveCoverStreamPlayView != null) {
                liveCoverStreamPlayView.D1();
            }
            this.w = null;
            return;
        }
        Iterator<LiveCoverStreamPlayView> it = this.x.iterator();
        while (it.hasNext()) {
            it.next().D1();
        }
        ((ArrayList) this.x).clear();
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onPause() {
        super.onPause();
        if (!this.y) {
            LiveCoverStreamPlayView liveCoverStreamPlayView = this.w;
            if (liveCoverStreamPlayView != null) {
                liveCoverStreamPlayView.D1();
                return;
            }
            return;
        }
        Iterator<LiveCoverStreamPlayView> it = this.x.iterator();
        while (it.hasNext()) {
            it.next().D1();
        }
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onResume() {
        super.onResume();
        TimonTransmit.android_view_View_post(this.contentView, this.D);
        if (C940780aTp.LIZ.getValue().booleanValue() && !this.z) {
            return;
        }
        xh();
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public void onUnload() {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(Ig());
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(Jg());
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(Lg());
        DataCenter dataCenter = this.dataCenter;
        if (dataCenter != null) {
            dataCenter.removeObserver(new C17MX(this));
        }
        View view = this.contentView;
        if (view != null) {
            TimonTransmit.android_view_View_removeCallbacks(view, this.D);
        }
        this.f6266t.clear();
    }

    public final void xh() {
        IMiddlewareMicRoomService iMiddlewareMicRoomService;
        LiveCoverStreamPlayView liveCoverStreamPlayView;
        if (!this.y) {
            if (this.k.containsKey(0) && (iMiddlewareMicRoomService = (IMiddlewareMicRoomService) ServiceManager.getService(IMiddlewareMicRoomService.class)) != null && iMiddlewareMicRoomService.isMicRoom(this.k.get(0)) && (liveCoverStreamPlayView = this.w) != null) {
                liveCoverStreamPlayView.E1();
                return;
            }
            return;
        }
        Iterator<LiveCoverStreamPlayView> it = this.x.iterator();
        while (it.hasNext()) {
            it.next().E1();
        }
    }

    public final void wh(String str) {
        UtilityKotlinExtentionsKt.LJIL(Kg());
        TextView textView = this.j;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("recommendTitleContent");
            textView = null;
        }
        textView.setText(str);
        this.contentView.setVisibility(0);
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public void onInit(Object[] objArr) {
        View viewFindViewById = findViewById(R.id.vl1);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        LinearLayout linearLayout = (LinearLayout) viewFindViewById;
        Intrinsics.checkNotNullParameter(linearLayout, "<set-?>");
        this.f = linearLayout;
        View viewFindViewById2 = findViewById(R.id.vl2);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        LinearLayout linearLayout2 = (LinearLayout) viewFindViewById2;
        Intrinsics.checkNotNullParameter(linearLayout2, "<set-?>");
        this.g = linearLayout2;
        View viewFindViewById3 = findViewById(R.id.a2_);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
        LinearLayout linearLayout3 = (LinearLayout) viewFindViewById3;
        Intrinsics.checkNotNullParameter(linearLayout3, "<set-?>");
        this.h = linearLayout3;
        View viewFindViewById4 = findViewById(R.id._1cq_res_0x7f0ab22e);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
        ConstraintLayout constraintLayout = (ConstraintLayout) viewFindViewById4;
        Intrinsics.checkNotNullParameter(constraintLayout, "<set-?>");
        this.i = constraintLayout;
        View viewFindViewById5 = findViewById(R.id.vm0);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById5, "findViewById(...)");
        TextView textView = (TextView) viewFindViewById5;
        Intrinsics.checkNotNullParameter(textView, "<set-?>");
        this.j = textView;
        View viewFindViewById6 = findViewById(R.id._0_8_res_0x7f0ab1c8);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById6, "findViewById(...)");
        RelativeLayout relativeLayout = (RelativeLayout) viewFindViewById6;
        Intrinsics.checkNotNullParameter(relativeLayout, "<set-?>");
        this.e = relativeLayout;
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onLoad(Object[] objArr) {
        Boolean boolValueOf;
        DataCenterCommonFields dataCenterCommonFieldsCommon;
        DataCenter dataCenter = this.dataCenter;
        if (dataCenter != null) {
            dataCenter.observe("cmd_live_end_switch_to_next_room", new C17MU(this));
        }
        DataCenter dataCenter2 = this.dataCenter;
        if (dataCenter2 != null) {
            dataCenter2.observeForever("data_live_end_info", new C17MV(this));
        }
        DataCenter dataCenter3 = this.dataCenter;
        if (dataCenter3 != null) {
            dataCenter3.observe("status_end_tablive_guide_show", new C17MW(this));
        }
        DataCenter dataCenter4 = this.dataCenter;
        if (dataCenter4 != null && (dataCenterCommonFieldsCommon = DataCenterExtensionsKt.common(dataCenter4)) != null) {
            boolValueOf = Boolean.valueOf(dataCenterCommonFieldsCommon.isAnchor());
        } else {
            boolValueOf = null;
        }
        this.f6265m = boolValueOf;
        ((InterfaceC918970Zue) RxBus.LIZJ().LIZIZ(C940730aTk.class).observeOn(AndroidSchedulers.mainThread()).as(autoDispose())).LIZ(new AConsumerS109S0100000_22((Function1) new ALambdaS906S0100000_22(this, 146), 50));
    }

    public final void onEvent(C940730aTk c940730aTk) {
        GradientDrawable gradientDrawable;
        GradientDrawable gradientDrawable2;
        List<? extends Appointment> list = this.u;
        if (list != null) {
            int size = list.size();
            for (int i = 0; i < size; i++) {
                if (list.get(i).appointmentId == c940730aTk.LIZ) {
                    list.get(i).isReserved = Boolean.valueOf(c940730aTk.LIZIZ);
                    boolean z = c940730aTk.LIZIZ;
                    View childAt = Lg().getChildAt(i);
                    if (childAt != null) {
                        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(childAt, R.id.u16);
                        if (z) {
                            textView.setText(C1621630sBy.LJJIII(R.string.__res_0x7f119a13));
                            Drawable background = textView.getBackground();
                            if ((background instanceof GradientDrawable) && (gradientDrawable2 = (GradientDrawable) background) != null) {
                                gradientDrawable2.setColor(C1621630sBy.LJ(R.color.__res_0x7f0622af));
                            }
                        } else {
                            textView.setText(C1621630sBy.LJJIII(R.string.__res_0x7f11adf8));
                            Drawable background2 = textView.getBackground();
                            if ((background2 instanceof GradientDrawable) && (gradientDrawable = (GradientDrawable) background2) != null) {
                                gradientDrawable.setColor(C1621630sBy.LJ(R.color.__res_0x7f06211f));
                            }
                        }
                    }
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:70:0x00eb  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0130  */
    @Override // X.InterfaceC1698806eF
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onChanged(com.bytedance.ies.sdk.widgets.KVData r10) throws java.lang.NumberFormatException {
        /*
            Method dump skipped, instructions count: 346
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.chatroom.end.LiveEndRecommendWidget.onChanged(com.bytedance.ies.sdk.widgets.KVData):void");
    }

    public void vh(List<? extends Room> list) throws NumberFormatException {
        int i;
        String nickName;
        int i2;
        String str;
        int i3;
        boolean z;
        LiveCoverStreamPlayView liveCoverStreamPlayView;
        String nickName2;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        if (isViewValid() && list != null && !list.isEmpty()) {
            IMiddlewareHostBusiness iMiddlewareHostBusiness = (IMiddlewareHostBusiness) ServiceManager.getService(IMiddlewareHostBusiness.class);
            if (iMiddlewareHostBusiness != null && iMiddlewareHostBusiness.isEnablePersonalRecommend()) {
                i = R.string.__res_0x7f11a0fc;
            } else {
                i = R.string.__res_0x7f11a0fd;
            }
            wh(C1621630sBy.LJJIII(i));
            this.r = true;
            UtilityKotlinExtentionsKt.LJIJI(Lg());
            UtilityKotlinExtentionsKt.LJIL(Ig());
            UtilityKotlinExtentionsKt.LJIL(Jg());
            int iDip2Px = (int) UIUtils.dip2Px(this.context, this.b);
            ConstraintLayout constraintLayoutKg = Kg();
            int i4 = this.d;
            ViewGroup.LayoutParams layoutParams = constraintLayoutKg.getLayoutParams();
            if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
                int i5 = this.d;
                if (i4 != i5) {
                    marginLayoutParams.topMargin = i4;
                }
                if (i4 != i5) {
                    marginLayoutParams.bottomMargin = i4;
                }
                if (iDip2Px != i5) {
                    marginLayoutParams.leftMargin = iDip2Px;
                }
                if (iDip2Px != i5) {
                    marginLayoutParams.rightMargin = iDip2Px;
                }
            }
            int i6 = 0;
            for (Object obj : list) {
                int i7 = i6 + 1;
                if (i6 < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                Room room = (Room) obj;
                if (i6 <= this.v && Room.isValid(room)) {
                    this.k.put(Integer.valueOf(i6), room);
                    Context context = getContext();
                    Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                    final LiveCoverStreamPlayView liveCoverStreamPlayView2 = new LiveCoverStreamPlayView(room, i6, context);
                    int screenWidth = UIUtils.getScreenWidth(getContext());
                    Context context2 = getContext();
                    Intrinsics.checkNotNull(context2);
                    int iDip2Px2 = (int) UIUtils.dip2Px(context2, this.a);
                    Context context3 = getContext();
                    Intrinsics.checkNotNull(context3);
                    float f = 2;
                    int iDip2Px3 = (int) (((screenWidth - UIUtils.dip2Px(context3, this.b * f)) - iDip2Px2) / f);
                    int i8 = (int) (iDip2Px3 * 1.17d);
                    liveCoverStreamPlayView2.setTag(Integer.valueOf(i6));
                    LiveCoverOptView liveCoverOptView = (LiveCoverOptView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(liveCoverStreamPlayView2, R.id.o3w);
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(liveCoverStreamPlayView2, R.id.o_o_res_0x7f0a6602);
                    HSImageView hSImageView = (HSImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(liveCoverStreamPlayView2, R.id.cover);
                    TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(liveCoverStreamPlayView2, R.id.hqc);
                    User owner = room.getOwner();
                    if (owner != null) {
                        nickName = owner.getNickName();
                    } else {
                        nickName = null;
                    }
                    if (!TextUtils.isEmpty(nickName)) {
                        User owner2 = room.getOwner();
                        if (owner2 != null) {
                            nickName2 = owner2.getNickName();
                        } else {
                            nickName2 = null;
                        }
                        UIUtils.setText(textView, nickName2);
                    }
                    ImageModel imageModelCover = room.cover();
                    if (imageModelCover != null) {
                        ImageLoader.LJFF(hSImageView, imageModelCover);
                    }
                    liveCoverOptView.setVisibility(0);
                    textView.setVisibility(8);
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(8);
                    liveCoverOptView.LIZJ(room);
                    LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(iDip2Px3, i8);
                    if (i6 % 2 == 0) {
                        layoutParams2.rightMargin = iDip2Px2;
                    }
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(liveCoverStreamPlayView2, layoutParams2);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(liveCoverStreamPlayView2, this.C);
                    this.p = i8;
                    if (!this.y) {
                        IMiddlewareMicRoomService iMiddlewareMicRoomService = (IMiddlewareMicRoomService) ServiceManager.getService(IMiddlewareMicRoomService.class);
                        if (iMiddlewareMicRoomService != null && iMiddlewareMicRoomService.isMicRoom(room)) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (i6 == 0 && z) {
                            this.w = liveCoverStreamPlayView2;
                            C940780aTp c940780aTp = C940780aTp.LIZ;
                            if ((!c940780aTp.getValue().booleanValue() || (c940780aTp.getValue().booleanValue() && this.z)) && (liveCoverStreamPlayView = this.w) != null) {
                                liveCoverStreamPlayView.E1();
                            }
                        }
                    } else {
                        int size = ((ArrayList) this.x).size();
                        if (!C284030Axy.LIZ.isEmpty() && (str = C284030Axy.LIZ.get("play_numbers")) != null) {
                            i2 = Integer.parseInt(str);
                        } else {
                            i2 = 1;
                        }
                        if (size < i2) {
                            ((ArrayList) this.x).add(liveCoverStreamPlayView2);
                            C940780aTp c940780aTp2 = C940780aTp.LIZ;
                            if (!c940780aTp2.getValue().booleanValue() || (c940780aTp2.getValue().booleanValue() && this.z)) {
                                liveCoverStreamPlayView2.E1();
                            }
                        }
                    }
                    Intrinsics.checkNotNull(liveCoverOptView);
                    HSImageView hSImageView2 = liveCoverStreamPlayView2.g;
                    if (hSImageView2 == null) {
                        i3 = 2;
                    } else {
                        RoomAppearance roomAppearance = liveCoverStreamPlayView2.a.appearance;
                        if (roomAppearance != null && roomAppearance.coverDynamicMask != null) {
                            hSImageView2.setVisibility(0);
                            ViewGroup viewGroup = liveCoverOptView.n;
                            ImageModel imageModel = null;
                            if (viewGroup != null) {
                                viewGroup.setBackground(null);
                            }
                            RoomAppearance roomAppearance2 = liveCoverStreamPlayView2.a.appearance;
                            if (roomAppearance2 != null) {
                                imageModel = roomAppearance2.coverDynamicMask;
                            }
                            TransmitHandler transmitHandler = ImageLoader.LIZ;
                            C286290B3w c286290B3w = new C286290B3w(imageModel);
                            c286290B3w.LJ = new ImageLoadListenerAdapter() { // from class: X.0B2V
                                @Override // com.bytedance.android.live.core.utils.ImageLoadListenerAdapter
                                public final void onLoadSuccess(IImageModel iImageModel, int i9, int i10, boolean z2) {
                                    ViewGroup.LayoutParams layoutParams3;
                                    float width;
                                    HSImageView hSImageView3 = liveCoverStreamPlayView2.g;
                                    if (hSImageView3 != null) {
                                        layoutParams3 = hSImageView3.getLayoutParams();
                                    } else {
                                        layoutParams3 = null;
                                    }
                                    float f2 = i10 / i9;
                                    HSImageView hSImageView4 = liveCoverStreamPlayView2.g;
                                    if (hSImageView4 != null) {
                                        width = hSImageView4.getWidth();
                                    } else {
                                        width = 0.0f;
                                    }
                                    if (layoutParams3 != null) {
                                        layoutParams3.height = (int) (width * f2);
                                    }
                                    HSImageView hSImageView5 = liveCoverStreamPlayView2.g;
                                    if (hSImageView5 != null) {
                                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(hSImageView5, layoutParams3);
                                    }
                                }
                            };
                            c286290B3w.LJFF = true;
                            c286290B3w.LIZ(liveCoverStreamPlayView2.g);
                        } else {
                            hSImageView2.setVisibility(8);
                        }
                        i3 = 2;
                    }
                    if (i6 < i3) {
                        Ig().addView(liveCoverStreamPlayView2);
                    } else {
                        Jg().addView(liveCoverStreamPlayView2);
                    }
                }
                i6 = i7;
            }
            this.B = true;
            TimonTransmit.android_view_View_post(this.contentView, this.D);
            return;
        }
        UtilityKotlinExtentionsKt.LJIJI(Kg());
    }

    public void uh(List<? extends Appointment> list, List<? extends Room> list2) {
        if (isViewValid()) {
            int i = 0;
            if (list != null && !list.isEmpty()) {
                wh(C1621630sBy.LJJIII(R.string.__res_0x7f11acf1));
                this.r = false;
                UtilityKotlinExtentionsKt.LJIL(Lg());
                UtilityKotlinExtentionsKt.LJIJI(Ig());
                UtilityKotlinExtentionsKt.LJIJI(Jg());
                if (list != null) {
                    Iterator<? extends Appointment> it = list.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            Appointment next = it.next();
                            if (next.isLiving.booleanValue()) {
                                Room room = new Room();
                                room.setId(next.roomId);
                                room.setOwnerUserIdString(next.getAnchorIdStr());
                                this.l = room;
                                break;
                            }
                        } else if (list2 != null) {
                            for (Object obj : list2) {
                                int i2 = i + 1;
                                if (i < 0) {
                                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                                }
                                Room room2 = (Room) obj;
                                if (i <= this.v && Room.isValid(room2)) {
                                    this.k.put(Integer.valueOf(i), room2);
                                }
                                i = i2;
                            }
                        }
                    }
                }
                TimonTransmit.android_view_View_post(this.contentView, this.D);
                return;
            }
        }
        UtilityKotlinExtentionsKt.LJIJI(Kg());
    }

    public final void th(int i, boolean z, Room room) {
        String str;
        Bundle enterLiveExtra;
        EndingPageAnchorInfo anchorInfo;
        String string;
        String idStr;
        EndingPageAnchorInfo anchorInfo2;
        Room room2;
        OfficialChannelInfo officialChannelInfo;
        User user;
        Room room3;
        User owner;
        Room room4;
        Integer value;
        if (room == null) {
            return;
        }
        Bundle bundle = new Bundle();
        if (!Intrinsics.areEqual(this.f6265m, Boolean.TRUE)) {
            str = "live_end";
        } else {
            str = "anchor_live_ending";
        }
        bundle.putString("enter_from", str);
        bundle.putString("log_pb", room.getLog_pb());
        bundle.putString("request_id", room.getRequestId());
        bundle.putString("enter_from_merge", "live_end");
        bundle.putString("live.intent.extra.LOG_PB", room.getLog_pb());
        bundle.putString("live.intent.extra.REQUEST_ID", room.getRequestId());
        bundle.putString("enter_method", "live_cover");
        C276910AmU.LIZIZ(bundle, this.dataCenter);
        String value2 = Mob.CC.getValue("enter_from_merge", MiddlewareLiveLogger.inst().getFilter(C274780Aj3.class));
        String value3 = Mob.CC.getValue("enter_method", MiddlewareLiveLogger.inst().getFilter(C274780Aj3.class));
        Bundle bundle2 = this.n;
        Room room5 = null;
        if (bundle2 != null) {
            enterLiveExtra = RoomBundleUtilsKt.getEnterLiveExtra(bundle2);
        } else {
            enterLiveExtra = null;
        }
        if (Intrinsics.areEqual("homepage_hot", value2) && (((Intrinsics.areEqual("live_cell", value3) && (value = ENABLE_PREVIEW_RECOMMEND_DRAW.INSTANCE.getValue()) != null && value.intValue() == 1) || Intrinsics.areEqual("video_head", value3)) && enterLiveExtra != null)) {
            bundle.putBoolean("live.intent.extra.CURRENT_ROOM_IS_DRAW", enterLiveExtra.getBoolean("live.intent.extra.PRE_ROOM_IS_DRAW", false));
            bundle.putInt("live.intent.extra.CURRENT_ROOM_DRAW_TYPE", enterLiveExtra.getInt("live.intent.extra.PRE_ROOM_DRAW_TYPE", -1));
            bundle.putString("live.intent.extra.CURRENT_ROOM_INNER_URL", enterLiveExtra.getString("live.intent.extra.PRE_ROOM_INNER_URL", ""));
        }
        if (Intrinsics.areEqual("live_merge", value2)) {
            bundle.putString("live.intent.extra.LIVE_END_FIRST_REQUEST_PAGE", "live_merge");
        } else if (Intrinsics.areEqual("homepage_hot", value2) && Intrinsics.areEqual("video_head", value3)) {
            bundle.putString("live.intent.extra.LIVE_END_FIRST_REQUEST_PAGE", "feed_video_head");
        } else if (Intrinsics.areEqual("homepage_hot", value2) && Intrinsics.areEqual("live_cell", value3)) {
            bundle.putString("live.intent.extra.LIVE_END_FIRST_REQUEST_PAGE", "feed_live_cell");
        }
        LiveEndInfo liveEndInfo = this.o;
        String str2 = ProfileManager.VERSION;
        if (liveEndInfo != null) {
            if (liveEndInfo.roomInInsertList(room.getId()) && (anchorInfo = liveEndInfo.getAnchorInfo()) != null && anchorInfo.getRoom() != null) {
                EndingPageAnchorInfo anchorInfo3 = liveEndInfo.getAnchorInfo();
                if (anchorInfo3 != null && (room4 = anchorInfo3.getRoom()) != null) {
                    string = Long.valueOf(room4.getId()).toString();
                } else {
                    string = null;
                }
                EndingPageAnchorInfo anchorInfo4 = liveEndInfo.getAnchorInfo();
                if (anchorInfo4 == null || (room3 = anchorInfo4.getRoom()) == null || (owner = room3.getOwner()) == null || (idStr = owner.getIdStr()) == null) {
                    idStr = "0";
                }
                IMiddlewareMicRoomService iMiddlewareMicRoomService = (IMiddlewareMicRoomService) ServiceManager.getService(IMiddlewareMicRoomService.class);
                if (iMiddlewareMicRoomService != null) {
                    EndingPageAnchorInfo anchorInfo5 = liveEndInfo.getAnchorInfo();
                    if (anchorInfo5 != null) {
                        room5 = anchorInfo5.getRoom();
                    }
                    if (iMiddlewareMicRoomService.isMicRoom(room5) && ((anchorInfo2 = liveEndInfo.getAnchorInfo()) == null || (room2 = anchorInfo2.getRoom()) == null || (officialChannelInfo = room2.officialChannelInfo) == null || (user = officialChannelInfo.channelUser) == null || (idStr = user.getIdStr()) == null)) {
                        idStr = "0";
                    }
                }
                bundle.putString("live.intent.extra.LIVE_END_IS_INSERTED", ProfileManager.VERSION);
                bundle.putString("live.intent.extra.LIVE_END_ROOM_ID", string);
                bundle.putString("live.intent.extra.LIVE_END_ANCHOR_ID", idStr);
            } else {
                bundle.putString("live.intent.extra.LIVE_END_IS_INSERTED", "0");
            }
        }
        if (!z) {
            str2 = "0";
        }
        bundle.putString("live.intent.extra.LIVE_END_IS_AUTO_PLAY", str2);
        bundle.putString("live.intent.extra.LIVE_END_ORDER", String.valueOf(i + 1));
        IBaseLiveActionHandler iBaseLiveActionHandler = (IBaseLiveActionHandler) ServiceManager.LJIIJ(IBaseLiveActionHandler.class);
        Context context = getContext();
        C1IE6 c1ie6 = new C1IE6();
        c1ie6.LIZ = room.getId();
        c1ie6.LJJ = room.getRequestId();
        c1ie6.LJFF = "live_end";
        c1ie6.LJIIIIZZ = "live_cover";
        c1ie6.LJJIFFI = room.getLog_pb();
        c1ie6.LJJII = room.getUserFrom();
        c1ie6.LJJIIJZLJL = room.getOrientation();
        c1ie6.LJI = "live_end";
        c1ie6.LJJIIZI = room.getOwnerUserIdString();
        c1ie6.LJJIIJ = bundle;
        c1ie6.LJJJJ = room;
        iBaseLiveActionHandler.openRoom(context, c1ie6);
        EntryInfoContainer.setEntryInfo(new C273120AgN("live_end"));
        DataCenter dataCenter = this.dataCenter;
        if (dataCenter != null) {
            Object obj = dataCenter.get("is_embedded_live_room");
            if (obj == null) {
                obj = Boolean.FALSE;
            }
            if (((Boolean) obj).booleanValue()) {
                RxBus.LIZJ().LIZ(new LiveEvent(40));
            }
        }
    }
}
