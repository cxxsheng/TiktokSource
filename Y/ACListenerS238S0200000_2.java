package Y;

import X.C05NZ;
import X.C106W;
import X.C1506205oH;
import X.C1840280xsd;
import X.C1842990xx0;
import X.C19262910Ho;
import android.content.DialogInterface;
import android.text.Editable;
import android.view.View;
import bolts.Task;
import com.bytedance.android.live.broadcast.dialog.FansClubSettingDetailDialog;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.liveinteract.linkpanel.fragment.VideoTalkSwitchSceneFragment;
import com.bytedance.ies.ugc.aweme.network.IRetrofit;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.anchor.api.AnchorApi;
import com.ss.android.ugc.aweme.profile.panda.PandaHeaderFunctionFollowOther;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes23.dex */
public class ACListenerS238S0200000_2 implements DialogInterface.OnClickListener {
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
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ACListenerS238S0200000_2(Object obj, VideoTalkSwitchSceneFragment videoTalkSwitchSceneFragment, Function0<Unit> function0) {
        this.$t = function0;
        this.l0 = obj;
        this.l1 = videoTalkSwitchSceneFragment;
    }

    public static final void onClick$0(ACListenerS238S0200000_2 aCListenerS238S0200000_2, DialogInterface dialogInterface, int i) {
        ((Function0) aCListenerS238S0200000_2.l0).invoke();
        dialogInterface.dismiss();
        ((FansClubSettingDetailDialog) aCListenerS238S0200000_2.l1).sendDialogClickEvent(true);
    }

    public static final void onClick$1(ACListenerS238S0200000_2 aCListenerS238S0200000_2, DialogInterface dialogInterface, int i) {
        dialogInterface.dismiss();
        if (((VideoTalkSwitchSceneFragment) aCListenerS238S0200000_2.l0).j.LIZ()) {
            ((Function0) aCListenerS238S0200000_2.l1).invoke();
        } else {
            ToastUtil.centerToast(R.string.__res_0x7f119b0e);
        }
    }

    public static final void onClick$4(ACListenerS238S0200000_2 aCListenerS238S0200000_2, DialogInterface dialog, int i) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        if (i == 0) {
            PandaHeaderFunctionFollowOther pandaHeaderFunctionFollowOther = (PandaHeaderFunctionFollowOther) aCListenerS238S0200000_2.l0;
            View view = (View) aCListenerS238S0200000_2.l1;
            Intrinsics.checkNotNull(view);
            pandaHeaderFunctionFollowOther.LJLJJLL(view);
        }
        dialog.dismiss();
    }

    public static final void onClick$2(ACListenerS238S0200000_2 aCListenerS238S0200000_2, DialogInterface dialogInterface, int i) {
        IRetrofit iRetrofit = AnchorApi.LIZ;
        ((AnchorApi.RealApi) AnchorApi.LIZ.create(AnchorApi.RealApi.class)).getAnchorDeleteHistoryResponse(C19262910Ho.d.getTYPE(), "", true).continueWith(new AContinuationS296S0200000_2((C1506205oH) aCListenerS238S0200000_2.l0, (C106W) aCListenerS238S0200000_2.l1, 0), Task.UI_THREAD_EXECUTOR);
    }

    public static final void onClick$3(ACListenerS238S0200000_2 aCListenerS238S0200000_2, DialogInterface dialogInterface, int i) {
        int i2;
        C1842990xx0 c1842990xx0 = (C1842990xx0) aCListenerS238S0200000_2.l0;
        C05NZ c05nz = (C05NZ) aCListenerS238S0200000_2.l1;
        c1842990xx0.getClass();
        Editable text = c05nz.LIZ.getText();
        if (text != null && text.length() != 0) {
            i2 = 0;
        } else {
            i2 = 1;
        }
        C1840280xsd.LIZIZ("cancel", String.valueOf(i2 ^ 1));
        dialogInterface.dismiss();
    }
}
