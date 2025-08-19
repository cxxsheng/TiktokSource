package com.bytedance.android.live.livepkaudience.dialog;

import X.C05F3;
import X.C0C58;
import X.C0C7H;
import X.C0XF0;
import X.C1295704vQ;
import X.C1596160rWt;
import X.C1621630sBy;
import X.C183P;
import X.C2359291HGy;
import X.C267220ASn;
import X.C293930BXg;
import X.C294020BXp;
import X.C294040BXr;
import X.C294260BYn;
import X.C294730Ba8;
import X.C294850BaK;
import X.C295360Bb9;
import X.C297250BeC;
import X.C849740XEz;
import X.InterfaceC1461790o2A;
import X.InterfaceC1698806eF;
import Y.ACListenerS43S0100000_6;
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
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.core.utils.ImageUtil;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.live.liveinteract.banner.BannerWidget;
import com.bytedance.android.live.liveinteract.plantform.model.IWaitingListUser;
import com.bytedance.android.live.liveinteract.plantform.model.MicPosTagInfo;
import com.bytedance.android.live.liveinteract.plantform.model.WaitingListType;
import com.bytedance.android.live.liveinteract.plantform.model.WaitingListUser;
import com.bytedance.android.live.livepkaudience.dialog.PkGuestApplyDialog;
import com.bytedance.android.live.room.api.ssposter.util.QrCodeConfigHelper;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.LiveDialogFragment;
import com.bytedance.android.livesdk.ktvapi.IKtvService;
import com.bytedance.android.livesdk.message.linker.utils.ModelXCastToKt;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.message.Text;
import com.bytedance.android.livesdkapi.util.InfraKotlinExtsKt;
import com.bytedance.ies.sdk.widgets.WidgetManager;
import com.ss.android.ugc.aweme.R;
import com.xiaomi.mipush.sdk.Constants;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS302S0000000_6;
import kotlin.jvm.internal.ALambdaS479S0200000_6;
import kotlin.jvm.internal.ALambdaS890S0100000_6;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* loaded from: classes52.dex */
public final class PkGuestApplyDialog extends LiveDialogFragment {
    public static final C294850BaK Companion = new Object() { // from class: X.0BaK
    };
    public TextView applyOrCancel;
    public FrameLayout emptyListTip;
    public boolean mIsAdded;
    public String requestPage;
    public Room room;
    public TextView titleText;
    public HSImageView userAvatar;
    public TextView userInfo;
    public TextView userName;
    public TextView userPos;
    public RecyclerView waitingList;
    public final Lazy vm$delegate = InfraKotlinExtsKt.mainThreadLazy(AFLambdaS302S0000000_6.get$arr$(176));
    public final C849740XEz mAdapter = new C849740XEz();
    public int mCurrentWaitingListType = WaitingListType.UNKNOWN.ordinal();
    public final int sortStrategyPaid = 71;
    public final InterfaceC1698806eF<Integer> applyStateObserver = new InterfaceC1698806eF() { // from class: X.0BaG
        @Override // X.InterfaceC1698806eF
        public final void onChanged(Object obj) {
            Integer num = (Integer) obj;
            if (num != null) {
                PkGuestApplyDialog pkGuestApplyDialog = this.a;
                int iIntValue = num.intValue();
                if (iIntValue != 0) {
                    if (iIntValue != 1) {
                        if (iIntValue == 2) {
                            pkGuestApplyDialog.dismiss();
                            return;
                        }
                        return;
                    } else {
                        TextView textView = pkGuestApplyDialog.applyOrCancel;
                        if (textView == null) {
                            return;
                        }
                        textView.setText(C1621630sBy.LJJIII(R.string.__res_0x7f118edc));
                        return;
                    }
                }
                TextView textView2 = pkGuestApplyDialog.applyOrCancel;
                if (textView2 != null) {
                    textView2.setText(C1621630sBy.LJJIII(R.string.__res_0x7f119aba));
                }
                pkGuestApplyDialog.updateTitleText(null);
            }
        }
    };

    public final Room getRoom() {
        return this.room;
    }

    public final C294730Ba8 getVm() {
        return (C294730Ba8) this.vm$delegate.getValue();
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        C0C7H.LJIIJ().LJIIIZ(this.applyStateObserver);
    }

