package X;

import Y.ACListenerS210S0000000_43;
import Y.ACListenerS563S0100000_43;
import Y.AObjectS180S0100000_43;
import android.content.Context;
import android.text.TextUtils;
import android.view.ViewGroup;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.tetris.widgets.LiveWidget;
import com.bytedance.android.live.revenue.model.extension.IMainRoom;
import com.bytedance.android.live.revlink.impl.intercomment.InteractCommentDataContext;
import com.bytedance.android.live.revlink.impl.intercomment.InteractCommentInviteDialog;
import com.bytedance.android.livesdk.link.model.IAnchorLinkUser;
import com.bytedance.android.livesdk.widget.LiveDialog;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.R;
import io.reactivex.disposables.CompositeDisposable;
import java.util.List;
import java.util.Map;
import kotlin.Deprecated;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import org.json.JSONObject;

@Deprecated(message = "回合前移植到lynx，内部实现不再维护")
/* renamed from: X.175J, reason: invalid class name */
/* loaded from: classes39.dex */
public final class C175J extends LiveWidget implements InterfaceC210020170l {
    public final int a;
    public InteractCommentDataContext b;
    public final CompositeDisposable c = new CompositeDisposable();
    public C1050603wz d;
    public final C17G4 e;
    public final boolean f;
    public InterfaceC20941316qO g;
    public int h;
    public final C175M i;
    public long j;
    public final C175L k;
    public final AObjectS180S0100000_43 l;

