package X;

import android.content.Context;
import android.view.View;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import com.bytedance.android.live.base.model.user.NewProfileUser;
import com.bytedance.android.live.profile.NewProfileInfoViewModel;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0aof, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C953700aof implements InterfaceC953490aoK<C946090acO> {
    public final Fragment LIZ;
    public final InterfaceC953690aoe LIZIZ;

    public C953700aof(Fragment fragment, NewProfileInfoViewModel mNewProfileInfoViewModel) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(mNewProfileInfoViewModel, "mNewProfileInfoViewModel");
        this.LIZ = fragment;
        this.LIZIZ = mNewProfileInfoViewModel;
    }

    @Override // X.InterfaceC953490aoK
    public final void LIZ(View view, NewProfileUser user, C946090acO c946090acO) {
        InterfaceC954850aqW interfaceC954850aqW;
        String strLIZ;
        C946090acO data = c946090acO;
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(user, "user");
        Intrinsics.checkNotNullParameter(data, "data");
        InterfaceC953690aoe interfaceC953690aoe = this.LIZIZ;
        if ((interfaceC953690aoe instanceof InterfaceC954850aqW) && (interfaceC954850aqW = (InterfaceC954850aqW) interfaceC953690aoe) != null && (strLIZ = C955390arO.LIZ(data)) != null) {
            interfaceC954850aqW.jb1(strLIZ, null);
        }
        switch (data.LIZ) {
            case 2:
                this.LIZIZ.ba1(this.LIZ.getContext());
                break;
            case 3:
                this.LIZIZ.ug1(this.LIZ.getActivity());
                break;
            case 4:
                this.LIZIZ.fH(this.LIZ.getActivity());
                break;
            case 5:
                Context context = this.LIZ.getContext();
                if (context != null) {
                    this.LIZIZ.OE(context);
                    break;
                }
                break;
            case 6:
                this.LIZIZ.pF0(this.LIZ.getActivity());
                break;
            case 8:
                Context context2 = this.LIZ.getContext();
                if (context2 != null) {
                    this.LIZIZ.Bo(context2);
                    break;
                }
                break;
            case 9:
                Context context3 = this.LIZ.getContext();
                if (context3 != null) {
                    this.LIZIZ.Oh0(context3);
                    break;
                }
                break;
            case 10:
                if (this.LIZ.getContext() != null) {
                    InterfaceC953690aoe interfaceC953690aoe2 = this.LIZIZ;
                    Fragment fragment = this.LIZ;
                    Intrinsics.checkNotNull(fragment, "null cannot be cast to non-null type androidx.fragment.app.DialogFragment");
                    interfaceC953690aoe2.lE((DialogFragment) fragment, user);
                    break;
                }
                break;
            case 11:
            case 12:
                if (this.LIZ.getContext() != null) {
                    InterfaceC953690aoe interfaceC953690aoe3 = this.LIZIZ;
                    Fragment fragment2 = this.LIZ;
                    Intrinsics.checkNotNull(fragment2, "null cannot be cast to non-null type androidx.fragment.app.DialogFragment");
                    interfaceC953690aoe3.x51((DialogFragment) fragment2, user);
                    break;
                }
                break;
            case 13:
                if (this.LIZ.getContext() != null) {
                    InterfaceC953690aoe interfaceC953690aoe4 = this.LIZIZ;
                    Fragment fragment3 = this.LIZ;
                    Intrinsics.checkNotNull(fragment3, "null cannot be cast to non-null type androidx.fragment.app.DialogFragment");
                    interfaceC953690aoe4.jS0((DialogFragment) fragment3);
                    break;
                }
                break;
            case 14:
                this.LIZIZ.xq(this.LIZ);
                break;
            case 15:
                Context context4 = this.LIZ.getContext();
                if (context4 != null) {
                    this.LIZIZ.wi1(context4);
                    break;
                }
                break;
            case 16:
                Context context5 = this.LIZ.getContext();
                if (context5 != null) {
                    this.LIZIZ.xm0(context5);
                    break;
                }
                break;
        }
    }
}
