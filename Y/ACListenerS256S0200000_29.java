package Y;

import X.C1232390i4A;
import X.C1391630mD0;
import X.C1391640mD1;
import X.C1391960mDX;
import X.C1655810t56;
import X.C19345410fZ;
import X.C19363210iR;
import X.C8244033v;
import X.InterfaceC1391570mCu;
import android.content.Context;
import android.content.DialogInterface;
import androidx.fragment.app.Fragment;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.ss.android.common.util.NetworkUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.interaction.barrage.quick.BarragePresenter;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.shortvideo.permission.CreativePermissionManager;
import com.ss.android.ugc.aweme.tools.infini.beauty.business.InfiniBeautyBusinessApiImpl;
import com.ss.android.ugc.aweme.tools.infini.beauty.mob.InfiniBeautyMobHelper;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* loaded from: classes24.dex */
public class ACListenerS256S0200000_29 implements DialogInterface.OnClickListener {
    public final int $t;
    public Object l0;
    public Object l1;

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        switch (this.$t) {
            case 0:
                onClick$0(this, dialogInterface, i);
                break;
            case 1:
                onClick$1(this, dialogInterface, i);
                break;
            case 2:
                onClick$2(this, dialogInterface, i);
                break;
            case 3:
                onClick$3(this, dialogInterface, i);
                break;
            case 4:
                onClick$4(this, dialogInterface, i);
                break;
            case 5:
                onClick$5(this, dialogInterface, i);
                break;
            case 6:
                onClick$6(this, dialogInterface, i);
                break;
            case 7:
                onClick$7(this, dialogInterface, i);
                break;
            case 8:
                onClick$8(this, dialogInterface, i);
                break;
            case 9:
                onClick$9(this, dialogInterface, i);
                break;
            case 10:
                onClick$10(this, dialogInterface, i);
                break;
            case 11:
                onClick$11(this, dialogInterface, i);
                break;
            case 12:
                onClick$12(this, dialogInterface, i);
                break;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ACListenerS256S0200000_29(Object obj, Context context, Function0<Unit> function0) {
        this.$t = function0;
        this.l0 = obj;
        this.l1 = context;
    }

    public static final void onClick$5(ACListenerS256S0200000_29 aCListenerS256S0200000_29, DialogInterface dialogInterface, int i) {
        InfiniBeautyMobHelper.LJ((C1391640mD1) aCListenerS256S0200000_29.l1, "cancel", ((InfiniBeautyBusinessApiImpl) aCListenerS256S0200000_29.l0).LJFF);
    }

    public static final void onClick$1(ACListenerS256S0200000_29 aCListenerS256S0200000_29, DialogInterface dialogInterface, int i) {
        dialogInterface.dismiss();
        CreativePermissionManager.LJJ((Context) aCListenerS256S0200000_29.l0, "mic");
        ((Function0) aCListenerS256S0200000_29.l1).invoke();
    }

    public static final void onClick$10(ACListenerS256S0200000_29 aCListenerS256S0200000_29, DialogInterface dialogInterface, int i) {
        C1391960mDX c1391960mDX = (C1391960mDX) aCListenerS256S0200000_29.l0;
        InterfaceC1391570mCu interfaceC1391570mCu = c1391960mDX.LJIIL.LIZIZ.LJFF;
        if (interfaceC1391570mCu != null) {
            interfaceC1391570mCu.LJIIIIZZ(c1391960mDX.getData(), (C1391640mD1) aCListenerS256S0200000_29.l1, "2", "cancel");
        }
    }

    public static final void onClick$11(ACListenerS256S0200000_29 aCListenerS256S0200000_29, DialogInterface dialogInterface, int i) {
        C1391960mDX c1391960mDX = (C1391960mDX) aCListenerS256S0200000_29.l0;
        InterfaceC1391570mCu interfaceC1391570mCu = c1391960mDX.LJIIL.LIZIZ.LJFF;
        if (interfaceC1391570mCu != null) {
            interfaceC1391570mCu.LJIIIIZZ(c1391960mDX.getData(), (C1391640mD1) aCListenerS256S0200000_29.l1, ProfileManager.VERSION, "cancel");
        }
    }

    public static final void onClick$12(ACListenerS256S0200000_29 aCListenerS256S0200000_29, DialogInterface dialogInterface, int i) {
        dialogInterface.dismiss();
        CreativePermissionManager.LJJ((Context) aCListenerS256S0200000_29.l0, "mic");
        ((Function0) aCListenerS256S0200000_29.l1).invoke();
    }

    public static final void onClick$2(ACListenerS256S0200000_29 aCListenerS256S0200000_29, DialogInterface dialogInterface, int i) {
        dialogInterface.dismiss();
        CreativePermissionManager.LJJ((Context) aCListenerS256S0200000_29.l0, "mic");
        ((Function0) aCListenerS256S0200000_29.l1).invoke();
    }

    public static final void onClick$4(ACListenerS256S0200000_29 aCListenerS256S0200000_29, DialogInterface dialogInterface, int i) {
        ((InfiniBeautyBusinessApiImpl) aCListenerS256S0200000_29.l0).LIZIZ((C1391640mD1) aCListenerS256S0200000_29.l1);
        InfiniBeautyMobHelper.LJ((C1391640mD1) aCListenerS256S0200000_29.l1, "delete", ((InfiniBeautyBusinessApiImpl) aCListenerS256S0200000_29.l0).LJFF);
    }

    public static final void onClick$7(ACListenerS256S0200000_29 aCListenerS256S0200000_29, DialogInterface dialogInterface, int i) {
        InfiniBeautyBusinessApiImpl infiniBeautyBusinessApiImpl = (InfiniBeautyBusinessApiImpl) aCListenerS256S0200000_29.l0;
        InfiniBeautyMobHelper.LJFF(infiniBeautyBusinessApiImpl.LJFF, infiniBeautyBusinessApiImpl.LIZJ(), (C1391640mD1) aCListenerS256S0200000_29.l1, "2", "cancel");
    }

    public static final void onClick$9(ACListenerS256S0200000_29 aCListenerS256S0200000_29, DialogInterface dialogInterface, int i) {
        InfiniBeautyBusinessApiImpl infiniBeautyBusinessApiImpl = (InfiniBeautyBusinessApiImpl) aCListenerS256S0200000_29.l0;
        InfiniBeautyMobHelper.LJFF(infiniBeautyBusinessApiImpl.LJFF, infiniBeautyBusinessApiImpl.LIZJ(), (C1391640mD1) aCListenerS256S0200000_29.l1, ProfileManager.VERSION, "cancel");
    }

    /*  JADX ERROR: NullPointerException in pass: InitCodeVariables
        java.lang.NullPointerException
        */
    public ACListenerS256S0200000_29(X.C1391640mD1 r2, com.ss.android.ugc.aweme.tools.infini.beauty.business.InfiniBeautyBusinessApiImpl r3, int r4) {
        /*
            r1 = this;
            r1.$t = r4
            switch(r4) {
                case 3: goto Le;
                case 4: goto Le;
                case 5: goto Le;
                case 6: goto L5;
                case 7: goto Le;
                case 8: goto L5;
                case 9: goto Le;
                default: goto L5;
            }
        L5:
            r0 = r1
            r0.l0 = r2
            r0.l1 = r3
        La:
            r0.<init>()
            return
        Le:
            r0 = r1
            r0.l0 = r3
            r0.l1 = r2
            goto La
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.ACListenerS256S0200000_29.<init>(X.0mD1, com.ss.android.ugc.aweme.tools.infini.beauty.business.InfiniBeautyBusinessApiImpl, int):void");
    }

    public static final void onClick$3(ACListenerS256S0200000_29 aCListenerS256S0200000_29, DialogInterface dialogInterface, int i) {
        InfiniBeautyBusinessApiImpl infiniBeautyBusinessApiImpl = (InfiniBeautyBusinessApiImpl) aCListenerS256S0200000_29.l0;
        InfiniBeautyMobHelper.LIZLLL(infiniBeautyBusinessApiImpl.LJFF, C1391630mD0.LIZLLL(infiniBeautyBusinessApiImpl.LIZJ()), "panel_none", "delete");
        ((InfiniBeautyBusinessApiImpl) aCListenerS256S0200000_29.l0).LIZ((C1391640mD1) aCListenerS256S0200000_29.l1);
    }

    public static final void onClick$6(ACListenerS256S0200000_29 aCListenerS256S0200000_29, DialogInterface dialogInterface, int i) {
        C1391640mD1 c1391640mD1 = (C1391640mD1) aCListenerS256S0200000_29.l0;
        InfiniBeautyBusinessApiImpl.LJFF(c1391640mD1, (InfiniBeautyBusinessApiImpl) aCListenerS256S0200000_29.l1, c1391640mD1);
        InfiniBeautyBusinessApiImpl infiniBeautyBusinessApiImpl = (InfiniBeautyBusinessApiImpl) aCListenerS256S0200000_29.l1;
        InfiniBeautyMobHelper.LJFF(infiniBeautyBusinessApiImpl.LJFF, infiniBeautyBusinessApiImpl.LIZJ(), (C1391640mD1) aCListenerS256S0200000_29.l0, "2", "confirm");
    }

    public static final void onClick$8(ACListenerS256S0200000_29 aCListenerS256S0200000_29, DialogInterface dialogInterface, int i) {
        C1391640mD1 c1391640mD1 = (C1391640mD1) aCListenerS256S0200000_29.l0;
        InfiniBeautyBusinessApiImpl.LJFF(c1391640mD1, (InfiniBeautyBusinessApiImpl) aCListenerS256S0200000_29.l1, c1391640mD1);
        InfiniBeautyBusinessApiImpl infiniBeautyBusinessApiImpl = (InfiniBeautyBusinessApiImpl) aCListenerS256S0200000_29.l1;
        InfiniBeautyMobHelper.LJFF(infiniBeautyBusinessApiImpl.LJFF, infiniBeautyBusinessApiImpl.LIZJ(), (C1391640mD1) aCListenerS256S0200000_29.l0, ProfileManager.VERSION, "confirm");
    }

    public static final void onClick$0(ACListenerS256S0200000_29 aCListenerS256S0200000_29, DialogInterface dialogInterface, int i) {
        VideoItemParams videoItemParams;
        Fragment fragment;
        Context context;
        QLiveData<User> qLiveData;
        if (!C8244033v.LIZ()) {
            C1655810t56 c1655810t56 = ((BarragePresenter) aCListenerS256S0200000_29.l0).f;
            if (c1655810t56 != null && (qLiveData = c1655810t56.d) != null) {
                qLiveData.setValue((User) aCListenerS256S0200000_29.l1);
            }
        } else {
            BarragePresenter barragePresenter = (BarragePresenter) aCListenerS256S0200000_29.l0;
            User user = (User) aCListenerS256S0200000_29.l1;
            barragePresenter.getClass();
            if (C8244033v.LIZ() && user != null && (videoItemParams = barragePresenter.d) != null && (fragment = videoItemParams.fragment) != null && (context = fragment.getContext()) != null) {
                if (!NetworkUtils.isNetworkAvailable(context)) {
                    DmtToast.makeNegativeToast(context, R.string.network_unavailable).show();
                } else {
                    C19363210iR.LIZIZ.LIZJ(new C19345410fZ(user.getUid(), user.getSecUid(), "", "", (Integer) (-1)));
                    EventBusWrapper.post(new C1232390i4A(user));
                    DmtToast.makeNegativeToast(context, R.string.__res_0x7f11b464).show();
                }
            }
        }
        ((BarragePresenter) aCListenerS256S0200000_29.l0).b0((User) aCListenerS256S0200000_29.l1, "click_damu_confirm");
    }
}