    /* renamed from: m, reason: collision with root package name */
    public final AObjectS180S0100000_43 f4361m;

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    public final C1050603wz Ig() {
        if (this.a == 1) {
            return this.d;
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.InterfaceC210020170l
    public final boolean g0() {
        MutableLiveData mutableLiveData;
        Integer num;
        InteractCommentDataContext interactCommentDataContext = this.b;
        if (interactCommentDataContext != null && (mutableLiveData = interactCommentDataContext.h) != null && (num = (Integer) mutableLiveData.getValue()) != null && num.intValue() == 4) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onDestroy() {
        MutableLiveData mutableLiveData;
        C20883716h6 c20883716h6;
        MutableLiveData<AbstractC20930616of> mutableLiveData2;
        ViewGroup viewGroup;
        super.onDestroy();
        if (this.a == 1 && (viewGroup = this.containerView) != null) {
            viewGroup.setVisibility(8);
        }
        CompositeDisposable compositeDisposable = this.c;
        if (compositeDisposable != null) {
            compositeDisposable.dispose();
        }
        C20905416kb c20905416kbLJJJJL = C20901916k2.LJJJJL();
        if (c20905416kbLJJJJL != null && (c20883716h6 = c20905416kbLJJJJL.LIZJ) != null && (mutableLiveData2 = c20883716h6.b) != null) {
            mutableLiveData2.removeObserver(this.l);
        }
        InteractCommentDataContext interactCommentDataContext = this.b;
        if (interactCommentDataContext != null && (mutableLiveData = interactCommentDataContext.h) != null) {
            mutableLiveData.removeObserver(this.f4361m);
        }
        InterfaceC20941316qO interfaceC20941316qO = this.g;
        if (interfaceC20941316qO != null) {
            interfaceC20941316qO.LJII(this.k);
        }
        if (!this.f) {
            C20878116gC.LIZJ(Reflection.getOrCreateKotlinClass(C20874616fd.class));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void Kg() {
        int iIntValue;
        int i;
        MutableLiveData mutableLiveData;
        Integer num;
        InteractCommentDataContext interactCommentDataContext = this.b;
        if (interactCommentDataContext != null && (mutableLiveData = interactCommentDataContext.h) != null && (num = (Integer) mutableLiveData.getValue()) != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = 0;
        }
        if (!this.f) {
            if (iIntValue == 4) {
                C21198317qk.LIZ(R.string.__res_0x7f119a91, 0);
            }
            this.i.LIZIZ(iIntValue, false);
            return;
        }
        if (iIntValue == 0) {
            if (AnonymousClass1768.LJIIJJI()) {
                Context context = this.context;
                Intrinsics.checkNotNullExpressionValue(context, "context");
                GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(new InteractCommentInviteDialog(context, new C17GS() { // from class: X.175K
                    @Override // X.C17GS
                    public final void LIZ() {
                        C175J c175j = this.LIZ;
                        c175j.getClass();
                        String strLIZJ = C1616000s2t.LIZ.LIZ().LIZJ();
                        if (!TextUtils.isEmpty(strLIZJ)) {
                            Context context2 = c175j.context;
                            Intrinsics.checkNotNullExpressionValue(context2, "context");
                            C1486690ogK.LIZIZ(context2, strLIZJ);
                        }
                        this.LIZ.i.LIZLLL(true);
                    }

                    @Override // X.C17GS
                    public final void LIZIZ(boolean z) {
                        C175J c175j = this.LIZ;
                        if (c175j.f) {
                            c175j.i.LJ(true, z);
                        }
                        AnonymousClass1768.LJJIJIIJIL.setValue(null, AnonymousClass1768.LIZ[33], Boolean.valueOf(!z));
                        InteractCommentDataContext interactCommentDataContext2 = this.LIZ.b;
                        if (interactCommentDataContext2 != null) {
                            interactCommentDataContext2.al1();
                        }
                    }
                }));
            } else {
                if (this.f) {
                    this.i.LJ(false, false);
                }
                InteractCommentDataContext interactCommentDataContext2 = this.b;
                if (interactCommentDataContext2 != null) {
                    interactCommentDataContext2.al1();
                }
            }
            C1050603wz c1050603wzIg = Ig();
            if (c1050603wzIg != null) {
                c1050603wzIg.LIZIZ(false);
            }
        } else if (iIntValue == 1) {
            C21198317qk.LIZ(R.string.__res_0x7f119a92, 0);
        } else if (iIntValue == 4) {
            C0BVD c0bvdLIZ = C0BVD.LIZ();
            Context context2 = getContext();
            c0bvdLIZ.getClass();
            LiveDialog.Builder builder = new LiveDialog.Builder(context2, 4);
            builder.LJI(R.string.__res_0x7f119a96);
            if (this.h >= 3 || (System.currentTimeMillis() > this.j && System.currentTimeMillis() - this.j <= 30000)) {
                i = R.string.__res_0x7f119a95;
            } else {
                i = R.string.__res_0x7f119a94;
            }
            builder.LJFF(i);
            builder.LIZIZ(0, R.string.__res_0x7f11a812, new ACListenerS563S0100000_43(this, 5));
            builder.LIZIZ(1, R.string.__res_0x7f11921e, new ACListenerS210S0000000_43(6));
            builder.LJII();
        }
        if (this.f) {
            this.i.LIZIZ(iIntValue, true);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:107:0x0215  */
    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onCreate() {
        /*
            Method dump skipped, instructions count: 547
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C175J.onCreate():void");
    }

    /* JADX WARN: Type inference failed for: r0v10, types: [X.175L] */
    public C175J(int i) {
        C17G4 roomContext;
        boolean zBooleanValue;
        InterfaceC1702306eo<Boolean> interfaceC1702306eoIsAnchor;
        this.a = i;
        InterfaceC15980067j.LJJLIL.getClass();
        InterfaceC1487320ohL interfaceC1487320ohL = (InterfaceC1487320ohL) C1486680ogJ.LIZJ(C15979067i.LIZ(), InterfaceC1487320ohL.class);
        if (interfaceC1487320ohL != null) {
            roomContext = interfaceC1487320ohL.getRoomContext();
        } else {
            roomContext = null;
        }
        this.e = roomContext;
        if (roomContext != null && (interfaceC1702306eoIsAnchor = roomContext.isAnchor()) != null) {
            zBooleanValue = interfaceC1702306eoIsAnchor.getValue().booleanValue();
        } else {
            zBooleanValue = false;
        }
        this.f = zBooleanValue;
        this.i = new C175M(i);
        this.k = new C20868316ec() { // from class: X.175L
            @Override // X.C20868316ec, X.InterfaceC20939616q7
            public final void LIZJ(int i2, List<? extends IAnchorLinkUser> list) {
                Intrinsics.checkNotNullParameter(list, "list");
                this.a.Lg(false);
            }
        };
        this.l = new AObjectS180S0100000_43(this, (MediatorLiveData<Integer>) 39);
        this.f4361m = new AObjectS180S0100000_43(this, (MediatorLiveData<Integer>) 40);
    }

    public final boolean Jg(int i) {
        InterfaceC1162204Zt<IRoom> room;
        IRoom value;
        IMainRoom iMainRoomLIZJ;
        Map<String, String> anchorAbMap;
        C17G4 c17g4;
        InterfaceC1162204Zt<IRoom> room2;
        IRoom value2;
        IMainRoom iMainRoomLIZJ2;
        Map<String, String> anchorAbMap2;
        if (i != 1) {
            if (i == 7 && (c17g4 = this.e) != null && (room2 = c17g4.getRoom()) != null && (value2 = room2.getValue()) != null && (iMainRoomLIZJ2 = C1647210srE.LIZJ(value2)) != null && (anchorAbMap2 = iMainRoomLIZJ2.getAnchorAbMap()) != null && anchorAbMap2.containsKey("chat_intercommunicate_multi_anchor")) {
                return Intrinsics.areEqual(anchorAbMap2.get("chat_intercommunicate_multi_anchor"), "2");
            }
            return false;
        }
        C17G4 c17g42 = this.e;
        if (c17g42 != null && (room = c17g42.getRoom()) != null && (value = room.getValue()) != null && (iMainRoomLIZJ = C1647210srE.LIZJ(value)) != null && (anchorAbMap = iMainRoomLIZJ.getAnchorAbMap()) != null && anchorAbMap.containsKey("chat_intercommunicate_pk")) {
            return Intrinsics.areEqual(anchorAbMap.get("chat_intercommunicate_pk"), "2");
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void Lg(boolean z) {
        boolean zG0;
        boolean z2;
        AbstractC20930616of abstractC20930616ofLIZ;
        InteractCommentDataContext interactCommentDataContext;
        MutableLiveData mutableLiveData;
        Integer num;
        InterfaceC20971716vI interfaceC20971716vIY;
        MutableLiveData mutableLiveData2;
        Integer num2;
        MutableLiveData<Boolean> mutableLiveData3;
        boolean z3;
        C20901716k0 c20901716k0LIZJ;
        InteractCommentDataContext interactCommentDataContext2;
        MutableLiveData mutableLiveData4;
        Integer num3;
        InterfaceC20901816k1 interfaceC20901816k1LJIIJ;
        C20902016k3 c20902016k3H0;
        InterfaceC20941316qO interfaceC20941316qO;
        List<IAnchorLinkUser> onlineUserList;
        InterfaceC20901816k1 interfaceC20901816k1LJIIJ2;
        C20902016k3 c20902016k3H02;
        InterfaceC20941316qO interfaceC20941316qO2;
        List<IAnchorLinkUser> onlineUserList2;
        InteractCommentDataContext interactCommentDataContext3;
        MutableLiveData mutableLiveData5;
        Integer num4;
        ViewGroup viewGroup = null;
        if (!this.f || ((!Jg(this.a) && ((interactCommentDataContext3 = this.b) == null || (mutableLiveData5 = interactCommentDataContext3.h) == null || (num4 = (Integer) mutableLiveData5.getValue()) == null || num4.intValue() != 4)) || ((this.a != 1 && (interfaceC20941316qO2 = this.g) != null && (onlineUserList2 = interfaceC20941316qO2.getOnlineUserList()) != null && onlineUserList2.size() > 2) || ((interfaceC20901816k1LJIIJ2 = C20901916k2.LJIIJ()) != null && (c20902016k3H02 = interfaceC20901816k1LJIIJ2.h0()) != null && c20902016k3H02.LIZ())))) {
            zG0 = false;
        } else {
            zG0 = true;
        }
        if (this.f || !Jg(this.a) || (interactCommentDataContext2 = this.b) == null || (mutableLiveData4 = interactCommentDataContext2.h) == null || (num3 = (Integer) mutableLiveData4.getValue()) == null || num3.intValue() != 4 || ((this.a != 1 && (interfaceC20941316qO = this.g) != null && (onlineUserList = interfaceC20941316qO.getOnlineUserList()) != null && onlineUserList.size() > 2) || !C1616000s2t.LIZ.LIZ().LIZ() || ((interfaceC20901816k1LJIIJ = C20901916k2.LJIIJ()) != null && (c20902016k3H0 = interfaceC20901816k1LJIIJ.h0()) != null && c20902016k3H0.LIZ()))) {
            z2 = false;
        } else {
            z2 = true;
        }
        if (zG0 && (c20901716k0LIZJ = C20901916k2.LIZJ()) != null && c20901716k0LIZJ.LIZ(this.a)) {
            zG0 = g0();
        } else {
            C20905416kb c20905416kbLJJJJL = C20901916k2.LJJJJL();
            if (c20905416kbLJJJJL != null) {
                abstractC20930616ofLIZ = c20905416kbLJJJJL.LIZ();
            } else {
                abstractC20930616ofLIZ = null;
            }
            if (Intrinsics.areEqual(abstractC20930616ofLIZ, C20931016oj.LIZIZ) && ((interactCommentDataContext = this.b) == null || (mutableLiveData = interactCommentDataContext.h) == null || (num = (Integer) mutableLiveData.getValue()) == null || num.intValue() != 4)) {
                zG0 = false;
            }
        }
        if (this.a == 1) {
            viewGroup = this.containerView;
        }
        if (zG0) {
            if (viewGroup != null && viewGroup.getVisibility() != 0) {
                this.i.LIZJ(true);
                viewGroup.setVisibility(0);
            }
        } else if (z2) {
            if (viewGroup != null && viewGroup.getVisibility() != 0) {
                this.i.LIZJ(false);
                viewGroup.setVisibility(0);
            }
        } else if (viewGroup != null) {
            viewGroup.setVisibility(8);
        }
        InteractCommentDataContext interactCommentDataContext4 = this.b;
        if (interactCommentDataContext4 != null && (mutableLiveData3 = interactCommentDataContext4.j) != null) {
            if (!zG0 && !z2) {
                z3 = false;
            } else {
                z3 = true;
            }
            mutableLiveData3.setValue(Boolean.valueOf(z3));
        }
        JSONObject jSONObject = new JSONObject();
        String str = "0";
        if (zG0 && !z) {
            InteractCommentDataContext interactCommentDataContext5 = this.b;
            if (interactCommentDataContext5 != null && (mutableLiveData2 = interactCommentDataContext5.h) != null && (num2 = (Integer) mutableLiveData2.getValue()) != null && num2.intValue() == 4) {
                str = ProfileManager.VERSION;
            }
            jSONObject.put("intercom_status", str);
        } else if (z2) {
            jSONObject.put("intercom_status", ProfileManager.VERSION);
        } else {
            jSONObject.put("intercom_status", "0");
            jSONObject.put("close_reason", ProfileManager.VERSION);
        }
        InterfaceC20901816k1 interfaceC20901816k1LJIIJ3 = C20901916k2.LJIIJ();
        if (interfaceC20901816k1LJIIJ3 != null && (interfaceC20971716vIY = interfaceC20901816k1LJIIJ3.Y()) != null) {
            String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
            Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
            interfaceC20971716vIY.LIZ("intercom_data", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
        }
    }
}
