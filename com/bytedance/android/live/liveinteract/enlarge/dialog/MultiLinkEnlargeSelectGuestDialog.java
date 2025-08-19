package com.bytedance.android.live.liveinteract.enlarge.dialog;

import X.C05F3;
import X.C0BMV;
import X.C0C8O;
import X.C0C8P;
import X.C0CHZ;
import X.C0CI6;
import X.C1621630sBy;
import X.C300510BjS;
import X.C309300Bxd;
import X.C309430Bxq;
import X.C310080Byt;
import X.C310120Byx;
import X.C310130Byy;
import X.C849740XEz;
import X.InterfaceC1162204Zt;
import X.InterfaceC310100Byv;
import X.InterfaceC310150Bz0;
import Y.AComparatorS60S0000000_6;
import android.content.Context;
import android.os.Bundle;
import android.widget.TextView;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.liveinteract.enlarge.dialog.viewbinder.MultiEnlargeGuestSelectViewBinder;
import com.bytedance.android.livesdk.chatroom.model.interact.EnlargeGuestInfo;
import com.bytedance.android.livesdk.chatroom.ui.SSGridLayoutManager;
import com.bytedance.android.livesdk.widget.CommonStandardBottomDialog;
import com.ss.android.ugc.aweme.R;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS890S0100000_6;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes52.dex */
public final class MultiLinkEnlargeSelectGuestDialog extends CommonStandardBottomDialog {
    public static final C310080Byt Companion = new Object() { // from class: X.0Byt
    };
    public long currRoomId;
    public List<C310120Byx> guestList;
    public C849740XEz selectedAdapter;
    public InterfaceC310100Byv selectedResultListener;

    @Override // com.bytedance.android.livesdk.widget.CommonStandardBottomDialog
    public int getLayoutId() {
        return R.layout.__res_0x7f0d3a37;
    }

    private final int getFilterAnchorMaxCount() {
        InterfaceC1162204Zt<EnlargeGuestInfo> interfaceC1162204ZtZk1;
        EnlargeGuestInfo value;
        C300510BjS.d.getClass();
        C300510BjS c300510BjSLIZLLL = C309300Bxd.LIZLLL();
        if (c300510BjSLIZLLL != null && (interfaceC1162204ZtZk1 = c300510BjSLIZLLL.Zk1()) != null && (value = interfaceC1162204ZtZk1.getValue()) != null) {
            int sourceUILayoutMaxMembers = (int) value.getSourceUILayoutMaxMembers();
            if (sourceUILayoutMaxMembers > 0) {
                return sourceUILayoutMaxMembers - 1;
            }
            return sourceUILayoutMaxMembers;
        }
        return 0;
    }

    private final void initView() {
        ((TextView) findViewById(R.id.uqu)).setText(C1621630sBy.LJJIIJ(R.string.__res_0x7f119518, String.valueOf(getFilterAnchorMaxCount())));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(findViewById(R.id.zjy), C05F3.LIZ(500L, new ALambdaS890S0100000_6(this, 118)));
    }

    private final void initRecyclerView() {
        final int filterAnchorMaxCount = getFilterAnchorMaxCount();
        C849740XEz c849740XEz = new C849740XEz(this.guestList);
        this.selectedAdapter = c849740XEz;
        c849740XEz.LLLLJI(C310120Byx.class, new MultiEnlargeGuestSelectViewBinder(new InterfaceC310150Bz0() { // from class: X.0Byw
            @Override // X.InterfaceC310150Bz0
            public final void LIZ(String userId, boolean z) {
                int i;
                Intrinsics.checkNotNullParameter(userId, "userId");
                if (z) {
                    List<C310120Byx> list = this.LIZ.guestList;
                    if ((list instanceof Collection) && list.isEmpty()) {
                        i = 0;
                    } else {
                        Iterator<T> it = list.iterator();
                        i = 0;
                        while (it.hasNext()) {
                            if (((C310120Byx) it.next()).LIZ && (i = i + 1) < 0) {
                                CollectionsKt__CollectionsKt.throwCountOverflow();
                            }
                        }
                    }
                    int i2 = filterAnchorMaxCount;
                    if (i >= i2) {
                        ToastUtil.centerToast(C1621630sBy.LJJIIJ(R.string.__res_0x7f119516, String.valueOf(i2)));
                        return;
                    }
                }
                this.LIZ.updateList(userId, z);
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
        String idString;
        int filterAnchorMaxCount = getFilterAnchorMaxCount();
        C0C8O.e.getClass();
        C0CHZ c0chzLIZIZ = C0C8P.LIZIZ();
        if (c0chzLIZIZ != null) {
            List<C0CI6> value = c0chzLIZIZ.LJI.getValue();
            C849740XEz c849740XEz = null;
            if (value != null) {
                ArrayList arrayList = new ArrayList();
                for (Object obj : value) {
                    IBaseUser user = ((C0CI6) obj).LIZ.getUser();
                    if (user != null) {
                        idString = user.getIdString();
                    } else {
                        idString = null;
                    }
                    if (!Intrinsics.areEqual(idString, C309430Bxq.LIZ())) {
                        arrayList.add(obj);
                    }
                }
                List listSortedWith = CollectionsKt___CollectionsKt.sortedWith(arrayList, new AComparatorS60S0000000_6(0));
                if (listSortedWith != null) {
                    ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listSortedWith, 10));
                    int i = 0;
                    for (Object obj2 : listSortedWith) {
                        int i2 = i + 1;
                        if (i < 0) {
                            CollectionsKt__CollectionsKt.throwIndexOverflow();
                        }
                        C0CI6 c0ci6 = (C0CI6) obj2;
                        if (i < filterAnchorMaxCount) {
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

    public final void returnSelectedResult() {
        String idString;
        List<C310120Byx> list = this.guestList;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (((C310120Byx) obj).LIZ) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (true) {
            String idString2 = null;
            if (!it.hasNext()) {
                break;
            }
            IBaseUser user = ((C310120Byx) it.next()).LIZIZ.getUser();
            if (user != null) {
                idString2 = user.getIdString();
            }
            arrayList2.add(idString2);
        }
        List<String> listFilterNotNull = CollectionsKt___CollectionsKt.filterNotNull(arrayList2);
        List<C310120Byx> list2 = this.guestList;
        ArrayList arrayList3 = new ArrayList();
        for (Object obj2 : list2) {
            if (!((C310120Byx) obj2).LIZ) {
                arrayList3.add(obj2);
            }
        }
        ArrayList arrayList4 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList3, 10));
        Iterator it2 = arrayList3.iterator();
        while (it2.hasNext()) {
            IBaseUser user2 = ((C310120Byx) it2.next()).LIZIZ.getUser();
            if (user2 != null) {
                idString = user2.getIdString();
            } else {
                idString = null;
            }
            arrayList4.add(idString);
        }
        List<String> listFilterNotNull2 = CollectionsKt___CollectionsKt.filterNotNull(arrayList4);
        InterfaceC310100Byv interfaceC310100Byv = this.selectedResultListener;
        if (interfaceC310100Byv != null) {
            interfaceC310100Byv.LIZ(listFilterNotNull, listFilterNotNull2);
        }
    }

    @Override // com.bytedance.android.livesdk.widget.CommonStandardBottomDialog, com.bytedance.android.livesdk.pannel.SheetBaseDialog, androidx.appcompat.app.AppCompatDialog, android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        initView();
        initRecyclerView();
        initData();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MultiLinkEnlargeSelectGuestDialog(Context context) {
        super(context, false);
        Intrinsics.checkNotNullParameter(context, "context");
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
                arrayList.add(next);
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