    private final void initAddPriceStateObserver() {
        MutableLiveData<Integer> mutableLiveData;
        C294730Ba8 vm = getVm();
        if (vm != null && (mutableLiveData = vm.f1413m) != null) {
            mutableLiveData.observe(this, new AObjectS146S0100000_6(this, 46));
        }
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

    public final void setRoom(Room room) {
        this.room = room;
    }

    @JvmStatic
    public static final PkGuestApplyDialog newInstance(Room room) {
        Companion.getClass();
        PkGuestApplyDialog pkGuestApplyDialog = new PkGuestApplyDialog();
        pkGuestApplyDialog.setRoom(room);
        return pkGuestApplyDialog;
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, com.bytedance.android.livesdk.widget.LiveBottomSheetDialogFragment, androidx.fragment.app.DialogFragment
    public Dialog onCreateDialog(Bundle bundle) {
        Dialog dialogOnCreateDialog = super.onCreateDialog(bundle);
        dialogOnCreateDialog.setOnCancelListener(new DialogInterface.OnCancelListener() { // from class: X.0BaJ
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
        setBottomSheetSlideProcessor(new InterfaceC1461790o2A() { // from class: X.0BaL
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
        String str = this.requestPage;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        C297250BeC.LJIIL(linkedHashMap);
        C297250BeC.LJIIJ(linkedHashMap);
        C297250BeC.LJIIIIZZ(linkedHashMap);
        if (str != null) {
            linkedHashMap.put("request_page", str);
        }
        C297250BeC.LJIILIIL(Integer.valueOf(C267220ASn.LIZ()), linkedHashMap);
        C2359291HGy.LIZLLL().sendLog("livesdk_guest_connection_apply_page_show", linkedHashMap, Room.class);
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

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialog) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        this.mIsAdded = false;
        super.onDismiss(dialog);
        C294730Ba8 vm = getVm();
        if (vm != null) {
            vm.n.clear();
            vm.b = "";
            vm.h.setValue(null);
            vm.j.setValue(null);
            vm.e = true;
            ((ArrayList) vm.g).clear();
            vm.k.setValue(null);
            vm.i.setValue(null);
            vm.o = false;
            C0C58.LJIIL().LJJJIL = 0L;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0030  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0037  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00c1  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0021  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void updateWaitingInfo(com.bytedance.android.live.liveinteract.plantform.model.WaitingListUser r12) {
        /*
            r11 = this;
            r4 = 0
            if (r12 == 0) goto Lc4
            com.bytedance.android.live.base.model.user.IBaseUser r3 = r12.getUserFlex()
            if (r3 == 0) goto Lc5
            com.bytedance.android.live.api.IImageModel r2 = r3.getAvatarThumb()
        Ld:
            com.facebook.drawee.backends.pipeline.PipelineDraweeControllerBuilder r1 = com.facebook.drawee.backends.pipeline.Fresco.newDraweeControllerBuilder()
            r0 = -1
            com.facebook.imagepipeline.request.ImageRequest[] r0 = com.bytedance.android.livesdk.chatroom.utils.LiveImageUtils.LIZIZ(r0, r2)
            r1.setFirstAvailableImageRequests(r0)
            r10 = 0
            r1.setAutoPlayAnimations(r10)
            com.bytedance.android.live.core.widget.HSImageView r0 = r11.userAvatar
            if (r0 == 0) goto Lc1
            com.facebook.drawee.interfaces.DraweeController r0 = r0.getController()
        L25:
            r1.setOldController(r0)
            com.facebook.drawee.controller.AbstractDraweeController r1 = r1.build()
            com.bytedance.android.live.core.widget.HSImageView r0 = r11.userAvatar
            if (r0 == 0) goto L33
            r0.setController(r1)
        L33:
            android.widget.TextView r1 = r11.userName
            if (r1 == 0) goto L40
            if (r3 == 0) goto Lbe
            java.lang.String r0 = r3.getNickName()
        L3d:
            r1.setText(r0)
        L40:
            X.0C7H r0 = X.C0C7H.LJIIJ()
            boolean r0 = r0.LJIILJJIL()
            java.lang.String r9 = "-"
            if (r0 == 0) goto Lad
            r7 = 0
            if (r12 == 0) goto Laa
            long r5 = r12.getOffset()
        L54:
            android.widget.TextView r3 = r11.userPos
            if (r3 == 0) goto L63
            r1 = 100
            int r0 = (r5 > r1 ? 1 : (r5 == r1 ? 0 : -1))
            if (r0 < 0) goto La1
            java.lang.String r9 = "99+"
        L60:
            r3.setText(r9)
        L63:
            android.widget.TextView r0 = r11.userInfo
            if (r0 == 0) goto L6a
            r0.setVisibility(r10)
        L6a:
            com.bytedance.android.livesdk.sharedpref.PluginProperty<java.lang.Integer> r0 = X.C0C07.LLJJJJJIL
            java.lang.Object r0 = r0.LIZ()
            java.lang.Integer r0 = (java.lang.Integer) r0
            if (r0 == 0) goto L97
            int r1 = r0.intValue()
            r0 = 41
            if (r1 != r0) goto L97
            android.widget.TextView r1 = r11.userInfo
            if (r1 == 0) goto L97
            if (r12 == 0) goto L9e
            java.lang.String r0 = r12.getFanTicket()
            if (r0 == 0) goto L9e
            boolean r0 = kotlin.text.StringsKt.isBlank(r0)
            if (r0 != 0) goto L9e
            if (r12 == 0) goto L94
            java.lang.String r4 = r12.getFanTicket()
        L94:
            r1.setText(r4)
        L97:
            X.0C58 r0 = X.C0C58.LJIIL()
            r0.LJJJI = r12
        L9d:
            return
        L9e:
            java.lang.String r4 = "0"
            goto L94
        La1:
            int r0 = (r5 > r7 ? 1 : (r5 == r7 ? 0 : -1))
            if (r0 == 0) goto L60
            java.lang.String r9 = java.lang.String.valueOf(r5)
            goto L60
        Laa:
            r5 = 0
            goto L54
        Lad:
            android.widget.TextView r0 = r11.userPos
            if (r0 == 0) goto Lb4
            r0.setText(r9)
        Lb4:
            android.widget.TextView r1 = r11.userInfo
            if (r1 == 0) goto L9d
            r0 = 8
            r1.setVisibility(r0)
            return
        Lbe:
            r0 = r4
            goto L3d
        Lc1:
            r0 = r4
            goto L25
        Lc4:
            r3 = r4
        Lc5:
            r2 = r4
            goto Ld
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.livepkaudience.dialog.PkGuestApplyDialog.updateWaitingInfo(com.bytedance.android.live.liveinteract.plantform.model.WaitingListUser):void");
    }

    public final void onScroll(RecyclerView recyclerView, int i) {
        C294730Ba8 vm;
        String str;
        if (i == 0) {
            RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
            Intrinsics.checkNotNull(layoutManager, "null cannot be cast to non-null type androidx.recyclerview.widget.LinearLayoutManager");
            if (((LinearLayoutManager) layoutManager).findLastVisibleItemPosition() >= r2.getItemCount() - 1 && (vm = getVm()) != null) {
                Room room = this.room;
                C294730Ba8 vm2 = getVm();
                if (vm2 == null || (str = vm2.b) == null) {
                    str = "";
                }
                C294730Ba8.Zk1(vm, false, room, str, this.mCurrentWaitingListType, 16);
            }
        }
    }

    public final void show(Context context, String str) {
        FragmentManager supportFragmentManager;
        Intrinsics.checkNotNullParameter(context, "context");
        if (!isShowing() && !this.mIsAdded) {
            this.mIsAdded = true;
            this.requestPage = str;
            FragmentActivity fragmentActivityLIZIZ = C1295704vQ.LIZIZ(context);
            if (fragmentActivityLIZIZ != null && (supportFragmentManager = fragmentActivityLIZIZ.getSupportFragmentManager()) != null) {
                show(supportFragmentManager, "PkGuestApplyDialog");
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.android.livesdk.LiveDialogFragment, com.bytedance.android.livesdk.widget.LiveBottomSheetDialogFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        MutableLiveData<List<Object>> mutableLiveData;
        MutableLiveData<WaitingListUser> mutableLiveData2;
        MutableLiveData<Text> mutableLiveData3;
        MutableLiveData<Integer> mutableLiveData4;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        WidgetManager.of(this, view).load(R.id.iu__res_0x7f0a3cdd, new BannerWidget(this.room));
        this.mCurrentWaitingListType = WaitingListType.UNKNOWN.ordinal();
        this.titleText = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.tv_title);
        this.waitingList = (RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._475_res_0x7f0aca0c);
        this.emptyListTip = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._474_res_0x7f0aca0b);
        this.userPos = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._123_res_0x7f0ab652);
        this.userAvatar = (HSImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.iv_avatar);
        this.userName = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.tv_user_name);
        this.userInfo = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._3iy_res_0x7f0abfbf);
        this.applyOrCancel = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._1uj_res_0x7f0ab4fe);
        if (C183P.LJFF("PkGuestApplyViewModel") == null) {
            return;
        }
        Integer num = (Integer) C0C7H.LJIIJ().LIZIZ;
        if (num == null || num.intValue() != 2) {
            C0C7H.LJIIJ().LJI(this.applyStateObserver);
        }
        C849740XEz c849740XEz = this.mAdapter;
        final ALambdaS890S0100000_6 aLambdaS890S0100000_6 = new ALambdaS890S0100000_6(this, 471);
        c849740XEz.LLLLJI(WaitingListUser.class, new C0XF0<WaitingListUser, C295360Bb9>(aLambdaS890S0100000_6) { // from class: X.0Bb0
            public final Function1<WaitingListUser, Integer> b;

            /* JADX WARN: Multi-variable type inference failed */
            {
                Intrinsics.checkNotNullParameter(aLambdaS890S0100000_6, "getItemPosition");
                this.b = aLambdaS890S0100000_6;
            }

            @Override // X.C0XF0
            public final RecyclerView.ViewHolder LIZLLL(LayoutInflater inflater, ViewGroup parent) throws Throwable {
                Intrinsics.checkNotNullParameter(inflater, "inflater");
                Intrinsics.checkNotNullParameter(parent, "parent");
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d3cc4, parent, false);
                List<InterfaceC295390BbC> listListOf = CollectionsKt__CollectionsKt.listOf((Object[]) new InterfaceC295390BbC[]{C295320Bb5.LIZ, C295330Bb6.LIZ, C295350Bb8.LIZ, C295790Bbq.LIZ, C295220Bav.LIZ});
                LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt___RangesKt.coerceAtLeast(MapsKt__MapsJVMKt.mapCapacity(CollectionsKt__IterablesKt.collectionSizeOrDefault(listListOf, 10)), 16));
                for (InterfaceC295390BbC interfaceC295390BbC : listListOf) {
                    AbstractC295400BbD abstractC295400BbDLIZIZ = interfaceC295390BbC.LIZIZ();
                    Context context = inflater.getContext();
                    Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                    Pair pair = new Pair(abstractC295400BbDLIZIZ, interfaceC295390BbC.LIZ(context, (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.rx5)));
                    linkedHashMap.put(pair.getFirst(), pair.getSecond());
                }
                Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                return new C295360Bb9(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, linkedHashMap);
            }

            @Override // X.C0XF0
            public final void LIZIZ(RecyclerView.ViewHolder viewHolder, WaitingListUser waitingListUser) {
                User user;
                String idString;
                String currentUserIdStr;
                String strValueOf;
                MicPosTagInfo micPosTag;
                Long lValueOf;
                C295360Bb9 holder = (C295360Bb9) viewHolder;
                WaitingListUser item = waitingListUser;
                Intrinsics.checkNotNullParameter(holder, "holder");
                Intrinsics.checkNotNullParameter(item, "item");
                Function1<WaitingListUser, Integer> getItemPosition = this.b;
                holder.getClass();
                Intrinsics.checkNotNullParameter(getItemPosition, "getItemPosition");
                IBaseUser user2 = item.getUser();
                if (user2 != null && (user = (User) ModelXCastToKt.toModel(user2)) != null) {
                    ImageUtil.LJIIL(holder.c, user.getAvatarThumb());
                    IBaseUser userFlex = item.getUserFlex();
                    C295790Bbq c295790Bbq = null;
                    if (userFlex != null) {
                        idString = userFlex.getIdString();
                    } else {
                        idString = null;
                    }
                    InterfaceC1485280oe3 interfaceC1485280oe3User = ((IUserService) ServiceManager.LJIIJ(IUserService.class)).user();
                    if (interfaceC1485280oe3User != null) {
                        currentUserIdStr = interfaceC1485280oe3User.getCurrentUserIdStr();
                    } else {
                        currentUserIdStr = null;
                    }
                    if (Intrinsics.areEqual(idString, currentUserIdStr)) {
                        TextView textView = holder.b;
                        IWaitingListUser iWaitingListUser = C0C58.LJIIL().LJJJI;
                        if (iWaitingListUser != null) {
                            lValueOf = Long.valueOf(iWaitingListUser.getOffset());
                        } else {
                            lValueOf = null;
                        }
                        textView.setText(String.valueOf(lValueOf));
                    } else {
                        TextView textView2 = holder.b;
                        if (getItemPosition.invoke(item).intValue() >= 100) {
                            strValueOf = "99+";
                        } else if (getItemPosition.invoke(item).intValue() == 0) {
                            strValueOf = Constants.ACCEPT_TIME_SEPARATOR_SERVER;
                        } else {
                            strValueOf = String.valueOf(getItemPosition.invoke(item).intValue());
                        }
                        textView2.setText(strValueOf);
                    }
                    holder.d.setText(user.getNickName());
                    LinearLayout linearLayout = holder.e;
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeViews(linearLayout, 1, linearLayout.getChildCount() - 1);
                    InterfaceC295390BbC[] interfaceC295390BbCArr = new InterfaceC295390BbC[5];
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
                    C295330Bb6 c295330Bb6 = C295330Bb6.LIZ;
                    C295330Bb6.LIZIZ = new WeakReference<>(user);
                    if (!c295330Bb6.LIZLLL()) {
                        c295330Bb6 = null;
                    }
                    interfaceC295390BbCArr[2] = c295330Bb6;
                    C295220Bav c295220Bav = C295220Bav.LIZ;
                    WeakReference<WaitingListUser> weakReference = new WeakReference<>(item);
                    C295220Bav.LIZJ = weakReference;
                    WaitingListUser waitingListUser2 = weakReference.get();
                    if (waitingListUser2 == null || (micPosTag = waitingListUser2.getMicPosTag()) == null || micPosTag.getTagType() <= 0 || !QrCodeConfigHelper.LIZIZ(micPosTag.getPositionTagName())) {
                        c295220Bav = null;
                    }
                    interfaceC295390BbCArr[3] = c295220Bav;
                    C295790Bbq c295790Bbq2 = C295790Bbq.LIZ;
                    C295790Bbq.LIZJ = new WeakReference<>(C295790Bbq.LIZLLL(user));
                    if (c295790Bbq2.LJ()) {
                        c295790Bbq = c295790Bbq2;
                    }
                    interfaceC295390BbCArr[4] = c295790Bbq;
                    for (InterfaceC295390BbC interfaceC295390BbC : C295450BbI.LIZLLL(CollectionsKt___CollectionsKt.filterNotNull(CollectionsKt__CollectionsKt.mutableListOf(interfaceC295390BbCArr)), ((IKtvService) ServiceManager.LJIIJ(IKtvService.class)).isKtvComponentOpen())) {
                        View view2 = holder.a.get(interfaceC295390BbC.LIZIZ());
                        if (view2 != null) {
                            interfaceC295390BbC.LIZJ(view2);
                            holder.e.addView(view2);
                        }
                    }
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(holder.itemView, C05F3.LIZ(500L, new ALambdaS479S0200000_6(item, user, 56)));
                }
            }
        });
        this.mAdapter.LLLLJI(C293930BXg.class, new C294040BXr(null, null));
        this.mAdapter.LLLLJI(C294260BYn.class, new C294020BXp());
        RecyclerView recyclerView = this.waitingList;
        if (recyclerView != null) {
            recyclerView.setAdapter(this.mAdapter);
            recyclerView.setLayoutManager(new LinearLayoutManager(recyclerView.getContext()));
            recyclerView.addOnScrollListener(new ASListenerS2S0100000_6(this, 11));
        }
        C294730Ba8 vm = getVm();
        if (vm != null && (mutableLiveData4 = vm.i) != null) {
            mutableLiveData4.observe(this, new AObjectS146S0100000_6(this, 47));
        }
        C294730Ba8 vm2 = getVm();
        if (vm2 != null && (mutableLiveData3 = vm2.h) != null) {
            mutableLiveData3.observe(this, new AObjectS146S0100000_6(this, 48));
        }
        C294730Ba8 vm3 = getVm();
        if (vm3 != null && (mutableLiveData2 = vm3.j) != null) {
            mutableLiveData2.observe(this, new AObjectS146S0100000_6(this, 49));
        }
        initAddPriceStateObserver();
        C294730Ba8 vm4 = getVm();
        if (vm4 != null && (mutableLiveData = vm4.k) != null) {
            mutableLiveData.observe(this, new AObjectS146S0100000_6(this, 50));
        }
        C294730Ba8 vm5 = getVm();
        if (vm5 != null) {
            C294730Ba8.Zk1(vm5, true, this.room, null, this.mCurrentWaitingListType, 20);
        }
        TextView textView = this.applyOrCancel;
        if (textView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView, C05F3.LIZ(500L, new ALambdaS890S0100000_6(this, 472)));
        }
        HSImageView hSImageView = this.userAvatar;
        if (hSImageView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(hSImageView, new ACListenerS43S0100000_6(this, 201));
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return inflater.inflate(R.layout.__res_0x7f0d3a5e, viewGroup);
    }
}
