package X;

import Y.AConsumerS117S0100000_30;
import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.user.FollowParams;
import com.bytedance.android.livesdk.user.LiveFollowExtraInfoHelper;
import com.bytedance.android.livesdk.user.LiveFollowScene;
import com.bytedance.android.livesdk.user.UnFollowParams;
import com.bytedance.android.livesdk.widget.LiveDialog;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.ss.android.ugc.aweme.R;
import io.reactivex.disposables.CompositeDisposable;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS45S2100000_30;
import kotlin.jvm.internal.ALambdaS914S0100000_30;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0oiA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1487830oiA {
    public Context LIZ;
    public LiveDialog LIZIZ;
    public final CompositeDisposable LIZJ = new CompositeDisposable();
    public boolean LIZLLL;

    public C1487830oiA(Context context) {
        this.LIZ = context;
    }

    public final void LIZ(final String uid, boolean z) {
        LiveDialog liveDialog;
        Intrinsics.checkNotNullParameter(uid, "uid");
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
            builderLIZIZ.LJFF(R.string.__res_0x7f11b0c3);
            builderLIZIZ.LIZIZ(0, R.string.__res_0x7f11a812, new DialogInterface.OnClickListener() { // from class: X.0oi9
                public final /* synthetic */ String c = "connection_manage_setting";

                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i) {
                    Activity activity;
                    InterfaceC1162204Zt<Room> room;
                    Room value;
                    dialogInterface.dismiss();
                    C1487830oiA c1487830oiA = this.a;
                    String str = uid;
                    String str2 = this.c;
                    if (!c1487830oiA.LIZLLL) {
                        c1487830oiA.LIZLLL = true;
                        InterfaceC1485280oe3 interfaceC1485280oe3User = ((IUserService) ServiceManager.LJIIJ(IUserService.class)).user();
                        UnFollowParams.BuilderForKt builderForKt = new UnFollowParams.BuilderForKt();
                        Context context2 = c1487830oiA.LIZ;
                        if (context2 instanceof Activity) {
                            activity = (Activity) context2;
                        } else {
                            activity = null;
                        }
                        builderForKt.setActivity(activity);
                        builderForKt.setUserId(str);
                        UnFollowParams.BuilderForKt builderForKt2 = builderForKt;
                        long roomId = 0;
                        RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3);
                        if (roomContextLIZLLL != null && (room = roomContextLIZLLL.getRoom()) != null && (value = room.getValue()) != null) {
                            roomId = value.getRoomId();
                        }
                        builderForKt2.setRoomId(roomId);
                        builderForKt2.setExtraParams(LiveFollowExtraInfoHelper.getFollowExtraParamsMap(LiveFollowScene.MULTI_ANCHOR_PANEL));
                        RxUtilKt.LIZIZ(interfaceC1485280oe3User.unFollow(builderForKt2.build()).subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS45S2100000_30(c1487830oiA, str, str2, 3), 512), new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(c1487830oiA, 1132), 512)), c1487830oiA.LIZJ);
                    }
                }
            });
            builderLIZIZ.LIZIZ(1, R.string.__res_0x7f11921e, new DialogInterface.OnClickListener() { // from class: X.0oiB
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i) {
                    dialogInterface.dismiss();
                }
            });
            this.LIZIZ = builderLIZIZ.LJII();
            return;
        }
        if (!this.LIZLLL) {
            this.LIZLLL = true;
            InterfaceC1485280oe3 interfaceC1485280oe3User = ((IUserService) ServiceManager.LJIIJ(IUserService.class)).user();
            FollowParams.Builder builder = new FollowParams.Builder();
            builder.setUserId(uid);
            FollowParams.Builder builder2 = builder;
            builder2.setExtraParams(LiveFollowExtraInfoHelper.getFollowExtraParamsMap(LiveFollowScene.MULTI_ANCHOR_PANEL));
            RxUtilKt.LIZIZ(interfaceC1485280oe3User.follow(builder2.build()).subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS45S2100000_30(this, uid, "connection_manage_setting", 2), 512), new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(this, 1131), 512)), this.LIZJ);
        }
    }
}
