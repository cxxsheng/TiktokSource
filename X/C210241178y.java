package X;

import Y.ACListenerS210S0000000_43;
import Y.AConsumerS130S0100000_43;
import Y.AObjectS23S2100000_43;
import Y.AObjectS27S1000000_43;
import Y.AObjectS332S0100000_43;
import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.livesdk.revenue.user.RevLiveFollowScene;
import com.bytedance.android.livesdk.widget.LiveDialog;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.ss.android.ugc.aweme.R;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;

/* renamed from: X.178y, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C210241178y {
    public final Context LIZ;
    public LiveDialog LIZIZ;
    public final CompositeDisposable LIZJ = new CompositeDisposable();
    public boolean LIZLLL;

    public C210241178y(Context context) {
        this.LIZ = context;
    }

    public final void LIZ(final String str, boolean z) {
        LiveDialog liveDialog;
        if (!z) {
            LiveDialog liveDialog2 = this.LIZIZ;
            if (liveDialog2 != null && liveDialog2.isShowing() && (liveDialog = this.LIZIZ) != null) {
                liveDialog.dismiss();
            }
            if (this.LIZ == null) {
                return;
            }
            C0BVD c0bvdLIZ = C0BVD.LIZ();
            Context context = this.LIZ;
            c0bvdLIZ.getClass();
            LiveDialog.Builder builderLIZIZ = C0BVD.LIZIZ(context);
            builderLIZIZ.LJFF(R.string.__res_0x7f11ae07);
            builderLIZIZ.LIZIZ(0, R.string.__res_0x7f11a812, new DialogInterface.OnClickListener() { // from class: X.178z
                public final /* synthetic */ String c = "connection_manage_setting";

                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i) {
                    long roomId;
                    Activity activity;
                    IRoom iRoomK6;
                    C210241178y c210241178y = this.a;
                    String str2 = str;
                    String str3 = this.c;
                    dialogInterface.dismiss();
                    if (!c210241178y.LIZLLL) {
                        c210241178y.LIZLLL = true;
                        C17PT c17pt = (C17PT) C658270Pl8.LIZ(C17PT.class);
                        InterfaceC15980067j.LJJLIL.getClass();
                        InterfaceC1642330sjM interfaceC1642330sjM = (InterfaceC1642330sjM) C1486800ogV.LJ(C15979067i.LIZ(), InterfaceC1642330sjM.class);
                        if (interfaceC1642330sjM != null && (iRoomK6 = interfaceC1642330sjM.k6()) != null) {
                            roomId = iRoomK6.getRoomId();
                        } else {
                            roomId = 0;
                        }
                        Context context2 = c210241178y.LIZ;
                        if (context2 instanceof Activity) {
                            activity = (Activity) context2;
                        } else {
                            activity = null;
                        }
                        Disposable disposableSubscribe = c17pt.Na0(str2, roomId, activity, ((C17PT) C658270Pl8.LIZ(C17PT.class)).d20(RevLiveFollowScene.MultiAnchorPanel)).subscribe(new AConsumerS130S0100000_43((Object) new AObjectS23S2100000_43(c210241178y, str2, str3, 2), 662), new AConsumerS130S0100000_43((Object) new AObjectS332S0100000_43(c210241178y, 350), 663));
                        if (disposableSubscribe != null) {
                            RxUtilKt.LIZIZ(disposableSubscribe, c210241178y.LIZJ);
                        }
                    }
                }
            });
            builderLIZIZ.LIZIZ(1, R.string.__res_0x7f11921e, new ACListenerS210S0000000_43(9));
            this.LIZIZ = builderLIZIZ.LJII();
            return;
        }
        if (!this.LIZLLL) {
            this.LIZLLL = true;
            RxUtilKt.LIZIZ(((C17PT) C658270Pl8.LIZ(C17PT.class)).UB(new C1487790oi6(new AObjectS27S1000000_43(str, 11))).subscribe(new AConsumerS130S0100000_43((Object) new AObjectS23S2100000_43(this, str, 3), 664), new AConsumerS130S0100000_43((Object) new AObjectS332S0100000_43(this, 346), 661)), this.LIZJ);
        }
    }
}
