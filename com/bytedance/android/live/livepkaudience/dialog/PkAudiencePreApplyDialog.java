package com.bytedance.android.live.livepkaudience.dialog;

import X.C04YG;
import X.C05F3;
import X.C0C58;
import X.C0C7H;
import X.C0XF0;
import X.C1295704vQ;
import X.C1596160rWt;
import X.C1621630sBy;
import X.C183P;
import X.C294020BXp;
import X.C294260BYn;
import X.C295040Bad;
import X.C295110Bak;
import X.C295370BbA;
import X.C849740XEz;
import X.InterfaceC1461790o2A;
import X.InterfaceC1698806eF;
import Y.AObjectS146S0100000_6;
import Y.ASListenerS2S0100000_6;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.inputmethod.InputMethodManager;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.MutableLiveData;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.core.utils.ImageUtil;
import com.bytedance.android.live.core.utils.TimeUtils;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.live.liveinteract.plantform.model.PrepareApplyUser;
import com.bytedance.android.live.livepkaudience.dialog.PkAudiencePreApplyDialog;
import com.bytedance.android.live.livepkaudience.list.PkPreApplyTitleViewHolder;
import com.bytedance.android.live.livepkaudience.vm.PkAudiencePreApplyViewModel;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.LiveDialogFragment;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.chatroom.utils.LiveImageUtils;
import com.bytedance.android.livesdk.ktvapi.IKtvService;
import com.bytedance.android.livesdk.message.linker.utils.ModelXCastToKt;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.message.Text;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.facebook.drawee.backends.pipeline.Fresco;
import com.facebook.drawee.backends.pipeline.PipelineDraweeControllerBuilder;
import com.facebook.drawee.controller.AbstractDraweeController;
import com.facebook.drawee.interfaces.DraweeController;
import com.ss.android.ugc.aweme.R;
import com.xiaomi.mipush.sdk.Constants;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.lang.ref.WeakReference;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Pair;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS354S0000000_2;
import kotlin.jvm.internal.ALambdaS837S0100000_6;
import kotlin.jvm.internal.ALambdaS890S0100000_6;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* loaded from: classes52.dex */
public final class PkAudiencePreApplyDialog extends LiveDialogFragment {
    public static final C295110Bak Companion = new Object() { // from class: X.0Bak
    };
    public TextView applyOrCancel;
    public DataCenter dataCenter;
    public FrameLayout emptyListTip;
    public boolean mIsAdded;
    public PkAudiencePreApplyViewModel mViewModel;
    public Room room;
    public RoomContext roomContext;
    public TextView titleText;
    public HSImageView userAvatar;
    public TextView userInfo;
    public View userInfoContainer;
    public TextView userName;
    public TextView userPos;
    public RecyclerView waitingList;
    public final CompositeDisposable mDisposables = new CompositeDisposable();
    public final C849740XEz mAdapter = new C849740XEz();
    public final InterfaceC1698806eF<Integer> applyStateObserver = new InterfaceC1698806eF() { // from class: X.0Bah
        @Override // X.InterfaceC1698806eF
        public final void onChanged(Object obj) {
            Integer num = (Integer) obj;
            if (num != null) {
                PkAudiencePreApplyDialog pkAudiencePreApplyDialog = this.a;
                int iIntValue = num.intValue();
                if (iIntValue != 0) {
                    if (iIntValue != 1) {
                        if (iIntValue == 2) {
                            DataCenter dataCenter = pkAudiencePreApplyDialog.getDataCenter();
                            if (dataCenter != null) {
                                dataCenter.lambda$put$1("data_audience_pre_linkmic_waiting", Boolean.FALSE);
                            }
                            pkAudiencePreApplyDialog.dismiss();
                            return;
                        }
                        return;
                    }
                    DataCenter dataCenter2 = pkAudiencePreApplyDialog.getDataCenter();
                    if (dataCenter2 != null) {
                        dataCenter2.lambda$put$1("data_audience_pre_linkmic_waiting", Boolean.TRUE);
                    }
                    TextView textView = pkAudiencePreApplyDialog.applyOrCancel;
                    if (textView != null) {
                        textView.setText(C1621630sBy.LJJIII(R.string.__res_0x7f118edc));
                    }
                    PkAudiencePreApplyViewModel pkAudiencePreApplyViewModel = pkAudiencePreApplyDialog.mViewModel;
                    if (pkAudiencePreApplyViewModel == null) {
                        return;
                    }
                    pkAudiencePreApplyViewModel.bl1(pkAudiencePreApplyDialog.getRoom(), true);
                    return;
                }
                TextView textView2 = pkAudiencePreApplyDialog.applyOrCancel;
                if (textView2 != null) {
                    textView2.setText(C1621630sBy.LJJIII(R.string.__res_0x7f119aba));
                }
                pkAudiencePreApplyDialog.updateTitleText(null);
                pkAudiencePreApplyDialog.dismiss();
            }
        }
    };

