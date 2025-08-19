package com.bytedance.android.live.broadcast.dialog;

import X.C1430760nE7;
import X.C1460690o0O;
import X.C1460700o0P;
import X.C1487900oiH;
import X.C1488240oip;
import X.C1621630sBy;
import X.C1637570sbg;
import X.C182W;
import X.C945080aal;
import X.InterfaceC1461790o2A;
import X.InterfaceC1485280oe3;
import X.InterfaceC1488050oiW;
import X.ViewOnClickListenerC1274604s1;
import Y.ACListenerS40S0100000_2;
import Y.AConsumerS117S0100000_30;
import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.Extra;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.live.core.utils.ImageUtil;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.network.LiveClient;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.LiveDialogFragment;
import com.bytedance.android.livesdk.announce.AnnouncementInfo;
import com.bytedance.android.livesdk.announce.AnnouncementSubscribeInfo;
import com.bytedance.android.livesdk.announcement.AnnouncementApi;
import com.bytedance.android.livesdk.announcement.AnnouncementSettingDialog2;
import com.bytedance.android.livesdk.announcement.highlight.AbsAnnouncementHighlightWidget;
import com.bytedance.android.livesdk.sharedpref.LivePluginProperties;
import com.bytedance.android.livesdkapi.announcement.IAnnouncementService;
import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.bytedance.memoryx.StringBuilderCache;
import com.facebook.drawee.generic.RoundingParams;
import com.facebook.drawee.view.SimpleDraweeView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.services.NitaOptAB;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.schedulers.Schedulers;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS388S0000000_30;
import kotlin.jvm.internal.ALambdaS861S0100000_30;
import kotlin.jvm.internal.ALambdaS914S0100000_30;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes25.dex */
public final class AdvanceAnnouncementPushDialog extends LiveDialogFragment {
    public AnnouncementInfo announcementInfo;
    public C182W dateInfo;
    public boolean useDateInfo;
    public static final C1460700o0P Companion = new Object() { // from class: X.0o0P
    };
    public static final Map<String, String> CONFLICT_EVENT_TOAST = MapsKt__MapsKt.mapOf(TuplesKt.to("game_blink", C1621630sBy.LJJIII(R.string.__res_0x7f118fe9)), TuplesKt.to("game_effect", C1621630sBy.LJJIII(R.string.__res_0x7f118fe9)), TuplesKt.to("game_drawer_guess", C1621630sBy.LJJIII(R.string.__res_0x7f118fe9)), TuplesKt.to("ksong", C1621630sBy.LJJIII(R.string.__res_0x7f118fe9)), TuplesKt.to("interaction", C1621630sBy.LJJIII(R.string.__res_0x7f118fea)));
    public Map<Integer, View> _$_findViewCache = new LinkedHashMap();
    public final int MAX_AVATAR_COUNT = 4;
    public final Lazy AVATAR_WIDTH$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS861S0100000_30(this, 115));
    public final Lazy SPLITER_WIDTH$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS861S0100000_30(this, 117));
    public final Lazy SPLITER_MARGIN$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS861S0100000_30(this, 116));
    public final Lazy AVATAR_MARGIN$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS861S0100000_30(this, 114));
    public final CompositeDisposable compositeDisposable = new CompositeDisposable();

    public final AnnouncementInfo getAnnouncementInfo() {
        return this.announcementInfo;
    }

    public final C182W getDateInfo() {
        return this.dateInfo;
    }

    public final boolean getUseDateInfo() {
        return this.useDateInfo;
    }

    public void _$_clearFindViewByIdCache() {
        this._$_findViewCache.clear();
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, com.bytedance.android.livesdk.widget.LiveBottomSheetDialogFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    private final int getAVATAR_MARGIN() {
        return ((Number) this.AVATAR_MARGIN$delegate.getValue()).intValue();
    }

    private final int getAVATAR_WIDTH() {
        return ((Number) this.AVATAR_WIDTH$delegate.getValue()).intValue();
    }

    private final int getSPLITER_MARGIN() {
        return ((Number) this.SPLITER_MARGIN$delegate.getValue()).intValue();
    }

    private final int getSPLITER_WIDTH() {
        return ((Number) this.SPLITER_WIDTH$delegate.getValue()).intValue();
    }

    private final void addMoreIcon() {
        addSpliter();
        ImageView imageView = new ImageView(getContext());
        imageView.setImageResource(R.drawable.__res_0x7f086c4b);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(getAVATAR_WIDTH(), getAVATAR_WIDTH());
        layoutParams.gravity = 16;
        layoutParams.leftMargin = getAVATAR_MARGIN();
        ViewGroup viewGroup = (ViewGroup) _$_findCachedViewById(R.id.ps_);
        if (viewGroup != null) {
            viewGroup.addView(imageView, layoutParams);
        }
    }

    private final void addSpliter() {
        View view = new View(getContext());
        view.setBackgroundResource(R.drawable.__res_0x7f08605b);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(getSPLITER_WIDTH(), getSPLITER_WIDTH());
        layoutParams.gravity = 16;
        layoutParams.leftMargin = getSPLITER_MARGIN();
        ViewGroup viewGroup = (ViewGroup) _$_findCachedViewById(R.id.ps_);
        if (viewGroup != null) {
            viewGroup.addView(view, layoutParams);
        }
    }

    private final void onReviewFail() {
        TextView textView = (TextView) _$_findCachedViewById(R.id.cmh);
        if (textView != null) {
            textView.setText(textView.getResources().getText(R.string.__res_0x7f118e34));
            textView.setTextColor(-1);
            textView.setBackgroundResource(R.drawable.__res_0x7f08625a);
            textView.setEnabled(false);
        }
    }

    private final void onReviewing() {
        TextView textView = (TextView) _$_findCachedViewById(R.id.cmh);
        if (textView != null) {
            textView.setText(textView.getResources().getText(R.string.__res_0x7f118e35));
            textView.setTextColor(-1);
            textView.setBackgroundResource(R.drawable.__res_0x7f08625a);
            textView.setEnabled(false);
        }
    }

    private final void openEditAnnouncementDialog() {
        C1488240oip c1488240oip = AnnouncementSettingDialog2.Companion;
        Context context = getContext();
        boolean needShowFanGroupEntry = ((IAnnouncementService) ServiceManager.LJIIJ(IAnnouncementService.class)).getNeedShowFanGroupEntry();
        InterfaceC1488050oiW interfaceC1488050oiW = new InterfaceC1488050oiW() { // from class: X.0o0N
            @Override // X.InterfaceC1488050oiW
            public final void onDismiss() {
            }

            @Override // X.InterfaceC1488050oiW
            public final void LIZIZ() {
                this.LIZ.updateAnnouncementInfo();
            }

            @Override // X.InterfaceC1488050oiW
            public final void LIZ(boolean z, AnnouncementInfo announcementInfo, C182W c182w) {
                if (z) {
                    this.LIZ.updateAnnouncementInfo();
                }
            }
        };
        c1488240oip.getClass();
        C1488240oip.LIZ(context, true, "", "live_more", "", false, needShowFanGroupEntry, false, false, interfaceC1488050oiW);
    }

    private final void showEmpty() {
        View view_$_findCachedViewById = _$_findCachedViewById(R.id.pfu);
        if (view_$_findCachedViewById != null) {
            view_$_findCachedViewById.setVisibility(4);
        }
        View view_$_findCachedViewById2 = _$_findCachedViewById(R.id.phm);
        if (view_$_findCachedViewById2 != null) {
            view_$_findCachedViewById2.setVisibility(0);
        }
        View view_$_findCachedViewById3 = _$_findCachedViewById(R.id.pph);
        if (view_$_findCachedViewById3 != null) {
            view_$_findCachedViewById3.setVisibility(8);
        }
        View view_$_findCachedViewById4 = _$_findCachedViewById(R.id.ps__res_0x7f0a6914);
        if (view_$_findCachedViewById4 != null) {
            view_$_findCachedViewById4.setVisibility(4);
        }
        C1487900oiH.LJFF("off");
    }

    public final void initView() {
        AnnouncementInfo announcementInfo = this.announcementInfo;
        if (announcementInfo != null && announcementInfo.isValidForPushDialog()) {
            AnnouncementInfo announcementInfo2 = this.announcementInfo;
            if (announcementInfo2 != null) {
                showContent(announcementInfo2);
            }
        } else {
            showEmpty();
        }
        View view_$_findCachedViewById = _$_findCachedViewById(R.id.bk2);
        if (view_$_findCachedViewById != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view_$_findCachedViewById, new ViewOnClickListenerC1274604s1(new AnonymousClass2(this), 500L));
        }
    }

    public final void cancelPushAnnouncement() {
        String currentUserIdStr;
        InterfaceC1485280oe3 interfaceC1485280oe3User;
        TextView textView = (TextView) _$_findCachedViewById(R.id.cmh);
        if (textView != null) {
            textView.setEnabled(false);
        }
        CompositeDisposable compositeDisposable = this.compositeDisposable;
        AnnouncementApi announcementApi = (AnnouncementApi) LiveClient.get().getService(AnnouncementApi.class);
        IUserService iUserService = (IUserService) ServiceManager.getService(IUserService.class);
        if (iUserService == null || (interfaceC1485280oe3User = iUserService.user()) == null || (currentUserIdStr = interfaceC1485280oe3User.getCurrentUserIdStr()) == null) {
            currentUserIdStr = "0";
        }
        Observable<C1430760nE7<Object, Extra>> observableUnPublishAnnouncement = announcementApi.unPublishAnnouncement(currentUserIdStr);
        C1637570sbg c1637570sbg = RxUtil.LIZ;
        compositeDisposable.add(observableUnPublishAnnouncement.compose(new C945080aal()).subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(this, NitaOptAB.OPEN_ALL), 82), new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(this, 128), 82)));
        C1487900oiH.LJIIL("off");
    }

    public final void updateAnnouncementInfo() {
        this.compositeDisposable.add(AnnouncementApi.CC.getAnnouncementInfo$default((AnnouncementApi) LiveClient.get().getService(AnnouncementApi.class), 0, 1, null).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(this, 131), 82), new AConsumerS117S0100000_30((Function1) AFLambdaS388S0000000_30.get$arr$(40), 82)));
    }

    public final void pushAnnouncement() {
        String currentUserIdStr;
        InterfaceC1485280oe3 interfaceC1485280oe3User;
        Map<String, Boolean> map = AbsAnnouncementHighlightWidget.s;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry entry : ((LinkedHashMap) map).entrySet()) {
            if (((Boolean) entry.getValue()).booleanValue()) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        Object objFirstOrNull = CollectionsKt___CollectionsKt.firstOrNull(linkedHashMap.keySet());
        if (objFirstOrNull != null) {
            String strLJJIII = CONFLICT_EVENT_TOAST.get(objFirstOrNull);
            if (strLJJIII == null) {
                strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f118fe8);
            }
            ToastUtil.centerToast(strLJJIII);
            return;
        }
        TextView textView = (TextView) _$_findCachedViewById(R.id.cmh);
        if (textView != null) {
            textView.setEnabled(false);
        }
        CompositeDisposable compositeDisposable = this.compositeDisposable;
        AnnouncementApi announcementApi = (AnnouncementApi) LiveClient.get().getService(AnnouncementApi.class);
        IUserService iUserService = (IUserService) ServiceManager.getService(IUserService.class);
        if (iUserService == null || (interfaceC1485280oe3User = iUserService.user()) == null || (currentUserIdStr = interfaceC1485280oe3User.getCurrentUserIdStr()) == null) {
            currentUserIdStr = "0";
        }
        Observable<C1430760nE7<Object, Extra>> observablePublishAnnouncement = announcementApi.publishAnnouncement(currentUserIdStr);
        C1637570sbg c1637570sbg = RxUtil.LIZ;
        compositeDisposable.add(observablePublishAnnouncement.compose(new C945080aal()).subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(this, 129), 82), new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(this, 130), 82)));
        C1487900oiH.LJIIL("on");
    }

    public final void onEditClicked(View view) {
        openEditAnnouncementDialog();
    }

    public final void setAnnouncementInfo(AnnouncementInfo announcementInfo) {
        this.announcementInfo = announcementInfo;
    }

    public final void setDateInfo(C182W c182w) {
        this.dateInfo = c182w;
    }

    public final void setUseDateInfo(boolean z) {
        this.useDateInfo = z;
    }

    /* renamed from: com.bytedance.android.live.broadcast.dialog.AdvanceAnnouncementPushDialog$initView$2, reason: invalid class name */
    public /* synthetic */ class AnonymousClass2 extends FunctionReferenceImpl implements Function1<View, Unit> {
        public AnonymousClass2(Object obj) {
            super(1, obj, AdvanceAnnouncementPushDialog.class, "onEditClicked", "onEditClicked(Landroid/view/View;)V", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(View view) {
            invoke2(view);
            return Unit.INSTANCE;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(View view) {
            ((AdvanceAnnouncementPushDialog) this.receiver).onEditClicked(view);
        }
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setStyle(1, R.style.__res_0x7f120bb7);
        setBottomSheetSlideProcessor(new InterfaceC1461790o2A() { // from class: X.0o0Q
            @Override // X.InterfaceC1461790o2A
            public final /* synthetic */ boolean LIZ(int i) {
                return true;
            }

            @Override // X.InterfaceC1461790o2A
            public final boolean LIZIZ() {
                return true;
            }
        });
    }

    private final void adjustReviewStatus(AnnouncementInfo announcementInfo) {
        int i = announcementInfo.auditStatus;
        if (i != 1) {
            if (i != 2) {
                if (i == 3) {
                    onReviewPass(announcementInfo);
                    return;
                }
                return;
            }
            onReviewFail();
            return;
        }
        onReviewing();
    }

    private final void onReviewPass(AnnouncementInfo announcementInfo) {
        Button button = (Button) _$_findCachedViewById(R.id.cmh);
        if (button != null) {
            button.setEnabled(true);
            setPushStatus(button, Intrinsics.areEqual(announcementInfo.isHighlightOn, Boolean.TRUE));
        }
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
        Dialog dialog = getDialog();
        if (dialog != null) {
            Window window = dialog.getWindow();
            if (window != null) {
                window.setLayout(-1, -2);
                window.setGravity(80);
            }
            dialog.setCanceledOnTouchOutside(true);
        }
    }

    private final void renderAvatarList(List<? extends ImageModel> list) {
        if (list == null) {
            return;
        }
        ViewGroup viewGroup = (ViewGroup) _$_findCachedViewById(R.id.ps_);
        if (viewGroup != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(viewGroup);
        }
        int size = list.size();
        int i = this.MAX_AVATAR_COUNT;
        if (size <= i) {
            addAvatars(list, list.size());
        } else {
            addAvatars(list, i - 1);
            addMoreIcon();
        }
    }

    public View _$_findCachedViewById(int i) {
        if (this._$_findViewCache == null) {
            this._$_findViewCache = new LinkedHashMap();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = this._$_findViewCache.get(Integer.valueOf(i));
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            View view = getView();
            if (view != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, i)) != null) {
                this._$_findViewCache.put(Integer.valueOf(i), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            } else {
                return null;
            }
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    private final void addAvatar(String str) {
        SimpleDraweeView simpleDraweeView = new SimpleDraweeView(getContext());
        simpleDraweeView.setImageURI(str);
        simpleDraweeView.getHierarchy().setRoundingParams(RoundingParams.asCircle());
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(getAVATAR_WIDTH(), getAVATAR_WIDTH());
        layoutParams.gravity = 16;
        ViewGroup viewGroup = (ViewGroup) _$_findCachedViewById(R.id.ps_);
        if (viewGroup == null || viewGroup.getChildCount() != 0) {
            layoutParams.leftMargin = getAVATAR_MARGIN();
        }
        ViewGroup viewGroup2 = (ViewGroup) _$_findCachedViewById(R.id.ps_);
        if (viewGroup2 != null) {
            viewGroup2.addView(simpleDraweeView, layoutParams);
        }
    }

    private final void setSubscribeCount(long j) {
        String strValueOf;
        if (j > ImSdkSlowDbOpCostLimitSettings.DEFAULT) {
            long j2 = 10000;
            if (j % j2 == 0) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(j / j2);
                sb.append((char) 19975);
                strValueOf = StringBuilderCache.release(sb);
            } else {
                StringBuilder sb2 = StringBuilderCache.get();
                String str = String.format("%.1f", Arrays.copyOf(new Object[]{Float.valueOf(j / 10000)}, 1));
                Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                sb2.append(str);
                sb2.append((char) 19975);
                strValueOf = StringBuilderCache.release(sb2);
            }
        } else {
            strValueOf = String.valueOf(j);
        }
        TextView textView = (TextView) _$_findCachedViewById(R.id._0d6_res_0x7f0aac0a);
        if (textView != null) {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append(strValueOf);
            sb3.append("人预约");
            textView.setText(StringBuilderCache.release(sb3));
        }
    }

    private final void showAppointmentInfo(AnnouncementSubscribeInfo announcementSubscribeInfo) {
        int i;
        List<? extends ImageModel> list;
        if (announcementSubscribeInfo == null) {
            return;
        }
        if (announcementSubscribeInfo.count > 0 && (list = announcementSubscribeInfo.avatarList) != null && !list.isEmpty()) {
            View view_$_findCachedViewById = _$_findCachedViewById(R.id.ps__res_0x7f0a6914);
            if (view_$_findCachedViewById != null) {
                view_$_findCachedViewById.setVisibility(0);
            }
            renderAvatarList(announcementSubscribeInfo.avatarList);
            setSubscribeCount(announcementSubscribeInfo.count);
            return;
        }
        View view_$_findCachedViewById2 = _$_findCachedViewById(R.id.ps__res_0x7f0a6914);
        if (view_$_findCachedViewById2 == null) {
            return;
        }
        View view_$_findCachedViewById3 = _$_findCachedViewById(R.id.pph);
        if (view_$_findCachedViewById3 != null && view_$_findCachedViewById3.getVisibility() == 0) {
            i = 8;
        } else {
            i = 4;
        }
        view_$_findCachedViewById2.setVisibility(i);
    }

    private final void showContent(AnnouncementInfo announcementInfo) {
        String str;
        View view_$_findCachedViewById = _$_findCachedViewById(R.id.phm);
        if (view_$_findCachedViewById != null) {
            view_$_findCachedViewById.setVisibility(4);
        }
        View view_$_findCachedViewById2 = _$_findCachedViewById(R.id.pfu);
        if (view_$_findCachedViewById2 != null) {
            view_$_findCachedViewById2.setVisibility(0);
        }
        TextView textView = (TextView) _$_findCachedViewById(R.id._0eh_res_0x7f0aac19);
        if (textView != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("直播时间：");
            sb.append(announcementInfo.scheduledTimeText);
            textView.setText(StringBuilderCache.release(sb));
        }
        TextView textView2 = (TextView) _$_findCachedViewById(R.id._0ao_res_0x7f0aab7e);
        if (textView2 != null) {
            textView2.setText(announcementInfo.content);
        }
        if (!LivePluginProperties.LIVE_ANCHOR_HAS_PUBLISHED_ANNOUNCEMENT_HIGHHLIGHT.LIZ().booleanValue()) {
            View view_$_findCachedViewById3 = _$_findCachedViewById(R.id.pph);
            if (view_$_findCachedViewById3 != null) {
                view_$_findCachedViewById3.setVisibility(0);
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("https://");
            sb2.append("p6-webcast.douyinpic.com");
            sb2.append("/obj/live-android//ttlive_announcement_highlight_hint_img.png");
            String strRelease = StringBuilderCache.release(sb2);
            Boolean value = C1460690o0O.LIZ.getValue();
            if (value != null && value.booleanValue()) {
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("https://");
                sb3.append("p6-webcast.douyinpic.com");
                sb3.append("/obj/live-android/ttlive_announcement_highlight_hint_img_new.png");
                strRelease = StringBuilderCache.release(sb3);
            }
            ImageUtil.LJ((ImageView) _$_findCachedViewById(R.id.mkj), new ImageModel("", CollectionsKt__CollectionsKt.arrayListOf(strRelease)), 0);
        } else {
            View view_$_findCachedViewById4 = _$_findCachedViewById(R.id.pph);
            if (view_$_findCachedViewById4 != null) {
                view_$_findCachedViewById4.setVisibility(8);
            }
        }
        showAppointmentInfo(announcementInfo.subscribeInfo);
        adjustReviewStatus(announcementInfo);
        if (Intrinsics.areEqual(announcementInfo.isHighlightOn, Boolean.TRUE)) {
            str = "on";
        } else {
            str = "off";
        }
        C1487900oiH.LJFF(str);
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, com.bytedance.android.livesdk.widget.LiveBottomSheetDialogFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        initView();
    }

    private final void addAvatars(List<? extends ImageModel> list, int i) {
        String str;
        int iMin = Math.min(list.size(), i);
        if (iMin <= 0) {
            return;
        }
        int i2 = 0;
        do {
            List<String> mUrls = list.get(i2).mUrls;
            Intrinsics.checkNotNullExpressionValue(mUrls, "mUrls");
            if (!mUrls.isEmpty()) {
                str = list.get(i2).mUrls.get(0);
            } else {
                str = "";
            }
            Intrinsics.checkNotNull(str);
            addAvatar(str);
            if (i2 < iMin - 1) {
                addSpliter();
            }
            i2++;
        } while (i2 < iMin);
    }

    private final void setPushStatus(Button button, boolean z) {
        if (!z) {
            button.setText(button.getResources().getText(R.string.__res_0x7f118e33));
            button.setTextColor(-1);
            button.setBackgroundResource(R.drawable.__res_0x7f0863e3);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(button, new ACListenerS40S0100000_2(this, 182));
            return;
        }
        button.setText(button.getResources().getText(R.string.__res_0x7f118e32));
        button.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FE2C55"));
        button.setBackgroundResource(R.drawable.__res_0x7f086485);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(button, new ACListenerS40S0100000_2(this, 183));
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return inflater.inflate(R.layout.__res_0x7f0d390e, viewGroup);
    }
}
