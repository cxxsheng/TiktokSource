package com.bytedance.android.live.liveinteract.enlarge.dialog;

import X.C05F3;
import X.C0BMV;
import X.C0C8O;
import X.C0C8P;
import X.C0CHZ;
import X.C0CI6;
import X.C297630Beo;
import X.C300510BjS;
import X.C309300Bxd;
import X.C309430Bxq;
import X.C310090Byu;
import X.C310120Byx;
import X.C310130Byy;
import X.C313420CAf;
import X.C313810CBs;
import X.C313830CBu;
import X.C849740XEz;
import X.InterfaceC1162204Zt;
import X.InterfaceC297550Beg;
import X.InterfaceC309820ByT;
import X.InterfaceC309910Byc;
import X.InterfaceC310150Bz0;
import Y.AComparatorS60S0000000_6;
import Y.AConsumerS94S0100000_6;
import android.content.Context;
import android.os.Bundle;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.liveinteract.chatroom.chatroom.model.CPositionToEnlargePosition;
import com.bytedance.android.live.liveinteract.enlarge.dialog.viewbinder.MultiEnlargeGuestSelectViewBinder;
import com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge;
import com.bytedance.android.live.liveinteract.voicechat.IVoiceChatAdminService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.model.interact.EnlargeGuestInfo;
import com.bytedance.android.livesdk.chatroom.ui.SSGridLayoutManager;
import com.bytedance.android.livesdk.widget.CommonStandardBottomDialog;
import com.ss.android.ugc.aweme.R;
import io.reactivex.Observable;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS890S0100000_6;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes52.dex */
public final class MultiLinkEnlargeSelectNewEnlargeUserDialog extends CommonStandardBottomDialog {
    public static final C310090Byu Companion = new Object() { // from class: X.0Byu
    };
    public CompositeDisposable compositeDisposable;
    public long currRoomId;
    public List<C310120Byx> guestList;
    public C849740XEz selectedAdapter;
    public String targetUserId;

    @Override // com.bytedance.android.livesdk.widget.CommonStandardBottomDialog
    public int getLayoutId() {
        return R.layout.__res_0x7f0d3a38;
    }