    public final DataCenter getDataCenter() {
        return this.dataCenter;
    }

    public final Room getRoom() {
        return this.room;
    }

    public final RoomContext getRoomContext() {
        return this.roomContext;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        C0C7H.LJIIJ().LJIIIZ(this.applyStateObserver);
        this.mDisposables.dispose();
    }

    public final void hideKeyBoard() {
        Dialog dialog;
        View currentFocus;
        InputMethodManager inputMethodManager;
        Dialog dialog2 = getDialog();
        Context context = getContext();
        if (dialog2 != null && context != null && (dialog = getDialog()) != null && (currentFocus = dialog.getCurrentFocus()) != null && (inputMethodManager = (InputMethodManager) context.getSystemService("input_method")) != null && inputMethodManager.isActive()) {
            inputMethodManager.hideSoftInputFromWindow(currentFocus.getWindowToken(), 0);
        }
    }

    public final void setDataCenter(DataCenter dataCenter) {
        this.dataCenter = dataCenter;
    }

    public final void setRoom(Room room) {
        this.room = room;
    }

    public final void setRoomContext(RoomContext roomContext) {
        this.roomContext = roomContext;
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, com.bytedance.android.livesdk.widget.LiveBottomSheetDialogFragment, androidx.fragment.app.DialogFragment
    public Dialog onCreateDialog(Bundle bundle) {
        Dialog dialogOnCreateDialog = super.onCreateDialog(bundle);
        dialogOnCreateDialog.setOnCancelListener(new DialogInterface.OnCancelListener() { // from class: X.0Baj
            @Override // android.content.DialogInterface.OnCancelListener
            public final void onCancel(DialogInterface dialogInterface) {
                this.a.hideKeyBoard();
            }
        });
        dialogOnCreateDialog.setCanceledOnTouchOutside(true);
        return dialogOnCreateDialog;
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle bundle) {
        Window window;
        super.onActivityCreated(bundle);
        Dialog dialog = getDialog();
        if (dialog != null && (window = dialog.getWindow()) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window).setPadding(0, 0, 0, 0);
            window.setLayout(-1, -1);
            window.setBackgroundDrawable(new ColorDrawable(0));
            window.setGravity(80);
            window.setSoftInputMode(48);
        }
        setBottomSheetSlideProcessor(new InterfaceC1461790o2A() { // from class: X.0Bal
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

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setStyle(1, R.style.__res_0x7f120c0d);
        Pair pairLIZ = C183P.LIZ(new ALambdaS837S0100000_6(this, 149));
        PkAudiencePreApplyViewModel pkAudiencePreApplyViewModel = (PkAudiencePreApplyViewModel) pairLIZ.getFirst();
        Disposable disposable = (Disposable) pairLIZ.getSecond();
        this.mViewModel = pkAudiencePreApplyViewModel;
        this.mDisposables.add(disposable);
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialog) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        this.mIsAdded = false;
        super.onDismiss(dialog);
        PkAudiencePreApplyViewModel pkAudiencePreApplyViewModel = this.mViewModel;
        if (pkAudiencePreApplyViewModel != null) {
            pkAudiencePreApplyViewModel.j.clear();
            pkAudiencePreApplyViewModel.c = "";
            pkAudiencePreApplyViewModel.g.setValue(null);
            pkAudiencePreApplyViewModel.f = true;
            pkAudiencePreApplyViewModel.i.setValue(null);
            pkAudiencePreApplyViewModel.k = false;
            C0C58.LJIIL().LJJJIL = 0L;
        }
    }

    public final void show(Context context) {
        FragmentManager supportFragmentManager;
        Intrinsics.checkNotNullParameter(context, "context");
        if (!isShowing() && !this.mIsAdded) {
            this.mIsAdded = true;
            FragmentActivity fragmentActivityLIZIZ = C1295704vQ.LIZIZ(context);
            if (fragmentActivityLIZIZ != null && (supportFragmentManager = fragmentActivityLIZIZ.getSupportFragmentManager()) != null) {
                show(supportFragmentManager, "PkAudiencePreApplyDialog");
            }
        }
    }

    public final void updateTitleText(Text text) {
        TextView textView;
        if (text == null) {
            if (C0C7H.LJIIJ().LJIIJJI() && (textView = this.titleText) != null) {
                textView.setText(C1621630sBy.LJJIII(R.string.__res_0x7f119abc));
                return;
            }
            return;
        }
        TextView textView2 = this.titleText;
        if (textView2 == null) {
            return;
        }
        textView2.setText(C1596160rWt.LJII(text, "", false));
    }

    public final void updateWaitingInfo(PrepareApplyUser prepareApplyUser) {
        IImageModel avatarThumb;
        DraweeController controller;
        IBaseUser user;
        IBaseUser user2;
        View view = this.userInfoContainer;
        if (view != null) {
            view.setVisibility(0);
        }
        String nickName = null;
        if (prepareApplyUser != null && (user2 = prepareApplyUser.getUser()) != null) {
            avatarThumb = user2.getAvatarThumb();
        } else {
            avatarThumb = null;
        }
        PipelineDraweeControllerBuilder pipelineDraweeControllerBuilderNewDraweeControllerBuilder = Fresco.newDraweeControllerBuilder();
        pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setFirstAvailableImageRequests(LiveImageUtils.LIZIZ(-1, avatarThumb));
        pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setAutoPlayAnimations(false);
        HSImageView hSImageView = this.userAvatar;
        if (hSImageView != null) {
            controller = hSImageView.getController();
        } else {
            controller = null;
        }
        pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setOldController(controller);
        AbstractDraweeController abstractDraweeControllerBuild = pipelineDraweeControllerBuilderNewDraweeControllerBuilder.build();
        HSImageView hSImageView2 = this.userAvatar;
        if (hSImageView2 != null) {
            hSImageView2.setController(abstractDraweeControllerBuild);
        }
        TextView textView = this.userName;
        if (textView != null) {
            if (prepareApplyUser != null && (user = prepareApplyUser.getUser()) != null) {
                nickName = user.getNickName();
            }
            textView.setText(nickName);
        }
        boolean zLJIILJJIL = C0C7H.LJIIJ().LJIILJJIL();
        String strValueOf = Constants.ACCEPT_TIME_SEPARATOR_SERVER;
        if (zLJIILJJIL) {
            int iLIZIZ = prepareApplyUser.LIZIZ();
            TextView textView2 = this.userPos;
            if (textView2 != null) {
                if (iLIZIZ >= 100) {
                    strValueOf = "99+";
                } else if (iLIZIZ != 0) {
                    strValueOf = String.valueOf(iLIZIZ);
                }
                textView2.setText(strValueOf);
            }
            TextView textView3 = this.userInfo;
            if (textView3 != null) {
                textView3.setVisibility(0);
            }
            TextView textView4 = this.userInfo;
            if (textView4 != null) {
                long j = 1000;
                textView4.setText(TimeUtils.getTimeDescription(C1621630sBy.LJI(), prepareApplyUser.LIZ() * j, prepareApplyUser.LJI * j));
                return;
            }
            return;
        }
        TextView textView5 = this.userPos;
        if (textView5 != null) {
            textView5.setText(Constants.ACCEPT_TIME_SEPARATOR_SERVER);
        }
        TextView textView6 = this.userInfo;
        if (textView6 == null) {
            return;
        }
        textView6.setVisibility(8);
    }

    @JvmStatic
    public static final PkAudiencePreApplyDialog newInstance(Room room, DataCenter dataCenter) {
        Companion.getClass();
        PkAudiencePreApplyDialog pkAudiencePreApplyDialog = new PkAudiencePreApplyDialog();
        pkAudiencePreApplyDialog.setRoom(room);
        pkAudiencePreApplyDialog.setDataCenter(dataCenter);
        pkAudiencePreApplyDialog.setRoomContext(C04YG.LIZLLL(RoomContext.R9, null, 0L, 3));
        return pkAudiencePreApplyDialog;
    }

    public final void onScroll(RecyclerView recyclerView, int i) {
        PkAudiencePreApplyViewModel pkAudiencePreApplyViewModel;
        if (i == 0) {
            RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
            Intrinsics.checkNotNull(layoutManager, "null cannot be cast to non-null type androidx.recyclerview.widget.LinearLayoutManager");
            if (((LinearLayoutManager) layoutManager).findLastVisibleItemPosition() >= r2.getItemCount() - 1 && (pkAudiencePreApplyViewModel = this.mViewModel) != null) {
                pkAudiencePreApplyViewModel.bl1(this.room, false);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.android.livesdk.LiveDialogFragment, com.bytedance.android.livesdk.widget.LiveBottomSheetDialogFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        MutableLiveData<List<Object>> mutableLiveData;
        MutableLiveData<PrepareApplyUser> mutableLiveData2;
        MutableLiveData<Text> mutableLiveData3;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        this.titleText = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.tv_title);
        this.waitingList = (RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._475_res_0x7f0aca0c);
        this.emptyListTip = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._474_res_0x7f0aca0b);
        this.userPos = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._123_res_0x7f0ab652);
        this.userAvatar = (HSImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.iv_avatar);
        this.userName = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.tv_user_name);
        this.userInfo = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._3iy_res_0x7f0abfbf);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._478_res_0x7f0aca0f);
        this.userInfoContainer = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(8);
        }
        this.applyOrCancel = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._1uj_res_0x7f0ab4fe);
        Integer num = (Integer) C0C7H.LJIIJ().LIZIZ;
        if (num == null || num.intValue() != 2) {
            C0C7H.LJIIJ().LJI(this.applyStateObserver);
        }
        this.mAdapter.LLLLJI(PrepareApplyUser.class, new C0XF0<PrepareApplyUser, C295370BbA>() { // from class: X.0Bb1
            @Override // X.C0XF0
            public final RecyclerView.ViewHolder LIZLLL(LayoutInflater inflater, ViewGroup parent) throws Throwable {
                Intrinsics.checkNotNullParameter(inflater, "inflater");
                Intrinsics.checkNotNullParameter(parent, "parent");
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d3cc4, parent, false);
                List<InterfaceC295390BbC> listListOf = CollectionsKt__CollectionsKt.listOf((Object[]) new InterfaceC295390BbC[]{C295350Bb8.LIZ, C295790Bbq.LIZ, C295320Bb5.LIZ});
                LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt___RangesKt.coerceAtLeast(MapsKt__MapsJVMKt.mapCapacity(CollectionsKt__IterablesKt.collectionSizeOrDefault(listListOf, 10)), 16));
                for (InterfaceC295390BbC interfaceC295390BbC : listListOf) {
                    AbstractC295400BbD abstractC295400BbDLIZIZ = interfaceC295390BbC.LIZIZ();
                    Context context = inflater.getContext();
                    Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                    Pair pair = new Pair(abstractC295400BbDLIZIZ, interfaceC295390BbC.LIZ(context, (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.rx5)));
                    linkedHashMap.put(pair.getFirst(), pair.getSecond());
                }
                Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                return new C295370BbA(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, linkedHashMap);
            }

            @Override // X.C0XF0
            public final void LIZIZ(RecyclerView.ViewHolder viewHolder, PrepareApplyUser prepareApplyUser) {
                String strValueOf;
                User user;
                C17X1 c17x1LIZLLL;
                C295370BbA holder = (C295370BbA) viewHolder;
                PrepareApplyUser item = prepareApplyUser;
                Intrinsics.checkNotNullParameter(holder, "holder");
                Intrinsics.checkNotNullParameter(item, "item");
                int adapterPosition = holder.getAdapterPosition();
                IBaseUser user2 = item.getUser();
                if (user2 != null) {
                    ImageUtil.LJIIL(holder.c, user2.getAvatarThumb());
                    TextView textView = holder.b;
                    if (adapterPosition >= 99) {
                        strValueOf = "99+";
                    } else {
                        strValueOf = String.valueOf(adapterPosition);
                    }
                    textView.setText(strValueOf);
                    holder.d.setText(user2.getNickName());
                    LinearLayout linearLayout = holder.f;
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeViews(linearLayout, 1, linearLayout.getChildCount() - 1);
                    FlexModel flexOriginInstance = ModelXCastToKt.getFlexOriginInstance(user2);
                    C295790Bbq c295790Bbq = null;
                    if (flexOriginInstance instanceof User) {
                        user = (User) flexOriginInstance;
                    } else {
                        user = null;
                    }
                    InterfaceC295390BbC[] interfaceC295390BbCArr = new InterfaceC295390BbC[3];
                    C295320Bb5 c295320Bb5 = C295320Bb5.LIZ;
                    C295320Bb5.LIZJ = new WeakReference<>(user);
                    if (!c295320Bb5.LIZLLL()) {
                        c295320Bb5 = null;
                    }
                    interfaceC295390BbCArr[0] = c295320Bb5;
                    C295350Bb8 c295350Bb8 = C295350Bb8.LIZ;
                    C295350Bb8.LIZJ = new WeakReference<>(user);
                    if (!c295350Bb8.LIZLLL()) {
                        c295350Bb8 = null;
                    }
                    interfaceC295390BbCArr[1] = c295350Bb8;
                    C295790Bbq c295790Bbq2 = C295790Bbq.LIZ;
                    if (user != null) {
                        c17x1LIZLLL = C295790Bbq.LIZLLL(user);
                    } else {
                        c17x1LIZLLL = null;
                    }
                    C295790Bbq.LIZJ = new WeakReference<>(c17x1LIZLLL);
                    if (c295790Bbq2.LJ()) {
                        c295790Bbq = c295790Bbq2;
                    }
                    interfaceC295390BbCArr[2] = c295790Bbq;
                    for (InterfaceC295390BbC interfaceC295390BbC : C295450BbI.LIZLLL(CollectionsKt___CollectionsKt.filterNotNull(CollectionsKt__CollectionsKt.mutableListOf(interfaceC295390BbCArr)), ((IKtvService) ServiceManager.LJIIJ(IKtvService.class)).isKtvComponentOpen())) {
                        View view2 = holder.a.get(interfaceC295390BbC.LIZIZ());
                        if (view2 != null) {
                            interfaceC295390BbC.LIZJ(view2);
                            holder.f.addView(view2);
                        }
                    }
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(holder.itemView, C05F3.LIZ(500L, new ALambdaS890S0100000_6(user2, 493)));
                    TextView textView2 = holder.e;
                    if (textView2 != null) {
                        long j = 1000;
                        textView2.setText(TimeUtils.getTimeDescription(C1621630sBy.LJI(), item.LIZ() * j, item.LJI * j));
                    }
                }
            }
        });
        this.mAdapter.LLLLJI(C295040Bad.class, new C0XF0<C295040Bad, PkPreApplyTitleViewHolder>() { // from class: X.0Bai
            @Override // X.C0XF0
            public final RecyclerView.ViewHolder LIZLLL(LayoutInflater inflater, ViewGroup parent) throws Throwable {
                Intrinsics.checkNotNullParameter(inflater, "inflater");
                Intrinsics.checkNotNullParameter(parent, "parent");
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d3d05, parent, false);
                Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                return new PkPreApplyTitleViewHolder(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
            }

            @Override // X.C0XF0
            public final void LIZIZ(RecyclerView.ViewHolder viewHolder, C295040Bad item) {
                PkPreApplyTitleViewHolder holder = (PkPreApplyTitleViewHolder) viewHolder;
                Intrinsics.checkNotNullParameter(holder, "holder");
                Intrinsics.checkNotNullParameter(item, "item");
                Object value = holder.a.getValue();
                Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
                ((TextView) value).setText(R.string.__res_0x7f1106a3);
                Object value2 = holder.b.getValue();
                Intrinsics.checkNotNullExpressionValue(value2, "getValue(...)");
                ((TextView) value2).setText(R.string.__res_0x7f11b81d);
            }
        });
        this.mAdapter.LLLLJI(C294260BYn.class, new C294020BXp());
        RecyclerView recyclerView = this.waitingList;
        if (recyclerView != null) {
            recyclerView.setAdapter(this.mAdapter);
            recyclerView.setLayoutManager(new LinearLayoutManager(recyclerView.getContext()));
            recyclerView.addOnScrollListener(new ASListenerS2S0100000_6(this, 10));
        }
        PkAudiencePreApplyViewModel pkAudiencePreApplyViewModel = this.mViewModel;
        if (pkAudiencePreApplyViewModel != null && (mutableLiveData3 = pkAudiencePreApplyViewModel.g) != null) {
            mutableLiveData3.observe(this, new AObjectS146S0100000_6(this, 43));
        }
        PkAudiencePreApplyViewModel pkAudiencePreApplyViewModel2 = this.mViewModel;
        if (pkAudiencePreApplyViewModel2 != null && (mutableLiveData2 = pkAudiencePreApplyViewModel2.h) != null) {
            mutableLiveData2.observe(this, new AObjectS146S0100000_6(this, 44));
        }
        PkAudiencePreApplyViewModel pkAudiencePreApplyViewModel3 = this.mViewModel;
        if (pkAudiencePreApplyViewModel3 != null && (mutableLiveData = pkAudiencePreApplyViewModel3.i) != null) {
            mutableLiveData.observe(this, new AObjectS146S0100000_6(this, 45));
        }
        PkAudiencePreApplyViewModel pkAudiencePreApplyViewModel4 = this.mViewModel;
        if (pkAudiencePreApplyViewModel4 != null) {
            pkAudiencePreApplyViewModel4.bl1(this.room, true);
        }
        TextView textView = this.applyOrCancel;
        if (textView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView, C05F3.LIZ(500L, new ALambdaS890S0100000_6(this, 470)));
        }
        HSImageView hSImageView = this.userAvatar;
        if (hSImageView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(hSImageView, C05F3.LIZ(500L, AFLambdaS354S0000000_2.get$arr$(31)));
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return inflater.inflate(R.layout.__res_0x7f0d3a5f, viewGroup);
    }
}