    @Override // com.bytedance.android.livesdk.widget.LiveStandardSheetDialog, com.bytedance.android.livesdk.pannel.SheetBaseDialog, androidx.appcompat.app.AppCompatDialog, android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        super.dismiss();
        this.compositeDisposable.clear();
    }

    private final void initView() {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(findViewById(R.id.zjy), C05F3.LIZ(500L, new ALambdaS890S0100000_6(this, 119)));
    }

    private final void observeEnlargeStatus() {
        InterfaceC1162204Zt<EnlargeGuestInfo> interfaceC1162204ZtZk1;
        Observable<EnlargeGuestInfo> observableOnValueChanged;
        Disposable disposableSubscribe;
        C300510BjS.d.getClass();
        C300510BjS c300510BjSLIZLLL = C309300Bxd.LIZLLL();
        if (c300510BjSLIZLLL != null && (interfaceC1162204ZtZk1 = c300510BjSLIZLLL.Zk1()) != null && (observableOnValueChanged = interfaceC1162204ZtZk1.onValueChanged()) != null && (disposableSubscribe = observableOnValueChanged.subscribe(new AConsumerS94S0100000_6((Function1) new ALambdaS890S0100000_6(this, 120), 55))) != null) {
            this.compositeDisposable.add(disposableSubscribe);
        }
    }

    private final void initRecyclerView() {
        C849740XEz c849740XEz = new C849740XEz(this.guestList);
        this.selectedAdapter = c849740XEz;
        c849740XEz.LLLLJI(C310120Byx.class, new MultiEnlargeGuestSelectViewBinder(new InterfaceC310150Bz0() { // from class: X.0Byz
            @Override // X.InterfaceC310150Bz0
            public final void LIZ(String userId, boolean z) {
                Intrinsics.checkNotNullParameter(userId, "userId");
                if (!z) {
                    return;
                }
                this.LIZ.updateList(userId, true);
            }
        }));
        SSGridLayoutManager sSGridLayoutManager = new SSGridLayoutManager(getContext(), 4, 1);
        RecyclerView recyclerView = (RecyclerView) findViewById(R.id.ka_);
        C849740XEz c849740XEz2 = this.selectedAdapter;
        if (c849740XEz2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("selectedAdapter");
            c849740XEz2 = null;
        }
        recyclerView.setAdapter(c849740XEz2);
        ((RecyclerView) findViewById(R.id.ka_)).setLayoutManager(sSGridLayoutManager);
        ((RecyclerView) findViewById(R.id.ka_)).addItemDecoration(new C0BMV());
    }

    private final void initData() {
        C310120Byx c310120Byx;
        C0C8O.e.getClass();
        C0CHZ c0chzLIZIZ = C0C8P.LIZIZ();
        if (c0chzLIZIZ != null) {
            List<C0CI6> value = c0chzLIZIZ.LJI.getValue();
            C849740XEz c849740XEz = null;
            if (value != null) {
                ArrayList arrayList = new ArrayList();
                for (Object obj : value) {
                    if (!((C0CI6) obj).LIZ.isEnlarged()) {
                        arrayList.add(obj);
                    }
                }
                List listSortedWith = CollectionsKt___CollectionsKt.sortedWith(arrayList, new AComparatorS60S0000000_6(1));
                if (listSortedWith != null) {
                    ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listSortedWith, 10));
                    int i = 0;
                    for (Object obj2 : listSortedWith) {
                        int i2 = i + 1;
                        if (i < 0) {
                            CollectionsKt__CollectionsKt.throwIndexOverflow();
                        }
                        C0CI6 c0ci6 = (C0CI6) obj2;
                        if (i == 0) {
                            c310120Byx = new C310120Byx(c0ci6.LIZ, true);
                        } else {
                            c310120Byx = new C310120Byx(c0ci6.LIZ, false);
                        }
                        arrayList2.add(c310120Byx);
                        i = i2;
                    }
                    this.guestList = arrayList2;
                }
            }
            C849740XEz c849740XEz2 = this.selectedAdapter;
            if (c849740XEz2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("selectedAdapter");
                c849740XEz2 = null;
            }
            c849740XEz2.setItems(this.guestList);
            C849740XEz c849740XEz3 = this.selectedAdapter;
            if (c849740XEz3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("selectedAdapter");
            } else {
                c849740XEz = c849740XEz3;
            }
            c849740XEz.notifyDataSetChanged();
        }
    }

    public final void sendEnlargeInvite() {
        Object next;
        ILinkPlayerInfoBridge iLinkPlayerInfoBridge;
        IBaseUser user;
        String idString;
        ILinkPlayerInfoBridge iLinkPlayerInfoBridgeS;
        long value;
        IVoiceChatAdminService iVoiceChatAdminServiceLIZ;
        InterfaceC309820ByT interfaceC309820ByTLIZ;
        Iterator<T> it = this.guestList.iterator();
        do {
            next = null;
            if (!it.hasNext()) {
                break;
            } else {
                next = it.next();
            }
        } while (!((C310120Byx) next).LIZ);
        C310120Byx c310120Byx = (C310120Byx) next;
        if (c310120Byx == null || (iLinkPlayerInfoBridge = c310120Byx.LIZIZ) == null || (user = iLinkPlayerInfoBridge.getUser()) == null || (idString = user.getIdString()) == null || (iLinkPlayerInfoBridgeS = ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).getLinkUserInfoCenter().S(this.targetUserId, "")) == null) {
            return;
        }
        Integer numLJI = C309430Bxq.LJI();
        if (numLJI != null && numLJI.intValue() == 28) {
            value = iLinkPlayerInfoBridgeS.getUserPosition();
        } else {
            int userPosition = iLinkPlayerInfoBridgeS.getUserPosition();
            CPositionToEnlargePosition cPositionToEnlargePosition = CPositionToEnlargePosition.Left;
            if (userPosition == ((int) cPositionToEnlargePosition.getValue())) {
                value = cPositionToEnlargePosition.getValue();
            } else {
                value = CPositionToEnlargePosition.Right.getValue();
            }
        }
        if (C309430Bxq.LJJI()) {
            InterfaceC309910Byc.n2.getClass();
            if (C313420CAf.LIZ() != null) {
                InterfaceC309910Byc interfaceC309910BycLIZ = C313420CAf.LIZ();
                if (interfaceC309910BycLIZ != null) {
                    interfaceC309910BycLIZ.De(this.currRoomId, idString, value, "change", null);
                    return;
                }
                return;
            }
            InterfaceC309820ByT.LJJJJL.getClass();
            if (C313830CBu.LIZ() == null || (interfaceC309820ByTLIZ = C313830CBu.LIZ()) == null) {
                return;
            }
            interfaceC309820ByTLIZ.updateMultiEnlargePosition(this.currRoomId, idString, value, "change");
            return;
        }
        InterfaceC297550Beg.U3.getClass();
        if (C297630Beo.LIZ() != null) {
            InterfaceC297550Beg interfaceC297550BegLIZ = C297630Beo.LIZ();
            if (interfaceC297550BegLIZ == null) {
                return;
            }
            interfaceC297550BegLIZ.updateMultiEnlargePosition(this.currRoomId, idString, value, "change");
            return;
        }
        IVoiceChatAdminService.Companion.getClass();
        if (C313810CBs.LIZ() == null || (iVoiceChatAdminServiceLIZ = C313810CBs.LIZ()) == null) {
            return;
        }
        iVoiceChatAdminServiceLIZ.updateMultiEnlargePosition(this.currRoomId, idString, value, "change");
    }

    @Override // com.bytedance.android.livesdk.widget.CommonStandardBottomDialog, com.bytedance.android.livesdk.pannel.SheetBaseDialog, androidx.appcompat.app.AppCompatDialog, android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        initView();
        initRecyclerView();
        initData();
        observeEnlargeStatus();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MultiLinkEnlargeSelectNewEnlargeUserDialog(Context context) {
        super(context, false);
        Intrinsics.checkNotNullParameter(context, "context");
        this.targetUserId = "";
        this.compositeDisposable = new CompositeDisposable();
        this.guestList = new ArrayList();
    }

    public final void updateList(String str, boolean z) {
        C849740XEz c849740XEz;
        ArrayList arrayList = new ArrayList();
        Iterator<C310120Byx> it = this.guestList.iterator();
        while (true) {
            c849740XEz = null;
            String idString = null;
            if (!it.hasNext()) {
                break;
            }
            C310120Byx next = it.next();
            IBaseUser user = next.LIZIZ.getUser();
            if (user != null) {
                idString = user.getIdString();
            }
            if (!Intrinsics.areEqual(idString, str)) {
                if (next.LIZ) {
                    arrayList.add(new C310120Byx(next.LIZIZ, false));
                } else {
                    arrayList.add(next);
                }
            } else {
                arrayList.add(new C310120Byx(next.LIZIZ, z));
            }
        }
        DiffUtil.DiffResult diffResultCalculateDiff = DiffUtil.calculateDiff(new C310130Byy(this.guestList, arrayList));
        Intrinsics.checkNotNullExpressionValue(diffResultCalculateDiff, "calculateDiff(...)");
        C849740XEz c849740XEz2 = this.selectedAdapter;
        if (c849740XEz2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("selectedAdapter");
        } else {
            c849740XEz = c849740XEz2;
        }
        diffResultCalculateDiff.dispatchUpdatesTo(c849740XEz);
    }
}
